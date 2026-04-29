package com.networkbench.agent.impl.instrumentation;

import android.text.TextUtils;
import anet.channel.request.Request;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.data.C29289j;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HarvestConfiguration;
import com.networkbench.agent.impl.harvest.RequestMethodType;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.NBSAndroidAgentImpl;
import java.io.IOException;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.SSLException;
import kotlin.text.C36700v0;
import org.apache.commons.httpclient.ConnectMethod;
import org.json.JSONArray;
import p563f2.C32947a;
import p864pu.C39135a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSTransactionStateUtil {
    private static final InterfaceC29242e log = C29243f.m117462a();

    public static boolean isSocketECONNRESET(Exception exc) {
        if (exc != null) {
            try {
                if (exc instanceof SocketException) {
                    if (exc.getMessage().contains("recvfrom failed: ECONNRESET (Connection reset by peer)")) {
                        return true;
                    }
                }
            } catch (Exception e11) {
                log.mo117455a("isSocketECONNRESET error", e11);
            }
        }
        return false;
    }

    public static void setRequestMethod(NBSTransactionState nBSTransactionState, String str) {
        nBSTransactionState.setRequestMethod(setRequestMethod(str));
    }

    private static int chekSize(int i11) {
        return i11 < 10 ? i11 : C29705p.f112221c;
    }

    public static void setErrorCodeFromException(NBSTransactionState nBSTransactionState, Exception exc) {
        if (exc instanceof IOException) {
            if (isSocketECONNRESET(exc)) {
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
        if (exc instanceof SocketTimeoutException) {
            nBSTransactionState.setErrorCode(903, exc.toString());
            nBSTransactionState.setStatusCode(903);
            return;
        }
        if (exc instanceof ConnectException) {
            nBSTransactionState.setErrorCode(902, exc.toString());
            nBSTransactionState.setStatusCode(902);
        } else if (exc instanceof MalformedURLException) {
            nBSTransactionState.setErrorCode(900, exc.toString());
            nBSTransactionState.setStatusCode(900);
        } else if (exc instanceof SSLException) {
            nBSTransactionState.setErrorCode(C39135a.f142297i, exc.toString());
            nBSTransactionState.setStatusCode(C39135a.f142297i);
        } else {
            nBSTransactionState.setErrorCode(-1, exc.toString());
            nBSTransactionState.setStatusCode(-1);
        }
    }

    public static void setErrorCodeFromExceptionUrl(NBSTransactionState nBSTransactionState, Exception exc) {
        if (exc instanceof IOException) {
            if (isSocketECONNRESET(exc)) {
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
        if (exc instanceof SocketTimeoutException) {
            nBSTransactionState.setErrorCode(903, exc.toString());
            nBSTransactionState.setStatusCode(903);
            return;
        }
        if (exc instanceof ConnectException) {
            nBSTransactionState.setErrorCode(902, exc.toString());
            nBSTransactionState.setStatusCode(902);
        } else if (exc instanceof MalformedURLException) {
            nBSTransactionState.setErrorCode(900, exc.toString());
            nBSTransactionState.setStatusCode(900);
        } else if (exc instanceof SSLException) {
            nBSTransactionState.setErrorCode(C39135a.f142297i, exc.toString());
            nBSTransactionState.setStatusCode(C39135a.f142297i);
        }
    }

    public static RequestMethodType setRequestMethod(String str) {
        return TextUtils.isEmpty(str) ? RequestMethodType.GET : str.toUpperCase().equals(Request.Method.OPTION) ? RequestMethodType.OPTIONS : str.toUpperCase().equals("GET") ? RequestMethodType.GET : str.toUpperCase().equals("HEAD") ? RequestMethodType.HEAD : str.toUpperCase().equals("POST") ? RequestMethodType.POST : str.toUpperCase().equals(Request.Method.PUT) ? RequestMethodType.PUT : str.toUpperCase().equals(Request.Method.DELETE) ? RequestMethodType.DELETE : str.toUpperCase().equals("TRACE") ? RequestMethodType.TRACE : str.toUpperCase().equals(ConnectMethod.NAME) ? RequestMethodType.CONNECT : RequestMethodType.GET;
    }

    public static void setUrlAndCarrier(NBSTransactionState nBSTransactionState, HttpURLConnection httpURLConnection) {
        String strSubstring;
        try {
            String string = httpURLConnection.getURL().toString();
            if (string.contains("?")) {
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
            nBSTransactionState.setAllGetRequestParams(strSubstring);
            nBSTransactionState.setCarrier("");
        } catch (Throwable unused) {
        }
    }

    public static C29289j.c getAvalidUrlParam(ConcurrentHashMap<HarvestConfiguration.UrlFilter, C29289j.c> concurrentHashMap, String str) throws NullPointerException {
        for (Map.Entry<HarvestConfiguration.UrlFilter, C29289j.c> entry : concurrentHashMap.entrySet()) {
            if (entry.getKey().isAvalidUrl(str)) {
                return entry.getValue();
            }
        }
        return null;
    }

    public static void inspectAndInstrumentResponse(NBSTransactionState nBSTransactionState, HttpURLConnection httpURLConnection) {
        String headerField;
        NBSAndroidAgentImpl impl;
        String headerField2;
        try {
            if (Harvest.isHttp_network_enabled()) {
                if (Harvest.isCdn_enabled() && (impl = NBSAgent.getImpl()) != null) {
                    String cdnHeaderName = impl.m119275m().getCdnHeaderName();
                    InterfaceC29242e interfaceC29242e = log;
                    interfaceC29242e.mo117454a("cdnHeaderName key : " + cdnHeaderName);
                    if (cdnHeaderName != null && !"".equals(cdnHeaderName)) {
                        if (httpURLConnection.getHeaderField(cdnHeaderName) == null) {
                            headerField2 = "";
                        } else {
                            headerField2 = httpURLConnection.getHeaderField(cdnHeaderName);
                        }
                        nBSTransactionState.setCdnVendorName(headerField2);
                        interfaceC29242e.mo117454a("cdnHeaderName value :" + httpURLConnection.getHeaderField(cdnHeaderName));
                    }
                }
                if (!C29705p.m119822v().m119887al()) {
                    headerField = "";
                } else {
                    headerField = httpURLConnection.getHeaderField(C29705p.f112232u);
                }
                if (headerField != null && !"".equals(headerField) && C29705p.m119822v().m119887al()) {
                    log.mo117459c("header:" + headerField);
                    nBSTransactionState.setAppData(headerField);
                }
                C29245h.m117489p("HttpURLConnection  setAppDataNew  start ....");
                if (C29705p.m119822v().m119887al() && C29705p.m119822v().m119844V()) {
                    nBSTransactionState.setAppDataNew(httpURLConnection.getHeaderField(C29705p.f112235x));
                }
                processUrlParams(nBSTransactionState, httpURLConnection);
                int statusCode = nBSTransactionState.getStatusCode();
                try {
                    statusCode = httpURLConnection.getResponseCode();
                } catch (Throwable unused) {
                }
                nBSTransactionState.setStatusCode(statusCode);
            }
        } catch (Exception e11) {
            log.mo117456a("Failed to retrieve response code due to underlying (Harmony?) NPE", e11);
        }
    }

    public static void processHeaderParam(String str, NBSNetworkProcessHeader nBSNetworkProcessHeader, NBSTransactionState nBSTransactionState) {
        C29289j.c avalidUrlParam;
        if (!TextUtils.isEmpty(str) && nBSTransactionState != null && nBSNetworkProcessHeader != null && (avalidUrlParam = getAvalidUrlParam(HarvestConfiguration.getDefaultHarvestConfiguration().getUrlParamArray(), str)) != null) {
            StringBuilder sb2 = new StringBuilder();
            String[] strArr = avalidUrlParam.f110622c;
            if (strArr != null && strArr.length > 0) {
                for (int i11 = 0; i11 < strArr.length; i11++) {
                    String filterHeader = nBSNetworkProcessHeader.getFilterHeader(strArr[i11]);
                    if (!TextUtils.isEmpty(filterHeader)) {
                        sb2.append(strArr[i11]);
                        sb2.append(C32947a.f126952h);
                        sb2.append(filterHeader);
                        sb2.append(C36700v0.f136560d);
                    }
                }
            }
            String string = sb2.toString();
            if (!TextUtils.isEmpty(string)) {
                string = string.substring(0, sb2.length() - 1);
            }
            nBSTransactionState.setFormattedUrlParams(string);
        }
    }

    public static String processParamsFilter(NBSTransactionState nBSTransactionState, String str) throws NullPointerException {
        String[] strArrSplit;
        String url = nBSTransactionState.getUrl();
        if (!TextUtils.isEmpty(url) && !TextUtils.isEmpty(str)) {
            InterfaceC29242e interfaceC29242e = log;
            interfaceC29242e.mo117454a("processParam filter url:" + url + ", urlParam:" + str);
            C29289j.c avalidUrlParam = getAvalidUrlParam(HarvestConfiguration.getDefaultHarvestConfiguration().getUrlParamArray(), url);
            if (avalidUrlParam == null) {
                interfaceC29242e.mo117454a("not find url param");
                nBSTransactionState.setUrlParams("");
                return "";
            }
            String[] strArrSplit2 = str.split("&");
            HashMap map = new HashMap();
            for (String str2 : strArrSplit2) {
                if (str2 != null && (strArrSplit = str2.split("=")) != null && strArrSplit.length == 2) {
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            StringBuilder sb2 = new StringBuilder();
            String[] strArr = avalidUrlParam.f110620a;
            if (strArr != null && strArr.length > 0) {
                for (String str3 : strArr) {
                    String str4 = (String) map.get(str3);
                    if (!TextUtils.isEmpty(str4)) {
                        sb2.append(str3);
                        sb2.append("=");
                        sb2.append(str4);
                        sb2.append("&");
                    }
                }
            }
            String string = sb2.toString();
            if (!TextUtils.isEmpty(string)) {
                string = string.substring(0, string.length() - 1);
            }
            log.mo117454a(" find url param : " + string);
            nBSTransactionState.setUrlParams(string);
            return string;
        }
        nBSTransactionState.setUrlParams("");
        return "";
    }

    public static void processUrlParams(NBSTransactionState nBSTransactionState, final HttpURLConnection httpURLConnection) {
        processParamsFilter(nBSTransactionState, nBSTransactionState.getUrlParams());
        processHeaderParam(nBSTransactionState.getUrl(), new NBSNetworkProcessHeader() { // from class: com.networkbench.agent.impl.instrumentation.NBSTransactionStateUtil.1
            @Override // com.networkbench.agent.impl.instrumentation.NBSNetworkProcessHeader
            public String getFilterHeader(String str) {
                return httpURLConnection.getRequestProperty(str);
            }
        }, nBSTransactionState);
    }

    public static void setApmsHeader(NBSTransactionState nBSTransactionState, HttpURLConnection httpURLConnection) {
        try {
            if (C29705p.m119822v().m119905b()) {
                String strM119895au = C29705p.m119822v().m119895au();
                JSONArray jSONArray = new JSONArray(C29705p.m119822v().m119849a().toString());
                for (int i11 = 0; i11 < chekSize(jSONArray.length()); i11++) {
                    String string = jSONArray.getString(i11);
                    if (TextUtils.isEmpty(httpURLConnection.getRequestProperty(string))) {
                        httpURLConnection.addRequestProperty(string, strM119895au);
                        nBSTransactionState.setUUid(strM119895au);
                        nBSTransactionState.getApmsList().put(string, strM119895au);
                    } else {
                        nBSTransactionState.getApmsList().put(string, httpURLConnection.getRequestProperty(string));
                    }
                }
            }
        } catch (Throwable unused) {
            C29245h.m117489p(" HttpURLConnection apms数据格式解析错误!!!");
        }
    }

    public static void setCrossProcessHeader(NBSTransactionState nBSTransactionState, HttpURLConnection httpURLConnection) {
        try {
            if (C29705p.m119822v().m119887al()) {
                nBSTransactionState.setRequestHeaderIdValue(httpURLConnection.getRequestProperty(C29705p.m119822v().f112308h));
            }
            String strM119890ao = C29705p.m119822v().m119890ao();
            if (!TextUtils.isEmpty(strM119890ao) && C29705p.m119822v().m119887al()) {
                httpURLConnection.setRequestProperty(C29705p.f112233v, C29705p.m119816a(strM119890ao, C29705p.m119817as()));
            }
            if (C29705p.m119822v().m119893ar()) {
                httpURLConnection.setRequestProperty(C29705p.f112234w, C29705p.m119822v().m119891ap());
            }
            setApmsHeader(nBSTransactionState, httpURLConnection);
        } catch (Exception e11) {
            log.mo117460d("NBSTransactionStateUtil  setCrossProcessHeader() has an error :" + e11);
        }
    }

    @Deprecated
    /* renamed from: a */
    void m118548a() {
    }
}
