package com.chaoxing.mobile.note;

import android.annotation.SuppressLint;
import java.io.File;
import java.io.FileFilter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17384r implements FileFilter {

    /* renamed from: a */
    public long f62335a = 52428800;

    @SuppressLint({"DefaultLocale"})
    /* renamed from: a */
    public static boolean m67683a(File file) {
        if (!file.getAbsolutePath().toLowerCase().endsWith(".mp4") && !file.getAbsolutePath().toLowerCase().endsWith(".3gp") && !file.getAbsolutePath().toLowerCase().endsWith(".flv")) {
            return false;
        }
        return true;
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        if (file.isFile()) {
            if (m67683a(file) && file.length() > 0) {
                return true;
            }
            return false;
        }
        if (file.isDirectory()) {
            return true;
        }
        return false;
    }
}
