package com.alibaba.fastjson2;

import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3315a {

    /* renamed from: e */
    public static final long f6009e = 4294967295L;

    /* renamed from: f */
    public static final int[] f6010f = {1, 5, 25, 125, 625, 3125, 15625, 78125, 390625, 1953125, 9765625, 48828125, 244140625, 1220703125};

    /* renamed from: g */
    public static final int f6011g = 340;

    /* renamed from: h */
    public static final C3315a[] f6012h = new C3315a[f6011g];

    /* renamed from: i */
    public static final /* synthetic */ boolean f6013i = false;

    /* renamed from: a */
    public int[] f6014a;

    /* renamed from: b */
    public int f6015b;

    /* renamed from: c */
    public int f6016c;

    /* renamed from: d */
    public boolean f6017d;

    public C3315a(int[] iArr, int i9) {
        this.f6014a = iArr;
        this.f6015b = i9;
        this.f6016c = iArr.length;
        m7112s();
    }

    /* renamed from: l */
    public static void m7097l(int[] iArr, int i9, int i10, int i11, int[] iArr2) {
        long j9 = i10 & 4294967295L;
        long j10 = 0;
        int i12 = 0;
        long j11 = 0;
        for (int i13 = 0; i13 < i9; i13++) {
            long j12 = ((iArr[i13] & 4294967295L) * j9) + j11;
            iArr2[i13] = (int) j12;
            j11 = j12 >>> 32;
        }
        iArr2[i9] = (int) j11;
        long j13 = i11 & 4294967295L;
        while (i12 < i9) {
            int i14 = i12 + 1;
            long j14 = (iArr2[i14] & 4294967295L) + ((iArr[i12] & 4294967295L) * j13) + j10;
            iArr2[i14] = (int) j14;
            j10 = j14 >>> 32;
            i12 = i14;
        }
        iArr2[i9 + 1] = (int) j10;
    }

    /* renamed from: m */
    public static void m7098m(int[] iArr, int i9, int i10, int[] iArr2) {
        long j9 = i10 & 4294967295L;
        long j10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            long j11 = ((iArr[i11] & 4294967295L) * j9) + j10;
            iArr2[i11] = (int) j11;
            j10 = j11 >>> 32;
        }
        iArr2[i9] = (int) j10;
    }

    /* renamed from: t */
    public static C3315a m7100t(long j9, int i9, int i10) {
        int[] iArr;
        int i11 = (int) j9;
        int i12 = (int) (j9 >>> 32);
        int i13 = i10 >> 5;
        int i14 = i10 & 31;
        if (i9 == 0) {
            if (i10 == 0) {
                return new C3315a(new int[]{i11, i12}, 0);
            }
            if (i14 == 0) {
                return new C3315a(new int[]{i11, i12}, i13);
            }
            int i15 = 32 - i14;
            return new C3315a(new int[]{i11 << i14, (i11 >>> i15) | (i12 << i14), i12 >>> i15}, i13);
        }
        if (i9 >= f6010f.length) {
            C3315a c3315aM7093a = m7093a(i9);
            if (i12 == 0) {
                int i16 = c3315aM7093a.f6016c;
                iArr = new int[i16 + 1 + (i10 != 0 ? 1 : 0)];
                m7098m(c3315aM7093a.f6014a, i16, i11, iArr);
            } else {
                int i17 = c3315aM7093a.f6016c;
                iArr = new int[i17 + 2 + (i10 != 0 ? 1 : 0)];
                m7097l(c3315aM7093a.f6014a, i17, i11, i12, iArr);
            }
            return new C3315a(iArr, c3315aM7093a.f6015b).m7104g(i10);
        }
        long j10 = r4[i9] & 4294967295L;
        long j11 = (i11 & 4294967295L) * j10;
        int i18 = (int) j11;
        long j12 = ((4294967295L & i12) * j10) + (j11 >>> 32);
        int i19 = (int) j12;
        int i20 = (int) (j12 >>> 32);
        if (i14 == 0) {
            return new C3315a(new int[]{i18, i19, i20}, i13);
        }
        int i21 = 32 - i14;
        return new C3315a(new int[]{i18 << i14, (i18 >>> i21) | (i19 << i14), (i19 >>> i21) | (i20 << i14), i20 >>> i21}, i13);
    }

    /* renamed from: i */
    public void m7105i() {
        this.f6017d = true;
    }

    /* renamed from: o */
    public final void m7108o(int i9, int i10) {
        int i11;
        long j9 = i9 & 4294967295L;
        long j10 = ((r10[0] & 4294967295L) * j9) + (i10 & 4294967295L);
        this.f6014a[0] = (int) j10;
        long j11 = j10 >>> 32;
        int i12 = 1;
        while (true) {
            i11 = this.f6016c;
            if (i12 >= i11) {
                break;
            }
            long j12 = j11 + ((r6[i12] & 4294967295L) * j9);
            this.f6014a[i12] = (int) j12;
            j11 = j12 >>> 32;
            i12++;
        }
        if (j11 != 0) {
            int[] iArr = this.f6014a;
            this.f6016c = i11 + 1;
            iArr[i11] = (int) j11;
        }
    }

    static {
        int i9 = 0;
        while (true) {
            int[] iArr = f6010f;
            if (i9 >= iArr.length) {
                break;
            }
            C3315a c3315a = new C3315a(new int[]{iArr[i9]}, 0);
            c3315a.m7105i();
            f6012h[i9] = c3315a;
            i9++;
        }
        C3315a c3315aM7106j = f6012h[i9 - 1];
        while (i9 < 340) {
            C3315a[] c3315aArr = f6012h;
            c3315aM7106j = c3315aM7106j.m7106j(5);
            c3315aArr[i9] = c3315aM7106j;
            c3315aM7106j.m7105i();
            i9++;
        }
    }

    /* renamed from: a */
    public static C3315a m7093a(int i9) {
        return i9 < 340 ? f6012h[i9] : m7094b(i9);
    }

    /* renamed from: b */
    public static C3315a m7094b(int i9) {
        if (i9 < 340) {
            return f6012h[i9];
        }
        int i10 = i9 >> 1;
        int i11 = i9 - i10;
        C3315a c3315aM7094b = m7094b(i10);
        int[] iArr = f6010f;
        return i11 < iArr.length ? c3315aM7094b.m7106j(iArr[i11]) : c3315aM7094b.m7107k(m7094b(i11));
    }

    /* renamed from: c */
    public static int m7095c(int[] iArr, int i9) {
        while (i9 > 0) {
            i9--;
            if (iArr[i9] != 0) {
                return 1;
            }
        }
        return 0;
    }

    /* renamed from: h */
    public static void m7096h(int[] iArr, int i9, int[] iArr2, int i10, int i11, int i12) {
        while (i9 > 0) {
            int i13 = iArr[i9 - 1];
            iArr2[i9] = (i12 << i10) | (i13 >>> i11);
            i9--;
            i12 = i13;
        }
        iArr2[0] = i12 << i10;
    }

    /* renamed from: n */
    public static void m7099n(int[] iArr, int i9, int[] iArr2, int i10, int[] iArr3) {
        for (int i11 = 0; i11 < i9; i11++) {
            long j9 = iArr[i11] & 4294967295L;
            long j10 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                long j11 = j10 + (iArr3[r11] & 4294967295L) + ((iArr2[i12] & 4294967295L) * j9);
                iArr3[i11 + i12] = (int) j11;
                j10 = j11 >>> 32;
            }
            iArr3[i11 + i10] = (int) j10;
        }
    }

    /* renamed from: d */
    public int m7101d(C3315a c3315a) {
        int i9 = this.f6016c;
        int i10 = this.f6015b + i9;
        int i11 = c3315a.f6016c;
        int i12 = c3315a.f6015b + i11;
        if (i10 > i12) {
            return 1;
        }
        if (i10 < i12) {
            return -1;
        }
        while (i9 > 0 && i11 > 0) {
            i9--;
            int i13 = this.f6014a[i9];
            i11--;
            int i14 = c3315a.f6014a[i11];
            if (i13 != i14) {
                return (((long) i13) & 4294967295L) < (((long) i14) & 4294967295L) ? -1 : 1;
            }
        }
        if (i9 > 0) {
            return m7095c(this.f6014a, i9);
        }
        if (i11 > 0) {
            return -m7095c(c3315a.f6014a, i11);
        }
        return 0;
    }

    /* renamed from: e */
    public int m7102e(int i9, int i10) {
        if (i9 != 0) {
            return m7101d(m7093a(i9).m7104g(i10));
        }
        int i11 = i10 >> 5;
        int i12 = i10 & 31;
        int i13 = this.f6016c;
        int i14 = this.f6015b + i13;
        int i15 = i11 + 1;
        if (i14 > i15) {
            return 1;
        }
        if (i14 < i15) {
            return -1;
        }
        int[] iArr = this.f6014a;
        int i16 = iArr[i13 - 1];
        int i17 = 1 << i12;
        return i16 != i17 ? (((long) i16) & 4294967295L) < (((long) i17) & 4294967295L) ? -1 : 1 : m7095c(iArr, i13 - 1);
    }

    /* renamed from: f */
    public C3315a m7103f(C3315a c3315a) {
        C3315a c3315a2 = this.f6017d ? new C3315a((int[]) this.f6014a.clone(), this.f6015b) : this;
        int i9 = c3315a.f6015b - c3315a2.f6015b;
        int[] iArr = c3315a.f6014a;
        int[] iArr2 = c3315a2.f6014a;
        int i10 = c3315a.f6016c;
        int i11 = c3315a2.f6016c;
        int i12 = 0;
        if (i9 < 0) {
            int i13 = i11 - i9;
            if (i13 < iArr2.length) {
                int i14 = -i9;
                System.arraycopy(iArr2, 0, iArr2, i14, i11);
                Arrays.fill(iArr2, 0, i14, 0);
            } else {
                int[] iArr3 = new int[i13];
                System.arraycopy(iArr2, 0, iArr3, -i9, i11);
                c3315a2.f6014a = iArr3;
                iArr2 = iArr3;
            }
            c3315a2.f6015b = c3315a.f6015b;
            c3315a2.f6016c = i13;
            i11 = i13;
            i9 = 0;
        }
        long j9 = 0;
        while (i12 < i10 && i9 < i11) {
            long j10 = ((iArr2[i9] & 4294967295L) - (iArr[i12] & 4294967295L)) + j9;
            iArr2[i9] = (int) j10;
            j9 = j10 >> 32;
            i12++;
            i9++;
            c3315a2 = c3315a2;
        }
        C3315a c3315a3 = c3315a2;
        while (j9 != 0 && i9 < i11) {
            long j11 = (iArr2[i9] & 4294967295L) + j9;
            iArr2[i9] = (int) j11;
            j9 = j11 >> 32;
            i9++;
        }
        c3315a3.m7112s();
        return c3315a3;
    }

    /* renamed from: g */
    public C3315a m7104g(int i9) {
        int i10;
        int[] iArr;
        int i11;
        int[] iArr2;
        if (i9 != 0 && (i10 = this.f6016c) != 0) {
            int i12 = i9 >> 5;
            int i13 = i9 & 31;
            if (this.f6017d) {
                if (i13 == 0) {
                    return new C3315a(Arrays.copyOf(this.f6014a, i10), this.f6015b + i12);
                }
                int i14 = 32 - i13;
                int i15 = i10 - 1;
                int[] iArr3 = this.f6014a;
                int i16 = iArr3[i15];
                int i17 = i16 >>> i14;
                if (i17 != 0) {
                    iArr2 = new int[i10 + 1];
                    iArr2[i10] = i17;
                } else {
                    iArr2 = new int[i10];
                }
                m7096h(iArr3, i15, iArr2, i13, i14, i16);
                return new C3315a(iArr2, this.f6015b + i12);
            }
            if (i13 != 0) {
                int i18 = 32 - i13;
                int[] iArr4 = this.f6014a;
                int i19 = 0;
                int i20 = iArr4[0];
                if ((i20 << i13) == 0) {
                    while (true) {
                        i11 = this.f6016c;
                        if (i19 >= i11 - 1) {
                            break;
                        }
                        int i21 = i20 >>> i18;
                        int[] iArr5 = this.f6014a;
                        int i22 = i19 + 1;
                        int i23 = iArr5[i22];
                        iArr5[i19] = i21 | (i23 << i13);
                        i19 = i22;
                        i20 = i23;
                    }
                    int i24 = i20 >>> i18;
                    this.f6014a[i19] = i24;
                    if (i24 == 0) {
                        this.f6016c = i11 - 1;
                    }
                    this.f6015b++;
                } else {
                    int i25 = i10 - 1;
                    int i26 = iArr4[i25];
                    int i27 = i26 >>> i18;
                    if (i27 != 0) {
                        if (i10 == iArr4.length) {
                            iArr = new int[i10 + 1];
                            this.f6014a = iArr;
                        } else {
                            iArr = iArr4;
                        }
                        this.f6016c = i10 + 1;
                        iArr[i10] = i27;
                    } else {
                        iArr = iArr4;
                    }
                    m7096h(iArr4, i25, iArr, i13, i18, i26);
                }
            }
            this.f6015b += i12;
        }
        return this;
    }

    /* renamed from: j */
    public final C3315a m7106j(int i9) {
        int i10 = this.f6016c;
        if (i10 == 0) {
            return this;
        }
        int[] iArr = new int[i10 + 1];
        m7098m(this.f6014a, i10, i9, iArr);
        return new C3315a(iArr, this.f6015b);
    }

    /* renamed from: k */
    public final C3315a m7107k(C3315a c3315a) {
        if (this.f6016c == 0) {
            return this;
        }
        if (m7111r() == 1) {
            return c3315a.m7106j(this.f6014a[0]);
        }
        if (c3315a.f6016c == 0) {
            return c3315a;
        }
        if (c3315a.m7111r() == 1) {
            return m7106j(c3315a.f6014a[0]);
        }
        int i9 = this.f6016c;
        int i10 = c3315a.f6016c;
        int[] iArr = new int[i9 + i10];
        m7099n(this.f6014a, i9, c3315a.f6014a, i10, iArr);
        return new C3315a(iArr, this.f6015b + c3315a.f6015b);
    }

    /* renamed from: p */
    public C3315a m7109p(int i9, int i10) {
        C3315a c3315a;
        int i11 = this.f6016c;
        if (i11 == 0) {
            return this;
        }
        if (i9 != 0) {
            int i12 = i10 != 0 ? 1 : 0;
            int[] iArr = f6010f;
            if (i9 < iArr.length) {
                int[] iArr2 = new int[i11 + 1 + i12];
                m7098m(this.f6014a, i11, iArr[i9], iArr2);
                c3315a = new C3315a(iArr2, this.f6015b);
            } else {
                C3315a c3315aM7093a = m7093a(i9);
                int[] iArr3 = new int[this.f6016c + c3315aM7093a.m7111r() + i12];
                m7099n(this.f6014a, this.f6016c, c3315aM7093a.f6014a, c3315aM7093a.f6016c, iArr3);
                c3315a = new C3315a(iArr3, this.f6015b + c3315aM7093a.f6015b);
            }
        } else {
            c3315a = this;
        }
        return c3315a.m7104g(i10);
    }

    /* renamed from: q */
    public C3315a m7110q(C3315a c3315a) {
        long j9;
        C3315a c3315a2 = c3315a;
        if (c3315a2.f6017d) {
            c3315a2 = new C3315a((int[]) c3315a2.f6014a.clone(), c3315a2.f6015b);
        }
        int i9 = this.f6015b - c3315a2.f6015b;
        int[] iArrCopyOf = c3315a2.f6014a;
        int[] iArr = this.f6014a;
        int i10 = c3315a2.f6016c;
        int i11 = this.f6016c;
        if (i9 < 0) {
            if (i11 < iArrCopyOf.length) {
                int i12 = -i9;
                System.arraycopy(iArrCopyOf, 0, iArrCopyOf, i12, i10);
                Arrays.fill(iArrCopyOf, 0, i12, 0);
            } else {
                int[] iArr2 = new int[i11];
                System.arraycopy(iArrCopyOf, 0, iArr2, -i9, i10);
                c3315a2.f6014a = iArr2;
                iArrCopyOf = iArr2;
            }
            c3315a2.f6015b = this.f6015b;
            i9 = 0;
        } else {
            int i13 = i11 + i9;
            if (i13 >= iArrCopyOf.length) {
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i13);
                c3315a2.f6014a = iArrCopyOf;
            }
        }
        int i14 = 0;
        long j10 = 0;
        while (true) {
            j9 = 4294967295L;
            if (i14 >= i9) {
                break;
            }
            long j11 = (0 - (iArrCopyOf[i14] & 4294967295L)) + j10;
            iArrCopyOf[i14] = (int) j11;
            j10 = j11 >> 32;
            i14++;
        }
        int i15 = 0;
        while (i15 < i11) {
            long j12 = j9;
            long j13 = ((iArr[i15] & j9) - (iArrCopyOf[i14] & j12)) + j10;
            iArrCopyOf[i14] = (int) j13;
            j10 = j13 >> 32;
            i14++;
            i15++;
            j9 = j12;
        }
        c3315a2.f6016c = i14;
        c3315a2.m7112s();
        return c3315a2;
    }

    /* renamed from: r */
    public final int m7111r() {
        return this.f6016c + this.f6015b;
    }

    /* renamed from: s */
    public final void m7112s() {
        int i9 = this.f6016c;
        if (i9 > 0) {
            int i10 = i9 - 1;
            if (this.f6014a[i10] == 0) {
                while (i10 > 0 && this.f6014a[i10 - 1] == 0) {
                    i10--;
                }
                this.f6016c = i10;
                if (i10 == 0) {
                    this.f6015b = 0;
                }
            }
        }
    }

    public C3315a(long j9, char[] cArr, int i9, int i10) {
        int[] iArr = new int[Math.max((i10 + 8) / 9, 2)];
        this.f6014a = iArr;
        int i11 = 0;
        iArr[0] = (int) j9;
        iArr[1] = (int) (j9 >>> 32);
        this.f6015b = 0;
        this.f6016c = 2;
        int i12 = i10 - 5;
        while (i9 < i12) {
            int i13 = i9 + 5;
            int i14 = cArr[i9] - '0';
            i9++;
            while (i9 < i13) {
                i14 = ((i14 * 10) + cArr[i9]) - 48;
                i9++;
            }
            m7108o(100000, i14);
        }
        int i15 = 1;
        while (i9 < i10) {
            i11 = ((i11 * 10) + cArr[i9]) - 48;
            i15 *= 10;
            i9++;
        }
        if (i15 != 1) {
            m7108o(i15, i11);
        }
        m7112s();
    }
}
