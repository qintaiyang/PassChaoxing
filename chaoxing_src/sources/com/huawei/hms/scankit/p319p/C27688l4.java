package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.l4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27688l4 {
    /* renamed from: a */
    public static int m111625a(int i11, int i12, int i13) {
        return i11 >= i12 ? i12 : i11 <= i13 ? i13 : i11;
    }

    /* renamed from: a */
    public static C27723p m111626a(C27723p c27723p) {
        int iM111814e = c27723p.m111814e();
        int iM111812c = c27723p.m111812c();
        byte[] bArrM111813d = c27723p.m111813d();
        byte[] bArr = new byte[iM111814e * iM111812c];
        for (int i11 = 0; i11 < iM111812c; i11++) {
            for (int i12 = 0; i12 < iM111814e; i12++) {
                bArr[(((i12 * iM111812c) + iM111812c) - i11) - 1] = bArrM111813d[(i11 * iM111814e) + i12];
            }
        }
        return new C27723p(new C27618e4(new C27620e6(bArr, iM111812c, iM111814e, 0, 0, iM111812c, iM111814e, false)));
    }

    /* renamed from: a */
    public static C27723p m111627a(C27723p c27723p, float f11) {
        if (f11 == 1.0f) {
            return c27723p;
        }
        int iM111812c = c27723p.m111812c();
        int iM111814e = c27723p.m111814e();
        int i11 = (int) (iM111814e / f11);
        int i12 = (int) (iM111812c / f11);
        byte[] bArrM111813d = c27723p.m111813d();
        int i13 = i11 * i12;
        byte[] bArr = new byte[i13];
        int i14 = 0;
        int i15 = 0;
        while (i15 < i13) {
            double dM111625a = m111625a(i15 % i11, i11 - 1, i14) * f11;
            double dM111625a2 = m111625a(i15 / i11, i12 - 1, i14) * f11;
            double dFloor = Math.floor(dM111625a);
            int i16 = i15;
            double dFloor2 = Math.floor(dM111625a2);
            double d11 = dM111625a - dFloor;
            double d12 = dM111625a2 - dFloor2;
            int i17 = iM111812c;
            int iM111625a = m111625a((int) dFloor, iM111814e - 1, 0);
            int iM111625a2 = m111625a((int) dFloor2, i17 - 1, 0);
            int i18 = iM111625a2 * iM111814e;
            double d13 = 1.0d - d11;
            double d14 = 1.0d - d12;
            double d15 = (bArrM111813d[i18 + iM111625a] & 255) * d13 * d14;
            int i19 = iM111625a + 1;
            int i21 = iM111625a2 + 1;
            bArr[i16] = (byte) (((int) (d15 + ((bArrM111813d[i18 + m111625a(i19, r14, 0)] & 255) * d11 * d14) + ((r18[(m111625a(i21, r8, 0) * r17) + iM111625a] & 255) * d13 * d12) + ((r18[(m111625a(i21, r8, 0) * r17) + m111625a(i19, r14, 0)] & 255) * d11 * d12))) & 255);
            i15 = i16 + 1;
            iM111812c = i17;
            iM111814e = iM111814e;
            bArrM111813d = bArrM111813d;
            i14 = 0;
        }
        return new C27723p(new C27618e4(new C27620e6(bArr, i11, i12, 0, 0, i11, i12, false)));
    }

    /* renamed from: a */
    public static C27723p m111628a(boolean z11, C27723p c27723p, float f11) {
        if (f11 == 1.0f) {
            return c27723p;
        }
        int iM111812c = c27723p.m111812c();
        int iM111814e = c27723p.m111814e();
        int i11 = (int) (iM111814e / f11);
        int i12 = (int) (iM111812c / f11);
        return new C27723p(new C27618e4(new C27620e6(LoadOpencvJNIUtil.imageResize(c27723p.m111813d(), iM111812c, iM111814e, i12, i11), i11, i12, 0, 0, i11, i12, false)));
    }
}
