package com.yu4032.olaunchermod;

import java.util.ArrayList;
import org.junit.Test;
import static org.junit.Assert.*;

public class DockGeometryTest {
    @Test public void configurationRoundTripsWithIndependentOrientations() {
        DockGeometry config = DockGeometry.DEFAULT.withSize(false, 32, -12)
                .withSize(true, -8, 24).withEnabled(false);
        assertEquals(config, DockGeometry.parse(config.serialize()));
        assertEquals(32, config.width(false));
        assertEquals(24, config.height(true));
        assertEquals(DockGeometry.DEFAULT, DockGeometry.parse(""));
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsOffsetsOutOfRange() { DockGeometry.parse("1 121 0 0 0"); }

    @Test
    public void allowsExpandedPositiveHeightWithinDragLayer() {
        DockGeometry config = DockGeometry.DEFAULT.withSize(false, 0, 300).withSize(true, 0, 600);
        assertEquals(config, DockGeometry.parse(config.serialize()));
        assertEquals(300, config.height(false));
        assertEquals(600, config.height(true));
        // Growing past Hotseat's 252px height is allowed up to DragLayer's height (1904px).
        DockGeometry.Span expanded = DockGeometry.fit(0, 252, 200, 3, -1608, 296);
        assertEquals(new DockGeometry.Span(-556, 296), expanded);
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsUnknownSwitchValue() { DockGeometry.parse("2 0 0 0 0"); }

    @Test public void resizingPreservesCenterAndFitsWithinHost() {
        assertEquals(new DockGeometry.Span(40, 160), DockGeometry.fit(50, 150, 10, 2, 0, 200));
        assertEquals(new DockGeometry.Span(40, 60), DockGeometry.fit(40, 60, -120, 1, 0, 100));
        assertEquals(new DockGeometry.Span(0, 200), DockGeometry.fit(50, 150, 100, 2, 0, 200));
    }

    @Test public void contourStaysInBoundsAndIsCentrallySymmetric() {
        var points = new ArrayList<float[]>();
        DockGeometry.contour(10, 20, 230, 100, (x, y) -> points.add(new float[]{x, y}));
        assertFalse(points.isEmpty());
        for (int i = 0; i < points.size(); i++) {
            var p = points.get(i);
            var q = points.get((i + points.size() / 2) % points.size());
            assertTrue(p[0] >= 10 && p[0] <= 230 && p[1] >= 20 && p[1] <= 100);
            assertEquals(240, p[0] + q[0], 0.001f);
            assertEquals(120, p[1] + q[1], 0.001f);
        }
    }
}
