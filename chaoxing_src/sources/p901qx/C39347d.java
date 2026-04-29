package p901qx;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26984k;
import com.google.zxing.C26985l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.oned.AbstractC27009q;
import com.google.zxing.oned.rss.expanded.decoders.AbstractC27020j;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p501d1.C32362k;
import p501d1.InterfaceC32369r;
import p637hx.C33701a;
import p665ix.C34986a;
import p866px.AbstractC39147a;
import p866px.C39148b;
import p866px.C39149c;
import p866px.C39152f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qx.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C39347d extends AbstractC39147a {

    /* renamed from: A */
    public static final int f143067A = 11;

    /* renamed from: t */
    public static final int f143073t = 0;

    /* renamed from: u */
    public static final int f143074u = 1;

    /* renamed from: v */
    public static final int f143075v = 2;

    /* renamed from: w */
    public static final int f143076w = 3;

    /* renamed from: x */
    public static final int f143077x = 4;

    /* renamed from: y */
    public static final int f143078y = 5;

    /* renamed from: k */
    public final List<C39345b> f143080k = new ArrayList(11);

    /* renamed from: l */
    public final List<C39346c> f143081l = new ArrayList();

    /* renamed from: m */
    public final int[] f143082m = new int[2];

    /* renamed from: n */
    public boolean f143083n;

    /* renamed from: o */
    public static final int[] f143068o = {7, 5, 4, 3, 1};

    /* renamed from: p */
    public static final int[] f143069p = {4, 20, 52, 104, 204};

    /* renamed from: q */
    public static final int[] f143070q = {0, 348, ConfigurationName.BASE_Y_POS, 2948, 3988};

    /* renamed from: r */
    public static final int[][] f143071r = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};

    /* renamed from: s */
    public static final int[][] f143072s = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, InterfaceC32369r.f125252x0, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, 209, 205}, new int[]{193, 157, 49, InterfaceC32369r.f125133A0, 19, 57, InterfaceC32369r.f125179X0, 91}, new int[]{62, 186, InterfaceC32369r.f125245u0, 197, InterfaceC32369r.f125175V0, 85, 44, InterfaceC32369r.f125242t0}, new int[]{185, 133, 188, InterfaceC32369r.f125250w0, 4, 12, 36, 108}, new int[]{113, 128, InterfaceC32369r.f125183Z0, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, InterfaceC32369r.f125155L0, 52, InterfaceC32369r.f125151J0}, new int[]{46, 138, 203, InterfaceC32369r.f125222m1, InterfaceC32369r.f125248v0, 206, C32362k.f125020i, InterfaceC32369r.f125171T0}, new int[]{76, 17, 51, 153, 37, 111, 122, InterfaceC32369r.f125149I0}, new int[]{43, InterfaceC32369r.f125233q0, InterfaceC32369r.f125192c1, 106, 107, 110, 119, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, InterfaceC32369r.f125195d1}, new int[]{109, 116, 137, 200, InterfaceC32369r.f125198e1, 112, 125, InterfaceC32369r.f125167R0}, new int[]{70, 210, 208, 202, InterfaceC32369r.f125216k1, 130, InterfaceC32369r.f125201f1, 115}, new int[]{134, InterfaceC32369r.f125228o1, InterfaceC32369r.f125141E0, 31, 93, 68, 204, InterfaceC32369r.f125225n1}, new int[]{148, 22, 66, 198, InterfaceC32369r.f125181Y0, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, InterfaceC32369r.f125147H0, 40}, new int[]{120, InterfaceC32369r.f125137C0, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, InterfaceC32369r.f125246u1, InterfaceC32369r.f125189b1}, new int[]{103, 98, 83, 38, 114, 131, InterfaceC32369r.f125210i1, InterfaceC32369r.f125218l0}, new int[]{161, 61, InterfaceC32369r.f125213j1, 127, InterfaceC32369r.f125177W0, 88, 53, InterfaceC32369r.f125157M0}, new int[]{55, InterfaceC32369r.f125169S0, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, InterfaceC32369r.f125237r1, 160, 58, InterfaceC32369r.f125186a1, 100, 89}};

    /* renamed from: z */
    public static final int[][] f143079z = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    /* renamed from: I */
    public static void m160074I(int[] iArr) {
        int length = iArr.length;
        for (int i11 = 0; i11 < length / 2; i11++) {
            int i12 = iArr[i11];
            int i13 = (length - i11) - 1;
            iArr[i11] = iArr[i13];
            iArr[i13] = i12;
        }
    }

    /* renamed from: F */
    public final C39149c m160077F(C33701a c33701a, int i11, boolean z11) {
        int iM136449m;
        int i12;
        int i13;
        if (z11) {
            int i14 = this.f143082m[0] - 1;
            while (i14 >= 0 && !c33701a.m136446j(i14)) {
                i14--;
            }
            int i15 = i14 + 1;
            int[] iArr = this.f143082m;
            i13 = iArr[0] - i15;
            iM136449m = iArr[1];
            i12 = i15;
        } else {
            int[] iArr2 = this.f143082m;
            int i16 = iArr2[0];
            iM136449m = c33701a.m136449m(iArr2[1] + 1);
            i12 = i16;
            i13 = iM136449m - this.f143082m[1];
        }
        int i17 = iM136449m;
        int[] iArrM159434k = m159434k();
        System.arraycopy(iArrM159434k, 0, iArrM159434k, 1, iArrM159434k.length - 1);
        iArrM159434k[0] = i13;
        try {
            return new C39149c(AbstractC39147a.m159432r(iArrM159434k, f143071r), new int[]{i12, i17}, i12, i17, i11);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    /* renamed from: J */
    public final void m160079J(int i11) {
        boolean zM160068c = false;
        int i12 = 0;
        boolean zM160068c2 = false;
        while (true) {
            if (i12 >= this.f143081l.size()) {
                break;
            }
            C39346c c39346c = this.f143081l.get(i12);
            if (c39346c.m160067b() > i11) {
                zM160068c = c39346c.m160068c(this.f143080k);
                break;
            } else {
                zM160068c2 = c39346c.m160068c(this.f143080k);
                i12++;
            }
        }
        if (zM160068c || zM160068c2 || m160071D(this.f143080k, this.f143081l)) {
            return;
        }
        this.f143081l.add(i12, new C39346c(this.f143080k, i11));
        m160073G(this.f143080k, this.f143081l);
    }

    /* renamed from: y */
    public List<C39345b> m160085y(int i11, C33701a c33701a) throws NotFoundException {
        boolean z11 = false;
        while (!z11) {
            try {
                List<C39345b> list = this.f143080k;
                list.add(m160078H(c33701a, list, i11));
            } catch (NotFoundException e11) {
                if (this.f143080k.isEmpty()) {
                    throw e11;
                }
                z11 = true;
            }
        }
        if (m160081t()) {
            return this.f143080k;
        }
        boolean zIsEmpty = this.f143081l.isEmpty();
        m160079J(i11);
        if (!zIsEmpty) {
            List<C39345b> listM160083v = m160083v(false);
            if (listM160083v != null) {
                return listM160083v;
            }
            List<C39345b> listM160083v2 = m160083v(true);
            if (listM160083v2 != null) {
                return listM160083v2;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: E */
    public static boolean m160072E(List<C39345b> list) {
        for (int[] iArr : f143079z) {
            if (list.size() <= iArr.length) {
                for (int i11 = 0; i11 < list.size(); i11++) {
                    if (list.get(i11).m160062a().m159443c() != iArr[i11]) {
                        break;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: B */
    public List<C39346c> m160076B() {
        return this.f143081l;
    }

    @Override // com.google.zxing.oned.AbstractC27009q
    /* renamed from: b */
    public C26984k mo108644b(int i11, C33701a c33701a, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.f143080k.clear();
        this.f143083n = false;
        try {
            return m160075w(m160085y(i11, c33701a));
        } catch (NotFoundException unused) {
            this.f143080k.clear();
            this.f143083n = true;
            return m160075w(m160085y(i11, c33701a));
        }
    }

    @Override // com.google.zxing.oned.AbstractC27009q, com.google.zxing.InterfaceC26983j
    public void reset() {
        this.f143080k.clear();
        this.f143081l.clear();
    }

    /* renamed from: t */
    public final boolean m160081t() {
        C39345b c39345b = this.f143080k.get(0);
        C39148b c39148bM160063b = c39345b.m160063b();
        C39148b c39148bM160064c = c39345b.m160064c();
        if (c39148bM160064c == null) {
            return false;
        }
        int iM159439a = c39148bM160064c.m159439a();
        int i11 = 2;
        for (int i12 = 1; i12 < this.f143080k.size(); i12++) {
            C39345b c39345b2 = this.f143080k.get(i12);
            iM159439a += c39345b2.m160063b().m159439a();
            int i13 = i11 + 1;
            C39148b c39148bM160064c2 = c39345b2.m160064c();
            if (c39148bM160064c2 != null) {
                iM159439a += c39148bM160064c2.m159439a();
                i11 += 2;
            } else {
                i11 = i13;
            }
        }
        return ((i11 + (-4)) * 211) + (iM159439a % 211) == c39148bM160063b.m159440b();
    }

    /* renamed from: u */
    public final List<C39345b> m160082u(List<C39346c> list, int i11) throws NotFoundException {
        while (i11 < this.f143081l.size()) {
            C39346c c39346c = this.f143081l.get(i11);
            this.f143080k.clear();
            Iterator<C39346c> it = list.iterator();
            while (it.hasNext()) {
                this.f143080k.addAll(it.next().m160066a());
            }
            this.f143080k.addAll(c39346c.m160066a());
            if (m160072E(this.f143080k)) {
                if (m160081t()) {
                    return this.f143080k;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(c39346c);
                try {
                    return m160082u(arrayList, i11 + 1);
                } catch (NotFoundException unused) {
                    continue;
                }
            }
            i11++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: v */
    public final List<C39345b> m160083v(boolean z11) {
        List<C39345b> listM160082u = null;
        if (this.f143081l.size() > 25) {
            this.f143081l.clear();
            return null;
        }
        this.f143080k.clear();
        if (z11) {
            Collections.reverse(this.f143081l);
        }
        try {
            listM160082u = m160082u(new ArrayList(), 0);
        } catch (NotFoundException unused) {
        }
        if (z11) {
            Collections.reverse(this.f143081l);
        }
        return listM160082u;
    }

    /* renamed from: x */
    public C39148b m160084x(C33701a c33701a, C39149c c39149c, boolean z11, boolean z12) throws NotFoundException {
        int[] iArrM159433j = m159433j();
        Arrays.fill(iArrM159433j, 0);
        if (z12) {
            AbstractC27009q.m108683g(c33701a, c39149c.m159442b()[0], iArrM159433j);
        } else {
            AbstractC27009q.m108682f(c33701a, c39149c.m159442b()[1], iArrM159433j);
            int i11 = 0;
            for (int length = iArrM159433j.length - 1; i11 < length; length--) {
                int i12 = iArrM159433j[i11];
                iArrM159433j[i11] = iArrM159433j[length];
                iArrM159433j[length] = i12;
                i11++;
            }
        }
        float fM138945d = C34986a.m138945d(iArrM159433j) / 17;
        float f11 = (c39149c.m159442b()[1] - c39149c.m159442b()[0]) / 15.0f;
        if (Math.abs(fM138945d - f11) / f11 > 0.3f) {
            throw NotFoundException.getNotFoundInstance();
        }
        int[] iArrM159437n = m159437n();
        int[] iArrM159435l = m159435l();
        float[] fArrM159438o = m159438o();
        float[] fArrM159436m = m159436m();
        for (int i13 = 0; i13 < iArrM159433j.length; i13++) {
            float f12 = (iArrM159433j[i13] * 1.0f) / fM138945d;
            int i14 = (int) (0.5f + f12);
            if (i14 < 1) {
                if (f12 < 0.3f) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i14 = 1;
            } else if (i14 > 8) {
                if (f12 > 8.7f) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i14 = 8;
            }
            int i15 = i13 / 2;
            if ((i13 & 1) == 0) {
                iArrM159437n[i15] = i14;
                fArrM159438o[i15] = f12 - i14;
            } else {
                iArrM159435l[i15] = i14;
                fArrM159436m[i15] = f12 - i14;
            }
        }
        m160080s(17);
        int iM159443c = (((c39149c.m159443c() * 4) + (z11 ? 0 : 2)) + (!z12 ? 1 : 0)) - 1;
        int i16 = 0;
        int i17 = 0;
        for (int length2 = iArrM159437n.length - 1; length2 >= 0; length2--) {
            if (m160070C(c39149c, z11, z12)) {
                i16 += iArrM159437n[length2] * f143072s[iM159443c][length2 * 2];
            }
            i17 += iArrM159437n[length2];
        }
        int i18 = 0;
        for (int length3 = iArrM159435l.length - 1; length3 >= 0; length3--) {
            if (m160070C(c39149c, z11, z12)) {
                i18 += iArrM159435l[length3] * f143072s[iM159443c][(length3 * 2) + 1];
            }
        }
        int i19 = i16 + i18;
        if ((i17 & 1) != 0 || i17 > 13 || i17 < 4) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i21 = (13 - i17) / 2;
        int i22 = f143068o[i21];
        return new C39148b((C39152f.m159456b(iArrM159437n, i22, true) * f143069p[i21]) + C39152f.m159456b(iArrM159435l, 9 - i22, false) + f143070q[i21], i19);
    }

    /* renamed from: A */
    public static int m160069A(C33701a c33701a, int i11) {
        if (c33701a.m136446j(i11)) {
            return c33701a.m136448l(c33701a.m136449m(i11));
        }
        return c33701a.m136449m(c33701a.m136448l(i11));
    }

    /* renamed from: C */
    public static boolean m160070C(C39149c c39149c, boolean z11, boolean z12) {
        if (c39149c.m159443c() == 0 && z11 && z12) {
            return false;
        }
        return true;
    }

    /* renamed from: D */
    public static boolean m160071D(Iterable<C39345b> iterable, Iterable<C39346c> iterable2) {
        for (C39346c c39346c : iterable2) {
            for (C39345b c39345b : iterable) {
                Iterator<C39345b> it = c39346c.m160066a().iterator();
                while (it.hasNext()) {
                    if (c39345b.equals(it.next())) {
                        break;
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: G */
    public static void m160073G(Collection<C39345b> collection, Collection<C39346c> collection2) {
        Iterator<C39346c> it = collection2.iterator();
        while (it.hasNext()) {
            C39346c next = it.next();
            if (next.m160066a().size() != collection.size()) {
                Iterator<C39345b> it2 = next.m160066a().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!collection.contains(it2.next())) {
                            break;
                        }
                    } else {
                        it.remove();
                        break;
                    }
                }
            }
        }
    }

    /* renamed from: w */
    public static C26984k m160075w(List<C39345b> list) throws NotFoundException, FormatException {
        String strMo108700d = AbstractC27020j.m108706a(C39344a.m160061a(list)).mo108700d();
        C26985l[] c26985lArrM159441a = list.get(0).m160062a().m159441a();
        C26985l[] c26985lArrM159441a2 = list.get(list.size() - 1).m160062a().m159441a();
        C26984k c26984k = new C26984k(strMo108700d, null, new C26985l[]{c26985lArrM159441a[0], c26985lArrM159441a[1], c26985lArrM159441a2[0], c26985lArrM159441a2[1]}, BarcodeFormat.RSS_EXPANDED);
        c26984k.m108616j(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]e0");
        return c26984k;
    }

    /* renamed from: H */
    public C39345b m160078H(C33701a c33701a, List<C39345b> list, int i11) throws NotFoundException {
        boolean z11;
        C39149c c39149cM160077F;
        C39148b c39148bM160084x;
        if (list.size() % 2 == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f143083n) {
            z11 = !z11;
        }
        int iM160069A = -1;
        boolean z12 = true;
        do {
            m160086z(c33701a, list, iM160069A);
            c39149cM160077F = m160077F(c33701a, i11, z11);
            if (c39149cM160077F == null) {
                iM160069A = m160069A(c33701a, this.f143082m[0]);
            } else {
                z12 = false;
            }
        } while (z12);
        C39148b c39148bM160084x2 = m160084x(c33701a, c39149cM160077F, z11, true);
        if (!list.isEmpty() && list.get(list.size() - 1).m160065d()) {
            throw NotFoundException.getNotFoundInstance();
        }
        try {
            c39148bM160084x = m160084x(c33701a, c39149cM160077F, z11, false);
        } catch (NotFoundException unused) {
            c39148bM160084x = null;
        }
        return new C39345b(c39148bM160084x2, c39148bM160084x, c39149cM160077F);
    }

    /* renamed from: s */
    public final void m160080s(int i11) throws NotFoundException {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        int iM138945d = C34986a.m138945d(m159437n());
        int iM138945d2 = C34986a.m138945d(m159435l());
        boolean z16 = true;
        boolean z17 = false;
        if (iM138945d > 13) {
            z11 = false;
            z12 = true;
        } else {
            if (iM138945d < 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = false;
        }
        if (iM138945d2 > 13) {
            z13 = false;
            z14 = true;
        } else {
            if (iM138945d2 < 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = false;
        }
        int i12 = (iM138945d + iM138945d2) - i11;
        if ((iM138945d & 1) == 1) {
            z15 = true;
        } else {
            z15 = false;
        }
        if ((iM138945d2 & 1) == 0) {
            z17 = true;
        }
        if (i12 != -1) {
            if (i12 != 0) {
                if (i12 == 1) {
                    if (z15) {
                        if (!z17) {
                            z16 = z11;
                            z12 = true;
                        } else {
                            throw NotFoundException.getNotFoundInstance();
                        }
                    } else if (z17) {
                        z16 = z11;
                        z14 = true;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                } else {
                    throw NotFoundException.getNotFoundInstance();
                }
            } else if (z15) {
                if (z17) {
                    if (iM138945d >= iM138945d2) {
                        z16 = z11;
                        z13 = true;
                        z12 = true;
                    }
                    z14 = true;
                } else {
                    throw NotFoundException.getNotFoundInstance();
                }
            } else if (!z17) {
                z16 = z11;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        } else if (z15) {
            if (z17) {
                throw NotFoundException.getNotFoundInstance();
            }
        } else if (z17) {
            z16 = z11;
            z13 = true;
        } else {
            throw NotFoundException.getNotFoundInstance();
        }
        if (z16) {
            if (!z12) {
                AbstractC39147a.m159430p(m159437n(), m159438o());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z12) {
            AbstractC39147a.m159429i(m159437n(), m159438o());
        }
        if (z13) {
            if (!z14) {
                AbstractC39147a.m159430p(m159435l(), m159438o());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z14) {
            AbstractC39147a.m159429i(m159435l(), m159436m());
        }
    }

    /* renamed from: z */
    public final void m160086z(C33701a c33701a, List<C39345b> list, int i11) throws NotFoundException {
        boolean z11;
        int[] iArrM159434k = m159434k();
        iArrM159434k[0] = 0;
        iArrM159434k[1] = 0;
        iArrM159434k[2] = 0;
        iArrM159434k[3] = 0;
        int iM136450n = c33701a.m136450n();
        if (i11 < 0) {
            if (list.isEmpty()) {
                i11 = 0;
            } else {
                i11 = list.get(list.size() - 1).m160062a().m159442b()[1];
            }
        }
        if (list.size() % 2 != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f143083n) {
            z11 = !z11;
        }
        boolean z12 = false;
        while (true) {
            if (i11 >= iM136450n) {
                break;
            }
            boolean zM136446j = c33701a.m136446j(i11);
            boolean z13 = !zM136446j;
            if (zM136446j) {
                z12 = z13;
                break;
            } else {
                i11++;
                z12 = z13;
            }
        }
        boolean z14 = z12;
        int i12 = 0;
        int i13 = i11;
        while (i11 < iM136450n) {
            if (c33701a.m136446j(i11) != z14) {
                iArrM159434k[i12] = iArrM159434k[i12] + 1;
            } else {
                if (i12 == 3) {
                    if (z11) {
                        m160074I(iArrM159434k);
                    }
                    if (AbstractC39147a.m159431q(iArrM159434k)) {
                        int[] iArr = this.f143082m;
                        iArr[0] = i13;
                        iArr[1] = i11;
                        return;
                    }
                    if (z11) {
                        m160074I(iArrM159434k);
                    }
                    i13 += iArrM159434k[0] + iArrM159434k[1];
                    iArrM159434k[0] = iArrM159434k[2];
                    iArrM159434k[1] = iArrM159434k[3];
                    iArrM159434k[2] = 0;
                    iArrM159434k[3] = 0;
                    i12--;
                } else {
                    i12++;
                }
                iArrM159434k[i12] = 1;
                z14 = !z14;
            }
            i11++;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
