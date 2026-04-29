package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.EnumMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.m8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27702m8 implements InterfaceC27720o6 {

    /* renamed from: a */
    private Map<EnumC27685l1, Object> f104471a = new EnumMap(EnumC27685l1.class);

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27720o6
    /* renamed from: a */
    public C27758s6 mo111040a(C27723p c27723p, Map<EnumC27685l1, ?> map) throws C27573a {
        C27627f3[] c27627f3ArrM111386a = new C27646h2(c27723p.m111811b()).m111386a(map);
        int length = c27627f3ArrM111386a.length;
        C27758s6 c27758s6 = null;
        if (length > 10) {
            return null;
        }
        int i11 = 3;
        if (length != 3) {
            int i12 = 0;
            while (i12 <= length - 3) {
                int i13 = i12 + 1;
                int i14 = i13;
                while (i14 <= length - 2) {
                    int i15 = i14 + 1;
                    int i16 = i15;
                    while (i16 <= length - 1) {
                        C27627f3 c27627f3 = c27627f3ArrM111386a[i12];
                        C27627f3 c27627f32 = c27627f3ArrM111386a[i14];
                        C27627f3 c27627f33 = c27627f3ArrM111386a[i16];
                        C27758s6 c27758s62 = c27758s6;
                        C27627f3[] c27627f3Arr = new C27627f3[i11];
                        c27627f3Arr[0] = c27627f3;
                        c27627f3Arr[1] = c27627f32;
                        c27627f3Arr[2] = c27627f33;
                        int[] iArr = {i12, i14, i16};
                        C27776u6.m112151a(c27627f3Arr);
                        if (C27646h2.m111383a(c27627f3Arr[0], c27627f3Arr[1], c27627f3Arr[2]) && !C27646h2.m111384a(c27627f3Arr, c27627f3ArrM111386a, iArr)) {
                            return m111702a(c27627f3ArrM111386a[i12], c27627f3ArrM111386a[i14], c27627f3ArrM111386a[i16]);
                        }
                        i16++;
                        c27758s6 = c27758s62;
                        i11 = 3;
                    }
                    i14 = i15;
                }
                i12 = i13;
            }
        } else if (C27646h2.m111383a(c27627f3ArrM111386a[0], c27627f3ArrM111386a[1], c27627f3ArrM111386a[2])) {
            return m111702a(c27627f3ArrM111386a[0], c27627f3ArrM111386a[1], c27627f3ArrM111386a[2]);
        }
        return c27758s6;
    }

    /* renamed from: a */
    private C27758s6 m111702a(C27627f3 c27627f3, C27627f3 c27627f32, C27627f3 c27627f33) {
        return new C27758s6("WXCODE_TEXT", null, new C27776u6[]{new C27776u6(c27627f3.m112153b(), c27627f3.m112154c()), new C27776u6(c27627f32.m112153b(), c27627f32.m112154c()), new C27776u6(c27627f33.m112153b(), c27627f33.m112154c())}, BarcodeFormat.WXCODE);
    }
}
