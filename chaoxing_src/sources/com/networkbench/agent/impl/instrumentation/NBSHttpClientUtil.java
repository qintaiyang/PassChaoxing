package com.networkbench.agent.impl.instrumentation;

import android.text.TextUtils;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HttpLibType;
import com.networkbench.agent.impl.harvest.RequestMethodType;
import com.networkbench.agent.impl.instrumentation.httpclient.NBSContentBufferingResponseEntityImpl;
import com.networkbench.agent.impl.instrumentation.httpclient.NBSHttpRequestEntityImpl;
import com.networkbench.agent.impl.instrumentation.httpclient.NBSHttpResponseEntityImpl;
import com.networkbench.agent.impl.instrumentation.httpclient.NBSHttpResponseEntityWrapperImpl;
import com.networkbench.agent.impl.instrumentation.p411io.NBSCountingInputStream;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.p398b.C29318c;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.NBSAndroidAgentImpl;
import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import javax.net.ssl.SSLException;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.RequestLine;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpResponseException;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpHead;
import org.apache.http.client.methods.HttpOptions;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.methods.HttpTrace;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.entity.HttpEntityWrapper;
import org.apache.http.util.EntityUtils;
import org.json.JSONArray;
import p864pu.C39135a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSHttpClientUtil {
    private static final InterfaceC29242e log = C29243f.m117462a();

    public static HttpRequest inspectAndInstrument(NBSTransactionState nBSTransactionState, HttpHost httpHost, HttpRequest httpRequest) throws NullPointerException {
        String strSubstring;
        if (httpRequest == null) {
            return httpRequest;
        }
        RequestLine requestLine = httpRequest.getRequestLine();
        String str = null;
        if (requestLine != null) {
            String uri = requestLine.getUri();
            if (uri.contains("?")) {
                int iIndexOf = uri.indexOf("?");
                String strSubstring2 = uri.substring(0, iIndexOf);
                strSubstring = uri.substring(iIndexOf + 1);
                str = strSubstring2;
            } else {
                str = uri;
                strSubstring = null;
            }
        } else {
            strSubstring = null;
        }
        nBSTransactionState.setUrl(str);
        nBSTransactionState.setUrlParams(strSubstring);
        nBSTransactionState.setAllGetRequestParams(strSubstring);
        nBSTransactionState.setHttpLibType(HttpLibType.HttpClient);
        processParamsAndHeader(nBSTransactionState, httpRequest, strSubstring);
        nBSTransactionState.setCarrier("");
        nBSTransactionState.requestHeaderParam = getHeader(httpRequest.getAllHeaders());
        wrapRequestEntity(nBSTransactionState, httpRequest);
        return httpRequest;
    }

    private static int chekSize(int i11) {
        return i11 < 10 ? i11 : C29705p.f112221c;
    }

    private static String getContentTypeValue(HttpRequest httpRequest) {
        Header firstHeader;
        return (httpRequest == null || (firstHeader = httpRequest.getFirstHeader("Content-Type")) == null) ? "" : firstHeader.getValue();
    }

    private static HashMap<String, String> getHeader(Header[] headerArr) {
        HashMap<String, String> map = new HashMap<>();
        if (headerArr != null && headerArr.length > 0) {
            for (Header header : headerArr) {
                map.put(header.getName().toLowerCase(), header.getValue());
            }
        }
        return map;
    }

    public static void getHttpClientRequest(NBSTransactionState nBSTransactionState, HttpRequest httpRequest) {
        if (httpRequest instanceof HttpOptions) {
            nBSTransactionState.setRequestMethod(RequestMethodType.OPTIONS);
            return;
        }
        if (httpRequest instanceof HttpGet) {
            nBSTransactionState.setRequestMethod(RequestMethodType.GET);
            return;
        }
        if (httpRequest instanceof HttpHead) {
            nBSTransactionState.setRequestMethod(RequestMethodType.HEAD);
            return;
        }
        if (httpRequest instanceof HttpPost) {
            nBSTransactionState.setRequestMethod(RequestMethodType.POST);
            return;
        }
        if (httpRequest instanceof HttpPut) {
            nBSTransactionState.setRequestMethod(RequestMethodType.PUT);
            return;
        }
        if (httpRequest instanceof HttpDelete) {
            nBSTransactionState.setRequestMethod(RequestMethodType.DELETE);
        } else if (httpRequest instanceof HttpTrace) {
            nBSTransactionState.setRequestMethod(RequestMethodType.TRACE);
        } else {
            nBSTransactionState.setRequestMethod(RequestMethodType.GET);
        }
    }

    private static String getRequestBody(HttpEntity httpEntity) {
        if (httpEntity == null) {
            return "";
        }
        try {
            return EntityUtils.toString(httpEntity);
        } catch (Throwable th2) {
            log.mo117455a("error get request entity", th2);
            return "";
        }
    }

    public static Map<String, Object> resolvingResponseHeader(HttpResponse httpResponse) {
        Header[] allHeaders;
        TreeMap treeMap = new TreeMap();
        if (httpResponse != null && (allHeaders = httpResponse.getAllHeaders()) != null) {
            for (Header header : allHeaders) {
                treeMap.put(header.getName(), header.getValue());
            }
        }
        return treeMap;
    }

    public static void setErrorCodeFromException(NBSTransactionState nBSTransactionState, Exception exc) {
        if (exc instanceof IOException) {
            if (NBSTransactionStateUtil.isSocketECONNRESET(exc)) {
                nBSTransactionState.setErrorCode(411, exc.toString());
                nBSTransactionState.setStatusCode(411);
                return;
            }
            String message = exc.getMessage();
            if (message != null && message.contains("ftruncate failed: ENOENT (No such file or directory)")) {
                nBSTransactionState.setErrorCode(517, exc.toString());
                nBSTransactionState.setStatusCode(517);
                return;
            }
        }
        if (exc instanceof UnknownHostException) {
            nBSTransactionState.setErrorCode(901, exc.toString());
            nBSTransactionState.setStatusCode(901);
            return;
        }
        if ((exc instanceof SocketTimeoutException) || (exc instanceof ConnectTimeoutException)) {
            nBSTransactionState.setErrorCode(903, exc.toString());
            nBSTransactionState.setStatusCode(903);
            return;
        }
        if (exc instanceof ConnectException) {
            nBSTransactionState.setErrorCode(902, exc.toString());
            nBSTransactionState.setStatusCode(902);
            return;
        }
        if (exc instanceof MalformedURLException) {
            nBSTransactionState.setErrorCode(900, exc.toString());
            nBSTransactionState.setStatusCode(900);
            return;
        }
        if (exc instanceof SSLException) {
            nBSTransactionState.setErrorCode(C39135a.f142297i, exc.toString());
            nBSTransactionState.setStatusCode(C39135a.f142297i);
            return;
        }
        if (exc instanceof HttpResponseException) {
            nBSTransactionState.setStatusCode(((HttpResponseException) exc).getStatusCode());
            return;
        }
        if (exc instanceof ClientProtocolException) {
            nBSTransactionState.setErrorCode(904, exc.toString());
            nBSTransactionState.setStatusCode(904);
        } else if (exc instanceof AuthenticationException) {
            nBSTransactionState.setErrorCode(C39135a.f142296h, exc.toString());
            nBSTransactionState.setStatusCode(C39135a.f142296h);
        } else {
            nBSTransactionState.setErrorCode(-1, exc.toString());
            nBSTransactionState.setStatusCode(-1);
        }
    }

    private static void wrapRequestEntity(NBSTransactionState nBSTransactionState, HttpRequest httpRequest) {
        if (httpRequest instanceof HttpEntityEnclosingRequest) {
            HttpEntityEnclosingRequest httpEntityEnclosingRequest = (HttpEntityEnclosingRequest) httpRequest;
            if (httpEntityEnclosingRequest.getEntity() != null) {
                httpEntityEnclosingRequest.setEntity(new NBSHttpRequestEntityImpl(httpEntityEnclosingRequest.getEntity(), nBSTransactionState));
            }
        }
    }

    private static void addTransactionAndErrorData(NBSTransactionState nBSTransactionState, HttpResponse httpResponse) {
        if (Harvest.isHttp_network_enabled()) {
            try {
                if (nBSTransactionState.end() == null) {
                    log.mo117461e("HttpResponseEntityWrapperImpl transactionData is null!");
                    return;
                }
                if (nBSTransactionState.isError()) {
                    StringBuilder sb2 = new StringBuilder();
                    if (httpResponse != null) {
                        try {
                            if (!(httpResponse.getEntity() instanceof NBSHttpRequestEntityImpl)) {
                                httpResponse.setEntity(new NBSContentBufferingResponseEntityImpl(httpResponse.getEntity()));
                            }
                            InputStream content = httpResponse.getEntity().getContent();
                            if (content instanceof NBSCountingInputStream) {
                                sb2.append(((NBSCountingInputStream) content).getBufferAsString());
                            } else {
                                log.mo117460d("Unable to wrap content stream for entity");
                            }
                        } catch (IOException e11) {
                            log.mo117460d(e11.toString());
                        } catch (IllegalStateException e12) {
                            log.mo117460d(e12.toString());
                        }
                    }
                    Map<String, Object> mapResolvingResponseHeader = resolvingResponseHeader(httpResponse);
                    mapResolvingResponseHeader.put("Content-Length", Long.valueOf(nBSTransactionState.getBytesReceived()));
                    InterfaceC29242e interfaceC29242e = log;
                    interfaceC29242e.mo117459c("response body content:" + sb2.toString());
                    String exception = "";
                    if (nBSTransactionState.getException() != null) {
                        exception = nBSTransactionState.getException();
                    }
                    interfaceC29242e.mo117459c("error message:" + exception);
                    nBSTransactionState.setErrorDataInfo(sb2.toString(), mapResolvingResponseHeader, exception);
                }
                C29680ae.m119551a(new C29318c(nBSTransactionState));
            } catch (Exception e13) {
                log.mo117455a("addTransactionAndErrorData", e13);
            }
        }
    }

    private static void processParamsAndHeader(NBSTransactionState nBSTransactionState, final HttpRequest httpRequest, String str) throws NullPointerException {
        getHttpClientRequest(nBSTransactionState, httpRequest);
        NBSTransactionStateUtil.processParamsFilter(nBSTransactionState, nBSTransactionState.getUrlParams());
        NBSTransactionStateUtil.processHeaderParam(nBSTransactionState.getUrl(), new NBSNetworkProcessHeader() { // from class: com.networkbench.agent.impl.instrumentation.NBSHttpClientUtil.1
            @Override // com.networkbench.agent.impl.instrumentation.NBSNetworkProcessHeader
            public String getFilterHeader(String str2) {
                Header firstHeader = httpRequest.getFirstHeader(str2);
                return firstHeader != null ? firstHeader.getValue() : "";
            }
        }, nBSTransactionState);
    }

    private static void setApmsHeader(HttpRequest httpRequest, NBSTransactionState nBSTransactionState) {
        try {
            if (C29705p.m119822v().m119905b()) {
                String strM119895au = C29705p.m119822v().m119895au();
                C29245h.m117489p("HttpRequest setCrossProcessHeader uuid :" + strM119895au);
                JSONArray jSONArray = new JSONArray(C29705p.m119822v().m119849a().toString());
                for (int i11 = 0; i11 < chekSize(jSONArray.length()); i11++) {
                    String string = jSONArray.getString(i11);
                    C29245h.m117489p("HttpRequest setCrossProcessHeader apms  :" + string);
                    Header firstHeader = httpRequest.getFirstHeader(string);
                    if (firstHeader == null) {
                        httpRequest.setHeader(string, strM119895au);
                        nBSTransactionState.setUUid(strM119895au);
                    } else {
                        nBSTransactionState.getApmsList().put(string, firstHeader.getValue());
                        C29245h.m117489p("okhttp2 setCrossProcessHeader  apmsList  :" + string);
                    }
                }
            }
        } catch (Throwable unused) {
            C29245h.m117489p(" HttpRequest apms数据格式解析错误!!!");
        }
    }

    public static HttpRequest setHttpClientCrossProcessHeader(HttpRequest httpRequest, NBSTransactionState nBSTransactionState) {
        try {
            if (Harvest.isHttp_network_enabled() && httpRequest != null) {
                Header firstHeader = httpRequest.getFirstHeader(C29705p.m119822v().f112308h);
                if (firstHeader != null && C29705p.m119822v().m119887al()) {
                    nBSTransactionState.setRequestHeaderIdValue(firstHeader.getValue());
                }
                String strM119890ao = C29705p.m119822v().m119890ao();
                if (!TextUtils.isEmpty(strM119890ao) && C29705p.m119822v().m119887al()) {
                    httpRequest.setHeader(C29705p.f112233v, C29705p.m119816a(strM119890ao, C29705p.m119817as()));
                }
                if (C29705p.m119822v().m119893ar()) {
                    httpRequest.setHeader(C29705p.f112234w, C29705p.m119822v().m119891ap());
                }
                setApmsHeader(httpRequest, nBSTransactionState);
            }
            return httpRequest;
        } catch (Exception e11) {
            log.mo117460d("NBSTransactionStateUtil setHttpClientCrossProcessHeader has an error " + e11);
            return httpRequest;
        }
    }

    public static HttpResponse inspectAndInstrument(NBSTransactionState nBSTransactionState, HttpResponse httpResponse) {
        NBSAndroidAgentImpl impl;
        Header[] headers;
        try {
            nBSTransactionState.responseHeaderParam = getHeader(httpResponse.getAllHeaders());
            nBSTransactionState.setStatusCode(httpResponse.getStatusLine().getStatusCode());
            String value = "";
            if (C29705p.m119822v().m119887al()) {
                Header[] headers2 = httpResponse.getHeaders(C29705p.f112232u);
                InterfaceC29242e interfaceC29242e = log;
                interfaceC29242e.mo117459c("get X-Tingyun-Tx-Data");
                if (headers2 != null && headers2.length > 0 && !"".equals(headers2[0].getValue())) {
                    interfaceC29242e.mo117459c("header:" + headers2[0].getValue());
                    nBSTransactionState.setAppData(headers2[0].getValue());
                }
            }
            try {
                if (C29705p.m119822v().m119887al() && C29705p.m119822v().m119844V()) {
                    Header[] headers3 = httpResponse.getHeaders(C29705p.f112235x);
                    C29245h.m117489p("httpclient  setAppDataNew  start ....");
                    if (headers3 != null && headers3.length > 0) {
                        nBSTransactionState.setAppDataNew(headers3[0].getValue());
                    } else {
                        nBSTransactionState.setAppDataNew(null);
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            if (Harvest.isCdn_enabled() && (impl = NBSAgent.getImpl()) != null && (headers = httpResponse.getHeaders(impl.m119275m().getCdnHeaderName())) != null && headers.length > 0) {
                InterfaceC29242e interfaceC29242e2 = log;
                interfaceC29242e2.mo117454a("cdnHeaderName key : " + headers[0]);
                interfaceC29242e2.mo117454a("cdnHeaderName value : " + headers[0].getValue());
                if (headers[0].getValue() != null) {
                    value = headers[0].getValue();
                }
                nBSTransactionState.setCdnVendorName(value);
            }
            Header[] headers4 = httpResponse.getHeaders("Content-Type");
            if (headers4 != null && headers4.length > 0) {
                nBSTransactionState.setContentType(C29682ag.m119658g(headers4[0].getValue()));
            }
            Header[] headers5 = httpResponse.getHeaders("Content-Length");
            if (headers5 != null && headers5.length > 0) {
                try {
                    HttpEntity entity = httpResponse.getEntity();
                    if (entity == null) {
                        httpResponse.setEntity(null);
                        addTransactionAndErrorData(nBSTransactionState, httpResponse);
                    } else if (entity instanceof HttpEntityWrapper) {
                        httpResponse.setEntity(new NBSHttpResponseEntityWrapperImpl(httpResponse, nBSTransactionState, -1L));
                    } else {
                        httpResponse.setEntity(new NBSHttpResponseEntityImpl(httpResponse, nBSTransactionState, -1L));
                    }
                } catch (NumberFormatException e11) {
                    log.mo117461e("Failed to parse content length: " + e11.toString());
                }
            } else if (httpResponse.getEntity() != null) {
                if (httpResponse.getEntity() instanceof HttpEntityWrapper) {
                    httpResponse.setEntity(new NBSHttpResponseEntityWrapperImpl(httpResponse, nBSTransactionState, -1L));
                } else {
                    httpResponse.setEntity(new NBSHttpResponseEntityImpl(httpResponse, nBSTransactionState, -1L));
                }
            } else {
                nBSTransactionState.setBytesReceived(0L);
                addTransactionAndErrorData(nBSTransactionState, null);
            }
        } catch (Throwable th3) {
            log.mo117460d(" java.lang.NoSuchMethodError: org.apache.http.HttpResponse.getHeaders" + th3);
        }
        return httpResponse;
    }

    public static HttpUriRequest inspectAndInstrument(NBSTransactionState nBSTransactionState, HttpUriRequest httpUriRequest) throws NullPointerException {
        String string;
        if (httpUriRequest == null) {
            return httpUriRequest;
        }
        RequestLine requestLine = httpUriRequest.getRequestLine();
        String strSubstring = null;
        if (requestLine != null) {
            string = requestLine.getUri();
            if (string.contains("?")) {
                int iIndexOf = string.indexOf("?");
                String strSubstring2 = string.substring(0, iIndexOf);
                strSubstring = string.substring(iIndexOf + 1);
                string = strSubstring2;
            }
        } else {
            string = httpUriRequest.getURI().toString();
        }
        nBSTransactionState.setUrl(string);
        nBSTransactionState.setCarrier("");
        nBSTransactionState.setUrlParams(strSubstring);
        nBSTransactionState.setAllGetRequestParams(strSubstring);
        nBSTransactionState.setHttpLibType(HttpLibType.HttpClient);
        nBSTransactionState.requestHeaderParam = getHeader(httpUriRequest.getAllHeaders());
        processParamsAndHeader(nBSTransactionState, httpUriRequest, strSubstring);
        wrapRequestEntity(nBSTransactionState, httpUriRequest);
        return httpUriRequest;
    }
}
