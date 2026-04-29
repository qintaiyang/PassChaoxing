package com.networkbench.agent.impl.instrumentation.okhttp2;

import android.text.TextUtils;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.instrumentation.NBSTransactionStateUtil;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.p398b.C29318c;
import com.networkbench.agent.impl.socket.C29649r;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.agent.impl.util.C29710u;
import com.networkbench.agent.impl.util.p430b.C29688c;
import com.squareup.okhttp.Call;
import com.squareup.okhttp.Callback;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.HashMap;
import java.util.UUID;
import org.json.JSONArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSCallExtension extends Call {
    private static final InterfaceC29242e log = C29243f.m117462a();
    private Call impl;
    private boolean isOkhttp2;
    private Request request;
    private NBSTransactionState transactionState;

    /* renamed from: a */
    private void m118591a(final Request request) {
        C29688c.m119730a().m119733a(new Runnable() { // from class: com.networkbench.agent.impl.instrumentation.okhttp2.NBSCallExtension.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C29649r.m119222b(request.url().getHost(), C29709t.m120031a(request.url().getHost()));
                    if (NBSCallExtension.this.transactionState != null) {
                        NBSCallExtension.this.transactionState.setOk2DnsFromThread(true);
                        NBSCallExtension.this.transactionState.setDnsElapse(C29649r.m119221b(request.url().getHost()));
                    }
                } catch (Throwable th2) {
                    C29245h.m117490q("NBSCallExtension calcDnsTime  has an error : " + th2.getMessage());
                }
            }
        });
    }

    /* renamed from: b */
    private NBSTransactionState m118596b() {
        if (this.transactionState == null) {
            this.transactionState = new NBSTransactionState(this.isOkhttp2);
        }
        return this.transactionState;
    }

    public void cancel() {
        this.impl.cancel();
    }

    public void enqueue(Callback callback) {
        this.impl.enqueue(new NBSCallbackExtension(callback, m118596b()));
    }

    public boolean isCanceled() {
        return this.impl.isCanceled();
    }

    public NBSCallExtension(OkHttpClient okHttpClient, Request request) {
        super(okHttpClient, request);
        this.isOkhttp2 = true;
        m118590a(okHttpClient, request);
        Request requestM118589a = m118589a(request, okHttpClient);
        this.request = requestM118589a;
        if (requestM118589a != null) {
            this.transactionState.requestHeaderParam = C29682ag.m119649e(NBSOkHttp2Instrumentation.getHeaderForOkhttp2(requestM118589a.headers()));
        }
        this.impl = okHttpClient.newCall(this.request);
    }

    /* renamed from: a */
    private void m118590a(OkHttpClient okHttpClient, Request request) {
        if (Harvest.isHttp_network_enabled() && request != null) {
            if (m118595a()) {
                NBSOk2Dns.replaceDefaultDns(okHttpClient, m118596b());
            } else {
                m118591a(request);
            }
        }
    }

    public Response execute() throws IOException {
        try {
            m118596b().setTraces();
            Response responseExecute = this.impl.execute();
            m118593a(responseExecute);
            return responseExecute;
        } catch (IOException e11) {
            m118594a(e11, (Response) null);
            throw e11;
        }
    }

    /* renamed from: a */
    private boolean m118595a() {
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

    /* renamed from: a */
    private Request m118589a(Request request, OkHttpClient okHttpClient) {
        if (request == null) {
            return request;
        }
        try {
            if (!Harvest.isHttp_network_enabled()) {
                return request;
            }
            if (this.transactionState == null) {
                this.transactionState = new NBSTransactionState(this.isOkhttp2);
            }
            if (C29705p.m119822v().m119887al()) {
                this.transactionState.setRequestHeaderIdValue(request.header(C29705p.m119822v().f112308h));
            }
            Request.Builder builderNewBuilder = request.newBuilder();
            String strM119890ao = C29705p.m119822v().m119890ao();
            if (!TextUtils.isEmpty(strM119890ao) && C29705p.m119822v().m119887al()) {
                builderNewBuilder.addHeader(C29705p.f112233v, C29705p.m119816a(strM119890ao, C29705p.m119817as()));
            }
            if (C29705p.m119822v().m119893ar()) {
                builderNewBuilder.addHeader(C29705p.f112234w, C29705p.m119822v().m119891ap());
            }
            Request requestBuild = builderNewBuilder.build();
            m118592a(requestBuild, this.transactionState, builderNewBuilder);
            NBSOkHttp2TransactionStateUtil.inspectAndInstrument(this.transactionState, requestBuild);
            return builderNewBuilder.build();
        } catch (Throwable unused) {
            return request;
        }
    }

    /* renamed from: a */
    private void m118593a(Response response) {
        try {
            if (Harvest.isHttp_network_enabled() && !m118596b().isComplete()) {
                NBSOkHttp2TransactionStateUtil.inspectAndInstrumentResponse(m118596b(), response);
            }
        } catch (Throwable th2) {
            C29245h.m117481h("NBSCallExtension checkResponse() : " + th2);
        }
    }

    /* renamed from: a */
    private void m118594a(Exception exc, Response response) {
        try {
            if (Harvest.isHttp_network_enabled()) {
                NBSTransactionState nBSTransactionStateM118596b = m118596b();
                NBSTransactionStateUtil.setErrorCodeFromException(nBSTransactionStateM118596b, exc);
                if (!nBSTransactionStateM118596b.isComplete() && nBSTransactionStateM118596b.end() != null) {
                    if (response != null) {
                        nBSTransactionStateM118596b.setContentType(C29682ag.m119658g(response.header("Content-Type")));
                    }
                    if (nBSTransactionStateM118596b.isError()) {
                        String exception = nBSTransactionStateM118596b.getException() != null ? nBSTransactionStateM118596b.getException() : "";
                        log.mo117454a("error message:" + exception);
                        if (nBSTransactionStateM118596b.isError()) {
                            nBSTransactionStateM118596b.setErrorDataInfo(exception, new HashMap(), "");
                        }
                    }
                    C29680ae.m119551a(new C29318c(nBSTransactionStateM118596b));
                }
            }
        } catch (Exception unused) {
            C29245h.m117481h("NBSCallExtension error() har an error :" + exc);
        }
    }

    /* renamed from: a */
    private void m118592a(Request request, NBSTransactionState nBSTransactionState, Request.Builder builder) {
        try {
            if (C29705p.m119822v().m119905b()) {
                String strReplace = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
                C29245h.m117489p("HttpURLConnection setCrossProcessHeader uuid :" + strReplace);
                JSONArray jSONArray = new JSONArray(C29705p.m119822v().m119849a().toString());
                for (int i11 = 0; i11 < m118587a(jSONArray.length()); i11++) {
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
            C29245h.m117489p(" okhttp2 apms数据格式解析错误!!!" + th2.getMessage());
        }
    }

    /* renamed from: a */
    private int m118587a(int i11) {
        return i11 < 10 ? i11 : C29705p.f112221c;
    }
}
