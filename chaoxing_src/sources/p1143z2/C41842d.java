package p1143z2;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z2.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41842d {

    /* renamed from: a */
    public static final String f151869a = "IP_";

    /* renamed from: b */
    public static boolean f151870b;

    /* renamed from: a */
    public static void m169220a(String str, String str2) {
        if (f151870b) {
            Log.d(f151869a + str, str2);
        }
    }

    /* renamed from: b */
    public static void m169221b(String str, String str2, Throwable th2) {
        if (f151870b) {
            Log.d(f151869a + str, str2, th2);
        }
    }

    /* renamed from: c */
    public static void m169222c(String str, String str2) {
        if (f151870b) {
            Log.e(f151869a + str, str2);
        }
    }

    /* renamed from: d */
    public static void m169223d(String str, String str2, Throwable th2) {
        if (f151870b) {
            Log.e(f151869a + str, str2, th2);
        }
    }

    /* renamed from: e */
    public static void m169224e(String str, String str2) {
        if (f151870b) {
            Log.i(f151869a + str, str2);
        }
    }

    /* renamed from: f */
    public static void m169225f(String str, String str2, Throwable th2) {
        if (f151870b) {
            Log.i(f151869a + str, str2, th2);
        }
    }

    /* renamed from: g */
    public static void m169226g(boolean z11) {
        f151870b = z11;
    }
}
