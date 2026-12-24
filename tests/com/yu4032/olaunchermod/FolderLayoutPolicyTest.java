package com.yu4032.olaunchermod;

import org.junit.Test;
import static org.junit.Assert.*;

public class FolderLayoutPolicyTest {
    @Test public void enoughRoomKeepsRequestedColumnsAndNativeRows() {
        var grid = FolderLayoutPolicy.fit(5, 4, 4, 90, 100, 8, 10, 500, 440, 70);
        assertEquals(new FolderLayoutPolicy.Grid(5, 4, 90, 100), grid);
        assertEquals(20, grid.capacity());
        assertEquals(2, grid.visibleRows(6));
        assertEquals(4, grid.visibleRows(21));
        assertEquals(1, grid.visibleRows(0));
    }

    @Test public void narrowerViewportReducesColumnsAndPagesEarlier() {
        var grid = FolderLayoutPolicy.fit(8, 6, 5, 90, 100, 8, 10, 300, 220, 70);
        assertEquals(new FolderLayoutPolicy.Grid(3, 2, 90, 100), grid);
        assertEquals(6, grid.capacity());
    }

    @Test public void nativePreferenceStillRespectsTheSafeWidth() {
        var grid = FolderLayoutPolicy.fit(0, 6, 4, 90, 100, 8, 10, 238, 440, 70);
        assertEquals(new FolderLayoutPolicy.Grid(3, 4, 74, 100), grid);
        assertTrue(grid.columns() * grid.cellWidth() + (grid.columns() - 1) * 8 <= 238);
        assertNull(FolderLayoutPolicy.fit(0, 6, 4, 90, 100, 8, 10, 0, 440, 70));
    }

    @Test public void safeEdgesAndPositionKeepThePanelInsideTheViewport() {
        assertEquals(16, FolderLayoutPolicy.safeEdge(600, 16, 120));
        assertEquals(40, FolderLayoutPolicy.safeEdge(200, 64, 120));
        assertEquals(20, FolderLayoutPolicy.clampPosition(-10, 20, 380, 300));
        assertEquals(80, FolderLayoutPolicy.clampPosition(200, 20, 380, 300));
        assertEquals(50, FolderLayoutPolicy.clampPosition(50, 20, 380, 300));
    }
}
