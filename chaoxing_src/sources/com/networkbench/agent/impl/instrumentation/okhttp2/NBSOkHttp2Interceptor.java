package com.networkbench.agent.impl.instrumentation.okhttp2;

import android.text.TextUtils;
import android.util.Log;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HttpLibType;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.socket.C29649r;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.agent.impl.util.C29710u;
import com.squareup.okhttp.Interceptor;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.UUID;
import org.json.JSONArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSOkHttp2Interceptor implements Interceptor {
    private static final InterfaceC29242e log = C29243f.m117462a();
    private OkHttpClient client;
    private final NBSOKHttp2Reporter mEventReporter = new NBSOKHttp2Reporter();

    /* renamed from: a */
    private long m118608a(Request request) {
        if (request != null && request.body() != null) {
            try {
                return request.body().contentLength();
            } catch (Throwable th2) {
                log.mo117460d("getRequestBodyLength error:" + th2.getMessage());
            }
        }
        return 0L;
    }

    public void setClient(OkHttpClient okHttpClient) {
        this.client = okHttpClient;
    }

    public NBSOkHttp2Interceptor() {
        Log.d("TingYun", "OkHttpInstrumentation2 - wrapping Instructor");
    }

    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (request != null && Harvest.isHttp_network_enabled()) {
            NBSTransactionState nBSTransactionState = new NBSTransactionState();
            try {
                nBSTransactionState.setHttpLibType(HttpLibType.OkHttp);
                this.mEventReporter.isEnabled();
                try {
                    request = m118609a(request, nBSTransactionState);
                    this.mEventReporter.requestFinished(request, nBSTransactionState);
                } catch (Exception e11) {
                    log.mo117455a("okhttp2.0 -> setCrossProcessHeader occur an error", e11);
                }
                try {
                    nBSTransactionState.requestHeaderParam = C29682ag.m119649e(NBSOkHttp2Instrumentation.getHeaderForOkhttp2(request.headers()));
                } catch (Throwable unused) {
                    C29245h.m117478e("Util.getHeader  has error .... ");
                }
            } catch (Throwable th2) {
                log.mo117455a("okhttp2 intercept error", th2);
            }
            if (this.client != null) {
                if (m118611a()) {
                    NBSOk2Dns.replaceDefaultDns(this.client, nBSTransactionState);
                } else {
                    C29649r.m119222b(request.url().getHost(), C29709t.m120031a(request.url().getHost()));
                    nBSTransactionState.setDnsElapse(C29649r.m119221b(request.url().getHost()));
                }
            }
            try {
                Response responseProceed = chain.proceed(request);
                try {
                    nBSTransactionState.responseHeaderParam = C29682ag.m119649e(NBSOkHttp2Instrumentation.getHeaderForOkhttp2(responseProceed.headers()));
                    nBSTransactionState.setContentType(C29682ag.m119658g(responseProceed.header("Content-Type")));
                    nBSTransactionState.setBytesSent(m118608a(request));
                } catch (Exception e12) {
                    log.mo117455a("NBSOkHttp2Interceptor_. getContentType occur an error", e12);
                }
                if (this.mEventReporter.isEnabled() || responseProceed != null) {
                    try {
                        this.mEventReporter.responseFinished(responseProceed, nBSTransactionState);
                    } catch (Exception e13) {
                        log.mo117460d("NBSOkHttp2Interceptor_  intercept()---> responseFinished  has an error : " + e13);
                    }
                }
                return responseProceed.newBuilder().body(new NBSPrebufferedResponseBody(responseProceed.body(), nBSTransactionState, m118612a(responseProceed))).build();
            } catch (IOException e14) {
                if (this.mEventReporter.isEnabled()) {
                    try {
                        this.mEventReporter.httpError(nBSTransactionState, e14);
                    } catch (Exception e15) {
                        log.mo117460d("NBSOkHttp2Interceptor_  intercept() --->httpError has an error : " + e15);
                    }
                }
                throw e14;
            }
        }
        return chain.proceed(request);
    }

    /* renamed from: a */
    private boolean m118612a(Response response) {
        try {
            return !TextUtils.isEmpty(response.header("Content-Range", ""));
        } catch (Throwable th2) {
            log.mo117455a("isContentRangeHeaderExist happened error", th2);
            return false;
        }
    }

    /* renamed from: a */
    private Request m118609a(Request request, NBSTransactionState nBSTransactionState) {
        try {
            Request.Builder builderNewBuilder = request.newBuilder();
            if (nBSTransactionState == null) {
                nBSTransactionState = new NBSTransactionState();
            }
            if (C29705p.m119822v().m119887al()) {
                nBSTransactionState.setRequestHeaderIdValue(request.header(C29705p.m119822v().f112308h));
            }
            String strM119890ao = C29705p.m119822v().m119890ao();
            if (!TextUtils.isEmpty(strM119890ao) && C29705p.m119822v().m119887al()) {
                builderNewBuilder.addHeader(C29705p.f112233v, C29705p.m119816a(strM119890ao, C29705p.m119817as()));
            }
            if (C29705p.m119822v().m119893ar()) {
                builderNewBuilder.addHeader(C29705p.f112234w, C29705p.m119822v().m119891ap());
            }
            m118610a(builderNewBuilder.build(), nBSTransactionState, builderNewBuilder);
            if (request.tag() == null) {
                log.mo117454a("set request tag");
                builderNewBuilder.tag(nBSTransactionState);
            }
            return builderNewBuilder.build();
        } catch (Exception e11) {
            log.mo117460d("NBSOkHttp2Interceptor setCrossProcessHeader---> has an error : " + e11);
            return request;
        }
    }

    /* renamed from: a */
    private void m118610a(Request request, NBSTransactionState nBSTransactionState, Request.Builder builder) {
        try {
            if (C29705p.m119822v().m119905b()) {
                String strReplace = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
                C29245h.m117489p("HttpURLConnection setCrossProcessHeader uuid :" + strReplace);
                JSONArray jSONArray = new JSONArray(C29705p.m119822v().m119849a().toString());
                for (int i11 = 0; i11 < m118607a(jSONArray.length()); i11++) {
                    String string = jSONArray.getString(i11);
                    C29245h.m117489p("okhttp2 setCrossProcessHeader apms  :" + string);
                    if (TextUtils.isEmpty(request.header(string))) {
                        builder.addHeader(string, strReplace);
                        nBSTransactionState.setUUid(strReplace);
                        C29245h.m117489p("okhttp2 setCrossProcessHeader apms  :" + string + "------  uuid : " + strReplace);
                    } else {
                        nBSTransactionState.getApmsList().put(string, request.header(string));
                        C29245h.m117489p("okhttp2 setCrossProcessHeader  apmsList  :" + string);
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            C29245h.m117489p(" okhttp2 apms数据格式解析错误!!!" + th2.getMessage());
        }
    }

    /* renamed from: a */
    private int m118607a(int i11) {
        return i11 < 10 ? i11 : C29705p.f112221c;
    }

    /* renamed from: a */
    private boolean m118611a() {
        boolean z11 = false;
        try {
            C29710u c29710u = new C29710u(C29682ag.m119668j());
            if (c29710u.m120060a() == 2) {
                if (c29710u.m120061b() >= 6) {
                    z11 = true;
                }
            }
        } catch (Throwable th2) {
            log.mo117461e("get okhttp2 version error:" + th2);
        }
        log.mo117454a("okhttp2 dns interface is " + z11);
        return z11;
    }
}
