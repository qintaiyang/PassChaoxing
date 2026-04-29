package p756m1;

import p1106y0.InterfaceC41505d;
import p1106y0.InterfaceC41506e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC41506e(orders = {"type", "bbox", "coordinates"}, typeName = "Point")
/* renamed from: m1.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37602i extends AbstractC37596c {

    /* renamed from: c */
    public double f138601c;

    /* renamed from: d */
    public double f138602d;

    public C37602i() {
        super("Point");
    }

    /* renamed from: d */
    public double[] m154539d() {
        return new double[]{this.f138601c, this.f138602d};
    }

    @InterfaceC41505d(serialize = false)
    /* renamed from: e */
    public double m154540e() {
        return this.f138602d;
    }

    @InterfaceC41505d(serialize = false)
    /* renamed from: f */
    public double m154541f() {
        return this.f138601c;
    }

    /* renamed from: g */
    public void m154542g(double[] dArr) {
        if (dArr == null || dArr.length == 0) {
            this.f138601c = 0.0d;
            this.f138602d = 0.0d;
        } else if (dArr.length == 1) {
            this.f138601c = dArr[0];
        } else {
            this.f138601c = dArr[0];
            this.f138602d = dArr[1];
        }
    }

    @InterfaceC41505d(deserialize = false)
    /* renamed from: h */
    public void m154543h(double d11) {
        this.f138602d = d11;
    }

    @InterfaceC41505d(deserialize = false)
    /* renamed from: i */
    public void m154544i(double d11) {
        this.f138601c = d11;
    }
}
