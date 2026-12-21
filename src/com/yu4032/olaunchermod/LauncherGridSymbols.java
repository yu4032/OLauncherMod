package com.yu4032.olaunchermod;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Dynamically resolves obfuscated ColorOS Launcher grid helper symbols from
 * known unobfuscated caller methods in the loaded APK's DEX bytecode.
 *
 * <p>Avoids hardcoding R8-obfuscated class/method names that rotate across
 * ColorOS Launcher releases (e.g. 17.5.5 -> 17.6.4).
 */
final class LauncherGridSymbols {
    static final LauncherGridSymbols EMPTY = new LauncherGridSymbols(
            null, null, null, null, null, null);

    private static final String DESC_CONTEXT = "Landroid/content/Context;";
    private static final String DESC_GRID_OPTION =
            "Lcom/android/launcher3/InvariantDeviceProfile$GridOption;";
    private static final String DESC_ITEM_INFO =
            "Lcom/android/launcher3/model/data/ItemInfo;";
    private static final String DESC_INT_ARRAY = "Lcom/android/launcher3/util/IntArray;";
    private static final String DESC_PAIR = "Lkotlin/Pair;";

    final DexMethodScanner.MethodRef saveLayoutInfo;
    final DexMethodScanner.MethodRef readNativeGrid;
    final DexMethodScanner.FieldRef nativeGridColsField;
    final DexMethodScanner.FieldRef nativeGridRowsField;
    final String rotationHelperClass;
    final DexMethodScanner.MethodRef loaderBoundsMethod;

    LauncherGridSymbols(
            DexMethodScanner.MethodRef saveLayoutInfo,
            DexMethodScanner.MethodRef readNativeGrid,
            DexMethodScanner.FieldRef nativeGridColsField,
            DexMethodScanner.FieldRef nativeGridRowsField,
            String rotationHelperClass,
            DexMethodScanner.MethodRef loaderBoundsMethod) {
        this.saveLayoutInfo = saveLayoutInfo;
        this.readNativeGrid = readNativeGrid;
        this.nativeGridColsField = nativeGridColsField;
        this.nativeGridRowsField = nativeGridRowsField;
        this.rotationHelperClass = rotationHelperClass;
        this.loaderBoundsMethod = loaderBoundsMethod;
    }

    static LauncherGridSymbols resolve(String apkPath) throws IOException {
        if (apkPath == null || apkPath.isEmpty()) return EMPTY;

        DexMethodScanner.MethodRef saveLayoutInfo = null;
        DexMethodScanner.MethodRef readNativeGrid = null;
        DexMethodScanner.FieldRef colsField = null;
        DexMethodScanner.FieldRef rowsField = null;

        DexMethodScanner.ScanResult preInit = DexMethodScanner.scanMethod(
                apkPath,
                "com.android.launcher3.OplusInvariantDeviceProfile",
                "injectPreInitGridExt",
                "V",
                DESC_CONTEXT,
                DESC_GRID_OPTION);

        saveLayoutInfo = uniqueCall(preInit.calls(), true, "V", DESC_CONTEXT, "I", "I");
        readNativeGrid = uniqueCall(preInit.calls(), true, "[I", DESC_CONTEXT);
        if (readNativeGrid != null) {
            List<DexMethodScanner.FieldRef> intWrites = new ArrayList<>();
            for (DexMethodScanner.FieldRef f : preInit.staticFieldWrites()) {
                if (readNativeGrid.ownerBinaryName().equals(f.ownerBinaryName())
                        && "I".equals(f.typeDescriptor())) {
                    intWrites.add(f);
                }
            }
            if (intWrites.size() == 2) {
                colsField = intWrites.get(0);
                rowsField = intWrites.get(1);
            }
        }

        String rotationHelperClass = null;
        DexMethodScanner.ScanResult setColsRows = DexMethodScanner.scanMethod(
                apkPath,
                "com.android.launcher3.InvariantDeviceProfile",
                "setColumnsAndRows",
                "V",
                "I",
                "I");
        for (DexMethodScanner.MethodRef call : setColsRows.calls()) {
            if (call.isStatic() && call.matchesSignature("Z")) {
                rotationHelperClass = call.ownerBinaryName();
                break;
            }
        }

        DexMethodScanner.ScanResult checkPlacement = DexMethodScanner.scanMethod(
                apkPath,
                "com.android.launcher3.model.OplusLoaderCursor",
                "checkItemPlacement",
                "Z",
                DESC_ITEM_INFO,
                DESC_INT_ARRAY);
        DexMethodScanner.MethodRef loaderBounds = uniqueCall(
                checkPlacement.calls(), false, DESC_PAIR, DESC_PAIR);

        return new LauncherGridSymbols(
                saveLayoutInfo,
                readNativeGrid,
                colsField,
                rowsField,
                rotationHelperClass,
                loaderBounds);
    }

    private static DexMethodScanner.MethodRef uniqueCall(
            List<DexMethodScanner.MethodRef> calls,
            boolean isStatic,
            String returnDesc,
            String... paramDescs) {
        DexMethodScanner.MethodRef hit = null;
        for (DexMethodScanner.MethodRef call : calls) {
            if (call.isStatic() != isStatic) continue;
            if (!call.matchesSignature(returnDesc, paramDescs)) continue;
            if (hit == null) {
                hit = call;
            } else if (!hit.ownerBinaryName().equals(call.ownerBinaryName())
                    || !hit.name().equals(call.name())) {
                return null; // Ambiguous — fail closed.
            }
        }
        return hit;
    }
}
