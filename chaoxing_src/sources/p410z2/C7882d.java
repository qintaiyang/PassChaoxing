package p410z2;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z2.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7882d {

    /* renamed from: a */
    public static final String f24595a = "IP_";

    /* renamed from: b */
    public static boolean f24596b;

    /* renamed from: a */
    public static void m26032a(String str, String str2) {
        if (f24596b) {
            Log.d(f24595a + str, str2);
        }
    }

    /* renamed from: b */
    public static void m26033b(String str, String str2, Throwable th) {
        if (f24596b) {
            Log.d(f24595a + str, str2, th);
        }
    }

    /* renamed from: c */
    public static void m26034c(String str, String str2) {
        if (f24596b) {
            Log.e(f24595a + str, str2);
        }
    }

    /* renamed from: d */
    public static void m26035d(String str, String str2, Throwable th) {
        if (f24596b) {
            Log.e(f24595a + str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m26036e(String str, String str2) {
        if (f24596b) {
            Log.i(f24595a + str, str2);
        }
    }

    /* renamed from: f */
    public static void m26037f(String str, String str2, Throwable th) {
        if (f24596b) {
            Log.i(f24595a + str, str2, th);
        }
    }

    /* renamed from: g */
    public static void m26038g(boolean z9) {
        f24596b = z9;
    }
}
