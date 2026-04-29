package com.huawei.hms.scankit.p319p;

import android.text.TextUtils;
import anet.channel.util.HttpConstant;
import com.huawei.hms.p317ml.scan.HmsScan;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27814z extends AbstractC27767t6 {

    /* renamed from: b */
    private static final Pattern f104957b = Pattern.compile("(?:MEBKM:)([\\s\\S]+)", 2);

    /* renamed from: c */
    private static final Pattern f104958c = Pattern.compile("(?:http:/?(?!/)|http//)([\\s\\S]+)", 2);

    /* renamed from: a */
    private static String m112436a(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (str2.startsWith(str)) {
                return AbstractC27767t6.m112121b(str2.substring(str.length()));
            }
        }
        return "";
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27767t6
    /* renamed from: b */
    public HmsScan mo111139b(C27758s6 c27758s6) {
        String strM112118a = AbstractC27767t6.m112118a(c27758s6);
        if (TextUtils.isEmpty(strM112118a)) {
            return null;
        }
        Matcher matcher = f104957b.matcher(strM112118a);
        if (!matcher.matches()) {
            return null;
        }
        String[] strArrSplit = matcher.group(1).split("(?<=(?<!\\\\)(?:\\\\\\\\){0,100});");
        String strM112436a = m112436a(strArrSplit, "TITLE:");
        String strM112119a = AbstractC27767t6.m112119a(m112436a(strArrSplit, "URL:"));
        if (strM112119a.length() == 0) {
            return null;
        }
        Matcher matcher2 = f104958c.matcher(strM112119a);
        if (matcher2.matches()) {
            strM112119a = strM112119a.substring(0, 4) + HttpConstant.SCHEME_SPLIT + matcher2.group(1);
        }
        String str = strM112119a;
        return new HmsScan(c27758s6.m112045k(), AbstractC27767t6.m112117a(c27758s6.m112036c()), str, HmsScan.URL_FORM, c27758s6.m112043i(), AbstractC27767t6.m112120a(c27758s6.m112044j()), null, new C27821z6(new HmsScan.LinkUrl(strM112436a, str)));
    }
}
