package com.chaoxing.download.book;

import com.fanzhou.util.C26107m;
import org.apache.commons.httpclient.cookie.CookiePolicy;
import org.apache.http.HttpVersion;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.params.HttpClientParams;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.params.ConnManagerParams;
import org.apache.http.conn.params.ConnPerRouteBean;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.download.book.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6851e extends DefaultHttpClient {

    /* renamed from: a */
    public static final int f21459a = 30000;

    /* renamed from: b */
    public static final int f21460b = 30000;

    /* renamed from: c */
    public static final int f21461c = 60000;

    /* renamed from: d */
    public static final int f21462d = 90000;

    public C6851e() {
    }

    public C6851e(ClientConnectionManager conman, HttpParams params) {
        super(conman, params);
    }

    /* renamed from: a */
    public static C6851e m25080a(String userAgent, String loginName, String loginPw) {
        BasicHttpParams basicHttpParams = new BasicHttpParams();
        basicHttpParams.setParameter("http.connection.timeout", 60000);
        basicHttpParams.setParameter("http.socket.timeout", 90000);
        ConnManagerParams.setMaxTotalConnections(basicHttpParams, 64);
        ConnManagerParams.setMaxConnectionsPerRoute(basicHttpParams, new ConnPerRouteBean(32));
        HttpClientParams.setCookiePolicy(basicHttpParams, CookiePolicy.BROWSER_COMPATIBILITY);
        HttpProtocolParams.setVersion(basicHttpParams, HttpVersion.HTTP_1_1);
        if (userAgent != null) {
            HttpProtocolParams.setUserAgent(basicHttpParams, userAgent);
        } else {
            HttpProtocolParams.setUserAgent(basicHttpParams, C26107m.f100226a);
        }
        HttpConnectionParams.setSocketBufferSize(basicHttpParams, 8192);
        HttpConnectionParams.setConnectionTimeout(basicHttpParams, 30000);
        HttpConnectionParams.setLinger(basicHttpParams, 8000);
        HttpConnectionParams.setSoTimeout(basicHttpParams, 30000);
        C6851e c6851e = new C6851e(basicHttpParams);
        if (loginName != null && loginPw != null) {
            c6851e.getCredentialsProvider().setCredentials(new AuthScope(null, -1, null), new UsernamePasswordCredentials(loginName, loginPw));
        }
        return c6851e;
    }

    public C6851e(HttpParams params) {
        super(params);
    }
}
