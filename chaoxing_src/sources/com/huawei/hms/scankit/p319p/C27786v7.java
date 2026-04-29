package com.huawei.hms.scankit.p319p;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.v7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27786v7 {
    /* renamed from: a */
    public static List<C27758s6> m112189a(List<C27758s6> list) {
        for (int i11 = 0; i11 < list.size() - 1; i11++) {
            for (int size = list.size() - 1; size > i11; size--) {
                if (list.get(i11).m112045k().equals(list.get(size).m112045k()) && m112188a(r2.m112044j(), r3.m112044j()) > 0.5d) {
                    list.remove(size);
                }
            }
        }
        return list;
    }

    /* renamed from: a */
    public static float m112188a(C27776u6[] c27776u6Arr, C27776u6[] c27776u6Arr2) {
        float fM112153b = Float.MIN_VALUE;
        float fM112153b2 = Float.MAX_VALUE;
        float fM112153b3 = Float.MIN_VALUE;
        float fM112153b4 = Float.MAX_VALUE;
        float fM112154c = Float.MIN_VALUE;
        float fM112154c2 = Float.MAX_VALUE;
        for (C27776u6 c27776u6 : c27776u6Arr) {
            if (c27776u6.m112153b() > fM112153b3) {
                fM112153b3 = c27776u6.m112153b();
            }
            if (c27776u6.m112153b() < fM112153b4) {
                fM112153b4 = c27776u6.m112153b();
            }
            if (c27776u6.m112154c() > fM112154c) {
                fM112154c = c27776u6.m112154c();
            }
            if (c27776u6.m112154c() < fM112154c2) {
                fM112154c2 = c27776u6.m112154c();
            }
        }
        float fM112154c3 = Float.MIN_VALUE;
        float fM112154c4 = Float.MAX_VALUE;
        for (C27776u6 c27776u62 : c27776u6Arr2) {
            if (c27776u62.m112153b() > fM112153b) {
                fM112153b = c27776u62.m112153b();
            }
            if (c27776u62.m112153b() < fM112153b2) {
                fM112153b2 = c27776u62.m112153b();
            }
            if (c27776u62.m112154c() > fM112154c3) {
                fM112154c3 = c27776u62.m112154c();
            }
            if (c27776u62.m112154c() < fM112154c4) {
                fM112154c4 = c27776u62.m112154c();
            }
        }
        float f11 = (fM112153b < fM112153b3 ? fM112153b : fM112153b3) - (fM112153b2 > fM112153b4 ? fM112153b2 : fM112153b4);
        float f12 = (fM112154c3 < fM112154c ? fM112154c3 : fM112154c) - (fM112154c4 > fM112154c2 ? fM112154c4 : fM112154c2);
        if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        if (f12 < 0.0f) {
            f12 = 0.0f;
        }
        float f13 = f11 * f12;
        return f13 / ((((fM112153b3 - fM112153b4) * (fM112154c - fM112154c2)) + ((fM112153b - fM112153b2) * (fM112154c3 - fM112154c4))) - f13);
    }
}
