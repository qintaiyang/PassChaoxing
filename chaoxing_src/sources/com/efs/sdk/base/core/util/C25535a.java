package com.efs.sdk.base.core.util;

import android.content.Context;
import et.C32902c;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25535a {

    /* renamed from: a */
    private static String f97265a = "efs";

    /* renamed from: b */
    private static File f97266b;

    /* renamed from: a */
    public static void m104372a(String str) {
        f97265a = str;
    }

    /* renamed from: a */
    public static File m104370a(Context context) {
        File dir = context.getDir(f97265a, 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir;
    }

    /* renamed from: c */
    public static File m104374c(Context context, String str) {
        return new File(m104381j(context, str), "efs_flow");
    }

    /* renamed from: j */
    private static File m104381j(Context context, String str) {
        if (f97266b == null) {
            synchronized (C25535a.class) {
                try {
                    if (f97266b == null) {
                        f97266b = m104370a(context);
                    }
                } finally {
                }
            }
        }
        File file = new File(f97266b, str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: b */
    public static File m104373b(Context context, String str) {
        return new File(m104381j(context, str), "efs_config");
    }

    /* renamed from: d */
    public static File m104375d(Context context, String str) {
        File file = new File(m104381j(context, str), "ready");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: e */
    public static File m104376e(Context context, String str) {
        File file = new File(m104381j(context, str), "ready_codelog");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: f */
    public static File m104377f(Context context, String str) {
        File file = new File(m104375d(context, str), String.valueOf(ProcessUtil.myPid()));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: g */
    public static File m104378g(Context context, String str) {
        File file = new File(m104376e(context, str), String.valueOf(ProcessUtil.myPid()));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: h */
    public static File m104379h(Context context, String str) {
        File file = new File(m104381j(context, str), C32902c.c.f126783a);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: i */
    public static File m104380i(Context context, String str) {
        File file = new File(m104381j(context, str), "upload_codelog");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: a */
    public static File m104371a(Context context, String str) {
        return new File(m104381j(context, str), "efs_cst");
    }
}
