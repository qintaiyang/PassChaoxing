package l70;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l70.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37407q extends AbstractC37394d {

    /* renamed from: d0 */
    public static final long f138053d0 = 100;

    /* renamed from: e0 */
    public static final long f138054e0 = 40;

    /* renamed from: Z */
    public int f138057Z;

    /* renamed from: b0 */
    public float f138059b0;

    /* renamed from: c0 */
    public long f138060c0;

    /* renamed from: X */
    public float f138055X = 0.0f;

    /* renamed from: Y */
    public float f138056Y = -1.0f;

    /* renamed from: a0 */
    public float[] f138058a0 = null;

    @Override // l70.AbstractC37394d
    /* renamed from: n */
    public int mo153642n() {
        return 1;
    }

    @Override // l70.AbstractC37394d
    /* renamed from: A */
    public void mo153619A(InterfaceC37404n interfaceC37404n, float f11, float f12) {
        C37396f c37396f = this.f137988E;
        if (c37396f != null) {
            long j11 = c37396f.f138022a;
            long jM153630b = j11 - m153630b();
            if (jM153630b > 0 && jM153630b < this.f138013r.f138026c) {
                this.f138055X = mo153711K(interfaceC37404n, j11);
                if (!mo153652x()) {
                    this.f138056Y = f12;
                    m153628J(true);
                }
                this.f138060c0 = j11;
                return;
            }
            this.f138060c0 = j11;
        }
        m153628J(false);
    }

    @Override // l70.AbstractC37394d
    /* renamed from: d */
    public float mo153632d() {
        return this.f138056Y + this.f138012q;
    }

    @Override // l70.AbstractC37394d
    /* renamed from: g */
    public float mo153635g() {
        return this.f138055X;
    }

    @Override // l70.AbstractC37394d
    /* renamed from: i */
    public float mo153637i() {
        return this.f138055X + this.f138011p;
    }

    @Override // l70.AbstractC37394d
    /* renamed from: m */
    public float mo153641m() {
        return this.f138056Y;
    }

    public C37407q(C37397g c37397g) {
        this.f138013r = c37397g;
    }

    @Override // l70.AbstractC37394d
    /* renamed from: B */
    public void mo153620B(InterfaceC37404n interfaceC37404n, boolean z11) {
        super.mo153620B(interfaceC37404n, z11);
        int width = (int) (interfaceC37404n.getWidth() + this.f138011p);
        this.f138057Z = width;
        this.f138059b0 = width / this.f138013r.f138026c;
    }

    /* renamed from: K */
    public float mo153711K(InterfaceC37404n interfaceC37404n, long j11) {
        long jM153630b = j11 - m153630b();
        if (jM153630b >= this.f138013r.f138026c) {
            return -this.f138011p;
        }
        return interfaceC37404n.getWidth() - (jM153630b * this.f138059b0);
    }

    @Override // l70.AbstractC37394d
    /* renamed from: h */
    public float[] mo153636h(InterfaceC37404n interfaceC37404n, long j11) {
        if (!m153647s()) {
            return null;
        }
        float fMo153711K = mo153711K(interfaceC37404n, j11);
        if (this.f138058a0 == null) {
            this.f138058a0 = new float[4];
        }
        float[] fArr = this.f138058a0;
        fArr[0] = fMo153711K;
        float f11 = this.f138056Y;
        fArr[1] = f11;
        fArr[2] = fMo153711K + this.f138011p;
        fArr[3] = f11 + this.f138012q;
        return fArr;
    }
}
