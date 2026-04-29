package com.networkbench.agent.impl.okhttp3;

import android.text.TextUtils;
import android.util.Log;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HttpLibType;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.session.network.NBSNetworkCallbackManager;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.Logger;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.UUID;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.C38223l;
import org.json.JSONArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSOkHttp3Interceptor_ implements Interceptor {

    /* renamed from: a */
    private static final InterfaceC29242e f111507a = C29243f.m117462a();

    /* renamed from: b */
    private static final String f111508b = "NBSAgent.NBSOkHttp3Interceptor_";

    /* renamed from: c */
    private InterfaceC29547g f111509c = new C29542b();

    /* renamed from: d */
    private OkHttpClient f111510d;

    /* renamed from: a */
    private NBSTransactionState m118819a(Request request) {
        try {
            if (request.tag(NBSTransactionState.class) != null) {
                f111507a.mo117454a("get transactionState tag from reqeust");
                return (NBSTransactionState) request.tag(NBSTransactionState.class);
            }
        } catch (Throwable th2) {
            f111507a.mo117461e("error getTransactionState:" + th2.getMessage());
        }
        return new NBSTransactionState();
    }

    /* renamed from: b */
    private long m118824b(Request request) {
        if (request != null && request.body() != null) {
            try {
                return request.body().contentLength();
            } catch (Throwable th2) {
                f111507a.mo117460d("getRequestBodyLength error:" + th2.getMessage());
            }
        }
        return 0L;
    }

    /* renamed from: c */
    private String m118825c(Request request) {
        C38223l c38223l = null;
        try {
            if (request.body() == null) {
                return "";
            }
            Request requestBuild = request.newBuilder().build();
            C38223l c38223l2 = new C38223l();
            try {
                requestBuild.body().writeTo(c38223l2);
                String strMo157140K = c38223l2.mo157140K();
                c38223l2.close();
                return strMo157140K;
            } catch (Throwable unused) {
                c38223l = c38223l2;
                if (c38223l != null) {
                    c38223l.close();
                }
                return "";
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: d */
    private String m118826d(Request request) {
        return !C29713x.m120074c(request.header("Content-Type")) ? request.header("Content-Type") : (request.body() == null || request.body().contentType() == null) ? "" : request.body().contentType().toString();
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (request == null || !Harvest.isHttp_network_enabled()) {
            return chain.proceed(request);
        }
        NBSTransactionState nBSTransactionStateM118819a = m118819a(request);
        nBSTransactionStateM118819a.setokhttp3(true);
        C29544d.f111526a.set(nBSTransactionStateM118819a);
        C29245h.m117495v("intercept new nbsTransactionState:" + nBSTransactionStateM118819a.toString());
        try {
            nBSTransactionStateM118819a.setHttpLibType(HttpLibType.OkHttp);
            if (this.f111509c == null) {
                this.f111509c = new C29542b();
            }
            this.f111509c.mo118839a();
            try {
                request = m118821a(request, nBSTransactionStateM118819a);
                this.f111509c.mo118837a(request, nBSTransactionStateM118819a);
            } catch (Throwable th2) {
                f111507a.mo117455a("okhttp3.0 -> setCrossProcessHeader occur an error", th2);
            }
            try {
                nBSTransactionStateM118819a.requestHeaderParam = C29682ag.m119649e(request.headers().toMultimap());
                if (C29713x.m120074c(request.header("Content-Type")) && !C29713x.m120074c(m118826d(request))) {
                    nBSTransactionStateM118819a.requestHeaderParam.put("content-type", m118826d(request));
                }
            } catch (Throwable th3) {
                C29245h.m117478e("Util.getHeader  has error .... " + th3);
            }
            if (NBSNetworkCallbackManager.instance.isEnableNetworkContentRecord() && C29682ag.m119683s(m118826d(request))) {
                String strM118825c = m118825c(request);
                if (!C29713x.m120074c(strM118825c)) {
                    Logger.debug(f111508b, "okhttp3 requestBody is:" + strM118825c + ", bodyMaxLength:" + ((int) C29682ag.m119679o()));
                    nBSTransactionStateM118819a.setRequestBody(C29713x.m120068a(strM118825c, (int) C29682ag.m119679o()));
                }
            }
        } catch (Throwable th4) {
            f111507a.mo117455a("okhttp3 intercept error", th4);
        }
        OkHttpClient okHttpClient = this.f111510d;
        if (okHttpClient != null && okHttpClient.dns() != null) {
            C29543c.m118841a(this.f111510d, nBSTransactionStateM118819a);
        }
        try {
            Response responseProceed = chain.proceed(request);
            C29245h.m117495v("intercept  response " + C29544d.f111526a.get().toString());
            try {
                nBSTransactionStateM118819a.responseHeaderParam = C29682ag.m119649e(responseProceed.headers().toMultimap());
                nBSTransactionStateM118819a.setContentType(C29682ag.m119658g(responseProceed.header("Content-Type")));
                nBSTransactionStateM118819a.setBytesSent(m118824b(request));
            } catch (Exception e11) {
                f111507a.mo117455a("NBSOkHttp3Interceptor_. getContentType occur an error", e11);
            }
            if (this.f111509c.mo118839a() || responseProceed != null) {
                try {
                    this.f111509c.mo118838a(responseProceed, nBSTransactionStateM118819a);
                } catch (Exception e12) {
                    f111507a.mo117460d("NBSOkHttp3Interceptor_  intercept()---> responseFinished  has an error : " + e12);
                }
            }
            ResponseBody responseBodyBody = responseProceed.body();
            if (responseBodyBody != null) {
                try {
                    if (NBSNetworkCallbackManager.instance.isEnableNetworkContentRecord() && C29682ag.m119683s(responseProceed.header("Content-Type"))) {
                        nBSTransactionStateM118819a.setResponseBody(C29713x.m120068a(m118820a(responseBodyBody, C29682ag.m119679o(), responseProceed.header("Content-Type")), (int) C29682ag.m119679o()));
                    }
                } catch (Throwable th5) {
                    Logger.error(f111508b, "error process info", th5);
                    responseProceed.newBuilder().body(responseProceed.body()).build();
                }
            }
            if (responseBodyBody != null && C29544d.f111528c.size() > 0) {
                for (int i11 = 0; i11 < C29544d.f111528c.size(); i11++) {
                    if (responseBodyBody.getClass().getName().startsWith(C29544d.f111528c.get(i11))) {
                        return responseProceed.newBuilder().body(responseProceed.body()).build();
                    }
                }
            }
            return responseProceed.newBuilder().body(new C29545e(responseProceed.body(), nBSTransactionStateM118819a, m118823a(responseProceed))).build();
        } catch (IOException e13) {
            if (this.f111509c.mo118839a()) {
                try {
                    this.f111509c.mo118836a(nBSTransactionStateM118819a, e13);
                } catch (Exception e14) {
                    f111507a.mo117460d("NBSOkHttp3Interceptor_  intercept() --->httpError has an error : " + e14);
                }
            }
            throw e13;
        }
    }

    public void setClient(OkHttpClient okHttpClient) {
        this.f111510d = okHttpClient;
    }

    public NBSOkHttp3Interceptor_() {
        Log.d("TingYun", "OkHttpInstrumentation3 - wrapping Instructor");
    }

    /* renamed from: a */
    private boolean m118823a(Response response) {
        try {
            return !TextUtils.isEmpty(response.header("Content-Range", ""));
        } catch (Throwable th2) {
            f111507a.mo117455a("isContentRangeHeaderExist happened error", th2);
            return false;
        }
    }

    /* renamed from: a */
    private Request m118821a(Request request, NBSTransactionState nBSTransactionState) {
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
            m118822a(builderNewBuilder.build(), nBSTransactionState, builderNewBuilder);
            return builderNewBuilder.build();
        } catch (Exception e11) {
            f111507a.mo117460d("NBSOkHttp3Interceptor_  setCrossProcessHeader---> has an error : " + e11);
            return request;
        }
    }

    /* renamed from: a */
    private void m118822a(Request request, NBSTransactionState nBSTransactionState, Request.Builder builder) {
        try {
            if (C29705p.m119822v().m119905b()) {
                String strReplace = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
                C29245h.m117489p("OKhttp3 setCrossProcessHeader uuid :" + strReplace);
                JSONArray jSONArray = new JSONArray(C29705p.m119822v().m119849a().toString());
                C29245h.m117489p("okhttp3 setCrossProcessHeader apmsIssue  length :" + jSONArray.length());
                for (int i11 = 0; i11 < m118818a(jSONArray.length()); i11++) {
                    String string = jSONArray.getString(i11);
                    C29245h.m117489p("okhttp3 setCrossProcessHeader apms  :" + string);
                    if (TextUtils.isEmpty(request.header(string))) {
                        builder.addHeader(string, strReplace);
                        nBSTransactionState.setUUid(strReplace);
                    } else {
                        nBSTransactionState.getApmsList().put(string, request.header(string));
                        C29245h.m117489p("okhttp3 setCrossProcessHeader  apmsList  :" + string);
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            C29245h.m117489p(" okhttp3 apms数据格式解析错误!!!" + th2.getMessage());
        }
    }

    /* renamed from: a */
    private int m118818a(int i11) {
        return i11 < 10 ? i11 : C29705p.f112221c;
    }

    /* renamed from: a */
    private String m118820a(ResponseBody responseBody, long j11, String str) throws IOException {
        try {
            BufferedSource bufferedSourceSource = responseBody.source();
            bufferedSourceSource.request(j11);
            C38223l c38223lMo157158k = bufferedSourceSource.mo157158k();
            if (responseBody.contentLength() == 0) {
                return "";
            }
            String str2 = "utf-8";
            if (C29682ag.m119684t(str)) {
                str2 = "GBK";
            }
            return c38223lMo157158k.clone().mo157137F(Charset.forName(str2));
        } catch (Throwable th2) {
            Logger.error(f111508b, "get response body error:", th2);
            return "";
        }
    }
}
