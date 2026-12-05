package com.yu4032.olaunchermod;

/** Geometry of the Dock backdrop only; icon layout and touch bounds stay native. */
record DockGeometry(boolean enabled, int landscapeWidth, int landscapeHeight,
        int portraitWidth, int portraitHeight) {
    static final String FILE_NAME = "launcher_dock_geometry";
    static final int LIMIT = 120;
    static final int HEIGHT_LIMIT = 600;
    static final DockGeometry DEFAULT = new DockGeometry(true, 0, 0, 0, 0);
    static final DockGeometry NATIVE = DEFAULT.withEnabled(false);
    private static final int STEPS = 24;
    private static final float[][] CORNER = new float[STEPS + 1][2];
    static {
        for (int i = 0; i <= STEPS; i++) {
            double theta = Math.PI * i / (2 * STEPS);
            CORNER[i][0] = i == 0 ? 0 : (float) Math.pow(Math.sin(theta), 0.5);
            CORNER[i][1] = i == STEPS ? 0 : (float) Math.pow(Math.cos(theta), 0.5);
        }
    }

    DockGeometry {
        for (int w : new int[]{landscapeWidth, portraitWidth}) {
            if (w < -LIMIT || w > LIMIT) throw new IllegalArgumentException("Dock width offset out of range");
        }
        for (int h : new int[]{landscapeHeight, portraitHeight}) {
            if (h < -LIMIT || h > HEIGHT_LIMIT) throw new IllegalArgumentException("Dock height offset out of range");
        }
    }

    static DockGeometry parse(String text) {
        if (text == null || text.isBlank()) return DEFAULT;
        String[] p = text.trim().split("\\s+");
        if (p.length != 5 || !(p[0].equals("0") || p[0].equals("1"))) {
            throw new IllegalArgumentException("invalid Dock geometry");
        }
        return new DockGeometry(p[0].equals("1"), Integer.parseInt(p[1]), Integer.parseInt(p[2]),
                Integer.parseInt(p[3]), Integer.parseInt(p[4]));
    }

    String serialize() {
        return (enabled ? 1 : 0) + " " + landscapeWidth + " " + landscapeHeight
                + " " + portraitWidth + " " + portraitHeight;
    }

    int width(boolean portrait) { return portrait ? portraitWidth : landscapeWidth; }
    int height(boolean portrait) { return portrait ? portraitHeight : landscapeHeight; }
    DockGeometry withEnabled(boolean value) {
        return new DockGeometry(value, landscapeWidth, landscapeHeight, portraitWidth, portraitHeight);
    }
    DockGeometry withSize(boolean portrait, int width, int height) {
        return portrait ? new DockGeometry(enabled, landscapeWidth, landscapeHeight, width, height)
                : new DockGeometry(enabled, width, height, portraitWidth, portraitHeight);
    }

    // Fit the whole interval into the host. Prefer keeping the native center.
    static Span fit(float start, float end, int offsetDp, float density, float hostStart, float hostEnd) {
        float available = hostEnd - hostStart;
        if (!(available > 0) || !(end > start)) return new Span(start, end);
        float nativeSize = end - start;
        float min = Math.min(nativeSize, 32f * density);
        float size = Math.min(available, Math.max(min, nativeSize + offsetDp * density));
        float newStart = Math.max(hostStart, Math.min(hostEnd - size, (start + end - size) / 2f));
        return new Span(newStart, newStart + size);
    }

    record Span(float start, float end) {}

    interface PointSink { void point(float x, float y); }
    static void contour(float left, float top, float right, float bottom, PointSink sink) {
        float radius = Math.min(right - left, bottom - top) * 0.48f;
        for (int corner = 0; corner < 4; corner++) {
            for (float[] xy : CORNER) {
                float x = xy[0] * radius, y = xy[1] * radius;
                switch (corner) {
                    case 0 -> sink.point(right - radius + x, top + radius - y);
                    case 1 -> sink.point(right - radius + y, bottom - radius + x);
                    case 2 -> sink.point(left + radius - x, bottom - radius + y);
                    default -> sink.point(left + radius - y, top + radius - x);
                }
            }
        }
    }
}
