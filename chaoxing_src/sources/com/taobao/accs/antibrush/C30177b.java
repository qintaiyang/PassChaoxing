package com.taobao.accs.antibrush;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.client.GlobalConfig;
import com.taobao.accs.utl.ALog;
import java.util.StringTokenizer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.antibrush.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30177b {
    public static final String KEY_SEC = "sec";
    public static final String TAG = "CookieMgr";

    /* renamed from: a */
    public static CookieManager f114797a;

    /* renamed from: b */
    private static volatile boolean f114798b;

    /* renamed from: a */
    public static synchronized void m122195a(Context context) {
        try {
        } finally {
        }
        if (!GlobalConfig.enableCookie) {
            ALog.m122468i(TAG, "disable cookie", new Object[0]);
        } else {
            if (f114798b) {
                return;
            }
            CookieManager cookieManager = CookieManager.getInstance();
            f114797a = cookieManager;
            cookieManager.setAcceptCookie(true);
            f114798b = true;
        }
    }

    /* renamed from: c */
    private static String m122198c(String str) {
        return (str == null || str.length() <= 2 || str.charAt(0) != '\"' || str.charAt(str.length() - 1) != '\"') ? (str == null || str.length() <= 2 || str.charAt(0) != '\'' || str.charAt(str.length() - 1) != '\'') ? str : str.substring(1, str.length() - 1) : str.substring(1, str.length() - 1);
    }

    /* renamed from: b */
    public static String m122197b(String str) {
        String strM122198c = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, ";");
        do {
            try {
                String strNextToken = stringTokenizer.nextToken();
                int iIndexOf = strNextToken.indexOf(61);
                if (iIndexOf != -1) {
                    String strTrim = strNextToken.substring(0, iIndexOf).trim();
                    String strTrim2 = strNextToken.substring(iIndexOf + 1).trim();
                    if (KEY_SEC.equals(strTrim)) {
                        strM122198c = m122198c(strTrim2);
                    }
                } else {
                    throw new IllegalArgumentException("Invalid cookie name-value pair");
                }
            } catch (Throwable th2) {
                ALog.m122466e(TAG, "parse", th2, new Object[0]);
                return strM122198c;
            }
        } while (stringTokenizer.hasMoreTokens());
        return strM122198c;
    }

    /* renamed from: a */
    private static boolean m122196a() {
        Context context;
        if (!f114798b && (context = GlobalClientInfo.f114807a) != null) {
            m122195a(context);
        }
        return f114798b;
    }

    /* renamed from: a */
    public static synchronized String m122194a(String str) {
        String strM122197b = null;
        if (!m122196a()) {
            ALog.m122467e(TAG, "cookieMgr not setup", new Object[0]);
            return null;
        }
        try {
            strM122197b = m122197b(f114797a.getCookie(str));
        } catch (Throwable th2) {
            ALog.m122466e(TAG, "get cookie failed. url=" + str, th2, new Object[0]);
        }
        return strM122197b;
    }
}
