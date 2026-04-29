package p643i2;

import android.text.TextUtils;
import p056c2.C3087b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33803a {
    /* renamed from: b */
    public static String m136808b(String str) {
        String[] strArrSplit = str.split("=");
        if (strArrSplit.length <= 1) {
            return null;
        }
        String str2 = strArrSplit[1];
        return str2.contains("\"") ? str2.replaceAll("\"", "") : str2;
    }

    /* renamed from: c */
    public static String m136809c(String str) {
        if (str.contains("app_userid")) {
            return m136808b(str);
        }
        return null;
    }

    /* renamed from: d */
    public static String m136810d(String str) {
        if (str.contains("biz_no")) {
            return m136808b(str);
        }
        return null;
    }

    /* renamed from: e */
    public static String m136811e(String str) {
        if (str.contains("biz_type")) {
            return m136808b(str);
        }
        return null;
    }

    /* renamed from: f */
    public static String m136812f(String str) {
        if (!str.contains(C3087b.f3550I0) || str.startsWith(C3087b.f3548H0)) {
            return null;
        }
        return m136808b(str);
    }

    /* renamed from: a */
    public static String m136807a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] strArrSplit = str.split("&");
        if (strArrSplit.length == 0) {
            return "";
        }
        String strM136811e = null;
        String strM136810d = null;
        String strM136812f = null;
        String strM136809c = null;
        for (String str2 : strArrSplit) {
            if (TextUtils.isEmpty(strM136811e)) {
                strM136811e = m136811e(str2);
            }
            if (TextUtils.isEmpty(strM136810d)) {
                strM136810d = m136810d(str2);
            }
            if (TextUtils.isEmpty(strM136812f)) {
                strM136812f = m136812f(str2);
            }
            if (TextUtils.isEmpty(strM136809c)) {
                strM136809c = m136809c(str2);
            }
        }
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(strM136811e)) {
            sb2.append("biz_type=" + strM136811e + ";");
        }
        if (!TextUtils.isEmpty(strM136810d)) {
            sb2.append("biz_no=" + strM136810d + ";");
        }
        if (!TextUtils.isEmpty(strM136812f)) {
            sb2.append("trade_no=" + strM136812f + ";");
        }
        if (!TextUtils.isEmpty(strM136809c)) {
            sb2.append("app_userid=" + strM136809c + ";");
        }
        String string = sb2.toString();
        if (string.endsWith(";")) {
            return string.substring(0, string.length() - 1);
        }
        return string;
    }
}
