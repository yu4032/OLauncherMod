package com.yu4032.olaunchermod;

/** Opt-in folder grid configuration. Missing/invalid configuration preserves native layout. */
final class FolderLayoutConfig {
    static final String FILE_NAME = "launcher_folder_layout";
    static final FolderLayoutConfig DEFAULT = new FolderLayoutConfig(false, 0, 16);

    private final boolean enabled;
    private final int columns;
    private final int edgeDp;

    FolderLayoutConfig(boolean enabled, int columns, int edgeDp) {
        this.enabled = enabled;
        this.columns = clamp(columns, 0, 8);
        this.edgeDp = clamp(edgeDp, 0, 64);
    }

    boolean enabled() { return enabled; }
    int columns() { return columns; }
    int edgeDp() { return edgeDp; }

    String serialize() {
        return (enabled ? "1" : "0") + " " + columns + " " + edgeDp;
    }

    static FolderLayoutConfig fromConfig(String text) {
        if (text == null) return DEFAULT;
        String[] parts = text.trim().split("\\s+");
        if (parts.length != 3 || !(parts[0].equals("0") || parts[0].equals("1"))) return DEFAULT;
        try {
            int columns = Integer.parseInt(parts[1]);
            int edgeDp = Integer.parseInt(parts[2]);
            if (columns < 0 || columns > 8 || edgeDp < 0 || edgeDp > 64) return DEFAULT;
            return new FolderLayoutConfig(parts[0].equals("1"), columns, edgeDp);
        } catch (NumberFormatException ignored) {
            return DEFAULT;
        }
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
}
