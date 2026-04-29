package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class TonalPalette {
    Map<Integer, Integer> cache = new HashMap();
    double chroma;
    double hue;
    Hct keyColor;

    private static Hct createKeyColor(double d11, double d12) {
        Hct hctFrom = Hct.from(d11, d12, 50.0d);
        double dAbs = Math.abs(hctFrom.getChroma() - d12);
        for (double d13 = 1.0d; d13 < 50.0d && Math.round(d12) != Math.round(hctFrom.getChroma()); d13 += 1.0d) {
            Hct hctFrom2 = Hct.from(d11, d12, 50.0d + d13);
            double dAbs2 = Math.abs(hctFrom2.getChroma() - d12);
            if (dAbs2 < dAbs) {
                dAbs = dAbs2;
                hctFrom = hctFrom2;
            }
            Hct hctFrom3 = Hct.from(d11, d12, 50.0d - d13);
            double dAbs3 = Math.abs(hctFrom3.getChroma() - d12);
            if (dAbs3 < dAbs) {
                dAbs = dAbs3;
                hctFrom = hctFrom3;
            }
        }
        return hctFrom;
    }

    public static TonalPalette fromHct(Hct hct) {
        return new TonalPalette(hct.getHue(), hct.getChroma(), hct);
    }

    public static TonalPalette fromHueAndChroma(double d11, double d12) {
        return new TonalPalette(d11, d12, createKeyColor(d11, d12));
    }

    public double getChroma() {
        return this.chroma;
    }

    public Hct getHct(double d11) {
        return Hct.from(this.hue, this.chroma, d11);
    }

    public double getHue() {
        return this.hue;
    }

    public Hct getKeyColor() {
        return this.keyColor;
    }

    public int tone(int i11) {
        Integer numValueOf = this.cache.get(Integer.valueOf(i11));
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(Hct.from(this.hue, this.chroma, i11).toInt());
            this.cache.put(Integer.valueOf(i11), numValueOf);
        }
        return numValueOf.intValue();
    }

    private TonalPalette(double d11, double d12, Hct hct) {
        this.hue = d11;
        this.chroma = d12;
        this.keyColor = hct;
    }

    public static TonalPalette fromInt(int i11) {
        return fromHct(Hct.fromInt(i11));
    }
}
