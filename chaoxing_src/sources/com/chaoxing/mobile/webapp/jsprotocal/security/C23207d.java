package com.chaoxing.mobile.webapp.jsprotocal.security;

import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import com.tencent.connect.common.Constants;
import java.io.IOException;
import java.net.UnknownHostException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.OkHttpClient;
import p678j9.C35092c;
import p678j9.C35095f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.security.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23207d {
    /* renamed from: b */
    public static OkHttpClient m93031b(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyManagementException {
        SSLSocketFactory socketFactory = null;
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
            socketFactory = sSLContext.getSocketFactory();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (socketFactory == null) {
            return C35095f.m139226h();
        }
        OkHttpClient.Builder builderSslSocketFactory = C35095f.m139226h().newBuilder().sslSocketFactory(socketFactory, x509TrustManager);
        return !C0264s.m968a(builderSslSocketFactory) ? builderSslSocketFactory.build() : NBSOkHttp3Instrumentation.builderInit(builderSslSocketFactory);
    }

    /* renamed from: a */
    public static SslResult m93030a(String publicKey, String url) {
        String str;
        try {
            C23206c c23206c = new C23206c(publicKey);
            C35092c c35092cM139277n = C35095f.m139230l(url).m139269f(m93031b(c23206c)).m139277n();
            c23206c.m93029b(c35092cM139277n);
            c35092cM139277n.m139179k();
            return c23206c.m93028a();
        } catch (Exception e11) {
            e11.printStackTrace();
            SslResult sslResult = new SslResult();
            char c11 = 65535;
            if (e11 instanceof NoSuchAlgorithmException) {
                str = "21";
            } else if (e11 instanceof KeyManagementException) {
                str = "22";
            } else if (e11 instanceof IllegalStateException) {
                str = "23";
            } else if (e11 instanceof SecurityException) {
                str = "24";
            } else {
                if (e11 instanceof UnknownHostException) {
                    str = Constants.VIA_REPORT_TYPE_CHAT_AUDIO;
                } else if (e11 instanceof IOException) {
                    str = Constants.VIA_REPORT_TYPE_CHAT_VIDEO;
                } else {
                    str = "20";
                }
                c11 = 0;
            }
            int i11 = c11 == 0 ? 7 : 5;
            sslResult.setRealStatus(i11);
            sslResult.setExtra(i11 + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER + str);
            return sslResult;
        }
    }
}
