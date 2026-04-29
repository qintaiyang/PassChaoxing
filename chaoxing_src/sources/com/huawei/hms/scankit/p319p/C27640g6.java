package com.huawei.hms.scankit.p319p;

import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.p317ml.scan.HmsScanBase;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.g6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27640g6 extends AbstractC27767t6 {

    /* renamed from: b */
    private static final Pattern f104206b = Pattern.compile("\\d+");

    /* renamed from: a */
    public static boolean m111375a(CharSequence charSequence, int i11) {
        return charSequence != null && i11 > 0 && i11 == charSequence.length() && f104206b.matcher(charSequence).matches();
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27767t6
    /* renamed from: b */
    public HmsScan mo111139b(C27758s6 c27758s6) {
        int iM112117a = AbstractC27767t6.m112117a(c27758s6.m112036c());
        if (iM112117a != HmsScanBase.EAN13_SCAN_TYPE && iM112117a != HmsScanBase.EAN8_SCAN_TYPE && iM112117a != HmsScanBase.UPCCODE_A_SCAN_TYPE && iM112117a != HmsScanBase.UPCCODE_E_SCAN_TYPE) {
            return null;
        }
        String strM112118a = AbstractC27767t6.m112118a(c27758s6);
        if (!m111375a(strM112118a, strM112118a.length())) {
            return null;
        }
        return new HmsScan(strM112118a, AbstractC27767t6.m112117a(c27758s6.m112036c()), strM112118a, HmsScan.ARTICLE_NUMBER_FORM, c27758s6.m112043i(), AbstractC27767t6.m112120a(c27758s6.m112044j()), null, null);
    }
}
