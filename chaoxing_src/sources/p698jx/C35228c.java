package p698jx;

import com.google.zxing.common.reedsolomon.ReedSolomonException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jx.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C35228c {

    /* renamed from: a */
    public final C35226a f133081a;

    /* renamed from: c */
    public final int[] m140181c(C35227b c35227b, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            int iM140166h = this.f133081a.m140166h(iArr[i11]);
            int iM140168j = 1;
            for (int i12 = 0; i12 < length; i12++) {
                if (i11 != i12) {
                    int iM140168j2 = this.f133081a.m140168j(iArr[i12], iM140166h);
                    iM140168j = this.f133081a.m140168j(iM140168j, (iM140168j2 & 1) == 0 ? iM140168j2 | 1 : iM140168j2 & (-2));
                }
            }
            iArr2[i11] = this.f133081a.m140168j(c35227b.m140171c(iM140166h), this.f133081a.m140166h(iM140168j));
            if (this.f133081a.m140162d() != 0) {
                iArr2[i11] = this.f133081a.m140168j(iArr2[i11], iM140166h);
            }
        }
        return iArr2;
    }

    /* renamed from: a */
    public void m140179a(int[] iArr, int i11) throws ReedSolomonException {
        C35227b c35227b = new C35227b(this.f133081a, iArr);
        int[] iArr2 = new int[i11];
        boolean z11 = true;
        for (int i12 = 0; i12 < i11; i12++) {
            C35226a c35226a = this.f133081a;
            int iM140171c = c35227b.m140171c(c35226a.m140161c(c35226a.m140162d() + i12));
            iArr2[(i11 - 1) - i12] = iM140171c;
            if (iM140171c != 0) {
                z11 = false;
            }
        }
        if (z11) {
            return;
        }
        C35227b[] c35227bArrM140182d = m140182d(this.f133081a.m140160b(i11, 1), new C35227b(this.f133081a, iArr2), i11);
        C35227b c35227b2 = c35227bArrM140182d[0];
        C35227b c35227b3 = c35227bArrM140182d[1];
        int[] iArrM140180b = m140180b(c35227b2);
        int[] iArrM140181c = m140181c(c35227b3, iArrM140180b);
        for (int i13 = 0; i13 < iArrM140180b.length; i13++) {
            int length = (iArr.length - 1) - this.f133081a.m140167i(iArrM140180b[i13]);
            if (length < 0) {
                throw new ReedSolomonException("Bad error location");
            }
            iArr[length] = C35226a.m140159a(iArr[length], iArrM140181c[i13]);
        }
    }

    public C35228c(C35226a c35226a) {
        this.f133081a = c35226a;
    }

    /* renamed from: b */
    public final int[] m140180b(C35227b c35227b) throws ReedSolomonException {
        int iM140174f = c35227b.m140174f();
        if (iM140174f == 1) {
            return new int[]{c35227b.m140172d(1)};
        }
        int[] iArr = new int[iM140174f];
        int i11 = 0;
        for (int i12 = 1; i12 < this.f133081a.m140164f() && i11 < iM140174f; i12++) {
            if (c35227b.m140171c(i12) == 0) {
                iArr[i11] = this.f133081a.m140166h(i12);
                i11++;
            }
        }
        if (i11 == iM140174f) {
            return iArr;
        }
        throw new ReedSolomonException("Error locator degree does not match number of roots");
    }

    /* renamed from: d */
    public final C35227b[] m140182d(C35227b c35227b, C35227b c35227b2, int i11) throws ReedSolomonException {
        if (c35227b.m140174f() < c35227b2.m140174f()) {
            c35227b2 = c35227b;
            c35227b = c35227b2;
        }
        C35227b c35227bM140165g = this.f133081a.m140165g();
        C35227b c35227bM140163e = this.f133081a.m140163e();
        do {
            C35227b c35227b3 = c35227b2;
            c35227b2 = c35227b;
            c35227b = c35227b3;
            C35227b c35227b4 = c35227bM140163e;
            C35227b c35227b5 = c35227bM140165g;
            c35227bM140165g = c35227b4;
            if (c35227b.m140174f() * 2 >= i11) {
                if (!c35227b.m140175g()) {
                    C35227b c35227bM140165g2 = this.f133081a.m140165g();
                    int iM140166h = this.f133081a.m140166h(c35227b.m140172d(c35227b.m140174f()));
                    while (c35227b2.m140174f() >= c35227b.m140174f() && !c35227b2.m140175g()) {
                        int iM140174f = c35227b2.m140174f() - c35227b.m140174f();
                        int iM140168j = this.f133081a.m140168j(c35227b2.m140172d(c35227b2.m140174f()), iM140166h);
                        c35227bM140165g2 = c35227bM140165g2.m140169a(this.f133081a.m140160b(iM140174f, iM140168j));
                        c35227b2 = c35227b2.m140169a(c35227b.m140178j(iM140174f, iM140168j));
                    }
                    c35227bM140163e = c35227bM140165g2.m140177i(c35227bM140165g).m140169a(c35227b5);
                } else {
                    throw new ReedSolomonException("r_{i-1} was zero");
                }
            } else {
                int iM140172d = c35227bM140165g.m140172d(0);
                if (iM140172d != 0) {
                    int iM140166h2 = this.f133081a.m140166h(iM140172d);
                    return new C35227b[]{c35227bM140165g.m140176h(iM140166h2), c35227b.m140176h(iM140166h2)};
                }
                throw new ReedSolomonException("sigmaTilde(0) was zero");
            }
        } while (c35227b2.m140174f() < c35227b.m140174f());
        throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + c35227b2 + ", rLast: " + c35227b);
    }
}
