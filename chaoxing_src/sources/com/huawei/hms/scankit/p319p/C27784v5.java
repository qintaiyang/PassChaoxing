package com.huawei.hms.scankit.p319p;

import com.huawei.hms.p317ml.scan.HmsScan;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.v5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27784v5 {

    /* renamed from: a */
    private static final AbstractC27767t6[] f104818a = {new C27763t2(), new C27708n4(), new C27631f7(), new C27794w6(), new C27682k8(), new C27814z(), new C27804x7(), new C27813y7(), new C27764t3(), new C27777u7(), new C27738q4(), new C27796x(), new C27593c(), new C27658i4(), new C27640g6(), new C27706n2()};

    /* renamed from: a */
    public static HmsScan m112187a(C27758s6 c27758s6) {
        if (c27758s6 == null) {
            return null;
        }
        for (AbstractC27767t6 abstractC27767t6 : f104818a) {
            HmsScan hmsScanMo111139b = abstractC27767t6.mo111139b(c27758s6);
            if (hmsScanMo111139b != null) {
                return hmsScanMo111139b;
            }
        }
        return null;
    }
}
