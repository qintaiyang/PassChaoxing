package l70;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l70.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37399i extends AbstractC37394d {

    /* renamed from: X */
    public float f138027X = 0.0f;

    /* renamed from: Y */
    public float f138028Y = -1.0f;

    /* renamed from: Z */
    public float[] f138029Z = null;

    /* renamed from: a0 */
    public float f138030a0;

    /* renamed from: b0 */
    public float f138031b0;

    /* renamed from: c0 */
    public int f138032c0;

    @Override // l70.AbstractC37394d
    /* renamed from: n */
    public int mo153642n() {
        return 5;
    }

    @Override // l70.AbstractC37394d
    /* renamed from: A */
    public void mo153619A(InterfaceC37404n interfaceC37404n, float f11, float f12) {
        C37396f c37396f = this.f137988E;
        if (c37396f != null) {
            long jM153630b = c37396f.f138022a - m153630b();
            if (jM153630b <= 0 || jM153630b >= this.f138013r.f138026c) {
                m153628J(false);
                this.f138028Y = -1.0f;
                this.f138027X = interfaceC37404n.getWidth();
            } else {
                if (mo153652x()) {
                    return;
                }
                this.f138027X = m153660K(interfaceC37404n);
                this.f138028Y = f12;
                m153628J(true);
            }
        }
    }

    /* renamed from: K */
    public float m153660K(InterfaceC37404n interfaceC37404n) {
        if (this.f138032c0 == interfaceC37404n.getWidth() && this.f138031b0 == this.f138011p) {
            return this.f138030a0;
        }
        float width = (interfaceC37404n.getWidth() - this.f138011p) / 2.0f;
        this.f138032c0 = interfaceC37404n.getWidth();
        this.f138031b0 = this.f138011p;
        this.f138030a0 = width;
        return width;
    }

    @Override // l70.AbstractC37394d
    /* renamed from: d */
    public float mo153632d() {
        return this.f138028Y + this.f138012q;
    }

    @Override // l70.AbstractC37394d
    /* renamed from: g */
    public float mo153635g() {
        return this.f138027X;
    }

    @Override // l70.AbstractC37394d
    /* renamed from: i */
    public float mo153637i() {
        return this.f138027X + this.f138011p;
    }

    @Override // l70.AbstractC37394d
    /* renamed from: m */
    public float mo153641m() {
        return this.f138028Y;
    }

    public C37399i(C37397g c37397g) {
        this.f138013r = c37397g;
    }

    @Override // l70.AbstractC37394d
    /* renamed from: h */
    public float[] mo153636h(InterfaceC37404n interfaceC37404n, long j11) {
        if (!m153647s()) {
            return null;
        }
        float fM153660K = m153660K(interfaceC37404n);
        if (this.f138029Z == null) {
            this.f138029Z = new float[4];
        }
        float[] fArr = this.f138029Z;
        fArr[0] = fM153660K;
        float f11 = this.f138028Y;
        fArr[1] = f11;
        fArr[2] = fM153660K + this.f138011p;
        fArr[3] = f11 + this.f138012q;
        return fArr;
    }
}
