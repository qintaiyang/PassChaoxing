package com.huawei.hms.scankit.p319p;

import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.v1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27780v1 {

    /* renamed from: a */
    private final C27730p6 f104791a = new C27730p6(C27717o3.f104549l);

    /* renamed from: a */
    public C27789w1 m112177a(C27751s c27751s, Map<EnumC27685l1, ?> map) throws C27573a {
        C27769u c27769u = new C27769u(c27751s);
        try {
            return m112175a(c27769u, map);
        } catch (C27573a e11) {
            try {
                c27769u.m112128e();
                c27769u.m112124a(true);
                c27769u.m112127d();
                c27769u.m112126c();
                c27769u.m112123a();
                C27789w1 c27789w1M112175a = m112175a(c27769u, map);
                c27789w1M112175a.m112200a(new C27660i6(true));
                return c27789w1M112175a;
            } catch (C27573a unused) {
                throw e11;
            }
        }
    }

    /* renamed from: a */
    private C27789w1 m112175a(C27769u c27769u, Map<EnumC27685l1, ?> map) throws C27573a {
        C27592b8 c27592b8M112127d = c27769u.m112127d();
        EnumC27587b3 enumC27587b3M111624b = c27769u.m112126c().m111624b();
        C27605d1[] c27605d1ArrM111201a = C27605d1.m111201a(c27769u.m112125b(), c27592b8M112127d, enumC27587b3M111624b);
        int iM111204b = 0;
        for (C27605d1 c27605d1 : c27605d1ArrM111201a) {
            iM111204b += c27605d1.m111204b();
        }
        byte[] bArr = new byte[iM111204b];
        int i11 = 0;
        for (C27605d1 c27605d12 : c27605d1ArrM111201a) {
            byte[] bArrM111203a = c27605d12.m111203a();
            int iM111204b2 = c27605d12.m111204b();
            m112176a(bArrM111203a, iM111204b2);
            int i12 = 0;
            while (i12 < iM111204b2) {
                bArr[i11] = bArrM111203a[i12];
                i12++;
                i11++;
            }
        }
        return C27744r1.m111942a(bArr, c27592b8M112127d, enumC27587b3M111624b, map);
    }

    /* renamed from: a */
    private void m112176a(byte[] bArr, int i11) throws C27573a {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = bArr[i12] & 255;
        }
        try {
            this.f104791a.m111856a(iArr, bArr.length - i11);
            for (int i13 = 0; i13 < i11; i13++) {
                bArr[i13] = (byte) iArr[i13];
            }
        } catch (C27573a unused) {
            throw C27573a.m110993a();
        }
    }
}
