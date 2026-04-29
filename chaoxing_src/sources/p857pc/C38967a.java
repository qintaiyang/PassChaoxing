package p857pc;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pc.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38967a implements InterfaceC38971e {
    @Override // p857pc.InterfaceC38971e
    /* renamed from: a */
    public double mo158949a(double d11, double d12, double d13, double d14) {
        return m158952d(d11, d12, d13, d14, 0.0d);
    }

    @Override // p857pc.InterfaceC38971e
    /* renamed from: b */
    public double mo158950b(double d11, double d12, double d13, double d14) {
        return m158954f(d11, d12, d13, d14, 0.0d);
    }

    /* renamed from: d */
    public double m158952d(double d11, double d12, double d13, double d14, double d15) {
        if (d15 == 0.0d) {
            d15 = 1.70158d;
        }
        double d16 = d11 / d14;
        return (d13 * d16 * d16 * (((1.0d + d15) * d16) - d15)) + d12;
    }

    /* renamed from: e */
    public double m158953e(double d11, double d12, double d13, double d14, double d15) {
        double d16 = d15 == 0.0d ? 1.70158d : d15;
        double d17 = d11 / (d14 / 2.0d);
        if (d17 < 1.0d) {
            double d18 = d16 * 1.525d;
            return ((d13 / 2.0d) * d17 * d17 * (((1.0d + d18) * d17) - d18)) + d12;
        }
        double d19 = d17 - 2.0d;
        double d21 = d16 * 1.525d;
        return ((d13 / 2.0d) * ((d19 * d19 * (((1.0d + d21) * d19) + d21)) + 2.0d)) + d12;
    }

    /* renamed from: f */
    public double m158954f(double d11, double d12, double d13, double d14, double d15) {
        if (d15 == 0.0d) {
            d15 = 1.70158d;
        }
        double d16 = (d11 / d14) - 1.0d;
        return (d13 * ((d16 * d16 * (((d15 + 1.0d) * d16) + d15)) + 1.0d)) + d12;
    }

    @Override // p857pc.InterfaceC38971e
    /* renamed from: c */
    public double mo158951c(double d11, double d12, double d13, double d14) {
        return m158953e(d11, d12, d13, d14, 0.9d);
    }
}
