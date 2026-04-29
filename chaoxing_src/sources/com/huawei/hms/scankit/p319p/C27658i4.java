package com.huawei.hms.scankit.p319p;

import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.p317ml.scan.HmsScanBase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.i4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27658i4 extends AbstractC27767t6 {
    @Override // com.huawei.hms.scankit.p319p.AbstractC27767t6
    /* renamed from: b */
    public HmsScan mo111139b(C27758s6 c27758s6) {
        if (AbstractC27767t6.m112117a(c27758s6.m112036c()) != HmsScanBase.EAN13_SCAN_TYPE) {
            return null;
        }
        String strM112118a = AbstractC27767t6.m112118a(c27758s6);
        if (strM112118a.length() != 13) {
            return null;
        }
        if (!strM112118a.startsWith("978") && !strM112118a.startsWith("979")) {
            return null;
        }
        return new HmsScan(c27758s6.m112045k(), AbstractC27767t6.m112117a(c27758s6.m112036c()), strM112118a, HmsScan.ISBN_NUMBER_FORM, c27758s6.m112043i(), AbstractC27767t6.m112120a(c27758s6.m112044j()), null, null);
    }
}
