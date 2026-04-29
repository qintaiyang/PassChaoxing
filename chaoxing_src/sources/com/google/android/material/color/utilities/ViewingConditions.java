package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class ViewingConditions {
    public static final ViewingConditions DEFAULT = defaultWithBackgroundLstar(50.0d);

    /* renamed from: aw */
    private final double f101028aw;

    /* renamed from: c */
    private final double f101029c;

    /* renamed from: fl */
    private final double f101030fl;
    private final double flRoot;

    /* renamed from: n */
    private final double f101031n;
    private final double nbb;

    /* renamed from: nc */
    private final double f101032nc;
    private final double ncb;
    private final double[] rgbD;

    /* renamed from: z */
    private final double f101033z;

    public static ViewingConditions make(double[] dArr, double d11, double d12, double d13, boolean z11) {
        double d14;
        double dExp;
        double dMax = Math.max(0.1d, d12);
        double[][] dArr2 = Cam16.XYZ_TO_CAM16RGB;
        double d15 = dArr[0];
        double[] dArr3 = dArr2[0];
        double d16 = dArr3[0] * d15;
        double d17 = dArr[1];
        double d18 = d16 + (dArr3[1] * d17);
        double d19 = dArr[2];
        double d21 = d18 + (dArr3[2] * d19);
        double[] dArr4 = dArr2[1];
        double d22 = (dArr4[0] * d15) + (dArr4[1] * d17) + (dArr4[2] * d19);
        double[] dArr5 = dArr2[2];
        double d23 = (d15 * dArr5[0]) + (d17 * dArr5[1]) + (d19 * dArr5[2]);
        double d24 = (d13 / 10.0d) + 0.8d;
        double dLerp = d24 >= 0.9d ? MathUtils.lerp(0.59d, 0.69d, (d24 - 0.9d) * 10.0d) : MathUtils.lerp(0.525d, 0.59d, (d24 - 0.8d) * 10.0d);
        if (z11) {
            d14 = 0.1d;
            dExp = 1.0d;
        } else {
            d14 = 0.1d;
            dExp = (1.0d - (Math.exp(((-d11) - 42.0d) / 92.0d) * 0.2777777777777778d)) * d24;
        }
        double dClampDouble = MathUtils.clampDouble(0.0d, 1.0d, dExp);
        double[] dArr6 = {(((100.0d / d21) * dClampDouble) + 1.0d) - dClampDouble, (((100.0d / d22) * dClampDouble) + 1.0d) - dClampDouble, (((100.0d / d23) * dClampDouble) + 1.0d) - dClampDouble};
        double d25 = 5.0d * d11;
        double d26 = 1.0d / (d25 + 1.0d);
        double d27 = d26 * d26 * d26 * d26;
        double d28 = 1.0d - d27;
        double dCbrt = (d27 * d11) + (d28 * d14 * d28 * Math.cbrt(d25));
        double dYFromLstar = ColorUtils.yFromLstar(dMax) / dArr[1];
        double dSqrt = Math.sqrt(dYFromLstar) + 1.48d;
        double dPow = 0.725d / Math.pow(dYFromLstar, 0.2d);
        double[] dArr7 = {Math.pow(((dArr6[0] * dCbrt) * d21) / 100.0d, 0.42d), Math.pow(((dArr6[1] * dCbrt) * d22) / 100.0d, 0.42d), Math.pow(((dArr6[2] * dCbrt) * d23) / 100.0d, 0.42d)};
        double d29 = dArr7[0];
        double d31 = (d29 * 400.0d) / (d29 + 27.13d);
        double d32 = dArr7[1];
        double d33 = (d32 * 400.0d) / (d32 + 27.13d);
        double d34 = dArr7[2];
        double[] dArr8 = {d31, d33, (400.0d * d34) / (d34 + 27.13d)};
        return new ViewingConditions(dYFromLstar, ((dArr8[0] * 2.0d) + dArr8[1] + (dArr8[2] * 0.05d)) * dPow, dPow, dPow, dLerp, d24, dArr6, dCbrt, Math.pow(dCbrt, 0.25d), dSqrt);
    }

    public double getAw() {
        return this.f101028aw;
    }

    public double getC() {
        return this.f101029c;
    }

    public double getFl() {
        return this.f101030fl;
    }

    public double getFlRoot() {
        return this.flRoot;
    }

    public double getN() {
        return this.f101031n;
    }

    public double getNbb() {
        return this.nbb;
    }

    public double getNc() {
        return this.f101032nc;
    }

    public double getNcb() {
        return this.ncb;
    }

    public double[] getRgbD() {
        return this.rgbD;
    }

    public double getZ() {
        return this.f101033z;
    }

    private ViewingConditions(double d11, double d12, double d13, double d14, double d15, double d16, double[] dArr, double d17, double d18, double d19) {
        this.f101031n = d11;
        this.f101028aw = d12;
        this.nbb = d13;
        this.ncb = d14;
        this.f101029c = d15;
        this.f101032nc = d16;
        this.rgbD = dArr;
        this.f101030fl = d17;
        this.flRoot = d18;
        this.f101033z = d19;
    }

    public static ViewingConditions defaultWithBackgroundLstar(double d11) {
        return make(ColorUtils.whitePointD65(), (ColorUtils.yFromLstar(50.0d) * 63.66197723675813d) / 100.0d, d11, 2.0d, false);
    }
}
