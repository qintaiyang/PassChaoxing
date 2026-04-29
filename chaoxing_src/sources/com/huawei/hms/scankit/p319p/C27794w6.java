package com.huawei.hms.scankit.p319p;

import android.text.TextUtils;
import com.huawei.hms.p317ml.scan.HmsScan;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.w6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27794w6 extends AbstractC27767t6 {

    /* renamed from: b */
    private static final Pattern f104892b = Pattern.compile("(?:mmsto|smsto):([\\s\\S]+)", 2);

    @Override // com.huawei.hms.scankit.p319p.AbstractC27767t6
    /* renamed from: b */
    public HmsScan mo111139b(C27758s6 c27758s6) {
        String strSubstring;
        String strSubstring2;
        String str;
        String strM112118a = AbstractC27767t6.m112118a(c27758s6);
        if (TextUtils.isEmpty(strM112118a) || !f104892b.matcher(strM112118a).matches()) {
            return null;
        }
        String strSubstring3 = strM112118a.substring(6);
        int iIndexOf = strSubstring3.indexOf(58);
        if (iIndexOf >= 0) {
            strSubstring = strSubstring3.substring(0, iIndexOf);
            strSubstring2 = strSubstring3.substring(iIndexOf + 1);
        } else {
            strSubstring = strSubstring3;
            strSubstring2 = "";
        }
        if (strSubstring2.isEmpty()) {
            str = strSubstring;
        } else {
            str = strSubstring + "\n" + strSubstring2;
        }
        return new HmsScan(c27758s6.m112045k(), AbstractC27767t6.m112117a(c27758s6.m112036c()), str, HmsScan.SMS_FORM, c27758s6.m112043i(), AbstractC27767t6.m112120a(c27758s6.m112044j()), null, new C27821z6(new HmsScan.SmsContent(strSubstring2, strSubstring)));
    }
}
