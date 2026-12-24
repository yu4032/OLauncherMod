package com.yu4032.olaunchermod;

import static org.junit.Assert.*;
import org.junit.Test;

public class FolderLayoutConfigTest {
    @Test public void defaultsToNativeAndDisabled() {
        FolderLayoutConfig config = FolderLayoutConfig.fromConfig(null);
        assertFalse(config.enabled());
        assertEquals(0, config.columns());
        assertEquals(16, config.edgeDp());
    }
    @Test public void roundTrips() {
        FolderLayoutConfig config = FolderLayoutConfig.fromConfig("1 5 24");
        assertTrue(config.enabled());
        assertEquals(5, config.columns());
        assertEquals(24, config.edgeDp());
        assertEquals("1 5 24", config.serialize());
    }
    @Test public void rejectsMalformedAndOutOfRangeValues() {
        assertFalse(FolderLayoutConfig.fromConfig("2 5 24").enabled());
        assertEquals(0, FolderLayoutConfig.fromConfig("1 9 24").columns());
        assertEquals(16, FolderLayoutConfig.fromConfig("1 5 65").edgeDp());
    }
    @Test public void columnsZeroMeansNativeWithExplicitOptIn() {
        FolderLayoutConfig config = FolderLayoutConfig.fromConfig("1 0 16");
        assertTrue(config.enabled());
        assertEquals(0, config.columns());
    }
}
