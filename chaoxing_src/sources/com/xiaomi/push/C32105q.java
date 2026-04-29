package com.xiaomi.push;

import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32105q {
    /* renamed from: a */
    public static String m130594a(String str, String str2) {
        try {
            return (String) C32106r.m130597a(null, "android.os.SystemProperties").getMethod(C40592d.f148095f, String.class, String.class).invoke(null, str, str2);
        } catch (Exception e11) {
            AbstractC31818b.m128227a("SystemProperties.get: " + e11);
            return str2;
        }
    }
}
