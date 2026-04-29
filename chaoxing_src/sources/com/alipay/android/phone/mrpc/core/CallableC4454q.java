package com.alipay.android.phone.mrpc.core;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import androidx.activity.C0264s;
import com.danikula.videocache.C25467i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentationHttpClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import org.apache.commons.httpclient.cookie.Cookie2;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHeaders;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.NoHttpResponseException;
import org.apache.http.client.CookieStore;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.conn.ConnectionPoolTimeoutException;
import org.apache.http.conn.HttpHostConnectException;
import org.apache.http.cookie.Cookie;
import org.apache.http.entity.AbstractHttpEntity;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.BasicCookieStore;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.HttpContext;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.alipay.android.phone.mrpc.core.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class CallableC4454q implements Callable<C4458u> {

    /* renamed from: e */
    public static final HttpRequestRetryHandler f9563e = new C4438ad();

    /* renamed from: a */
    public C4449l f9564a;

    /* renamed from: b */
    public Context f9565b;

    /* renamed from: c */
    public C4452o f9566c;

    /* renamed from: d */
    public String f9567d;

    /* renamed from: f */
    public HttpUriRequest f9568f;

    /* renamed from: i */
    public CookieManager f9571i;

    /* renamed from: j */
    public AbstractHttpEntity f9572j;

    /* renamed from: k */
    public HttpHost f9573k;

    /* renamed from: l */
    public URL f9574l;

    /* renamed from: q */
    public String f9579q;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: g */
    public HttpContext f9569g = new BasicHttpContext();

    /* renamed from: h */
    public CookieStore f9570h = new BasicCookieStore();

    /* renamed from: m */
    public int f9575m = 0;

    /* renamed from: n */
    public boolean f9576n = false;

    /* renamed from: o */
    public boolean f9577o = false;

    /* renamed from: p */
    public String f9578p = null;

    /* renamed from: a */
    public static long m11845a(String[] strArr) {
        String str;
        for (int i11 = 0; i11 < strArr.length; i11++) {
            if (Cookie2.MAXAGE.equalsIgnoreCase(strArr[i11]) && (str = strArr[i11 + 1]) != null) {
                try {
                    return Long.parseLong(str);
                } catch (Exception unused) {
                    continue;
                }
            }
        }
        return 0L;
    }

    /* renamed from: b */
    public static long m11850b(HttpResponse httpResponse) {
        Header firstHeader = httpResponse.getFirstHeader("Cache-Control");
        if (firstHeader != null) {
            String[] strArrSplit = firstHeader.getValue().split("=");
            if (strArrSplit.length >= 2) {
                try {
                    return m11845a(strArrSplit);
                } catch (NumberFormatException unused) {
                }
            }
        }
        Header firstHeader2 = httpResponse.getFirstHeader(HttpHeaders.EXPIRES);
        if (firstHeader2 != null) {
            return C4439b.m11806b(firstHeader2.getValue()) - System.currentTimeMillis();
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0106  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C4458u m11853d() throws Throwable {
        HttpHost httpHost;
        while (true) {
            try {
                NetworkInfo[] allNetworkInfo = ((ConnectivityManager) this.f9565b.getSystemService("connectivity")).getAllNetworkInfo();
                if (allNetworkInfo != null) {
                    for (NetworkInfo networkInfo : allNetworkInfo) {
                        if (networkInfo != null && networkInfo.isAvailable() && networkInfo.isConnectedOrConnecting()) {
                            ArrayList<Header> arrayListM11839d = this.f9566c.m11839d();
                            if (arrayListM11839d != null && !arrayListM11839d.isEmpty()) {
                                Iterator<Header> it = arrayListM11839d.iterator();
                                while (it.hasNext()) {
                                    m11852c().addHeader(it.next());
                                }
                            }
                            C4439b.m11805a((HttpRequest) m11852c());
                            C4439b.m11807b((HttpRequest) m11852c());
                            m11852c().addHeader("cookie", m11858i().getCookie(this.f9566c.m11830a()));
                            this.f9569g.setAttribute("http.cookie-store", this.f9570h);
                            this.f9564a.m11826a().m11809a(f9563e);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            m11855f();
                            this.f9568f.getURI().toString();
                            HttpParams params = this.f9564a.m11826a().getParams();
                            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f9565b.getSystemService("connectivity")).getActiveNetworkInfo();
                            HttpHost httpHost2 = null;
                            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
                                httpHost = null;
                            } else {
                                String defaultHost = Proxy.getDefaultHost();
                                int defaultPort = Proxy.getDefaultPort();
                                if (defaultHost != null) {
                                    httpHost = new HttpHost(defaultHost, defaultPort);
                                }
                            }
                            if (httpHost == null || !TextUtils.equals(httpHost.getHostName(), C25467i.f97028i) || httpHost.getPort() != 8087) {
                                httpHost2 = httpHost;
                            }
                            params.setParameter("http.route.default-proxy", httpHost2);
                            HttpHost httpHost3 = this.f9573k;
                            if (httpHost3 == null) {
                                URL urlM11857h = m11857h();
                                HttpHost httpHost4 = new HttpHost(urlM11857h.getHost(), m11856g(), urlM11857h.getProtocol());
                                this.f9573k = httpHost4;
                                httpHost3 = httpHost4;
                            }
                            if (m11856g() == 80) {
                                httpHost3 = new HttpHost(m11857h().getHost());
                            }
                            C4439b c4439bM11826a = this.f9564a.m11826a();
                            HttpUriRequest httpUriRequest = this.f9568f;
                            HttpContext httpContext = this.f9569g;
                            HttpResponse httpResponseExecute = !C0264s.m968a(c4439bM11826a) ? c4439bM11826a.execute(httpHost3, httpUriRequest, httpContext) : NBSInstrumentationHttpClient.execute(c4439bM11826a, httpHost3, httpUriRequest, httpContext);
                            this.f9564a.m11828b(System.currentTimeMillis() - jCurrentTimeMillis);
                            List<Cookie> cookies = this.f9570h.getCookies();
                            if (this.f9566c.m11840e()) {
                                m11858i().removeAllCookie();
                            }
                            if (!cookies.isEmpty()) {
                                for (Cookie cookie : cookies) {
                                    if (cookie.getDomain() != null) {
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(cookie.getName());
                                        sb2.append("=");
                                        sb2.append(cookie.getValue());
                                        sb2.append("; domain=");
                                        sb2.append(cookie.getDomain());
                                        sb2.append(cookie.isSecure() ? "; Secure" : "");
                                        m11858i().setCookie(this.f9566c.m11830a(), sb2.toString());
                                        CookieSyncManager.getInstance().sync();
                                    }
                                }
                            }
                            int statusCode = httpResponseExecute.getStatusLine().getStatusCode();
                            String reasonPhrase = httpResponseExecute.getStatusLine().getReasonPhrase();
                            if (statusCode != 200 && statusCode != 304) {
                                throw new HttpException(Integer.valueOf(httpResponseExecute.getStatusLine().getStatusCode()), httpResponseExecute.getStatusLine().getReasonPhrase());
                            }
                            C4458u c4458uM11847a = m11847a(httpResponseExecute, statusCode, reasonPhrase);
                            if (((c4458uM11847a == null || c4458uM11847a.m11866b() == null) ? -1L : c4458uM11847a.m11866b().length) == -1 && (c4458uM11847a instanceof C4453p)) {
                                try {
                                    Long.parseLong(((C4453p) c4458uM11847a).m11841a().getHead("Content-Length"));
                                } catch (Exception unused) {
                                }
                            }
                            if (this.f9566c.m11830a() != null && !TextUtils.isEmpty(m11855f())) {
                                m11855f();
                            }
                            return c4458uM11847a;
                        }
                    }
                }
                throw new HttpException(1, "The network is not available");
            } catch (HttpException e11) {
                m11854e();
                if (this.f9566c.m11862f() != null) {
                    e11.getCode();
                    e11.getMsg();
                }
                e11.toString();
                throw e11;
            } catch (NullPointerException e12) {
                m11854e();
                int i11 = this.f9575m;
                if (i11 > 0) {
                    e12.toString();
                    throw new HttpException(0, String.valueOf(e12));
                }
                this.f9575m = i11 + 1;
            } catch (SocketTimeoutException e13) {
                m11854e();
                if (this.f9566c.m11862f() != null) {
                    e13.toString();
                }
                e13.toString();
                throw new HttpException(4, String.valueOf(e13));
            } catch (URISyntaxException e14) {
                throw new RuntimeException("Url parser error!", e14.getCause());
            } catch (UnknownHostException e15) {
                m11854e();
                if (this.f9566c.m11862f() != null) {
                    e15.toString();
                }
                e15.toString();
                throw new HttpException(9, String.valueOf(e15));
            } catch (SSLHandshakeException e16) {
                m11854e();
                if (this.f9566c.m11862f() != null) {
                    e16.toString();
                }
                e16.toString();
                throw new HttpException(2, String.valueOf(e16));
            } catch (SSLPeerUnverifiedException e17) {
                m11854e();
                if (this.f9566c.m11862f() != null) {
                    e17.toString();
                }
                e17.toString();
                throw new HttpException(2, String.valueOf(e17));
            } catch (SSLException e18) {
                m11854e();
                if (this.f9566c.m11862f() != null) {
                    e18.toString();
                }
                e18.toString();
                throw new HttpException(6, String.valueOf(e18));
            } catch (NoHttpResponseException e19) {
                m11854e();
                if (this.f9566c.m11862f() != null) {
                    e19.toString();
                }
                e19.toString();
                throw new HttpException(5, String.valueOf(e19));
            } catch (ConnectionPoolTimeoutException e21) {
                m11854e();
                if (this.f9566c.m11862f() != null) {
                    e21.toString();
                }
                e21.toString();
                throw new HttpException(3, String.valueOf(e21));
            } catch (ConnectTimeoutException e22) {
                m11854e();
                if (this.f9566c.m11862f() != null) {
                    e22.toString();
                }
                e22.toString();
                throw new HttpException(3, String.valueOf(e22));
            } catch (HttpHostConnectException e23) {
                m11854e();
                if (this.f9566c.m11862f() != null) {
                    e23.toString();
                }
                throw new HttpException(8, String.valueOf(e23));
            } catch (IOException e24) {
                m11854e();
                if (this.f9566c.m11862f() != null) {
                    e24.toString();
                }
                e24.toString();
                throw new HttpException(6, String.valueOf(e24));
            } catch (Exception e25) {
                m11854e();
                if (this.f9566c.m11862f() != null) {
                    e25.toString();
                }
                throw new HttpException(0, String.valueOf(e25));
            }
        }
    }

    public CallableC4454q(C4449l c4449l, C4452o c4452o) {
        this.f9564a = c4449l;
        this.f9565b = c4449l.f9541a;
        this.f9566c = c4452o;
    }

    /* renamed from: a */
    public static HttpUrlHeader m11846a(HttpResponse httpResponse) {
        HttpUrlHeader httpUrlHeader = new HttpUrlHeader();
        for (Header header : httpResponse.getAllHeaders()) {
            httpUrlHeader.setHead(header.getName(), header.getValue());
        }
        return httpUrlHeader;
    }

    /* renamed from: b */
    private URI m11851b() {
        String strM11830a = this.f9566c.m11830a();
        String str = this.f9567d;
        if (str != null) {
            strM11830a = str;
        }
        if (strM11830a != null) {
            return new URI(strM11830a);
        }
        throw new RuntimeException("url should not be null");
    }

    /* renamed from: c */
    private HttpUriRequest m11852c() {
        HttpUriRequest httpUriRequest = this.f9568f;
        if (httpUriRequest != null) {
            return httpUriRequest;
        }
        if (this.f9572j == null) {
            byte[] bArrM11837b = this.f9566c.m11837b();
            String strM11836b = this.f9566c.m11836b("gzip");
            if (bArrM11837b != null) {
                if (TextUtils.equals(strM11836b, C40111a.f146200j)) {
                    this.f9572j = C4439b.m11804a(bArrM11837b);
                } else {
                    this.f9572j = new ByteArrayEntity(bArrM11837b);
                }
                this.f9572j.setContentType(this.f9566c.m11838c());
            }
        }
        AbstractHttpEntity abstractHttpEntity = this.f9572j;
        if (abstractHttpEntity != null) {
            HttpPost httpPost = new HttpPost(m11851b());
            httpPost.setEntity(abstractHttpEntity);
            this.f9568f = httpPost;
        } else {
            this.f9568f = new HttpGet(m11851b());
        }
        return this.f9568f;
    }

    /* renamed from: e */
    private void m11854e() throws UnsupportedOperationException {
        HttpUriRequest httpUriRequest = this.f9568f;
        if (httpUriRequest != null) {
            httpUriRequest.abort();
        }
    }

    /* renamed from: f */
    private String m11855f() {
        if (!TextUtils.isEmpty(this.f9579q)) {
            return this.f9579q;
        }
        String strM11836b = this.f9566c.m11836b("operationType");
        this.f9579q = strM11836b;
        return strM11836b;
    }

    /* renamed from: h */
    private URL m11857h() {
        URL url = this.f9574l;
        if (url != null) {
            return url;
        }
        URL url2 = new URL(this.f9566c.m11830a());
        this.f9574l = url2;
        return url2;
    }

    /* renamed from: i */
    private CookieManager m11858i() {
        CookieManager cookieManager = this.f9571i;
        if (cookieManager != null) {
            return cookieManager;
        }
        CookieManager cookieManager2 = CookieManager.getInstance();
        this.f9571i = cookieManager2;
        return cookieManager2;
    }

    /* renamed from: g */
    private int m11856g() {
        URL urlM11857h = m11857h();
        if (urlM11857h.getPort() == -1) {
            return urlM11857h.getDefaultPort();
        }
        return urlM11857h.getPort();
    }

    /* renamed from: a */
    public final C4452o m11859a() {
        return this.f9566c;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ C4458u call() throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        C4458u c4458uM11853d = m11853d();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c4458uM11853d;
    }

    /* renamed from: a */
    private C4458u m11847a(HttpResponse httpResponse, int i11, String str) throws Throwable {
        String str2;
        Thread.currentThread().getId();
        HttpEntity entity = httpResponse.getEntity();
        ByteArrayOutputStream byteArrayOutputStream = null;
        String str3 = null;
        if (entity == null || httpResponse.getStatusLine().getStatusCode() != 200) {
            if (entity == null) {
                httpResponse.getStatusLine().getStatusCode();
            }
            return null;
        }
        Thread.currentThread().getId();
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                m11849a(entity, byteArrayOutputStream2);
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                this.f9577o = false;
                this.f9564a.m11829c(System.currentTimeMillis() - jCurrentTimeMillis);
                this.f9564a.m11827a(byteArray.length);
                C4453p c4453p = new C4453p(m11846a(httpResponse), i11, str, byteArray);
                long jM11850b = m11850b(httpResponse);
                Header contentType = httpResponse.getEntity().getContentType();
                if (contentType != null) {
                    HashMap<String, String> mapM11848a = m11848a(contentType.getValue());
                    str3 = mapM11848a.get("charset");
                    str2 = mapM11848a.get("Content-Type");
                } else {
                    str2 = null;
                }
                c4453p.m11865b(str2);
                c4453p.m11843a(str3);
                c4453p.m11842a(System.currentTimeMillis());
                c4453p.m11844b(jM11850b);
                try {
                    byteArrayOutputStream2.close();
                    return c4453p;
                } catch (IOException e11) {
                    throw new RuntimeException("ArrayOutputStream close error!", e11.getCause());
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = byteArrayOutputStream2;
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e12) {
                        throw new RuntimeException("ArrayOutputStream close error!", e12.getCause());
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public static HashMap<String, String> m11848a(String str) {
        HashMap<String, String> map = new HashMap<>();
        for (String str2 : str.split(";")) {
            String[] strArrSplit = str2.indexOf(61) == -1 ? new String[]{"Content-Type", str2} : str2.split("=");
            map.put(strArrSplit[0], strArrSplit[1]);
        }
        return map;
    }

    /* renamed from: a */
    private void m11849a(HttpEntity httpEntity, OutputStream outputStream) throws IllegalStateException, IOException {
        InputStream inputStreamM11801a = C4439b.m11801a(httpEntity);
        httpEntity.getContentLength();
        try {
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int i11 = inputStreamM11801a.read(bArr);
                    if (i11 == -1 || this.f9566c.m11864h()) {
                        break;
                    }
                    outputStream.write(bArr, 0, i11);
                    this.f9566c.m11862f();
                }
                outputStream.flush();
                C4455r.m11860a(inputStreamM11801a);
            } catch (Exception e11) {
                e11.getCause();
                throw new IOException("HttpWorker Request Error!" + e11.getLocalizedMessage());
            }
        } catch (Throwable th2) {
            C4455r.m11860a(inputStreamM11801a);
            throw th2;
        }
    }
}
