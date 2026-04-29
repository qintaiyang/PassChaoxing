package com.networkbench.agent.impl.instrumentation;

import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.alipay.mobile.common.rpc.RpcInvokeContext;
import com.networkbench.agent.impl.harvest.HttpLibType;
import com.networkbench.agent.impl.p374a.p375a.C29107b;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.p398b.C29316a;
import com.networkbench.agent.impl.p396e.p398b.C29318c;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29706q;
import com.networkbench.agent.impl.util.C29709t;
import java.lang.annotation.Annotation;
import java.net.InetAddress;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSInterceptorHelper {
    private static final InterfaceC29242e log = C29243f.m117462a();
    private static Map<Integer, NBSTransactionState> mpaasAction = new ConcurrentHashMap();
    private static final String operationTypeValueTag = "(value=";

    private static int chekSize(int i11) {
        return i11 < 10 ? i11 : C29705p.f112221c;
    }

    public static void exceptionHandle(Annotation annotation, int i11) {
        try {
            if (C29705p.m119822v().m119846X()) {
                String mpaasOperationTypeValue = parseMpaasOperationTypeValue(annotation.toString());
                String metaData = getMetaData();
                int currentThreadId = (int) getCurrentThreadId();
                NBSTransactionState nBSTransactionState = new NBSTransactionState();
                InterfaceC29242e interfaceC29242e = log;
                interfaceC29242e.mo117454a("exceptionHandler threadId:" + currentThreadId);
                if (mpaasAction.containsKey(Integer.valueOf(currentThreadId))) {
                    interfaceC29242e.mo117454a("exceptionHandler reset transactionState:");
                    nBSTransactionState = mpaasAction.get(Integer.valueOf(currentThreadId));
                }
                nBSTransactionState.setHttpLibType(HttpLibType.HttpClient);
                nBSTransactionState.setUrl(metaData);
                nBSTransactionState.setFormattedUrlParams(mpaasOperationTypeValue);
                setDnsInfo(new URL(metaData).getHost(), nBSTransactionState);
                nBSTransactionState.setErrorCode(i11, "");
                nBSTransactionState.setStatusCode(i11);
                nBSTransactionState.setErrorDataInfo("", new HashMap(), "");
                nBSTransactionState.end();
                C29680ae.m119551a(new C29318c(nBSTransactionState));
            }
        } catch (Throwable th2) {
            log.mo117455a("error in exceptionHandle", th2);
        }
    }

    public static String getAvaliableIpAddress(String str) {
        String[] strArrSplit;
        return (!str.contains("/") || (strArrSplit = str.split("/")) == null || strArrSplit.length < 2) ? str : strArrSplit[strArrSplit.length - 1];
    }

    public static String parseMpaasOperationTypeValue(String str) {
        if (!str.contains("OperationType") || !str.contains(operationTypeValueTag)) {
            return "";
        }
        String str2 = "Operation-Type=" + str.substring(str.indexOf(operationTypeValueTag) + 7, str.length() - 1);
        log.mo117454a("parse annotation value:" + str2);
        return str2;
    }

    private static long getCurrentThreadId() {
        return Thread.currentThread().getId();
    }

    private static String getMetaData() {
        try {
            return C29705p.m119822v().m119833K().getPackageManager().getApplicationInfo(C29705p.m119822v().m119833K().getPackageName(), 128).metaData.getString("mobilegw.url");
        } catch (PackageManager.NameNotFoundException e11) {
            log.mo117454a("getMetaData NameNotFoundException" + e11.getMessage());
            return "";
        } catch (NullPointerException e12) {
            log.mo117454a("getMetaData NullPointerException" + e12.getMessage());
            return "";
        }
    }

    public static void postHandle(Annotation annotation, RpcInvokeContext rpcInvokeContext) {
        try {
            if (C29705p.m119822v().m119846X()) {
                int currentThreadId = (int) getCurrentThreadId();
                if (mpaasAction.containsKey(Integer.valueOf(currentThreadId))) {
                    NBSTransactionState nBSTransactionState = mpaasAction.get(Integer.valueOf(currentThreadId));
                    nBSTransactionState.setStatusCode(200);
                    if (rpcInvokeContext != null) {
                        InterfaceC29242e interfaceC29242e = log;
                        interfaceC29242e.mo117454a("postHandle context != null");
                        String str = (String) rpcInvokeContext.getResponseHeaders().get(C29705p.f112235x);
                        String str2 = (String) rpcInvokeContext.getResponseHeaders().get(C29705p.f112232u);
                        interfaceC29242e.mo117454a("header is " + str);
                        if (str == null) {
                            str = "";
                        }
                        nBSTransactionState.setAppDataNew(str);
                        if (str2 == null) {
                            str2 = "";
                        }
                        nBSTransactionState.setAppData(str2);
                        if (rpcInvokeContext.getResponseHeaders() != null) {
                            nBSTransactionState.responseHeaderParam.putAll(rpcInvokeContext.getResponseHeaders());
                        }
                    }
                    C29107b c29107bEnd = nBSTransactionState.end();
                    log.mo117454a("add nbsActionData in postHandle:" + c29107bEnd.toString());
                    C29709t.m120034a(new C29316a(c29107bEnd));
                }
                mpaasAction.remove(Integer.valueOf(currentThreadId));
            }
        } catch (Throwable th2) {
            log.mo117455a("error in postHandle", th2);
        }
    }

    public static void preHandle(Annotation annotation, RpcInvokeContext rpcInvokeContext) {
        try {
            if (C29705p.m119822v().m119846X() && annotation != null) {
                String mpaasOperationTypeValue = parseMpaasOperationTypeValue(annotation.toString());
                String metaData = getMetaData();
                NBSTransactionState nBSTransactionState = new NBSTransactionState();
                nBSTransactionState.setHttpLibType(HttpLibType.HttpClient);
                nBSTransactionState.setUrl(metaData);
                nBSTransactionState.setFormattedUrlParams(mpaasOperationTypeValue);
                mpaasAction.put(Integer.valueOf((int) getCurrentThreadId()), nBSTransactionState);
                setDnsInfo(new URL(metaData).getHost(), nBSTransactionState);
                if (rpcInvokeContext != null) {
                    log.mo117454a("RpcInvokeContext context != null");
                    setApmsHeader(rpcInvokeContext, nBSTransactionState);
                    if (rpcInvokeContext.getRequestHeaders() != null) {
                        nBSTransactionState.requestHeaderParam.putAll(rpcInvokeContext.getRequestHeaders());
                    }
                }
            }
        } catch (Throwable th2) {
            log.mo117455a("error in preHandle", th2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void setApmsHeader(RpcInvokeContext rpcInvokeContext, NBSTransactionState nBSTransactionState) {
        try {
            String strM119890ao = C29705p.m119822v().m119890ao();
            if (!TextUtils.isEmpty(strM119890ao) && C29705p.m119822v().m119887al()) {
                rpcInvokeContext.addRequestHeader(C29705p.f112233v, C29705p.m119816a(strM119890ao, C29705p.m119817as()));
            }
            if (C29705p.m119822v().m119887al()) {
                nBSTransactionState.setRequestHeaderIdValue((String) rpcInvokeContext.getRequestHeaders().get(C29705p.m119822v().f112308h));
            }
            if (C29705p.m119822v().m119893ar()) {
                rpcInvokeContext.addRequestHeader(C29705p.f112234w, C29705p.m119822v().m119891ap());
            }
            rpcInvokeContext.getRequestHeaders();
            log.mo117454a("isApms is:" + C29705p.m119822v().m119905b());
            if (C29705p.m119822v().m119905b()) {
                String strM119895au = C29705p.m119822v().m119895au();
                C29245h.m117489p("HttpRequest setCrossProcessHeader uuid :" + strM119895au);
                JSONArray jSONArray = new JSONArray(C29705p.m119822v().m119849a().toString());
                for (int i11 = 0; i11 < chekSize(jSONArray.length()); i11++) {
                    String string = jSONArray.getString(i11);
                    C29245h.m117489p("RpcInvokeContext setCrossProcessHeader apms  :" + string);
                    Map requestHeaders = rpcInvokeContext.getRequestHeaders();
                    if (requestHeaders != null && !requestHeaders.containsKey(string)) {
                        log.mo117454a("RpcInvokeContext add headerValue:" + string + ", uuid:" + strM119895au);
                        rpcInvokeContext.addRequestHeader(string, strM119895au);
                        nBSTransactionState.setUUid(strM119895au);
                    } else if (requestHeaders != null) {
                        nBSTransactionState.getApmsList().put(string, requestHeaders.get(string));
                        C29245h.m117489p("RpcInvokeContext setCrossProcessHeader  apmsList  :" + string);
                    }
                }
            }
        } catch (Throwable th2) {
            log.mo117455a("RpcInvokeContext error ", th2);
        }
    }

    private static void setDnsInfo(String str, NBSTransactionState nBSTransactionState) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            InetAddress[] allByName = InetAddress.getAllByName(str);
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
            InterfaceC29242e interfaceC29242e = log;
            interfaceC29242e.mo117454a("mpass get dns time:" + iCurrentTimeMillis);
            if (C29709t.m120043b(iCurrentTimeMillis)) {
                interfaceC29242e.mo117454a("mpass set dns time into transactionState");
                nBSTransactionState.setDnsElapse(iCurrentTimeMillis);
            }
            if (nBSTransactionState != null) {
                String strM119981a = C29706q.m119981a(allByName);
                nBSTransactionState.setAddressAllStr(strM119981a);
                interfaceC29242e.mo117454a("mpaas allAddress:" + strM119981a);
                if (allByName != null && allByName.length > 0) {
                    interfaceC29242e.mo117454a("mpaas firstAddress:" + allByName[0].toString());
                    nBSTransactionState.setIpAddress(getAvaliableIpAddress(allByName[0].toString()));
                }
            }
        } catch (Throwable th2) {
            log.mo117455a("setDnsInfo error", th2);
        }
    }
}
