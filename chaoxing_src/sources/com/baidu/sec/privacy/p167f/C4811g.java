package com.baidu.sec.privacy.p167f;

import com.baidu.sec.privacy.p163b.C4797b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.f.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4811g {
    /* renamed from: a */
    public static String m13637a(String str, String str2) {
        try {
            Class clsMo13498a = C4797b.m13501a(C4797b.m13500a()).mo13498a(C4811g.class.getClassLoader(), "android.os.SystemProperties");
            if (clsMo13498a == null) {
                return str2;
            }
            return (String) clsMo13498a.getMethod("get", String.class).invoke(clsMo13498a, str);
        } catch (Throwable th) {
            C4807c.m13589a(th);
            return str2;
        }
    }
}
