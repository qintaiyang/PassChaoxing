package com.huawei.hms.scankit.p319p;

import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.u1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27771u1 {

    /* renamed from: a */
    private final C27730p6 f104742a = new C27730p6(C27717o3.f104549l);

    /* renamed from: a */
    public C27789w1 m112132a(C27751s c27751s, Map<EnumC27685l1, ?> map) throws C27573a {
        C27760t c27760t = new C27760t(c27751s);
        try {
            try {
                return m112130a(c27760t, map);
            } catch (C27573a unused) {
                throw C27573a.m110993a();
            }
        } catch (C27573a unused2) {
            c27760t.m112062e();
            c27760t.m112058a(true);
            c27760t.m112061d();
            c27760t.m112060c();
            c27760t.m112057a();
            C27789w1 c27789w1M112130a = m112130a(c27760t, map);
            c27789w1M112130a.m112200a(new C27690l6(true));
            return c27789w1M112130a;
        }
    }

    /* renamed from: a */
    private C27789w1 m112130a(C27760t c27760t, Map<EnumC27685l1, ?> map) throws C27573a {
        C27582a8 c27582a8M112061d = c27760t.m112061d();
        EnumC27597c3 enumC27597c3M111677a = c27760t.m112060c().m111677a();
        C27595c1[] c27595c1ArrM111147a = C27595c1.m111147a(c27760t.m112059b(), c27582a8M112061d, enumC27597c3M111677a);
        int iM111149b = 0;
        for (C27595c1 c27595c1 : c27595c1ArrM111147a) {
            iM111149b += c27595c1.m111149b();
        }
        byte[] bArr = new byte[iM111149b];
        int i11 = 0;
        for (C27595c1 c27595c12 : c27595c1ArrM111147a) {
            byte[] bArrM111148a = c27595c12.m111148a();
            int iM111149b2 = c27595c12.m111149b();
            m112131a(bArrM111148a, iM111149b2);
            int i12 = 0;
            while (i12 < iM111149b2) {
                bArr[i11] = bArrM111148a[i12];
                i12++;
                i11++;
            }
        }
        return C27725p1.m111824a(bArr, c27582a8M112061d, enumC27597c3M111677a, map);
    }

    /* renamed from: a */
    private void m112131a(byte[] bArr, int i11) throws C27573a {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = bArr[i12] & 255;
        }
        try {
            this.f104742a.m111856a(iArr, bArr.length - i11);
            for (int i13 = 0; i13 < i11; i13++) {
                bArr[i13] = (byte) iArr[i13];
            }
        } catch (C27573a unused) {
            throw C27573a.m110993a();
        }
    }
}
