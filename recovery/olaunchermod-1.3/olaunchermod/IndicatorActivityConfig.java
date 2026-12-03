package com.yu4032.olaunchermod;

import com.android.tools.r8.RecordTag;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
public final class IndicatorActivityConfig extends RecordTag {
    private static final String ASSISTANT_ACTION = "heytap.intent.action.NEW_AI_CHAT_HOME_ENTRANCE";
    private static final String ASSISTANT_PACKAGE = "com.heytap.speechassist";
    private static final String CLASS_SEGMENT = "[\\p{L}$_][\\p{L}\\p{N}$_]*";
    static final String FILE_NAME = "launcher_indicator_activity";
    private static final String PACKAGE_SEGMENT = "[A-Za-z_][A-Za-z0-9_]*";
    private final String component;
    private final boolean enabled;
    static final IndicatorActivityConfig DEFAULT = new IndicatorActivityConfig(false, "");
    private static final Pattern COMPONENT = Pattern.compile("[A-Za-z_][A-Za-z0-9_]*(?:\\.[A-Za-z_][A-Za-z0-9_]*)*/\\.?[\\p{L}$_][\\p{L}\\p{N}$_]*(?:\\.[\\p{L}$_][\\p{L}\\p{N}$_]*)*");

    private /* synthetic */ boolean $record$equals(Object obj) {
        if (!(obj instanceof IndicatorActivityConfig)) {
            return false;
        }
        IndicatorActivityConfig indicatorActivityConfig = (IndicatorActivityConfig) obj;
        return this.enabled == indicatorActivityConfig.enabled && Objects.equals(this.component, indicatorActivityConfig.component);
    }

    private /* synthetic */ Object[] $record$getFieldsAsObjects() {
        return new Object[]{Boolean.valueOf(this.enabled), this.component};
    }

    public String component() {
        return this.component;
    }

    public boolean enabled() {
        return this.enabled;
    }

    public final boolean equals(Object o) {
        return $record$equals(o);
    }

    public final int hashCode() {
        return IndicatorActivityConfig$$ExternalSyntheticRecord0.m(this.enabled, this.component);
    }

    public final String toString() {
        return IconReplacementConfig$$ExternalSyntheticRecord0.m($record$getFieldsAsObjects(), IndicatorActivityConfig.class, "enabled;component");
    }

    public IndicatorActivityConfig(boolean enabled, String component) {
        if (component != null && (!component.isEmpty() ? validComponent(component) : !enabled)) {
            this.enabled = enabled;
            this.component = component;
            return;
        }
        throw new IllegalArgumentException("Invalid indicator activity component");
    }

    static boolean validComponent(String component) {
        return component.length() <= 1024 && COMPONENT.matcher(component).matches();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    static IndicatorActivityConfig parse(String raw) {
        if (raw == null || raw.length() > 1026) {
            return DEFAULT;
        }
        String[] parts = raw.trim().split(" +", 2);
        if (parts.length != 2 || !validComponent(parts[1])) {
            return DEFAULT;
        }
        switch (parts[0]) {
            case "1":
                return new IndicatorActivityConfig(true, parts[1]);
            case "0":
                return new IndicatorActivityConfig(false, parts[1]);
            default:
                return DEFAULT;
        }
    }

    String serialize() {
        if (this.component.isEmpty()) {
            return "0";
        }
        return (this.enabled ? "1 " : "0 ") + this.component;
    }

    String targetFor(String action, String packageName) {
        if (this.enabled && ASSISTANT_ACTION.equals(action) && ASSISTANT_PACKAGE.equals(packageName)) {
            return this.component;
        }
        return null;
    }
}
