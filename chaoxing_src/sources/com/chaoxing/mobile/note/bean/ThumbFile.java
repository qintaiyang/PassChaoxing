package com.chaoxing.mobile.note.bean;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.io.File;
import java.net.URI;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ThumbFile extends File {
    private Bitmap bitmap;

    public ThumbFile(@NonNull String pathname) {
        super(pathname);
    }

    public ThumbFile(String parent, @NonNull String child) {
        super(parent, child);
    }

    public Bitmap getBitmap() {
        return this.bitmap;
    }

    public void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public ThumbFile(File parent, @NonNull String child) {
        super(parent, child);
    }

    public ThumbFile(@NonNull URI uri) {
        super(uri);
    }
}
