package com.chaoxing.mobile.http.log;

import android.os.SystemClock;
import android.webkit.CookieManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.http.log.HttpLog;
import com.chaoxing.mobile.http.log.HttpRequest;
import com.chaoxing.mobile.http.log.HttpResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.BufferedSource;
import okio.C38223l;
import okio.C38239s0;
import p546ei.C32817a;
import p678j9.AbstractC35103n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.http.log.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16071b extends AbstractC35103n {

    /* renamed from: c */
    public static final List<HttpUrl> f57519c = new ArrayList();

    /* renamed from: b */
    public final boolean f57520b;

    /* renamed from: c */
    public static void m62224c(String url) {
        HttpUrl httpUrl;
        if (url == null || (httpUrl = HttpUrl.parse(url)) == null || m62226e(httpUrl)) {
            return;
        }
        f57519c.add(httpUrl);
    }

    /* renamed from: d */
    public static boolean m62225d(String url) {
        HttpUrl httpUrl;
        if (url == null || (httpUrl = HttpUrl.parse(url)) == null) {
            return false;
        }
        return m62226e(httpUrl);
    }

    /* renamed from: e */
    public static boolean m62226e(HttpUrl httpUrl) {
        if (httpUrl == null) {
            return false;
        }
        Iterator<HttpUrl> it = f57519c.iterator();
        while (it.hasNext()) {
            if (m62227h(httpUrl, it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public static boolean m62227h(HttpUrl url, HttpUrl url2) {
        if (url == url2 || Objects.equals(url.toString(), url2.toString())) {
            return true;
        }
        return Objects.equals(url.host(), url2.host()) && Objects.equals(url.encodedPath(), url2.encodedPath());
    }

    /* renamed from: i */
    public static void m62228i(String url) {
        HttpUrl httpUrl;
        if (url == null || (httpUrl = HttpUrl.parse(url)) == null) {
            return;
        }
        Iterator<HttpUrl> it = f57519c.iterator();
        while (it.hasNext()) {
            if (m62227h(it.next(), httpUrl)) {
                it.remove();
                return;
            }
        }
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        HttpTime httpTime = new HttpTime();
        httpTime.setStartTime(SystemClock.elapsedRealtime());
        httpTime.setStartTimeF(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.sss", Locale.US).format(new Date()));
        ThreadLocal<HttpTime> threadLocal = C32817a.f126487d;
        threadLocal.set(httpTime);
        HttpResponse httpResponseM62230g = null;
        try {
            Request request = chain.request();
            HttpRequest httpRequestM62229f = m62229f(request);
            ThreadLocal<HttpRequest> threadLocal2 = C32817a.f126485b;
            threadLocal2.set(httpRequestM62229f);
            Response responseProceed = chain.proceed(request);
            if (this.f57520b || !responseProceed.isSuccessful() || m62225d(chain.request().url().toString())) {
                httpResponseM62230g = m62230g(responseProceed);
                C32817a.f126486c.set(httpResponseM62230g);
            }
            HttpRequest httpRequest = threadLocal2.get();
            if (httpRequest != null && httpTime.getCallTime() > 0) {
                if (httpResponseM62230g != null) {
                    try {
                        C6335d.m22919d().m23008u().m22986L().mo22952m(new HttpLog.C16065b().m62207e(chain.request().url().toString()).m62205c(httpRequest).m62206d(httpResponseM62230g).m62204b(httpTime).m62203a().string());
                    } finally {
                    }
                }
                threadLocal2.remove();
                C32817a.f126486c.remove();
                threadLocal.remove();
            }
            return responseProceed;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                ThreadLocal<HttpRequest> threadLocal3 = C32817a.f126485b;
                HttpRequest httpRequest2 = threadLocal3.get();
                if (httpRequest2 != null && httpTime.getCallTime() > 0) {
                    try {
                        C6335d.m22919d().m23008u().m22986L().mo22955z(new HttpLog.C16065b().m62207e(chain.request().url().toString()).m62205c(httpRequest2).m62206d(httpResponseM62230g).m62204b(httpTime).m62203a().string(), th2);
                        threadLocal3.remove();
                        C32817a.f126486c.remove();
                        C32817a.f126487d.remove();
                    } finally {
                    }
                }
                throw th3;
            }
        }
    }

    public C16071b(int index, boolean debug) {
        super(index);
        this.f57520b = debug;
    }

    /* renamed from: f */
    public final HttpRequest m62229f(Request request) throws IOException {
        long jContentLength;
        String string = null;
        if (request.body() != null && request.body().contentType() != null) {
            MediaType mediaTypeContentType = request.body().contentType();
            if (mediaTypeContentType != null) {
                string = mediaTypeContentType.toString();
            }
            jContentLength = request.body().contentLength();
        } else {
            jContentLength = 0;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HttpUrl httpUrlUrl = request.url();
        int iQuerySize = httpUrlUrl.querySize();
        for (int i11 = 0; i11 < iQuerySize; i11++) {
            linkedHashMap.put(httpUrlUrl.queryParameterName(i11), httpUrlUrl.queryParameterValue(i11));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if ("POST".equalsIgnoreCase(request.method())) {
            RequestBody requestBodyBody = request.body();
            if (requestBodyBody instanceof FormBody) {
                FormBody formBody = (FormBody) requestBodyBody;
                int size = formBody.size();
                for (int i12 = 0; i12 < size; i12++) {
                    linkedHashMap2.put(formBody.name(i12), formBody.value(i12));
                }
            }
        }
        return new HttpRequest.C16067b().m62214g(request.method()).m62210c(string).m62209b(jContentLength).m62213f(request.headers().toMultimap()).m62211d(CookieManager.getInstance().getCookie(request.url().toString())).m62215h(linkedHashMap).m62212e(linkedHashMap2).m62208a();
    }

    /* renamed from: g */
    public final HttpResponse m62230g(Response response) {
        long jContentLength;
        String string;
        String strUtf8 = null;
        if (response.body() != null && response.body().contentType() != null) {
            MediaType mediaTypeContentType = response.body().contentType();
            if (mediaTypeContentType != null) {
                string = mediaTypeContentType.toString();
            } else {
                string = null;
            }
            jContentLength = response.body().contentLength();
        } else {
            jContentLength = 0;
            string = null;
        }
        if (m62225d(response.request().url().toString()) && response.isSuccessful() && response.body() != null) {
            try {
                BufferedSource bufferedSourceSource = response.body().source();
                bufferedSourceSource.request(Long.MAX_VALUE);
                C38223l c38223lClone = bufferedSourceSource.mo157158k().clone();
                try {
                    strUtf8 = C38239s0.m157770e(c38223lClone).mo157139I().utf8();
                    if (c38223lClone != null) {
                        c38223lClone.close();
                    }
                } finally {
                }
            } catch (Exception unused) {
            }
        }
        return new HttpResponse.C16069b().m62218c(response.code()).m62221f(response.headers().toMultimap()).m62220e(string).m62219d(jContentLength).m62217b(strUtf8).m62216a();
    }
}
