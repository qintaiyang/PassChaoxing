package p774n2;

import com.alipay.sdk.app.EnumC4499c;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p056c2.C3086a;
import p056c2.C3087b;
import p731l2.C37307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n2.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37853i {

    /* renamed from: a */
    public static final String f139777a = "resultStatus";

    /* renamed from: b */
    public static final String f139778b = "memo";

    /* renamed from: c */
    public static final String f139779c = "result";

    /* renamed from: a */
    public static String m155723a(String str, String str2) {
        try {
            Matcher matcher = Pattern.compile("(^|;)" + str2 + "=\\{([^}]*?)\\}").matcher(str);
            return matcher.find() ? matcher.group(2) : "?";
        } catch (Throwable th2) {
            C37848d.m155690e(th2);
            return "?";
        }
    }

    /* renamed from: b */
    public static Map<String, String> m155724b() {
        EnumC4499c enumC4499cM12022b = EnumC4499c.m12022b(EnumC4499c.CANCELED.m12026b());
        HashMap map = new HashMap();
        map.put(f139777a, Integer.toString(enumC4499cM12022b.m12026b()));
        map.put(f139778b, enumC4499cM12022b.m12023a());
        map.put("result", "");
        return map;
    }

    /* renamed from: c */
    public static Map<String, String> m155725c(String str) {
        String[] strArrSplit = str.split(";");
        HashMap map = new HashMap();
        for (String str2 : strArrSplit) {
            String strSubstring = str2.substring(0, str2.indexOf("={"));
            map.put(strSubstring, m155727e(str2, strSubstring));
        }
        return map;
    }

    /* renamed from: e */
    public static String m155727e(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf(C37850f.f139769d));
    }

    /* renamed from: d */
    public static Map<String, String> m155726d(C37307a c37307a, String str) {
        Map<String, String> mapM155724b = m155724b();
        try {
            return m155725c(str);
        } catch (Throwable th2) {
            C3086a.m4971e(c37307a, C3087b.f3582l, C3087b.f3594r, th2);
            return mapM155724b;
        }
    }
}
