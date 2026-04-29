package com.networkbench.agent.impl.harvest;

import com.networkbench.agent.impl.data.type.C29293b;
import com.networkbench.agent.impl.harvest.p406a.C29420m;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29679ad;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29693d;
import com.networkbench.agent.impl.util.C29705p;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.apache.http.protocol.HTTP;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class InitUrlConnection {
    private static final String CONTENT_ENCODING = "Content-Encoding";
    public static final String CONTENT_TYPE_KEY = "Content-Type";
    public static final String CONTENT_TYPE_VALUE = "application/json";
    public static final String CONTENT_TYPE_VALUE_STEAM = "application/octet-stream";
    private static final String USER_AGENT = "User-Agent";
    public static final String X_AES_KEY = "X-Aes-Key";
    private static final String X_APP_NONCE = "X-App-Nonce";
    public static final String X_APP_PROCESS = "X-App-Process";
    private static final String X_APP_SIGN = "X-App-Sign";
    public static final String X_APP_START = "X-App-Start";
    private static final String X_APP_TIMESTAMP = "X-App-Timestamp";
    private static final String X_LICENSE_KEY = "X-License-Key";
    public static final String X_TINGYUN_PROTOCOL = "X-Tingyun-Protocol";
    public static int port = 80;
    public static String proxy;
    private String apkSha1;
    private StringBuilder composeHeaderValue = new StringBuilder();
    private String licenseKey;
    private int messageLen;
    private String userAgent;

    private void addNewlensHeader(HttpURLConnection httpURLConnection) {
        httpURLConnection.setRequestProperty("Content-Encoding", getContentType());
        httpURLConnection.setRequestProperty("User-Agent", this.userAgent);
        httpURLConnection.setRequestProperty(X_APP_SIGN, this.apkSha1);
        httpURLConnection.setRequestProperty(X_LICENSE_KEY, this.licenseKey);
        httpURLConnection.setRequestProperty(X_APP_PROCESS, isMainProcess());
        httpURLConnection.setRequestProperty(X_TINGYUN_PROTOCOL, "2.0");
        if (C29705p.f112228q == 0) {
            httpURLConnection.setRequestProperty(X_APP_START, C29293b.m117884a().m117897g() + "");
        } else {
            httpURLConnection.setRequestProperty(X_APP_START, "0");
        }
        String str = C29420m.m118433a().m118439b() + "";
        if (C29705p.m119822v().f112241E) {
            httpURLConnection.setRequestProperty(X_APP_TIMESTAMP, str);
            httpURLConnection.setRequestProperty(X_APP_NONCE, composeAppNonce(str));
            StringBuilder sb2 = this.composeHeaderValue;
            sb2.append(this.userAgent);
            sb2.append(this.licenseKey);
            sb2.append(getContentType());
        }
        StringBuilder sb3 = this.composeHeaderValue;
        sb3.append(str);
        sb3.append(httpURLConnection.getRequestProperty(X_APP_NONCE));
    }

    private String composeAppNonce(String str) {
        return C29679ad.m119544b(UUID.randomUUID().toString() + "#" + str);
    }

    private HttpURLConnection createUrlConnection(String str) throws Exception {
        URL url = new URL(str);
        if (proxy == null) {
            return (HttpURLConnection) url.openConnection();
        }
        return (HttpURLConnection) url.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(proxy, port)));
    }

    private String getContentType() {
        return C29682ag.m119633c(this.messageLen) ? HTTP.IDENTITY_CODING : "deflate";
    }

    private void initConnection(HttpURLConnection httpURLConnection) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        int iConvert = (int) timeUnit.convert(5, timeUnit2);
        int iConvert2 = (int) timeUnit.convert(10, timeUnit2);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setConnectTimeout(iConvert);
        httpURLConnection.setReadTimeout(iConvert2);
    }

    public static String isMainProcess() {
        return String.valueOf(C29705p.f112228q + 1);
    }

    public String composeHeadValue() {
        return this.composeHeaderValue.toString();
    }

    public HttpURLConnection configureUrlConnection(String str, int i11) throws Exception {
        if (str == null || i11 < 0) {
            throw new C29693d("error");
        }
        this.composeHeaderValue = new StringBuilder();
        this.messageLen = i11;
        C29245h.m117478e("configureUrlConnection  url:" + str);
        HttpURLConnection httpURLConnectionCreateUrlConnection = createUrlConnection(str);
        initConnection(httpURLConnectionCreateUrlConnection);
        addNewlensHeader(httpURLConnectionCreateUrlConnection);
        return httpURLConnectionCreateUrlConnection;
    }

    public HttpURLConnection configureUrlConnectionOfWebView(String str) throws Exception {
        if (str == null) {
            return null;
        }
        HttpURLConnection httpURLConnectionCreateUrlConnection = createUrlConnection(str);
        initConnection(httpURLConnectionCreateUrlConnection);
        return httpURLConnectionCreateUrlConnection;
    }

    public InitUrlConnection(String str, String str2, String str3) {
        this.apkSha1 = str;
        this.userAgent = str2;
        this.licenseKey = str3;
    }

    public HttpURLConnection configureConnectionForLogTrack(String str) throws Exception {
        HttpURLConnection httpURLConnectionCreateUrlConnection = createUrlConnection(str);
        initConnection(httpURLConnectionCreateUrlConnection);
        httpURLConnectionCreateUrlConnection.setRequestProperty("Content-Type", "application/octet-stream");
        httpURLConnectionCreateUrlConnection.setRequestProperty(X_LICENSE_KEY, this.licenseKey);
        httpURLConnectionCreateUrlConnection.setRequestProperty(X_TINGYUN_PROTOCOL, "2.0");
        httpURLConnectionCreateUrlConnection.addRequestProperty("X-Tingyun-Resource", C29682ag.m119676n());
        return httpURLConnectionCreateUrlConnection;
    }
}
