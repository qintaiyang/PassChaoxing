package p498ct;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ct.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32299a {

    /* renamed from: a */
    public static final String f124750a = "MethodTimerLogUtil";

    /* renamed from: b */
    public static final int f124751b = 50;

    /* renamed from: a */
    public static void m131643a(String method, long cost) {
        if (cost >= 50) {
            Log.d(f124750a, "source:" + method + " cost:" + cost + "ms thread:" + Thread.currentThread().getName());
        }
    }
}
