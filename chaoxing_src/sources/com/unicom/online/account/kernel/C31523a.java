package com.unicom.online.account.kernel;

import android.util.Log;

/* renamed from: com.unicom.online.account.kernel.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31523a {

    /* renamed from: a */
    private static boolean f120966a;

    /* renamed from: a */
    public static void m127307a(Exception exc) {
        if (f120966a) {
            exc.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m127308a(String str) {
        if (f120966a) {
            Log.i("uniaccount", "6.3.0 ".concat(String.valueOf(str)));
        }
    }

    /* renamed from: b */
    public static void m127310b(String str) {
        Log.e("uniaccount", "6.3.0 ".concat(String.valueOf(str)));
    }

    /* renamed from: a */
    public static void m127309a(boolean z11) {
        f120966a = z11;
    }
}
