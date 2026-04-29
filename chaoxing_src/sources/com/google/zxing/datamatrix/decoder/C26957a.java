package com.google.zxing.datamatrix.decoder;

import com.google.zxing.FormatException;
import p637hx.C33702b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.datamatrix.decoder.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26957a {

    /* renamed from: a */
    public final C33702b f101520a;

    /* renamed from: b */
    public final C33702b f101521b;

    /* renamed from: c */
    public final C26960d f101522c;

    /* renamed from: a */
    public final C33702b m108431a(C33702b c33702b) {
        int iM108452f = this.f101522c.m108452f();
        int iM108451e = this.f101522c.m108451e();
        if (c33702b.m136470k() != iM108452f) {
            throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
        }
        int iM108449c = this.f101522c.m108449c();
        int iM108448b = this.f101522c.m108448b();
        int i11 = iM108452f / iM108449c;
        int i12 = iM108451e / iM108448b;
        C33702b c33702b2 = new C33702b(i12 * iM108448b, i11 * iM108449c);
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = i13 * iM108449c;
            for (int i15 = 0; i15 < i12; i15++) {
                int i16 = i15 * iM108448b;
                for (int i17 = 0; i17 < iM108449c; i17++) {
                    int i18 = ((iM108449c + 2) * i13) + 1 + i17;
                    int i19 = i14 + i17;
                    for (int i21 = 0; i21 < iM108448b; i21++) {
                        if (c33702b.m136467f(((iM108448b + 2) * i15) + 1 + i21, i18)) {
                            c33702b2.m136478u(i16 + i21, i19);
                        }
                    }
                }
            }
        }
        return c33702b2;
    }

    /* renamed from: b */
    public C26960d m108432b() {
        return this.f101522c;
    }

    /* renamed from: c */
    public byte[] m108433c() throws FormatException {
        byte[] bArr = new byte[this.f101522c.m108453g()];
        int iM136470k = this.f101520a.m136470k();
        int iM136474o = this.f101520a.m136474o();
        int i11 = 0;
        boolean z11 = false;
        int i12 = 0;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        int i13 = 4;
        while (true) {
            if (i13 == iM136470k && i11 == 0 && !z11) {
                bArr[i12] = (byte) m108434d(iM136470k, iM136474o);
                i13 -= 2;
                i11 += 2;
                i12++;
                z11 = true;
            } else {
                int i14 = iM136470k - 2;
                if (i13 == i14 && i11 == 0 && (iM136474o & 3) != 0 && !z12) {
                    bArr[i12] = (byte) m108435e(iM136470k, iM136474o);
                    i13 -= 2;
                    i11 += 2;
                    i12++;
                    z12 = true;
                } else if (i13 == iM136470k + 4 && i11 == 2 && (iM136474o & 7) == 0 && !z13) {
                    bArr[i12] = (byte) m108436f(iM136470k, iM136474o);
                    i13 -= 2;
                    i11 += 2;
                    i12++;
                    z13 = true;
                } else if (i13 == i14 && i11 == 0 && (iM136474o & 7) == 4 && !z14) {
                    bArr[i12] = (byte) m108437g(iM136470k, iM136474o);
                    i13 -= 2;
                    i11 += 2;
                    i12++;
                    z14 = true;
                } else {
                    while (true) {
                        if (i13 < iM136470k && i11 >= 0 && !this.f101521b.m136467f(i11, i13)) {
                            bArr[i12] = (byte) m108439i(i13, i11, iM136470k, iM136474o);
                            i12++;
                        }
                        int i15 = i13 - 2;
                        int i16 = i11 + 2;
                        if (i15 < 0 || i16 >= iM136474o) {
                            break;
                        }
                        i13 = i15;
                        i11 = i16;
                    }
                    int i17 = i13 - 1;
                    int i18 = i11 + 5;
                    while (true) {
                        if (i17 >= 0 && i18 < iM136474o && !this.f101521b.m136467f(i18, i17)) {
                            bArr[i12] = (byte) m108439i(i17, i18, iM136470k, iM136474o);
                            i12++;
                        }
                        int i19 = i17 + 2;
                        int i21 = i18 - 2;
                        if (i19 >= iM136470k || i21 < 0) {
                            break;
                        }
                        i17 = i19;
                        i18 = i21;
                    }
                    i13 = i17 + 5;
                    i11 = i18 - 1;
                }
            }
            if (i13 >= iM136470k && i11 >= iM136474o) {
                break;
            }
        }
        if (i12 == this.f101522c.m108453g()) {
            return bArr;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: d */
    public final int m108434d(int i11, int i12) {
        int i13 = i11 - 1;
        int i14 = (m108438h(i13, 0, i11, i12) ? 1 : 0) << 1;
        if (m108438h(i13, 1, i11, i12)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        if (m108438h(i13, 2, i11, i12)) {
            i15 |= 1;
        }
        int i16 = i15 << 1;
        if (m108438h(0, i12 - 2, i11, i12)) {
            i16 |= 1;
        }
        int i17 = i16 << 1;
        int i18 = i12 - 1;
        if (m108438h(0, i18, i11, i12)) {
            i17 |= 1;
        }
        int i19 = i17 << 1;
        if (m108438h(1, i18, i11, i12)) {
            i19 |= 1;
        }
        int i21 = i19 << 1;
        if (m108438h(2, i18, i11, i12)) {
            i21 |= 1;
        }
        int i22 = i21 << 1;
        return m108438h(3, i18, i11, i12) ? i22 | 1 : i22;
    }

    /* renamed from: e */
    public final int m108435e(int i11, int i12) {
        int i13 = (m108438h(i11 + (-3), 0, i11, i12) ? 1 : 0) << 1;
        if (m108438h(i11 - 2, 0, i11, i12)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (m108438h(i11 - 1, 0, i11, i12)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        if (m108438h(0, i12 - 4, i11, i12)) {
            i15 |= 1;
        }
        int i16 = i15 << 1;
        if (m108438h(0, i12 - 3, i11, i12)) {
            i16 |= 1;
        }
        int i17 = i16 << 1;
        if (m108438h(0, i12 - 2, i11, i12)) {
            i17 |= 1;
        }
        int i18 = i17 << 1;
        int i19 = i12 - 1;
        if (m108438h(0, i19, i11, i12)) {
            i18 |= 1;
        }
        int i21 = i18 << 1;
        return m108438h(1, i19, i11, i12) ? i21 | 1 : i21;
    }

    /* renamed from: f */
    public final int m108436f(int i11, int i12) {
        int i13 = i11 - 1;
        int i14 = (m108438h(i13, 0, i11, i12) ? 1 : 0) << 1;
        int i15 = i12 - 1;
        if (m108438h(i13, i15, i11, i12)) {
            i14 |= 1;
        }
        int i16 = i14 << 1;
        int i17 = i12 - 3;
        if (m108438h(0, i17, i11, i12)) {
            i16 |= 1;
        }
        int i18 = i16 << 1;
        int i19 = i12 - 2;
        if (m108438h(0, i19, i11, i12)) {
            i18 |= 1;
        }
        int i21 = i18 << 1;
        if (m108438h(0, i15, i11, i12)) {
            i21 |= 1;
        }
        int i22 = i21 << 1;
        if (m108438h(1, i17, i11, i12)) {
            i22 |= 1;
        }
        int i23 = i22 << 1;
        if (m108438h(1, i19, i11, i12)) {
            i23 |= 1;
        }
        int i24 = i23 << 1;
        return m108438h(1, i15, i11, i12) ? i24 | 1 : i24;
    }

    /* renamed from: g */
    public final int m108437g(int i11, int i12) {
        int i13 = (m108438h(i11 + (-3), 0, i11, i12) ? 1 : 0) << 1;
        if (m108438h(i11 - 2, 0, i11, i12)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (m108438h(i11 - 1, 0, i11, i12)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        if (m108438h(0, i12 - 2, i11, i12)) {
            i15 |= 1;
        }
        int i16 = i15 << 1;
        int i17 = i12 - 1;
        if (m108438h(0, i17, i11, i12)) {
            i16 |= 1;
        }
        int i18 = i16 << 1;
        if (m108438h(1, i17, i11, i12)) {
            i18 |= 1;
        }
        int i19 = i18 << 1;
        if (m108438h(2, i17, i11, i12)) {
            i19 |= 1;
        }
        int i21 = i19 << 1;
        return m108438h(3, i17, i11, i12) ? i21 | 1 : i21;
    }

    /* renamed from: h */
    public final boolean m108438h(int i11, int i12, int i13, int i14) {
        if (i11 < 0) {
            i11 += i13;
            i12 += 4 - ((i13 + 4) & 7);
        }
        if (i12 < 0) {
            i12 += i14;
            i11 += 4 - ((i14 + 4) & 7);
        }
        if (i11 >= i13) {
            i11 -= i13;
        }
        this.f101521b.m136478u(i12, i11);
        return this.f101520a.m136467f(i12, i11);
    }

    /* renamed from: i */
    public final int m108439i(int i11, int i12, int i13, int i14) {
        int i15 = i11 - 2;
        int i16 = i12 - 2;
        int i17 = (m108438h(i15, i16, i13, i14) ? 1 : 0) << 1;
        int i18 = i12 - 1;
        if (m108438h(i15, i18, i13, i14)) {
            i17 |= 1;
        }
        int i19 = i17 << 1;
        int i21 = i11 - 1;
        if (m108438h(i21, i16, i13, i14)) {
            i19 |= 1;
        }
        int i22 = i19 << 1;
        if (m108438h(i21, i18, i13, i14)) {
            i22 |= 1;
        }
        int i23 = i22 << 1;
        if (m108438h(i21, i12, i13, i14)) {
            i23 |= 1;
        }
        int i24 = i23 << 1;
        if (m108438h(i11, i16, i13, i14)) {
            i24 |= 1;
        }
        int i25 = i24 << 1;
        if (m108438h(i11, i18, i13, i14)) {
            i25 |= 1;
        }
        int i26 = i25 << 1;
        return m108438h(i11, i12, i13, i14) ? i26 | 1 : i26;
    }

    public C26957a(C33702b c33702b) throws FormatException {
        int iM136470k = c33702b.m136470k();
        if (iM136470k >= 8 && iM136470k <= 144 && (iM136470k & 1) == 0) {
            this.f101522c = m108430j(c33702b);
            C33702b c33702bM108431a = m108431a(c33702b);
            this.f101520a = c33702bM108431a;
            this.f101521b = new C33702b(c33702bM108431a.m136474o(), c33702bM108431a.m136470k());
            return;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: j */
    public static C26960d m108430j(C33702b c33702b) throws FormatException {
        return C26960d.m108447h(c33702b.m136470k(), c33702b.m136474o());
    }
}
