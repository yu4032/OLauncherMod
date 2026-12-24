package com.yu4032.olaunchermod;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Lightweight, zero-dependency Dalvik bytecode call-site scanner.
 *
 * <p>Resolves obfuscated helper classes, methods, and static fields dynamically by
 * inspecting the bytecode of known unobfuscated Launcher entry methods inside the
 * loaded APK's {@code classes*.dex} files. This avoids hardcoding R8-obfuscated class
 * names that rotate across ColorOS Launcher releases (e.g. 17.5.5 -> 17.6.4).
 */
final class DexMethodScanner {
    record MethodRef(
            String ownerBinaryName,
            String name,
            List<String> paramDescriptors,
            String returnDescriptor,
            boolean isStatic) {
        boolean matchesSignature(String expectedReturn, String... expectedParams) {
            if (!returnDescriptor.equals(expectedReturn)
                    || paramDescriptors.size() != expectedParams.length) {
                return false;
            }
            for (int i = 0; i < expectedParams.length; i++) {
                if (!paramDescriptors.get(i).equals(expectedParams[i])) return false;
            }
            return true;
        }
    }

    record FieldRef(String ownerBinaryName, String name, String typeDescriptor) {}

    // Only proven straight-line producers. A null receiver denotes an unknown root.
    record Value(FieldRef field, MethodRef getter, Value receiver) {}
    record CallSite(MethodRef method, Value first, Value second) {}

    record ScanResult(List<MethodRef> calls, List<FieldRef> staticFieldWrites,
            List<CallSite> twoArgumentCalls) {
        static final ScanResult EMPTY = new ScanResult(List.of(), List.of(), List.of());
    }

    private DexMethodScanner() {}

