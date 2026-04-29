package com.networkbench.agent.impl.instrumentation;

import android.text.TextUtils;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.instrumentation.httpclient.NBSResponseHandlerImpl;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.p398b.C29318c;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29706q;
import com.networkbench.agent.impl.util.C29709t;
import java.io.IOException;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.HashMap;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.protocol.HttpContext;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSInstrumentationHttpClient {
    private static final InterfaceC29242e log = C29243f.m117462a();

    /* renamed from: _ */
    private static HttpUriRequest m118542_(HttpUriRequest httpUriRequest, NBSTransactionState nBSTransactionState) {
        return NBSHttpClientUtil.inspectAndInstrument(nBSTransactionState, httpUriRequest);
    }

    @NBSReplaceCallSite(isStatic = true)
    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws IOException {
        if (!Harvest.isHttp_network_enabled()) {
            return httpClient.execute(httpHost, httpRequest, httpContext);
        }
        C29245h.m117485l("httpClient execute gather  begin !!");
        NBSTransactionState nBSTransactionState = new NBSTransactionState();
        try {
            httpRequest = dispatchHttpClientRequest(httpRequest, nBSTransactionState);
        } catch (Throwable th2) {
            log.mo117460d("error set transaction e:" + th2.getMessage());
        }
        try {
            return m118540_(httpClient.execute(httpHost, m118539_(httpHost, NBSHttpClientUtil.setHttpClientCrossProcessHeader(httpRequest, nBSTransactionState), nBSTransactionState), httpContext), nBSTransactionState);
        } catch (IOException e11) {
            httpClientError(nBSTransactionState, e11);
            throw e11;
        }
    }

    /* renamed from: _ */
    private static HttpRequest m118539_(HttpHost httpHost, HttpRequest httpRequest, NBSTransactionState nBSTransactionState) {
        return NBSHttpClientUtil.inspectAndInstrument(nBSTransactionState, httpHost, httpRequest);
    }

    @NBSReplaceCallSite
    public static DefaultHttpClient initDefaultHttpClient() {
        return new DefaultHttpClient();
    }

    /* renamed from: _ */
    private static HttpResponse m118540_(HttpResponse httpResponse, NBSTransactionState nBSTransactionState) {
        return NBSHttpClientUtil.inspectAndInstrument(nBSTransactionState, httpResponse);
    }

    private static HttpRequest dispatchHttpClientRequest(HttpRequest httpRequest, NBSTransactionState nBSTransactionState) throws UnknownHostException {
        String host;
        String uri = httpRequest.getRequestLine().getUri();
        try {
            host = new URL(uri).getHost();
        } catch (MalformedURLException e11) {
            log.mo117460d("dispatchHttpClientRequest error!" + e11.getMessage() + uri);
            host = null;
        }
        if (!TextUtils.isEmpty(host) && !TextUtils.isEmpty(host)) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                InetAddress[] allByName = InetAddress.getAllByName(host);
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
                if (C29709t.m120043b(iCurrentTimeMillis)) {
                    nBSTransactionState.setDnsElapse(iCurrentTimeMillis);
                }
                if (nBSTransactionState != null) {
                    nBSTransactionState.setAddressAllStr(C29706q.m119981a(allByName));
                }
            } catch (UnknownHostException unused) {
                log.mo117460d("dispatchHttpClientRequest error ! getByName the hostName is " + host);
                return httpRequest;
            }
        }
        return httpRequest;
    }

    private static void httpClientError(NBSTransactionState nBSTransactionState, Exception exc) {
        String exception;
        try {
            if (Harvest.isHttp_network_enabled() && !nBSTransactionState.isComplete()) {
                NBSHttpClientUtil.setErrorCodeFromException(nBSTransactionState, exc);
                if (nBSTransactionState.end() == null) {
                    log.mo117460d("transactionData is null");
                    return;
                }
                if (nBSTransactionState.isError()) {
                    if (nBSTransactionState.getException() == null) {
                        exception = "";
                    } else {
                        exception = nBSTransactionState.getException();
                    }
                    log.mo117454a("error message:" + exception);
                    nBSTransactionState.setErrorDataInfo(exception, new HashMap(), "");
                }
                C29680ae.m119551a(new C29318c(nBSTransactionState));
            }
        } catch (Exception e11) {
            log.mo117460d("error httpClientError e:" + e11.getMessage());
        }
    }

    /* renamed from: _ */
    private static <T> ResponseHandler<? extends T> m118541_(ResponseHandler<? extends T> responseHandler, NBSTransactionState nBSTransactionState) {
        return NBSResponseHandlerImpl.wrap(responseHandler, nBSTransactionState);
    }

    @NBSReplaceCallSite
    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) throws IOException {
        if (!Harvest.isHttp_network_enabled()) {
            return (T) httpClient.execute(httpHost, httpRequest, responseHandler, httpContext);
        }
        C29245h.m117485l("httpClient execute gather  begin !!");
        NBSTransactionState nBSTransactionState = new NBSTransactionState();
        try {
            httpRequest = dispatchHttpClientRequest(httpRequest, nBSTransactionState);
        } catch (Exception e11) {
            log.mo117460d("error set transaction e:" + e11.getMessage());
        }
        try {
            return (T) httpClient.execute(httpHost, m118539_(httpHost, NBSHttpClientUtil.setHttpClientCrossProcessHeader(httpRequest, nBSTransactionState), nBSTransactionState), m118541_(responseHandler, nBSTransactionState), httpContext);
        } catch (ClientProtocolException e12) {
            httpClientError(nBSTransactionState, e12);
            throw e12;
        } catch (IOException e13) {
            httpClientError(nBSTransactionState, e13);
            throw e13;
        }
    }

    @NBSReplaceCallSite
    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler) throws IOException {
        if (!Harvest.isHttp_network_enabled()) {
            return (T) httpClient.execute(httpHost, httpRequest, responseHandler);
        }
        C29245h.m117485l("httpClient execute gather  begin !!");
        NBSTransactionState nBSTransactionState = new NBSTransactionState();
        try {
            httpRequest = dispatchHttpClientRequest(httpRequest, nBSTransactionState);
        } catch (Throwable th2) {
            log.mo117460d("error set transaction e:" + th2.getMessage());
        }
        try {
            return (T) httpClient.execute(httpHost, m118539_(httpHost, NBSHttpClientUtil.setHttpClientCrossProcessHeader(httpRequest, nBSTransactionState), nBSTransactionState), m118541_(responseHandler, nBSTransactionState));
        } catch (ClientProtocolException e11) {
            httpClientError(nBSTransactionState, e11);
            throw e11;
        } catch (IOException e12) {
            httpClientError(nBSTransactionState, e12);
            throw e12;
        }
    }

    @NBSReplaceCallSite
    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest) throws IOException {
        if (!Harvest.isHttp_network_enabled()) {
            return httpClient.execute(httpHost, httpRequest);
        }
        C29245h.m117485l("httpClient execute gather  begin !!");
        NBSTransactionState nBSTransactionState = new NBSTransactionState();
        try {
            httpRequest = dispatchHttpClientRequest(httpRequest, nBSTransactionState);
        } catch (Throwable th2) {
            log.mo117460d("error set transaction e:" + th2.getMessage());
        }
        try {
            return m118540_(httpClient.execute(httpHost, m118539_(httpHost, NBSHttpClientUtil.setHttpClientCrossProcessHeader(httpRequest, nBSTransactionState), nBSTransactionState)), nBSTransactionState);
        } catch (IOException e11) {
            httpClientError(nBSTransactionState, e11);
            throw e11;
        }
    }

    @NBSReplaceCallSite
    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext) throws IOException {
        if (!Harvest.isHttp_network_enabled()) {
            return httpClient.execute(httpUriRequest, httpContext);
        }
        C29245h.m117485l("httpClient execute gather  begin !!");
        NBSTransactionState nBSTransactionState = new NBSTransactionState();
        try {
            httpUriRequest = (HttpUriRequest) dispatchHttpClientRequest(httpUriRequest, nBSTransactionState);
        } catch (Throwable th2) {
            log.mo117460d("error set transaction e:" + th2.getMessage());
        }
        try {
            return m118540_(httpClient.execute(m118542_((HttpUriRequest) NBSHttpClientUtil.setHttpClientCrossProcessHeader(httpUriRequest, nBSTransactionState), nBSTransactionState), httpContext), nBSTransactionState);
        } catch (IOException e11) {
            httpClientError(nBSTransactionState, e11);
            throw e11;
        }
    }

    @NBSReplaceCallSite
    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) throws IOException {
        if (!Harvest.isHttp_network_enabled()) {
            return (T) httpClient.execute(httpUriRequest, responseHandler, httpContext);
        }
        C29245h.m117485l("httpClient execute gather  begin !!");
        NBSTransactionState nBSTransactionState = new NBSTransactionState();
        try {
            httpUriRequest = (HttpUriRequest) dispatchHttpClientRequest(httpUriRequest, nBSTransactionState);
        } catch (Throwable th2) {
            log.mo117460d("error set transaction e:" + th2.getMessage());
        }
        try {
            return (T) httpClient.execute(m118542_((HttpUriRequest) NBSHttpClientUtil.setHttpClientCrossProcessHeader(httpUriRequest, nBSTransactionState), nBSTransactionState), m118541_(responseHandler, nBSTransactionState), httpContext);
        } catch (ClientProtocolException e11) {
            httpClientError(nBSTransactionState, e11);
            throw e11;
        } catch (IOException e12) {
            httpClientError(nBSTransactionState, e12);
            throw e12;
        }
    }

    @NBSReplaceCallSite
    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<? extends T> responseHandler) throws IOException {
        if (!Harvest.isHttp_network_enabled()) {
            return (T) httpClient.execute(httpUriRequest, responseHandler);
        }
        C29245h.m117485l("httpClient execute gather  begin !!");
        NBSTransactionState nBSTransactionState = new NBSTransactionState();
        try {
            httpUriRequest = (HttpUriRequest) dispatchHttpClientRequest(httpUriRequest, nBSTransactionState);
        } catch (Throwable th2) {
            log.mo117460d("error set transaction e:" + th2.getMessage());
        }
        try {
            return (T) httpClient.execute(m118542_((HttpUriRequest) NBSHttpClientUtil.setHttpClientCrossProcessHeader(httpUriRequest, nBSTransactionState), nBSTransactionState), m118541_(responseHandler, nBSTransactionState));
        } catch (ClientProtocolException e11) {
            httpClientError(nBSTransactionState, e11);
            throw e11;
        } catch (IOException e12) {
            httpClientError(nBSTransactionState, e12);
            throw e12;
        }
    }

    @NBSReplaceCallSite
    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest) throws IOException {
        if (!Harvest.isHttp_network_enabled()) {
            return httpClient.execute(httpUriRequest);
        }
        C29245h.m117485l("httpClient execute gather  begin !!");
        NBSTransactionState nBSTransactionState = new NBSTransactionState();
        try {
            httpUriRequest = (HttpUriRequest) dispatchHttpClientRequest(httpUriRequest, nBSTransactionState);
        } catch (Throwable th2) {
            log.mo117460d("error set transaction e:" + th2.getMessage());
        }
        try {
            return m118540_(httpClient.execute(m118542_((HttpUriRequest) NBSHttpClientUtil.setHttpClientCrossProcessHeader(httpUriRequest, nBSTransactionState), nBSTransactionState)), nBSTransactionState);
        } catch (IOException e11) {
            httpClientError(nBSTransactionState, e11);
            throw e11;
        }
    }
}
