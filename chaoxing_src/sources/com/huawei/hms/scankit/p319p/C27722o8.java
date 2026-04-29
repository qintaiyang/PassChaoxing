package com.huawei.hms.scankit.p319p;

import android.graphics.Rect;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.o8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27722o8 {
    /* renamed from: a */
    public static float m111802a(int i11, int i12, C27776u6[] c27776u6Arr) {
        float fAbs;
        float fAbs2;
        float f11 = 1.0f;
        if (c27776u6Arr.length < 3) {
            return 1.0f;
        }
        int i13 = 0;
        for (C27776u6 c27776u6 : c27776u6Arr) {
            if (c27776u6.mo111292d()) {
                i13++;
            }
        }
        if (C27746r3.f104631a && !C27746r3.f104632b && i13 < 2) {
            return 1.0f;
        }
        float fM112153b = c27776u6Arr[0].m112153b();
        float fM112153b2 = c27776u6Arr[1].m112153b();
        float fM112153b3 = c27776u6Arr[2].m112153b();
        float fM112154c = c27776u6Arr[0].m112154c();
        float fM112154c2 = c27776u6Arr[1].m112154c();
        float fM112154c3 = c27776u6Arr[2].m112154c();
        C27776u6 c27776u6M111803a = m111803a(fM112153b, fM112154c, fM112153b2, fM112154c2, fM112153b3, fM112154c3);
        float fM112153b4 = c27776u6M111803a.m112153b();
        float fM112154c4 = c27776u6M111803a.m112154c();
        float fMax = Math.max(Math.max(Math.max(fM112153b, fM112153b2), fM112153b3), fM112153b4);
        float fMin = Math.min(Math.min(Math.min(fM112153b, fM112153b2), fM112153b3), fM112153b4);
        float fMax2 = Math.max(Math.max(Math.max(fM112154c, fM112154c2), fM112154c3), fM112154c4);
        float fMin2 = Math.min(Math.min(Math.min(fM112154c, fM112154c2), fM112154c3), fM112154c4);
        int iMin = (int) (Math.min(i12, i11) * 0.85f);
        int i14 = (i11 - iMin) / 2;
        int i15 = (i12 - iMin) / 2;
        Rect rect = new Rect(i14, i15, iMin + i14, iMin + i15);
        if (fMin < rect.left && fMin2 < rect.top && fMax > rect.right && fMax2 > rect.bottom) {
            return 1.0f;
        }
        float fAbs3 = Math.abs(fMin2 - rect.top);
        float fAbs4 = Math.abs(fMin - rect.left);
        float fAbs5 = Math.abs(fMax - rect.right);
        float fAbs6 = Math.abs(fMax2 - rect.bottom);
        float f12 = (rect.left + rect.right) / 2.0f;
        float f13 = (rect.top + rect.bottom) / 2.0f;
        float fMin3 = Math.min(Math.min(Math.min(fAbs4, fAbs5), fAbs3), fAbs6);
        if (0.01f > Math.abs(fAbs4 - fMin3)) {
            fAbs = Math.abs(f12 - rect.left) * 1.0f;
            fAbs2 = Math.abs(f12 - fMin);
        } else if (0.01f > Math.abs(fAbs5 - fMin3)) {
            fAbs = Math.abs(f12 - rect.right) * 1.0f;
            fAbs2 = Math.abs(f12 - fMax);
        } else {
            if (0.01f <= Math.abs(fAbs3 - fMin3)) {
                if (0.01f > Math.abs(fAbs6 - fMin3)) {
                    fAbs = Math.abs(f13 - rect.bottom) * 1.0f;
                    fAbs2 = Math.abs(f13 - fMax2);
                }
                return Math.min(f11, 2.0f) * 0.9f;
            }
            fAbs = Math.abs(f13 - rect.top) * 1.0f;
            fAbs2 = Math.abs(f13 - fMin2);
        }
        f11 = fAbs / fAbs2;
        return Math.min(f11, 2.0f) * 0.9f;
    }

    /* renamed from: b */
    public static float m111804b(int i11, int i12, C27776u6[] c27776u6Arr) {
        float fAbs;
        float fAbs2;
        float f11 = 1.0f;
        if (c27776u6Arr.length < 3) {
            return 1.0f;
        }
        float fM112153b = c27776u6Arr[0].m112153b();
        float fM112153b2 = c27776u6Arr[1].m112153b();
        float fM112153b3 = c27776u6Arr[2].m112153b();
        float fM112154c = c27776u6Arr[0].m112154c();
        float fM112154c2 = c27776u6Arr[1].m112154c();
        float fM112154c3 = c27776u6Arr[2].m112154c();
        float fMax = Math.max(Math.max(fM112153b, fM112153b2), fM112153b3);
        float fMin = Math.min(Math.min(fM112153b, fM112153b2), fM112153b3);
        float fMax2 = Math.max(Math.max(fM112154c, fM112154c2), fM112154c3);
        float fMin2 = Math.min(Math.min(fM112154c, fM112154c2), fM112154c3);
        int iMin = (int) (Math.min(i12, i11) * 0.1f);
        Rect rect = new Rect(iMin, iMin, i11 - iMin, i12 - iMin);
        if (fMin < rect.left && fMin2 < rect.top && fMax > rect.right && fMax2 > rect.bottom) {
            return 1.0f;
        }
        float fAbs3 = Math.abs(fMax - rect.right);
        float fAbs4 = Math.abs(fMax2 - rect.bottom);
        float fAbs5 = Math.abs(fMin2 - rect.top);
        float fAbs6 = Math.abs(fMin - rect.left);
        float f12 = (rect.left + rect.right) / 2.0f;
        float f13 = (rect.top + rect.bottom) / 2.0f;
        float fMin3 = Math.min(Math.min(Math.min(fAbs6, fAbs3), fAbs5), fAbs4);
        if (0.01f > Math.abs(fAbs6 - fMin3)) {
            fAbs = Math.abs(f12 - rect.left);
            fAbs2 = Math.abs(f12 - fMin);
        } else if (0.01f > Math.abs(fAbs3 - fMin3)) {
            fAbs = Math.abs(f12 - rect.right);
            fAbs2 = Math.abs(f12 - fMax);
        } else {
            if (0.01f <= Math.abs(fAbs5 - fMin3)) {
                if (0.01f > Math.abs(fAbs4 - fMin3)) {
                    fAbs = Math.abs(f13 - rect.bottom);
                    fAbs2 = Math.abs(f13 - fMax2);
                }
                return Math.min(f11, 2.0f) * 0.9f;
            }
            fAbs = Math.abs(f13 - rect.top);
            fAbs2 = Math.abs(f13 - fMin2);
        }
        f11 = fAbs / fAbs2;
        return Math.min(f11, 2.0f) * 0.9f;
    }

    /* renamed from: a */
    private static C27776u6 m111803a(float f11, float f12, float f13, float f14, float f15, float f16) {
        return new C27776u6((f11 + f15) - f13, (f12 + f16) - f14);
    }
}
