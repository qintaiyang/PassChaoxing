package com.networkbench.agent.impl.instrumentation.okhttp2;

import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HttpLibType;
import com.networkbench.agent.impl.instrumentation.NBSNetworkProcessHeader;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.instrumentation.NBSTransactionStateUtil;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.p398b.C29318c;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.NBSAndroidAgentImpl;
import com.squareup.okhttp.Headers;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import java.util.TreeMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSOkHttp2TransactionStateUtil extends NBSTransactionStateUtil {
    private static final String NO_BODY_TEXT = "Response BODY not found.";
    private static final InterfaceC29242e log = C29243f.m117462a();

    public static void inspectAndInstrument(NBSTransactionState nBSTransactionState, Request request) throws NullPointerException {
        String strSubstring;
        String strUrlString = request.urlString();
        if (strUrlString == null || !strUrlString.contains("?")) {
            strSubstring = null;
        } else {
            int iIndexOf = strUrlString.indexOf("?");
            String strSubstring2 = strUrlString.substring(0, iIndexOf);
            strSubstring = strUrlString.substring(iIndexOf + 1);
            strUrlString = strSubstring2;
        }
        nBSTransactionState.setUrl(strUrlString);
        nBSTransactionState.setUrlParams(strSubstring);
        nBSTransactionState.setAllGetRequestParams(strSubstring);
        NBSTransactionStateUtil.setRequestMethod(nBSTransactionState, request.method());
        nBSTransactionState.setCarrier("");
        nBSTransactionState.setHttpLibType(HttpLibType.OkHttp);
        if (strUrlString != null) {
            m118613a(nBSTransactionState, request);
        }
    }

    public static void inspectAndInstrumentResponse(NBSTransactionState nBSTransactionState, Response response) {
        NBSAndroidAgentImpl impl;
        if (response == null) {
            log.mo117461e("okhttp2.0 ->CallBack.onResponse(response) response is null ");
            return;
        }
        if (Harvest.isCdn_enabled() && (impl = NBSAgent.getImpl()) != null) {
            String cdnHeaderName = impl.m119275m().getCdnHeaderName();
            InterfaceC29242e interfaceC29242e = log;
            interfaceC29242e.mo117454a("cdnHeaderName  key : " + cdnHeaderName);
            if (cdnHeaderName != null && !cdnHeaderName.isEmpty()) {
                String strHeader = response.header(cdnHeaderName);
                nBSTransactionState.setCdnVendorName(strHeader == null ? "" : strHeader);
                interfaceC29242e.mo117454a("cdnHeaderName  value : " + strHeader);
            }
        }
        try {
            inspectAndInstrumentResponse(nBSTransactionState, C29705p.m119822v().m119887al() ? response.header(C29705p.f112232u) : "", (int) response.body().contentLength(), response.code());
            if (C29705p.m119822v().m119887al() && C29705p.m119822v().m119844V()) {
                nBSTransactionState.setAppDataNew(response.header(C29705p.f112235x));
            }
            C29245h.m117489p("okhttp2  setAppDataNew  start ....");
            m118614a(nBSTransactionState, response);
        } catch (Exception unused) {
        }
    }

    @Deprecated
    /* renamed from: a */
    public void m118615a() {
    }

    /* renamed from: a */
    private static void m118613a(NBSTransactionState nBSTransactionState, final Request request) throws NullPointerException {
        NBSTransactionStateUtil.processParamsFilter(nBSTransactionState, nBSTransactionState.getUrlParams());
        NBSTransactionStateUtil.processHeaderParam(nBSTransactionState.getUrl(), new NBSNetworkProcessHeader() { // from class: com.networkbench.agent.impl.instrumentation.okhttp2.NBSOkHttp2TransactionStateUtil.1
            @Override // com.networkbench.agent.impl.instrumentation.NBSNetworkProcessHeader
            public String getFilterHeader(String str) {
                Request request2 = request;
                return (request2 == null || str == null) ? "" : request2.header(str);
            }
        }, nBSTransactionState);
    }

    /* renamed from: a */
    private static void m118614a(NBSTransactionState nBSTransactionState, Response response) {
        String exception;
        try {
            nBSTransactionState.setContentType(C29682ag.m119658g(response.header("Content-Type")));
            nBSTransactionState.responseHeaderParam = C29682ag.m119649e(NBSOkHttp2Instrumentation.getHeaderForOkhttp2(response.headers()));
        } catch (Exception unused) {
            log.mo117460d("NBSOkHttp2TransactionStateUtil content-type has an error ");
        }
        if (nBSTransactionState.end() == null) {
            return;
        }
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
            if (nBSTransactionState.getException() != null) {
                exception = nBSTransactionState.getException();
            } else {
                exception = "";
            }
            nBSTransactionState.setErrorDataInfo(response.message(), treeMap, exception);
        }
        if (nBSTransactionState.getStatusCode() == 504 && nBSTransactionState.getErrorData().f109748a.startsWith("Unsatisfiable")) {
            log.mo117454a("error  504 ,  message:" + nBSTransactionState.getErrorData().f109748a);
            return;
        }
        C29680ae.m119551a(new C29318c(nBSTransactionState));
    }

    public static void inspectAndInstrument(NBSTransactionState nBSTransactionState, String str, String str2) {
        nBSTransactionState.setUrl(str);
        nBSTransactionState.setCarrier("");
    }

    public static void inspectAndInstrumentResponse(NBSTransactionState nBSTransactionState, String str, int i11, int i12) {
        if (str != null && !"".equals(str) && C29705p.m119822v().m119887al()) {
            nBSTransactionState.setAppData(str);
        }
        nBSTransactionState.setStatusCode(i12);
        if (i11 >= 0) {
            nBSTransactionState.setBytesReceivedContent(i11);
        }
    }
}
