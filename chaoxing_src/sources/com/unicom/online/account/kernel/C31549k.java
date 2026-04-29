package com.unicom.online.account.kernel;

import android.content.Context;

/* renamed from: com.unicom.online.account.kernel.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31549k {

    /* renamed from: a */
    private static boolean f121084a;

    /* renamed from: a */
    public static boolean m127463a(Context context) {
        if (f121084a) {
            return true;
        }
        Long lM127474b = C31551m.m127474b(context, "success_limit_time");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (lM127474b == null) {
            C31551m.m127472a(context, "success_limit_time", Long.valueOf(jCurrentTimeMillis));
            return true;
        }
        if (jCurrentTimeMillis - lM127474b.longValue() > 600000) {
            C31551m.m127472a(context, "success_limit_time", Long.valueOf(jCurrentTimeMillis));
            C31551m.m127472a(context, "success_limit_count", (Long) 0L);
            return true;
        }
        Long lM127474b2 = C31551m.m127474b(context, "success_limit_count");
        if (lM127474b2 != null) {
            return lM127474b2.longValue() < 50;
        }
        C31551m.m127472a(context, "success_limit_count", (Long) 0L);
        return true;
    }

    /* renamed from: b */
    public static void m127464b(Context context) {
        long jLongValue;
        Long lM127474b = C31551m.m127474b(context, "success_limit_count");
        if (lM127474b == null) {
            jLongValue = 0;
        } else {
            jLongValue = lM127474b.longValue() + 1;
        }
        C31551m.m127472a(context, "success_limit_count", Long.valueOf(jLongValue));
    }
}
