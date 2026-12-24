package com.yu4032.olaunchermod;

import java.io.IOException;
import java.util.List;
import org.junit.Test;
import static org.junit.Assert.*;

public class FolderLayoutSymbolsTest {
    private static final String PROFILE = "com.android.launcher3.DeviceProfile";
    private static final String SHAPE = "test.ObfuscatedShape";
    private static final String SHAPE_TYPE = "Ltest/ObfuscatedShape;";
    private static final DexMethodScanner.MethodRef SETTER = new DexMethodScanner.MethodRef(
            "com.android.launcher3.CellLayout", "setCellDimensions", List.of("I", "I"), "V", false);

    @Test public void resolvesFieldLayoutInArgumentOrder() throws Exception {
        var root = field(PROFILE, "z", SHAPE_TYPE, null);
        var width = field(SHAPE, "q", "I", root);
        var height = field(SHAPE, "a", "I", root);
        var dimensions = FolderLayoutSymbols.resolveDimensions(List.of(call(width, height)));
        assertEquals(width, dimensions.width());
        assertEquals(height, dimensions.height());
    }

    @Test public void resolvesGetterLayoutInArgumentOrder() throws Exception {
        var root = getter(PROFILE, "folder", SHAPE_TYPE, null);
        var width = getter(SHAPE, "d", "I", root);
        var height = getter(SHAPE, "c", "I", root);
        assertEquals(new FolderLayoutSymbols.Dimensions(width, height),
                FolderLayoutSymbols.resolveDimensions(List.of(call(width, height))));
    }

    @Test public void rejectsUnknownOrConflictingDimensions() {
        var root = field(PROFILE, "shape", SHAPE_TYPE, null);
        var x = field(SHAPE, "x", "I", root);
        var y = field(SHAPE, "y", "I", root);
        assertThrows(IOException.class, () -> FolderLayoutSymbols.resolveDimensions(List.of()));
        assertThrows(IOException.class, () -> FolderLayoutSymbols.resolveDimensions(List.of(call(x, null))));
        assertThrows(IOException.class, () -> FolderLayoutSymbols.resolveDimensions(List.of(call(x, x))));
        assertThrows(IOException.class, () -> FolderLayoutSymbols.resolveDimensions(List.of(call(x, y), call(y, x))));
        var other = field(PROFILE, "other", SHAPE_TYPE, null);
        var otherY = field(SHAPE, "y", "I", other);
        assertThrows(IOException.class, () -> FolderLayoutSymbols.resolveDimensions(List.of(call(x, otherY))));
    }

    private static DexMethodScanner.CallSite call(DexMethodScanner.Value x, DexMethodScanner.Value y) {
        return new DexMethodScanner.CallSite(SETTER, x, y);
    }

    private static DexMethodScanner.Value field(String owner, String name, String type, DexMethodScanner.Value receiver) {
        return new DexMethodScanner.Value(new DexMethodScanner.FieldRef(owner, name, type), null, receiver);
    }

    private static DexMethodScanner.Value getter(String owner, String name, String type, DexMethodScanner.Value receiver) {
        return new DexMethodScanner.Value(null, new DexMethodScanner.MethodRef(owner, name, List.of(), type, false), receiver);
    }
}
