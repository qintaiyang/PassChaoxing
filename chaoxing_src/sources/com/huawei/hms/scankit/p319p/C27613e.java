package com.huawei.hms.scankit.p319p;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27613e {

    /* renamed from: a */
    private final C27751s f104073a;

    /* renamed from: c */
    private final int f104075c;

    /* renamed from: d */
    private final int f104076d;

    /* renamed from: e */
    private final int f104077e;

    /* renamed from: f */
    private final int f104078f;

    /* renamed from: g */
    private final float f104079g;

    /* renamed from: i */
    private final InterfaceC27785v6 f104081i;

    /* renamed from: b */
    private final List<C27603d> f104074b = new ArrayList(5);

    /* renamed from: h */
    private final int[] f104080h = new int[3];

    /* renamed from: a */
    public C27603d m111261a() throws C27573a {
        C27603d c27603dM111259a;
        int i11 = this.f104075c;
        int i12 = this.f104078f;
        int i13 = this.f104077e + i11;
        int i14 = this.f104076d + (i12 / 2);
        for (int i15 = 0; i15 < i12; i15++) {
            int i16 = ((i15 & 1) == 0 ? (i15 + 1) / 2 : -((i15 + 1) / 2)) + i14;
            int[] iArr = {0, 0, 0};
            int i17 = i11;
            while (i17 < i13 && !this.f104073a.m111980b(i17, i16)) {
                i17++;
            }
            C27603d c27603dM111258a = m111258a(i16, i17, i13, iArr);
            if (c27603dM111258a != null) {
                return c27603dM111258a;
            }
            if (m111260a(iArr) && (c27603dM111259a = m111259a(iArr, i16, i13)) != null) {
                return c27603dM111259a;
            }
        }
        if (this.f104074b.isEmpty()) {
            throw C27573a.m110993a();
        }
        return this.f104074b.get(0);
    }

    public C27613e(C27751s c27751s, int i11, int i12, int i13, int i14, float f11, InterfaceC27785v6 interfaceC27785v6) {
        this.f104073a = c27751s;
        this.f104075c = i11;
        this.f104076d = i12;
        this.f104077e = i13;
        this.f104078f = i14;
        this.f104079g = f11;
        this.f104081i = interfaceC27785v6;
    }

    /* renamed from: a */
    private C27603d m111258a(int i11, int i12, int i13, int[] iArr) {
        C27603d c27603dM111259a;
        int i14 = 0;
        while (i12 < i13) {
            if (!this.f104073a.m111980b(i12, i11)) {
                if (i14 == 1) {
                    i14++;
                }
                iArr[i14] = iArr[i14] + 1;
            } else if (i14 == 1) {
                iArr[1] = iArr[1] + 1;
            } else if (i14 == 2) {
                if (m111260a(iArr) && (c27603dM111259a = m111259a(iArr, i11, i12)) != null) {
                    return c27603dM111259a;
                }
                iArr[0] = iArr[2];
                iArr[1] = 1;
                iArr[2] = 0;
                i14 = 1;
            } else {
                i14++;
                iArr[i14] = iArr[i14] + 1;
            }
            i12++;
        }
        return null;
    }

    /* renamed from: a */
    private static float m111257a(int[] iArr, int i11) {
        return (i11 - iArr[2]) - (iArr[1] / 2.0f);
    }

    /* renamed from: a */
    private boolean m111260a(int[] iArr) {
        float f11 = this.f104079g;
        float f12 = (3.0f * f11) / 4.0f;
        for (int i11 = 0; i11 < 3; i11++) {
            if (Math.abs(f11 - iArr[i11]) >= f12) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private float m111256a(int i11, int i12, int i13, int i14) {
        int i15;
        C27751s c27751s = this.f104073a;
        int iM111981c = c27751s.m111981c();
        int[] iArr = this.f104080h;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        int i16 = i11;
        while (i16 >= 0 && c27751s.m111980b(i12, i16)) {
            int i17 = iArr[1];
            if (i17 > i13) {
                break;
            }
            iArr[1] = i17 + 1;
            i16--;
        }
        if (i16 >= 0 && iArr[1] <= i13) {
            while (i16 >= 0 && !c27751s.m111980b(i12, i16)) {
                int i18 = iArr[0];
                if (i18 > i13) {
                    break;
                }
                iArr[0] = i18 + 1;
                i16--;
            }
            if (iArr[0] > i13) {
                return Float.NaN;
            }
            int i19 = i11 + 1;
            while (i19 < iM111981c && c27751s.m111980b(i12, i19)) {
                int i21 = iArr[1];
                if (i21 > i13) {
                    break;
                }
                iArr[1] = i21 + 1;
                i19++;
            }
            if (i19 != iM111981c && iArr[1] <= i13) {
                while (i19 < iM111981c && !c27751s.m111980b(i12, i19)) {
                    int i22 = iArr[2];
                    if (i22 > i13) {
                        break;
                    }
                    iArr[2] = i22 + 1;
                    i19++;
                }
                int i23 = iArr[2];
                if (i23 <= i13 && (i15 = iArr[0] + iArr[1] + i23) < i14 * 3 && i15 * 3 > i14 && m111260a(iArr)) {
                    return m111257a(iArr, i19);
                }
            }
        }
        return Float.NaN;
    }

    /* renamed from: a */
    private C27603d m111259a(int[] iArr, int i11, int i12) {
        int i13 = iArr[0] + iArr[1] + iArr[2];
        float fM111257a = m111257a(iArr, i12);
        float fM111256a = m111256a(i11, (int) fM111257a, iArr[1] * 3, i13);
        if (Float.isNaN(fM111256a)) {
            return null;
        }
        float f11 = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        for (C27603d c27603d : this.f104074b) {
            if (c27603d.m111193b(f11, fM111256a, fM111257a)) {
                return c27603d.m111194c(fM111256a, fM111257a, f11);
            }
        }
        C27603d c27603d2 = new C27603d(fM111257a, fM111256a, f11);
        this.f104074b.add(c27603d2);
        InterfaceC27785v6 interfaceC27785v6 = this.f104081i;
        if (interfaceC27785v6 == null) {
            return null;
        }
        interfaceC27785v6.mo110856a(c27603d2);
        return null;
    }
}
