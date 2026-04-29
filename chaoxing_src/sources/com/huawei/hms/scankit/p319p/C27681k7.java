package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;
import java.util.Collection;
import java.util.Map;
import java.util.Vector;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.k7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27681k7 {
    /* renamed from: a */
    public static byte[] m111604a(C27723p c27723p, Map<EnumC27685l1, Object> map, C27758s6 c27758s6, int[] iArr, double[] dArr) throws C27573a {
        if (c27723p == null) {
            return null;
        }
        Collection collection = map != null ? (Collection) map.get(EnumC27685l1.f104399c) : null;
        if ((collection != null && !collection.contains(BarcodeFormat.QR_CODE) && !collection.contains(BarcodeFormat.PDF_417)) || c27758s6 == null || c27758s6.m112045k() != null) {
            iArr[0] = c27723p.m111814e();
            iArr[1] = c27723p.m111812c();
            return c27723p.m111813d();
        }
        if (collection != null) {
            collection.clear();
            EnumC27685l1 enumC27685l1 = EnumC27685l1.f104399c;
            map.remove(enumC27685l1);
            collection.add(c27758s6.m112036c());
            map.put(enumC27685l1, collection);
        } else if (map != null) {
            EnumC27685l1 enumC27685l12 = EnumC27685l1.f104399c;
            map.remove(enumC27685l12);
            Vector vector = new Vector();
            vector.add(c27758s6.m112036c());
            map.put(enumC27685l12, vector);
        }
        float f11 = 3.0f / C27746r3.f104639i;
        if (f11 < 1.0f) {
            f11 = 1.0f;
        }
        dArr[5] = f11;
        return m111605a(c27723p, c27758s6.m112044j(), dArr, iArr);
    }

    /* renamed from: a */
    private static byte[] m111605a(C27723p c27723p, C27776u6[] c27776u6Arr, double[] dArr, int[] iArr) throws C27573a {
        if (c27776u6Arr == null) {
            iArr[0] = c27723p.m111814e();
            iArr[1] = c27723p.m111812c();
            return c27723p.m111813d();
        }
        int iM111814e = c27723p.m111814e();
        int iM112153b = iM111814e;
        int iM111812c = c27723p.m111812c();
        int iM112153b2 = 0;
        int iM112154c = 0;
        for (C27776u6 c27776u6 : c27776u6Arr) {
            if (c27776u6 != null) {
                if (((int) c27776u6.m112153b()) < iM112153b) {
                    iM112153b = (int) c27776u6.m112153b();
                }
                if (((int) c27776u6.m112154c()) < iM111812c) {
                    iM111812c = (int) c27776u6.m112154c();
                }
                if (((int) c27776u6.m112153b()) > iM112153b2) {
                    iM112153b2 = (int) c27776u6.m112153b();
                }
                if (((int) c27776u6.m112154c()) > iM112154c) {
                    iM112154c = (int) c27776u6.m112154c();
                }
            }
        }
        return m111606a(c27776u6Arr, c27723p, iArr, Math.max(iM112153b2 - iM112153b, iM112154c - iM111812c), dArr);
    }

    /* renamed from: a */
    private static byte[] m111606a(C27776u6[] c27776u6Arr, C27723p c27723p, int[] iArr, float f11, double[] dArr) throws C27573a {
        float fM112153b = c27776u6Arr[0].m112153b();
        float fM112153b2 = c27776u6Arr[1].m112153b();
        float fM112153b3 = c27776u6Arr[2].m112153b();
        float fM112154c = c27776u6Arr[0].m112154c();
        float fM112154c2 = c27776u6Arr[1].m112154c();
        float fM112154c3 = c27776u6Arr[2].m112154c();
        if (fM112153b >= 0.0f && fM112153b2 >= 0.0f && fM112153b3 >= 0.0f && fM112154c >= 0.0f && fM112154c2 >= 0.0f && fM112154c3 >= 0.0f && fM112153b <= c27723p.m111814e() && fM112153b2 <= c27723p.m111814e() && fM112153b3 <= c27723p.m111814e() && fM112154c <= c27723p.m111812c() && fM112154c2 <= c27723p.m111812c() && fM112154c3 <= c27723p.m111812c()) {
            int i11 = ((int) (fM112154c + fM112154c3)) / 2;
            int i12 = (int) ((((int) (fM112153b + fM112153b3)) / 2) - f11);
            if (i12 < 0) {
                i12 = 0;
            }
            int i13 = (int) (i11 - f11);
            if (i13 < 0) {
                i13 = 0;
            }
            int iM111812c = ((int) f11) * 2;
            int iM111814e = i12 + iM111812c <= c27723p.m111814e() ? iM111812c : c27723p.m111814e() - i12;
            if (i13 + iM111812c > c27723p.m111812c()) {
                iM111812c = c27723p.m111812c() - i13;
            }
            C27723p c27723pM111807a = c27723p.m111807a(i12, i13, iM111814e, iM111812c);
            double degrees = dArr[0] + Math.toDegrees(m111603a(c27776u6Arr[0], c27776u6Arr[1])) + 90.0d;
            dArr[0] = degrees;
            dArr[1] = i12;
            dArr[2] = i13;
            double d11 = iM111814e;
            dArr[3] = d11;
            double d12 = iM111812c;
            dArr[4] = d12;
            double radians = Math.toRadians(degrees);
            int iAbs = (int) (((Math.abs(Math.sin(radians)) * d11) + (Math.abs(Math.cos(radians)) * d12)) * dArr[5]);
            int iAbs2 = (int) (((d12 * Math.abs(Math.sin(radians))) + (d11 * Math.abs(Math.cos(radians)))) * dArr[5]);
            iArr[0] = iAbs2;
            iArr[1] = iAbs;
            byte[] bArrImageRotate = LoadOpencvJNIUtil.imageRotate(c27723pM111807a.m111813d(), c27723pM111807a.m111812c(), c27723pM111807a.m111814e(), iAbs, iAbs2, (float) dArr[0], dArr[5]);
            if (bArrImageRotate != null) {
                return bArrImageRotate;
            }
            iArr[0] = c27723p.m111814e();
            iArr[1] = c27723p.m111812c();
            return c27723p.m111813d();
        }
        iArr[0] = c27723p.m111814e();
        iArr[1] = c27723p.m111812c();
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    public static double m111603a(C27776u6 c27776u6, C27776u6 c27776u62) {
        return Math.atan2(c27776u62.m112154c() - c27776u6.m112154c(), c27776u62.m112153b() - c27776u6.m112153b());
    }

    /* renamed from: a */
    public static C27776u6[] m111607a(C27776u6[] c27776u6Arr, int i11, int i12, double[] dArr) {
        double d11;
        double d12;
        C27776u6[] c27776u6Arr2 = c27776u6Arr;
        if (c27776u6Arr2 == null) {
            return null;
        }
        double d13 = dArr[3];
        double d14 = 0.0d;
        int i13 = d13 != 0.0d ? (int) d13 : i11;
        double d15 = dArr[4];
        int i14 = d15 != 0.0d ? (int) d15 : i12;
        double d16 = dArr[5];
        C27776u6[] c27776u6Arr3 = new C27776u6[c27776u6Arr2.length];
        int i15 = 0;
        double radians = Math.toRadians(dArr[0]);
        double dCos = Math.cos(radians) * d16;
        double dSin = Math.sin(radians) * d16;
        double d17 = i14;
        double d18 = i13;
        double dAbs = (((Math.abs(dSin) - dSin) * d17) + ((Math.abs(dCos) - dCos) * d18)) / 2.0d;
        double d19 = -dSin;
        double dAbs2 = ((d17 * (Math.abs(dCos) - dCos)) + ((Math.abs(dSin) + dSin) * d18)) / 2.0d;
        while (i15 < c27776u6Arr2.length) {
            if (c27776u6Arr2[i15] != null) {
                d12 = d14;
                d11 = d19;
                double dM112153b = (((r3.m112153b() - dAbs) * dCos) + ((dAbs2 - r3.m112154c()) * dSin)) / ((dCos * dCos) - (dSin * d11));
                c27776u6Arr3[i15] = new C27776u6(Math.round(dM112153b) + ((int) dArr[1]), Math.round(dSin == d12 ? (r3.m112154c() - dAbs2) / dCos : ((r3.m112153b() - dAbs) - (dCos * dM112153b)) / dSin) + ((int) dArr[2]));
            } else {
                d11 = d19;
                d12 = d14;
                c27776u6Arr3[i15] = null;
            }
            i15++;
            c27776u6Arr2 = c27776u6Arr;
            d14 = d12;
            d19 = d11;
        }
        return c27776u6Arr3;
    }
}
