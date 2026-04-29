package com.heytap.mcssdk.utils;

import uz.C40592d;

/* renamed from: com.heytap.mcssdk.utils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27121a {

    /* renamed from: a */
    private static final String f102153a = "file";

    /* renamed from: b */
    private static final String f102154b = "ro.crypto.type";

    /* renamed from: a */
    private static String m109163a(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod(C40592d.f148095f, String.class).invoke(null, str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m109164a() {
        return "file".equals(m109163a(f102154b));
    }
}
