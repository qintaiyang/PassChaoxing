package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.j1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27665j1 implements InterfaceC27692l8 {
    @Override // com.huawei.hms.scankit.p319p.InterfaceC27692l8
    /* renamed from: a */
    public C27751s mo111183a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EnumC27772u2, ?> map) {
        C27686l2 c27686l2;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (barcodeFormat != BarcodeFormat.DATA_MATRIX) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got " + barcodeFormat);
        }
        if (i11 < 0 || i12 < 0) {
            throw new IllegalArgumentException("Requested dimensions can't be negative: " + i11 + 'x' + i12);
        }
        EnumC27621e7 enumC27621e7 = EnumC27621e7.FORCE_SQUARE;
        if (map != null) {
            EnumC27621e7 enumC27621e72 = (EnumC27621e7) map.get(EnumC27772u2.DATA_MATRIX_SHAPE);
            if (enumC27621e72 != null) {
                enumC27621e7 = enumC27621e72;
            }
            C27686l2 c27686l22 = (C27686l2) map.get(EnumC27772u2.MIN_SIZE);
            if (c27686l22 == null) {
                c27686l22 = null;
            }
            C27686l2 c27686l23 = (C27686l2) map.get(EnumC27772u2.MAX_SIZE);
            c27686l2 = c27686l23 != null ? c27686l23 : null;
            EnumC27772u2 enumC27772u2 = EnumC27772u2.MARGIN;
            i = map.containsKey(enumC27772u2) ? Integer.parseInt(map.get(enumC27772u2).toString()) : 4;
            c27686l2 = c27686l2;
            c27686l2 = c27686l22;
        } else {
            c27686l2 = null;
        }
        String strM111223a = C27608d4.m111223a(str, enumC27621e7, c27686l2, c27686l2);
        C27611d7 c27611d7M111242a = C27611d7.m111242a(strM111223a.length(), enumC27621e7, c27686l2, c27686l2, true);
        C27807y1 c27807y1 = new C27807y1(C27817z2.m112456a(strM111223a, c27611d7M111242a), c27611d7M111242a.m111251f(), c27611d7M111242a.m111250e());
        c27807y1.m112395a();
        return m111538a(c27807y1, c27611d7M111242a, i11, i12, i);
    }

    /* renamed from: a */
    private static C27751s m111538a(C27807y1 c27807y1, C27611d7 c27611d7, int i11, int i12, int i13) {
        int iM111251f = c27611d7.m111251f();
        int iM111250e = c27611d7.m111250e();
        C27594c0 c27594c0 = new C27594c0(c27611d7.m111253h(), c27611d7.m111252g());
        int i14 = 0;
        for (int i15 = 0; i15 < iM111250e; i15++) {
            if (i15 % c27611d7.f104048e == 0) {
                int i16 = 0;
                for (int i17 = 0; i17 < c27611d7.m111253h(); i17++) {
                    c27594c0.m111143a(i16, i14, i17 % 2 == 0);
                    i16++;
                }
                i14++;
            }
            int i18 = 0;
            for (int i19 = 0; i19 < iM111251f; i19++) {
                if (i19 % c27611d7.f104047d == 0) {
                    c27594c0.m111143a(i18, i14, true);
                    i18++;
                }
                c27594c0.m111143a(i18, i14, c27807y1.m112396a(i19, i15));
                int i21 = i18 + 1;
                int i22 = c27611d7.f104047d;
                if (i19 % i22 == i22 - 1) {
                    c27594c0.m111143a(i21, i14, i15 % 2 == 0);
                    i18 += 2;
                } else {
                    i18 = i21;
                }
            }
            int i23 = i14 + 1;
            int i24 = c27611d7.f104048e;
            if (i15 % i24 == i24 - 1) {
                int i25 = 0;
                for (int i26 = 0; i26 < c27611d7.m111253h(); i26++) {
                    c27594c0.m111143a(i25, i23, true);
                    i25++;
                }
                i14 += 2;
            } else {
                i14 = i23;
            }
        }
        return m111537a(c27594c0, i11, i12, i13);
    }

    /* renamed from: a */
    private static C27751s m111537a(C27594c0 c27594c0, int i11, int i12, int i13) {
        C27751s c27751s;
        int iM111146c = c27594c0.m111146c();
        int iM111145b = c27594c0.m111145b();
        int i14 = i13 * 2;
        int i15 = iM111146c + i14;
        int i16 = i14 + iM111145b;
        int iMax = Math.max(i11, i15);
        int iMax2 = Math.max(i12, i16);
        int iMin = Math.min(iMax / i15, iMax2 / i16);
        int i17 = (iMax - (iM111146c * iMin)) / 2;
        int i18 = (iMax2 - (iM111145b * iMin)) / 2;
        if (i12 >= iM111145b && i11 >= iM111146c) {
            c27751s = new C27751s(i11, i12);
        } else {
            c27751s = new C27751s(iM111146c, iM111145b);
            i17 = 0;
            i18 = 0;
        }
        c27751s.m111975a();
        int i19 = 0;
        while (i19 < iM111145b) {
            int i21 = i17;
            int i22 = 0;
            while (i22 < iM111146c) {
                if (c27594c0.m111140a(i22, i19) == 1) {
                    c27751s.m111977a(i21, i18, iMin, iMin);
                }
                i22++;
                i21 += iMin;
            }
            i19++;
            i18 += iMin;
        }
        return c27751s;
    }
}
