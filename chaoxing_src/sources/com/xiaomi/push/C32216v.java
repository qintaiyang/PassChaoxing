package com.xiaomi.push;

import android.util.Log;
import com.liulishuo.okdownload.core.download.C28841g;
import java.io.File;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32216v {

    /* renamed from: a */
    private static final HashMap<String, String> f124255a;

    /* renamed from: a */
    public static long m131246a(File file) {
        long jM131246a = 0;
        try {
            File[] fileArrListFiles = file.listFiles();
            for (int i11 = 0; i11 < fileArrListFiles.length; i11++) {
                jM131246a += fileArrListFiles[i11].isDirectory() ? m131246a(fileArrListFiles[i11]) : fileArrListFiles[i11].length();
            }
            return jM131246a;
        } catch (Exception e11) {
            Log.e("FileUtils", "Get folder size error: " + e11.getMessage());
            return jM131246a;
        }
    }

    static {
        HashMap<String, String> map = new HashMap<>();
        f124255a = map;
        map.put("FFD8FF", "jpg");
        map.put("89504E47", "png");
        map.put("47494638", "gif");
        map.put("474946", "gif");
        map.put("424D", "bmp");
    }

    /* renamed from: a */
    public static boolean m131247a(File file) {
        long length;
        if (file == null) {
            return false;
        }
        try {
            if (!file.exists()) {
                return true;
            }
            if (file.isDirectory()) {
                length = m131246a(file);
            } else {
                length = file.length();
            }
            return length < C28841g.f108548g;
        } catch (Exception e11) {
            Log.e("FileUtils", "Check if internal file can be written error :" + e11.getMessage());
            return false;
        }
    }
}
