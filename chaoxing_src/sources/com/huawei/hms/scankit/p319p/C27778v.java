package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27778v {

    /* renamed from: a */
    private final C27751s f104783a;

    /* renamed from: b */
    private final C27751s f104784b;

    /* renamed from: c */
    private final C27822z7 f104785c;

    /* renamed from: b */
    private static C27822z7 m112163b(C27751s c27751s) throws C27573a {
        return C27822z7.m112461a(c27751s.m111981c(), c27751s.m111984e());
    }

    /* renamed from: a */
    public C27822z7 m112166a() {
        return this.f104785c;
    }

    /* renamed from: a */
    private int[] m112160a(int i11, int i12, int i13, int i14, byte[] bArr, int i15) {
        while (true) {
            if (i11 < i12 && i13 >= 0 && !this.f104784b.m111980b(i13, i11)) {
                bArr[i15] = (byte) m112162b(i11, i13, i12, i14);
                i15++;
            }
            int i16 = i11 - 2;
            int i17 = i13 + 2;
            if (i16 < 0 || i17 >= i14) {
                break;
            }
            i11 = i16;
            i13 = i17;
        }
        int i18 = i11 - 1;
        int i19 = i13 + 5;
        while (true) {
            if (i18 >= 0 && i19 < i14 && !this.f104784b.m111980b(i19, i18)) {
                bArr[i15] = (byte) m112162b(i18, i19, i12, i14);
                i15++;
            }
            int i21 = i18 + 2;
            int i22 = i19 - 2;
            if (i21 >= i12 || i22 < 0) {
                break;
            }
            i18 = i21;
            i19 = i22;
        }
        return new int[]{i18 + 5, i19 - 1, i15};
    }

    /* renamed from: c */
    private int m112164c(int i11, int i12) {
        int i13 = i11 - 1;
        int i14 = (m112159a(i13, 0, i11, i12) ? 1 : 0) << 1;
        int i15 = i12 - 1;
        if (m112159a(i13, i15, i11, i12)) {
            i14 |= 1;
        }
        int i16 = i14 << 1;
        int i17 = i12 - 3;
        if (m112159a(0, i17, i11, i12)) {
            i16 |= 1;
        }
        int i18 = i16 << 1;
        int i19 = i12 - 2;
        if (m112159a(0, i19, i11, i12)) {
            i18 |= 1;
        }
        int i21 = i18 << 1;
        if (m112159a(0, i15, i11, i12)) {
            i21 |= 1;
        }
        int i22 = i21 << 1;
        if (m112159a(1, i17, i11, i12)) {
            i22 |= 1;
        }
        int i23 = i22 << 1;
        if (m112159a(1, i19, i11, i12)) {
            i23 |= 1;
        }
        int i24 = i23 << 1;
        return m112159a(1, i15, i11, i12) ? i24 | 1 : i24;
    }

    /* renamed from: d */
    private int m112165d(int i11, int i12) {
        int i13 = (m112159a(i11 + (-3), 0, i11, i12) ? 1 : 0) << 1;
        if (m112159a(i11 - 2, 0, i11, i12)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (m112159a(i11 - 1, 0, i11, i12)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        if (m112159a(0, i12 - 2, i11, i12)) {
            i15 |= 1;
        }
        int i16 = i15 << 1;
        int i17 = i12 - 1;
        if (m112159a(0, i17, i11, i12)) {
            i16 |= 1;
        }
        int i18 = i16 << 1;
        if (m112159a(1, i17, i11, i12)) {
            i18 |= 1;
        }
        int i19 = i18 << 1;
        if (m112159a(2, i17, i11, i12)) {
            i19 |= 1;
        }
        int i21 = i19 << 1;
        return m112159a(3, i17, i11, i12) ? i21 | 1 : i21;
    }

    public C27778v(C27751s c27751s) throws C27573a {
        int iM111981c = c27751s.m111981c();
        if (iM111981c >= 8 && iM111981c <= 144 && (iM111981c & 1) == 0) {
            this.f104785c = m112163b(c27751s);
            C27751s c27751sM112158a = m112158a(c27751s);
            this.f104783a = c27751sM112158a;
            this.f104784b = new C27751s(c27751sM112158a.m111984e(), c27751sM112158a.m111981c());
            return;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: b */
    public byte[] m112167b() throws C27573a {
        byte[] bArr = new byte[this.f104785c.m112468g()];
        int iM111981c = this.f104783a.m111981c();
        int iM111984e = this.f104783a.m111984e();
        int i11 = 4;
        int i12 = 0;
        int i13 = 0;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        while (true) {
            if (i11 == iM111981c && i12 == 0 && !z11) {
                bArr[i13] = (byte) m112157a(iM111981c, iM111984e);
                i11 -= 2;
                i12 += 2;
                i13++;
                z11 = true;
            } else {
                int i14 = iM111981c - 2;
                if (i11 != i14 || i12 != 0 || (iM111984e & 3) == 0 || z12) {
                    if (i11 == iM111981c + 4 && i12 == 2 && (iM111984e & 7) == 0 && !z13) {
                        bArr[i13] = (byte) m112164c(iM111981c, iM111984e);
                        i11 -= 2;
                        i12 += 2;
                        i13++;
                        z13 = true;
                    } else if (i11 == i14 && i12 == 0 && (iM111984e & 7) == 4 && !z14) {
                        bArr[i13] = (byte) m112165d(iM111981c, iM111984e);
                        i11 -= 2;
                        i12 += 2;
                        i13++;
                        z14 = true;
                    } else {
                        int[] iArrM112160a = m112160a(i11, iM111981c, i12, iM111984e, bArr, i13);
                        int i15 = iArrM112160a[0];
                        int i16 = iArrM112160a[1];
                        i13 = iArrM112160a[2];
                        i11 = i15;
                        i12 = i16;
                    }
                    if (i11 < iM111981c && i12 >= iM111984e) {
                        break;
                    }
                } else {
                    bArr[i13] = (byte) m112161b(iM111981c, iM111984e);
                    i11 -= 2;
                    i12 += 2;
                    i13++;
                    z12 = true;
                }
            }
            if (i11 < iM111981c) {
            }
        }
        if (i13 == this.f104785c.m112468g()) {
            return bArr;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private boolean m112159a(int i11, int i12, int i13, int i14) {
        if (i11 < 0) {
            i11 += i13;
            i12 += 4 - ((i13 + 4) & 7);
        }
        if (i12 < 0) {
            i12 += i14;
            i11 += 4 - ((i14 + 4) & 7);
        }
        this.f104784b.m111982c(i12, i11);
        return this.f104783a.m111980b(i12, i11);
    }

    /* renamed from: a */
    private int m112157a(int i11, int i12) {
        int i13 = i11 - 1;
        int i14 = (m112159a(i13, 0, i11, i12) ? 1 : 0) << 1;
        if (m112159a(i13, 1, i11, i12)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        if (m112159a(i13, 2, i11, i12)) {
            i15 |= 1;
        }
        int i16 = i15 << 1;
        if (m112159a(0, i12 - 2, i11, i12)) {
            i16 |= 1;
        }
        int i17 = i16 << 1;
        int i18 = i12 - 1;
        if (m112159a(0, i18, i11, i12)) {
            i17 |= 1;
        }
        int i19 = i17 << 1;
        if (m112159a(1, i18, i11, i12)) {
            i19 |= 1;
        }
        int i21 = i19 << 1;
        if (m112159a(2, i18, i11, i12)) {
            i21 |= 1;
        }
        int i22 = i21 << 1;
        return m112159a(3, i18, i11, i12) ? i22 | 1 : i22;
    }

    /* renamed from: a */
    private C27751s m112158a(C27751s c27751s) {
        int iM112467f = this.f104785c.m112467f();
        int iM112466e = this.f104785c.m112466e();
        if (c27751s.m111981c() == iM112467f) {
            int iM112464c = this.f104785c.m112464c();
            int iM112463b = this.f104785c.m112463b();
            int i11 = iM112467f / iM112464c;
            int i12 = iM112466e / iM112463b;
            C27751s c27751s2 = new C27751s(i12 * iM112463b, i11 * iM112464c);
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = i13 * iM112464c;
                for (int i15 = 0; i15 < i12; i15++) {
                    int i16 = i15 * iM112463b;
                    for (int i17 = 0; i17 < iM112464c; i17++) {
                        int i18 = ((iM112464c + 2) * i13) + 1 + i17;
                        int i19 = i14 + i17;
                        for (int i21 = 0; i21 < iM112463b; i21++) {
                            if (c27751s.m111980b(((iM112463b + 2) * i15) + 1 + i21, i18)) {
                                c27751s2.m111982c(i16 + i21, i19);
                            }
                        }
                    }
                }
            }
            return c27751s2;
        }
        throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
    }

    /* renamed from: b */
    private int m112162b(int i11, int i12, int i13, int i14) {
        int i15 = i11 - 2;
        int i16 = i12 - 2;
        int i17 = (m112159a(i15, i16, i13, i14) ? 1 : 0) << 1;
        int i18 = i12 - 1;
        if (m112159a(i15, i18, i13, i14)) {
            i17 |= 1;
        }
        int i19 = i17 << 1;
        int i21 = i11 - 1;
        if (m112159a(i21, i16, i13, i14)) {
            i19 |= 1;
        }
        int i22 = i19 << 1;
        if (m112159a(i21, i18, i13, i14)) {
            i22 |= 1;
        }
        int i23 = i22 << 1;
        if (m112159a(i21, i12, i13, i14)) {
            i23 |= 1;
        }
        int i24 = i23 << 1;
        if (m112159a(i11, i16, i13, i14)) {
            i24 |= 1;
        }
        int i25 = i24 << 1;
        if (m112159a(i11, i18, i13, i14)) {
            i25 |= 1;
        }
        int i26 = i25 << 1;
        return m112159a(i11, i12, i13, i14) ? i26 | 1 : i26;
    }

    /* renamed from: b */
    private int m112161b(int i11, int i12) {
        int i13 = (m112159a(i11 + (-3), 0, i11, i12) ? 1 : 0) << 1;
        if (m112159a(i11 - 2, 0, i11, i12)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (m112159a(i11 - 1, 0, i11, i12)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        if (m112159a(0, i12 - 4, i11, i12)) {
            i15 |= 1;
        }
        int i16 = i15 << 1;
        if (m112159a(0, i12 - 3, i11, i12)) {
            i16 |= 1;
        }
        int i17 = i16 << 1;
        if (m112159a(0, i12 - 2, i11, i12)) {
            i17 |= 1;
        }
        int i18 = i17 << 1;
        int i19 = i12 - 1;
        if (m112159a(0, i19, i11, i12)) {
            i18 |= 1;
        }
        int i21 = i18 << 1;
        return m112159a(1, i19, i11, i12) ? i21 | 1 : i21;
    }
}
