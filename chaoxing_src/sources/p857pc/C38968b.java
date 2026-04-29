package p857pc;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pc.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38968b implements InterfaceC38971e {
    @Override // p857pc.InterfaceC38971e
    /* renamed from: b */
    public double mo158950b(double d11, double d12, double d13, double d14) {
        double d15;
        double d16;
        double d17;
        double d18 = d11 / d14;
        if (d18 < 0.36363636363636365d) {
            d17 = 7.5625d * d18 * d18;
        } else {
            if (d18 < 0.7272727272727273d) {
                double d19 = d18 - 0.5454545454545454d;
                d15 = 7.5625d * d19 * d19;
                d16 = 0.75d;
            } else if (d18 < 0.9090909090909091d) {
                double d21 = d18 - 0.8181818181818182d;
                d15 = 7.5625d * d21 * d21;
                d16 = 0.9375d;
            } else {
                double d22 = d18 - 0.9545454545454546d;
                d15 = 7.5625d * d22 * d22;
                d16 = 0.984375d;
            }
            d17 = d15 + d16;
        }
        return (d13 * d17) + d12;
    }

    @Override // p857pc.InterfaceC38971e
    /* renamed from: a */
    public double mo158949a(double d11, double d12, double d13, double d14) {
        return (d13 - mo158950b(d14 - d11, 0.0d, d13, d14)) + d12;
    }

    @Override // p857pc.InterfaceC38971e
    /* renamed from: c */
    public double mo158951c(double d11, double d12, double d13, double d14) {
        return (d11 < d14 / 2.0d ? mo158949a(d11 * 2.0d, 0.0d, d13, d14) * 0.5d : (mo158950b((2.0d * d11) - d14, 0.0d, d13, d14) * 0.5d) + (d13 * 0.5d)) + d12;
    }
}
