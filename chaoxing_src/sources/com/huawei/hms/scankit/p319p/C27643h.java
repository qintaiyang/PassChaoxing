package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27643h implements InterfaceC27720o6 {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0070 A[LOOP:0: B:31:0x006e->B:32:0x0070, LOOP_END] */
    @Override // com.huawei.hms.scankit.p319p.InterfaceC27720o6
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C27758s6 mo111040a(C27723p c27723p, Map<EnumC27685l1, ?> map) throws C27573a {
        C27776u6[] c27776u6ArrM111542d;
        C27776u6[] c27776u6ArrM111542d2;
        C27573a c27573a;
        C27776u6[] c27776u6Arr;
        InterfaceC27785v6 interfaceC27785v6;
        C27633g c27633gM111168a;
        C27596c2 c27596c2 = new C27596c2(c27723p.m111811b());
        C27789w1 c27789w1M111999a = null;
        try {
            c27633gM111168a = c27596c2.m111168a(false);
            c27776u6ArrM111542d = c27633gM111168a.m111542d();
        } catch (C27573a e11) {
            e = e11;
            c27776u6ArrM111542d = null;
        }
        try {
            c27776u6ArrM111542d2 = c27776u6ArrM111542d;
            c27573a = null;
            c27789w1M111999a = new C27753s1().m111999a(c27633gM111168a, map);
        } catch (C27573a e12) {
            e = e12;
            c27776u6ArrM111542d2 = c27776u6ArrM111542d;
            c27573a = e;
            if (c27789w1M111999a == null) {
            }
            c27776u6Arr = c27776u6ArrM111542d2;
            if (map != null) {
                while (i < r0) {
                }
            }
            return new C27758s6(c27789w1M111999a.m112204d(), c27789w1M111999a.m112203c(), c27789w1M111999a.m112197a(), c27776u6Arr, BarcodeFormat.AZTEC, System.currentTimeMillis());
        }
        if (c27789w1M111999a == null) {
            try {
                C27633g c27633gM111168a2 = c27596c2.m111168a(true);
                c27776u6ArrM111542d2 = c27633gM111168a2.m111542d();
                c27789w1M111999a = new C27753s1().m111999a(c27633gM111168a2, map);
            } catch (C27573a e13) {
                if (c27776u6ArrM111542d2 != null && !C27746r3.f104633c) {
                    return new C27758s6(null, null, 0, (C27776u6[]) c27776u6ArrM111542d2.clone(), BarcodeFormat.AZTEC, System.currentTimeMillis());
                }
                if (c27573a != null) {
                    throw c27573a;
                }
                throw e13;
            }
        }
        c27776u6Arr = c27776u6ArrM111542d2;
        if (map != null && (interfaceC27785v6 = (InterfaceC27785v6) map.get(EnumC27685l1.f104406j)) != null && c27776u6Arr != null) {
            for (C27776u6 c27776u6 : c27776u6Arr) {
                interfaceC27785v6.mo110856a(c27776u6);
            }
        }
        return new C27758s6(c27789w1M111999a.m112204d(), c27789w1M111999a.m112203c(), c27789w1M111999a.m112197a(), c27776u6Arr, BarcodeFormat.AZTEC, System.currentTimeMillis());
    }
}
