package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ak */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31879ak {

    /* renamed from: a */
    private static volatile boolean f121954a;

    /* renamed from: a */
    private static void m128631a(Class<?> cls, Context context) {
        if (f121954a) {
            return;
        }
        try {
            f121954a = true;
            cls.getDeclaredMethod("InitEntry", Context.class).invoke(cls, context);
        } catch (Throwable th2) {
            AbstractC31818b.m128227a("mdid:load lib error " + th2);
        }
    }

    /* renamed from: a */
    public static boolean m128632a(Context context) {
        try {
            Class<?> clsM130597a = C32106r.m130597a(context, "com.bun.miitmdid.core.JLibrary");
            if (clsM130597a == null) {
                return false;
            }
            m128631a(clsM130597a, context);
            return true;
        } catch (Throwable th2) {
            AbstractC31818b.m128227a("mdid:check error " + th2);
            return false;
        }
    }
}
