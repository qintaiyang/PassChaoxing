package p857pc;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pc.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38972f implements InterfaceC38971e {
    @Override // p857pc.InterfaceC38971e
    /* renamed from: a */
    public double mo158949a(double d11, double d12, double d13, double d14) {
        return m158955d(d11, d12, d13, d14, d12 + d13, d14);
    }

    @Override // p857pc.InterfaceC38971e
    /* renamed from: b */
    public double mo158950b(double d11, double d12, double d13, double d14) {
        return m158957f(d11, d12, d13, d14, d12 + d13, d14);
    }

    @Override // p857pc.InterfaceC38971e
    /* renamed from: c */
    public double mo158951c(double d11, double d12, double d13, double d14) {
        return m158956e(d11, d12, d13, d14, d12 + d13, d14);
    }

    /* renamed from: d */
    public double m158955d(double d11, double d12, double d13, double d14, double d15, double d16) {
        double dAsin;
        double d17;
        if (d11 == 0.0d) {
            return d12;
        }
        double d18 = d11 / d14;
        if (d18 == 1.0d) {
            return d12 + d13;
        }
        double d19 = d16 <= 0.0d ? 0.3d * d14 : d16;
        if (d15 <= 0.0d || d15 < Math.abs(d13)) {
            dAsin = d19 / 4.0d;
            d17 = d13;
        } else {
            dAsin = (d19 / 6.283185307179586d) * Math.asin(d13 / d15);
            d17 = d15;
        }
        double d21 = d18 - 1.0d;
        return (-(d17 * Math.pow(2.0d, 10.0d * d21) * Math.sin((((d21 * d14) - dAsin) * 6.283185307179586d) / d19))) + d12;
    }

    /* renamed from: e */
    public double m158956e(double d11, double d12, double d13, double d14, double d15, double d16) {
        double dAsin;
        double d17;
        double dPow;
        if (d11 == 0.0d) {
            return d12;
        }
        double d18 = d11 / (d14 / 2.0d);
        if (d18 == 2.0d) {
            return d12 + d13;
        }
        double d19 = d16 <= 0.0d ? 0.44999999999999996d * d14 : d16;
        if (d15 <= 0.0d || d15 < Math.abs(d13)) {
            dAsin = d19 / 4.0d;
            d17 = d13;
        } else {
            dAsin = (d19 / 6.283185307179586d) * Math.asin(d13 / d15);
            d17 = d15;
        }
        if (d18 < 1.0d) {
            double d21 = d18 - 1.0d;
            dPow = d17 * Math.pow(2.0d, 10.0d * d21) * Math.sin((((d21 * d14) - dAsin) * 6.283185307179586d) / d19) * (-0.5d);
        } else {
            double d22 = d18 - 1.0d;
            dPow = (d17 * Math.pow(2.0d, (-10.0d) * d22) * Math.sin((((d22 * d14) - dAsin) * 6.283185307179586d) / d19) * 0.5d) + d13;
        }
        return dPow + d12;
    }

    /* renamed from: f */
    public double m158957f(double d11, double d12, double d13, double d14, double d15, double d16) {
        double dAsin;
        double d17;
        if (d11 == 0.0d) {
            return d12;
        }
        double d18 = d11 / d14;
        if (d18 == 1.0d) {
            return d12 + d13;
        }
        double d19 = d16 <= 0.0d ? 0.3d * d14 : d16;
        if (d15 <= 0.0d || d15 < Math.abs(d13)) {
            dAsin = d19 / 4.0d;
            d17 = d13;
        } else {
            dAsin = (d19 / 6.283185307179586d) * Math.asin(d13 / d15);
            d17 = d15;
        }
        return (d17 * Math.pow(2.0d, (-10.0d) * d18) * Math.sin((((d18 * d14) - dAsin) * 6.283185307179586d) / d19)) + d13 + d12;
    }
}
