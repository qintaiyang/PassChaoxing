package com.huawei.hms.scankit.p319p;

import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.t1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27762t1 {

    /* renamed from: b */
    private C27822z7 f104725b = null;

    /* renamed from: a */
    private final C27730p6 f104724a = new C27730p6(C27717o3.f104550m);

    /* renamed from: a */
    public C27789w1 m112071a(C27751s c27751s, Map<EnumC27685l1, ?> map) throws C27573a {
        C27778v c27778v = new C27778v(c27751s);
        C27822z7 c27822z7M112166a = c27778v.m112166a();
        this.f104725b = c27822z7M112166a;
        C27615e1[] c27615e1ArrM111278a = C27615e1.m111278a(c27778v.m112167b(), c27822z7M112166a);
        int iM111280b = 0;
        for (C27615e1 c27615e1 : c27615e1ArrM111278a) {
            iM111280b += c27615e1.m111280b();
        }
        byte[] bArr = new byte[iM111280b];
        int length = c27615e1ArrM111278a.length;
        for (int i11 = 0; i11 < length; i11++) {
            C27615e1 c27615e12 = c27615e1ArrM111278a[i11];
            byte[] bArrM111279a = c27615e12.m111279a();
            int iM111280b2 = c27615e12.m111280b();
            m112070a(bArrM111279a, iM111280b2);
            for (int i12 = 0; i12 < iM111280b2; i12++) {
                bArr[(i12 * length) + i11] = bArrM111279a[i12];
            }
        }
        return C27715o1.m111765a(bArr, map);
    }

    /* renamed from: a */
    private void m112070a(byte[] bArr, int i11) throws C27573a {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = bArr[i12] & 255;
        }
        try {
            this.f104724a.m111856a(iArr, bArr.length - i11);
            for (int i13 = 0; i13 < i11; i13++) {
                bArr[i13] = (byte) iArr[i13];
            }
        } catch (C27573a unused) {
            throw C27573a.m110993a();
        }
    }

    /* renamed from: a */
    public C27822z7 m112072a() {
        return this.f104725b;
    }
}
