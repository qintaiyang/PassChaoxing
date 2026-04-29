package com.huawei.hms.scankit.p319p;

import com.huawei.hms.p317ml.scan.HmsScan;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.y6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27812y6 {
    /* renamed from: a */
    public static HmsScan m112431a(C27758s6 c27758s6) {
        HmsScan hmsScanM112187a;
        if (c27758s6 == null) {
            return null;
        }
        return (!C27746r3.f104636f || (hmsScanM112187a = C27784v5.m112187a(c27758s6)) == null) ? new HmsScan(c27758s6.m112045k(), AbstractC27767t6.m112117a(c27758s6.m112036c()), c27758s6.m112045k(), HmsScan.PURE_TEXT_FORM, c27758s6.m112043i(), AbstractC27767t6.m112120a(c27758s6.m112044j()), null, null).setZoomValue(c27758s6.m112046l()) : hmsScanM112187a;
    }

    /* renamed from: a */
    public static HmsScan[] m112432a(C27758s6[] c27758s6Arr) {
        if (c27758s6Arr != null && c27758s6Arr.length > 0) {
            HmsScan[] hmsScanArr = new HmsScan[c27758s6Arr.length];
            for (int i11 = 0; i11 < c27758s6Arr.length; i11++) {
                hmsScanArr[i11] = m112431a(c27758s6Arr[i11]);
            }
            return hmsScanArr;
        }
        return new HmsScan[0];
    }
}
