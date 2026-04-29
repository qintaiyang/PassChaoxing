package p905r0;

import p755m0.InterfaceC37587b;
import p755m0.InterfaceC37589d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC37589d(orders = {"type", "bbox", "coordinates"}, typeName = "Point")
/* renamed from: r0.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39369i extends AbstractC39363c {

    /* renamed from: c */
    public double f143110c;

    /* renamed from: d */
    public double f143111d;

    public C39369i() {
        super("Point");
    }

    /* renamed from: d */
    public double[] m160132d() {
        return new double[]{this.f143110c, this.f143111d};
    }

    @InterfaceC37587b(serialize = false)
    /* renamed from: e */
    public double m160133e() {
        return this.f143111d;
    }

    @InterfaceC37587b(serialize = false)
    /* renamed from: f */
    public double m160134f() {
        return this.f143110c;
    }

    /* renamed from: g */
    public void m160135g(double[] dArr) {
        if (dArr == null || dArr.length == 0) {
            this.f143110c = 0.0d;
            this.f143111d = 0.0d;
        } else if (dArr.length == 1) {
            this.f143110c = dArr[0];
        } else {
            this.f143110c = dArr[0];
            this.f143111d = dArr[1];
        }
    }

    @InterfaceC37587b(deserialize = false)
    /* renamed from: h */
    public void m160136h(double d11) {
        this.f143111d = d11;
    }

    @InterfaceC37587b(deserialize = false)
    /* renamed from: i */
    public void m160137i(double d11) {
        this.f143110c = d11;
    }
}
