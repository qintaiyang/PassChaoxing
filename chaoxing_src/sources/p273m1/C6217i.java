package p273m1;

import p398y0.InterfaceC7798d;
import p398y0.InterfaceC7799e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC7799e(orders = {"type", "bbox", "coordinates"}, typeName = "Point")
/* renamed from: m1.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6217i extends AbstractC6211c {

    /* renamed from: c */
    public double f19117c;

    /* renamed from: d */
    public double f19118d;

    public C6217i() {
        super("Point");
    }

    /* renamed from: d */
    public double[] m20646d() {
        return new double[]{this.f19117c, this.f19118d};
    }

    @InterfaceC7798d(serialize = false)
    /* renamed from: e */
    public double m20647e() {
        return this.f19118d;
    }

    @InterfaceC7798d(serialize = false)
    /* renamed from: f */
    public double m20648f() {
        return this.f19117c;
    }

    /* renamed from: g */
    public void m20649g(double[] dArr) {
        if (dArr == null || dArr.length == 0) {
            this.f19117c = 0.0d;
            this.f19118d = 0.0d;
        } else if (dArr.length == 1) {
            this.f19117c = dArr[0];
        } else {
            this.f19117c = dArr[0];
            this.f19118d = dArr[1];
        }
    }

    @InterfaceC7798d(deserialize = false)
    /* renamed from: h */
    public void m20650h(double d10) {
        this.f19118d = d10;
    }

    @InterfaceC7798d(deserialize = false)
    /* renamed from: i */
    public void m20651i(double d10) {
        this.f19117c = d10;
    }
}
