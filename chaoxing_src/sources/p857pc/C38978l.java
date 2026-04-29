package p857pc;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pc.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38978l implements InterfaceC38971e {
    @Override // p857pc.InterfaceC38971e
    /* renamed from: a */
    public double mo158949a(double d11, double d12, double d13, double d14) {
        return ((-d13) * Math.cos((d11 / d14) * 1.5707963267948966d)) + d13 + d12;
    }

    @Override // p857pc.InterfaceC38971e
    /* renamed from: b */
    public double mo158950b(double d11, double d12, double d13, double d14) {
        return (d13 * Math.sin((d11 / d14) * 1.5707963267948966d)) + d12;
    }

    @Override // p857pc.InterfaceC38971e
    /* renamed from: c */
    public double mo158951c(double d11, double d12, double d13, double d14) {
        return (((-d13) / 2.0d) * (Math.cos((d11 * 3.141592653589793d) / d14) - 1.0d)) + d12;
    }
}
