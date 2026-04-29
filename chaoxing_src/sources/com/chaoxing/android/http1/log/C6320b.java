package com.chaoxing.android.http1.log;

import android.os.SystemClock;
import android.webkit.CookieManager;
import com.chaoxing.android.http1.log.HttpLog;
import com.chaoxing.android.http1.log.HttpRequest;
import com.chaoxing.android.http1.log.HttpResponse;
import com.chaoxing.android.log.C6335d;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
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
import p1078x9.C41342b;
import p1115y9.C41617a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: com.chaoxing.android.http1.log.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6320b implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        HttpTime httpTime = new HttpTime();
        httpTime.setStartTimeL(SystemClock.elapsedRealtime());
        httpTime.setStartTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.sss", Locale.US).format(new Date()));
        ThreadLocal<HttpTime> threadLocal = C41617a.f151086c;
        threadLocal.set(httpTime);
        HttpResponse httpResponseM22890b = null;
        try {
            Request request = chain.request();
            HttpRequest httpRequestM22889a = m22889a(request);
            ThreadLocal<HttpRequest> threadLocal2 = C41617a.f151084a;
            threadLocal2.set(httpRequestM22889a);
            Response responseProceed = chain.proceed(request);
            if (C41342b.m167343c().f150238b || !responseProceed.isSuccessful() || C41342b.m167344d(chain.request().url().toString())) {
                httpResponseM22890b = m22890b(responseProceed);
                C41617a.f151085b.set(httpResponseM22890b);
            }
            HttpRequest httpRequest = threadLocal2.get();
            if (httpRequest != null && httpTime.getCallTime() > 0) {
                if (httpResponseM22890b != null) {
                    try {
                        C6335d.m22919d().m23008u().m22986L().mo22952m(new HttpLog.C6314b().m22872e(chain.request().url().toString()).m22870c(httpRequest).m22871d(httpResponseM22890b).m22869b(httpTime).m22868a().string());
                    } finally {
                    }
                }
                threadLocal2.remove();
                C41617a.f151085b.remove();
                threadLocal.remove();
            }
            return responseProceed;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                ThreadLocal<HttpRequest> threadLocal3 = C41617a.f151084a;
                HttpRequest httpRequest2 = threadLocal3.get();
                if (httpRequest2 != null && httpTime.getCallTime() > 0) {
                    try {
                        C6335d.m22919d().m23008u().m22986L().mo22955z(new HttpLog.C6314b().m22872e(chain.request().url().toString()).m22870c(httpRequest2).m22871d(httpResponseM22890b).m22869b(httpTime).m22868a().string(), th2);
                        threadLocal3.remove();
                        C41617a.f151085b.remove();
                        C41617a.f151086c.remove();
                    } finally {
                    }
                }
                throw th3;
            }
        }
    }

    /* renamed from: a */
    public final HttpRequest m22889a(Request request) throws IOException {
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
        return new HttpRequest.C6316b().m22879g(request.method()).m22875c(string).m22874b(jContentLength).m22878f(request.headers().toMultimap()).m22876d(CookieManager.getInstance().getCookie(request.url().toString())).m22880h(linkedHashMap).m22877e(linkedHashMap2).m22873a();
    }

    /* renamed from: b */
    public final HttpResponse m22890b(Response response) {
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
        if (C41342b.m167344d(response.request().url().toString()) && response.isSuccessful() && response.body() != null) {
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
        return new HttpResponse.C6318b().m22883c(response.code()).m22886f(response.headers().toMultimap()).m22885e(string).m22884d(jContentLength).m22882b(strUtf8).m22881a();
    }
}
