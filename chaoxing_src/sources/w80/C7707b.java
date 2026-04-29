package w80;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w80.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7707b implements InterfaceC7717l {

    /* renamed from: c */
    public static final int f23664c = 0;

    /* renamed from: d */
    public static final int f23665d = 0;

    /* renamed from: a */
    public final float f23666a;

    /* renamed from: b */
    public final float f23667b;

    public C7707b(float f10, int i9, int i10) {
        this(f10, i9, i10, 10.0f);
    }

    public C7707b(float f10, int i9, int i10, float f11) {
        this.f23666a = f10;
        this.f23667b = f11;
    }

    @Override // w80.InterfaceC7717l
    /* renamed from: a */
    public float mo25235a() {
        return this.f23666a;
    }

    @Override // w80.InterfaceC7717l
    /* renamed from: b */
    public float mo25236b() {
        return this.f23667b;
    }

    public String toString() {
        return "BasicStroke{width=" + this.f23666a + ", miterLimit=" + this.f23667b + '}';
    }
}
