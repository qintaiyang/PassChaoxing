package com.danikula.videocache;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.danikula.videocache.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25478t {

    /* renamed from: a */
    public static String f97082a = "video/subtitle";

    /* renamed from: b */
    public static String f97083b = "video/cache";

    /* renamed from: c */
    public static final String f97084c = "video-cache";

    /* renamed from: b */
    public static File m104233b(Context context) {
        return new File(m104232a(context, true), f97084c);
    }

    /* renamed from: c */
    public static File m104234c(Context context) {
        return ("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) ? context.getExternalCacheDir() : context.getCacheDir();
    }

    /* renamed from: a */
    public static File m104232a(Context context, boolean z11) {
        return m104234c(context);
    }

    /* renamed from: d */
    public static String m104235d(Context context) {
        File fileM104234c = m104234c(context);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(fileM104234c.getPath());
        String str = File.separator;
        sb2.append(str);
        sb2.append(f97082a);
        sb2.append(str);
        return sb2.toString();
    }

    /* renamed from: e */
    public static String m104236e(Context context) {
        File fileM104234c = m104234c(context);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(fileM104234c.getPath());
        String str = File.separator;
        sb2.append(str);
        sb2.append(f97083b);
        sb2.append(str);
        return sb2.toString();
    }
}
