package com.huawei.hms.scankit.p319p;

import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.h2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27646h2 {

    /* renamed from: a */
    private final C27751s f104227a;

    /* renamed from: b */
    private InterfaceC27785v6 f104228b;

    /* renamed from: a */
    public final C27627f3[] m111386a(Map<EnumC27685l1, ?> map) throws C27573a {
        InterfaceC27785v6 interfaceC27785v6 = map == null ? null : (InterfaceC27785v6) map.get(EnumC27685l1.f104406j);
        this.f104228b = interfaceC27785v6;
        return new C27667j3(this.f104227a, interfaceC27785v6).m111555a(map);
    }

    public C27646h2(C27751s c27751s) {
        this.f104227a = c27751s;
    }

    /* renamed from: b */
    private static float m111385b(float f11, float f12, float f13) {
        return Math.min(Math.min(f11, f12), f13);
    }

    /* renamed from: a */
    public static boolean m111383a(C27627f3 c27627f3, C27627f3 c27627f32, C27627f3 c27627f33) {
        float[] fArr = new float[3];
        m111382a(c27627f3, c27627f32, c27627f33, fArr);
        float f11 = fArr[0];
        float f12 = fArr[1];
        float f13 = fArr[2];
        float fSqrt = (float) Math.sqrt(f12);
        float fSqrt2 = (float) Math.sqrt(f13);
        float fSqrt3 = (float) Math.sqrt(f11);
        if (fSqrt / fSqrt2 >= 1.8f || fSqrt2 / fSqrt >= 1.8f || m111385b(fSqrt, fSqrt2, fSqrt3) <= m111381a(c27627f3.m111337e(), c27627f32.m111337e(), c27627f33.m111337e()) * 6.0f) {
            return false;
        }
        float f14 = ((f12 + f13) - f11) / ((fSqrt * 2.0f) * fSqrt2);
        float f15 = fSqrt3 * 2.0f;
        float f16 = ((f11 + f12) - f13) / (fSqrt * f15);
        float f17 = ((f11 + f13) - f12) / (f15 * fSqrt2);
        return Math.abs(f14) <= 0.342f && f16 >= 0.5736f && f16 <= 0.8191f && f17 >= 0.5736f && f17 <= 0.8191f;
    }

    /* renamed from: a */
    private static void m111382a(C27627f3 c27627f3, C27627f3 c27627f32, C27627f3 c27627f33, float[] fArr) {
        float fM112153b = c27627f3.m112153b() - c27627f32.m112153b();
        float fM112154c = c27627f3.m112154c() - c27627f32.m112154c();
        float f11 = (fM112153b * fM112153b) + (fM112154c * fM112154c);
        float fM112153b2 = c27627f3.m112153b() - c27627f33.m112153b();
        float fM112154c2 = c27627f3.m112154c() - c27627f33.m112154c();
        float f12 = (fM112153b2 * fM112153b2) + (fM112154c2 * fM112154c2);
        float fM112153b3 = c27627f32.m112153b() - c27627f33.m112153b();
        float fM112154c3 = c27627f32.m112154c() - c27627f33.m112154c();
        float f13 = (fM112153b3 * fM112153b3) + (fM112154c3 * fM112154c3);
        if (f11 > f13 && f11 > f12) {
            fArr[0] = f11;
            fArr[1] = f12;
            fArr[2] = f13;
        } else if (f13 > f11 && f13 > f12) {
            fArr[0] = f13;
            fArr[1] = f11;
            fArr[2] = f12;
        } else {
            fArr[0] = f12;
            fArr[1] = f11;
            fArr[2] = f13;
        }
    }

    /* renamed from: a */
    private static float m111381a(float f11, float f12, float f13) {
        return Math.max(Math.max(f11, f12), f13);
    }

    /* renamed from: a */
    public static boolean m111384a(C27627f3[] c27627f3Arr, C27627f3[] c27627f3Arr2, int[] iArr) {
        C27627f3 c27627f3 = c27627f3Arr[0];
        C27627f3 c27627f32 = c27627f3Arr[1];
        C27627f3 c27627f33 = c27627f3Arr[2];
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        float fM112153b = (c27627f33.m112153b() - c27627f32.m112153b()) + c27627f3.m112153b();
        float fM112154c = (c27627f33.m112154c() - c27627f32.m112154c()) + c27627f3.m112154c();
        float fM111337e = ((c27627f3.m111337e() + c27627f32.m111337e()) + c27627f33.m111337e()) / 3.0f;
        for (int i14 = 0; i14 < c27627f3Arr2.length; i14++) {
            if (i14 != i11 && i14 != i12 && i14 != i13) {
                C27627f3 c27627f34 = c27627f3Arr2[i14];
                float fM112153b2 = fM112153b - c27627f34.m112153b();
                float fM112154c2 = fM112154c - c27627f34.m112154c();
                if (((float) Math.sqrt((fM112153b2 * fM112153b2) + (fM112154c2 * fM112154c2))) < 10.0f * fM111337e) {
                    return true;
                }
            }
        }
        return false;
    }
}
