package p752lx;

import com.google.zxing.C26985l;
import com.google.zxing.NotFoundException;
import p637hx.AbstractC33711k;
import p637hx.C33702b;
import p637hx.C33706f;
import p665ix.C34988c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lx.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C37568a {

    /* renamed from: a */
    public final C33702b f138578a;

    /* renamed from: b */
    public final C34988c f138579b;

    /* renamed from: a */
    public final C26985l m154475a(C26985l[] c26985lArr) {
        C26985l c26985l = c26985lArr[0];
        C26985l c26985l2 = c26985lArr[1];
        C26985l c26985l3 = c26985lArr[2];
        C26985l c26985l4 = c26985lArr[3];
        int iM154481j = m154481j(c26985l, c26985l4);
        C26985l c26985lM154474h = m154474h(c26985l, c26985l2, (m154481j(c26985l2, c26985l4) + 1) * 4);
        C26985l c26985lM154474h2 = m154474h(c26985l3, c26985l2, (iM154481j + 1) * 4);
        int iM154481j2 = m154481j(c26985lM154474h, c26985l4);
        int iM154481j3 = m154481j(c26985lM154474h2, c26985l4);
        float f11 = iM154481j2 + 1;
        C26985l c26985l5 = new C26985l(c26985l4.m108620c() + ((c26985l3.m108620c() - c26985l2.m108620c()) / f11), c26985l4.m108621d() + ((c26985l3.m108621d() - c26985l2.m108621d()) / f11));
        float f12 = iM154481j3 + 1;
        C26985l c26985l6 = new C26985l(c26985l4.m108620c() + ((c26985l.m108620c() - c26985l2.m108620c()) / f12), c26985l4.m108621d() + ((c26985l.m108621d() - c26985l2.m108621d()) / f12));
        if (m154479e(c26985l5)) {
            if (!m154479e(c26985l6) || m154481j(c26985lM154474h, c26985l5) + m154481j(c26985lM154474h2, c26985l5) > m154481j(c26985lM154474h, c26985l6) + m154481j(c26985lM154474h2, c26985l6)) {
                return c26985l5;
            }
        } else if (!m154479e(c26985l6)) {
            return null;
        }
        return c26985l6;
    }

    /* renamed from: c */
    public final C26985l[] m154477c(C26985l[] c26985lArr) {
        C26985l c26985l = c26985lArr[0];
        C26985l c26985l2 = c26985lArr[1];
        C26985l c26985l3 = c26985lArr[3];
        C26985l c26985l4 = c26985lArr[2];
        int iM154481j = m154481j(c26985l, c26985l2);
        int iM154481j2 = m154481j(c26985l2, c26985l3);
        int iM154481j3 = m154481j(c26985l3, c26985l4);
        int iM154481j4 = m154481j(c26985l4, c26985l);
        C26985l[] c26985lArr2 = {c26985l4, c26985l, c26985l2, c26985l3};
        if (iM154481j > iM154481j2) {
            c26985lArr2[0] = c26985l;
            c26985lArr2[1] = c26985l2;
            c26985lArr2[2] = c26985l3;
            c26985lArr2[3] = c26985l4;
            iM154481j = iM154481j2;
        }
        if (iM154481j > iM154481j3) {
            c26985lArr2[0] = c26985l2;
            c26985lArr2[1] = c26985l3;
            c26985lArr2[2] = c26985l4;
            c26985lArr2[3] = c26985l;
        } else {
            iM154481j3 = iM154481j;
        }
        if (iM154481j3 > iM154481j4) {
            c26985lArr2[0] = c26985l3;
            c26985lArr2[1] = c26985l4;
            c26985lArr2[2] = c26985l;
            c26985lArr2[3] = c26985l2;
        }
        return c26985lArr2;
    }

    /* renamed from: d */
    public final C26985l[] m154478d(C26985l[] c26985lArr) {
        C26985l c26985l = c26985lArr[0];
        C26985l c26985l2 = c26985lArr[1];
        C26985l c26985l3 = c26985lArr[2];
        C26985l c26985l4 = c26985lArr[3];
        int iM154481j = (m154481j(c26985l, c26985l4) + 1) * 4;
        if (m154481j(m154474h(c26985l2, c26985l3, iM154481j), c26985l) < m154481j(m154474h(c26985l3, c26985l2, iM154481j), c26985l4)) {
            c26985lArr[0] = c26985l;
            c26985lArr[1] = c26985l2;
            c26985lArr[2] = c26985l3;
            c26985lArr[3] = c26985l4;
            return c26985lArr;
        }
        c26985lArr[0] = c26985l2;
        c26985lArr[1] = c26985l3;
        c26985lArr[2] = c26985l4;
        c26985lArr[3] = c26985l;
        return c26985lArr;
    }

    /* renamed from: i */
    public final C26985l[] m154480i(C26985l[] c26985lArr) {
        C26985l c26985l = c26985lArr[0];
        C26985l c26985l2 = c26985lArr[1];
        C26985l c26985l3 = c26985lArr[2];
        C26985l c26985l4 = c26985lArr[3];
        int iM154481j = m154481j(c26985l, c26985l4) + 1;
        C26985l c26985lM154474h = m154474h(c26985l, c26985l2, (m154481j(c26985l3, c26985l4) + 1) * 4);
        C26985l c26985lM154474h2 = m154474h(c26985l3, c26985l2, iM154481j * 4);
        int iM154481j2 = m154481j(c26985lM154474h, c26985l4);
        int i11 = iM154481j2 + 1;
        int iM154481j3 = m154481j(c26985lM154474h2, c26985l4);
        int i12 = iM154481j3 + 1;
        if ((i11 & 1) == 1) {
            i11 = iM154481j2 + 2;
        }
        if ((i12 & 1) == 1) {
            i12 = iM154481j3 + 2;
        }
        float fM108620c = (((c26985l.m108620c() + c26985l2.m108620c()) + c26985l3.m108620c()) + c26985l4.m108620c()) / 4.0f;
        float fM108621d = (((c26985l.m108621d() + c26985l2.m108621d()) + c26985l3.m108621d()) + c26985l4.m108621d()) / 4.0f;
        C26985l c26985lM154472f = m154472f(c26985l, fM108620c, fM108621d);
        C26985l c26985lM154472f2 = m154472f(c26985l2, fM108620c, fM108621d);
        C26985l c26985lM154472f3 = m154472f(c26985l3, fM108620c, fM108621d);
        C26985l c26985lM154472f4 = m154472f(c26985l4, fM108620c, fM108621d);
        int i13 = i12 * 4;
        int i14 = i11 * 4;
        return new C26985l[]{m154474h(m154474h(c26985lM154472f, c26985lM154472f2, i13), c26985lM154472f4, i14), m154474h(m154474h(c26985lM154472f2, c26985lM154472f, i13), c26985lM154472f3, i14), m154474h(m154474h(c26985lM154472f3, c26985lM154472f4, i13), c26985lM154472f2, i14), m154474h(m154474h(c26985lM154472f4, c26985lM154472f3, i13), c26985lM154472f, i14)};
    }

    /* renamed from: b */
    public C33706f m154476b() throws NotFoundException {
        int iMax;
        C26985l[] c26985lArrM154478d = m154478d(m154477c(this.f138579b.m138951c()));
        C26985l c26985lM154475a = m154475a(c26985lArrM154478d);
        c26985lArrM154478d[3] = c26985lM154475a;
        if (c26985lM154475a == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        C26985l[] c26985lArrM154480i = m154480i(c26985lArrM154478d);
        C26985l c26985l = c26985lArrM154480i[0];
        C26985l c26985l2 = c26985lArrM154480i[1];
        C26985l c26985l3 = c26985lArrM154480i[2];
        C26985l c26985l4 = c26985lArrM154480i[3];
        int iM154481j = m154481j(c26985l, c26985l4);
        int i11 = iM154481j + 1;
        int iM154481j2 = m154481j(c26985l3, c26985l4);
        int i12 = iM154481j2 + 1;
        if ((i11 & 1) == 1) {
            i11 = iM154481j + 2;
        }
        if ((i12 & 1) == 1) {
            i12 = iM154481j2 + 2;
        }
        if (i11 * 4 >= i12 * 6 || i12 * 4 >= i11 * 6) {
            iMax = i11;
        } else {
            iMax = Math.max(i11, i12);
            i12 = iMax;
        }
        return new C33706f(m154473g(this.f138578a, c26985l, c26985l2, c26985l3, c26985l4, iMax, i12), new C26985l[]{c26985l, c26985l2, c26985l3, c26985l4});
    }

    /* renamed from: j */
    public final int m154481j(C26985l c26985l, C26985l c26985l2) {
        int iM108620c = (int) c26985l.m108620c();
        int iM108621d = (int) c26985l.m108621d();
        int iM108620c2 = (int) c26985l2.m108620c();
        int iMin = Math.min(this.f138578a.m136470k() - 1, (int) c26985l2.m108621d());
        int i11 = 0;
        boolean z11 = Math.abs(iMin - iM108621d) > Math.abs(iM108620c2 - iM108620c);
        if (z11) {
            iM108621d = iM108620c;
            iM108620c = iM108621d;
            iMin = iM108620c2;
            iM108620c2 = iMin;
        }
        int iAbs = Math.abs(iM108620c2 - iM108620c);
        int iAbs2 = Math.abs(iMin - iM108621d);
        int i12 = (-iAbs) / 2;
        int i13 = iM108621d < iMin ? 1 : -1;
        int i14 = iM108620c >= iM108620c2 ? -1 : 1;
        boolean zM136467f = this.f138578a.m136467f(z11 ? iM108621d : iM108620c, z11 ? iM108620c : iM108621d);
        while (iM108620c != iM108620c2) {
            boolean zM136467f2 = this.f138578a.m136467f(z11 ? iM108621d : iM108620c, z11 ? iM108620c : iM108621d);
            if (zM136467f2 != zM136467f) {
                i11++;
                zM136467f = zM136467f2;
            }
            i12 += iAbs2;
            if (i12 > 0) {
                if (iM108621d == iMin) {
                    return i11;
                }
                iM108621d += i13;
                i12 -= iAbs;
            }
            iM108620c += i14;
        }
        return i11;
    }

    public C37568a(C33702b c33702b) throws NotFoundException {
        this.f138578a = c33702b;
        this.f138579b = new C34988c(c33702b);
    }

    /* renamed from: f */
    public static C26985l m154472f(C26985l c26985l, float f11, float f12) {
        float f13;
        float f14;
        float fM108620c = c26985l.m108620c();
        float fM108621d = c26985l.m108621d();
        if (fM108620c < f11) {
            f13 = fM108620c - 1.0f;
        } else {
            f13 = fM108620c + 1.0f;
        }
        if (fM108621d < f12) {
            f14 = fM108621d - 1.0f;
        } else {
            f14 = fM108621d + 1.0f;
        }
        return new C26985l(f13, f14);
    }

    /* renamed from: g */
    public static C33702b m154473g(C33702b c33702b, C26985l c26985l, C26985l c26985l2, C26985l c26985l3, C26985l c26985l4, int i11, int i12) throws NotFoundException {
        float f11 = i11 - 0.5f;
        float f12 = i12 - 0.5f;
        return AbstractC33711k.m136531b().mo136504c(c33702b, i11, i12, 0.5f, 0.5f, f11, 0.5f, f11, f12, 0.5f, f12, c26985l.m108620c(), c26985l.m108621d(), c26985l4.m108620c(), c26985l4.m108621d(), c26985l3.m108620c(), c26985l3.m108621d(), c26985l2.m108620c(), c26985l2.m108621d());
    }

    /* renamed from: h */
    public static C26985l m154474h(C26985l c26985l, C26985l c26985l2, int i11) {
        float f11 = i11 + 1;
        return new C26985l(c26985l.m108620c() + ((c26985l2.m108620c() - c26985l.m108620c()) / f11), c26985l.m108621d() + ((c26985l2.m108621d() - c26985l.m108621d()) / f11));
    }

    /* renamed from: e */
    public final boolean m154479e(C26985l c26985l) {
        if (c26985l.m108620c() >= 0.0f && c26985l.m108620c() <= this.f138578a.m136474o() - 1 && c26985l.m108621d() > 0.0f && c26985l.m108621d() <= this.f138578a.m136470k() - 1) {
            return true;
        }
        return false;
    }
}
