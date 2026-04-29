package com.alipay.android.phone.mrpc.core;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import androidx.activity.C0069s;
import anet.channel.util.HttpConstant;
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
import org.apache.http.Header;
import org.apache.http.HttpEntity;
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
import p284n2.C6273f;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.alipay.android.phone.mrpc.core.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class CallableC3928q implements Callable<C3932u> {

    /* renamed from: e */
    public static final HttpRequestRetryHandler f7836e = new C3912ad();

    /* renamed from: a */
    public C3923l f7837a;

    /* renamed from: b */
    public Context f7838b;

    /* renamed from: c */
    public C3926o f7839c;

    /* renamed from: d */
    public String f7840d;

    /* renamed from: f */
    public HttpUriRequest f7841f;

    /* renamed from: i */
    public CookieManager f7844i;

    /* renamed from: j */
    public AbstractHttpEntity f7845j;

    /* renamed from: k */
    public HttpHost f7846k;

    /* renamed from: l */
    public URL f7847l;

    /* renamed from: q */
    public String f7852q;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: g */
    public HttpContext f7842g = new BasicHttpContext();

    /* renamed from: h */
    public CookieStore f7843h = new BasicCookieStore();

    /* renamed from: m */
    public int f7848m = 0;

    /* renamed from: n */
    public boolean f7849n = false;

    /* renamed from: o */
    public boolean f7850o = false;

    /* renamed from: p */
    public String f7851p = null;

    /* renamed from: a */
    public static long m8563a(String[] strArr) {
        String str;
        for (int i9 = 0; i9 < strArr.length; i9++) {
            if ("max-age".equalsIgnoreCase(strArr[i9]) && (str = strArr[i9 + 1]) != null) {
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
    public static long m8568b(HttpResponse httpResponse) {
        Header firstHeader = httpResponse.getFirstHeader(HttpConstant.CACHE_CONTROL);
        if (firstHeader != null) {
            String[] strArrSplit = firstHeader.getValue().split("=");
            if (strArrSplit.length >= 2) {
                try {
                    return m8563a(strArrSplit);
                } catch (NumberFormatException unused) {
                }
            }
        }
        Header firstHeader2 = httpResponse.getFirstHeader("Expires");
        if (firstHeader2 != null) {
            return C3913b.m8524b(firstHeader2.getValue()) - System.currentTimeMillis();
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0106  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C3932u m8571d() throws Throwable {
        HttpHost httpHost;
        while (true) {
            try {
                NetworkInfo[] allNetworkInfo = ((ConnectivityManager) this.f7838b.getSystemService("connectivity")).getAllNetworkInfo();
                if (allNetworkInfo != null) {
                    for (NetworkInfo networkInfo : allNetworkInfo) {
                        if (networkInfo != null && networkInfo.isAvailable() && networkInfo.isConnectedOrConnecting()) {
                            ArrayList<Header> arrayListM8557d = this.f7839c.m8557d();
                            if (arrayListM8557d != null && !arrayListM8557d.isEmpty()) {
                                Iterator<Header> it = arrayListM8557d.iterator();
                                while (it.hasNext()) {
                                    m8570c().addHeader(it.next());
                                }
                            }
                            C3913b.m8523a((HttpRequest) m8570c());
                            C3913b.m8525b((HttpRequest) m8570c());
                            m8570c().addHeader("cookie", m8576i().getCookie(this.f7839c.m8548a()));
                            this.f7842g.setAttribute("http.cookie-store", this.f7843h);
                            this.f7837a.m8544a().m8527a(f7836e);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            m8573f();
                            this.f7841f.getURI().toString();
                            HttpParams params = this.f7837a.m8544a().getParams();
                            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f7838b.getSystemService("connectivity")).getActiveNetworkInfo();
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
                            if (httpHost == null || !TextUtils.equals(httpHost.getHostName(), "127.0.0.1") || httpHost.getPort() != 8087) {
                                httpHost2 = httpHost;
                            }
                            params.setParameter("http.route.default-proxy", httpHost2);
                            HttpHost httpHost3 = this.f7846k;
                            if (httpHost3 == null) {
                                URL urlM8575h = m8575h();
                                HttpHost httpHost4 = new HttpHost(urlM8575h.getHost(), m8574g(), urlM8575h.getProtocol());
                                this.f7846k = httpHost4;
                                httpHost3 = httpHost4;
                            }
                            if (m8574g() == 80) {
                                httpHost3 = new HttpHost(m8575h().getHost());
                            }
                            C3913b c3913bM8544a = this.f7837a.m8544a();
                            HttpUriRequest httpUriRequest = this.f7841f;
                            HttpContext httpContext = this.f7842g;
                            HttpResponse httpResponseExecute = !C0069s.m32a(c3913bM8544a) ? c3913bM8544a.execute(httpHost3, httpUriRequest, httpContext) : NBSInstrumentationHttpClient.execute(c3913bM8544a, httpHost3, httpUriRequest, httpContext);
                            this.f7837a.m8546b(System.currentTimeMillis() - jCurrentTimeMillis);
                            List<Cookie> cookies = this.f7843h.getCookies();
                            if (this.f7839c.m8558e()) {
                                m8576i().removeAllCookie();
                            }
                            if (!cookies.isEmpty()) {
                                for (Cookie cookie : cookies) {
                                    if (cookie.getDomain() != null) {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(cookie.getName());
                                        sb.append("=");
                                        sb.append(cookie.getValue());
                                        sb.append("; domain=");
                                        sb.append(cookie.getDomain());
                                        sb.append(cookie.isSecure() ? "; Secure" : "");
                                        m8576i().setCookie(this.f7839c.m8548a(), sb.toString());
                                        CookieSyncManager.getInstance().sync();
                                    }
                                }
                            }
                            int statusCode = httpResponseExecute.getStatusLine().getStatusCode();
                            String reasonPhrase = httpResponseExecute.getStatusLine().getReasonPhrase();
                            if (statusCode != 200 && statusCode != 304) {
                                throw new HttpException(Integer.valueOf(httpResponseExecute.getStatusLine().getStatusCode()), httpResponseExecute.getStatusLine().getReasonPhrase());
                            }
                            C3932u c3932uM8565a = m8565a(httpResponseExecute, statusCode, reasonPhrase);
                            if (((c3932uM8565a == null || c3932uM8565a.m8584b() == null) ? -1L : c3932uM8565a.m8584b().length) == -1 && (c3932uM8565a instanceof C3927p)) {
                                try {
                                    Long.parseLong(((C3927p) c3932uM8565a).m8559a().getHead(HttpConstant.CONTENT_LENGTH));
                                } catch (Exception unused) {
                                }
                            }
                            if (this.f7839c.m8548a() != null && !TextUtils.isEmpty(m8573f())) {
                                m8573f();
                            }
                            return c3932uM8565a;
                        }
                    }
                }
                throw new HttpException(1, "The network is not available");
            } catch (HttpException e10) {
                m8572e();
                if (this.f7839c.m8580f() != null) {
                    e10.getCode();
                    e10.getMsg();
                }
                e10.toString();
                throw e10;
            } catch (NullPointerException e11) {
                m8572e();
                int i9 = this.f7848m;
                if (i9 > 0) {
                    e11.toString();
                    throw new HttpException(0, String.valueOf(e11));
                }
                this.f7848m = i9 + 1;
            } catch (SocketTimeoutException e12) {
                m8572e();
                if (this.f7839c.m8580f() != null) {
                    e12.toString();
                }
                e12.toString();
                throw new HttpException(4, String.valueOf(e12));
            } catch (URISyntaxException e13) {
                throw new RuntimeException("Url parser error!", e13.getCause());
            } catch (UnknownHostException e14) {
                m8572e();
                if (this.f7839c.m8580f() != null) {
                    e14.toString();
                }
                e14.toString();
                throw new HttpException(9, String.valueOf(e14));
            } catch (SSLHandshakeException e15) {
                m8572e();
                if (this.f7839c.m8580f() != null) {
                    e15.toString();
                }
                e15.toString();
                throw new HttpException(2, String.valueOf(e15));
            } catch (SSLPeerUnverifiedException e16) {
                m8572e();
                if (this.f7839c.m8580f() != null) {
                    e16.toString();
                }
                e16.toString();
                throw new HttpException(2, String.valueOf(e16));
            } catch (SSLException e17) {
                m8572e();
                if (this.f7839c.m8580f() != null) {
                    e17.toString();
                }
                e17.toString();
                throw new HttpException(6, String.valueOf(e17));
            } catch (NoHttpResponseException e18) {
                m8572e();
                if (this.f7839c.m8580f() != null) {
                    e18.toString();
                }
                e18.toString();
                throw new HttpException(5, String.valueOf(e18));
            } catch (ConnectionPoolTimeoutException e19) {
                m8572e();
                if (this.f7839c.m8580f() != null) {
                    e19.toString();
                }
                e19.toString();
                throw new HttpException(3, String.valueOf(e19));
            } catch (ConnectTimeoutException e20) {
                m8572e();
                if (this.f7839c.m8580f() != null) {
                    e20.toString();
                }
                e20.toString();
                throw new HttpException(3, String.valueOf(e20));
            } catch (HttpHostConnectException e21) {
                m8572e();
                if (this.f7839c.m8580f() != null) {
                    e21.toString();
                }
                throw new HttpException(8, String.valueOf(e21));
            } catch (IOException e22) {
                m8572e();
                if (this.f7839c.m8580f() != null) {
                    e22.toString();
                }
                e22.toString();
                throw new HttpException(6, String.valueOf(e22));
            } catch (Exception e23) {
                m8572e();
                if (this.f7839c.m8580f() != null) {
                    e23.toString();
                }
                throw new HttpException(0, String.valueOf(e23));
            }
        }
    }

    public CallableC3928q(C3923l c3923l, C3926o c3926o) {
        this.f7837a = c3923l;
        this.f7838b = c3923l.f7814a;
        this.f7839c = c3926o;
    }

    /* renamed from: a */
    public static HttpUrlHeader m8564a(HttpResponse httpResponse) {
        HttpUrlHeader httpUrlHeader = new HttpUrlHeader();
        for (Header header : httpResponse.getAllHeaders()) {
            httpUrlHeader.setHead(header.getName(), header.getValue());
        }
        return httpUrlHeader;
    }

    /* renamed from: b */
    private URI m8569b() {
        String strM8548a = this.f7839c.m8548a();
        String str = this.f7840d;
        if (str != null) {
            strM8548a = str;
        }
        if (strM8548a != null) {
            return new URI(strM8548a);
        }
        throw new RuntimeException("url should not be null");
    }

    /* renamed from: c */
    private HttpUriRequest m8570c() {
        HttpUriRequest httpUriRequest = this.f7841f;
        if (httpUriRequest != null) {
            return httpUriRequest;
        }
        if (this.f7845j == null) {
            byte[] bArrM8555b = this.f7839c.m8555b();
            String strM8554b = this.f7839c.m8554b(HttpConstant.GZIP);
            if (bArrM8555b != null) {
                if (TextUtils.equals(strM8554b, C7227a.f22670j)) {
                    this.f7845j = C3913b.m8522a(bArrM8555b);
                } else {
                    this.f7845j = new ByteArrayEntity(bArrM8555b);
                }
                this.f7845j.setContentType(this.f7839c.m8556c());
            }
        }
        AbstractHttpEntity abstractHttpEntity = this.f7845j;
        if (abstractHttpEntity != null) {
            HttpPost httpPost = new HttpPost(m8569b());
            httpPost.setEntity(abstractHttpEntity);
            this.f7841f = httpPost;
        } else {
            this.f7841f = new HttpGet(m8569b());
        }
        return this.f7841f;
    }

    /* renamed from: e */
    private void m8572e() throws UnsupportedOperationException {
        HttpUriRequest httpUriRequest = this.f7841f;
        if (httpUriRequest != null) {
            httpUriRequest.abort();
        }
    }

    /* renamed from: f */
    private String m8573f() {
        if (!TextUtils.isEmpty(this.f7852q)) {
            return this.f7852q;
        }
        String strM8554b = this.f7839c.m8554b("operationType");
        this.f7852q = strM8554b;
        return strM8554b;
    }

    /* renamed from: h */
    private URL m8575h() {
        URL url = this.f7847l;
        if (url != null) {
            return url;
        }
        URL url2 = new URL(this.f7839c.m8548a());
        this.f7847l = url2;
        return url2;
    }

    /* renamed from: i */
    private CookieManager m8576i() {
        CookieManager cookieManager = this.f7844i;
        if (cookieManager != null) {
            return cookieManager;
        }
        CookieManager cookieManager2 = CookieManager.getInstance();
        this.f7844i = cookieManager2;
        return cookieManager2;
    }

    /* renamed from: g */
    private int m8574g() {
        URL urlM8575h = m8575h();
        if (urlM8575h.getPort() == -1) {
            return urlM8575h.getDefaultPort();
        }
        return urlM8575h.getPort();
    }

    /* renamed from: a */
    public final C3926o m8577a() {
        return this.f7839c;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ C3932u call() throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        C3932u c3932uM8571d = m8571d();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c3932uM8571d;
    }

    /* renamed from: a */
    private C3932u m8565a(HttpResponse httpResponse, int i9, String str) throws Throwable {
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
                m8567a(entity, byteArrayOutputStream2);
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                this.f7850o = false;
                this.f7837a.m8547c(System.currentTimeMillis() - jCurrentTimeMillis);
                this.f7837a.m8545a(byteArray.length);
                C3927p c3927p = new C3927p(m8564a(httpResponse), i9, str, byteArray);
                long jM8568b = m8568b(httpResponse);
                Header contentType = httpResponse.getEntity().getContentType();
                if (contentType != null) {
                    HashMap<String, String> mapM8566a = m8566a(contentType.getValue());
                    str3 = mapM8566a.get("charset");
                    str2 = mapM8566a.get("Content-Type");
                } else {
                    str2 = null;
                }
                c3927p.m8583b(str2);
                c3927p.m8561a(str3);
                c3927p.m8560a(System.currentTimeMillis());
                c3927p.m8562b(jM8568b);
                try {
                    byteArrayOutputStream2.close();
                    return c3927p;
                } catch (IOException e10) {
                    throw new RuntimeException("ArrayOutputStream close error!", e10.getCause());
                }
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e11) {
                        throw new RuntimeException("ArrayOutputStream close error!", e11.getCause());
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    public static HashMap<String, String> m8566a(String str) {
        HashMap<String, String> map = new HashMap<>();
        for (String str2 : str.split(C6273f.f19308b)) {
            String[] strArrSplit = str2.indexOf(61) == -1 ? new String[]{"Content-Type", str2} : str2.split("=");
            map.put(strArrSplit[0], strArrSplit[1]);
        }
        return map;
    }

    /* renamed from: a */
    private void m8567a(HttpEntity httpEntity, OutputStream outputStream) throws IllegalStateException, IOException {
        InputStream inputStreamM8519a = C3913b.m8519a(httpEntity);
        httpEntity.getContentLength();
        try {
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int i9 = inputStreamM8519a.read(bArr);
                    if (i9 == -1 || this.f7839c.m8582h()) {
                        break;
                    }
                    outputStream.write(bArr, 0, i9);
                    this.f7839c.m8580f();
                }
                outputStream.flush();
                C3929r.m8578a(inputStreamM8519a);
            } catch (Exception e10) {
                e10.getCause();
                throw new IOException("HttpWorker Request Error!" + e10.getLocalizedMessage());
            }
        } catch (Throwable th) {
            C3929r.m8578a(inputStreamM8519a);
            throw th;
        }
    }
}
