package com.networkbench.agent.impl.okhttp3;

import android.text.TextUtils;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HttpLibType;
import com.networkbench.agent.impl.instrumentation.NBSNetworkProcessHeader;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.instrumentation.NBSTransactionStateUtil;
import com.networkbench.agent.impl.p374a.p375a.C29107b;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.p398b.C29318c;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.NBSAndroidAgentImpl;
import java.io.IOException;
import java.util.HashMap;
import java.util.TreeMap;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.okhttp3.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29542b implements InterfaceC29547g {

    /* renamed from: a */
    private static final InterfaceC29242e f111520a = C29243f.m117462a();

    /* renamed from: b */
    private volatile boolean f111521b = true;

    /* renamed from: b */
    private static void m118834b(NBSTransactionState nBSTransactionState, Response response) {
        if (nBSTransactionState.getStatusCode() >= 400) {
            TreeMap treeMap = new TreeMap();
            Headers headers = response.headers();
            if (headers != null && headers.size() > 0) {
                for (String str : headers.names()) {
                    String str2 = headers.get(str);
                    if (str2 != null) {
                        treeMap.put(str, str2);
                    }
                }
            }
            String exception = nBSTransactionState.getException() != null ? nBSTransactionState.getException() : "";
            if (TextUtils.isEmpty(response.message())) {
                nBSTransactionState.setErrorDataInfo(exception, treeMap, "");
            } else {
                nBSTransactionState.setErrorDataInfo(response.message(), treeMap, exception);
            }
        }
    }

    @Override // com.networkbench.agent.impl.okhttp3.InterfaceC29547g
    /* renamed from: a */
    public boolean mo118839a() {
        return this.f111521b;
    }

    /* renamed from: a */
    public static void m118831a(NBSTransactionState nBSTransactionState, String str, int i11, int i12) {
        if (str != null && !"".equals(str) && C29705p.m119822v().m119887al()) {
            nBSTransactionState.setAppData(str);
        }
        nBSTransactionState.setBytesReceivedContent(i11);
        nBSTransactionState.setStatusCode(i12);
    }

    /* renamed from: c */
    private static void m118835c(NBSTransactionState nBSTransactionState, Response response) {
        m118834b(nBSTransactionState, response);
        nBSTransactionState.setEndState();
        if (nBSTransactionState.getStatusCode() == 504 && nBSTransactionState.getErrorData().f109748a.startsWith("Unsatisfiable")) {
            f111520a.mo117454a("error  504 ,  message:" + nBSTransactionState.getErrorData().f109748a);
            return;
        }
        C29680ae.f112135f.add(nBSTransactionState);
        C29245h.m117495v("intercept  addTransactionAndErrorDataOk3  :  " + nBSTransactionState.toString());
    }

    @Override // com.networkbench.agent.impl.okhttp3.InterfaceC29547g
    /* renamed from: a */
    public void mo118836a(NBSTransactionState nBSTransactionState, IOException iOException) {
        C29107b c29107bEnd;
        if (mo118840b()) {
            InterfaceC29242e interfaceC29242e = f111520a;
            interfaceC29242e.mo117454a("okhttp3.0 ->httpError");
            NBSTransactionStateUtil.setErrorCodeFromException(nBSTransactionState, iOException);
            if (nBSTransactionState.isComplete() || (c29107bEnd = nBSTransactionState.end()) == null) {
                return;
            }
            c29107bEnd.m116770a(HttpLibType.OkHttp);
            if (nBSTransactionState.isError()) {
                String exception = nBSTransactionState.getException() != null ? nBSTransactionState.getException() : "";
                interfaceC29242e.mo117454a("okhttp3.0 ->error message:" + exception);
                nBSTransactionState.setErrorDataInfo(exception, new HashMap(), "");
            }
            C29680ae.m119551a(new C29318c(nBSTransactionState));
        }
    }

    @Override // com.networkbench.agent.impl.okhttp3.InterfaceC29547g
    /* renamed from: b */
    public boolean mo118840b() {
        return Harvest.isHttp_network_enabled();
    }

    @Override // com.networkbench.agent.impl.okhttp3.InterfaceC29547g
    /* renamed from: a */
    public void mo118837a(Request request, NBSTransactionState nBSTransactionState) throws NullPointerException {
        String strSubstring;
        if (mo118840b()) {
            String string = request.url().toString();
            if (string == null || !string.contains("?")) {
                strSubstring = null;
            } else {
                int iIndexOf = string.indexOf("?");
                String strSubstring2 = string.substring(0, iIndexOf);
                strSubstring = string.substring(iIndexOf + 1);
                string = strSubstring2;
            }
            nBSTransactionState.setUrl(string);
            nBSTransactionState.setUrlParams(strSubstring);
            nBSTransactionState.setAllGetRequestParams(strSubstring);
            NBSTransactionStateUtil.setRequestMethod(nBSTransactionState, request.method());
            nBSTransactionState.setCarrier("");
            nBSTransactionState.setHttpLibType(HttpLibType.OkHttp);
            if (string != null) {
                m118832a(nBSTransactionState, request);
            }
        }
    }

    @Override // com.networkbench.agent.impl.okhttp3.InterfaceC29547g
    /* renamed from: a */
    public void mo118838a(Response response, NBSTransactionState nBSTransactionState) {
        NBSAndroidAgentImpl impl;
        if (mo118840b()) {
            if (response == null) {
                f111520a.mo117461e("okhttp3.0 ->CallBack.onResponse(response) response is null ");
                return;
            }
            if (Harvest.isCdn_enabled() && (impl = NBSAgent.getImpl()) != null) {
                String cdnHeaderName = impl.m119275m().getCdnHeaderName();
                InterfaceC29242e interfaceC29242e = f111520a;
                interfaceC29242e.mo117454a("cdnHeaderName  key : " + cdnHeaderName);
                if (cdnHeaderName != null && !cdnHeaderName.isEmpty()) {
                    String strHeader = response.header(cdnHeaderName);
                    nBSTransactionState.setCdnVendorName(strHeader == null ? "" : strHeader);
                    interfaceC29242e.mo117454a("cdnHeaderName  value : " + strHeader);
                }
            }
            int iCode = response.code();
            ResponseBody responseBodyBody = response.body();
            m118831a(nBSTransactionState, C29705p.m119822v().m119887al() ? response.header(C29705p.f112232u) : "", (int) (responseBodyBody == null ? 0L : responseBodyBody.contentLength()), iCode);
            C29245h.m117489p("okhttp3  setAppDataNew  start ....");
            if (C29705p.m119822v().m119887al() && C29705p.m119822v().m119844V()) {
                nBSTransactionState.setAppDataNew(response.header(C29705p.f112235x));
            }
            m118833a(nBSTransactionState, response);
            m118835c(nBSTransactionState, response);
        }
    }

    /* renamed from: a */
    private static void m118833a(NBSTransactionState nBSTransactionState, Response response) {
        try {
            nBSTransactionState.setContentType(C29682ag.m119658g(response.header("Content-Type")));
        } catch (Exception unused) {
            f111520a.mo117460d("NBSOkHttp2TransactionStateUtil content-type has an error ");
        }
    }

    /* renamed from: a */
    private static void m118832a(NBSTransactionState nBSTransactionState, final Request request) throws NullPointerException {
        NBSTransactionStateUtil.processParamsFilter(nBSTransactionState, nBSTransactionState.getUrlParams());
        NBSTransactionStateUtil.processHeaderParam(nBSTransactionState.getUrl(), new NBSNetworkProcessHeader() { // from class: com.networkbench.agent.impl.okhttp3.b.1
            @Override // com.networkbench.agent.impl.instrumentation.NBSNetworkProcessHeader
            public String getFilterHeader(String str) {
                Request request2 = request;
                return (request2 == null || str == null) ? "" : request2.header(str);
            }
        }, nBSTransactionState);
    }
}
