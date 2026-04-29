package com.chaoxing.android.file;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FileDirectory implements Serializable {
    private File directory;

    public FileDirectory(@NonNull File dir) {
        this.directory = dir;
    }

    @NonNull
    public FileDirectory createDirectory(@NonNull String child) {
        return new FileDirectory(this, child);
    }

    @NonNull
    public File getDirectory() {
        if (!this.directory.exists()) {
            this.directory.mkdirs();
        }
        return this.directory;
    }

    public FileDirectory(@NonNull FileDirectory parent, @NonNull String child) {
        this.directory = new File(parent.getDirectory(), child);
    }
}
