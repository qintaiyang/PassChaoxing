package p963tb;

import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.study.account.old.C24100a;
import com.fanzhou.util.C26115u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tb.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40267b {

    /* renamed from: a */
    public static String f146611a = "http://mooc.chaoxing.com/";

    /* renamed from: b */
    public static String f146612b = "https://study-api.chaoxing.com/";

    /* renamed from: c */
    public static String f146613c = "https://robot.chaoxing.com/";

    /* renamed from: d */
    public static String f146614d = "https://mooc1-api.chaoxing.com/";

    /* renamed from: e */
    public static int f146615e = 0;

    /* renamed from: f */
    public static String f146616f = "http://course.fanya.chaoxing.com/";

    /* renamed from: g */
    public static String f146617g = "https://passport2-api.chaoxing.com/";

    /* renamed from: h */
    public static String f146618h = "https://detect.chaoxing.com/";

    /* renamed from: i */
    public static String f146619i = "https://fystat-ans.chaoxing.com/";

    /* renamed from: j */
    public static String f146620j = "https://fanyappfy.chaoxing.com/";

    /* renamed from: k */
    public static String f146621k = "https://mobilelearn.chaoxing.com/";

    /* renamed from: l */
    public static String f146622l = "https://x.chaoxing.com/";

    /* renamed from: m */
    public static String f146623m = "https://v0.chaoxing.com/";

    /* renamed from: n */
    public static String f146624n = "https://v1.chaoxing.com/";

    /* renamed from: o */
    public static String f146625o = "https://study-api.chaoxing.com/";

    /* renamed from: p */
    public static String f146626p = "chaoxing.com";

    /* renamed from: q */
    public static final String f146627q = "https://yz4.chaoxing.com/";

    /* renamed from: r */
    public static final String f146628r = "https://3wfy-ans.chaoxing.com/";

    /* renamed from: s */
    public static String f146629s = "https://mooc2-ans.chaoxing.com/";

    /* renamed from: t */
    public static String f146630t = "https://stat2-ans.chaoxing.com/";

    /* renamed from: u */
    public static String f146631u = "https://uc.chaoxing.com/";

    /* renamed from: v */
    public static String f146632v = "https://s99.ananas.chaoxing.com/";

    /* renamed from: w */
    public static String f146633w = "https://mooc-import-export-ans.chaoxing.com/";

    /* renamed from: b */
    public static void m163477b(String courseDomain, String fanyaAppDomin, String moocDomain, String passport2Domain, String statisticalWebDomain, String studyStatisticalDomain) {
        m163478c(false, courseDomain, fanyaAppDomin, moocDomain, passport2Domain, statisticalWebDomain, studyStatisticalDomain);
    }

    /* renamed from: c */
    public static void m163478c(boolean z11, String str, String str2, String str3, String str4, String str5, String str6) {
        f146615e = z11 ? 1 : 0;
        m163476a(str);
        m163479d(str2);
        m163480e(str3);
        m163481f(str4);
        m163482g(str6);
    }

    /* renamed from: a */
    public static void m163476a(String courseDomain) {
        if (!C26115u.m106829l(courseDomain)) {
            f146616f = courseDomain + "/";
            return;
        }
        f146616f = "http://course.fanya.chaoxing.com/";
    }

    /* renamed from: d */
    public static void m163479d(String fanyaAppDomain) {
        if (!C26115u.m106829l(fanyaAppDomain)) {
            f146620j = fanyaAppDomain + "/";
            return;
        }
        f146620j = "https://fanyappfy.chaoxing.com/";
    }

    /* renamed from: e */
    public static void m163480e(String moocDomain) {
        if (!C26115u.m106829l(moocDomain)) {
            f146614d = moocDomain + "/";
            int iIndexOf = moocDomain.indexOf(C3734b.f7400h);
            if (iIndexOf > -1) {
                String strSubstring = moocDomain.substring(iIndexOf + 1);
                f146626p = strSubstring;
                int iIndexOf2 = strSubstring.indexOf("/");
                if (iIndexOf2 > -1) {
                    f146626p = f146626p.substring(0, iIndexOf2);
                    return;
                }
                return;
            }
            return;
        }
        f146614d = "https://mooc1-api.chaoxing.com/";
        f146626p = C24100a.f90677c;
    }

    /* renamed from: f */
    public static void m163481f(String passport2Domain) {
        if (!C26115u.m106829l(passport2Domain)) {
            f146617g = passport2Domain + "/";
            return;
        }
        f146617g = "https://passport2-api.chaoxing.com/";
    }

    /* renamed from: g */
    public static void m163482g(String studyStatisticalDomain) {
        if (!C26115u.m106829l(studyStatisticalDomain)) {
            f146619i = studyStatisticalDomain + "/";
            return;
        }
        f146619i = C21883s.f80771i;
    }
}
