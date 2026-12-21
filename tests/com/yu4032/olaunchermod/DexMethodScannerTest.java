package com.yu4032.olaunchermod;

import org.junit.Test;

import java.io.File;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class DexMethodScannerTest {
    @Test
    public void convertsDescriptorsRoundTrip() {
        assertEquals("Lcom/android/launcher3/OplusHotseat;",
                DexMethodScanner.toDescriptor("com.android.launcher3.OplusHotseat"));
        assertEquals("com.android.launcher3.OplusHotseat",
                DexMethodScanner.fromDescriptor("Lcom/android/launcher3/OplusHotseat;"));
        assertEquals("nl9", DexMethodScanner.fromDescriptor("Lnl9;"));
    }

    @Test
    public void resolvesLive1764ApkWhenPresent() throws Exception {
        File apk = new File("/tmp/launcher_1764.apk");
        if (!apk.isFile()) return;
        LauncherGridSymbols syms = LauncherGridSymbols.resolve(apk.getAbsolutePath());
        assertNotNull("saveLayoutInfo", syms.saveLayoutInfo);
        assertNotNull("readNativeGrid", syms.readNativeGrid);
        assertNotNull("nativeGridColsField", syms.nativeGridColsField);
        assertNotNull("nativeGridRowsField", syms.nativeGridRowsField);
        assertNotNull("rotationHelperClass", syms.rotationHelperClass);
        assertNotNull("loaderBoundsMethod", syms.loaderBoundsMethod);
        assertEquals("ny5", syms.saveLayoutInfo.ownerBinaryName());
        assertEquals("p", syms.saveLayoutInfo.name());
        assertEquals("xnb", syms.readNativeGrid.ownerBinaryName());
        assertEquals("b", syms.readNativeGrid.name());
        assertEquals("h", syms.nativeGridColsField.name());
        assertEquals("i", syms.nativeGridRowsField.name());
        assertEquals("nl9", syms.rotationHelperClass);
        assertEquals("vr9", syms.loaderBoundsMethod.ownerBinaryName());
        assertEquals("v", syms.loaderBoundsMethod.name());
    }
}
