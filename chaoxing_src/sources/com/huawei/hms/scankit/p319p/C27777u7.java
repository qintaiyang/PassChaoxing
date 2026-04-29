package com.huawei.hms.scankit.p319p;

import android.text.TextUtils;
import anet.channel.util.HttpConstant;
import com.huawei.hms.p317ml.scan.HmsScan;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.u7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27777u7 extends AbstractC27767t6 {

    /* renamed from: b */
    private static final Pattern f104781b = Pattern.compile("(?:uri|url):([\\s\\S]*)", 2);

    /* renamed from: c */
    private static final Pattern f104782c = Pattern.compile("(?:http:/?(?!/)|http//)([\\s\\S]+)", 2);

    @Override // com.huawei.hms.scankit.p319p.AbstractC27767t6
    /* renamed from: b */
    public HmsScan mo111139b(C27758s6 c27758s6) {
        String strM112118a = AbstractC27767t6.m112118a(c27758s6);
        if (TextUtils.isEmpty(strM112118a) || !f104781b.matcher(strM112118a).matches()) {
            return null;
        }
        String strSubstring = strM112118a.substring(4);
        Matcher matcher = f104782c.matcher(strSubstring);
        if (matcher.matches()) {
            strSubstring = strSubstring.substring(0, 4) + HttpConstant.SCHEME_SPLIT + matcher.group(1);
        }
        return new HmsScan(c27758s6.m112045k(), AbstractC27767t6.m112117a(c27758s6.m112036c()), AbstractC27767t6.m112119a(strSubstring), HmsScan.URL_FORM, c27758s6.m112043i(), AbstractC27767t6.m112120a(c27758s6.m112044j()), null, new C27821z6(new HmsScan.LinkUrl("", "")));
    }
}
