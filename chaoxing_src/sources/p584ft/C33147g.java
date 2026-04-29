package p584ft;

import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ft.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33147g {

    /* renamed from: a */
    public static long f127412a;

    /* renamed from: b */
    public static long f127413b;

    /* renamed from: c */
    public static long f127414c;

    /* renamed from: d */
    public static String f127415d;

    /* renamed from: e */
    public static Object f127416e;

    /* renamed from: a */
    public static synchronized boolean m134600a() {
        return m134601b(100L);
    }

    /* renamed from: b */
    public static synchronized boolean m134601b(long millis) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f127412a < millis) {
            return true;
        }
        f127412a = jCurrentTimeMillis;
        return false;
    }

    /* renamed from: c */
    public static synchronized boolean m134602c(Object tag) {
        return m134603d(tag, 300L);
    }

    /* renamed from: d */
    public static synchronized boolean m134603d(Object tag, long millis) {
        if (tag != f127416e) {
            f127412a = System.currentTimeMillis();
            f127416e = tag;
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f127412a < millis) {
            f127412a = jCurrentTimeMillis;
            return true;
        }
        f127412a = jCurrentTimeMillis;
        return false;
    }

    /* renamed from: e */
    public static synchronized boolean m134604e(String tag) {
        return m134605f(tag, 200L);
    }

    /* renamed from: f */
    public static synchronized boolean m134605f(String tag, long millis) {
        if (!C26117w.m106852d(tag, f127415d)) {
            f127414c = System.currentTimeMillis();
            return false;
        }
        f127415d = tag;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f127414c < millis) {
            return true;
        }
        f127414c = jCurrentTimeMillis;
        return false;
    }

    /* renamed from: g */
    public static synchronized boolean m134606g(long millis) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f127413b < millis) {
            return true;
        }
        f127413b = jCurrentTimeMillis;
        return false;
    }
}
