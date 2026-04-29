package com.huawei.hms.framework.network.grs.p314h.p315f;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.p314h.C27390a;
import com.huawei.hms.framework.network.grs.p314h.p316g.C27396a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.huawei.hms.framework.network.grs.h.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27395a {
    /* renamed from: a */
    public static HttpsURLConnection m110075a(String str, Context context, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        URLConnection uRLConnectionOpenConnection = NBSInstrumentation.openConnection(new URL(str).openConnection());
        if (!(uRLConnectionOpenConnection instanceof HttpsURLConnection)) {
            Logger.m109882w("URLConnectionHelper", "urlConnection is not an instance of HttpsURLConnection");
            return null;
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
        try {
            httpsURLConnection.setSSLSocketFactory(C27396a.m110078a(context));
            httpsURLConnection.setHostnameVerifier(C27396a.m110077a());
        } catch (IllegalArgumentException unused) {
            Logger.m109882w("URLConnectionHelper", "init https ssl socket failed.");
        }
        httpsURLConnection.setConnectTimeout(10000);
        httpsURLConnection.setReadTimeout(10000);
        httpsURLConnection.setDoOutput(true);
        httpsURLConnection.setUseCaches(false);
        String strM110064b = C27390a.m110064b(context, "NetworkKit-grs", str2);
        Logger.m109873d("URLConnectionHelper", "request to grs server with a User-Agent header is: " + strM110064b);
        httpsURLConnection.setRequestProperty("User-Agent", strM110064b);
        return httpsURLConnection;
    }

    /* renamed from: a */
    public static void m110076a(HttpsURLConnection httpsURLConnection, String str) throws Throwable {
        OutputStream outputStream;
        String str2;
        if (str == null) {
            str2 = "sendHttpBody: The Body Data is Null";
        } else if (httpsURLConnection == null) {
            str2 = "sendHttpBody: HttpsURLConnection is Null";
        } else {
            try {
                outputStream = httpsURLConnection.getOutputStream();
                try {
                    outputStream.write(str.getBytes("UTF-8"));
                    outputStream.flush();
                    IoUtils.closeSecure(outputStream);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    IoUtils.closeSecure(outputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                outputStream = null;
            }
        }
        Logger.m109878i("URLConnectionHelper", str2);
    }
}
