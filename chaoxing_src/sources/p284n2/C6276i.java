package p284n2;

import com.alipay.sdk.app.EnumC3973c;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p026c2.C2655a;
import p026c2.C2656b;
import p264l2.C6120a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n2.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6276i {

    /* renamed from: a */
    public static final String f19318a = "resultStatus";

    /* renamed from: b */
    public static final String f19319b = "memo";

    /* renamed from: c */
    public static final String f19320c = "result";

    /* renamed from: a */
    public static String m20911a(String str, String str2) {
        try {
            Matcher matcher = Pattern.compile("(^|;)" + str2 + "=\\{([^}]*?)\\}").matcher(str);
            return matcher.find() ? matcher.group(2) : "?";
        } catch (Throwable th) {
            C6271d.m20878e(th);
            return "?";
        }
    }

    /* renamed from: b */
    public static Map<String, String> m20912b() {
        EnumC3973c enumC3973cM8740b = EnumC3973c.m8740b(EnumC3973c.CANCELED.m8744b());
        HashMap map = new HashMap();
        map.put(f19318a, Integer.toString(enumC3973cM8740b.m8744b()));
        map.put(f19319b, enumC3973cM8740b.m8741a());
        map.put(f19320c, "");
        return map;
    }

    /* renamed from: c */
    public static Map<String, String> m20913c(String str) {
        String[] strArrSplit = str.split(C6273f.f19308b);
        HashMap map = new HashMap();
        for (String str2 : strArrSplit) {
            String strSubstring = str2.substring(0, str2.indexOf("={"));
            map.put(strSubstring, m20915e(str2, strSubstring));
        }
        return map;
    }

    /* renamed from: e */
    public static String m20915e(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf(C6273f.f19310d));
    }

    /* renamed from: d */
    public static Map<String, String> m20914d(C6120a c6120a, String str) {
        Map<String, String> mapM20912b = m20912b();
        try {
            return m20913c(str);
        } catch (Throwable th) {
            C2655a.m2065e(c6120a, C2656b.f2125l, C2656b.f2137r, th);
            return mapM20912b;
        }
    }
}
