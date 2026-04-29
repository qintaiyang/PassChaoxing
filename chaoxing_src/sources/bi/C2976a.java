package bi;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bi.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2976a {
    /* renamed from: a */
    public static int m4392a(float fraction, int startValue, int endValue) {
        return ((((startValue >> 24) & 255) + ((int) ((((endValue >> 24) & 255) - r0) * fraction))) << 24) | ((((startValue >> 16) & 255) + ((int) ((((endValue >> 16) & 255) - r1) * fraction))) << 16) | ((((startValue >> 8) & 255) + ((int) ((((endValue >> 8) & 255) - r2) * fraction))) << 8) | ((startValue & 255) + ((int) (fraction * ((endValue & 255) - r7))));
    }

    /* renamed from: b */
    public static int m4393b(Context context, float fraction, int startValue, int endValue) {
        return m4392a(fraction, context.getResources().getColor(startValue), context.getResources().getColor(endValue));
    }
}
