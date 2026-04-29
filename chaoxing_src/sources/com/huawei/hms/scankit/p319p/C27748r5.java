package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.r5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27748r5 implements InterfaceC27720o6 {

    /* renamed from: a */
    private static final C27758s6[] f104657a = new C27758s6[0];

    /* renamed from: b */
    private static int m111963b(C27776u6 c27776u6, C27776u6 c27776u62) {
        if (c27776u6 == null || c27776u62 == null) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.abs(c27776u6.m112153b() - c27776u62.m112153b());
    }

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27720o6
    /* renamed from: a */
    public C27758s6 mo111040a(C27723p c27723p, Map<EnumC27685l1, ?> map) throws C27573a {
        C27758s6 c27758s6;
        C27758s6[] c27758s6ArrM111962a = m111962a(c27723p, map, false);
        if (c27758s6ArrM111962a.length == 0 || (c27758s6 = c27758s6ArrM111962a[0]) == null) {
            throw C27573a.m110993a();
        }
        return c27758s6;
    }

    /* renamed from: b */
    private static int m111964b(C27776u6[] c27776u6Arr) {
        return Math.min(Math.min(m111963b(c27776u6Arr[0], c27776u6Arr[4]), (m111963b(c27776u6Arr[6], c27776u6Arr[2]) * 17) / 18), Math.min(m111963b(c27776u6Arr[1], c27776u6Arr[5]), (m111963b(c27776u6Arr[7], c27776u6Arr[3]) * 17) / 18));
    }

    /* renamed from: a */
    private static C27758s6[] m111962a(C27723p c27723p, Map<EnumC27685l1, ?> map, boolean z11) throws C27573a {
        ArrayList arrayList = new ArrayList();
        C27719o5 c27719o5M111326a = C27626f2.m111326a(c27723p, map, z11);
        for (C27776u6[] c27776u6Arr : c27719o5M111326a.m111797b()) {
            C27789w1 c27789w1M112101a = C27766t5.m112101a(c27719o5M111326a.m111796a(), c27776u6Arr[4], c27776u6Arr[5], c27776u6Arr[6], c27776u6Arr[7], m111964b(c27776u6Arr), m111961a(c27776u6Arr), map);
            if (C27626f2.m111330a()) {
                for (int i11 = 0; i11 < c27776u6Arr.length; i11++) {
                    if (c27776u6Arr[i11] != null) {
                        c27776u6Arr[i11] = new C27776u6((c27723p.m111814e() - 1) - c27776u6Arr[i11].m112153b(), (c27723p.m111812c() - 1) - c27776u6Arr[i11].m112154c());
                    }
                }
            }
            if (c27776u6Arr.length == 8) {
                C27776u6 c27776u6 = c27776u6Arr[0];
                if (c27776u6 == null && c27776u6Arr[1] == null && c27776u6Arr[4] == null && c27776u6Arr[5] == null) {
                    c27776u6Arr[0] = c27776u6Arr[6];
                    c27776u6Arr[1] = c27776u6Arr[7];
                    c27776u6Arr[4] = c27776u6Arr[2];
                    c27776u6Arr[5] = c27776u6Arr[3];
                } else if (c27776u6Arr[2] == null && c27776u6Arr[3] == null && c27776u6Arr[6] == null && c27776u6Arr[7] == null) {
                    c27776u6Arr[2] = c27776u6Arr[4];
                    c27776u6Arr[3] = c27776u6Arr[5];
                    c27776u6Arr[6] = c27776u6;
                    c27776u6Arr[7] = c27776u6Arr[1];
                }
                arrayList.add(new C27758s6(c27789w1M112101a.m112204d(), c27789w1M112101a.m112203c(), c27776u6Arr, BarcodeFormat.PDF_417));
            } else {
                throw C27573a.m110994a("pdf417 points size incorrect!");
            }
        }
        return (C27758s6[]) arrayList.toArray(f104657a);
    }

    /* renamed from: a */
    private static int m111960a(C27776u6 c27776u6, C27776u6 c27776u62) {
        if (c27776u6 == null || c27776u62 == null) {
            return 0;
        }
        return (int) Math.abs(c27776u6.m112153b() - c27776u62.m112153b());
    }

    /* renamed from: a */
    private static int m111961a(C27776u6[] c27776u6Arr) {
        return Math.max(Math.max(m111960a(c27776u6Arr[0], c27776u6Arr[4]), (m111960a(c27776u6Arr[6], c27776u6Arr[2]) * 17) / 18), Math.max(m111960a(c27776u6Arr[1], c27776u6Arr[5]), (m111960a(c27776u6Arr[7], c27776u6Arr[3]) * 17) / 18));
    }
}
