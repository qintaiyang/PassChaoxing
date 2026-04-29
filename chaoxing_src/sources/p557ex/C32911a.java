package p557ex;

import com.google.zxing.C26985l;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import io.noties.markwon.ext.latex.C34207e;
import kotlin.text.C36700v0;
import p528dx.C32663a;
import p637hx.AbstractC33711k;
import p637hx.C33702b;
import p665ix.C34986a;
import p665ix.C34988c;
import p698jx.C35226a;
import p698jx.C35228c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ex.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C32911a {

    /* renamed from: g */
    public static final int[] f126802g = {3808, 476, 2107, 1799};

    /* renamed from: a */
    public final C33702b f126803a;

    /* renamed from: b */
    public boolean f126804b;

    /* renamed from: c */
    public int f126805c;

    /* renamed from: d */
    public int f126806d;

    /* renamed from: e */
    public int f126807e;

    /* renamed from: f */
    public int f126808f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ex.a$a */
    public static final class a {

        /* renamed from: a */
        public final int f126809a;

        /* renamed from: b */
        public final int f126810b;

        /* renamed from: a */
        public int m133846a() {
            return this.f126809a;
        }

        /* renamed from: b */
        public int m133847b() {
            return this.f126810b;
        }

        /* renamed from: c */
        public C26985l m133848c() {
            return new C26985l(this.f126809a, this.f126810b);
        }

        public String toString() {
            return "<" + this.f126809a + C34207e.f129636e + this.f126810b + C36700v0.f136562f;
        }

        public a(int i11, int i12) {
            this.f126809a = i11;
            this.f126810b = i12;
        }
    }

    /* renamed from: e */
    public static C26985l[] m133829e(C26985l[] c26985lArr, int i11, int i12) {
        float f11 = i12 / (i11 * 2.0f);
        float fM108620c = c26985lArr[0].m108620c() - c26985lArr[2].m108620c();
        float fM108621d = c26985lArr[0].m108621d() - c26985lArr[2].m108621d();
        float fM108620c2 = (c26985lArr[0].m108620c() + c26985lArr[2].m108620c()) / 2.0f;
        float fM108621d2 = (c26985lArr[0].m108621d() + c26985lArr[2].m108621d()) / 2.0f;
        float f12 = fM108620c * f11;
        float f13 = fM108621d * f11;
        C26985l c26985l = new C26985l(fM108620c2 + f12, fM108621d2 + f13);
        C26985l c26985l2 = new C26985l(fM108620c2 - f12, fM108621d2 - f13);
        float fM108620c3 = c26985lArr[1].m108620c() - c26985lArr[3].m108620c();
        float fM108621d3 = c26985lArr[1].m108621d() - c26985lArr[3].m108621d();
        float fM108620c4 = (c26985lArr[1].m108620c() + c26985lArr[3].m108620c()) / 2.0f;
        float fM108621d4 = (c26985lArr[1].m108621d() + c26985lArr[3].m108621d()) / 2.0f;
        float f14 = fM108620c3 * f11;
        float f15 = f11 * fM108621d3;
        return new C26985l[]{c26985l, new C26985l(fM108620c4 + f14, fM108621d4 + f15), c26985l2, new C26985l(fM108620c4 - f14, fM108621d4 - f15)};
    }

    /* renamed from: i */
    public static int m133830i(long j11, boolean z11) throws NotFoundException {
        int i11;
        int i12;
        if (z11) {
            i11 = 7;
            i12 = 2;
        } else {
            i11 = 10;
            i12 = 4;
        }
        int i13 = i11 - i12;
        int[] iArr = new int[i11];
        for (int i14 = i11 - 1; i14 >= 0; i14--) {
            iArr[i14] = ((int) j11) & 15;
            j11 >>= 4;
        }
        try {
            new C35228c(C35226a.f133067k).m140179a(iArr, i13);
            int i15 = 0;
            for (int i16 = 0; i16 < i12; i16++) {
                i15 = (i15 << 4) + iArr[i16];
            }
            return i15;
        } catch (ReedSolomonException unused) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    /* renamed from: n */
    public static int m133831n(int[] iArr, int i11) throws NotFoundException {
        int i12 = 0;
        for (int i13 : iArr) {
            i12 = (i12 << 3) + ((i13 >> (i11 - 2)) << 1) + (i13 & 1);
        }
        int i14 = ((i12 & 1) << 11) + (i12 >> 1);
        for (int i15 = 0; i15 < 4; i15++) {
            if (Integer.bitCount(f126802g[i15] ^ i14) <= 2) {
                return i15;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public C32663a m133832a() throws NotFoundException {
        return m133833b(false);
    }

    /* renamed from: f */
    public final void m133834f(C26985l[] c26985lArr) throws NotFoundException {
        long j11;
        long j12;
        if (!m133842p(c26985lArr[0]) || !m133842p(c26985lArr[1]) || !m133842p(c26985lArr[2]) || !m133842p(c26985lArr[3])) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i11 = this.f126807e * 2;
        int[] iArr = {m133845s(c26985lArr[0], c26985lArr[1], i11), m133845s(c26985lArr[1], c26985lArr[2], i11), m133845s(c26985lArr[2], c26985lArr[3], i11), m133845s(c26985lArr[3], c26985lArr[0], i11)};
        this.f126808f = m133831n(iArr, i11);
        long j13 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            int i13 = iArr[(this.f126808f + i12) % 4];
            if (this.f126804b) {
                j11 = j13 << 7;
                j12 = (i13 >> 1) & 127;
            } else {
                j11 = j13 << 10;
                j12 = ((i13 >> 2) & 992) + ((i13 >> 1) & 31);
            }
            j13 = j11 + j12;
        }
        int iM133830i = m133830i(j13, this.f126804b);
        if (this.f126804b) {
            this.f126805c = (iM133830i >> 6) + 1;
            this.f126806d = (iM133830i & 63) + 1;
        } else {
            this.f126805c = (iM133830i >> 11) + 1;
            this.f126806d = (iM133830i & 2047) + 1;
        }
    }

    /* renamed from: l */
    public final a m133839l() {
        C26985l c26985lM133848c;
        C26985l c26985l;
        C26985l c26985l2;
        C26985l c26985l3;
        C26985l c26985lM133848c2;
        C26985l c26985lM133848c3;
        C26985l c26985lM133848c4;
        C26985l c26985lM133848c5;
        try {
            C26985l[] c26985lArrM138951c = new C34988c(this.f126803a).m138951c();
            c26985l2 = c26985lArrM138951c[0];
            c26985l3 = c26985lArrM138951c[1];
            c26985l = c26985lArrM138951c[2];
            c26985lM133848c = c26985lArrM138951c[3];
        } catch (NotFoundException unused) {
            int iM136474o = this.f126803a.m136474o() / 2;
            int iM136470k = this.f126803a.m136470k() / 2;
            int i11 = iM136474o + 7;
            int i12 = iM136470k - 7;
            C26985l c26985lM133848c6 = m133838k(new a(i11, i12), false, 1, -1).m133848c();
            int i13 = iM136470k + 7;
            C26985l c26985lM133848c7 = m133838k(new a(i11, i13), false, 1, 1).m133848c();
            int i14 = iM136474o - 7;
            C26985l c26985lM133848c8 = m133838k(new a(i14, i13), false, -1, 1).m133848c();
            c26985lM133848c = m133838k(new a(i14, i12), false, -1, -1).m133848c();
            c26985l = c26985lM133848c8;
            c26985l2 = c26985lM133848c6;
            c26985l3 = c26985lM133848c7;
        }
        int iM138944c = C34986a.m138944c((((c26985l2.m108620c() + c26985lM133848c.m108620c()) + c26985l3.m108620c()) + c26985l.m108620c()) / 4.0f);
        int iM138944c2 = C34986a.m138944c((((c26985l2.m108621d() + c26985lM133848c.m108621d()) + c26985l3.m108621d()) + c26985l.m108621d()) / 4.0f);
        try {
            C26985l[] c26985lArrM138951c2 = new C34988c(this.f126803a, 15, iM138944c, iM138944c2).m138951c();
            c26985lM133848c2 = c26985lArrM138951c2[0];
            c26985lM133848c3 = c26985lArrM138951c2[1];
            c26985lM133848c4 = c26985lArrM138951c2[2];
            c26985lM133848c5 = c26985lArrM138951c2[3];
        } catch (NotFoundException unused2) {
            int i15 = iM138944c + 7;
            int i16 = iM138944c2 - 7;
            c26985lM133848c2 = m133838k(new a(i15, i16), false, 1, -1).m133848c();
            int i17 = iM138944c2 + 7;
            c26985lM133848c3 = m133838k(new a(i15, i17), false, 1, 1).m133848c();
            int i18 = iM138944c - 7;
            c26985lM133848c4 = m133838k(new a(i18, i17), false, -1, 1).m133848c();
            c26985lM133848c5 = m133838k(new a(i18, i16), false, -1, -1).m133848c();
        }
        return new a(C34986a.m138944c((((c26985lM133848c2.m108620c() + c26985lM133848c5.m108620c()) + c26985lM133848c3.m108620c()) + c26985lM133848c4.m108620c()) / 4.0f), C34986a.m138944c((((c26985lM133848c2.m108621d() + c26985lM133848c5.m108621d()) + c26985lM133848c3.m108621d()) + c26985lM133848c4.m108621d()) / 4.0f));
    }

    /* renamed from: g */
    public final C26985l[] m133835g(a aVar) throws NotFoundException {
        this.f126807e = 1;
        a aVar2 = aVar;
        a aVar3 = aVar2;
        a aVar4 = aVar3;
        a aVar5 = aVar4;
        boolean z11 = true;
        while (this.f126807e < 9) {
            a aVarM133838k = m133838k(aVar2, z11, 1, -1);
            a aVarM133838k2 = m133838k(aVar3, z11, 1, 1);
            a aVarM133838k3 = m133838k(aVar4, z11, -1, 1);
            a aVarM133838k4 = m133838k(aVar5, z11, -1, -1);
            if (this.f126807e > 2) {
                double dM133828d = (m133828d(aVarM133838k4, aVarM133838k) * this.f126807e) / (m133828d(aVar5, aVar2) * (this.f126807e + 2));
                if (dM133828d < 0.75d || dM133828d > 1.25d || !m133843q(aVarM133838k, aVarM133838k2, aVarM133838k3, aVarM133838k4)) {
                    break;
                }
            }
            z11 = !z11;
            this.f126807e++;
            aVar5 = aVarM133838k4;
            aVar2 = aVarM133838k;
            aVar3 = aVarM133838k2;
            aVar4 = aVarM133838k3;
        }
        int i11 = this.f126807e;
        if (i11 != 5 && i11 != 7) {
            throw NotFoundException.getNotFoundInstance();
        }
        this.f126804b = i11 == 5;
        C26985l[] c26985lArr = {new C26985l(aVar2.m133846a() + 0.5f, aVar2.m133847b() - 0.5f), new C26985l(aVar3.m133846a() + 0.5f, aVar3.m133847b() + 0.5f), new C26985l(aVar4.m133846a() - 0.5f, aVar4.m133847b() + 0.5f), new C26985l(aVar5.m133846a() - 0.5f, aVar5.m133847b() - 0.5f)};
        int i12 = this.f126807e;
        return m133829e(c26985lArr, (i12 * 2) - 3, i12 * 2);
    }

    /* renamed from: j */
    public final int m133837j() {
        if (this.f126804b) {
            return (this.f126805c * 4) + 11;
        }
        int i11 = this.f126805c;
        return (i11 * 4) + ((((i11 * 2) + 6) / 15) * 2) + 15;
    }

    /* renamed from: m */
    public final C26985l[] m133840m(C26985l[] c26985lArr) {
        return m133829e(c26985lArr, this.f126807e * 2, m133837j());
    }

    /* renamed from: o */
    public final boolean m133841o(int i11, int i12) {
        return i11 >= 0 && i11 < this.f126803a.m136474o() && i12 >= 0 && i12 < this.f126803a.m136470k();
    }

    /* renamed from: q */
    public final boolean m133843q(a aVar, a aVar2, a aVar3, a aVar4) {
        a aVar5 = new a(Math.max(0, aVar.m133846a() - 3), Math.min(this.f126803a.m136470k() - 1, aVar.m133847b() + 3));
        a aVar6 = new a(Math.max(0, aVar2.m133846a() - 3), Math.max(0, aVar2.m133847b() - 3));
        a aVar7 = new a(Math.min(this.f126803a.m136474o() - 1, aVar3.m133846a() + 3), Math.max(0, Math.min(this.f126803a.m136470k() - 1, aVar3.m133847b() - 3)));
        a aVar8 = new a(Math.min(this.f126803a.m136474o() - 1, aVar4.m133846a() + 3), Math.min(this.f126803a.m136470k() - 1, aVar4.m133847b() + 3));
        int iM133836h = m133836h(aVar8, aVar5);
        return iM133836h != 0 && m133836h(aVar5, aVar6) == iM133836h && m133836h(aVar6, aVar7) == iM133836h && m133836h(aVar7, aVar8) == iM133836h;
    }

    public C32911a(C33702b c33702b) {
        this.f126803a = c33702b;
    }

    /* renamed from: c */
    public static float m133827c(C26985l c26985l, C26985l c26985l2) {
        return C34986a.m138942a(c26985l.m108620c(), c26985l.m108621d(), c26985l2.m108620c(), c26985l2.m108621d());
    }

    /* renamed from: d */
    public static float m133828d(a aVar, a aVar2) {
        return C34986a.m138943b(aVar.m133846a(), aVar.m133847b(), aVar2.m133846a(), aVar2.m133847b());
    }

    /* renamed from: b */
    public C32663a m133833b(boolean z11) throws NotFoundException {
        C26985l[] c26985lArrM133835g = m133835g(m133839l());
        if (z11) {
            C26985l c26985l = c26985lArrM133835g[0];
            c26985lArrM133835g[0] = c26985lArrM133835g[2];
            c26985lArrM133835g[2] = c26985l;
        }
        m133834f(c26985lArrM133835g);
        C33702b c33702b = this.f126803a;
        int i11 = this.f126808f;
        return new C32663a(m133844r(c33702b, c26985lArrM133835g[i11 % 4], c26985lArrM133835g[(i11 + 1) % 4], c26985lArrM133835g[(i11 + 2) % 4], c26985lArrM133835g[(i11 + 3) % 4]), m133840m(c26985lArrM133835g), this.f126804b, this.f126806d, this.f126805c);
    }

    /* renamed from: h */
    public final int m133836h(a aVar, a aVar2) {
        float fM133828d = m133828d(aVar, aVar2);
        boolean z11 = false;
        if (fM133828d == 0.0f) {
            return 0;
        }
        float fM133846a = (aVar2.m133846a() - aVar.m133846a()) / fM133828d;
        float fM133847b = (aVar2.m133847b() - aVar.m133847b()) / fM133828d;
        float fM133846a2 = aVar.m133846a();
        float fM133847b2 = aVar.m133847b();
        boolean zM136467f = this.f126803a.m136467f(aVar.m133846a(), aVar.m133847b());
        int iFloor = (int) Math.floor(fM133828d);
        int i11 = 0;
        for (int i12 = 0; i12 < iFloor; i12++) {
            if (this.f126803a.m136467f(C34986a.m138944c(fM133846a2), C34986a.m138944c(fM133847b2)) != zM136467f) {
                i11++;
            }
            fM133846a2 += fM133846a;
            fM133847b2 += fM133847b;
        }
        float f11 = i11 / fM133828d;
        if (f11 > 0.1f && f11 < 0.9f) {
            return 0;
        }
        if (f11 <= 0.1f) {
            z11 = true;
        }
        if (z11 == zM136467f) {
            return 1;
        }
        return -1;
    }

    /* renamed from: k */
    public final a m133838k(a aVar, boolean z11, int i11, int i12) {
        int iM133846a = aVar.m133846a() + i11;
        int iM133847b = aVar.m133847b();
        while (true) {
            iM133847b += i12;
            if (!m133841o(iM133846a, iM133847b) || this.f126803a.m136467f(iM133846a, iM133847b) != z11) {
                break;
            }
            iM133846a += i11;
        }
        int i13 = iM133846a - i11;
        int i14 = iM133847b - i12;
        while (m133841o(i13, i14) && this.f126803a.m136467f(i13, i14) == z11) {
            i13 += i11;
        }
        int i15 = i13 - i11;
        while (m133841o(i15, i14) && this.f126803a.m136467f(i15, i14) == z11) {
            i14 += i12;
        }
        return new a(i15, i14 - i12);
    }

    /* renamed from: p */
    public final boolean m133842p(C26985l c26985l) {
        return m133841o(C34986a.m138944c(c26985l.m108620c()), C34986a.m138944c(c26985l.m108621d()));
    }

    /* renamed from: r */
    public final C33702b m133844r(C33702b c33702b, C26985l c26985l, C26985l c26985l2, C26985l c26985l3, C26985l c26985l4) throws NotFoundException {
        AbstractC33711k abstractC33711kM136531b = AbstractC33711k.m136531b();
        int iM133837j = m133837j();
        float f11 = iM133837j / 2.0f;
        int i11 = this.f126807e;
        float f12 = f11 - i11;
        float f13 = f11 + i11;
        return abstractC33711kM136531b.mo136504c(c33702b, iM133837j, iM133837j, f12, f12, f13, f12, f13, f13, f12, f13, c26985l.m108620c(), c26985l.m108621d(), c26985l2.m108620c(), c26985l2.m108621d(), c26985l3.m108620c(), c26985l3.m108621d(), c26985l4.m108620c(), c26985l4.m108621d());
    }

    /* renamed from: s */
    public final int m133845s(C26985l c26985l, C26985l c26985l2, int i11) {
        float fM133827c = m133827c(c26985l, c26985l2);
        float f11 = fM133827c / i11;
        float fM108620c = c26985l.m108620c();
        float fM108621d = c26985l.m108621d();
        float fM108620c2 = ((c26985l2.m108620c() - c26985l.m108620c()) * f11) / fM133827c;
        float fM108621d2 = (f11 * (c26985l2.m108621d() - c26985l.m108621d())) / fM133827c;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            float f12 = i13;
            if (this.f126803a.m136467f(C34986a.m138944c((f12 * fM108620c2) + fM108620c), C34986a.m138944c((f12 * fM108621d2) + fM108621d))) {
                i12 |= 1 << ((i11 - i13) - 1);
            }
        }
        return i12;
    }
}
