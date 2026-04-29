package com.xiaomi.push;

import android.os.Build;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32098k {

    /* renamed from: a */
    private static long f123793a;

    /* renamed from: a */
    private static String f123794a;

    /* renamed from: a */
    public static synchronized String m130575a() {
        String str;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (Math.abs(jCurrentTimeMillis - f123793a) > 86400000) {
                f123793a = jCurrentTimeMillis;
                f123794a = Build.MODEL;
            }
            str = f123794a;
            if (str == null) {
                str = "";
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return str;
    }
}
