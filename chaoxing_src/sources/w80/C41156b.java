package w80;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w80.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41156b implements InterfaceC41166l {

    /* renamed from: c */
    public static final int f149448c = 0;

    /* renamed from: d */
    public static final int f149449d = 0;

    /* renamed from: a */
    public final float f149450a;

    /* renamed from: b */
    public final float f149451b;

    public C41156b(float f11, int i11, int i12) {
        this(f11, i11, i12, 10.0f);
    }

    public C41156b(float f11, int i11, int i12, float f12) {
        this.f149450a = f11;
        this.f149451b = f12;
    }

    @Override // w80.InterfaceC41166l
    /* renamed from: a */
    public float mo166533a() {
        return this.f149450a;
    }

    @Override // w80.InterfaceC41166l
    /* renamed from: b */
    public float mo166534b() {
        return this.f149451b;
    }

    public String toString() {
        return "BasicStroke{width=" + this.f149450a + ", miterLimit=" + this.f149451b + '}';
    }
}
