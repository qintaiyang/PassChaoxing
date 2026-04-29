package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.h1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27645h1 implements InterfaceC27720o6 {

    /* renamed from: b */
    private static final C27776u6[] f104225b = new C27776u6[0];

    /* renamed from: a */
    private final C27762t1 f104226a = new C27762t1();

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27720o6
    /* renamed from: a */
    public C27758s6 mo111040a(C27723p c27723p, Map<EnumC27685l1, ?> map) throws C27573a {
        C27666j2 c27666j2M111214a = new C27606d2(c27723p.m111811b()).m111214a();
        try {
            C27789w1 c27789w1M112071a = this.f104226a.m112071a(c27666j2M111214a.m111539a(), map);
            return new C27758s6(c27789w1M112071a.m112204d(), c27789w1M112071a.m112203c(), c27666j2M111214a.m111542d(), BarcodeFormat.DATA_MATRIX);
        } catch (C27573a e11) {
            if (c27666j2M111214a.m111542d() == null || C27746r3.f104633c) {
                throw e11;
            }
            double dSqrt = Math.sqrt(Math.pow(c27666j2M111214a.m111542d()[0].m112153b() - c27666j2M111214a.m111542d()[1].m112153b(), 2.0d) + Math.pow(c27666j2M111214a.m111542d()[0].m112154c() - c27666j2M111214a.m111542d()[1].m112154c(), 2.0d));
            double dSqrt2 = Math.sqrt(Math.pow(c27666j2M111214a.m111542d()[0].m112153b() - c27666j2M111214a.m111542d()[3].m112153b(), 2.0d) + Math.pow(c27666j2M111214a.m111542d()[0].m112154c() - c27666j2M111214a.m111542d()[3].m112154c(), 2.0d));
            if (this.f104226a.m112072a() == null || Math.abs(dSqrt - dSqrt2) / dSqrt >= 0.1d) {
                throw e11;
            }
            return new C27758s6(null, null, c27666j2M111214a.m111542d(), BarcodeFormat.DATA_MATRIX);
        }
    }
}
