package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.umeng.analytics.pro.C30785ca;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.net.URL;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.by */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30782by {

    /* renamed from: a */
    public static final String f118122a = "resolve.umeng.com";

    /* renamed from: b */
    public static final int f118123b = 15000;

    /* renamed from: c */
    private static C30787cc f118124c = null;

    /* renamed from: d */
    private static volatile int f118125d = -1;

    /* renamed from: a */
    public static C30782by m125381a() {
        return a.f118126a;
    }

    /* renamed from: c */
    private String m125384c() {
        if (f118124c == null) {
            f118124c = C30787cc.m125402b();
        }
        C30785ca c30785ca = new C30785ca("https://resolve.umeng.com/resolve", C30785ca.a.GET, null, f118124c);
        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> 发送domain下发请求。");
        return c30785ca.m125398a(15000, "");
    }

    /* renamed from: b */
    public synchronized boolean m125387b() {
        try {
            if (f118125d < 0) {
                String strImprintProperty = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), "cj_domain", "0");
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> cj_domain读取值：" + strImprintProperty);
                if ("1".equalsIgnoreCase(strImprintProperty)) {
                    f118125d = 1;
                } else {
                    f118125d = 0;
                }
            }
            return f118125d <= 0;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.by$a */
    public static class a {

        /* renamed from: a */
        public static final C30782by f118126a = new C30782by();

        private a() {
        }
    }

    private C30782by() {
    }

    /* renamed from: a */
    public synchronized String m125386a(String str) {
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        m125384c();
        String strM125405c = C30787cc.m125402b().m125405c();
        if (!TextUtils.isEmpty(strM125405c)) {
            str2 = "https://" + strM125405c + "/" + str;
        }
        return str2;
    }

    /* renamed from: c */
    private static String m125385c(String str) {
        try {
            return new URL(str).getHost();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m125382a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return "https://" + str + "/" + str2;
        }
        return "";
    }

    /* renamed from: b */
    public static String m125383b(String str) {
        try {
            String strM125385c = m125385c(str);
            return str.substring(str.indexOf(strM125385c) + strM125385c.length() + 1);
        } catch (Throwable unused) {
            return "";
        }
    }
}
