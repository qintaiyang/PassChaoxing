package p970tx;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tx.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C40387c {

    /* renamed from: a */
    public final C40386b f147150a;

    /* renamed from: b */
    public final int[] f147151b;

    /* renamed from: b */
    public int m164016b(int i11) {
        if (i11 == 0) {
            return m164017c(0);
        }
        if (i11 == 1) {
            int iM164005a = 0;
            for (int i12 : this.f147151b) {
                iM164005a = this.f147150a.m164005a(iM164005a, i12);
            }
            return iM164005a;
        }
        int[] iArr = this.f147151b;
        int iM164005a2 = iArr[0];
        int length = iArr.length;
        for (int i13 = 1; i13 < length; i13++) {
            C40386b c40386b = this.f147150a;
            iM164005a2 = c40386b.m164005a(c40386b.m164013i(i11, iM164005a2), this.f147151b[i13]);
        }
        return iM164005a2;
    }

    /* renamed from: a */
    public C40387c m164015a(C40387c c40387c) {
        if (!this.f147150a.equals(c40387c.f147150a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (m164020f()) {
            return c40387c;
        }
        if (c40387c.m164020f()) {
            return this;
        }
        int[] iArr = this.f147151b;
        int[] iArr2 = c40387c.f147151b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i11 = length; i11 < iArr.length; i11++) {
            iArr3[i11] = this.f147150a.m164005a(iArr2[i11 - length], iArr[i11]);
        }
        return new C40387c(this.f147150a, iArr3);
    }

    /* renamed from: c */
    public int m164017c(int i11) {
        return this.f147151b[(r0.length - 1) - i11];
    }

    /* renamed from: d */
    public int[] m164018d() {
        return this.f147151b;
    }

    /* renamed from: e */
    public int m164019e() {
        return this.f147151b.length - 1;
    }

    /* renamed from: f */
    public boolean m164020f() {
        return this.f147151b[0] == 0;
    }

    /* renamed from: g */
    public C40387c m164021g(int i11) {
        if (i11 == 0) {
            return this.f147150a.m164010f();
        }
        if (i11 == 1) {
            return this;
        }
        int length = this.f147151b.length;
        int[] iArr = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = this.f147150a.m164013i(this.f147151b[i12], i11);
        }
        return new C40387c(this.f147150a, iArr);
    }

    /* renamed from: h */
    public C40387c m164022h(C40387c c40387c) {
        if (!this.f147150a.equals(c40387c.f147150a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (m164020f() || c40387c.m164020f()) {
            return this.f147150a.m164010f();
        }
        int[] iArr = this.f147151b;
        int length = iArr.length;
        int[] iArr2 = c40387c.f147151b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = iArr[i11];
            for (int i13 = 0; i13 < length2; i13++) {
                int i14 = i11 + i13;
                C40386b c40386b = this.f147150a;
                iArr3[i14] = c40386b.m164005a(iArr3[i14], c40386b.m164013i(i12, iArr2[i13]));
            }
        }
        return new C40387c(this.f147150a, iArr3);
    }

    /* renamed from: i */
    public C40387c m164023i(int i11, int i12) {
        if (i11 < 0) {
            throw new IllegalArgumentException();
        }
        if (i12 == 0) {
            return this.f147150a.m164010f();
        }
        int length = this.f147151b.length;
        int[] iArr = new int[i11 + length];
        for (int i13 = 0; i13 < length; i13++) {
            iArr[i13] = this.f147150a.m164013i(this.f147151b[i13], i12);
        }
        return new C40387c(this.f147150a, iArr);
    }

    /* renamed from: j */
    public C40387c m164024j() {
        int length = this.f147151b.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = this.f147150a.m164014j(0, this.f147151b[i11]);
        }
        return new C40387c(this.f147150a, iArr);
    }

    /* renamed from: k */
    public C40387c m164025k(C40387c c40387c) {
        if (this.f147150a.equals(c40387c.f147150a)) {
            return c40387c.m164020f() ? this : m164015a(c40387c.m164024j());
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(m164019e() * 8);
        for (int iM164019e = m164019e(); iM164019e >= 0; iM164019e--) {
            int iM164017c = m164017c(iM164019e);
            if (iM164017c != 0) {
                if (iM164017c < 0) {
                    sb2.append(" - ");
                    iM164017c = -iM164017c;
                } else if (sb2.length() > 0) {
                    sb2.append(" + ");
                }
                if (iM164019e == 0 || iM164017c != 1) {
                    sb2.append(iM164017c);
                }
                if (iM164019e != 0) {
                    if (iM164019e == 1) {
                        sb2.append('x');
                    } else {
                        sb2.append("x^");
                        sb2.append(iM164019e);
                    }
                }
            }
        }
        return sb2.toString();
    }

    public C40387c(C40386b c40386b, int[] iArr) {
        if (iArr.length != 0) {
            this.f147150a = c40386b;
            int length = iArr.length;
            int i11 = 1;
            if (length > 1 && iArr[0] == 0) {
                while (i11 < length && iArr[i11] == 0) {
                    i11++;
                }
                if (i11 == length) {
                    this.f147151b = new int[]{0};
                    return;
                }
                int[] iArr2 = new int[length - i11];
                this.f147151b = iArr2;
                System.arraycopy(iArr, i11, iArr2, 0, iArr2.length);
                return;
            }
            this.f147151b = iArr;
            return;
        }
        throw new IllegalArgumentException();
    }
}
