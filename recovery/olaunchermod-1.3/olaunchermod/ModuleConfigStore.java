package com.yu4032.olaunchermod;

import com.android.tools.r8.RecordTag;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: OLauncherMod-1.3.apk!classes3.dex */
final class ModuleConfigStore {
    static final String DEFAULT_CE_DIR = "/data/user/0/com.android.launcher/files";
    static final String DEFAULT_DE_DIR = "/data/user_de/0/com.android.launcher/files";
    static final String DOCK_FILE = "launcher_dock_offset";
    static final String GRID_FILE = "launcher_grid";
    static final String INDICATOR_FILE = "launcher_indicator_activity";
    static final String LEGACY_EXTERNAL_DIR = "/storage/emulated/0/Android/data/com.android.launcher/files";
    static final String MARGINS_FILE = "launcher_workspace_margins";
    private final File primaryDir;
    private final List<File> searchDirs;

    static final class ReadResult extends RecordTag {
        private final IOException error;
        private final String line;
        private final File sourceFile;
        private final boolean storageReady;

        private /* synthetic */ boolean $record$equals(Object obj) {
            if (!(obj instanceof ReadResult)) {
                return false;
            }
            ReadResult readResult = (ReadResult) obj;
            return this.storageReady == readResult.storageReady && Objects.equals(this.line, readResult.line) && Objects.equals(this.sourceFile, readResult.sourceFile) && Objects.equals(this.error, readResult.error);
        }

        private /* synthetic */ Object[] $record$getFieldsAsObjects() {
            return new Object[]{this.line, this.sourceFile, Boolean.valueOf(this.storageReady), this.error};
        }

        ReadResult(String line, File sourceFile, boolean storageReady, IOException error) {
            this.line = line;
            this.sourceFile = sourceFile;
            this.storageReady = storageReady;
            this.error = error;
        }

        public final boolean equals(Object o) {
            return $record$equals(o);
        }

        public IOException error() {
            return this.error;
        }

        public final int hashCode() {
            return ModuleConfigStore$ReadResult$$ExternalSyntheticRecord0.m(this.storageReady, this.line, this.sourceFile, this.error);
        }

        public String line() {
            return this.line;
        }

        public File sourceFile() {
            return this.sourceFile;
        }

        public boolean storageReady() {
            return this.storageReady;
        }

        public final String toString() {
            return IconReplacementConfig$$ExternalSyntheticRecord0.m($record$getFieldsAsObjects(), ReadResult.class, "line;sourceFile;storageReady;error");
        }
    }

    ModuleConfigStore(File primaryDir, List<File> searchDirs) {
        this.primaryDir = primaryDir;
        Set<File> ordered = new LinkedHashSet<>();
        if (primaryDir != null) {
            ordered.add(primaryDir);
        }
        if (searchDirs != null) {
            for (File dir : searchDirs) {
                if (dir != null) {
                    ordered.add(dir);
                }
            }
        }
        this.searchDirs = Collections.unmodifiableList(new ArrayList(ordered));
    }

    static ModuleConfigStore defaults() {
        return forApplicationInfo(null, null);
    }

    static ModuleConfigStore forApplicationInfo(String deviceProtectedDataDir, String dataDir) {
        File deDir;
        File ceDir;
        if (deviceProtectedDataDir != null && !deviceProtectedDataDir.isEmpty()) {
            deDir = new File(deviceProtectedDataDir, "files");
        } else {
            deDir = new File(DEFAULT_DE_DIR);
        }
        if (dataDir != null && !dataDir.isEmpty()) {
            ceDir = new File(dataDir, "files");
        } else {
            ceDir = new File(DEFAULT_CE_DIR);
        }
        File extDir = new File("/storage/emulated/0/Android/data/com.android.launcher/files");
        List<File> dirs = new ArrayList<>(3);
        dirs.add(deDir);
        dirs.add(ceDir);
        dirs.add(extDir);
        return new ModuleConfigStore(deDir, dirs);
    }

    List<File> searchDirs() {
        return this.searchDirs;
    }

    File primaryDir() {
        return this.primaryDir;
    }

    ReadResult readFirstLine(String fileName) {
        boolean allTiersAccessible = true;
        IOException lastError = null;
        for (File dir : this.searchDirs) {
            File candidate = new File(dir, fileName);
            try {
                BufferedReader reader = new BufferedReader(new FileReader(candidate));
                try {
                    String line = reader.readLine();
                    if (line != null && this.primaryDir != null && !dir.equals(this.primaryDir)) {
                        mirrorToPrimary(fileName, line);
                    }
                    ReadResult readResult = new ReadResult(line, candidate, true, null);
                    reader.close();
                    return readResult;
                } catch (Throwable th) {
                    try {
                        reader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException e) {
                if (!isDirectoryAccessible(dir)) {
                    allTiersAccessible = false;
                }
            } catch (IOException error) {
                allTiersAccessible = false;
                lastError = error;
            }
        }
        return new ReadResult(null, null, allTiersAccessible, lastError);
    }

    static boolean isDirectoryAccessible(File dir) {
        if (dir == null) {
            return false;
        }
        if (dir.isDirectory() && dir.canRead()) {
            return true;
        }
        File parent = dir.getParentFile();
        return parent != null && parent.isDirectory() && parent.canRead();
    }

    private void mirrorToPrimary(String fileName, String line) {
        if (this.primaryDir == null) {
            return;
        }
        File temp = null;
        try {
            if (this.primaryDir.isDirectory() || this.primaryDir.mkdirs()) {
                File target = new File(this.primaryDir, fileName);
                if (target.isFile()) {
                    return;
                }
                File temp2 = File.createTempFile("." + fileName + ".", ".tmp", this.primaryDir);
                FileOutputStream out = new FileOutputStream(temp2);
                try {
                    out.write((line + "\n").getBytes(StandardCharsets.UTF_8));
                    out.getFD().sync();
                    out.close();
                    if (!temp2.renameTo(target)) {
                        temp2.delete();
                    }
                } catch (Throwable th) {
                    try {
                        out.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (IOException | SecurityException e) {
            if (0 != 0) {
                temp.delete();
            }
        }
    }
}
