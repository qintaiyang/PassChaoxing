package p284n2;

import android.content.Context;
import android.text.TextUtils;
import p026c2.C2655a;
import p026c2.C2656b;
import p180d2.C5692a;
import p264l2.C6120a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n2.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6273f {

    /* renamed from: a */
    public static final String f19307a = "pref_trade_token";

    /* renamed from: b */
    public static final String f19308b = ";";

    /* renamed from: c */
    public static final String f19309c = "result={";

    /* renamed from: d */
    public static final String f19310d = "}";

    /* renamed from: e */
    public static final String f19311e = "trade_token=\"";

    /* renamed from: f */
    public static final String f19312f = "\"";

    /* renamed from: g */
    public static final String f19313g = "trade_token=";

    /* renamed from: b */
    public static String m20901b(C6120a c6120a, Context context) {
        String strM20904b = C6274g.m20904b(c6120a, context, f19307a, "");
        C6271d.m20880g(C5692a.f17686x, "get trade token: " + strM20904b);
        return strM20904b;
    }

    /* renamed from: a */
    public static String m20900a(String str) {
        String strSubstring = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(f19308b);
        for (int i9 = 0; i9 < strArrSplit.length; i9++) {
            if (strArrSplit[i9].startsWith(f19309c) && strArrSplit[i9].endsWith(f19310d)) {
                String[] strArrSplit2 = strArrSplit[i9].substring(8, r3.length() - 1).split("&");
                int i10 = 0;
                while (true) {
                    if (i10 >= strArrSplit2.length) {
                        break;
                    }
                    if (strArrSplit2[i10].startsWith(f19311e) && strArrSplit2[i10].endsWith("\"")) {
                        strSubstring = strArrSplit2[i10].substring(13, r1.length() - 1);
                        break;
                    }
                    if (strArrSplit2[i10].startsWith(f19313g)) {
                        strSubstring = strArrSplit2[i10].substring(12);
                        break;
                    }
                    i10++;
                }
            }
        }
        return strSubstring;
    }

    /* renamed from: c */
    public static void m20902c(C6120a c6120a, Context context, String str) {
        try {
            String strM20900a = m20900a(str);
            C6271d.m20880g(C5692a.f17686x, "trade token: " + strM20900a);
            if (!TextUtils.isEmpty(strM20900a)) {
                C6274g.m20907e(c6120a, context, f19307a, strM20900a);
            }
        } catch (Throwable th) {
            C2655a.m2065e(c6120a, C2656b.f2125l, C2656b.f2099M, th);
            C6271d.m20878e(th);
        }
    }
}
