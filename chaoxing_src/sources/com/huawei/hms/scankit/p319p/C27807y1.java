package com.huawei.hms.scankit.p319p;

import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.y1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27807y1 {

    /* renamed from: a */
    private final CharSequence f104929a;

    /* renamed from: b */
    private final int f104930b;

    /* renamed from: c */
    private final int f104931c;

    /* renamed from: d */
    private final byte[] f104932d;

    /* renamed from: b */
    private boolean m112392b(int i11, int i12) {
        return this.f104932d[(i12 * this.f104931c) + i11] >= 0;
    }

    /* renamed from: a */
    public final boolean m112396a(int i11, int i12) {
        return this.f104932d[(i12 * this.f104931c) + i11] == 1;
    }

    /* renamed from: a */
    private void m112390a(int i11, int i12, boolean z11) {
        this.f104932d[(i12 * this.f104931c) + i11] = z11 ? (byte) 1 : (byte) 0;
    }

    /* renamed from: b */
    private void m112391b(int i11) {
        m112389a(this.f104930b - 3, 0, i11, 1);
        m112389a(this.f104930b - 2, 0, i11, 2);
        m112389a(this.f104930b - 1, 0, i11, 3);
        m112389a(0, this.f104931c - 4, i11, 4);
        m112389a(0, this.f104931c - 3, i11, 5);
        m112389a(0, this.f104931c - 2, i11, 6);
        m112389a(0, this.f104931c - 1, i11, 7);
        m112389a(1, this.f104931c - 1, i11, 8);
    }

    /* renamed from: c */
    private void m112393c(int i11) {
        m112389a(this.f104930b - 3, 0, i11, 1);
        m112389a(this.f104930b - 2, 0, i11, 2);
        m112389a(this.f104930b - 1, 0, i11, 3);
        m112389a(0, this.f104931c - 2, i11, 4);
        m112389a(0, this.f104931c - 1, i11, 5);
        m112389a(1, this.f104931c - 1, i11, 6);
        m112389a(2, this.f104931c - 1, i11, 7);
        m112389a(3, this.f104931c - 1, i11, 8);
    }

    /* renamed from: d */
    private void m112394d(int i11) {
        m112389a(this.f104930b - 1, 0, i11, 1);
        m112389a(this.f104930b - 1, this.f104931c - 1, i11, 2);
        m112389a(0, this.f104931c - 3, i11, 3);
        m112389a(0, this.f104931c - 2, i11, 4);
        m112389a(0, this.f104931c - 1, i11, 5);
        m112389a(1, this.f104931c - 3, i11, 6);
        m112389a(1, this.f104931c - 2, i11, 7);
        m112389a(1, this.f104931c - 1, i11, 8);
    }

    public C27807y1(CharSequence charSequence, int i11, int i12) {
        this.f104929a = charSequence;
        this.f104931c = i11;
        this.f104930b = i12;
        byte[] bArr = new byte[i11 * i12];
        this.f104932d = bArr;
        Arrays.fill(bArr, (byte) -1);
    }

    /* renamed from: a */
    public final void m112395a() {
        int i11;
        int i12;
        int i13 = 0;
        int i14 = 0;
        int i15 = 4;
        while (true) {
            if (i15 == this.f104930b && i13 == 0) {
                m112387a(i14);
                i14++;
            }
            if (i15 == this.f104930b - 2 && i13 == 0 && this.f104931c % 4 != 0) {
                m112391b(i14);
                i14++;
            }
            if (i15 == this.f104930b - 2 && i13 == 0 && this.f104931c % 8 == 4) {
                m112393c(i14);
                i14++;
            }
            if (i15 == this.f104930b + 4 && i13 == 2 && this.f104931c % 8 == 0) {
                m112394d(i14);
                i14++;
            }
            while (true) {
                if (i15 < this.f104930b && i13 >= 0 && !m112392b(i13, i15)) {
                    m112388a(i15, i13, i14);
                    i14++;
                }
                int i16 = i15 - 2;
                int i17 = i13 + 2;
                if (i16 < 0 || i17 >= this.f104931c) {
                    break;
                }
                i15 = i16;
                i13 = i17;
            }
            int i18 = i15 - 1;
            int i19 = i13 + 5;
            while (true) {
                if (i18 >= 0 && i19 < this.f104931c && !m112392b(i19, i18)) {
                    m112388a(i18, i19, i14);
                    i14++;
                }
                int i21 = i18 + 2;
                int i22 = i19 - 2;
                i11 = this.f104930b;
                if (i21 >= i11 || i22 < 0) {
                    break;
                }
                i18 = i21;
                i19 = i22;
            }
            i15 = i18 + 5;
            i13 = i19 - 1;
            if (i15 >= i11 && i13 >= (i12 = this.f104931c)) {
                break;
            }
        }
        if (m112392b(i12 - 1, i11 - 1)) {
            return;
        }
        m112390a(this.f104931c - 1, this.f104930b - 1, true);
        m112390a(this.f104931c - 2, this.f104930b - 2, true);
    }

    /* renamed from: a */
    private void m112389a(int i11, int i12, int i13, int i14) {
        if (i11 < 0) {
            int i15 = this.f104930b;
            i11 += i15;
            i12 += 4 - ((i15 + 4) % 8);
        }
        if (i12 < 0) {
            int i16 = this.f104931c;
            i12 += i16;
            i11 += 4 - ((i16 + 4) % 8);
        }
        m112390a(i12, i11, (this.f104929a.charAt(i13) & (1 << (8 - i14))) != 0);
    }

    /* renamed from: a */
    private void m112388a(int i11, int i12, int i13) {
        int i14 = i11 - 2;
        int i15 = i12 - 2;
        m112389a(i14, i15, i13, 1);
        int i16 = i12 - 1;
        m112389a(i14, i16, i13, 2);
        int i17 = i11 - 1;
        m112389a(i17, i15, i13, 3);
        m112389a(i17, i16, i13, 4);
        m112389a(i17, i12, i13, 5);
        m112389a(i11, i15, i13, 6);
        m112389a(i11, i16, i13, 7);
        m112389a(i11, i12, i13, 8);
    }

    /* renamed from: a */
    private void m112387a(int i11) {
        m112389a(this.f104930b - 1, 0, i11, 1);
        m112389a(this.f104930b - 1, 1, i11, 2);
        m112389a(this.f104930b - 1, 2, i11, 3);
        m112389a(0, this.f104931c - 2, i11, 4);
        m112389a(0, this.f104931c - 1, i11, 5);
        m112389a(1, this.f104931c - 1, i11, 6);
        m112389a(2, this.f104931c - 1, i11, 7);
        m112389a(3, this.f104931c - 1, i11, 8);
    }
}
