package com.umeng.p465ut.p470b.p471a.p472a;

import com.umeng.p465ut.p466a.p469c.C31510e;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ut.b.a.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31515e {
    public static String get(String str, String str2) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(C40592d.f148095f, String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e11) {
            C31510e.m127267b("", e11, new Object[0]);
            return str2;
        }
    }
}
