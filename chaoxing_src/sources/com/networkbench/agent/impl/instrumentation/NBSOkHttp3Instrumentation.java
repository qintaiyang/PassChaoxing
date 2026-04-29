package com.networkbench.agent.impl.instrumentation;

import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.okhttp3.C29544d;
import com.networkbench.agent.impl.okhttp3.NBSOkHttp3Interceptor_;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29705p;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;
import okhttp3.Call;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.OkUrlFactory;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSOkHttp3Instrumentation {
    private static boolean filterNBSInterceptor(List<Interceptor> list) {
        if (list != null && list.size() != 0) {
            ArrayList arrayList = new ArrayList();
            for (Interceptor interceptor : list) {
                if (interceptor instanceof NBSOkHttp3Interceptor_) {
                    arrayList.add(interceptor);
                }
            }
            C29245h.m117494u(" filterNBSInterceptor  removeAll : " + list.removeAll(arrayList));
        }
        return false;
    }

    public static OkHttpClient builderInit(OkHttpClient.Builder builder) {
        synchronized (NBSOkHttp3Instrumentation.class) {
            try {
                if (!C29705p.m119822v().m119846X()) {
                    return builder.build();
                }
                checkNBSInterceptors(builder);
                return C29544d.m118845a(builder);
            } catch (Throwable th2) {
                C29245h.m117475c("OkHttpClient builderInit() has an error : ", th2);
                if (builder == null) {
                    return null;
                }
                return builder.build();
            }
        }
    }

    public static OkHttpClient init() {
        synchronized (NBSOkHttp3Instrumentation.class) {
            try {
                if (C29705p.m119822v().m119846X()) {
                    return C29544d.m118843a();
                }
                return new OkHttpClient();
            } catch (Throwable th2) {
                C29245h.m117475c("OkHttpClient init() has an error : ", th2);
                return new OkHttpClient();
            }
        }
    }

    @NBSReplaceCallSite
    public static Response.Builder body(Response.Builder builder, ResponseBody responseBody) {
        return builder.body(responseBody);
    }

    private static boolean checkNBSInterceptors(OkHttpClient.Builder builder) {
        return filterNBSInterceptor(builder.interceptors());
    }

    @NBSReplaceCallSite
    public static Response.Builder newBuilder(Response response) {
        return response.newBuilder();
    }

    @NBSReplaceCallSite
    public static Call newCall(OkHttpClient okHttpClient, Request request) {
        return okHttpClient.newCall(request);
    }

    public static WebSocket newWebSocket(OkHttpClient okHttpClient, Request request, WebSocketListener webSocketListener) {
        try {
            if (C29705p.m119822v().m119846X()) {
                C29245h.m117481h("NBSOkHttp3Instrumentation newWebSocket begin");
                NBSTransactionState nBSTransactionState = new NBSTransactionState();
                Request.Builder builderNewBuilder = request.newBuilder();
                try {
                    builderNewBuilder.tag(NBSTransactionState.class, nBSTransactionState);
                } catch (Throwable th2) {
                    C29245h.m117481h(" newWebSocket tag error:" + th2);
                }
                return okHttpClient.newWebSocket(builderNewBuilder.build(), webSocketListener);
            }
        } catch (Throwable th3) {
            C29245h.m117481h("NBSOkHttp3Instrumentation newWebSocket error:" + th3.getMessage());
        }
        return okHttpClient.newWebSocket(request, webSocketListener);
    }

    @NBSReplaceCallSite
    public static HttpURLConnection open(OkUrlFactory okUrlFactory, URL url) {
        try {
            url.getHost();
        } catch (Exception e11) {
            C29245h.m117481h("NBSOkHttp3Instrumentation open has an error :" + e11);
        }
        HttpURLConnection httpURLConnectionOpen = okUrlFactory.open(url);
        if (httpURLConnectionOpen == null) {
            return null;
        }
        if (!Harvest.isHttp_network_enabled()) {
            return httpURLConnectionOpen;
        }
        C29245h.m117485l("okhttp3  open gather  begin !!");
        if (httpURLConnectionOpen instanceof HttpsURLConnection) {
            return new NBSHttpsURLConnectionExtension((HttpsURLConnection) httpURLConnectionOpen);
        }
        return new NBSHttpURLConnectionExtension(httpURLConnectionOpen);
    }
}
