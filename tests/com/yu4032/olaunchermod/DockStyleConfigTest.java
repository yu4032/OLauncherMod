package com.yu4032.olaunchermod;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class DockStyleConfigTest {
    @Test
    public void roundTripsSerializedConfig() {
        DockStyleConfig cfg = new DockStyleConfig(
                14, -6, false, 4, 140, -8, true, 0xCC2564D8);
        DockStyleConfig parsed = DockStyleConfig.parse(cfg.serialize());
        assertEquals(cfg, parsed);
        assertFalse(parsed.isDefault());
        assertEquals(14, parsed.spacingDp(false));
        assertEquals(-6, parsed.spacingDp(true));
        assertEquals(12, parsed.resolvedDividerWidthPx(6, 3.0f));
        assertEquals(140, parsed.resolvedDividerHeightPx(100));
        assertEquals(-24, parsed.resolvedDividerOffsetYPx(3.0f));
    }

    @Test
    public void clampsOutOfRangeFields() {
        DockStyleConfig cfg = new DockStyleConfig(
                999, -999, true, 99, 500, -100, false, 0);
        assertEquals(DockStyleConfig.MAX_SPACING_DP, cfg.landscapeSpacingDp());
        assertEquals(DockStyleConfig.MIN_SPACING_DP, cfg.portraitSpacingDp());
        assertEquals(DockStyleConfig.MAX_DIVIDER_WIDTH_DP, cfg.dividerWidthDp());
        assertEquals(DockStyleConfig.MAX_DIVIDER_HEIGHT_PERCENT, cfg.dividerHeightPercent());
        assertEquals(-DockStyleConfig.MAX_DIVIDER_OFFSET_Y_DP, cfg.dividerOffsetYDp());
    }

    @Test
    public void adjustsIconPaddingAndClampsToScreenWidth() {
        DockStyleConfig widen = DockStyleConfig.DEFAULT.withSpacing(false, 12);
        // +12dp * 3.0 = +36px total -> +18px per side on native 16px
        float expanded = widen.adjustedIconPaddingHor(
                16f, 170f, 8, 2, 6, 0, 3040, false, 3.0f);
        assertEquals(34f, expanded, 0.01f);

        // Extreme spacing on narrow screen clamps to fit screenWidthPx
        DockStyleConfig huge = DockStyleConfig.DEFAULT.withSpacing(false, 60);
        float clamped = huge.adjustedIconPaddingHor(
                16f, 170f, 8, 2, 6, 0, 1904, false, 3.0f);
        float totalWidth = 8 * (170f + 2 * clamped) + 2 * (6 + 2 * clamped) + 2 * clamped;
        assertTrue(totalWidth <= 1904.1f);
        assertTrue(clamped >= 0f);
    }

    @Test
    public void negativeSpacingNeverProducesNegativePadding() {
        DockStyleConfig tight = DockStyleConfig.DEFAULT.withSpacing(true, -20);
        float result = tight.adjustedIconPaddingHor(
                12f, 170f, 6, 1, 6, 0, 1904, true, 3.0f);
        assertEquals(0f, result, 0.001f);
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsMalformedConfig() {
        DockStyleConfig.parse("1 2 3");
    }
}
