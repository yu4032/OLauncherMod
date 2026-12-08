package com.yu4032.olaunchermod;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class IndicatorOffsetConfigTest {
    @Test
    public void parsesAndSerializesPerOrientation() {
        IndicatorOffsetConfig cfg = IndicatorOffsetConfig.parse("-12 24");
        assertEquals(-12, cfg.get(false));
        assertEquals(24, cfg.get(true));
        assertEquals("-12 24", cfg.serialize());
        assertFalse(cfg.isDefault());
        assertTrue(IndicatorOffsetConfig.DEFAULT.isDefault());
    }

    @Test
    public void adjustsBottomMarginWithinBounds() {
        IndicatorOffsetConfig cfg = IndicatorOffsetConfig.of(10, -20);
        // Positive dp moves indicator down (reduces bottomMargin), clamped at 0.
        assertEquals(70, cfg.adjustBottomMargin(100, 3.0f, 90, 1900, false));
        assertEquals(0, cfg.adjustBottomMargin(20, 3.0f, 90, 1900, false));
        // Negative dp moves indicator up (increases bottomMargin), clamped to container - height.
        assertEquals(160, cfg.adjustBottomMargin(100, 3.0f, 90, 1900, true));
        assertEquals(1810, cfg.adjustBottomMargin(1800, 3.0f, 90, 1900, true));
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsOutOfRange() {
        IndicatorOffsetConfig.of(301, 0);
    }
}
