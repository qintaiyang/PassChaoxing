package com.huawei.hms.scankit.p319p;

import android.text.TextUtils;
import com.huawei.hms.p317ml.scan.HmsScan;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.t2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27763t2 extends AbstractC27767t6 {

    /* renamed from: b */
    private static final Pattern f104726b = Pattern.compile("(?:MATMSG:TO:|mailto:|SMTP:)([\\s\\S]+)", 2);

    /* renamed from: c */
    private static final Pattern f104727c = Pattern.compile("mailto:([\\s\\S]+)\\?subject=([\\s\\S]+)&body=([\\s\\S]+)", 2);

    /* renamed from: d */
    private static final Pattern f104728d = Pattern.compile("MATMSG:TO:([\\s\\S]+);SUB:([\\s\\S]+);BODY:([\\s\\S]+)", 2);

    /* renamed from: e */
    private static final Pattern f104729e = Pattern.compile("SMTP:([\\s\\S]+):([\\s\\S]+):([\\s\\S]+)", 2);

    /* renamed from: c */
    public static String m112073c(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27767t6
    /* renamed from: b */
    public HmsScan mo111139b(C27758s6 c27758s6) {
        Matcher matcher;
        Matcher matcher2;
        Matcher matcher3;
        String strGroup;
        String str;
        String strGroup2;
        String strGroup3;
        String strM112118a = AbstractC27767t6.m112118a(c27758s6);
        if (TextUtils.isEmpty(strM112118a) || !f104726b.matcher(strM112118a).matches()) {
            return null;
        }
        try {
            matcher = f104727c.matcher(strM112118a);
            matcher2 = f104728d.matcher(strM112118a);
            matcher3 = f104729e.matcher(strM112118a);
        } catch (RuntimeException | Exception unused) {
        }
        if (matcher.matches()) {
            strGroup3 = matcher.group(1);
            strGroup = matcher.group(2);
            strGroup2 = matcher.group(3);
        } else if (matcher2.matches()) {
            strGroup3 = matcher2.group(1);
            String strGroup4 = matcher2.group(2);
            String strGroup5 = matcher2.group(3);
            strGroup = strGroup4;
            strGroup2 = strGroup5;
        } else {
            if (matcher3.matches()) {
                String strGroup6 = matcher3.group(1);
                strGroup = matcher3.group(2);
                str = strGroup6;
                strGroup2 = matcher3.group(3);
                return new HmsScan(c27758s6.m112045k(), AbstractC27767t6.m112117a(c27758s6.m112036c()), str, HmsScan.EMAIL_CONTENT_FORM, c27758s6.m112043i(), AbstractC27767t6.m112120a(c27758s6.m112044j()), null, new C27821z6(new HmsScan.EmailContent(str, m112073c(strGroup), m112073c(strGroup2), HmsScan.EmailContent.OTHER_USE_TYPE)));
            }
            return null;
        }
        str = strGroup3;
        return new HmsScan(c27758s6.m112045k(), AbstractC27767t6.m112117a(c27758s6.m112036c()), str, HmsScan.EMAIL_CONTENT_FORM, c27758s6.m112043i(), AbstractC27767t6.m112120a(c27758s6.m112044j()), null, new C27821z6(new HmsScan.EmailContent(str, m112073c(strGroup), m112073c(strGroup2), HmsScan.EmailContent.OTHER_USE_TYPE)));
    }
}
