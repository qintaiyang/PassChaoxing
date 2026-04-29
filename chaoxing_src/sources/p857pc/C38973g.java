package p857pc;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pc.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38973g implements InterfaceC38971e {
    @Override // p857pc.InterfaceC38971e
    /* renamed from: a */
    public double mo158949a(double d11, double d12, double d13, double d14) {
        return d11 == 0.0d ? d12 : (d13 * Math.pow(2.0d, ((d11 / d14) - 1.0d) * 10.0d)) + d12;
    }

    @Override // p857pc.InterfaceC38971e
    /* renamed from: b */
    public double mo158950b(double d11, double d12, double d13, double d14) {
        return d11 == d14 ? d12 + d13 : (d13 * ((-Math.pow(2.0d, (d11 * (-10.0d)) / d14)) + 1.0d)) + d12;
    }

    @Override // p857pc.InterfaceC38971e
    /* renamed from: c */
    public double mo158951c(double d11, double d12, double d13, double d14) {
        double d15;
        double dPow;
        if (d11 == 0.0d) {
            return d12;
        }
        if (d11 == d14) {
            return d12 + d13;
        }
        double d16 = d11 / (d14 / 2.0d);
        if (d16 < 1.0d) {
            d15 = d13 / 2.0d;
            dPow = Math.pow(2.0d, (d16 - 1.0d) * 10.0d);
        } else {
            d15 = d13 / 2.0d;
            dPow = (-Math.pow(2.0d, (d16 - 1.0d) * (-10.0d))) + 2.0d;
        }
        return (d15 * dPow) + d12;
    }
}
