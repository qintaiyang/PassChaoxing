package p1067wz;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import com.osfans.trime.core.Rime;
import gd.C33335b;
import gd.C33336c;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p1104xz.C41499c;
import p1152zc.C41921b;
import p574fd.C33041a;
import p682jd.C35137c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wz.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41254c {

    /* renamed from: W */
    public static final int f149841W = 1;

    /* renamed from: X */
    public static final int f149842X = 2;

    /* renamed from: Y */
    public static final int f149843Y = 4;

    /* renamed from: Z */
    public static final int f149844Z = 8;

    /* renamed from: a0 */
    public static final int f149845a0 = 10;

    /* renamed from: b0 */
    public static final int f149846b0 = 5;

    /* renamed from: c0 */
    public static final int f149847c0 = 50;

    /* renamed from: d0 */
    public static float f149848d0 = 1.4f;

    /* renamed from: A */
    public C41253b f149849A;

    /* renamed from: B */
    public C41253b f149850B;

    /* renamed from: C */
    public C41253b f149851C;

    /* renamed from: D */
    public C41253b f149852D;

    /* renamed from: E */
    public C41253b f149853E;

    /* renamed from: F */
    public int f149854F;

    /* renamed from: G */
    public int f149855G;

    /* renamed from: H */
    public int f149856H;

    /* renamed from: I */
    public int[][] f149857I;

    /* renamed from: J */
    public int f149858J;

    /* renamed from: K */
    public int f149859K;

    /* renamed from: L */
    public int f149860L;

    /* renamed from: M */
    public int f149861M;

    /* renamed from: N */
    public int f149862N;

    /* renamed from: O */
    public int f149863O;

    /* renamed from: a */
    public int f149871a;

    /* renamed from: b */
    public String f149872b;

    /* renamed from: c */
    public Map<String, ?> f149873c;

    /* renamed from: d */
    public int f149874d;

    /* renamed from: e */
    public int f149875e;

    /* renamed from: f */
    public int f149876f;

    /* renamed from: l */
    public float f149882l;

    /* renamed from: m */
    public float f149883m;

    /* renamed from: n */
    public float f149884n;

    /* renamed from: o */
    public float f149885o;

    /* renamed from: p */
    public float f149886p;

    /* renamed from: q */
    public float f149887q;

    /* renamed from: r */
    public Drawable f149888r;

    /* renamed from: s */
    @ColorInt
    public int f149889s;

    /* renamed from: t */
    public int f149890t;

    /* renamed from: u */
    public boolean f149891u;

    /* renamed from: v */
    public String f149892v;

    /* renamed from: w */
    public boolean f149893w;

    /* renamed from: y */
    public C33336c f149895y;

    /* renamed from: z */
    public boolean f149896z;

    /* renamed from: g */
    public int[] f149877g = new int[4];

    /* renamed from: h */
    public int[] f149878h = new int[4];

    /* renamed from: i */
    public int[] f149879i = new int[2];

    /* renamed from: j */
    public int[] f149880j = new int[2];

    /* renamed from: k */
    public float f149881k = 1.0f;

    /* renamed from: x */
    public boolean f149894x = true;

    /* renamed from: P */
    public final List<C41253b> f149864P = new ArrayList();

    /* renamed from: Q */
    public final int f149865Q = 69638;

    /* renamed from: R */
    public final int f149866R = 65543;

    /* renamed from: S */
    public final int f149867S = 69637;

    /* renamed from: T */
    public final int f149868T = 69635;

    /* renamed from: U */
    public final int f149869U = 4103;

    /* renamed from: V */
    public final int f149870V = 69639;

    /* renamed from: A */
    public static boolean m166895A(int i11, int i12) {
        return (i11 & i12) != 0;
    }

    /* renamed from: B */
    public boolean m166896B() {
        return m166947z(2);
    }

    /* renamed from: F */
    public boolean m166900F() {
        return m166947z(1);
    }

    /* renamed from: K */
    public boolean m166905K() {
        this.f149854F = 0;
        C41253b c41253b = this.f149849A;
        if (c41253b != null && c41253b.m166852M()) {
            this.f149854F = 1;
        }
        C41253b c41253b2 = this.f149851C;
        if (c41253b2 != null && c41253b2.m166852M()) {
            this.f149854F |= 2;
        }
        C41253b c41253b3 = this.f149850B;
        if (c41253b3 != null && c41253b3.m166852M()) {
            this.f149854F |= 4096;
        }
        C41253b c41253b4 = this.f149852D;
        if (c41253b4 != null && c41253b4.m166852M()) {
            this.f149854F |= 65536;
        }
        C41253b c41253b5 = this.f149853E;
        if (c41253b5 != null && c41253b5.m166852M()) {
            this.f149854F |= 63;
        }
        return true;
    }

    /* renamed from: O */
    public boolean m166909O(boolean z11, boolean z12) {
        boolean z13 = z11 & z12;
        C41253b c41253b = this.f149851C;
        if (c41253b != null) {
            c41253b.m166863Y(z13);
        }
        return m166915U(2, z13 || z12);
    }

    /* renamed from: Q */
    public boolean m166911Q(boolean z11, boolean z12) {
        boolean z13 = z11 & z12;
        C41253b c41253b = this.f149850B;
        if (c41253b != null) {
            c41253b.m166863Y(z13);
        }
        return m166915U(4096, z13 || z12);
    }

    /* renamed from: T */
    public boolean m166914T(boolean z11, boolean z12) {
        boolean z13 = z11 & z12;
        C41253b c41253b = this.f149852D;
        if (c41253b != null) {
            c41253b.m166863Y(z13);
        }
        return m166915U(65536, z13 || z12);
    }

    /* renamed from: X */
    public boolean m166918X(boolean z11, boolean z12) {
        boolean z13 = z11 & z12;
        C41253b c41253b = this.f149849A;
        if (c41253b != null) {
            c41253b.m166863Y(z13);
        }
        return m166915U(1, z13 || z12);
    }

    /* renamed from: Y */
    public boolean m166919Y(boolean z11, boolean z12) {
        boolean z13 = z11 & z12;
        C41253b c41253b = this.f149853E;
        if (c41253b != null) {
            c41253b.m166863Y(z13);
        }
        return m166915U(4, z13 || z12);
    }

    /* renamed from: C */
    public boolean m166897C() {
        return this.f149892v.contentEquals("uppercase");
    }

    /* renamed from: D */
    public boolean m166898D() {
        return this.f149863O == 2;
    }

    /* renamed from: E */
    public boolean m166899E() {
        C41253b c41253b = this.f149849A;
        return c41253b != null && c41253b.m166852M() && (this.f149854F & 69638) == 0;
    }

    /* renamed from: G */
    public final void m166901G(Map<String, ?> map, boolean z11) {
        double d11;
        this.f149864P.clear();
        this.f149881k = 1.0f;
        Map<String, List<Map<String, Object>>> map2 = (Map) map.get("keys");
        int iM166929h = m166929h();
        int iM166944w = m166944w();
        int size = map2.size();
        int[] iArrM166921a = z11 ? m166921a(map2) : new int[size];
        float f11 = 0.0f;
        int i11 = 0;
        float f12 = 0.0f;
        while (i11 < size) {
            List<Map<String, Object>> list = map2.get("row_" + i11);
            int i12 = iArrM166921a[i11];
            float f13 = (((float) iM166929h) / 2.0f) + f11;
            int i13 = 0;
            for (Map<String, Object> map3 : list) {
                double dM169600p = (C41921b.m169600p(map3, "width", f11) * this.f149876f) / 100.0f;
                if (dM169600p <= 0.0d) {
                    dM169600p = this.f149882l;
                }
                int[] iArr = iArrM166921a;
                double d12 = iM166929h;
                double d13 = dM169600p - d12;
                if (map3.containsKey("click")) {
                    C41253b c41253b = new C41253b(map3);
                    if (c41253b.m166889u() < 0.0f) {
                        c41253b.f149836v = this.f149885o;
                    }
                    if (c41253b.m166887s() < 0.0f) {
                        c41253b.f149838x = this.f149886p;
                    }
                    c41253b.m166870c0((int) f13);
                    c41253b.m166872d0((int) f12);
                    d11 = d12;
                    c41253b.m166868b0((int) Math.ceil(d13));
                    c41253b.m166862X(i12);
                    c41253b.m166861W(iM166929h);
                    c41253b.m166866a0(i11);
                    c41253b.m166859U(i13);
                    m166913S(c41253b, size, list.size());
                    m166916V(c41253b.m166869c(), c41253b);
                    this.f149864P.add(c41253b);
                    i13++;
                } else {
                    d11 = d12;
                }
                f13 = (float) (f13 + d13 + d11);
                iArrM166921a = iArr;
                f11 = 0.0f;
            }
            int[] iArr2 = iArrM166921a;
            if (i11 != size - 1) {
                i12 += iM166944w;
            }
            f12 += i12;
            i11++;
            iArrM166921a = iArr2;
            f11 = 0.0f;
        }
        int i14 = this.f149876f;
        this.f149859K = i14;
        this.f149861M = i14 + m166937p() + m166938q();
        if (z11) {
            int i15 = (int) f12;
            this.f149860L = i15;
            this.f149862N = i15 + m166939r() + m166936o();
        } else {
            this.f149860L = (this.f149875e - m166939r()) - m166936o();
            this.f149862N = this.f149875e;
        }
        m166910P();
    }

    /* renamed from: H */
    public boolean m166902H() {
        C41253b c41253b = this.f149849A;
        if (c41253b == null || !c41253b.m166852M()) {
            return m166947z(1) && Rime.isAsciiMode();
        }
        return true;
    }

    /* renamed from: I */
    public boolean m166903I() {
        C41253b c41253b = this.f149849A;
        boolean zM166915U = (c41253b == null || c41253b.m166852M()) ? false : m166915U(1, false);
        C41253b c41253b2 = this.f149851C;
        if (c41253b2 != null && !c41253b2.m166852M()) {
            zM166915U = zM166915U || m166915U(2, false);
        }
        C41253b c41253b3 = this.f149850B;
        if (c41253b3 != null && !c41253b3.m166852M()) {
            zM166915U = zM166915U || m166915U(4096, false);
        }
        C41253b c41253b4 = this.f149852D;
        if (c41253b4 != null && !c41253b4.m166852M()) {
            zM166915U = zM166915U || m166915U(65536, false);
        }
        C41253b c41253b5 = this.f149853E;
        return (c41253b5 == null || c41253b5.m166852M()) ? zM166915U : zM166915U || m166915U(63, false);
    }

    /* renamed from: L */
    public boolean m166906L() {
        C41253b c41253b = this.f149849A;
        if (c41253b == null || c41253b.m166852M()) {
            return false;
        }
        return m166915U(1, false);
    }

    /* renamed from: M */
    public boolean m166907M(int i11) {
        int i12 = this.f149862N;
        if (i12 > i11) {
            float f11 = i11 * 1.0f;
            this.f149881k = f11 / this.f149875e;
            this.f149860L = (i11 - m166939r()) - m166936o();
            this.f149862N = i11;
            m166904J(f11 / i12);
            return true;
        }
        if (i12 >= i11 || Math.abs(this.f149875e - i12) <= Math.abs(i11 - this.f149875e)) {
            return false;
        }
        this.f149881k = 1.0f;
        int i13 = this.f149875e;
        this.f149860L = (i13 - m166939r()) - m166936o();
        this.f149862N = this.f149875e;
        m166904J((i13 * 1.0f) / this.f149862N);
        return true;
    }

    /* renamed from: P */
    public final void m166910P() {
        List<C33335b> list;
        C33336c c33336c = this.f149895y;
        if (c33336c == null || (list = c33336c.f127867f) == null || list.size() != 1) {
            return;
        }
        C33335b c33335b = this.f149895y.f127867f.get(0);
        for (C41253b c41253b : this.f149864P) {
            if (c41253b.m166841B() == 0) {
                c33335b.m135133j(c41253b.m166848I());
            } else if (c41253b.m166841B() == c33335b.f127849e) {
                c33335b.m135132i(c41253b.m166847H());
                c33335b.m135131h(c41253b.m166846G());
                c33335b.m135129f(c41253b.m166848I() - m166944w());
                return;
            }
        }
    }

    /* renamed from: R */
    public void m166912R(int i11) {
        this.f149860L = i11;
    }

    /* renamed from: V */
    public void m166916V(int i11, C41253b c41253b) {
        if (i11 == 59 || i11 == 60) {
            this.f149849A = c41253b;
            return;
        }
        if (i11 == 113 || i11 == 114) {
            this.f149850B = c41253b;
            return;
        }
        if (i11 == 117 || i11 == 118) {
            this.f149852D = c41253b;
            return;
        }
        if (i11 == 57 || i11 == 58) {
            this.f149851C = c41253b;
        } else if (i11 == 63) {
            this.f149853E = c41253b;
        }
    }

    /* renamed from: W */
    public void m166917W(int i11) {
        this.f149863O = i11;
    }

    /* renamed from: Z */
    public void m166920Z(int i11) {
        this.f149862N = i11;
    }

    /* renamed from: a0 */
    public void m166922a0(int i11) {
        this.f149861M = i11;
    }

    /* renamed from: d */
    public C41253b m166925d() {
        return this.f149851C;
    }

    /* renamed from: e */
    public C41253b m166926e() {
        return this.f149850B;
    }

    /* renamed from: f */
    public float m166927f() {
        return this.f149881k;
    }

    /* renamed from: g */
    public int m166928g() {
        return this.f149860L;
    }

    /* renamed from: i */
    public C33336c m166930i() {
        return this.f149895y;
    }

    /* renamed from: j */
    public List<C41253b> m166931j() {
        return this.f149864P;
    }

    /* renamed from: k */
    public C41253b m166932k() {
        return this.f149852D;
    }

    /* renamed from: l */
    public int m166933l() {
        return this.f149854F;
    }

    /* renamed from: m */
    public int[] m166934m(int i11, int i12) {
        int i13;
        if (this.f149857I == null) {
            m166924c();
        }
        return (i11 < 0 || i11 >= m166943v() || i12 < 0 || i12 >= m166942u() || (i13 = ((i12 / this.f149856H) * 10) + (i11 / this.f149855G)) >= 50) ? new int[0] : this.f149857I[i13];
    }

    /* renamed from: n */
    public int m166935n() {
        return this.f149863O;
    }

    /* renamed from: s */
    public C41253b m166940s() {
        return this.f149849A;
    }

    /* renamed from: t */
    public C41253b m166941t() {
        return this.f149853E;
    }

    /* renamed from: u */
    public int m166942u() {
        return this.f149862N;
    }

    /* renamed from: v */
    public int m166943v() {
        return this.f149861M;
    }

    /* renamed from: x */
    public int m166945x() {
        return this.f149861M;
    }

    /* renamed from: y */
    public boolean m166946y() {
        return this.f149854F != 0;
    }

    /* renamed from: z */
    public boolean m166947z(int i11) {
        return (i11 & this.f149854F) != 0;
    }

    public C41254c(Context context, int i11, String str) {
        this.f149863O = -1;
        this.f149871a = i11;
        this.f149872b = str;
        this.f149863O = context.getResources().getConfiguration().orientation;
        C41499c.m167914a(context, this);
        int iM139330e = C35137c.m139330e(context);
        if (i11 == 2) {
            this.f149875e += C33041a.m134261g(context);
        }
        m166908N(iM139330e);
    }

    /* renamed from: J */
    public final void m166904J(float f11) {
        float fM166944w = m166944w() * f11;
        for (C41253b c41253b : this.f149864P) {
            float fM166880k = (c41253b.m166880k() * f11) + (fM166944w - m166944w());
            if (c41253b.m166841B() > 0) {
                c41253b.m166872d0((int) (c41253b.m166848I() + ((fM166880k - c41253b.m166880k()) * c41253b.m166841B())));
            }
            c41253b.m166862X((int) fM166880k);
        }
        m166910P();
    }

    /* renamed from: N */
    public boolean m166908N(int i11) {
        boolean z11 = false;
        if (!C41499c.m167917d(this, i11)) {
            return false;
        }
        Map<String, ?> map = this.f149873c;
        if (this.f149875e > 0 && this.f149894x) {
            z11 = true;
        }
        m166901G(map, z11);
        int i12 = (int) (this.f149882l * f149848d0);
        this.f149858J = i12 * i12;
        this.f149857I = null;
        return true;
    }

    /* renamed from: S */
    public final void m166913S(C41253b c41253b, int i11, int i12) {
        if (c41253b.m166873e() == 0) {
            c41253b.f149816b |= 1;
        }
        if (c41253b.m166841B() == 0) {
            c41253b.f149816b |= 4;
        }
        if (c41253b.m166873e() == i12 - 1) {
            c41253b.f149816b |= 2;
        }
        if (c41253b.m166841B() == i11 - 1) {
            c41253b.f149816b |= 8;
        }
    }

    /* renamed from: U */
    public final boolean m166915U(int i11, boolean z11) {
        if (m166947z(i11) == z11) {
            return false;
        }
        if (z11) {
            this.f149854F = i11 | this.f149854F;
            return true;
        }
        this.f149854F = (~i11) & this.f149854F;
        return true;
    }

    /* renamed from: a */
    public final int[] m166921a(Map<String, List<Map<String, Object>>> map) {
        int size = map.size();
        int[] iArr = new int[size];
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            List<Map<String, Object>> list = map.get("row_" + i12);
            if (list != null && list.size() > 0) {
                int i13 = (int) this.f149883m;
                iArr[i12] = i13;
                i11 += i13;
            }
        }
        float fM166939r = ((((this.f149875e - m166939r()) - m166936o()) - (m166944w() * (size - 1))) * 1.0f) / i11;
        int[] iArr2 = new int[size];
        for (int i14 = 0; i14 < size; i14++) {
            iArr2[i14] = (int) (iArr[i14] * fM166939r);
        }
        return iArr2;
    }

    /* renamed from: b */
    public boolean m166923b(boolean z11, int i11) {
        boolean zM166863Y;
        C41253b c41253b;
        C41253b c41253b2;
        C41253b c41253b3;
        C41253b c41253b4;
        C41253b c41253b5;
        boolean z12 = !m166947z(i11);
        if (i11 == 1 && (c41253b5 = this.f149849A) != null) {
            zM166863Y = c41253b5.m166863Y(z11);
        } else if (i11 == 2 && (c41253b4 = this.f149851C) != null) {
            zM166863Y = c41253b4.m166863Y(z11);
        } else if (i11 == 4096 && (c41253b3 = this.f149850B) != null) {
            zM166863Y = c41253b3.m166863Y(z11);
        } else if (i11 == 65536 && (c41253b2 = this.f149852D) != null) {
            zM166863Y = c41253b2.m166863Y(z11);
        } else if (i11 == 63 && (c41253b = this.f149853E) != null) {
            zM166863Y = c41253b.m166863Y(z11);
        } else {
            zM166863Y = z11;
        }
        if (z11) {
            return m166915U(i11, zM166863Y);
        }
        return m166915U(i11, z12);
    }

    /* renamed from: c */
    public final void m166924c() {
        this.f149855G = (m166945x() + 9) / 10;
        this.f149856H = (m166928g() + 4) / 5;
        this.f149857I = new int[50][];
        int[] iArr = new int[this.f149864P.size()];
        int i11 = this.f149855G * 10;
        int i12 = this.f149856H * 5;
        int i13 = 0;
        while (i13 < i11) {
            int i14 = 0;
            while (i14 < i12) {
                int i15 = 0;
                for (int i16 = 0; i16 < this.f149864P.size(); i16++) {
                    C41253b c41253b = this.f149864P.get(i16);
                    if (c41253b.m166874e0(i13, i14) < this.f149858J || c41253b.m166874e0((this.f149855G + i13) - 1, i14) < this.f149858J || c41253b.m166874e0((this.f149855G + i13) - 1, (this.f149856H + i14) - 1) < this.f149858J || c41253b.m166874e0(i13, (this.f149856H + i14) - 1) < this.f149858J || c41253b.m166850K(i13, i14) || c41253b.m166850K((this.f149855G + i13) - 1, i14) || c41253b.m166850K((this.f149855G + i13) - 1, (this.f149856H + i14) - 1) || c41253b.m166850K(i13, (this.f149856H + i14) - 1)) {
                        iArr[i15] = i16;
                        i15++;
                    }
                }
                int[] iArr2 = new int[i15];
                System.arraycopy(iArr, 0, iArr2, 0, i15);
                int[][] iArr3 = this.f149857I;
                int i17 = this.f149856H;
                iArr3[((i14 / i17) * 10) + (i13 / this.f149855G)] = iArr2;
                i14 += i17;
            }
            i13 += this.f149855G;
        }
    }

    /* renamed from: h */
    public int m166929h() {
        if (m166898D()) {
            return this.f149880j[0];
        }
        return this.f149879i[0];
    }

    /* renamed from: o */
    public int m166936o() {
        int i11;
        if (m166898D()) {
            i11 = this.f149878h[3];
        } else {
            i11 = this.f149877g[3];
        }
        return (int) (i11 * this.f149881k);
    }

    /* renamed from: p */
    public int m166937p() {
        if (m166898D()) {
            return this.f149878h[0];
        }
        return this.f149877g[0];
    }

    /* renamed from: q */
    public int m166938q() {
        if (m166898D()) {
            return this.f149878h[2];
        }
        return this.f149877g[2];
    }

    /* renamed from: r */
    public int m166939r() {
        int i11;
        if (m166898D()) {
            i11 = this.f149878h[1];
        } else {
            i11 = this.f149877g[1];
        }
        return (int) (i11 * this.f149881k);
    }

    /* renamed from: w */
    public int m166944w() {
        if (m166898D()) {
            return this.f149880j[1];
        }
        return this.f149879i[1];
    }
}
