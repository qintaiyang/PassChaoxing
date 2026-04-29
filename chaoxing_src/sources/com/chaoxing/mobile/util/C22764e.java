package com.chaoxing.mobile.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22764e {

    /* renamed from: a */
    public static long f84134a;

    /* renamed from: b */
    public static Object f84135b;

    /* renamed from: a */
    public static synchronized boolean m91327a(Object tag) {
        return m91328b(tag, 500L);
    }

    /* renamed from: b */
    public static synchronized boolean m91328b(Object tag, long millis) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (f84135b == tag && jCurrentTimeMillis - f84134a < millis) {
            return true;
        }
        f84135b = tag;
        f84134a = jCurrentTimeMillis;
        return false;
    }
}
