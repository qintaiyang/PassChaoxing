package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class ContrastCurve {
    private final double high;
    private final double low;
    private final double medium;
    private final double normal;

    public double getContrast(double d11) {
        return d11 <= -1.0d ? this.low : d11 < 0.0d ? MathUtils.lerp(this.low, this.normal, (d11 - (-1.0d)) / 1.0d) : d11 < 0.5d ? MathUtils.lerp(this.normal, this.medium, (d11 - 0.0d) / 0.5d) : d11 < 1.0d ? MathUtils.lerp(this.medium, this.high, (d11 - 0.5d) / 0.5d) : this.high;
    }

    public ContrastCurve(double d11, double d12, double d13, double d14) {
        this.low = d11;
        this.normal = d12;
        this.medium = d13;
        this.high = d14;
    }
}
