package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.p3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27727p3 {

    /* renamed from: a */
    private final C27717o3 f104578a;

    /* renamed from: b */
    private final int[] f104579b;

    /* renamed from: a */
    public int[] m111842a() {
        return this.f104579b;
    }

    /* renamed from: b */
    public int m111843b() {
        return this.f104579b.length - 1;
    }

    /* renamed from: c */
    public boolean m111848c() {
        return this.f104579b[0] == 0;
    }

    /* renamed from: a */
    public int m111839a(int i11) {
        if (i11 == 0) {
            return m111844b(0);
        }
        if (i11 == 1) {
            int iM111776a = 0;
            for (int i12 : this.f104579b) {
                iM111776a = C27717o3.m111776a(iM111776a, i12);
            }
            return iM111776a;
        }
        int[] iArr = this.f104579b;
        int iM111776a2 = iArr[0];
        int length = iArr.length;
        for (int i13 = 1; i13 < length; i13++) {
            iM111776a2 = C27717o3.m111776a(this.f104578a.m111784c(i11, iM111776a2), this.f104579b[i13]);
        }
        return iM111776a2;
    }

    /* renamed from: b */
    public int m111844b(int i11) {
        return this.f104579b[(r0.length - 1) - i11];
    }

    /* renamed from: c */
    public C27727p3 m111847c(C27727p3 c27727p3) {
        if (!this.f104578a.equals(c27727p3.f104578a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (m111848c() || c27727p3.m111848c()) {
            return this.f104578a.m111785d();
        }
        int[] iArr = this.f104579b;
        int length = iArr.length;
        int[] iArr2 = c27727p3.f104579b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = iArr[i11];
            for (int i13 = 0; i13 < length2; i13++) {
                int i14 = i11 + i13;
                iArr3[i14] = C27717o3.m111776a(iArr3[i14], this.f104578a.m111784c(i12, iArr2[i13]));
            }
        }
        return new C27727p3(this.f104578a, iArr3);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(m111843b() * 8);
        for (int iM111843b = m111843b(); iM111843b >= 0; iM111843b--) {
            int iM111844b = m111844b(iM111843b);
            if (iM111844b != 0) {
                if (iM111844b < 0) {
                    sb2.append(" - ");
                    iM111844b = -iM111844b;
                } else if (sb2.length() > 0) {
                    sb2.append(" + ");
                }
                if (iM111843b == 0 || iM111844b != 1) {
                    int iM111783c = this.f104578a.m111783c(iM111844b);
                    if (iM111783c == 0) {
                        sb2.append('1');
                    } else if (iM111783c == 1) {
                        sb2.append('a');
                    } else {
                        sb2.append("a^");
                        sb2.append(iM111783c);
                    }
                }
                if (iM111843b != 0) {
                    if (iM111843b == 1) {
                        sb2.append('x');
                    } else {
                        sb2.append("x^");
                        sb2.append(iM111843b);
                    }
                }
            }
        }
        return sb2.toString();
    }

    public C27727p3(C27717o3 c27717o3, int[] iArr) {
        if (iArr.length != 0) {
            this.f104578a = c27717o3;
            int length = iArr.length;
            int i11 = 1;
            if (length > 1 && iArr[0] == 0) {
                while (i11 < length && iArr[i11] == 0) {
                    i11++;
                }
                if (i11 == length) {
                    this.f104579b = new int[]{0};
                    return;
                }
                int i12 = length - i11;
                int[] iArr2 = new int[i12];
                this.f104579b = iArr2;
                System.arraycopy(iArr, i11, iArr2, 0, i12);
                return;
            }
            this.f104579b = iArr;
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: b */
    public C27727p3[] m111845b(C27727p3 c27727p3) {
        if (this.f104578a.equals(c27727p3.f104578a)) {
            if (!c27727p3.m111848c()) {
                C27727p3 c27727p3M111785d = this.f104578a.m111785d();
                int iM111779b = this.f104578a.m111779b(c27727p3.m111844b(c27727p3.m111843b()));
                C27727p3 c27727p3M111841a = this;
                while (c27727p3M111841a.m111843b() >= c27727p3.m111843b() && !c27727p3M111841a.m111848c()) {
                    int iM111843b = c27727p3M111841a.m111843b() - c27727p3.m111843b();
                    int iM111784c = this.f104578a.m111784c(c27727p3M111841a.m111844b(c27727p3M111841a.m111843b()), iM111779b);
                    C27727p3 c27727p3M111840a = c27727p3.m111840a(iM111843b, iM111784c);
                    c27727p3M111785d = c27727p3M111785d.m111841a(this.f104578a.m111781b(iM111843b, iM111784c));
                    c27727p3M111841a = c27727p3M111841a.m111841a(c27727p3M111840a);
                }
                return new C27727p3[]{c27727p3M111785d, c27727p3M111841a};
            }
            throw new IllegalArgumentException("Divide by 0");
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    /* renamed from: a */
    public C27727p3 m111841a(C27727p3 c27727p3) {
        if (this.f104578a.equals(c27727p3.f104578a)) {
            if (m111848c()) {
                return c27727p3;
            }
            if (c27727p3.m111848c()) {
                return this;
            }
            int[] iArr = this.f104579b;
            int[] iArr2 = c27727p3.f104579b;
            if (iArr.length <= iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i11 = length; i11 < iArr.length; i11++) {
                iArr3[i11] = C27717o3.m111776a(iArr2[i11 - length], iArr[i11]);
            }
            return new C27727p3(this.f104578a, iArr3);
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    /* renamed from: c */
    public C27727p3 m111846c(int i11) {
        if (i11 == 0) {
            return this.f104578a.m111785d();
        }
        if (i11 == 1) {
            return this;
        }
        int length = this.f104579b.length;
        int[] iArr = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = this.f104578a.m111784c(this.f104579b[i12], i11);
        }
        return new C27727p3(this.f104578a, iArr);
    }

    /* renamed from: a */
    public C27727p3 m111840a(int i11, int i12) {
        if (i11 < 0) {
            throw new IllegalArgumentException();
        }
        if (i12 == 0) {
            return this.f104578a.m111785d();
        }
        int length = this.f104579b.length;
        int[] iArr = new int[i11 + length];
        for (int i13 = 0; i13 < length; i13++) {
            iArr[i13] = this.f104578a.m111784c(this.f104579b[i13], i12);
        }
        return new C27727p3(this.f104578a, iArr);
    }
}
