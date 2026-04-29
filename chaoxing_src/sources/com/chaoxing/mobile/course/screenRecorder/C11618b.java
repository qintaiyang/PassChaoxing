package com.chaoxing.mobile.course.screenRecorder;

import android.text.TextUtils;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.screenRecorder.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11618b {
    /* renamed from: a */
    public static boolean m44760a(File file, boolean z11) {
        boolean z12 = false;
        if (file == null) {
            return false;
        }
        if (!file.isDirectory()) {
            return file.delete();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles.length > 0) {
            boolean zM44760a = false;
            for (File file2 : fileArrListFiles) {
                zM44760a = m44760a(file2, true);
                if (!zM44760a) {
                    return zM44760a;
                }
            }
            z12 = zM44760a;
        }
        return z11 ? file.delete() : z12;
    }

    /* renamed from: b */
    public static boolean m44761b(String path) {
        return m44762c(path, false);
    }

    /* renamed from: c */
    public static boolean m44762c(String path, boolean deleteParent) {
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        File file = new File(path);
        if (!file.exists()) {
            return true;
        }
        return m44760a(file, deleteParent);
    }
}