    static ScanResult scanMethod(
            String apkPath,
            String ownerBinaryName,
            String methodName,
            String returnDescriptor,
            String... paramDescriptors) throws IOException {
        if (apkPath == null || apkPath.isEmpty()) return ScanResult.EMPTY;
        String targetClassDesc = toDescriptor(ownerBinaryName);
        try (ZipFile zip = new ZipFile(apkPath)) {
            Enumeration<? extends ZipEntry> entries = zip.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                String entryName = entry.getName();
                if (!entryName.startsWith("classes") || !entryName.endsWith(".dex")) continue;
                byte[] dexBytes = readAll(zip, entry);
                ScanResult hit = scanDex(dexBytes, targetClassDesc, methodName,
                        returnDescriptor, paramDescriptors);
                if (hit != null) return hit;
            }
        }
        return ScanResult.EMPTY;
    }

    static String toDescriptor(String binaryName) {
        return "L" + binaryName.replace('.', '/') + ";";
    }

    static String fromDescriptor(String desc) {
        if (desc.length() >= 2 && desc.charAt(0) == 'L' && desc.charAt(desc.length() - 1) == ';') {
            return desc.substring(1, desc.length() - 1).replace('/', '.');
        }
        return desc;
    }

    private static byte[] readAll(ZipFile zip, ZipEntry entry) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream(
                entry.getSize() > 0 && entry.getSize() < Integer.MAX_VALUE
                        ? (int) entry.getSize() : 65536);
        try (InputStream in = zip.getInputStream(entry)) {
            byte[] buf = new byte[16384];
            int n;
            while ((n = in.read(buf)) >= 0) {
                out.write(buf, 0, n);
            }
        }
        return out.toByteArray();
    }

    private static ScanResult scanDex(
            byte[] bytes,
            String targetClassDesc,
            String targetMethodName,
            String targetReturnDesc,
            String[] targetParamDescs) {
        if (bytes.length < 112 || bytes[0] != 'd' || bytes[1] != 'e' || bytes[2] != 'x'
                || bytes[3] != '\n') {
            return null;
        }
        DexFile dex = new DexFile(bytes);
        int classDefIndex = dex.findClassDef(targetClassDesc);
        if (classDefIndex < 0) return null;

        int classDefOff = dex.classDefsOff + classDefIndex * 32;
        int classDataOff = dex.getInt(classDefOff + 24);
        if (classDataOff == 0) return null;

        Cursor c = new Cursor(bytes, classDataOff);
        int staticFieldsSize = c.readUleb128();
        int instanceFieldsSize = c.readUleb128();
        int directMethodsSize = c.readUleb128();
        int virtualMethodsSize = c.readUleb128();

        for (int i = 0; i < staticFieldsSize + instanceFieldsSize; i++) {
            c.readUleb128(); // field_idx_diff
            c.readUleb128(); // access_flags
        }

        int codeOff = findMethodCodeOff(dex, c, directMethodsSize,
                targetMethodName, targetReturnDesc, targetParamDescs);
        if (codeOff == 0) {
            codeOff = findMethodCodeOff(dex, c, virtualMethodsSize,
                    targetMethodName, targetReturnDesc, targetParamDescs);
        }
        if (codeOff == 0) return null;

        return decodeCodeItem(dex, codeOff);
    }

    private static int findMethodCodeOff(
            DexFile dex,
            Cursor c,
            int count,
            String targetMethodName,
            String targetReturnDesc,
            String[] targetParamDescs) {
        int methodIdx = 0;
        int foundCodeOff = 0;
        for (int i = 0; i < count; i++) {
            methodIdx += c.readUleb128();
            c.readUleb128(); // access_flags
            int codeOff = c.readUleb128();
            if (foundCodeOff == 0 && codeOff != 0) {
                MethodRef ref = dex.readMethodRef(methodIdx, false);
                if (ref.name().equals(targetMethodName)
                        && ref.matchesSignature(targetReturnDesc, targetParamDescs)) {
                    foundCodeOff = codeOff;
                }
            }
        }
        return foundCodeOff;
    }

    private static ScanResult decodeCodeItem(DexFile dex, int codeOff) {
        int insnsSize = dex.getInt(codeOff + 12);
        int insnsOff = codeOff + 16;
        short[] code = new short[insnsSize];
        for (int i = 0; i < insnsSize; i++) {
            code[i] = dex.getShort(insnsOff + i * 2);
        }

        List<MethodRef> calls = new ArrayList<>();
        List<FieldRef> staticWrites = new ArrayList<>();
        List<CallSite> twoArgumentCalls = new ArrayList<>();
        Map<Integer, Value> values = new HashMap<>();
        Value pending = null;
        int pc = 0;
        while (pc < insnsSize) {
            int unit = code[pc] & 0xFFFF;
            int op = unit & 0xFF;

            // Handle packed-switch / sparse-switch / fill-array-data pseudo-payloads.
            if (unit == 0x0100) { // packed-switch-payload
                int size = code[pc + 1] & 0xFFFF;
                pc += 4 + size * 2;
                continue;
            } else if (unit == 0x0200) { // sparse-switch-payload
                int size = code[pc + 1] & 0xFFFF;
                pc += 2 + size * 4;
                continue;
            } else if (unit == 0x0300) { // fill-array-data-payload
                int elemWidth = code[pc + 1] & 0xFFFF;
                int elemCount = (code[pc + 2] & 0xFFFF) | ((code[pc + 3] & 0xFFFF) << 16);
                pc += 4 + (elemCount * elemWidth + 1) / 2;
                continue;
            }

            if (op == 0x0A || op == 0x0C) {
                values.put(unit >>> 8, pending);
            } else if (op == 0x01 || op == 0x07) {
                values.put((unit >>> 8) & 15, values.get(unit >>> 12));
            } else if (op == 0x02 || op == 0x08) {
                values.put(unit >>> 8, values.get(code[pc + 1] & 0xffff));
            } else if (op == 0x03 || op == 0x09) {
                values.put(code[pc + 1] & 0xffff, values.get(code[pc + 2] & 0xffff));
            } else if (op == 0x52 || op == 0x54) {
                FieldRef ref = dex.readFieldRef(code[pc + 1] & 0xffff);
                values.put((unit >>> 8) & 15, new Value(ref, null, values.get(unit >>> 12)));
            } else if ((op >= 0x6E && op <= 0x72) || (op >= 0x74 && op <= 0x78)) {
                MethodRef call = dex.readMethodRef(code[pc + 1] & 0xffff, op == 0x71 || op == 0x77);
                calls.add(call);
                boolean range = op >= 0x74;
                int n = range ? unit >>> 8 : unit >>> 12;
                int regs = code[pc + 2] & 0xffff;
                if (!call.isStatic() && n == 3 && call.matchesSignature("V", "I", "I")) {
                    twoArgumentCalls.add(new CallSite(call,
                            values.get(range ? regs + 1 : (regs >>> 4) & 15),
                            values.get(range ? regs + 2 : (regs >>> 8) & 15)));
                }
                pending = !call.isStatic() && n == 1 && call.paramDescriptors().isEmpty()
                        ? new Value(null, call, values.get(range ? regs : regs & 15)) : null;
                pc += 3;
                continue;
            } else {
                if (op >= 0x67 && op <= 0x6D) {
                    staticWrites.add(dex.readFieldRef(code[pc + 1] & 0xffff));
                }
                values.clear(); // Do not infer through arithmetic, unknown writes or branches.
            }
            pending = null;

            int width = opcodeWidth(op);
            if (width <= 0) break;
            pc += width;
        }
        return new ScanResult(calls, staticWrites, twoArgumentCalls);
    }

    /** Dalvik instruction length in 16-bit code units for opcodes 0x00..0xFF. */
    private static int opcodeWidth(int op) {
        if (op == 0x00 || op == 0x01 || op == 0x04 || op == 0x07 || op == 0x0A
                || op == 0x0B || op == 0x0C || op == 0x0D || op == 0x0E || op == 0x0F
                || op == 0x10 || op == 0x11 || op == 0x12 || op == 0x1D || op == 0x1E
                || op == 0x21 || op == 0x27 || op == 0x28) {
            return 1;
        }
        if (op == 0x02 || op == 0x05 || op == 0x08 || op == 0x13 || op == 0x15
                || op == 0x16 || op == 0x19 || op == 0x1A || op == 0x1C || op == 0x1F
                || op == 0x20 || op == 0x22 || op == 0x23 || op == 0x29) {
            return 2;
        }
        if (op == 0x03 || op == 0x06 || op == 0x09 || op == 0x14 || op == 0x17
                || op == 0x1B || op == 0x24 || op == 0x25 || op == 0x26 || op == 0x2A
                || op == 0x2B || op == 0x2C) {
            return 3;
        }
        if (op == 0x18) return 5; // const-wide (51l)
        if (op >= 0x2D && op <= 0x3D) return 2; // cmp*, if-*
        if (op >= 0x44 && op <= 0x6D) return 2; // aget/aput, iget/iput, sget/sput
        if (op >= 0x6E && op <= 0x78) return 3; // invoke-*
        if (op >= 0x7B && op <= 0x8F) return 1; // unop
        if (op >= 0x90 && op <= 0xAF) return 2; // binop (23x)
        if (op >= 0xB0 && op <= 0xCF) return 1; // binop/2addr (12x)
        if (op >= 0xD0 && op <= 0xE2) return 2; // binop/lit16, binop/lit8
        if (op == 0xFA || op == 0xFB) return 4; // invoke-polymorphic(/range)
        if (op == 0xFC || op == 0xFD) return 3; // invoke-custom(/range)
        if (op == 0xFE || op == 0xFF) return 2; // const-method-handle/type
        return 1;
    }

    private static final class DexFile {
        final byte[] bytes;
        final ByteBuffer buf;
        final int stringIdsOff;
        final int typeIdsOff;
        final int protoIdsOff;
        final int fieldIdsOff;
        final int methodIdsOff;
        final int classDefsSize;
        final int classDefsOff;

        DexFile(byte[] bytes) {
            this.bytes = bytes;
            this.buf = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN);
            this.stringIdsOff = buf.getInt(60);
            this.typeIdsOff = buf.getInt(68);
            this.protoIdsOff = buf.getInt(76);
            this.fieldIdsOff = buf.getInt(84);
            this.methodIdsOff = buf.getInt(92);
            this.classDefsSize = buf.getInt(96);
            this.classDefsOff = buf.getInt(100);
        }

        int getInt(int off) { return buf.getInt(off); }
        short getShort(int off) { return buf.getShort(off); }

        String readString(int idx) {
            int dataOff = buf.getInt(stringIdsOff + idx * 4);
            Cursor c = new Cursor(bytes, dataOff);
            c.readUleb128(); // utf16_size
            int start = c.pos;
            int end = start;
            while (end < bytes.length && bytes[end] != 0) end++;
            return new String(bytes, start, end - start, StandardCharsets.UTF_8);
        }

        String readType(int typeIdx) {
            int descIdx = buf.getInt(typeIdsOff + typeIdx * 4);
            return readString(descIdx);
        }

        int findClassDef(String targetDesc) {
            for (int i = 0; i < classDefsSize; i++) {
                int typeIdx = buf.getInt(classDefsOff + i * 32);
                if (targetDesc.equals(readType(typeIdx))) return i;
            }
            return -1;
        }

        MethodRef readMethodRef(int methodIdx, boolean isStatic) {
            int off = methodIdsOff + methodIdx * 8;
            int classIdx = buf.getShort(off) & 0xFFFF;
            int protoIdx = buf.getShort(off + 2) & 0xFFFF;
            int nameIdx = buf.getInt(off + 4);

            int protoOff = protoIdsOff + protoIdx * 12;
            int retTypeIdx = buf.getInt(protoOff + 4);
            int paramsOff = buf.getInt(protoOff + 8);
            List<String> params = new ArrayList<>();
            if (paramsOff != 0) {
                int paramCount = buf.getInt(paramsOff);
                for (int i = 0; i < paramCount; i++) {
                    int pTypeIdx = buf.getShort(paramsOff + 4 + i * 2) & 0xFFFF;
                    params.add(readType(pTypeIdx));
                }
            }
            return new MethodRef(
                    fromDescriptor(readType(classIdx)),
                    readString(nameIdx),
                    params,
                    readType(retTypeIdx),
                    isStatic);
        }

        FieldRef readFieldRef(int fieldIdx) {
            int off = fieldIdsOff + fieldIdx * 8;
            int classIdx = buf.getShort(off) & 0xFFFF;
            int typeIdx = buf.getShort(off + 2) & 0xFFFF;
            int nameIdx = buf.getInt(off + 4);
            return new FieldRef(
                    fromDescriptor(readType(classIdx)),
                    readString(nameIdx),
                    readType(typeIdx));
        }
    }

    private static final class Cursor {
        final byte[] bytes;
        int pos;
        Cursor(byte[] bytes, int pos) {
            this.bytes = bytes;
            this.pos = pos;
        }
        int readUleb128() {
            int result = 0;
            int shift = 0;
            while (true) {
                int b = bytes[pos++] & 0xFF;
                result |= (b & 0x7F) << shift;
                if ((b & 0x80) == 0) return result;
                shift += 7;
            }
        }
    }
}
