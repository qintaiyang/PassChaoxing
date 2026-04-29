package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.x4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27801x4 {

    /* renamed from: a */
    private final C27792w4 f104904a;

    /* renamed from: b */
    private final int[] f104905b;

    /* renamed from: a */
    public int m112357a() {
        return this.f104905b.length - 1;
    }

    /* renamed from: b */
    public boolean m112363b() {
        return this.f104905b[0] == 0;
    }

    /* renamed from: c */
    public C27801x4 m112366c(C27801x4 c27801x4) {
        if (this.f104904a.equals(c27801x4.f104904a)) {
            return c27801x4.m112363b() ? this : m112360a(c27801x4.m112364c());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    /* renamed from: a */
    public int m112358a(int i11) {
        if (i11 == 0) {
            return m112361b(0);
        }
        if (i11 == 1) {
            int iM112266a = 0;
            for (int i12 : this.f104905b) {
                iM112266a = this.f104904a.m112266a(iM112266a, i12);
            }
            return iM112266a;
        }
        int[] iArr = this.f104905b;
        int iM112266a2 = iArr[0];
        int length = iArr.length;
        for (int i13 = 1; i13 < length; i13++) {
            C27792w4 c27792w4 = this.f104904a;
            iM112266a2 = c27792w4.m112266a(c27792w4.m112272c(i11, iM112266a2), this.f104905b[i13]);
        }
        return iM112266a2;
    }

    /* renamed from: b */
    public int m112361b(int i11) {
        return this.f104905b[(r0.length - 1) - i11];
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(m112357a() * 8);
        for (int iM112357a = m112357a(); iM112357a >= 0; iM112357a--) {
            int iM112361b = m112361b(iM112357a);
            if (iM112361b != 0) {
                if (iM112361b < 0) {
                    sb2.append(" - ");
                    iM112361b = -iM112361b;
                } else if (sb2.length() > 0) {
                    sb2.append(" + ");
                }
                if (iM112357a == 0 || iM112361b != 1) {
                    sb2.append(iM112361b);
                }
                if (iM112357a != 0) {
                    if (iM112357a == 1) {
                        sb2.append('x');
                    } else {
                        sb2.append("x^");
                        sb2.append(iM112357a);
                    }
                }
            }
        }
        return sb2.toString();
    }

    public C27801x4(C27792w4 c27792w4, int[] iArr) {
        if (iArr.length != 0) {
            this.f104904a = c27792w4;
            int length = iArr.length;
            int i11 = 1;
            if (length > 1 && iArr[0] == 0) {
                while (i11 < length && iArr[i11] == 0) {
                    i11++;
                }
                if (i11 == length) {
                    this.f104905b = new int[]{0};
                    return;
                }
                int i12 = length - i11;
                int[] iArr2 = new int[i12];
                this.f104905b = iArr2;
                System.arraycopy(iArr, i11, iArr2, 0, i12);
                return;
            }
            this.f104905b = iArr;
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: b */
    public C27801x4 m112362b(C27801x4 c27801x4) {
        if (this.f104904a.equals(c27801x4.f104904a)) {
            if (!m112363b() && !c27801x4.m112363b()) {
                int[] iArr = this.f104905b;
                int length = iArr.length;
                int[] iArr2 = c27801x4.f104905b;
                int length2 = iArr2.length;
                int[] iArr3 = new int[(length + length2) - 1];
                for (int i11 = 0; i11 < length; i11++) {
                    int i12 = iArr[i11];
                    for (int i13 = 0; i13 < length2; i13++) {
                        int i14 = i11 + i13;
                        C27792w4 c27792w4 = this.f104904a;
                        iArr3[i14] = c27792w4.m112266a(iArr3[i14], c27792w4.m112272c(i12, iArr2[i13]));
                    }
                }
                return new C27801x4(this.f104904a, iArr3);
            }
            return this.f104904a.m112273c();
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    /* renamed from: c */
    public C27801x4 m112364c() {
        int length = this.f104905b.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = this.f104904a.m112274d(0, this.f104905b[i11]);
        }
        return new C27801x4(this.f104904a, iArr);
    }

    /* renamed from: a */
    public C27801x4 m112360a(C27801x4 c27801x4) {
        if (this.f104904a.equals(c27801x4.f104904a)) {
            if (m112363b()) {
                return c27801x4;
            }
            if (c27801x4.m112363b()) {
                return this;
            }
            int[] iArr = this.f104905b;
            int[] iArr2 = c27801x4.f104905b;
            if (iArr.length <= iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i11 = length; i11 < iArr.length; i11++) {
                iArr3[i11] = this.f104904a.m112266a(iArr2[i11 - length], iArr[i11]);
            }
            return new C27801x4(this.f104904a, iArr3);
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    /* renamed from: c */
    public C27801x4 m112365c(int i11) {
        if (i11 == 0) {
            return this.f104904a.m112273c();
        }
        if (i11 == 1) {
            return this;
        }
        int length = this.f104905b.length;
        int[] iArr = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = this.f104904a.m112272c(this.f104905b[i12], i11);
        }
        return new C27801x4(this.f104904a, iArr);
    }

    /* renamed from: a */
    public C27801x4 m112359a(int i11, int i12) {
        if (i11 < 0) {
            throw new IllegalArgumentException();
        }
        if (i12 == 0) {
            return this.f104904a.m112273c();
        }
        int length = this.f104905b.length;
        int[] iArr = new int[i11 + length];
        for (int i13 = 0; i13 < length; i13++) {
            iArr[i13] = this.f104904a.m112272c(this.f104905b[i13], i12);
        }
        return new C27801x4(this.f104904a, iArr);
    }
}
