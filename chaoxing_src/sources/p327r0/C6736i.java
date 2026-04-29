package p327r0;

import p272m0.InterfaceC6206b;
import p272m0.InterfaceC6208d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC6208d(orders = {"type", "bbox", "coordinates"}, typeName = "Point")
/* renamed from: r0.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6736i extends AbstractC6730c {

    /* renamed from: c */
    public double f20297c;

    /* renamed from: d */
    public double f20298d;

    public C6736i() {
        super("Point");
    }

    /* renamed from: d */
    public double[] m22157d() {
        return new double[]{this.f20297c, this.f20298d};
    }

    @InterfaceC6206b(serialize = false)
    /* renamed from: e */
    public double m22158e() {
        return this.f20298d;
    }

    @InterfaceC6206b(serialize = false)
    /* renamed from: f */
    public double m22159f() {
        return this.f20297c;
    }

    /* renamed from: g */
    public void m22160g(double[] dArr) {
        if (dArr == null || dArr.length == 0) {
            this.f20297c = 0.0d;
            this.f20298d = 0.0d;
        } else if (dArr.length == 1) {
            this.f20297c = dArr[0];
        } else {
            this.f20297c = dArr[0];
            this.f20298d = dArr[1];
        }
    }

    @InterfaceC6206b(deserialize = false)
    /* renamed from: h */
    public void m22161h(double d10) {
        this.f20298d = d10;
    }

    @InterfaceC6206b(deserialize = false)
    /* renamed from: i */
    public void m22162i(double d10) {
        this.f20297c = d10;
    }
}
