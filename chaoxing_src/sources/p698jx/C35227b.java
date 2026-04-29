package p698jx;

import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jx.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C35227b {

    /* renamed from: a */
    public final C35226a f133079a;

    /* renamed from: b */
    public final int[] f133080b;

    /* renamed from: c */
    public int m140171c(int i11) {
        if (i11 == 0) {
            return m140172d(0);
        }
        if (i11 == 1) {
            int iM140159a = 0;
            for (int i12 : this.f133080b) {
                iM140159a = C35226a.m140159a(iM140159a, i12);
            }
            return iM140159a;
        }
        int[] iArr = this.f133080b;
        int iM140159a2 = iArr[0];
        int length = iArr.length;
        for (int i13 = 1; i13 < length; i13++) {
            iM140159a2 = C35226a.m140159a(this.f133079a.m140168j(i11, iM140159a2), this.f133080b[i13]);
        }
        return iM140159a2;
    }

    /* renamed from: a */
    public C35227b m140169a(C35227b c35227b) {
        if (!this.f133079a.equals(c35227b.f133079a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (m140175g()) {
            return c35227b;
        }
        if (c35227b.m140175g()) {
            return this;
        }
        int[] iArr = this.f133080b;
        int[] iArr2 = c35227b.f133080b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i11 = length; i11 < iArr.length; i11++) {
            iArr3[i11] = C35226a.m140159a(iArr2[i11 - length], iArr[i11]);
        }
        return new C35227b(this.f133079a, iArr3);
    }

    /* renamed from: b */
    public C35227b[] m140170b(C35227b c35227b) {
        if (!this.f133079a.equals(c35227b.f133079a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (c35227b.m140175g()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        C35227b c35227bM140165g = this.f133079a.m140165g();
        int iM140166h = this.f133079a.m140166h(c35227b.m140172d(c35227b.m140174f()));
        C35227b c35227bM140169a = this;
        while (c35227bM140169a.m140174f() >= c35227b.m140174f() && !c35227bM140169a.m140175g()) {
            int iM140174f = c35227bM140169a.m140174f() - c35227b.m140174f();
            int iM140168j = this.f133079a.m140168j(c35227bM140169a.m140172d(c35227bM140169a.m140174f()), iM140166h);
            C35227b c35227bM140178j = c35227b.m140178j(iM140174f, iM140168j);
            c35227bM140165g = c35227bM140165g.m140169a(this.f133079a.m140160b(iM140174f, iM140168j));
            c35227bM140169a = c35227bM140169a.m140169a(c35227bM140178j);
        }
        return new C35227b[]{c35227bM140165g, c35227bM140169a};
    }

    /* renamed from: d */
    public int m140172d(int i11) {
        return this.f133080b[(r0.length - 1) - i11];
    }

    /* renamed from: e */
    public int[] m140173e() {
        return this.f133080b;
    }

    /* renamed from: f */
    public int m140174f() {
        return this.f133080b.length - 1;
    }

    /* renamed from: g */
    public boolean m140175g() {
        return this.f133080b[0] == 0;
    }

    /* renamed from: h */
    public C35227b m140176h(int i11) {
        if (i11 == 0) {
            return this.f133079a.m140165g();
        }
        if (i11 == 1) {
            return this;
        }
        int length = this.f133080b.length;
        int[] iArr = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = this.f133079a.m140168j(this.f133080b[i12], i11);
        }
        return new C35227b(this.f133079a, iArr);
    }

    /* renamed from: i */
    public C35227b m140177i(C35227b c35227b) {
        if (!this.f133079a.equals(c35227b.f133079a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (m140175g() || c35227b.m140175g()) {
            return this.f133079a.m140165g();
        }
        int[] iArr = this.f133080b;
        int length = iArr.length;
        int[] iArr2 = c35227b.f133080b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = iArr[i11];
            for (int i13 = 0; i13 < length2; i13++) {
                int i14 = i11 + i13;
                iArr3[i14] = C35226a.m140159a(iArr3[i14], this.f133079a.m140168j(i12, iArr2[i13]));
            }
        }
        return new C35227b(this.f133079a, iArr3);
    }

    /* renamed from: j */
    public C35227b m140178j(int i11, int i12) {
        if (i11 < 0) {
            throw new IllegalArgumentException();
        }
        if (i12 == 0) {
            return this.f133079a.m140165g();
        }
        int length = this.f133080b.length;
        int[] iArr = new int[i11 + length];
        for (int i13 = 0; i13 < length; i13++) {
            iArr[i13] = this.f133079a.m140168j(this.f133080b[i13], i12);
        }
        return new C35227b(this.f133079a, iArr);
    }

    public C35227b(C35226a c35226a, int[] iArr) {
        if (iArr.length != 0) {
            this.f133079a = c35226a;
            int length = iArr.length;
            int i11 = 1;
            if (length > 1 && iArr[0] == 0) {
                while (i11 < length && iArr[i11] == 0) {
                    i11++;
                }
                if (i11 == length) {
                    this.f133080b = new int[]{0};
                    return;
                }
                int[] iArr2 = new int[length - i11];
                this.f133080b = iArr2;
                System.arraycopy(iArr, i11, iArr2, 0, iArr2.length);
                return;
            }
            this.f133080b = iArr;
            return;
        }
        throw new IllegalArgumentException();
    }

    public String toString() {
        if (m140175g()) {
            return "0";
        }
        StringBuilder sb2 = new StringBuilder(m140174f() * 8);
        for (int iM140174f = m140174f(); iM140174f >= 0; iM140174f--) {
            int iM140172d = m140172d(iM140174f);
            if (iM140172d != 0) {
                if (iM140172d < 0) {
                    if (iM140174f == m140174f()) {
                        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    } else {
                        sb2.append(" - ");
                    }
                    iM140172d = -iM140172d;
                } else if (sb2.length() > 0) {
                    sb2.append(" + ");
                }
                if (iM140174f == 0 || iM140172d != 1) {
                    int iM140167i = this.f133079a.m140167i(iM140172d);
                    if (iM140167i == 0) {
                        sb2.append('1');
                    } else if (iM140167i == 1) {
                        sb2.append('a');
                    } else {
                        sb2.append("a^");
                        sb2.append(iM140167i);
                    }
                }
                if (iM140174f != 0) {
                    if (iM140174f == 1) {
                        sb2.append('x');
                    } else {
                        sb2.append("x^");
                        sb2.append(iM140174f);
                    }
                }
            }
        }
        return sb2.toString();
    }
}
