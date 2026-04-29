package com.google.zxing.datamatrix.encoder;

import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.datamatrix.encoder.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26969e {

    /* renamed from: a */
    public final CharSequence f101554a;

    /* renamed from: b */
    public final int f101555b;

    /* renamed from: c */
    public final int f101556c;

    /* renamed from: d */
    public final byte[] f101557d;

    /* renamed from: k */
    public final void m108530k() {
        int i11;
        int i12;
        int i13 = 0;
        int i14 = 0;
        int i15 = 4;
        while (true) {
            if (i15 == this.f101555b && i13 == 0) {
                m108520a(i14);
                i14++;
            }
            if (i15 == this.f101555b - 2 && i13 == 0 && this.f101556c % 4 != 0) {
                m108521b(i14);
                i14++;
            }
            if (i15 == this.f101555b - 2 && i13 == 0 && this.f101556c % 8 == 4) {
                m108522c(i14);
                i14++;
            }
            if (i15 == this.f101555b + 4 && i13 == 2 && this.f101556c % 8 == 0) {
                m108523d(i14);
                i14++;
            }
            while (true) {
                if (i15 < this.f101555b && i13 >= 0 && m108529j(i13, i15)) {
                    m108532m(i15, i13, i14);
                    i14++;
                }
                int i16 = i15 - 2;
                int i17 = i13 + 2;
                if (i16 < 0 || i17 >= this.f101556c) {
                    break;
                }
                i15 = i16;
                i13 = i17;
            }
            int i18 = i15 - 1;
            int i19 = i13 + 5;
            while (true) {
                if (i18 >= 0 && i19 < this.f101556c && m108529j(i19, i18)) {
                    m108532m(i18, i19, i14);
                    i14++;
                }
                int i21 = i18 + 2;
                int i22 = i19 - 2;
                i11 = this.f101555b;
                if (i21 >= i11 || i22 < 0) {
                    break;
                }
                i18 = i21;
                i19 = i22;
            }
            i15 = i18 + 5;
            i13 = i19 - 1;
            if (i15 >= i11 && i13 >= (i12 = this.f101556c)) {
                break;
            }
        }
        if (m108529j(i12 - 1, i11 - 1)) {
            m108531l(this.f101556c - 1, this.f101555b - 1, true);
            m108531l(this.f101556c - 2, this.f101555b - 2, true);
        }
    }

    /* renamed from: a */
    public final void m108520a(int i11) {
        m108528i(this.f101555b - 1, 0, i11, 1);
        m108528i(this.f101555b - 1, 1, i11, 2);
        m108528i(this.f101555b - 1, 2, i11, 3);
        m108528i(0, this.f101556c - 2, i11, 4);
        m108528i(0, this.f101556c - 1, i11, 5);
        m108528i(1, this.f101556c - 1, i11, 6);
        m108528i(2, this.f101556c - 1, i11, 7);
        m108528i(3, this.f101556c - 1, i11, 8);
    }

    /* renamed from: b */
    public final void m108521b(int i11) {
        m108528i(this.f101555b - 3, 0, i11, 1);
        m108528i(this.f101555b - 2, 0, i11, 2);
        m108528i(this.f101555b - 1, 0, i11, 3);
        m108528i(0, this.f101556c - 4, i11, 4);
        m108528i(0, this.f101556c - 3, i11, 5);
        m108528i(0, this.f101556c - 2, i11, 6);
        m108528i(0, this.f101556c - 1, i11, 7);
        m108528i(1, this.f101556c - 1, i11, 8);
    }

    /* renamed from: c */
    public final void m108522c(int i11) {
        m108528i(this.f101555b - 3, 0, i11, 1);
        m108528i(this.f101555b - 2, 0, i11, 2);
        m108528i(this.f101555b - 1, 0, i11, 3);
        m108528i(0, this.f101556c - 2, i11, 4);
        m108528i(0, this.f101556c - 1, i11, 5);
        m108528i(1, this.f101556c - 1, i11, 6);
        m108528i(2, this.f101556c - 1, i11, 7);
        m108528i(3, this.f101556c - 1, i11, 8);
    }

    /* renamed from: d */
    public final void m108523d(int i11) {
        m108528i(this.f101555b - 1, 0, i11, 1);
        m108528i(this.f101555b - 1, this.f101556c - 1, i11, 2);
        m108528i(0, this.f101556c - 3, i11, 3);
        m108528i(0, this.f101556c - 2, i11, 4);
        m108528i(0, this.f101556c - 1, i11, 5);
        m108528i(1, this.f101556c - 3, i11, 6);
        m108528i(1, this.f101556c - 2, i11, 7);
        m108528i(1, this.f101556c - 1, i11, 8);
    }

    /* renamed from: e */
    public final boolean m108524e(int i11, int i12) {
        return this.f101557d[(i12 * this.f101556c) + i11] == 1;
    }

    /* renamed from: f */
    public final byte[] m108525f() {
        return this.f101557d;
    }

    /* renamed from: g */
    public final int m108526g() {
        return this.f101556c;
    }

    /* renamed from: h */
    public final int m108527h() {
        return this.f101555b;
    }

    /* renamed from: i */
    public final void m108528i(int i11, int i12, int i13, int i14) {
        if (i11 < 0) {
            int i15 = this.f101555b;
            i11 += i15;
            i12 += 4 - ((i15 + 4) % 8);
        }
        if (i12 < 0) {
            int i16 = this.f101556c;
            i12 += i16;
            i11 += 4 - ((i16 + 4) % 8);
        }
        m108531l(i12, i11, (this.f101554a.charAt(i13) & (1 << (8 - i14))) != 0);
    }

    /* renamed from: j */
    public final boolean m108529j(int i11, int i12) {
        return this.f101557d[(i12 * this.f101556c) + i11] < 0;
    }

    /* renamed from: l */
    public final void m108531l(int i11, int i12, boolean z11) {
        this.f101557d[(i12 * this.f101556c) + i11] = z11 ? (byte) 1 : (byte) 0;
    }

    /* renamed from: m */
    public final void m108532m(int i11, int i12, int i13) {
        int i14 = i11 - 2;
        int i15 = i12 - 2;
        m108528i(i14, i15, i13, 1);
        int i16 = i12 - 1;
        m108528i(i14, i16, i13, 2);
        int i17 = i11 - 1;
        m108528i(i17, i15, i13, 3);
        m108528i(i17, i16, i13, 4);
        m108528i(i17, i12, i13, 5);
        m108528i(i11, i15, i13, 6);
        m108528i(i11, i16, i13, 7);
        m108528i(i11, i12, i13, 8);
    }

    public C26969e(CharSequence charSequence, int i11, int i12) {
        this.f101554a = charSequence;
        this.f101556c = i11;
        this.f101555b = i12;
        byte[] bArr = new byte[i11 * i12];
        this.f101557d = bArr;
        Arrays.fill(bArr, (byte) -1);
    }
}
