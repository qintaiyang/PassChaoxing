package com.networkbench.agent.impl.instrumentation.okhttp2;

import android.util.Log;
import androidx.activity.C0264s;
import com.networkbench.agent.impl.instrumentation.NBSHttpURLConnectionExtension;
import com.networkbench.agent.impl.instrumentation.NBSHttpsURLConnectionExtension;
import com.networkbench.agent.impl.instrumentation.NBSReplaceCallSite;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29710u;
import com.squareup.okhttp.Call;
import com.squareup.okhttp.Headers;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.OkUrlFactory;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.ResponseBody;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSOkHttp2Instrumentation {
    public static int isSpecificOkhttp(String str) {
        try {
            C29710u c29710u = new C29710u(str);
            if (c29710u.m120060a() == 0) {
                return 0;
            }
            if (c29710u.m120060a() < 2) {
                return 1;
            }
            if (c29710u.m120060a() == 2) {
                if (c29710u.m120061b() < 2) {
                    return 1;
                }
            }
            return 2;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static Map<String, List<String>> getHeaderForOkhttp2(Headers headers) {
        if (headers == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = headers.size();
        for (int i11 = 0; i11 < size; i11++) {
            String strName = headers.name(i11);
            List arrayList = (List) linkedHashMap.get(strName);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                linkedHashMap.put(strName, arrayList);
            }
            arrayList.add(headers.value(i11));
        }
        return linkedHashMap;
    }

    @NBSReplaceCallSite
    public static Call newCall(OkHttpClient okHttpClient, Request request) {
        Log.d("TingYun", "OkHttpInstrumentation2 - wrapping newCall");
        return (C29705p.m119822v().m119846X() && isSpecificOkhttp(C29682ag.m119668j()) == 1) ? new NBSCallExtension(okHttpClient, request) : okHttpClient.newCall(request);
    }

    @NBSReplaceCallSite
    public static ResponseBody body(Response response) {
        return response.body();
    }

    public static OkHttpClient init() {
        try {
            if (C29705p.m119822v().m119846X() && isSpecificOkhttp(C29682ag.m119668j()) == 2) {
                NBSOkHttp2Interceptor nBSOkHttp2Interceptor = new NBSOkHttp2Interceptor();
                OkHttpClient okHttpClient = new OkHttpClient();
                okHttpClient.interceptors().add(nBSOkHttp2Interceptor);
                nBSOkHttp2Interceptor.setClient(okHttpClient);
                return okHttpClient;
            }
            return new OkHttpClient();
        } catch (Throwable unused) {
            return new OkHttpClient();
        }
    }

    @NBSReplaceCallSite
    public static HttpURLConnection open(OkUrlFactory okUrlFactory, URL url) {
        HttpURLConnection httpURLConnectionOpen = okUrlFactory.open(url);
        if (httpURLConnectionOpen instanceof HttpsURLConnection) {
            return new NBSHttpsURLConnectionExtension((HttpsURLConnection) httpURLConnectionOpen);
        }
        if (C0264s.m968a(httpURLConnectionOpen)) {
            return new NBSHttpURLConnectionExtension(httpURLConnectionOpen);
        }
        return httpURLConnectionOpen;
    }
}
