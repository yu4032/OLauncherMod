package com.yu4032.olaunchermod;

import java.io.IOException;
import java.util.List;

/** Identifies native geometry by its use, independent of names assigned by R8. */
final class FolderLayoutSymbols {
    private static final String BASE = "com.android.launcher3.";
    private static final String PROFILE = BASE + "DeviceProfile";
    private static final String CELL = BASE + "CellLayout";
    private static final String FOLDER = BASE + "folder.Folder";
    private static final String PAGES = BASE + "folder.FolderPagedView";
    private static final String OPLUS_PAGES = BASE + "folder.OplusFolderPagedView";
    private static final String EXT = BASE + "folder.FolderPagedViewExtImpV2";

    record Dimensions(DexMethodScanner.Value width, DexMethodScanner.Value height) {}

    record Resolved(Dimensions dimensions, String bindParameter, String centerMethod) {}

    static Resolved resolve(String apk) throws IOException {
        var creation = DexMethodScanner.scanMethod(apk, OPLUS_PAGES, "createAndAddNewPage",
                DexMethodScanner.toDescriptor(CELL));
        var ext = DexMethodScanner.scanMethod(apk, EXT, "arrangeChildren", "V", "Ljava/util/List;", "Z");
        if (!calls(ext, PAGES, "setupContentDimensions", "V", "I")
                || !calls(ext, PAGES, "createAndAddNewPage", DexMethodScanner.toDescriptor(CELL))
                || !calls(creation, CELL, "setGridSize", "V", "I", "I")) {
            throw new IOException("Unsupported native folder pagination path");
        }
        var animation = openAnimation(apk);
        var bind = animation.calls().stream().filter(call -> !call.isStatic()
                && PAGES.equals(call.ownerBinaryName()) && "bindItems".equals(call.name())
                && (call.matchesSignature("V", "Ljava/util/List;")
                    || call.matchesSignature("V", "Ljava/util/ArrayList;"))).distinct().toList();
        var center = animation.calls().stream().filter(call -> !call.isStatic()
                && FOLDER.equals(call.ownerBinaryName()) && call.matchesSignature("V")
                && ("centerAboutIcon".equals(call.name()) || "centerAboutIcon$1".equals(call.name())))
                .distinct().toList();
        if (bind.size() != 1 || center.size() != 1) {
            throw new IOException("Unsupported or ambiguous folder opening path");
        }
        return new Resolved(resolveDimensions(creation.twoArgumentCalls()),
                bind.get(0).paramDescriptors().get(0), center.get(0).name());
    }

    private static DexMethodScanner.ScanResult openAnimation(String apk) throws IOException {
        var modern = DexMethodScanner.scanMethod(apk, FOLDER, "animateOpen", "V", "I", "Ljava/util/List;");
        if (!modern.calls().isEmpty()) return modern;
        return DexMethodScanner.scanMethod(apk, FOLDER, "animateOpen", "V", "Ljava/util/List;", "I");
    }

    static Dimensions resolveDimensions(List<DexMethodScanner.CallSite> calls) throws IOException {
        Dimensions found = null;
        for (var call : calls) {
            if (!matches(call.method(), CELL, "setCellDimensions", "V", "I", "I")) continue;
            var x = call.first();
            var y = call.second();
            if (x == null || y == null || x.equals(y) || x.receiver() == null
                    || !x.receiver().equals(y.receiver()) || !valid(x, "I") || !valid(y, "I")) {
                throw new IOException("Unproven native folder cell dimensions");
            }
            var candidate = new Dimensions(x, y);
            if (found != null && !found.equals(candidate)) {
                throw new IOException("Ambiguous native folder cell dimensions");
            }
            found = candidate;
        }
        if (found == null) throw new IOException("Missing native folder cell dimensions");
        return found;
    }

    private static boolean valid(DexMethodScanner.Value leaf, String type) {
        var parent = leaf.receiver();
        return type.equals(type(leaf)) && parent != null
                && PROFILE.equals(owner(parent)) && type(parent).startsWith("L")
                && type(parent).equals(DexMethodScanner.toDescriptor(owner(leaf)));
    }

    private static String type(DexMethodScanner.Value value) {
        return value.field() != null ? value.field().typeDescriptor() : value.getter().returnDescriptor();
    }

    private static String owner(DexMethodScanner.Value value) {
        return value.field() != null ? value.field().ownerBinaryName() : value.getter().ownerBinaryName();
    }

    private static boolean calls(DexMethodScanner.ScanResult result, String owner, String name,
            String type, String... args) {
        return result.calls().stream().anyMatch(call -> matches(call, owner, name, type, args));
    }

    private static boolean matches(DexMethodScanner.MethodRef call, String owner, String name,
            String type, String... args) {
        return !call.isStatic() && call.ownerBinaryName().equals(owner) && call.name().equals(name)
                && call.matchesSignature(type, args);
    }
}
