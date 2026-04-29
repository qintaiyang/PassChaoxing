package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.EnumMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.z3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27818z3 implements InterfaceC27720o6 {

    /* renamed from: a */
    private Map<EnumC27685l1, Object> f104971a = new EnumMap(EnumC27685l1.class);

    /* renamed from: b */
    private final C27771u1 f104972b = new C27771u1();

    /* renamed from: a */
    private C27758s6 m112458a(int i11, C27616e2 c27616e2, Map<EnumC27685l1, ?> map) throws C27573a {
        int i12 = 1;
        int iMax = Math.max(1, i11 - 2);
        int iMin = Math.min(6, i11 + 2);
        int iMax2 = Math.max(Math.abs(i11 - iMax), Math.abs(i11 - iMin));
        int i13 = 0;
        C27666j2 c27666j2M111288a = null;
        while (i13 <= iMax2 * 2) {
            i11 += i13 * i12;
            if (i11 >= iMax && i11 <= iMin) {
                try {
                    c27666j2M111288a = c27616e2.m111288a(i11);
                    C27789w1 c27789w1M112132a = this.f104972b.m112132a(c27666j2M111288a.m111539a(), map);
                    if (c27789w1M112132a.m112204d() != null) {
                        return new C27758s6(c27789w1M112132a.m112204d(), c27789w1M112132a.m112203c(), c27666j2M111288a.m111542d(), BarcodeFormat.HARMONY_CODE);
                    }
                    continue;
                } catch (C27573a unused) {
                    continue;
                }
            }
            i13++;
            i12 *= -1;
        }
        if (c27666j2M111288a == null || c27666j2M111288a.m111542d().length <= 3) {
            return null;
        }
        return new C27758s6(null, null, c27666j2M111288a.m111542d(), BarcodeFormat.HARMONY_CODE);
    }

    /* renamed from: a */
    private C27758s6 m112457a(int i11, int i12, C27637g3[] c27637g3Arr, C27616e2 c27616e2, Map<EnumC27685l1, ?> map) throws C27573a {
        float fM112153b;
        float fM112154c;
        float fMax;
        float fMax2;
        char c11 = 0;
        int i13 = 0;
        while (i13 <= i11 - 2) {
            int i14 = i13 + 1;
            int i15 = i14;
            while (i15 <= i11 - 1) {
                int i16 = i15 + 1;
                int i17 = i16;
                while (i17 <= i11) {
                    int i18 = i11;
                    while (i18 < i12) {
                        C27637g3 c27637g3 = c27637g3Arr[i13];
                        C27637g3 c27637g32 = c27637g3Arr[i15];
                        C27637g3 c27637g33 = c27637g3Arr[i17];
                        C27637g3[] c27637g3Arr2 = new C27637g3[3];
                        c27637g3Arr2[c11] = c27637g3;
                        c27637g3Arr2[1] = c27637g32;
                        c27637g3Arr2[2] = c27637g33;
                        C27776u6.m112151a(c27637g3Arr2);
                        C27637g3 c27637g34 = c27637g3Arr[i18];
                        try {
                            fM112153b = (c27637g3Arr2[2].m112153b() - c27637g3Arr2[1].m112153b()) + c27637g3Arr2[c11].m112153b();
                            fM112154c = (c27637g3Arr2[2].m112154c() - c27637g3Arr2[1].m112154c()) + c27637g3Arr2[c11].m112154c();
                            try {
                                fMax = Math.max(Math.abs(c27637g3Arr2[1].m112153b() - c27637g3Arr2[c11].m112153b()), Math.abs(c27637g3Arr2[1].m112153b() - c27637g3Arr2[2].m112153b()));
                                fMax2 = Math.max(Math.abs(c27637g3Arr2[1].m112154c() - c27637g3Arr2[0].m112154c()), Math.abs(c27637g3Arr2[1].m112154c() - c27637g3Arr2[2].m112154c()));
                            } catch (C27573a unused) {
                            }
                        } catch (C27573a unused2) {
                        }
                        if (Math.abs(fM112153b - c27637g34.m112153b()) < fMax / 2.0f && Math.abs(fM112154c - c27637g34.m112154c()) < fMax2 / 2.0f) {
                            try {
                                C27758s6 c27758s6M112458a = m112458a(c27616e2.m111287a(c27637g3Arr2, c27637g34), c27616e2, map);
                                if (c27758s6M112458a != null) {
                                    return c27758s6M112458a;
                                }
                            } catch (C27573a unused3) {
                                continue;
                            }
                        }
                        i18++;
                        c11 = 0;
                    }
                    i17++;
                    c11 = 0;
                }
                i15 = i16;
            }
            i13 = i14;
        }
        throw C27573a.m110993a();
    }

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27720o6
    /* renamed from: a */
    public C27758s6 mo111040a(C27723p c27723p, Map<EnumC27685l1, ?> map) throws C27573a {
        C27616e2 c27616e2 = new C27616e2(c27723p.m111811b());
        C27637g3[] c27637g3ArrM111289a = c27616e2.m111289a(map);
        int length = c27637g3ArrM111289a.length;
        if (length == 3) {
            C27776u6.m112151a(c27637g3ArrM111289a);
            C27758s6 c27758s6M112458a = m112458a(c27616e2.m111287a(c27637g3ArrM111289a, null), c27616e2, map);
            if (c27758s6M112458a != null) {
                return c27758s6M112458a;
            }
        } else {
            if (length == 4) {
                C27637g3[] c27637g3Arr = new C27637g3[3];
                for (int i11 = 0; i11 < 3; i11++) {
                    c27637g3Arr[i11] = c27637g3ArrM111289a[i11];
                }
                C27776u6.m112151a(c27637g3Arr);
                C27758s6 c27758s6M112458a2 = m112458a(c27616e2.m111287a(c27637g3Arr, c27637g3ArrM111289a[3]), c27616e2, map);
                if (c27758s6M112458a2 != null) {
                    return c27758s6M112458a2;
                }
            } else {
                float fM111367e = ((c27637g3ArrM111289a[0].m111367e() + c27637g3ArrM111289a[1].m111367e()) + c27637g3ArrM111289a[2].m111367e()) / 3.0f;
                float fM111367e2 = c27637g3ArrM111289a[length - 1].m111367e();
                int i12 = length - 2;
                while (i12 > 2 && Math.abs(c27637g3ArrM111289a[i12].m111367e() - fM111367e) >= Math.abs(c27637g3ArrM111289a[i12].m111367e() - fM111367e2)) {
                    fM111367e2 = (((r6 - 1) * fM111367e2) + c27637g3ArrM111289a[i12].m111367e()) / (length - i12);
                    i12--;
                }
                return m112457a(i12, length, c27637g3ArrM111289a, c27616e2, map);
            }
        }
        throw C27573a.m110993a();
    }
}
