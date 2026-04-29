package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.k2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27676k2 {

    /* renamed from: a */
    private static C27609d5 f104384a;

    /* renamed from: b */
    private static C27723p f104385b;

    /* renamed from: a */
    public static List<C27656i2> m111593a(boolean z11, C27723p c27723p, int i11, boolean z12) {
        int iM111814e = c27723p.m111814e();
        int iM111812c = c27723p.m111812c();
        byte[] bArrMo111305b = c27723p.m111806a().m111757c().mo111305b();
        C27609d5 c27609d5 = new C27609d5();
        f104384a = c27609d5;
        c27609d5.m111233a(z11, bArrMo111305b, iM111812c, iM111814e, i11, z12);
        return f104384a.f104017a;
    }

    /* renamed from: a */
    public static boolean m111597a(boolean z11, C27723p c27723p, C27656i2 c27656i2) throws C27573a {
        float fM111446i;
        int iM111814e = c27723p.m111814e();
        int iM111812c = c27723p.m111812c();
        float[] fArr = {c27656i2.m111447j(), c27656i2.m111448k(), c27656i2.m111443f(), c27656i2.m111440c()};
        if (z11) {
            c27656i2.f104281n = Math.max(c27656i2.m111450m(), c27656i2.m111449l());
            c27656i2.f104282o = Math.min(c27656i2.m111450m(), c27656i2.m111449l());
            fM111446i = c27656i2.m111446i();
            if (c27656i2.m111444g() == 11.0f || c27656i2.m111444g() == 0.0f) {
                fM111446i = 0.0f;
            }
            c27656i2.f104289v = Math.max(fArr[2], fArr[3]);
            c27656i2.f104285r = (int) Math.max(fArr[0] - (fArr[2] * 0.5d), 0.0d);
            c27656i2.f104286s = (int) Math.max(fArr[1] - (fArr[3] * 0.5d), 0.0d);
        } else {
            fM111446i = c27656i2.m111446i();
            c27656i2.f104289v = Math.max(fArr[2], fArr[3]);
            c27656i2.f104285r = (int) c27656i2.m111441d();
            c27656i2.f104286s = (int) c27656i2.m111442e();
        }
        c27656i2.f104283p = Math.min(iM111814e - c27656i2.f104285r, (int) fArr[2]);
        int iMin = Math.min(iM111812c - c27656i2.f104286s, (int) fArr[3]);
        c27656i2.f104284q = iMin;
        int i11 = c27656i2.f104283p;
        if (i11 > 0 && iMin > 0) {
            C27723p c27723pM111807a = c27723p.m111807a(c27656i2.f104285r, c27656i2.f104286s, i11, iMin);
            f104385b = c27723pM111807a;
            m111594a(c27723pM111807a, fM111446i, c27656i2, fArr);
            return true;
        }
        throw C27573a.m110994a("crop_w <= 0 || crop_h <= 0");
    }

    /* renamed from: a */
    private static void m111594a(C27723p c27723p, float f11, C27656i2 c27656i2, float[] fArr) {
        byte[] bArrMo111305b;
        float fMin;
        float fMax;
        float radians = (float) Math.toRadians(f11);
        double d11 = radians;
        int iAbs = (int) ((c27656i2.f104283p * Math.abs(Math.sin(d11))) + (c27656i2.f104284q * Math.abs(Math.cos(d11))));
        int iAbs2 = (int) ((c27656i2.f104284q * Math.abs(Math.sin(d11))) + (c27656i2.f104283p * Math.abs(Math.cos(d11))));
        float[] fArr2 = c27656i2.f104280m;
        fArr2[0] = iAbs2 * 0.5f;
        fArr2[1] = iAbs * 0.5f;
        fArr2[2] = (iAbs2 - c27656i2.f104283p) * 0.5f;
        fArr2[3] = (iAbs - c27656i2.f104284q) * 0.5f;
        fArr2[4] = radians;
        if (!C27746r3.f104632b) {
            bArrMo111305b = LoadOpencvJNIUtil.removeMoirePattern(c27723p.m111806a().m111757c().mo111305b(), c27656i2.f104284q, c27656i2.f104283p);
        } else {
            bArrMo111305b = c27723p.m111806a().m111757c().mo111305b();
        }
        if (f11 == 0.0f) {
            c27656i2.f104287t = 0;
            c27656i2.f104288u = 0;
            int i11 = c27656i2.f104283p;
            int i12 = c27656i2.f104284q;
            c27656i2.f104279l = new C27723p(new C27737q3(new C27620e6(bArrMo111305b, i11, i12, 0, 0, i11, i12, false)));
            return;
        }
        C27723p c27723p2 = new C27723p(new C27737q3(new C27620e6(LoadOpencvJNIUtil.imageRotate(bArrMo111305b, c27656i2.f104284q, c27656i2.f104283p, iAbs, iAbs2, f11, 1.0d), iAbs2, iAbs, 0, 0, iAbs2, iAbs, false)));
        if ((c27656i2.m111444g() == 3.0f || c27656i2.m111444g() == 4.0f) && c27723p2.m111812c() > c27723p2.m111814e()) {
            fMin = Math.min(fArr[2], fArr[3]);
            fMax = Math.max(fArr[2], fArr[3]);
        } else {
            fMin = Math.max(fArr[2], fArr[3]);
            fMax = Math.min(fArr[2], fArr[3]);
        }
        c27656i2.f104287t = (int) Math.max((iAbs2 * 0.5d) - (fMin * 0.5d), 0.0d);
        c27656i2.f104288u = (int) Math.max((iAbs * 0.5d) - (fMax * 0.5d), 0.0d);
        c27656i2.f104279l = c27723p2.m111807a(c27656i2.f104287t, c27656i2.f104288u, Math.min(iAbs2 - c27656i2.f104287t, (int) fMin), Math.min(iAbs - c27656i2.f104288u, (int) fMax));
    }

    /* renamed from: a */
    public static void m111595a(C27751s c27751s, C27758s6 c27758s6, float f11, C27656i2 c27656i2) {
        int iM112154c;
        int iM112154c2;
        C27776u6[] c27776u6ArrM112044j = c27758s6.m112044j();
        float fMin = Math.min(c27776u6ArrM112044j[0].m112153b(), c27776u6ArrM112044j[1].m112153b());
        float fMax = Math.max(c27776u6ArrM112044j[0].m112153b(), c27776u6ArrM112044j[1].m112153b());
        float fM112154c = c27776u6ArrM112044j[0].m112154c();
        if (fMax > c27751s.m111984e() - 1) {
            fMax = c27751s.m111984e() - 1;
        }
        if (fM112154c > c27751s.m111981c() - 1) {
            fM112154c = c27751s.m111981c() - 1;
        }
        float f12 = fM112154c;
        int iM111981c = c27751s.m111981c();
        float f13 = fMax;
        try {
            int[] iArrM111598a = m111598a(c27751s, c27776u6ArrM112044j, fMin, f13, f12, iM111981c, new int[iM111981c]);
            iM112154c = iArrM111598a[0];
            iM112154c2 = iArrM111598a[1];
        } catch (IndexOutOfBoundsException unused) {
            iM112154c = (int) c27776u6ArrM112044j[0].m112154c();
            iM112154c2 = (int) c27776u6ArrM112044j[0].m112154c();
        }
        float f14 = iM112154c;
        float f15 = iM112154c2;
        C27776u6[] c27776u6Arr = {new C27776u6(fMin, f14), new C27776u6(f13, f14), new C27776u6(f13, f15), new C27776u6(fMin, f15)};
        if (c27656i2 != null) {
            m111596a(c27776u6Arr, f11, c27656i2);
        }
        c27758s6.m112023a();
        c27758s6.m112029a(c27776u6Arr);
    }

    /* renamed from: a */
    private static int[] m111598a(C27751s c27751s, C27776u6[] c27776u6Arr, float f11, float f12, float f13, int i11, int[] iArr) {
        int i12;
        int iM112154c;
        int iM112154c2;
        int i13 = (int) f11;
        int i14 = i13;
        int i15 = 0;
        while (true) {
            i12 = ((int) f12) - 1;
            if (i14 >= i12) {
                break;
            }
            int i16 = (int) f13;
            boolean zM111980b = c27751s.m111980b(i14, i16);
            i14++;
            if (c27751s.m111980b(i14, i16) ^ zM111980b) {
                i15++;
            }
        }
        int i17 = 0;
        for (int i18 = 0; i18 < i11; i18++) {
            int i19 = i13;
            int i21 = 0;
            while (i19 < i12) {
                boolean zM111980b2 = c27751s.m111980b(i19, i18);
                i19++;
                if (zM111980b2 ^ c27751s.m111980b(i19, i18)) {
                    i21++;
                }
            }
            float f14 = i15;
            if (i21 > 1.5f * f14) {
                i21 = 0;
            }
            if (i21 < f14 * 0.5f) {
                i21 = 0;
            }
            iArr[i18] = i21;
            if (i21 > i17) {
                i17 = i21;
            }
        }
        if (i17 > 0) {
            float[] fArr = new float[i11];
            for (int i22 = 0; i22 < i11; i22++) {
                fArr[i22] = iArr[i22] / i17;
            }
            float f15 = 0.0f;
            for (int i23 = 0; i23 < i11; i23++) {
                f15 += fArr[i23];
            }
            float f16 = f15 / i11;
            if (f16 > 1.0d) {
                f16 = 0.99f;
            }
            iM112154c = (int) f13;
            iM112154c2 = iM112154c;
            while (true) {
                if (iM112154c2 < 0) {
                    iM112154c2 = 0;
                    break;
                }
                if (fArr[iM112154c2] < f16) {
                    break;
                }
                iM112154c2--;
            }
            while (true) {
                if (iM112154c >= i11) {
                    iM112154c = 0;
                    break;
                }
                if (fArr[iM112154c] < f16) {
                    break;
                }
                iM112154c++;
            }
        } else {
            iM112154c = 0;
            iM112154c2 = 0;
        }
        if (iM112154c2 == 0 && iM112154c == 0) {
            iM112154c2 = ((int) c27776u6Arr[0].m112154c()) + (-10) < 0 ? 0 : ((int) c27776u6Arr[0].m112154c()) - 10;
            iM112154c = i11 - 1;
            if (((int) c27776u6Arr[0].m112154c()) + 10 <= iM112154c) {
                iM112154c = ((int) c27776u6Arr[0].m112154c()) + 10;
            }
        }
        return new int[]{iM112154c2, iM112154c};
    }

    /* renamed from: a */
    private static C27776u6 m111592a(float f11, float f12, C27656i2 c27656i2) {
        float[] fArr = c27656i2.f104280m;
        if (fArr != null && fArr.length == 5) {
            float f13 = -fArr[4];
            double d11 = f11 - fArr[0];
            double d12 = f13;
            int iCos = (int) ((d11 * Math.cos(d12)) + ((f12 - c27656i2.f104280m[1]) * Math.sin(d12)) + c27656i2.f104280m[0]);
            int iSin = (int) (((-(f11 - r2)) * Math.sin(d12)) + ((f12 - c27656i2.f104280m[1]) * Math.cos(d12)) + c27656i2.f104280m[1]);
            float[] fArr2 = c27656i2.f104280m;
            return new C27776u6((iCos - fArr2[2]) + c27656i2.f104285r, (iSin - fArr2[3]) + c27656i2.f104286s);
        }
        return new C27776u6(f11, f12);
    }

    /* renamed from: a */
    public static void m111596a(C27776u6[] c27776u6Arr, float f11, C27656i2 c27656i2) {
        if (c27656i2 == null || c27776u6Arr == null) {
            return;
        }
        for (int i11 = 0; i11 < c27776u6Arr.length; i11++) {
            c27776u6Arr[i11] = m111592a((c27776u6Arr[i11].m112153b() * f11) + c27656i2.f104287t, (c27776u6Arr[i11].m112154c() * f11) + c27656i2.f104288u, c27656i2);
        }
    }
}
