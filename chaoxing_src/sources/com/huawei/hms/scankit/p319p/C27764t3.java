package com.huawei.hms.scankit.p319p;

import anet.channel.util.HttpConstant;
import com.huawei.hms.p317ml.scan.HmsScan;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.t3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27764t3 extends AbstractC27767t6 {

    /* renamed from: b */
    private static final Pattern f104730b = Pattern.compile("(?:http:|http//|https://)([\\s\\S]+)", 2);

    /* renamed from: c */
    private static final Pattern f104731c = Pattern.compile("(?:http:/?(?!/)|http//)([\\s\\S]+)", 2);

    @Override // com.huawei.hms.scankit.p319p.AbstractC27767t6
    /* renamed from: b */
    public HmsScan mo111139b(C27758s6 c27758s6) {
        String strM112118a = AbstractC27767t6.m112118a(c27758s6);
        if (!f104730b.matcher(strM112118a).matches()) {
            return null;
        }
        Matcher matcher = f104731c.matcher(strM112118a);
        if (matcher.matches()) {
            strM112118a = strM112118a.substring(0, 4) + HttpConstant.SCHEME_SPLIT + matcher.group(1);
        }
        String strM112119a = AbstractC27767t6.m112119a(strM112118a);
        if (strM112119a.length() == 7) {
            return null;
        }
        return new HmsScan(c27758s6.m112045k(), AbstractC27767t6.m112117a(c27758s6.m112036c()), strM112119a, HmsScan.URL_FORM, c27758s6.m112043i(), AbstractC27767t6.m112120a(c27758s6.m112044j()), null, new C27821z6(new HmsScan.LinkUrl("", strM112119a)));
    }
}
