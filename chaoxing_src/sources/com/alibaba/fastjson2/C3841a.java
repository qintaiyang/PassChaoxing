package com.alibaba.fastjson2;

import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3841a {

    /* renamed from: e */
    public static final long f7736e = 4294967295L;

    /* renamed from: f */
    public static final int[] f7737f = {1, 5, 25, 125, 625, 3125, 15625, 78125, 390625, 1953125, 9765625, 48828125, 244140625, 1220703125};

    /* renamed from: g */
    public static final int f7738g = 340;

    /* renamed from: h */
    public static final C3841a[] f7739h = new C3841a[f7738g];

    /* renamed from: i */
    public static final /* synthetic */ boolean f7740i = false;

    /* renamed from: a */
    public int[] f7741a;

    /* renamed from: b */
    public int f7742b;

    /* renamed from: c */
    public int f7743c;

    /* renamed from: d */
    public boolean f7744d;

    public C3841a(int[] iArr, int i11) {
        this.f7741a = iArr;
        this.f7742b = i11;
        this.f7743c = iArr.length;
        m10394s();
    }

    /* renamed from: l */
    public static void m10379l(int[] iArr, int i11, int i12, int i13, int[] iArr2) {
        long j11 = i12 & 4294967295L;
        long j12 = 0;
        int i14 = 0;
        long j13 = 0;
        for (int i15 = 0; i15 < i11; i15++) {
            long j14 = ((iArr[i15] & 4294967295L) * j11) + j13;
            iArr2[i15] = (int) j14;
            j13 = j14 >>> 32;
        }
        iArr2[i11] = (int) j13;
        long j15 = i13 & 4294967295L;
        while (i14 < i11) {
            int i16 = i14 + 1;
            long j16 = (iArr2[i16] & 4294967295L) + ((iArr[i14] & 4294967295L) * j15) + j12;
            iArr2[i16] = (int) j16;
            j12 = j16 >>> 32;
            i14 = i16;
        }
        iArr2[i11 + 1] = (int) j12;
    }

    /* renamed from: m */
    public static void m10380m(int[] iArr, int i11, int i12, int[] iArr2) {
        long j11 = i12 & 4294967295L;
        long j12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            long j13 = ((iArr[i13] & 4294967295L) * j11) + j12;
            iArr2[i13] = (int) j13;
            j12 = j13 >>> 32;
        }
        iArr2[i11] = (int) j12;
    }

    /* renamed from: t */
    public static C3841a m10382t(long j11, int i11, int i12) {
        int[] iArr;
        int i13 = (int) j11;
        int i14 = (int) (j11 >>> 32);
        int i15 = i12 >> 5;
        int i16 = i12 & 31;
        if (i11 == 0) {
            if (i12 == 0) {
                return new C3841a(new int[]{i13, i14}, 0);
            }
            if (i16 == 0) {
                return new C3841a(new int[]{i13, i14}, i15);
            }
            int i17 = 32 - i16;
            return new C3841a(new int[]{i13 << i16, (i13 >>> i17) | (i14 << i16), i14 >>> i17}, i15);
        }
        if (i11 >= f7737f.length) {
            C3841a c3841aM10375a = m10375a(i11);
            if (i14 == 0) {
                int i18 = c3841aM10375a.f7743c;
                iArr = new int[i18 + 1 + (i12 != 0 ? 1 : 0)];
                m10380m(c3841aM10375a.f7741a, i18, i13, iArr);
            } else {
                int i19 = c3841aM10375a.f7743c;
                iArr = new int[i19 + 2 + (i12 != 0 ? 1 : 0)];
                m10379l(c3841aM10375a.f7741a, i19, i13, i14, iArr);
            }
            return new C3841a(iArr, c3841aM10375a.f7742b).m10386g(i12);
        }
        long j12 = r4[i11] & 4294967295L;
        long j13 = (i13 & 4294967295L) * j12;
        int i21 = (int) j13;
        long j14 = ((4294967295L & i14) * j12) + (j13 >>> 32);
        int i22 = (int) j14;
        int i23 = (int) (j14 >>> 32);
        if (i16 == 0) {
            return new C3841a(new int[]{i21, i22, i23}, i15);
        }
        int i24 = 32 - i16;
        return new C3841a(new int[]{i21 << i16, (i21 >>> i24) | (i22 << i16), (i22 >>> i24) | (i23 << i16), i23 >>> i24}, i15);
    }

    /* renamed from: i */
    public void m10387i() {
        this.f7744d = true;
    }

    /* renamed from: o */
    public final void m10390o(int i11, int i12) {
        int i13;
        long j11 = i11 & 4294967295L;
        long j12 = ((r10[0] & 4294967295L) * j11) + (i12 & 4294967295L);
        this.f7741a[0] = (int) j12;
        long j13 = j12 >>> 32;
        int i14 = 1;
        while (true) {
            i13 = this.f7743c;
            if (i14 >= i13) {
                break;
            }
            long j14 = j13 + ((r6[i14] & 4294967295L) * j11);
            this.f7741a[i14] = (int) j14;
            j13 = j14 >>> 32;
            i14++;
        }
        if (j13 != 0) {
            int[] iArr = this.f7741a;
            this.f7743c = i13 + 1;
            iArr[i13] = (int) j13;
        }
    }

    static {
        int i11 = 0;
        while (true) {
            int[] iArr = f7737f;
            if (i11 >= iArr.length) {
                break;
            }
            C3841a c3841a = new C3841a(new int[]{iArr[i11]}, 0);
            c3841a.m10387i();
            f7739h[i11] = c3841a;
            i11++;
        }
        C3841a c3841aM10388j = f7739h[i11 - 1];
        while (i11 < 340) {
            C3841a[] c3841aArr = f7739h;
            c3841aM10388j = c3841aM10388j.m10388j(5);
            c3841aArr[i11] = c3841aM10388j;
            c3841aM10388j.m10387i();
            i11++;
        }
    }

    /* renamed from: a */
    public static C3841a m10375a(int i11) {
        return i11 < 340 ? f7739h[i11] : m10376b(i11);
    }

    /* renamed from: b */
    public static C3841a m10376b(int i11) {
        if (i11 < 340) {
            return f7739h[i11];
        }
        int i12 = i11 >> 1;
        int i13 = i11 - i12;
        C3841a c3841aM10376b = m10376b(i12);
        int[] iArr = f7737f;
        return i13 < iArr.length ? c3841aM10376b.m10388j(iArr[i13]) : c3841aM10376b.m10389k(m10376b(i13));
    }

    /* renamed from: c */
    public static int m10377c(int[] iArr, int i11) {
        while (i11 > 0) {
            i11--;
            if (iArr[i11] != 0) {
                return 1;
            }
        }
        return 0;
    }

    /* renamed from: h */
    public static void m10378h(int[] iArr, int i11, int[] iArr2, int i12, int i13, int i14) {
        while (i11 > 0) {
            int i15 = iArr[i11 - 1];
            iArr2[i11] = (i14 << i12) | (i15 >>> i13);
            i11--;
            i14 = i15;
        }
        iArr2[0] = i14 << i12;
    }

    /* renamed from: n */
    public static void m10381n(int[] iArr, int i11, int[] iArr2, int i12, int[] iArr3) {
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = iArr[i13] & 4294967295L;
            long j12 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                long j13 = j12 + (iArr3[r11] & 4294967295L) + ((iArr2[i14] & 4294967295L) * j11);
                iArr3[i13 + i14] = (int) j13;
                j12 = j13 >>> 32;
            }
            iArr3[i13 + i12] = (int) j12;
        }
    }

    /* renamed from: d */
    public int m10383d(C3841a c3841a) {
        int i11 = this.f7743c;
        int i12 = this.f7742b + i11;
        int i13 = c3841a.f7743c;
        int i14 = c3841a.f7742b + i13;
        if (i12 > i14) {
            return 1;
        }
        if (i12 < i14) {
            return -1;
        }
        while (i11 > 0 && i13 > 0) {
            i11--;
            int i15 = this.f7741a[i11];
            i13--;
            int i16 = c3841a.f7741a[i13];
            if (i15 != i16) {
                return (((long) i15) & 4294967295L) < (((long) i16) & 4294967295L) ? -1 : 1;
            }
        }
        if (i11 > 0) {
            return m10377c(this.f7741a, i11);
        }
        if (i13 > 0) {
            return -m10377c(c3841a.f7741a, i13);
        }
        return 0;
    }

    /* renamed from: e */
    public int m10384e(int i11, int i12) {
        if (i11 != 0) {
            return m10383d(m10375a(i11).m10386g(i12));
        }
        int i13 = i12 >> 5;
        int i14 = i12 & 31;
        int i15 = this.f7743c;
        int i16 = this.f7742b + i15;
        int i17 = i13 + 1;
        if (i16 > i17) {
            return 1;
        }
        if (i16 < i17) {
            return -1;
        }
        int[] iArr = this.f7741a;
        int i18 = iArr[i15 - 1];
        int i19 = 1 << i14;
        return i18 != i19 ? (((long) i18) & 4294967295L) < (((long) i19) & 4294967295L) ? -1 : 1 : m10377c(iArr, i15 - 1);
    }

    /* renamed from: f */
    public C3841a m10385f(C3841a c3841a) {
        C3841a c3841a2 = this.f7744d ? new C3841a((int[]) this.f7741a.clone(), this.f7742b) : this;
        int i11 = c3841a.f7742b - c3841a2.f7742b;
        int[] iArr = c3841a.f7741a;
        int[] iArr2 = c3841a2.f7741a;
        int i12 = c3841a.f7743c;
        int i13 = c3841a2.f7743c;
        int i14 = 0;
        if (i11 < 0) {
            int i15 = i13 - i11;
            if (i15 < iArr2.length) {
                int i16 = -i11;
                System.arraycopy(iArr2, 0, iArr2, i16, i13);
                Arrays.fill(iArr2, 0, i16, 0);
            } else {
                int[] iArr3 = new int[i15];
                System.arraycopy(iArr2, 0, iArr3, -i11, i13);
                c3841a2.f7741a = iArr3;
                iArr2 = iArr3;
            }
            c3841a2.f7742b = c3841a.f7742b;
            c3841a2.f7743c = i15;
            i13 = i15;
            i11 = 0;
        }
        long j11 = 0;
        while (i14 < i12 && i11 < i13) {
            long j12 = ((iArr2[i11] & 4294967295L) - (iArr[i14] & 4294967295L)) + j11;
            iArr2[i11] = (int) j12;
            j11 = j12 >> 32;
            i14++;
            i11++;
            c3841a2 = c3841a2;
        }
        C3841a c3841a3 = c3841a2;
        while (j11 != 0 && i11 < i13) {
            long j13 = (iArr2[i11] & 4294967295L) + j11;
            iArr2[i11] = (int) j13;
            j11 = j13 >> 32;
            i11++;
        }
        c3841a3.m10394s();
        return c3841a3;
    }

    /* renamed from: g */
    public C3841a m10386g(int i11) {
        int i12;
        int[] iArr;
        int i13;
        int[] iArr2;
        if (i11 != 0 && (i12 = this.f7743c) != 0) {
            int i14 = i11 >> 5;
            int i15 = i11 & 31;
            if (this.f7744d) {
                if (i15 == 0) {
                    return new C3841a(Arrays.copyOf(this.f7741a, i12), this.f7742b + i14);
                }
                int i16 = 32 - i15;
                int i17 = i12 - 1;
                int[] iArr3 = this.f7741a;
                int i18 = iArr3[i17];
                int i19 = i18 >>> i16;
                if (i19 != 0) {
                    iArr2 = new int[i12 + 1];
                    iArr2[i12] = i19;
                } else {
                    iArr2 = new int[i12];
                }
                m10378h(iArr3, i17, iArr2, i15, i16, i18);
                return new C3841a(iArr2, this.f7742b + i14);
            }
            if (i15 != 0) {
                int i21 = 32 - i15;
                int[] iArr4 = this.f7741a;
                int i22 = 0;
                int i23 = iArr4[0];
                if ((i23 << i15) == 0) {
                    while (true) {
                        i13 = this.f7743c;
                        if (i22 >= i13 - 1) {
                            break;
                        }
                        int i24 = i23 >>> i21;
                        int[] iArr5 = this.f7741a;
                        int i25 = i22 + 1;
                        int i26 = iArr5[i25];
                        iArr5[i22] = i24 | (i26 << i15);
                        i22 = i25;
                        i23 = i26;
                    }
                    int i27 = i23 >>> i21;
                    this.f7741a[i22] = i27;
                    if (i27 == 0) {
                        this.f7743c = i13 - 1;
                    }
                    this.f7742b++;
                } else {
                    int i28 = i12 - 1;
                    int i29 = iArr4[i28];
                    int i31 = i29 >>> i21;
                    if (i31 != 0) {
                        if (i12 == iArr4.length) {
                            iArr = new int[i12 + 1];
                            this.f7741a = iArr;
                        } else {
                            iArr = iArr4;
                        }
                        this.f7743c = i12 + 1;
                        iArr[i12] = i31;
                    } else {
                        iArr = iArr4;
                    }
                    m10378h(iArr4, i28, iArr, i15, i21, i29);
                }
            }
            this.f7742b += i14;
        }
        return this;
    }

    /* renamed from: j */
    public final C3841a m10388j(int i11) {
        int i12 = this.f7743c;
        if (i12 == 0) {
            return this;
        }
        int[] iArr = new int[i12 + 1];
        m10380m(this.f7741a, i12, i11, iArr);
        return new C3841a(iArr, this.f7742b);
    }

    /* renamed from: k */
    public final C3841a m10389k(C3841a c3841a) {
        if (this.f7743c == 0) {
            return this;
        }
        if (m10393r() == 1) {
            return c3841a.m10388j(this.f7741a[0]);
        }
        if (c3841a.f7743c == 0) {
            return c3841a;
        }
        if (c3841a.m10393r() == 1) {
            return m10388j(c3841a.f7741a[0]);
        }
        int i11 = this.f7743c;
        int i12 = c3841a.f7743c;
        int[] iArr = new int[i11 + i12];
        m10381n(this.f7741a, i11, c3841a.f7741a, i12, iArr);
        return new C3841a(iArr, this.f7742b + c3841a.f7742b);
    }

    /* renamed from: p */
    public C3841a m10391p(int i11, int i12) {
        C3841a c3841a;
        int i13 = this.f7743c;
        if (i13 == 0) {
            return this;
        }
        if (i11 != 0) {
            int i14 = i12 != 0 ? 1 : 0;
            int[] iArr = f7737f;
            if (i11 < iArr.length) {
                int[] iArr2 = new int[i13 + 1 + i14];
                m10380m(this.f7741a, i13, iArr[i11], iArr2);
                c3841a = new C3841a(iArr2, this.f7742b);
            } else {
                C3841a c3841aM10375a = m10375a(i11);
                int[] iArr3 = new int[this.f7743c + c3841aM10375a.m10393r() + i14];
                m10381n(this.f7741a, this.f7743c, c3841aM10375a.f7741a, c3841aM10375a.f7743c, iArr3);
                c3841a = new C3841a(iArr3, this.f7742b + c3841aM10375a.f7742b);
            }
        } else {
            c3841a = this;
        }
        return c3841a.m10386g(i12);
    }

    /* renamed from: q */
    public C3841a m10392q(C3841a c3841a) {
        long j11;
        C3841a c3841a2 = c3841a;
        if (c3841a2.f7744d) {
            c3841a2 = new C3841a((int[]) c3841a2.f7741a.clone(), c3841a2.f7742b);
        }
        int i11 = this.f7742b - c3841a2.f7742b;
        int[] iArrCopyOf = c3841a2.f7741a;
        int[] iArr = this.f7741a;
        int i12 = c3841a2.f7743c;
        int i13 = this.f7743c;
        if (i11 < 0) {
            if (i13 < iArrCopyOf.length) {
                int i14 = -i11;
                System.arraycopy(iArrCopyOf, 0, iArrCopyOf, i14, i12);
                Arrays.fill(iArrCopyOf, 0, i14, 0);
            } else {
                int[] iArr2 = new int[i13];
                System.arraycopy(iArrCopyOf, 0, iArr2, -i11, i12);
                c3841a2.f7741a = iArr2;
                iArrCopyOf = iArr2;
            }
            c3841a2.f7742b = this.f7742b;
            i11 = 0;
        } else {
            int i15 = i13 + i11;
            if (i15 >= iArrCopyOf.length) {
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i15);
                c3841a2.f7741a = iArrCopyOf;
            }
        }
        int i16 = 0;
        long j12 = 0;
        while (true) {
            j11 = 4294967295L;
            if (i16 >= i11) {
                break;
            }
            long j13 = (0 - (iArrCopyOf[i16] & 4294967295L)) + j12;
            iArrCopyOf[i16] = (int) j13;
            j12 = j13 >> 32;
            i16++;
        }
        int i17 = 0;
        while (i17 < i13) {
            long j14 = j11;
            long j15 = ((iArr[i17] & j11) - (iArrCopyOf[i16] & j14)) + j12;
            iArrCopyOf[i16] = (int) j15;
            j12 = j15 >> 32;
            i16++;
            i17++;
            j11 = j14;
        }
        c3841a2.f7743c = i16;
        c3841a2.m10394s();
        return c3841a2;
    }

    /* renamed from: r */
    public final int m10393r() {
        return this.f7743c + this.f7742b;
    }

    /* renamed from: s */
    public final void m10394s() {
        int i11 = this.f7743c;
        if (i11 > 0) {
            int i12 = i11 - 1;
            if (this.f7741a[i12] == 0) {
                while (i12 > 0 && this.f7741a[i12 - 1] == 0) {
                    i12--;
                }
                this.f7743c = i12;
                if (i12 == 0) {
                    this.f7742b = 0;
                }
            }
        }
    }

    public C3841a(long j11, char[] cArr, int i11, int i12) {
        int[] iArr = new int[Math.max((i12 + 8) / 9, 2)];
        this.f7741a = iArr;
        int i13 = 0;
        iArr[0] = (int) j11;
        iArr[1] = (int) (j11 >>> 32);
        this.f7742b = 0;
        this.f7743c = 2;
        int i14 = i12 - 5;
        while (i11 < i14) {
            int i15 = i11 + 5;
            int i16 = cArr[i11] - '0';
            i11++;
            while (i11 < i15) {
                i16 = ((i16 * 10) + cArr[i11]) - 48;
                i11++;
            }
            m10390o(100000, i16);
        }
        int i17 = 1;
        while (i11 < i12) {
            i13 = ((i13 * 10) + cArr[i11]) - 48;
            i17 *= 10;
            i11++;
        }
        if (i17 != 1) {
            m10390o(i17, i13);
        }
        m10394s();
    }
}
