package p028c4;

import android.annotation.TargetApi;
import android.os.SystemClock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c4.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C2665h {

    /* renamed from: a */
    public static final double f2191a = 1.0d / Math.pow(10.0d, 6.0d);

    /* renamed from: a */
    public static double m2130a(long j9) {
        return (m2131b() - j9) * f2191a;
    }

    @TargetApi(17)
    /* renamed from: b */
    public static long m2131b() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
