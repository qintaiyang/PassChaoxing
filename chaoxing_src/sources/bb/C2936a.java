package bb;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Looper;
import androidx.activity.C0264s;
import anet.channel.util.HttpConstant;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentationHttpClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.RedirectHandler;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.params.HttpClientParams;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.entity.AbstractHttpEntity;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.client.RequestWrapper;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.BasicHttpProcessor;
import org.apache.http.protocol.HttpContext;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: bb.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class C2936a implements HttpClient {

    /* renamed from: d */
    public static long f2977d = 256;

    /* renamed from: e */
    public static final int f2978e = 60000;

    /* renamed from: f */
    public static final String f2979f = "AndroidHttpClient";

    /* renamed from: g */
    public static final HttpRequestInterceptor f2980g = new a();

    /* renamed from: a */
    public final HttpClient f2981a;

    /* renamed from: b */
    public RuntimeException f2982b = new IllegalStateException("AndroidHttpClient created and never closed");

    /* renamed from: c */
    public volatile d f2983c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bb.a$b */
    public class b extends DefaultHttpClient {
        public b(HttpParams params) {
            super(params);
        }

        @Override // org.apache.http.impl.client.DefaultHttpClient, org.apache.http.impl.client.AbstractHttpClient
        public HttpContext createHttpContext() {
            BasicHttpContext basicHttpContext = new BasicHttpContext();
            basicHttpContext.setAttribute("http.authscheme-registry", getAuthSchemes());
            basicHttpContext.setAttribute("http.cookiespec-registry", getCookieSpecs());
            basicHttpContext.setAttribute("http.auth.credentials-provider", getCredentialsProvider());
            return basicHttpContext;
        }

        @Override // org.apache.http.impl.client.DefaultHttpClient, org.apache.http.impl.client.AbstractHttpClient
        public BasicHttpProcessor createHttpProcessor() {
            BasicHttpProcessor basicHttpProcessorCreateHttpProcessor = super.createHttpProcessor();
            basicHttpProcessorCreateHttpProcessor.addRequestInterceptor(C2936a.f2980g);
            basicHttpProcessorCreateHttpProcessor.addRequestInterceptor(new c(C2936a.this, null));
            return basicHttpProcessorCreateHttpProcessor;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bb.a$c */
    public class c implements HttpRequestInterceptor {
        public c() {
        }

        public /* synthetic */ c(C2936a c2936a, a aVar) {
            this();
        }

        @Override // org.apache.http.HttpRequestInterceptor
        public void process(HttpRequest request, HttpContext context) throws HttpException, IOException {
            d dVar = C2936a.this.f2983c;
            if (dVar != null && dVar.m4183c() && (request instanceof HttpUriRequest)) {
                dVar.m4184d(C2936a.m4177n((HttpUriRequest) request, false));
            }
        }
    }

    /* renamed from: f */
    public static AbstractHttpEntity m4170f(byte[] data, ContentResolver resolver) throws IOException {
        if (data.length < m4171g(resolver)) {
            return new ByteArrayEntity(data);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(data);
        gZIPOutputStream.close();
        ByteArrayEntity byteArrayEntity = new ByteArrayEntity(byteArrayOutputStream.toByteArray());
        byteArrayEntity.setContentEncoding("gzip");
        return byteArrayEntity;
    }

    /* renamed from: j */
    public static C2936a m4174j(String userAgent) {
        return m4175k(userAgent, null);
    }

    /* renamed from: e */
    public void m4179e() {
        this.f2983c = null;
    }

    @Override // org.apache.http.client.HttpClient
    public HttpResponse execute(HttpUriRequest request) throws IOException {
        HttpClient httpClient = this.f2981a;
        return !C0264s.m968a(httpClient) ? httpClient.execute(request) : NBSInstrumentationHttpClient.execute(httpClient, request);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bb.a$a */
    public class a implements HttpRequestInterceptor {
        @Override // org.apache.http.HttpRequestInterceptor
        public void process(HttpRequest request, HttpContext context) {
            if (Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper()) {
                throw new RuntimeException("This thread forbids HTTP requests");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bb.a$d */
    public static class d {

        /* renamed from: a */
        public final String f2986a;

        /* renamed from: b */
        public final int f2987b;

        /* renamed from: c */
        public final boolean m4183c() {
            return false;
        }

        public d(String tag, int level) {
            this.f2986a = tag;
            this.f2987b = level;
        }

        /* renamed from: d */
        public final void m4184d(String message) {
            C6335d.m22919d().mo22905d(this.f2986a, message);
        }
    }

    /* renamed from: g */
    public static long m4171g(ContentResolver resolver) {
        return f2977d;
    }

    /* renamed from: i */
    public static void m4173i(HttpRequest request) {
        request.addHeader("Accept-Encoding", "gzip");
    }

    /* renamed from: k */
    public static C2936a m4175k(String userAgent, Context context) {
        BasicHttpParams basicHttpParams = new BasicHttpParams();
        HttpConnectionParams.setStaleCheckingEnabled(basicHttpParams, false);
        HttpConnectionParams.setConnectionTimeout(basicHttpParams, 60000);
        HttpConnectionParams.setSoTimeout(basicHttpParams, 60000);
        HttpConnectionParams.setSocketBufferSize(basicHttpParams, 8192);
        HttpProtocolParams.setUserAgent(basicHttpParams, userAgent);
        HttpClientParams.setRedirecting(basicHttpParams, false);
        return new C2936a(basicHttpParams);
    }

    /* renamed from: n */
    public static String m4177n(HttpUriRequest request, boolean logAuthToken) throws IOException {
        HttpEntity entity;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("curl ");
        for (Header header : request.getAllHeaders()) {
            if (logAuthToken || (!header.getName().equals("Authorization") && !header.getName().equals(HttpConstant.COOKIE))) {
                sb2.append("--header \"");
                sb2.append(header.toString().trim());
                sb2.append("\" ");
            }
        }
        URI uri = request.getURI();
        if (request instanceof RequestWrapper) {
            HttpRequest original = ((RequestWrapper) request).getOriginal();
            if (original instanceof HttpUriRequest) {
                uri = ((HttpUriRequest) original).getURI();
            }
        }
        sb2.append("\"");
        sb2.append(uri);
        sb2.append("\"");
        if ((request instanceof HttpEntityEnclosingRequest) && (entity = ((HttpEntityEnclosingRequest) request).getEntity()) != null && entity.isRepeatable()) {
            if (entity.getContentLength() < 1024) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                entity.writeTo(byteArrayOutputStream);
                String string = byteArrayOutputStream.toString();
                sb2.append(" --data-ascii \"");
                sb2.append(string);
                sb2.append("\"");
            } else {
                sb2.append(" [TOO MUCH DATA TO INCLUDE]");
            }
        }
        return sb2.toString();
    }

    /* renamed from: d */
    public void m4178d() {
        if (this.f2982b != null) {
            getConnectionManager().shutdown();
            this.f2982b = null;
        }
    }

    @Override // org.apache.http.client.HttpClient
    public HttpResponse execute(HttpUriRequest request, HttpContext context) throws IOException {
        HttpClient httpClient = this.f2981a;
        return !C0264s.m968a(httpClient) ? httpClient.execute(request, context) : NBSInstrumentationHttpClient.execute(httpClient, request, context);
    }

    @Override // org.apache.http.client.HttpClient
    public ClientConnectionManager getConnectionManager() {
        return this.f2981a.getConnectionManager();
    }

    @Override // org.apache.http.client.HttpClient
    public HttpParams getParams() {
        return this.f2981a.getParams();
    }

    /* renamed from: m */
    public void m4180m(RedirectHandler redirectHandler) {
        ((DefaultHttpClient) this.f2981a).setRedirectHandler(redirectHandler);
    }

    public C2936a(HttpParams params) {
        this.f2981a = new b(params);
    }

    /* renamed from: h */
    public static InputStream m4172h(HttpEntity entity) throws IllegalStateException, IOException {
        Header contentEncoding;
        String value;
        InputStream content = entity.getContent();
        if (content != null && (contentEncoding = entity.getContentEncoding()) != null && (value = contentEncoding.getValue()) != null && value.contains("gzip")) {
            return new GZIPInputStream(content);
        }
        return content;
    }

    /* renamed from: l */
    public static long m4176l(String dateString) {
        return C2937b.m4189e(dateString);
    }

    @Override // org.apache.http.client.HttpClient
    public HttpResponse execute(HttpHost target, HttpRequest request) throws IOException {
        HttpClient httpClient = this.f2981a;
        return !C0264s.m968a(httpClient) ? httpClient.execute(target, request) : NBSInstrumentationHttpClient.execute(httpClient, target, request);
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.f2982b != null) {
            C6335d.m22919d().mo22908e(f2979f, "Leak found", this.f2982b);
            this.f2982b = null;
        }
    }

    @Override // org.apache.http.client.HttpClient
    public HttpResponse execute(HttpHost target, HttpRequest request, HttpContext context) throws IOException {
        HttpClient httpClient = this.f2981a;
        return !C0264s.m968a(httpClient) ? httpClient.execute(target, request, context) : NBSInstrumentationHttpClient.execute(httpClient, target, request, context);
    }

    @Override // org.apache.http.client.HttpClient
    public <T> T execute(HttpUriRequest httpUriRequest, ResponseHandler<? extends T> responseHandler) throws IOException {
        HttpClient httpClient = this.f2981a;
        return !C0264s.m968a(httpClient) ? (T) httpClient.execute(httpUriRequest, responseHandler) : (T) NBSInstrumentationHttpClient.execute(httpClient, httpUriRequest, responseHandler);
    }

    @Override // org.apache.http.client.HttpClient
    public <T> T execute(HttpUriRequest httpUriRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) throws IOException {
        HttpClient httpClient = this.f2981a;
        return !C0264s.m968a(httpClient) ? (T) httpClient.execute(httpUriRequest, responseHandler, httpContext) : (T) NBSInstrumentationHttpClient.execute(httpClient, httpUriRequest, responseHandler, httpContext);
    }

    @Override // org.apache.http.client.HttpClient
    public <T> T execute(HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler) throws IOException {
        HttpClient httpClient = this.f2981a;
        return !C0264s.m968a(httpClient) ? (T) httpClient.execute(httpHost, httpRequest, responseHandler) : (T) NBSInstrumentationHttpClient.execute(httpClient, httpHost, httpRequest, responseHandler);
    }

    @Override // org.apache.http.client.HttpClient
    public <T> T execute(HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) throws IOException {
        HttpClient httpClient = this.f2981a;
        return !C0264s.m968a(httpClient) ? (T) httpClient.execute(httpHost, httpRequest, responseHandler, httpContext) : (T) NBSInstrumentationHttpClient.execute(httpClient, httpHost, httpRequest, responseHandler, httpContext);
    }
}
