package p234i2;

import android.text.TextUtils;
import p026c2.C2656b;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6017a {
    /* renamed from: b */
    public static String m20279b(String str) {
        String[] strArrSplit = str.split("=");
        if (strArrSplit.length <= 1) {
            return null;
        }
        String str2 = strArrSplit[1];
        return str2.contains("\"") ? str2.replaceAll("\"", "") : str2;
    }

    /* renamed from: c */
    public static String m20280c(String str) {
        if (str.contains("app_userid")) {
            return m20279b(str);
        }
        return null;
    }

    /* renamed from: d */
    public static String m20281d(String str) {
        if (str.contains("biz_no")) {
            return m20279b(str);
        }
        return null;
    }

    /* renamed from: e */
    public static String m20282e(String str) {
        if (str.contains("biz_type")) {
            return m20279b(str);
        }
        return null;
    }

    /* renamed from: f */
    public static String m20283f(String str) {
        if (!str.contains(C2656b.f2093I0) || str.startsWith(C2656b.f2091H0)) {
            return null;
        }
        return m20279b(str);
    }

    /* renamed from: a */
    public static String m20278a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] strArrSplit = str.split("&");
        if (strArrSplit.length == 0) {
            return "";
        }
        String strM20282e = null;
        String strM20281d = null;
        String strM20283f = null;
        String strM20280c = null;
        for (String str2 : strArrSplit) {
            if (TextUtils.isEmpty(strM20282e)) {
                strM20282e = m20282e(str2);
            }
            if (TextUtils.isEmpty(strM20281d)) {
                strM20281d = m20281d(str2);
            }
            if (TextUtils.isEmpty(strM20283f)) {
                strM20283f = m20283f(str2);
            }
            if (TextUtils.isEmpty(strM20280c)) {
                strM20280c = m20280c(str2);
            }
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(strM20282e)) {
            sb.append("biz_type=" + strM20282e + C6273f.f19308b);
        }
        if (!TextUtils.isEmpty(strM20281d)) {
            sb.append("biz_no=" + strM20281d + C6273f.f19308b);
        }
        if (!TextUtils.isEmpty(strM20283f)) {
            sb.append("trade_no=" + strM20283f + C6273f.f19308b);
        }
        if (!TextUtils.isEmpty(strM20280c)) {
            sb.append("app_userid=" + strM20280c + C6273f.f19308b);
        }
        String string = sb.toString();
        if (string.endsWith(C6273f.f19308b)) {
            return string.substring(0, string.length() - 1);
        }
        return string;
    }
}
