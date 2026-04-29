package com.chaoxing.mobile.downloadcenter.download;

import android.content.Context;
import android.content.pm.PackageManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.downloadcenter.download.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12050h {
    /* renamed from: a */
    public static Object m46456a(Context context, String keyName) {
        return m46460e(context, keyName);
    }

    /* renamed from: b */
    public static Boolean m46457b(Context context, String keyName) {
        return (Boolean) m46460e(context, keyName);
    }

    /* renamed from: c */
    public static int m46458c(Context context, String keyName) {
        return ((Integer) m46460e(context, keyName)).intValue();
    }

    /* renamed from: d */
    public static String m46459d(Context context, String keyName) {
        return (String) m46460e(context, keyName);
    }

    /* renamed from: e */
    public static Object m46460e(Context context, String keyName) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.get(keyName);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }
}
