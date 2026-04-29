package l70;

import android.util.SparseArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l70.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC37394d {

    /* renamed from: M */
    public static final String f137973M = "/n";

    /* renamed from: N */
    public static final int f137974N = 1;

    /* renamed from: O */
    public static final int f137975O = 6;

    /* renamed from: P */
    public static final int f137976P = 5;

    /* renamed from: Q */
    public static final int f137977Q = 4;

    /* renamed from: R */
    public static final int f137978R = 7;

    /* renamed from: S */
    public static final int f137979S = 0;

    /* renamed from: T */
    public static final int f137980T = 0;

    /* renamed from: U */
    public static final int f137981U = 1;

    /* renamed from: V */
    public static final int f137982V = 1;

    /* renamed from: W */
    public static final int f137983W = 2;

    /* renamed from: A */
    public boolean f137984A;

    /* renamed from: C */
    public String f137986C;

    /* renamed from: D */
    public boolean f137987D;

    /* renamed from: E */
    public C37396f f137988E;

    /* renamed from: a */
    public long f137996a;

    /* renamed from: b */
    public long f137997b;

    /* renamed from: c */
    public CharSequence f137998c;

    /* renamed from: d */
    public String[] f137999d;

    /* renamed from: e */
    public Object f138000e;

    /* renamed from: f */
    public Object f138001f;

    /* renamed from: g */
    public int f138002g;

    /* renamed from: h */
    public float f138003h;

    /* renamed from: i */
    public float f138004i;

    /* renamed from: j */
    public int f138005j;

    /* renamed from: r */
    public C37397g f138013r;

    /* renamed from: s */
    public int f138014s;

    /* renamed from: t */
    public int f138015t;

    /* renamed from: y */
    public InterfaceC37405o<?> f138020y;

    /* renamed from: z */
    public boolean f138021z;

    /* renamed from: k */
    public int f138006k = 0;

    /* renamed from: l */
    public float f138007l = -1.0f;

    /* renamed from: m */
    public int f138008m = 0;

    /* renamed from: n */
    public int f138009n = 0;

    /* renamed from: o */
    public byte f138010o = 0;

    /* renamed from: p */
    public float f138011p = -1.0f;

    /* renamed from: q */
    public float f138012q = -1.0f;

    /* renamed from: u */
    public int f138016u = 0;

    /* renamed from: v */
    public int f138017v = 0;

    /* renamed from: w */
    public int f138018w = 0;

    /* renamed from: x */
    public int f138019x = -1;

    /* renamed from: B */
    public int f137985B = 0;

    /* renamed from: F */
    public int f137989F = C37393c.f137971a;

    /* renamed from: G */
    public int f137990G = 0;

    /* renamed from: H */
    public int f137991H = -1;

    /* renamed from: I */
    public C37400j f137992I = null;

    /* renamed from: J */
    public int f137993J = 0;

    /* renamed from: K */
    public int f137994K = -1;

    /* renamed from: L */
    public SparseArray<Object> f137995L = new SparseArray<>();

    /* renamed from: A */
    public abstract void mo153619A(InterfaceC37404n interfaceC37404n, float f11, float f12);

    /* renamed from: d */
    public abstract float mo153632d();

    /* renamed from: g */
    public abstract float mo153635g();

    /* renamed from: h */
    public abstract float[] mo153636h(InterfaceC37404n interfaceC37404n, long j11);

    /* renamed from: i */
    public abstract float mo153637i();

    /* renamed from: m */
    public abstract float mo153641m();

    /* renamed from: n */
    public abstract int mo153642n();

    /* renamed from: D */
    public void m153622D(C37397g c37397g) {
        this.f138013r = c37397g;
    }

    /* renamed from: E */
    public void m153623E(int i11, Object obj) {
        this.f137995L.put(i11, obj);
    }

    /* renamed from: F */
    public void m153624F(Object obj) {
        this.f138001f = obj;
    }

    /* renamed from: G */
    public void m153625G(long j11) {
        this.f137996a = j11;
        this.f137997b = 0L;
    }

    /* renamed from: H */
    public void m153626H(long j11) {
        this.f137997b = j11;
        this.f138018w = this.f137992I.f138037e;
    }

    /* renamed from: I */
    public void m153627I(C37396f c37396f) {
        this.f137988E = c37396f;
    }

    /* renamed from: J */
    public void m153628J(boolean z11) {
        if (!z11) {
            this.f138015t = 0;
        } else {
            this.f138016u = this.f137992I.f138034b;
            this.f138015t = 1;
        }
    }

    /* renamed from: b */
    public long m153630b() {
        C37400j c37400j = this.f137992I;
        if (c37400j != null && c37400j.f138037e == this.f138018w) {
            return this.f137996a + this.f137997b;
        }
        this.f137997b = 0L;
        return this.f137996a;
    }

    /* renamed from: c */
    public int m153631c() {
        return this.f137989F;
    }

    /* renamed from: e */
    public InterfaceC37405o<?> m153633e() {
        return this.f138020y;
    }

    /* renamed from: f */
    public long m153634f() {
        return this.f138013r.f138026c;
    }

    /* renamed from: j */
    public Object m153638j(int i11) {
        SparseArray<Object> sparseArray = this.f137995L;
        if (sparseArray == null) {
            return null;
        }
        return sparseArray.get(i11);
    }

    /* renamed from: k */
    public long m153639k() {
        return this.f137996a;
    }

    /* renamed from: l */
    public C37396f m153640l() {
        return this.f137988E;
    }

    /* renamed from: o */
    public boolean m153643o() {
        if (this.f137991H == this.f137992I.f138035c) {
            return true;
        }
        this.f137990G = 0;
        return false;
    }

    /* renamed from: p */
    public boolean m153644p() {
        return this.f137991H == this.f137992I.f138035c && this.f137990G != 0;
    }

    /* renamed from: q */
    public boolean m153645q(int i11) {
        return this.f137991H == this.f137992I.f138035c && (this.f137990G & i11) == i11;
    }

    /* renamed from: r */
    public boolean m153646r() {
        C37396f c37396f = this.f137988E;
        return c37396f == null || c37396f.f138022a < m153630b();
    }

    /* renamed from: s */
    public boolean m153647s() {
        return this.f138011p > -1.0f && this.f138012q > -1.0f && this.f138017v == this.f137992I.f138033a;
    }

    /* renamed from: t */
    public boolean m153648t() {
        C37400j c37400j = this.f137992I;
        if (c37400j != null && c37400j.f138037e == this.f138018w) {
            return this.f137997b != 0;
        }
        this.f137997b = 0L;
        return false;
    }

    /* renamed from: u */
    public boolean m153649u() {
        C37396f c37396f = this.f137988E;
        return c37396f == null || m153650v(c37396f.f138022a);
    }

    /* renamed from: w */
    public boolean m153651w() {
        return this.f138019x == this.f137992I.f138038f;
    }

    /* renamed from: x */
    public boolean mo153652x() {
        return this.f138015t == 1 && this.f138016u == this.f137992I.f138034b;
    }

    /* renamed from: y */
    public boolean m153653y() {
        C37396f c37396f = this.f137988E;
        return c37396f == null || m153654z(c37396f.f138022a);
    }

    /* renamed from: B */
    public void mo153620B(InterfaceC37404n interfaceC37404n, boolean z11) {
        interfaceC37404n.mo153701q(this, z11);
        this.f138017v = this.f137992I.f138033a;
    }

    /* renamed from: C */
    public void m153621C(InterfaceC37404n interfaceC37404n, boolean z11) {
        interfaceC37404n.mo153689e(this, z11);
        this.f138019x = this.f137992I.f138038f;
    }

    /* renamed from: a */
    public int m153629a(InterfaceC37404n interfaceC37404n) {
        return interfaceC37404n.mo153704t(this);
    }

    /* renamed from: v */
    public boolean m153650v(long j11) {
        long jM153630b = j11 - m153630b();
        if (jM153630b > 0 && jM153630b < this.f138013r.f138026c) {
            return false;
        }
        return true;
    }

    /* renamed from: z */
    public boolean m153654z(long j11) {
        if (j11 - m153630b() >= this.f138013r.f138026c) {
            return true;
        }
        return false;
    }
}
