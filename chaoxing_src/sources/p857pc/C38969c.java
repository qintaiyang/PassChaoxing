package p857pc;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pc.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38969c implements InterfaceC38971e {
    @Override // p857pc.InterfaceC38971e
    /* renamed from: a */
    public double mo158949a(double d11, double d12, double d13, double d14) {
        double d15 = d11 / d14;
        return ((-d13) * (Math.sqrt(1.0d - (d15 * d15)) - 1.0d)) + d12;
    }

    @Override // p857pc.InterfaceC38971e
    /* renamed from: b */
    public double mo158950b(double d11, double d12, double d13, double d14) {
        double d15 = (d11 / d14) - 1.0d;
        return (d13 * Math.sqrt(1.0d - (d15 * d15))) + d12;
    }

    @Override // p857pc.InterfaceC38971e
    /* renamed from: c */
    public double mo158951c(double d11, double d12, double d13, double d14) {
        double d15;
        double dSqrt;
        double d16 = d11 / (d14 / 2.0d);
        if (d16 < 1.0d) {
            d15 = (-d13) / 2.0d;
            dSqrt = Math.sqrt(1.0d - (d16 * d16)) - 1.0d;
        } else {
            d15 = d13 / 2.0d;
            double d17 = d16 - 2.0d;
            dSqrt = Math.sqrt(1.0d - (d17 * d17)) + 1.0d;
        }
        return (d15 * dSqrt) + d12;
    }
}
