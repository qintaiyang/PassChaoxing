package com.chaoxing.widget;

import android.view.animation.Interpolator;
import com.chaoxing.widget.EasingType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ElasticInterpolator implements Interpolator {
    private float amplitude;
    private float period;
    private EasingType.Type type;

    /* renamed from: in */
    private float m102854in(float t11, float a11, float p11) {
        float fAsin;
        if (t11 == 0.0f) {
            return 0.0f;
        }
        if (t11 >= 1.0f) {
            return 1.0f;
        }
        if (p11 == 0.0f) {
            p11 = 0.3f;
        }
        if (a11 == 0.0f || a11 < 1.0f) {
            fAsin = p11 / 4.0f;
            a11 = 1.0f;
        } else {
            fAsin = (float) ((p11 / 6.283185307179586d) * Math.asin(1.0f / a11));
        }
        float f11 = t11 - 1.0f;
        return (float) (-(a11 * Math.pow(2.0d, 10.0f * f11) * Math.sin(((f11 - fAsin) * 6.283185307179586d) / p11)));
    }

    private float inout(float t11, float a11, float p11) {
        float fAsin;
        double dPow;
        if (t11 == 0.0f) {
            return 0.0f;
        }
        if (t11 >= 1.0f) {
            return 1.0f;
        }
        if (p11 == 0.0f) {
            p11 = 0.45000002f;
        }
        if (a11 == 0.0f || a11 < 1.0f) {
            fAsin = p11 / 4.0f;
            a11 = 1.0f;
        } else {
            fAsin = (float) ((p11 / 6.283185307179586d) * Math.asin(1.0f / a11));
        }
        float f11 = t11 * 2.0f;
        if (f11 < 1.0f) {
            float f12 = f11 - 1.0f;
            dPow = a11 * Math.pow(2.0d, 10.0f * f12) * Math.sin(((f12 - fAsin) * 6.283185307179586d) / p11) * (-0.5d);
        } else {
            float f13 = f11 - 1.0f;
            dPow = (a11 * Math.pow(2.0d, (-10.0f) * f13) * Math.sin(((f13 - fAsin) * 6.283185307179586d) / p11) * 0.5d) + 1.0d;
        }
        return (float) dPow;
    }

    private float out(float t11, float a11, float p11) {
        float fAsin;
        if (t11 == 0.0f) {
            return 0.0f;
        }
        if (t11 >= 1.0f) {
            return 1.0f;
        }
        if (p11 == 0.0f) {
            p11 = 0.3f;
        }
        if (a11 == 0.0f || a11 < 1.0f) {
            fAsin = p11 / 4.0f;
            a11 = 1.0f;
        } else {
            fAsin = (float) ((p11 / 6.283185307179586d) * Math.asin(1.0f / a11));
        }
        return (float) ((a11 * Math.pow(2.0d, (-10.0f) * t11) * Math.sin(((t11 - fAsin) * 6.283185307179586d) / p11)) + 1.0d);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float t11) {
        EasingType.Type type = this.type;
        if (type == EasingType.Type.IN) {
            return m102854in(t11, this.amplitude, this.period);
        }
        if (type == EasingType.Type.OUT) {
            return out(t11, this.amplitude, this.period);
        }
        if (type == EasingType.Type.INOUT) {
            return inout(t11, this.amplitude, this.period);
        }
        return 0.0f;
    }

    public ElasticInterpolator(EasingType.Type type, float amplitude, float period) {
        this.type = type;
        this.amplitude = amplitude;
        this.period = period;
    }
}
