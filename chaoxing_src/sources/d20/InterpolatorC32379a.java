package d20;

import android.view.animation.Interpolator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d20.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class InterpolatorC32379a implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f11) {
        float fPow;
        float f12;
        if (f11 < 0.25f) {
            fPow = ((float) Math.pow(f11 - 0.125d, 2.0d)) * (-38.4f);
            f12 = 0.6f;
        } else {
            double d11 = f11;
            if (d11 < 0.5d || d11 >= 0.75d) {
                return 0.0f;
            }
            fPow = ((float) Math.pow(d11 - 0.625d, 2.0d)) * (-19.2f);
            f12 = 0.3f;
        }
        return fPow + f12;
    }
}
