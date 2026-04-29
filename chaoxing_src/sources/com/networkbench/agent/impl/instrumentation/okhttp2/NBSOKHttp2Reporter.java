package com.networkbench.agent.impl.instrumentation.okhttp2;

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
import com.squareup.okhttp.Headers;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.ResponseBody;
import java.io.IOException;
import java.util.HashMap;
import java.util.TreeMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSOKHttp2Reporter {
    private static final InterfaceC29242e log = C29243f.m117462a();
    private volatile boolean isEnable = true;

    /* renamed from: a */
    private static void m118601a(NBSTransactionState nBSTransactionState, Response response) {
        try {
            nBSTransactionState.setContentType(C29682ag.m119658g(response.header("Content-Type")));
        } catch (Exception unused) {
            log.mo117460d("NBSOkHttp2TransactionStateUtil content-type has an error ");
        }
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

    public boolean isEnabled() {
        return this.isEnable;
    }

    /* renamed from: b */
    private static void m118602b(NBSTransactionState nBSTransactionState, Response response) {
        String exception;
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
            if (nBSTransactionState.getException() == null) {
                exception = "";
            } else {
                exception = nBSTransactionState.getException();
            }
            if (TextUtils.isEmpty(response.message())) {
                nBSTransactionState.setErrorDataInfo(exception, treeMap, "");
            } else {
                nBSTransactionState.setErrorDataInfo(response.message(), treeMap, exception);
            }
        }
    }

    /* renamed from: c */
    private static void m118603c(NBSTransactionState nBSTransactionState, Response response) {
        NBSAndroidAgentImpl impl = NBSAgent.getImpl();
        if (impl == null || impl.m119275m() == null) {
            return;
        }
        m118602b(nBSTransactionState, response);
        nBSTransactionState.setEndState();
        if (nBSTransactionState.getStatusCode() == 504 && nBSTransactionState.getErrorData().f109748a.startsWith("Unsatisfiable")) {
            log.mo117454a("error  504 ,  message:" + nBSTransactionState.getErrorData().f109748a);
            return;
        }
        C29680ae.f112135f.add(nBSTransactionState);
    }

    public void httpError(NBSTransactionState nBSTransactionState, IOException iOException) {
        C29107b c29107bEnd;
        String exception;
        if (isNetworkEnter()) {
            InterfaceC29242e interfaceC29242e = log;
            interfaceC29242e.mo117454a("okhttp2.0 ->httpError");
            NBSTransactionStateUtil.setErrorCodeFromException(nBSTransactionState, iOException);
            if (!nBSTransactionState.isComplete() && (c29107bEnd = nBSTransactionState.end()) != null) {
                c29107bEnd.m116770a(HttpLibType.OkHttp);
                if (nBSTransactionState.isError()) {
                    if (nBSTransactionState.getException() == null) {
                        exception = "";
                    } else {
                        exception = nBSTransactionState.getException();
                    }
                    interfaceC29242e.mo117454a("okhttp2.0 ->error message:" + exception);
                    nBSTransactionState.setErrorDataInfo(exception, new HashMap(), "");
                }
                C29680ae.m119551a(new C29318c(nBSTransactionState));
            }
        }
    }

    public boolean isNetworkEnter() {
        return Harvest.isHttp_network_enabled();
    }

    public void requestFinished(Request request, NBSTransactionState nBSTransactionState) throws NullPointerException {
        String strSubstring;
        if (isNetworkEnter()) {
            String string = request.url().toString();
            if (string != null && string.contains("?")) {
                int iIndexOf = string.indexOf("?");
                String strSubstring2 = string.substring(0, iIndexOf);
                strSubstring = string.substring(iIndexOf + 1);
                string = strSubstring2;
            } else {
                strSubstring = null;
            }
            nBSTransactionState.setUrl(string);
            nBSTransactionState.setUrlParams(strSubstring);
            nBSTransactionState.setAllGetRequestParams(strSubstring);
            NBSTransactionStateUtil.setRequestMethod(nBSTransactionState, request.method());
            nBSTransactionState.setCarrier("");
            nBSTransactionState.setHttpLibType(HttpLibType.OkHttp);
            if (string != null) {
                m118600a(nBSTransactionState, request);
            }
        }
    }

    public void responseFinished(Response response, NBSTransactionState nBSTransactionState) {
        String strHeader;
        NBSAndroidAgentImpl impl;
        if (!isNetworkEnter()) {
            return;
        }
        if (response == null) {
            log.mo117461e("okhttp2.0 ->CallBack.onResponse(response) response is null ");
            return;
        }
        String str = "";
        if (!C29705p.m119822v().m119887al()) {
            strHeader = "";
        } else {
            strHeader = response.header(C29705p.f112232u);
        }
        if (Harvest.isCdn_enabled() && (impl = NBSAgent.getImpl()) != null) {
            String cdnHeaderName = impl.m119275m().getCdnHeaderName();
            InterfaceC29242e interfaceC29242e = log;
            interfaceC29242e.mo117454a("cdnHeaderName  key : " + cdnHeaderName);
            if (cdnHeaderName != null && !cdnHeaderName.isEmpty()) {
                String strHeader2 = response.header(cdnHeaderName);
                if (strHeader2 != null) {
                    str = strHeader2;
                }
                nBSTransactionState.setCdnVendorName(str);
                interfaceC29242e.mo117454a("cdnHeaderName  value : " + strHeader2);
            }
        }
        int iCode = response.code();
        ResponseBody responseBodyBody = response.body();
        long jContentLength = 0;
        if (responseBodyBody != null) {
            try {
                jContentLength = responseBodyBody.contentLength();
            } catch (Throwable unused) {
            }
        }
        inspectAndInstrumentResponse(nBSTransactionState, strHeader, (int) jContentLength, iCode);
        C29245h.m117489p("okhttp2  setAppDataNew  start ....");
        if (C29705p.m119822v().m119887al() && C29705p.m119822v().m119844V()) {
            nBSTransactionState.setAppDataNew(response.header(C29705p.f112235x));
        }
        m118601a(nBSTransactionState, response);
        m118603c(nBSTransactionState, response);
    }

    /* renamed from: a */
    private static void m118600a(NBSTransactionState nBSTransactionState, final Request request) throws NullPointerException {
        NBSTransactionStateUtil.processParamsFilter(nBSTransactionState, nBSTransactionState.getUrlParams());
        NBSTransactionStateUtil.processHeaderParam(nBSTransactionState.getUrl(), new NBSNetworkProcessHeader() { // from class: com.networkbench.agent.impl.instrumentation.okhttp2.NBSOKHttp2Reporter.1
            @Override // com.networkbench.agent.impl.instrumentation.NBSNetworkProcessHeader
            public String getFilterHeader(String str) {
                Request request2 = request;
                return (request2 == null || str == null) ? "" : request2.header(str);
            }
        }, nBSTransactionState);
    }
}
