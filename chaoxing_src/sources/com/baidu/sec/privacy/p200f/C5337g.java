package com.baidu.sec.privacy.p200f;

import com.baidu.sec.privacy.p196b.C5323b;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.f.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5337g {
    /* renamed from: a */
    public static String m16918a(String str, String str2) {
        try {
            Class clsMo16779a = C5323b.m16782a(C5323b.m16781a()).mo16779a(C5337g.class.getClassLoader(), "android.os.SystemProperties");
            if (clsMo16779a == null) {
                return str2;
            }
            return (String) clsMo16779a.getMethod(C40592d.f148095f, String.class).invoke(clsMo16779a, str);
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
            return str2;
        }
    }
}
