package p1067wz;

import android.R;
import android.text.TextUtils;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import bd.C2943a;
import com.osfans.trime.core.Rime;
import com.osfans.trime.ime.enums.KeyEventType;
import java.util.Map;
import p1104xz.C41498b;
import p1152zc.C41921b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wz.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41253b {

    /* renamed from: D */
    public static final int[] f149804D = {R.attr.state_checkable, 16842912};

    /* renamed from: E */
    public static final int[] f149805E = {16842919, R.attr.state_checkable, 16842912};

    /* renamed from: F */
    public static final int[] f149806F = {R.attr.state_checkable};

    /* renamed from: G */
    public static final int[] f149807G = {16842919, R.attr.state_checkable};

    /* renamed from: H */
    public static final int[] f149808H = new int[0];

    /* renamed from: I */
    public static final int[] f149809I = {16842919};

    /* renamed from: J */
    public static final int f149810J = KeyEventType.values().length;

    /* renamed from: K */
    public static final KeyCharacterMap f149811K = KeyCharacterMap.load(-1);

    /* renamed from: A */
    public boolean f149812A;

    /* renamed from: B */
    public boolean f149813B;

    /* renamed from: C */
    public String f149814C;

    /* renamed from: b */
    public int f149816b;

    /* renamed from: c */
    public boolean f149817c;

    /* renamed from: d */
    public int f149818d;

    /* renamed from: e */
    public int f149819e;

    /* renamed from: f */
    public int f149820f;

    /* renamed from: g */
    public int f149821g;

    /* renamed from: h */
    public int f149822h;

    /* renamed from: i */
    public String f149823i;

    /* renamed from: j */
    public String f149824j;

    /* renamed from: k */
    public String f149825k;

    /* renamed from: l */
    public int f149826l;

    /* renamed from: m */
    public int f149827m;

    /* renamed from: n */
    public int f149828n;

    /* renamed from: o */
    public int f149829o;

    /* renamed from: p */
    public int f149830p;

    /* renamed from: q */
    public int f149831q;

    /* renamed from: r */
    public int f149832r;

    /* renamed from: s */
    public int f149833s;

    /* renamed from: t */
    public float f149834t;

    /* renamed from: u */
    public float f149835u;

    /* renamed from: w */
    public float f149837w;

    /* renamed from: y */
    public int f149839y;

    /* renamed from: z */
    public int f149840z;

    /* renamed from: a */
    public C41252a[] f149815a = new C41252a[f149810J];

    /* renamed from: v */
    public float f149836v = -1.0f;

    /* renamed from: x */
    public float f149838x = -1.0f;

    /* renamed from: n */
    public String m166883n() {
        return m166884o(false);
    }

    /* renamed from: w */
    public String m166891w() {
        return m166892x(false, 0);
    }

    /* renamed from: Q */
    public static boolean m166838Q(int i11) {
        return i11 != 119 && KeyEvent.isModifierKey(i11);
    }

    /* renamed from: p */
    public static KeyCharacterMap m166839p() {
        return f149811K;
    }

    /* renamed from: A */
    public Float m166840A() {
        return Float.valueOf(this.f149834t);
    }

    /* renamed from: B */
    public int m166841B() {
        return this.f149821g;
    }

    /* renamed from: D */
    public String m166843D(boolean z11, int i11) {
        C41252a c41252aM166893y;
        return (!this.f149814C.isEmpty() || (c41252aM166893y = m166893y()) == null) ? this.f149814C : c41252aM166893y.m166826f(z11, i11);
    }

    /* renamed from: E */
    public Integer m166844E() {
        return Integer.valueOf(this.f149833s);
    }

    /* renamed from: G */
    public int m166846G() {
        return this.f149818d;
    }

    /* renamed from: H */
    public int m166847H() {
        return this.f149839y;
    }

    /* renamed from: I */
    public int m166848I() {
        return this.f149840z;
    }

    /* renamed from: J */
    public boolean m166849J(int i11) {
        return this.f149815a[i11] != null;
    }

    /* renamed from: K */
    public boolean m166850K(int i11, int i12) {
        int i13;
        int i14 = this.f149816b;
        boolean z11 = (i14 & 1) > 0;
        boolean z12 = (i14 & 2) > 0;
        boolean z13 = (i14 & 4) > 0;
        boolean z14 = (i14 & 8) > 0;
        int i15 = this.f149839y;
        return (i11 >= i15 || (z11 && i11 <= this.f149818d + i15)) && (i11 < this.f149818d + i15 || (z12 && i11 >= i15)) && ((i12 >= (i13 = this.f149840z) || (z13 && i12 <= this.f149819e + i13)) && (i12 < this.f149819e + i13 || (z14 && i12 >= i13)));
    }

    /* renamed from: L */
    public boolean m166851L(int[] iArr) {
        return iArr == f149808H || iArr == f149806F;
    }

    /* renamed from: M */
    public boolean m166852M() {
        return this.f149813B;
    }

    /* renamed from: N */
    public boolean m166853N() {
        return this.f149812A;
    }

    /* renamed from: R */
    public void m166856R() {
        this.f149812A = !this.f149812A;
    }

    /* renamed from: S */
    public void m166857S(boolean z11) {
        this.f149812A = !this.f149812A;
        if (m166867b().m166836r()) {
            this.f149813B = !this.f149813B;
        }
    }

    /* renamed from: T */
    public boolean m166858T(int i11) {
        if (((i11 == KeyEventType.CLICK.ordinal() || i11 < 0 || i11 > f149810J) ? null : this.f149815a[i11]) != null) {
            return true;
        }
        if ((this.f149815a[KeyEventType.ASCII.ordinal()] == null || !Rime.isAsciiMode()) && this.f149817c) {
            if (this.f149815a[KeyEventType.PAGING.ordinal()] != null && Rime.isPaging()) {
                return true;
            }
            if (this.f149815a[KeyEventType.HAS_MENU.ordinal()] != null && Rime.hasMenu()) {
                return true;
            }
            if (this.f149815a[KeyEventType.COMPOSING.ordinal()] != null && Rime.isComposing()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: U */
    public void m166859U(int i11) {
        this.f149822h = i11;
    }

    /* renamed from: V */
    public void m166860V(int i11) {
        this.f149816b = i11;
    }

    /* renamed from: W */
    public void m166861W(int i11) {
        this.f149820f = i11;
    }

    /* renamed from: X */
    public void m166862X(int i11) {
        this.f149819e = i11;
    }

    /* renamed from: Y */
    public boolean m166863Y(boolean z11) {
        if (z11 && this.f149813B) {
            this.f149813B = false;
        } else {
            this.f149813B = z11;
        }
        return this.f149813B;
    }

    /* renamed from: Z */
    public void m166864Z(float f11) {
        this.f149834t = f11;
    }

    /* renamed from: a */
    public int m166865a() {
        return this.f149826l;
    }

    /* renamed from: a0 */
    public void m166866a0(int i11) {
        this.f149821g = i11;
    }

    /* renamed from: b */
    public C41252a m166867b() {
        return this.f149815a[KeyEventType.CLICK.ordinal()];
    }

    /* renamed from: b0 */
    public void m166868b0(int i11) {
        this.f149818d = i11;
    }

    /* renamed from: c0 */
    public void m166870c0(int i11) {
        this.f149839y = i11;
    }

    /* renamed from: d0 */
    public void m166872d0(int i11) {
        this.f149840z = i11;
    }

    /* renamed from: e */
    public int m166873e() {
        return this.f149822h;
    }

    /* renamed from: e0 */
    public int m166874e0(int i11, int i12) {
        int i13 = (this.f149839y + (this.f149818d / 2)) - i11;
        int i14 = (this.f149840z + (this.f149819e / 2)) - i12;
        return (i13 * i13) + (i14 * i14);
    }

    /* renamed from: f */
    public int[] m166875f(boolean z11) {
        return ((m166855P() && z11 && Rime.isAsciiMode()) || this.f149813B) ? this.f149812A ? f149805E : f149804D : (m166867b().m166836r() || m166867b().m166834p()) ? this.f149812A ? f149807G : f149806F : this.f149812A ? f149809I : f149808H;
    }

    /* renamed from: g */
    public int m166876g() {
        return this.f149816b;
    }

    /* renamed from: h */
    public final C41252a m166877h() {
        C41252a[] c41252aArr = this.f149815a;
        KeyEventType keyEventType = KeyEventType.ASCII;
        if (c41252aArr[keyEventType.ordinal()] != null && Rime.isAsciiMode()) {
            return this.f149815a[keyEventType.ordinal()];
        }
        C41252a[] c41252aArr2 = this.f149815a;
        KeyEventType keyEventType2 = KeyEventType.PAGING;
        if (c41252aArr2[keyEventType2.ordinal()] != null && Rime.isPaging()) {
            return this.f149815a[keyEventType2.ordinal()];
        }
        C41252a[] c41252aArr3 = this.f149815a;
        KeyEventType keyEventType3 = KeyEventType.HAS_MENU;
        if (c41252aArr3[keyEventType3.ordinal()] != null && Rime.hasMenu()) {
            return this.f149815a[keyEventType3.ordinal()];
        }
        C41252a[] c41252aArr4 = this.f149815a;
        KeyEventType keyEventType4 = KeyEventType.COMPOSING;
        return (c41252aArr4[keyEventType4.ordinal()] == null || !Rime.isComposing()) ? m166867b() : this.f149815a[keyEventType4.ordinal()];
    }

    /* renamed from: i */
    public C41252a m166878i(int i11) {
        C41252a c41252a = (i11 == KeyEventType.CLICK.ordinal() || i11 < 0 || i11 > f149810J) ? null : this.f149815a[i11];
        if (c41252a != null) {
            return c41252a;
        }
        C41252a[] c41252aArr = this.f149815a;
        KeyEventType keyEventType = KeyEventType.ASCII;
        if (c41252aArr[keyEventType.ordinal()] != null && Rime.isAsciiMode()) {
            return this.f149815a[keyEventType.ordinal()];
        }
        if (this.f149817c) {
            C41252a[] c41252aArr2 = this.f149815a;
            KeyEventType keyEventType2 = KeyEventType.PAGING;
            if (c41252aArr2[keyEventType2.ordinal()] != null && Rime.isPaging()) {
                return this.f149815a[keyEventType2.ordinal()];
            }
            C41252a[] c41252aArr3 = this.f149815a;
            KeyEventType keyEventType3 = KeyEventType.HAS_MENU;
            if (c41252aArr3[keyEventType3.ordinal()] != null && Rime.hasMenu()) {
                return this.f149815a[keyEventType3.ordinal()];
            }
            C41252a[] c41252aArr4 = this.f149815a;
            KeyEventType keyEventType4 = KeyEventType.COMPOSING;
            if (c41252aArr4[keyEventType4.ordinal()] != null && Rime.isComposing()) {
                return this.f149815a[keyEventType4.ordinal()];
            }
        }
        return m166867b();
    }

    /* renamed from: j */
    public int m166879j() {
        return this.f149820f;
    }

    /* renamed from: k */
    public int m166880k() {
        return this.f149819e;
    }

    /* renamed from: l */
    public int m166881l() {
        return this.f149827m;
    }

    /* renamed from: m */
    public String m166882m() {
        return this.f149824j;
    }

    /* renamed from: q */
    public String m166885q() {
        return this.f149825k;
    }

    /* renamed from: r */
    public float m166886r() {
        return this.f149837w;
    }

    /* renamed from: s */
    public float m166887s() {
        return this.f149838x;
    }

    /* renamed from: t */
    public float m166888t() {
        return this.f149835u;
    }

    /* renamed from: u */
    public float m166889u() {
        return this.f149836v;
    }

    /* renamed from: v */
    public Integer m166890v() {
        return Integer.valueOf(this.f149832r);
    }

    /* renamed from: x */
    public String m166892x(boolean z11, int i11) {
        if (!TextUtils.isEmpty(this.f149823i) && !Rime.showAsciiPunch()) {
            return this.f149823i;
        }
        C41252a c41252aM166867b = m166867b();
        return c41252aM166867b != null ? c41252aM166867b.m166826f(z11, i11) : this.f149823i;
    }

    /* renamed from: z */
    public String m166894z(int i11, boolean z11, int i12) {
        return i11 == KeyEventType.CLICK.ordinal() ? m166877h().m166829i(z11, i12) : m166878i(i11).m166829i(z11, i12);
    }

    public C41253b(Map<String, Object> map) {
        this.f149817c = true;
        C41498b.m167913a(this, map);
        boolean z11 = false;
        for (int i11 = 0; i11 < f149810J - 1; i11++) {
            String strM169584D = C41921b.m169584D(map, KeyEventType.valueOf(i11).toString().toLowerCase(), "");
            if (!TextUtils.isEmpty(strM169584D)) {
                this.f149815a[i11] = new C41252a(strM169584D);
                if (i11 < KeyEventType.COMBO.ordinal()) {
                    z11 = true;
                }
            } else if (i11 == KeyEventType.CLICK.ordinal()) {
                this.f149815a[i11] = new C41252a("");
            }
        }
        if (!z11) {
            this.f149817c = false;
        }
    }

    /* renamed from: C */
    public int m166842C(int[] iArr) {
        if (m166851L(iArr)) {
            return this.f149829o;
        }
        return this.f149831q;
    }

    /* renamed from: F */
    public int m166845F(int[] iArr) {
        if (m166851L(iArr)) {
            return this.f149828n;
        }
        return this.f149830p;
    }

    /* renamed from: O */
    public boolean m166854O() {
        String strM166831l = m166867b().m166831l();
        if ("long".equals(strM166831l)) {
            return false;
        }
        if ("click".equals(strM166831l)) {
            return true;
        }
        if (!"ascii_long".equals(strM166831l)) {
            return false;
        }
        return !Rime.isAsciiMode();
    }

    /* renamed from: P */
    public boolean m166855P() {
        return m166838Q(m166869c());
    }

    /* renamed from: c */
    public int m166869c() {
        return m166867b().m166823c();
    }

    /* renamed from: d */
    public int m166871d(int i11) {
        return m166878i(i11).m166823c();
    }

    /* renamed from: o */
    public String m166884o(boolean z11) {
        C41252a c41252aM166867b = m166867b();
        if (c41252aM166867b == null) {
            return null;
        }
        if (!TextUtils.isEmpty(c41252aM166867b.f149803q)) {
            return c41252aM166867b.f149803q;
        }
        if (c41252aM166867b.f149793g == null) {
            return null;
        }
        if (C2943a.m4194e(this) && Rime.isEnAsciiMode()) {
            if (z11) {
                return c41252aM166867b.f149793g.get(1);
            }
            return c41252aM166867b.f149793g.get(0);
        }
        if (TextUtils.isEmpty(c41252aM166867b.m166833n())) {
            return null;
        }
        if (Rime.getOption(c41252aM166867b.m166833n())) {
            return c41252aM166867b.f149793g.get(1);
        }
        return c41252aM166867b.f149793g.get(0);
    }

    /* renamed from: y */
    public C41252a m166893y() {
        C41252a c41252a;
        if (Rime.isEnAsciiMode() && (c41252a = this.f149815a[KeyEventType.LONG_CLICK2.ordinal()]) != null) {
            return c41252a;
        }
        return this.f149815a[KeyEventType.LONG_CLICK.ordinal()];
    }
}
