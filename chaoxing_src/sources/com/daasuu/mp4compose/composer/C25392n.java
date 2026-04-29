package com.daasuu.mp4compose.composer;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.composer.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25392n {

    /* renamed from: C */
    public static final int f96744C = 65;

    /* renamed from: D */
    public static final int f96745D = 400;

    /* renamed from: E */
    public static final int f96746E = 4000;

    /* renamed from: F */
    public static final /* synthetic */ boolean f96747F = false;

    /* renamed from: A */
    public int f96748A;

    /* renamed from: B */
    public int f96749B;

    /* renamed from: a */
    public short[] f96750a;

    /* renamed from: b */
    public short[] f96751b;

    /* renamed from: c */
    public short[] f96752c;

    /* renamed from: d */
    public short[] f96753d;

    /* renamed from: e */
    public float f96754e;

    /* renamed from: f */
    public float f96755f;

    /* renamed from: g */
    public float f96756g;

    /* renamed from: h */
    public float f96757h;

    /* renamed from: i */
    public int f96758i;

    /* renamed from: j */
    public int f96759j;

    /* renamed from: k */
    public boolean f96760k;

    /* renamed from: l */
    public int f96761l;

    /* renamed from: m */
    public int f96762m;

    /* renamed from: n */
    public int f96763n;

    /* renamed from: o */
    public int f96764o;

    /* renamed from: p */
    public int f96765p;

    /* renamed from: q */
    public int f96766q;

    /* renamed from: r */
    public int f96767r;

    /* renamed from: s */
    public int f96768s;

    /* renamed from: t */
    public int f96769t;

    /* renamed from: u */
    public int f96770u;

    /* renamed from: v */
    public int f96771v;

    /* renamed from: w */
    public int f96772w;

    /* renamed from: x */
    public int f96773x;

    /* renamed from: y */
    public int f96774y;

    /* renamed from: z */
    public int f96775z;

    /* renamed from: E */
    public static void m103838E(int i11, int i12, short[] sArr, int i13, short[] sArr2, int i14, short[] sArr3, int i15) {
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = (i13 * i12) + i16;
            int i18 = (i15 * i12) + i16;
            int i19 = (i14 * i12) + i16;
            for (int i21 = 0; i21 < i11; i21++) {
                sArr[i17] = (short) (((sArr2[i19] * (i11 - i21)) + (sArr3[i18] * i21)) / i11);
                i17 += i12;
                i19 += i12;
                i18 += i12;
            }
        }
    }

    /* renamed from: F */
    public final void m103844F(int i11, int i12, int i13, short[] sArr, int i14, short[] sArr2, int i15, short[] sArr3, int i16) {
        for (int i17 = 0; i17 < i12; i17++) {
            int i18 = (i14 * i12) + i17;
            int i19 = (i16 * i12) + i17;
            int i21 = (i15 * i12) + i17;
            for (int i22 = 0; i22 < i11 + i13; i22++) {
                if (i22 < i13) {
                    sArr[i18] = (short) ((sArr2[i21] * (i11 - i22)) / i11);
                    i21 += i12;
                } else {
                    if (i22 < i11) {
                        sArr[i18] = (short) (((sArr2[i21] * (i11 - i22)) + (sArr3[i19] * (i22 - i13))) / i11);
                        i21 += i12;
                    } else {
                        sArr[i18] = (short) ((sArr3[i19] * (i22 - i13)) / i11);
                    }
                    i19 += i12;
                }
                i18 += i12;
            }
        }
    }

    /* renamed from: G */
    public final boolean m103845G(int i11, int i12, boolean z11) {
        if (i11 == 0 || this.f96774y == 0) {
            return false;
        }
        return z11 ? i12 <= i11 * 3 && i11 * 2 > this.f96775z * 3 : i11 > this.f96775z;
    }

    /* renamed from: h */
    public static int m103839h(float[] fArr, int i11, float f11, float f12, float f13, float f14, boolean z11, int i12, int i13) {
        C25392n c25392n = new C25392n(i12, i13);
        c25392n.m103860V(f11);
        c25392n.m103857S(f12);
        c25392n.m103859U(f13);
        c25392n.m103861W(f14);
        c25392n.m103856R(z11);
        c25392n.m103866a0(fArr, i11);
        c25392n.m103883q();
        int iM103854P = c25392n.m103854P();
        c25392n.m103848J(fArr, iM103854P);
        return iM103854P;
    }

    /* renamed from: A */
    public final int m103840A(short[] sArr, int i11, float f11, int i12) {
        int i13;
        if (f11 < 0.5f) {
            i13 = (int) ((i12 * f11) / (1.0f - f11));
        } else {
            this.f96772w = (int) ((i12 * ((2.0f * f11) - 1.0f)) / (1.0f - f11));
            i13 = i12;
        }
        int i14 = i12 + i13;
        m103880n(i14);
        m103842C(this.f96751b, this.f96767r, sArr, i11, i12);
        m103838E(i13, this.f96762m, this.f96751b, this.f96767r + i12, sArr, i11 + i12, sArr, i11);
        this.f96767r += i14;
        return i13;
    }

    /* renamed from: B */
    public final short m103841B(short[] sArr, int i11, int i12, int i13) {
        short s11 = sArr[i11];
        short s12 = sArr[i11 + this.f96762m];
        int i14 = this.f96759j * i12;
        int i15 = this.f96758i;
        int i16 = i15 * i13;
        int i17 = (i15 + 1) * i13;
        int i18 = i17 - i14;
        int i19 = i17 - i16;
        return (short) (((s11 * i18) + ((i19 - i18) * s12)) / i19);
    }

    /* renamed from: C */
    public final void m103842C(short[] sArr, int i11, short[] sArr2, int i12, int i13) {
        int i14 = this.f96762m;
        System.arraycopy(sArr2, i12 * i14, sArr, i11 * i14, i13 * i14);
    }

    /* renamed from: D */
    public final void m103843D(int i11) {
        int i12 = this.f96767r - i11;
        int i13 = this.f96768s + i12;
        int i14 = this.f96764o;
        if (i13 > i14) {
            int i15 = i14 + (i14 >> 1) + i12;
            this.f96764o = i15;
            this.f96752c = m103853O(this.f96752c, i15);
        }
        m103842C(this.f96752c, this.f96768s, this.f96751b, i11, i12);
        this.f96767r = i11;
        this.f96768s += i12;
    }

    /* renamed from: H */
    public final void m103846H() {
        int i11 = this.f96767r;
        float f11 = this.f96754e;
        float f12 = this.f96756g;
        float f13 = f11 / f12;
        float f14 = this.f96757h;
        if (!this.f96760k) {
            f14 *= f12;
        }
        double d11 = f13;
        if (d11 > 1.00001d || d11 < 0.99999d) {
            m103875i(f13);
        } else {
            m103877k(this.f96750a, 0, this.f96766q);
            this.f96766q = 0;
        }
        if (this.f96760k) {
            if (this.f96756g != 1.0f) {
                m103872e(i11);
            }
        } else if (f14 != 1.0f) {
            m103873f(f14, i11);
        }
        float f15 = this.f96755f;
        if (f15 != 1.0f) {
            m103855Q(this.f96751b, i11, this.f96767r - i11, f15);
        }
    }

    /* renamed from: I */
    public final int m103847I(byte[] bArr, int i11) {
        int i12;
        int i13;
        int i14 = i11 / (this.f96762m * 2);
        int i15 = this.f96767r;
        if (i15 == 0 || i14 == 0) {
            return 0;
        }
        if (i15 > i14) {
            i12 = i14;
            i13 = i15 - i14;
        } else {
            i12 = i15;
            i13 = 0;
        }
        for (int i16 = 0; i16 < this.f96762m * i12; i16++) {
            short s11 = this.f96751b[i16];
            int i17 = i16 << 1;
            bArr[i17] = (byte) (s11 & 255);
            bArr[i17 + 1] = (byte) (s11 >> 8);
        }
        short[] sArr = this.f96751b;
        m103842C(sArr, 0, sArr, i12, i13);
        this.f96767r = i13;
        return i12 * 2 * this.f96762m;
    }

    /* renamed from: J */
    public final int m103848J(float[] fArr, int i11) {
        int i12;
        int i13;
        int i14 = this.f96767r;
        if (i14 == 0) {
            return 0;
        }
        if (i14 > i11) {
            i12 = i11;
            i13 = i14 - i11;
        } else {
            i12 = i14;
            i13 = 0;
        }
        for (int i15 = 0; i15 < this.f96762m * i12; i15++) {
            fArr[i15] = this.f96751b[i15] / 32767.0f;
        }
        short[] sArr = this.f96751b;
        m103842C(sArr, 0, sArr, i12, i13);
        this.f96767r = i13;
        return i12;
    }

    /* renamed from: K */
    public int m103849K(short[] sArr, int i11) {
        int i12;
        int i13 = this.f96767r;
        int i14 = 0;
        if (i13 == 0) {
            return 0;
        }
        if (i13 > i11) {
            i14 = i13 - i11;
            i12 = i11;
        } else {
            i12 = i13;
        }
        int i15 = i12;
        m103842C(sArr, 0, this.f96751b, 0, i15);
        short[] sArr2 = this.f96751b;
        m103842C(sArr2, 0, sArr2, i15, i14);
        this.f96767r = i14;
        return i15;
    }

    /* renamed from: L */
    public final int m103850L(byte[] bArr, int i11) {
        int i12;
        int i13;
        int i14 = this.f96767r;
        if (i14 == 0) {
            return 0;
        }
        if (i14 > i11) {
            i12 = i11;
            i13 = i14 - i11;
        } else {
            i12 = i14;
            i13 = 0;
        }
        for (int i15 = 0; i15 < this.f96762m * i12; i15++) {
            bArr[i15] = (byte) ((this.f96751b[i15] >> 8) + 128);
        }
        short[] sArr = this.f96751b;
        m103842C(sArr, 0, sArr, i12, i13);
        this.f96767r = i13;
        return i12;
    }

    /* renamed from: M */
    public final void m103851M(int i11) {
        int i12 = this.f96766q - i11;
        short[] sArr = this.f96750a;
        m103842C(sArr, 0, sArr, i11, i12);
        this.f96766q = i12;
    }

    /* renamed from: N */
    public final void m103852N(int i11) {
        if (i11 == 0) {
            return;
        }
        short[] sArr = this.f96752c;
        m103842C(sArr, 0, sArr, i11, this.f96768s - i11);
        this.f96768s -= i11;
    }

    /* renamed from: O */
    public final short[] m103853O(short[] sArr, int i11) {
        int length = i11 * this.f96762m;
        short[] sArr2 = new short[length];
        if (sArr.length <= length) {
            length = sArr.length;
        }
        System.arraycopy(sArr, 0, sArr2, 0, length);
        return sArr2;
    }

    /* renamed from: P */
    public int m103854P() {
        return this.f96767r;
    }

    /* renamed from: Q */
    public final void m103855Q(short[] sArr, int i11, int i12, float f11) {
        int i13 = (int) (f11 * 4096.0f);
        int i14 = this.f96762m;
        int i15 = i11 * i14;
        int i16 = (i12 * i14) + i15;
        while (i15 < i16) {
            int i17 = (sArr[i15] * i13) >> 12;
            if (i17 > 32767) {
                i17 = 32767;
            } else if (i17 < -32767) {
                i17 = -32767;
            }
            sArr[i15] = (short) i17;
            i15++;
        }
    }

    /* renamed from: R */
    public void m103856R(boolean z11) {
        this.f96760k = z11;
    }

    /* renamed from: S */
    public void m103857S(float f11) {
        this.f96756g = f11;
    }

    /* renamed from: T */
    public void m103858T(int i11) {
        this.f96761l = i11;
    }

    /* renamed from: U */
    public void m103859U(float f11) {
        this.f96757h = f11;
        this.f96758i = 0;
        this.f96759j = 0;
    }

    /* renamed from: V */
    public void m103860V(float f11) {
        this.f96754e = f11;
    }

    /* renamed from: W */
    public void m103861W(float f11) {
        this.f96755f = f11;
    }

    /* renamed from: X */
    public final int m103862X(short[] sArr, int i11, float f11, int i12) {
        int i13;
        if (f11 >= 2.0f) {
            i13 = (int) (i12 / (f11 - 1.0f));
        } else {
            this.f96772w = (int) ((i12 * (2.0f - f11)) / (f11 - 1.0f));
            i13 = i12;
        }
        m103880n(i13);
        m103838E(i13, this.f96762m, this.f96751b, this.f96767r, sArr, i11, sArr, i11 + i12);
        this.f96767r += i13;
        return i13;
    }

    /* renamed from: Y */
    public final int m103863Y(short[] sArr, int i11, float f11, float f12, float f13, float f14, boolean z11, int i12, int i13) {
        C25392n c25392n = new C25392n(i12, i13);
        c25392n.m103860V(f11);
        c25392n.m103857S(f12);
        c25392n.m103859U(f13);
        c25392n.m103861W(f14);
        c25392n.m103856R(z11);
        c25392n.m103868b0(sArr, i11);
        c25392n.m103883q();
        int iM103854P = c25392n.m103854P();
        c25392n.m103849K(sArr, iM103854P);
        return iM103854P;
    }

    /* renamed from: a */
    public final void m103865a(byte[] bArr, int i11) {
        int i12 = i11 / (this.f96762m * 2);
        m103879m(i12);
        int i13 = this.f96766q * this.f96762m;
        int i14 = 0;
        while (true) {
            int i15 = i14 + 1;
            if (i15 >= i11) {
                this.f96766q += i12;
                return;
            }
            this.f96750a[i13] = (short) ((bArr[i15] << 8) | (bArr[i14] & 255));
            i14 += 2;
            i13++;
        }
    }

    /* renamed from: b */
    public final void m103867b(float[] fArr, int i11) {
        if (i11 == 0) {
            return;
        }
        m103879m(i11);
        int i12 = this.f96766q * this.f96762m;
        int i13 = 0;
        while (i13 < this.f96762m * i11) {
            this.f96750a[i12] = (short) (fArr[i13] * 32767.0f);
            i13++;
            i12++;
        }
        this.f96766q += i11;
    }

    /* renamed from: c */
    public final void m103869c(short[] sArr, int i11) {
        if (i11 == 0) {
            return;
        }
        m103879m(i11);
        m103842C(this.f96750a, this.f96766q, sArr, 0, i11);
        this.f96766q += i11;
    }

    /* renamed from: e */
    public final void m103872e(int i11) {
        int i12;
        int i13;
        C25392n c25392n;
        if (this.f96767r == i11) {
            return;
        }
        m103843D(i11);
        int i14 = 0;
        while (this.f96768s - i14 >= this.f96771v) {
            int iM103881o = m103881o(this.f96752c, i14, false);
            int i15 = (int) (iM103881o / this.f96756g);
            m103880n(i15);
            if (this.f96756g >= 1.0f) {
                int i16 = this.f96762m;
                short[] sArr = this.f96751b;
                int i17 = this.f96767r;
                short[] sArr2 = this.f96752c;
                m103838E(i15, i16, sArr, i17, sArr2, i14, sArr2, (i14 + iM103881o) - i15);
                i12 = i15;
                c25392n = this;
                i13 = iM103881o;
            } else {
                i12 = i15;
                Log.d("audio r", "adjustPitch: ");
                int i18 = this.f96762m;
                short[] sArr3 = this.f96751b;
                int i19 = i14;
                int i21 = this.f96767r;
                short[] sArr4 = this.f96752c;
                i13 = iM103881o;
                c25392n = this;
                c25392n.m103844F(i13, i18, i12 - iM103881o, sArr3, i21, sArr4, i19, sArr4, i19);
                i14 = i19;
            }
            c25392n.f96767r += i12;
            i14 += i13;
        }
        m103852N(i14);
    }

    /* renamed from: f */
    public final void m103873f(float f11, int i11) {
        int i12;
        int i13;
        if (this.f96767r == i11) {
            return;
        }
        int i14 = this.f96773x;
        int i15 = (int) (i14 / f11);
        while (true) {
            if (i15 <= 16384 && i14 <= 16384) {
                break;
            }
            i15 >>= 1;
            i14 >>= 1;
        }
        m103843D(i11);
        int i16 = 0;
        while (true) {
            int i17 = this.f96768s;
            if (i16 >= i17 - 1) {
                m103852N(i17 - 1);
                return;
            }
            while (true) {
                i12 = this.f96758i;
                int i18 = (i12 + 1) * i15;
                i13 = this.f96759j;
                if (i18 <= i13 * i14) {
                    break;
                }
                m103880n(1);
                int i19 = 0;
                while (true) {
                    int i21 = this.f96762m;
                    if (i19 < i21) {
                        this.f96751b[(this.f96767r * i21) + i19] = m103841B(this.f96752c, (i21 * i16) + i19, i14, i15);
                        i19++;
                    }
                }
                this.f96759j++;
                this.f96767r++;
            }
            int i22 = i12 + 1;
            this.f96758i = i22;
            if (i22 == i14) {
                this.f96758i = 0;
                if (i13 != i15) {
                    System.out.printf("Assertion failed: newRatePosition != newSampleRate\n", new Object[0]);
                }
                this.f96759j = 0;
            }
            i16++;
        }
    }

    /* renamed from: g */
    public final void m103874g(int i11, int i12) {
        this.f96773x = i11;
        this.f96762m = i12;
        this.f96769t = i11 / 400;
        int i13 = i11 / 65;
        this.f96770u = i13;
        int i14 = i13 * 2;
        this.f96771v = i14;
        this.f96763n = i14;
        this.f96750a = new short[i14 * i12];
        this.f96765p = i14;
        this.f96751b = new short[i14 * i12];
        this.f96764o = i14;
        this.f96752c = new short[i12 * i14];
        this.f96753d = new short[i14];
        this.f96758i = 0;
        this.f96759j = 0;
        this.f96774y = 0;
    }

    /* renamed from: i */
    public final void m103875i(float f11) {
        int iM103862X;
        int i11 = this.f96766q;
        if (i11 < this.f96771v) {
            return;
        }
        int i12 = 0;
        do {
            if (this.f96772w > 0) {
                iM103862X = m103876j(i12);
            } else {
                int iM103881o = m103881o(this.f96750a, i12, true);
                iM103862X = ((double) f11) > 1.0d ? iM103881o + m103862X(this.f96750a, i12, f11, iM103881o) : m103840A(this.f96750a, i12, f11, iM103881o);
            }
            i12 += iM103862X;
        } while (this.f96771v + i12 <= i11);
        m103851M(i12);
    }

    /* renamed from: j */
    public final int m103876j(int i11) {
        int iMin = Math.min(this.f96771v, this.f96772w);
        m103877k(this.f96750a, i11, iMin);
        this.f96772w -= iMin;
        return iMin;
    }

    /* renamed from: l */
    public final void m103878l(short[] sArr, int i11, int i12) {
        int i13 = this.f96771v / i12;
        int i14 = this.f96762m;
        int i15 = i12 * i14;
        int i16 = i11 * i14;
        for (int i17 = 0; i17 < i13; i17++) {
            int i18 = 0;
            for (int i19 = 0; i19 < i15; i19++) {
                i18 += sArr[(i17 * i15) + i16 + i19];
            }
            this.f96753d[i17] = (short) (i18 / i15);
        }
    }

    /* renamed from: m */
    public final void m103879m(int i11) {
        int i12 = this.f96766q + i11;
        int i13 = this.f96763n;
        if (i12 > i13) {
            int i14 = i13 + (i13 >> 1) + i11;
            this.f96763n = i14;
            this.f96750a = m103853O(this.f96750a, i14);
        }
    }

    /* renamed from: n */
    public final void m103880n(int i11) {
        int i12 = this.f96767r + i11;
        int i13 = this.f96765p;
        if (i12 > i13) {
            int i14 = i13 + (i13 >> 1) + i11;
            this.f96765p = i14;
            this.f96751b = m103853O(this.f96751b, i14);
        }
    }

    /* renamed from: o */
    public final int m103881o(short[] sArr, int i11, boolean z11) {
        int iM103882p;
        int i12 = this.f96773x;
        int i13 = (i12 <= 4000 || this.f96761l != 0) ? 1 : i12 / 4000;
        if (this.f96762m == 1 && i13 == 1) {
            iM103882p = m103882p(sArr, i11, this.f96769t, this.f96770u);
        } else {
            m103878l(sArr, i11, i13);
            int iM103882p2 = m103882p(this.f96753d, 0, this.f96769t / i13, this.f96770u / i13);
            if (i13 != 1) {
                int i14 = iM103882p2 * i13;
                int i15 = i13 << 2;
                int i16 = i14 - i15;
                int i17 = i14 + i15;
                int i18 = this.f96769t;
                if (i16 < i18) {
                    i16 = i18;
                }
                int i19 = this.f96770u;
                if (i17 > i19) {
                    i17 = i19;
                }
                if (this.f96762m == 1) {
                    iM103882p = m103882p(sArr, i11, i16, i17);
                } else {
                    m103878l(sArr, i11, 1);
                    iM103882p = m103882p(this.f96753d, 0, i16, i17);
                }
            } else {
                iM103882p = iM103882p2;
            }
        }
        int i21 = m103845G(this.f96748A, this.f96749B, z11) ? this.f96774y : iM103882p;
        this.f96775z = this.f96748A;
        this.f96774y = iM103882p;
        return i21;
    }

    /* renamed from: p */
    public final int m103882p(short[] sArr, int i11, int i12, int i13) {
        int i14 = i11 * this.f96762m;
        int i15 = 255;
        int i16 = 1;
        int i17 = 0;
        int i18 = 0;
        while (i12 <= i13) {
            int i19 = 0;
            for (int i21 = 0; i21 < i12; i21++) {
                short s11 = sArr[i14 + i21];
                short s12 = sArr[i14 + i12 + i21];
                i19 += s11 >= s12 ? s11 - s12 : s12 - s11;
            }
            if (i19 * i17 < i16 * i12) {
                i17 = i12;
                i16 = i19;
            }
            if (i19 * i15 > i18 * i12) {
                i15 = i12;
                i18 = i19;
            }
            i12++;
        }
        this.f96748A = i16 / i17;
        this.f96749B = i18 / i15;
        return i17;
    }

    /* renamed from: q */
    public void m103883q() {
        int i11;
        int i12 = this.f96766q;
        float f11 = this.f96754e;
        float f12 = this.f96756g;
        int i13 = this.f96767r + ((int) ((((i12 / (f11 / f12)) + this.f96768s) / (this.f96757h * f12)) + 0.5f));
        m103879m((this.f96771v * 2) + i12);
        int i14 = 0;
        while (true) {
            i11 = this.f96771v;
            int i15 = this.f96762m;
            if (i14 >= i11 * 2 * i15) {
                break;
            }
            this.f96750a[(i15 * i12) + i14] = 0;
            i14++;
        }
        this.f96766q += i11 * 2;
        m103868b0(null, 0);
        if (this.f96767r > i13) {
            this.f96767r = i13;
        }
        this.f96766q = 0;
        this.f96772w = 0;
        this.f96768s = 0;
    }

    /* renamed from: r */
    public boolean m103884r() {
        return this.f96760k;
    }

    /* renamed from: s */
    public int m103885s() {
        return this.f96762m;
    }

    /* renamed from: t */
    public float m103886t() {
        return this.f96756g;
    }

    /* renamed from: u */
    public int m103887u() {
        return this.f96761l;
    }

    /* renamed from: v */
    public float m103888v() {
        return this.f96757h;
    }

    /* renamed from: w */
    public int m103889w() {
        return this.f96773x;
    }

    /* renamed from: x */
    public final int m103890x(int i11) {
        return i11 >= 0 ? 1 : -1;
    }

    /* renamed from: y */
    public float m103891y() {
        return this.f96754e;
    }

    /* renamed from: z */
    public float m103892z() {
        return this.f96755f;
    }

    public C25392n(int i11, int i12) {
        m103874g(i11, i12);
        this.f96754e = 1.0f;
        this.f96756g = 1.0f;
        this.f96755f = 1.0f;
        this.f96757h = 1.0f;
        this.f96758i = 0;
        this.f96759j = 0;
        this.f96760k = false;
        this.f96761l = 0;
    }

    /* renamed from: Z */
    public final void m103864Z(byte[] bArr, int i11) {
        m103865a(bArr, i11);
        m103846H();
    }

    /* renamed from: a0 */
    public void m103866a0(float[] fArr, int i11) {
        m103867b(fArr, i11);
        m103846H();
    }

    /* renamed from: b0 */
    public void m103868b0(short[] sArr, int i11) {
        m103869c(sArr, i11);
        m103846H();
    }

    /* renamed from: c0 */
    public final void m103870c0(byte[] bArr, int i11) {
        m103871d(bArr, i11);
        m103846H();
    }

    /* renamed from: d */
    public final void m103871d(byte[] bArr, int i11) {
        m103879m(i11);
        int i12 = this.f96766q * this.f96762m;
        int i13 = 0;
        while (i13 < this.f96762m * i11) {
            this.f96750a[i12] = (short) (((short) ((bArr[i13] & 255) - 128)) << 8);
            i13++;
            i12++;
        }
        this.f96766q += i11;
    }

    /* renamed from: k */
    public final void m103877k(short[] sArr, int i11, int i12) {
        m103880n(i12);
        m103842C(this.f96751b, this.f96767r, sArr, i11, i12);
        this.f96767r += i12;
    }
}
