package com.yu4032.olaunchermod;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class GestureBarConfigTest {
    @Test
    public void roundTripsSerializedConfig() {
        GestureBarConfig cfg = new GestureBarConfig(true, 80, 0, 140, 5, -6);
        GestureBarConfig parsed = GestureBarConfig.parse(cfg.serialize());
        assertEquals(cfg, parsed);
        assertTrue(parsed.enabled());
        assertEquals(0.8f, parsed.alphaFactor(false), 0.001f);
        assertEquals(0.0f, parsed.alphaFactor(true), 0.001f);
    }

    @Test
    public void disabledConfigReturnsNativeValues() {
        GestureBarConfig cfg = new GestureBarConfig(false, 20, 0, 120, 6, 10);
        assertFalse(cfg.enabled());
        assertEquals(1.0f, cfg.alphaFactor(true), 0.001f);
        assertEquals(1.0f, cfg.alphaFactor(false), 0.001f);
        assertEquals(884, cfg.resolvedWidthPx(884, 3.0f));
        assertEquals(13, cfg.resolvedHeightPx(13, 3.0f));
        assertEquals(0, cfg.offsetYPx(3.0f));
    }

    @Test
    public void clampsOutOfRangeValues() {
        GestureBarConfig cfg = new GestureBarConfig(true, 150, -10, 999, 99, -99);
        assertEquals(100, cfg.appAlphaPercent());
        assertEquals(0, cfg.homeAlphaPercent());
        assertEquals(GestureBarConfig.MAX_WIDTH_DP, cfg.widthDp());
        assertEquals(GestureBarConfig.MAX_HEIGHT_DP, cfg.heightDp());
        assertEquals(-GestureBarConfig.OFFSET_LIMIT_DP, cfg.offsetYDp());
    }

    @Test
    public void zeroWidthAndHeightRetainNativeDimensions() {
        GestureBarConfig cfg = new GestureBarConfig(true, 100, 0, 0, 0, 4);
        assertEquals(884, cfg.resolvedWidthPx(884, 3.0f));
        assertEquals(13, cfg.resolvedHeightPx(13, 3.0f));
        assertEquals(12, cfg.offsetYPx(3.0f));
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsMalformedConfigLine() {
        GestureBarConfig.parse("1 100 0");
    }
}
