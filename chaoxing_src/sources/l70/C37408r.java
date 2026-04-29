package l70;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l70.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37408r extends AbstractC37394d {

    /* renamed from: X */
    public float f138061X;

    /* renamed from: Y */
    public float f138062Y;

    /* renamed from: Z */
    public float f138063Z;

    /* renamed from: a0 */
    public float f138064a0;

    /* renamed from: b0 */
    public float f138065b0;

    /* renamed from: c0 */
    public float f138066c0;

    /* renamed from: d0 */
    public long f138067d0;

    /* renamed from: e0 */
    public long f138068e0;

    /* renamed from: g0 */
    public int f138070g0;

    /* renamed from: h0 */
    public int f138071h0;

    /* renamed from: i0 */
    public int f138072i0;

    /* renamed from: j0 */
    public long f138073j0;

    /* renamed from: k0 */
    public float f138074k0;

    /* renamed from: l0 */
    public float f138075l0;

    /* renamed from: m0 */
    public float f138076m0;

    /* renamed from: n0 */
    public float f138077n0;

    /* renamed from: p0 */
    public a[] f138079p0;

    /* renamed from: f0 */
    public boolean f138069f0 = false;

    /* renamed from: o0 */
    public float[] f138078o0 = new float[4];

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l70.r$a */
    public class a {

        /* renamed from: a */
        public b f138080a;

        /* renamed from: b */
        public b f138081b;

        /* renamed from: c */
        public long f138082c;

        /* renamed from: d */
        public long f138083d;

        /* renamed from: e */
        public long f138084e;

        /* renamed from: f */
        public float f138085f;

        /* renamed from: g */
        public float f138086g;

        public a() {
        }

        /* renamed from: a */
        public float[] m153717a() {
            b bVar = this.f138080a;
            return new float[]{bVar.f138088a, bVar.f138089b};
        }

        /* renamed from: b */
        public float m153718b() {
            return this.f138081b.m153721a(this.f138080a);
        }

        /* renamed from: c */
        public float[] m153719c() {
            b bVar = this.f138081b;
            return new float[]{bVar.f138088a, bVar.f138089b};
        }

        /* renamed from: d */
        public void m153720d(b bVar, b bVar2) {
            this.f138080a = bVar;
            this.f138081b = bVar2;
            this.f138085f = bVar2.f138088a - bVar.f138088a;
            this.f138086g = bVar2.f138089b - bVar.f138089b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l70.r$b */
    public class b {

        /* renamed from: a */
        public float f138088a;

        /* renamed from: b */
        public float f138089b;

        public b(float f11, float f12) {
            this.f138088a = f11;
            this.f138089b = f12;
        }

        /* renamed from: a */
        public float m153721a(b bVar) {
            float fAbs = Math.abs(this.f138088a - bVar.f138088a);
            float fAbs2 = Math.abs(this.f138089b - bVar.f138089b);
            return (float) Math.sqrt((fAbs * fAbs) + (fAbs2 * fAbs2));
        }
    }

    /* renamed from: K */
    public static final float m153712K(long j11, long j12) {
        float f11 = j11 / j12;
        return (-1.0f) * f11 * (f11 - 2.0f);
    }

    @Override // l70.AbstractC37394d
    /* renamed from: n */
    public int mo153642n() {
        return 7;
    }

    @Override // l70.AbstractC37394d
    /* renamed from: A */
    public void mo153619A(InterfaceC37404n interfaceC37404n, float f11, float f12) {
        mo153636h(interfaceC37404n, this.f137988E.f138022a);
    }

    /* renamed from: L */
    public void m153713L(int i11, int i12, long j11) {
        this.f138070g0 = i11;
        this.f138071h0 = i12;
        this.f138072i0 = i12 - i11;
        this.f138073j0 = j11;
        if (i11 != C37393c.f137971a) {
            this.f137989F = i11;
        }
    }

    /* renamed from: M */
    public void m153714M(float[][] fArr) {
        a[] aVarArr;
        if (fArr != null) {
            int length = fArr.length;
            int i11 = 0;
            float[] fArr2 = fArr[0];
            this.f138061X = fArr2[0];
            this.f138062Y = fArr2[1];
            float[] fArr3 = fArr[length - 1];
            this.f138063Z = fArr3[0];
            this.f138064a0 = fArr3[1];
            if (fArr.length > 1) {
                this.f138079p0 = new a[fArr.length - 1];
                int i12 = 0;
                while (true) {
                    aVarArr = this.f138079p0;
                    if (i12 >= aVarArr.length) {
                        break;
                    }
                    aVarArr[i12] = new a();
                    a aVar = this.f138079p0[i12];
                    float[] fArr4 = fArr[i12];
                    b bVar = new b(fArr4[0], fArr4[1]);
                    i12++;
                    float[] fArr5 = fArr[i12];
                    aVar.m153720d(bVar, new b(fArr5[0], fArr5[1]));
                }
                float fM153718b = 0.0f;
                for (a aVar2 : aVarArr) {
                    fM153718b += aVar2.m153718b();
                }
                a[] aVarArr2 = this.f138079p0;
                int length2 = aVarArr2.length;
                a aVar3 = null;
                while (i11 < length2) {
                    a aVar4 = aVarArr2[i11];
                    long jM153718b = (long) ((aVar4.m153718b() / fM153718b) * this.f138067d0);
                    aVar4.f138082c = jM153718b;
                    long j11 = aVar3 == null ? 0L : aVar3.f138084e;
                    aVar4.f138083d = j11;
                    aVar4.f138084e = j11 + jM153718b;
                    i11++;
                    aVar3 = aVar4;
                }
            }
        }
    }

    /* renamed from: N */
    public void m153715N(float f11, float f12, float f13, float f14, long j11, long j12) {
        this.f138061X = f11;
        this.f138062Y = f12;
        this.f138063Z = f13;
        this.f138064a0 = f14;
        this.f138065b0 = f13 - f11;
        this.f138066c0 = f14 - f12;
        this.f138067d0 = j11;
        this.f138068e0 = j12;
    }

    @Override // l70.AbstractC37394d
    /* renamed from: d */
    public float mo153632d() {
        return this.f138078o0[3];
    }

    @Override // l70.AbstractC37394d
    /* renamed from: g */
    public float mo153635g() {
        return this.f138078o0[0];
    }

    @Override // l70.AbstractC37394d
    /* renamed from: h */
    public float[] mo153636h(InterfaceC37404n interfaceC37404n, long j11) {
        int i11;
        a aVar = null;
        if (!m153647s()) {
            return null;
        }
        long jM153630b = j11 - m153630b();
        long j12 = this.f138073j0;
        if (j12 > 0 && (i11 = this.f138072i0) != 0) {
            if (jM153630b >= j12) {
                this.f137989F = this.f138071h0;
            } else {
                this.f137989F = this.f138070g0 + ((int) (i11 * (jM153630b / j12)));
            }
        }
        float f11 = this.f138061X;
        float f12 = this.f138062Y;
        long j13 = jM153630b - this.f138068e0;
        long j14 = this.f138067d0;
        if (j14 > 0 && j13 >= 0 && j13 <= j14) {
            a[] aVarArr = this.f138079p0;
            if (aVarArr != null) {
                int length = aVarArr.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        break;
                    }
                    a aVar2 = aVarArr[i12];
                    if (j13 >= aVar2.f138083d && j13 < aVar2.f138084e) {
                        aVar = aVar2;
                        break;
                    }
                    b bVar = aVar2.f138081b;
                    float f13 = bVar.f138088a;
                    i12++;
                    f12 = bVar.f138089b;
                    f11 = f13;
                }
                if (aVar != null) {
                    float f14 = aVar.f138085f;
                    float f15 = aVar.f138086g;
                    float f16 = (jM153630b - aVar.f138083d) / aVar.f138082c;
                    b bVar2 = aVar.f138080a;
                    float f17 = bVar2.f138088a;
                    float f18 = bVar2.f138089b;
                    if (f14 != 0.0f) {
                        f11 = f17 + (f14 * f16);
                    }
                    if (f15 != 0.0f) {
                        f12 = f18 + (f15 * f16);
                    }
                }
            } else {
                float fM153712K = this.f138069f0 ? m153712K(j13, j14) : j13 / j14;
                float f19 = this.f138065b0;
                if (f19 != 0.0f) {
                    f11 = this.f138061X + (f19 * fM153712K);
                }
                float f21 = this.f138066c0;
                if (f21 != 0.0f) {
                    f12 = this.f138062Y + (f21 * fM153712K);
                }
            }
        } else if (j13 > j14) {
            f11 = this.f138063Z;
            f12 = this.f138064a0;
        }
        float[] fArr = this.f138078o0;
        fArr[0] = f11;
        fArr[1] = f12;
        fArr[2] = f11 + this.f138011p;
        fArr[3] = f12 + this.f138012q;
        m153628J(!m153649u());
        return this.f138078o0;
    }

    @Override // l70.AbstractC37394d
    /* renamed from: i */
    public float mo153637i() {
        return this.f138078o0[2];
    }

    @Override // l70.AbstractC37394d
    /* renamed from: m */
    public float mo153641m() {
        return this.f138078o0[1];
    }

    /* renamed from: O */
    public void m153716O(float f11) {
    }
}
