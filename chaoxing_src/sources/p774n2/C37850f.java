package p774n2;

import android.content.Context;
import android.text.TextUtils;
import p056c2.C3086a;
import p056c2.C3087b;
import p502d2.C32376a;
import p731l2.C37307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n2.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37850f {

    /* renamed from: a */
    public static final String f139766a = "pref_trade_token";

    /* renamed from: b */
    public static final String f139767b = ";";

    /* renamed from: c */
    public static final String f139768c = "result={";

    /* renamed from: d */
    public static final String f139769d = "}";

    /* renamed from: e */
    public static final String f139770e = "trade_token=\"";

    /* renamed from: f */
    public static final String f139771f = "\"";

    /* renamed from: g */
    public static final String f139772g = "trade_token=";

    /* renamed from: b */
    public static String m155713b(C37307a c37307a, Context context) {
        String strM155716b = C37851g.m155716b(c37307a, context, f139766a, "");
        C37848d.m155692g(C32376a.f125344x, "get trade token: " + strM155716b);
        return strM155716b;
    }

    /* renamed from: a */
    public static String m155712a(String str) {
        String strSubstring = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(";");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            if (strArrSplit[i11].startsWith(f139768c) && strArrSplit[i11].endsWith(f139769d)) {
                String[] strArrSplit2 = strArrSplit[i11].substring(8, r3.length() - 1).split("&");
                int i12 = 0;
                while (true) {
                    if (i12 >= strArrSplit2.length) {
                        break;
                    }
                    if (strArrSplit2[i12].startsWith(f139770e) && strArrSplit2[i12].endsWith("\"")) {
                        strSubstring = strArrSplit2[i12].substring(13, r1.length() - 1);
                        break;
                    }
                    if (strArrSplit2[i12].startsWith(f139772g)) {
                        strSubstring = strArrSplit2[i12].substring(12);
                        break;
                    }
                    i12++;
                }
            }
        }
        return strSubstring;
    }

    /* renamed from: c */
    public static void m155714c(C37307a c37307a, Context context, String str) {
        try {
            String strM155712a = m155712a(str);
            C37848d.m155692g(C32376a.f125344x, "trade token: " + strM155712a);
            if (!TextUtils.isEmpty(strM155712a)) {
                C37851g.m155719e(c37307a, context, f139766a, strM155712a);
            }
        } catch (Throwable th2) {
            C3086a.m4971e(c37307a, C3087b.f3582l, C3087b.f3556M, th2);
            C37848d.m155690e(th2);
        }
    }
}
