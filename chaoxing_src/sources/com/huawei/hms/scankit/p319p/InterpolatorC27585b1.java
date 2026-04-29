package com.huawei.hms.scankit.p319p;

import android.view.animation.Interpolator;
import java.math.BigDecimal;
import m70.C37690b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.b1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class InterpolatorC27585b1 implements Interpolator {

    /* renamed from: e */
    private static final BigDecimal f103899e;

    /* renamed from: f */
    private static final BigDecimal f103900f;

    /* renamed from: g */
    private static final float f103901g;

    /* renamed from: a */
    private float f103902a;

    /* renamed from: b */
    private float f103903b;

    /* renamed from: c */
    private float f103904c;

    /* renamed from: d */
    private float f103905d;

    /* renamed from: a */
    private long m111071a(float f11) {
        long j11 = 0;
        long j12 = C37690b.f138800r;
        while (j11 <= j12) {
            long j13 = (j11 + j12) >>> 1;
            float fM111073b = m111073b(f103901g * j13);
            if (fM111073b < f11) {
                j11 = j13 + 1;
            } else {
                if (fM111073b <= f11) {
                    return j13;
                }
                j12 = j13 - 1;
            }
        }
        return j11;
    }

    static {
        BigDecimal bigDecimal = new BigDecimal(Float.toString(1.0f));
        f103899e = bigDecimal;
        BigDecimal bigDecimal2 = new BigDecimal(Long.toString(C37690b.f138800r));
        f103900f = bigDecimal2;
        f103901g = bigDecimal.divide(bigDecimal2, 20, 4).floatValue();
    }

    /* renamed from: a */
    private String m111072a() {
        return "CubicBezierInterpolator  mControlPoint1x = " + this.f103902a + ", mControlPoint1y = " + this.f103903b + ", mControlPoint2x = " + this.f103904c + ", mControlPoint2y = " + this.f103905d;
    }

    /* renamed from: b */
    private float m111073b(float f11) {
        float f12 = 1.0f - f11;
        float f13 = 3.0f * f12;
        return (f12 * f13 * f11 * this.f103902a) + (f13 * f11 * f11 * this.f103904c) + (f11 * f11 * f11);
    }

    /* renamed from: c */
    private float m111074c(float f11) {
        float f12 = 1.0f - f11;
        float f13 = 3.0f * f12;
        return (f12 * f13 * f11 * this.f103903b) + (f13 * f11 * f11 * this.f103905d) + (f11 * f11 * f11);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f11) {
        return m111074c(f103901g * m111071a(f11));
    }

    public InterpolatorC27585b1(float f11, float f12, float f13, float f14) {
        this.f103902a = f11;
        this.f103903b = f12;
        this.f103904c = f13;
        this.f103905d = f14;
    }

    public String toString() {
        return m111072a();
    }
}
