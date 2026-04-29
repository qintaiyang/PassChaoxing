package com.google.zxing.qrcode.detector;

import com.google.zxing.InterfaceC26986m;
import com.google.zxing.NotFoundException;
import java.util.ArrayList;
import java.util.List;
import p637hx.C33702b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.qrcode.detector.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27064b {

    /* renamed from: a */
    public final C33702b f101906a;

    /* renamed from: c */
    public final int f101908c;

    /* renamed from: d */
    public final int f101909d;

    /* renamed from: e */
    public final int f101910e;

    /* renamed from: f */
    public final int f101911f;

    /* renamed from: g */
    public final float f101912g;

    /* renamed from: i */
    public final InterfaceC26986m f101914i;

    /* renamed from: b */
    public final List<C27063a> f101907b = new ArrayList(5);

    /* renamed from: h */
    public final int[] f101913h = new int[3];

    /* renamed from: a */
    public static float m108929a(int[] iArr, int i11) {
        return (i11 - iArr[2]) - (iArr[1] / 2.0f);
    }

    /* renamed from: e */
    public final C27063a m108933e(int[] iArr, int i11, int i12) {
        int i13 = iArr[0] + iArr[1] + iArr[2];
        float fM108929a = m108929a(iArr, i12);
        float fM108930b = m108930b(i11, (int) fM108929a, iArr[1] * 2, i13);
        if (Float.isNaN(fM108930b)) {
            return null;
        }
        float f11 = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        for (C27063a c27063a : this.f101907b) {
            if (c27063a.m108927f(f11, fM108930b, fM108929a)) {
                return c27063a.m108928g(fM108930b, fM108929a, f11);
            }
        }
        C27063a c27063a2 = new C27063a(fM108929a, fM108930b, f11);
        this.f101907b.add(c27063a2);
        InterfaceC26986m interfaceC26986m = this.f101914i;
        if (interfaceC26986m == null) {
            return null;
        }
        interfaceC26986m.m108622a(c27063a2);
        return null;
    }

    /* renamed from: b */
    public final float m108930b(int i11, int i12, int i13, int i14) {
        C33702b c33702b = this.f101906a;
        int iM136470k = c33702b.m136470k();
        int[] iArr = this.f101913h;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        int i15 = i11;
        while (i15 >= 0 && c33702b.m136467f(i12, i15)) {
            int i16 = iArr[1];
            if (i16 > i13) {
                break;
            }
            iArr[1] = i16 + 1;
            i15--;
        }
        if (i15 >= 0 && iArr[1] <= i13) {
            while (i15 >= 0 && !c33702b.m136467f(i12, i15)) {
                int i17 = iArr[0];
                if (i17 > i13) {
                    break;
                }
                iArr[0] = i17 + 1;
                i15--;
            }
            if (iArr[0] > i13) {
                return Float.NaN;
            }
            int i18 = i11 + 1;
            while (i18 < iM136470k && c33702b.m136467f(i12, i18)) {
                int i19 = iArr[1];
                if (i19 > i13) {
                    break;
                }
                iArr[1] = i19 + 1;
                i18++;
            }
            if (i18 != iM136470k && iArr[1] <= i13) {
                while (i18 < iM136470k && !c33702b.m136467f(i12, i18)) {
                    int i21 = iArr[2];
                    if (i21 > i13) {
                        break;
                    }
                    iArr[2] = i21 + 1;
                    i18++;
                }
                int i22 = iArr[2];
                if (i22 <= i13 && Math.abs(((iArr[0] + iArr[1]) + i22) - i14) * 5 < i14 * 2 && m108932d(iArr)) {
                    return m108929a(iArr, i18);
                }
            }
        }
        return Float.NaN;
    }

    /* renamed from: c */
    public C27063a m108931c() throws NotFoundException {
        C27063a c27063aM108933e;
        C27063a c27063aM108933e2;
        int i11 = this.f101908c;
        int i12 = this.f101911f;
        int i13 = this.f101910e + i11;
        int i14 = this.f101909d + (i12 / 2);
        int[] iArr = new int[3];
        for (int i15 = 0; i15 < i12; i15++) {
            int i16 = ((i15 & 1) == 0 ? (i15 + 1) / 2 : -((i15 + 1) / 2)) + i14;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i17 = i11;
            while (i17 < i13 && !this.f101906a.m136467f(i17, i16)) {
                i17++;
            }
            int i18 = 0;
            while (i17 < i13) {
                if (!this.f101906a.m136467f(i17, i16)) {
                    if (i18 == 1) {
                        i18++;
                    }
                    iArr[i18] = iArr[i18] + 1;
                } else if (i18 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i18 != 2) {
                    i18++;
                    iArr[i18] = iArr[i18] + 1;
                } else {
                    if (m108932d(iArr) && (c27063aM108933e2 = m108933e(iArr, i16, i17)) != null) {
                        return c27063aM108933e2;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i18 = 1;
                }
                i17++;
            }
            if (m108932d(iArr) && (c27063aM108933e = m108933e(iArr, i16, i13)) != null) {
                return c27063aM108933e;
            }
        }
        if (this.f101907b.isEmpty()) {
            throw NotFoundException.getNotFoundInstance();
        }
        return this.f101907b.get(0);
    }

    /* renamed from: d */
    public final boolean m108932d(int[] iArr) {
        float f11 = this.f101912g;
        float f12 = f11 / 2.0f;
        for (int i11 = 0; i11 < 3; i11++) {
            if (Math.abs(f11 - iArr[i11]) >= f12) {
                return false;
            }
        }
        return true;
    }

    public C27064b(C33702b c33702b, int i11, int i12, int i13, int i14, float f11, InterfaceC26986m interfaceC26986m) {
        this.f101906a = c33702b;
        this.f101908c = i11;
        this.f101909d = i12;
        this.f101910e = i13;
        this.f101911f = i14;
        this.f101912g = f11;
        this.f101914i = interfaceC26986m;
    }
}
