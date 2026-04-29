package com.networkbench.agent.impl.harvest;

import android.text.TextUtils;
import com.networkbench.agent.impl.data.C29250a;
import com.networkbench.agent.impl.data.C29289j;
import com.networkbench.agent.impl.harvest.HarvestConfiguration;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.instrumentation.NBSTransactionStateUtil;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.session.network.NBSNetworkCallbackManager;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.commons.httpclient.cookie.RFC2109Spec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ActionData extends HarvestableArray {
    private static final String TAG = "NBSAgent.ActionData";
    private static final InterfaceC29242e log = C29243f.m117462a();

    /* renamed from: IP */
    private String f111053IP;
    private String addressAllStr;
    private String appData;
    private String appDataNew;
    private int app_phase;
    private long bytesReceived;
    private long bytesSent;
    private String carrier;
    private String cdnVendorName;
    private int connectType;
    private String contentType;
    private boolean controllerDispatch;
    private Map dataTag;
    private String errMsg;
    private String errStackTrace;
    private int errorCode;
    private HttpLibType httpLibType;
    private boolean isOk2DnsFromThread;
    private boolean isOkhttp3;
    private JsonObject networkHeaderAndBody;
    private int remainPkTime;
    private String requestBody;
    public HashMap<String, String> requestHeaderParam;
    private RequestMethodType requestMethod;
    private String responseBody;
    public HashMap<String, String> responseHeaderParam;
    private String sessionId;
    private int statusCode;
    private String suuid;
    private int timeToQueueTime;
    private int time_first_package;
    private int time_ssl_handshake;
    private int time_to_connect;
    private int time_to_dns;
    private Long timestamp;
    private int totalTime;
    private HashMap<String, JsonObject> unknown;
    private String url;
    private String urlParams;
    private String userActionId;
    private JsonObject webviewData;

    private boolean findUrlInList(ConcurrentHashMap<HarvestConfiguration.UrlFilter, C29289j.c> concurrentHashMap) {
        return (concurrentHashMap == null || concurrentHashMap.size() == 0 || NBSTransactionStateUtil.getAvalidUrlParam(concurrentHashMap, this.url) == null) ? false : true;
    }

    private int caclErrorCode() {
        int i11 = this.statusCode;
        if (i11 >= 100 && i11 <= 600 && this.errorCode != 905) {
            log.mo117454a("setErrorCode :  重置为0 ... url + " + this.url);
            this.errorCode = 0;
        }
        return this.errorCode;
    }

    private int calcRemainPackageTime() {
        int i11 = this.remainPkTime;
        if (i11 > 0) {
            return i11;
        }
        return 0;
    }

    private boolean conutHttpTime() {
        return ((((C29682ag.m119637d(this.time_ssl_handshake) + C29682ag.m119637d(this.time_to_connect)) + C29682ag.m119637d(this.time_first_package)) + C29682ag.m119637d(this.time_to_dns)) + C29682ag.m119637d(this.remainPkTime)) + C29682ag.m119637d(this.timeToQueueTime) >= this.totalTime;
    }

    private JsonObject filterBlackListHeader(HashMap<String, String> map, boolean z11) throws NullPointerException {
        JsonObject jsonObject = new JsonObject();
        ConcurrentHashMap<HarvestConfiguration.UrlFilter, C29289j.c> urlParamBlackArray = HarvestConfiguration.getDefaultHarvestConfiguration().getUrlParamBlackArray();
        if (urlParamBlackArray.size() > 0) {
            C29289j.c avalidUrlParam = NBSTransactionStateUtil.getAvalidUrlParam(urlParamBlackArray, this.url);
            if (avalidUrlParam != null) {
                String[] strArr = z11 ? avalidUrlParam.f110623d : avalidUrlParam.f110622c;
                if (strArr != null && strArr.length > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    for (String str : strArr) {
                        sb2.append(str.toLowerCase());
                        sb2.append(",");
                    }
                    String string = sb2.toString();
                    for (String str2 : map.keySet()) {
                        String lowerCase = str2.toLowerCase();
                        if (!string.contains(lowerCase + ",") && !isBlackHeaderMatchDefault(lowerCase)) {
                            String str3 = map.get(str2);
                            C29245h.m117489p("blacklist getHeaderData headerParam value:" + str3 + ", key:" + str2);
                            if (!TextUtils.isEmpty(str3)) {
                                jsonObject.addProperty(lowerCase, str3);
                            }
                        }
                    }
                }
            } else {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (!isBlackHeaderMatchDefault(entry.getKey().toLowerCase())) {
                        jsonObject.addProperty(entry.getKey(), entry.getValue());
                    }
                }
            }
        }
        return jsonObject;
    }

    private JsonObject filterWhiteListHeader(HashMap<String, String> map, boolean z11) throws NullPointerException {
        JsonObject jsonObject = new JsonObject();
        C29289j.c avalidUrlParam = NBSTransactionStateUtil.getAvalidUrlParam(HarvestConfiguration.getDefaultHarvestConfiguration().getUrlParamArray(), this.url);
        if (avalidUrlParam != null) {
            C29245h.m117489p("getHeaderData httpUrlParam:  " + avalidUrlParam.toString());
            String[] strArr = z11 ? avalidUrlParam.f110623d : avalidUrlParam.f110622c;
            if (strArr == null || strArr.length <= 0) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (!isBlackHeaderMatchDefault(entry.getKey().toLowerCase())) {
                        jsonObject.addProperty(entry.getKey(), entry.getValue());
                    }
                }
            } else {
                for (String str : strArr) {
                    for (Map.Entry<String, String> entry2 : map.entrySet()) {
                        if (entry2.getKey().toLowerCase().equalsIgnoreCase(str)) {
                            jsonObject.addProperty(entry2.getKey(), entry2.getValue());
                        }
                    }
                }
            }
        }
        if (z11) {
            Logger.debug(TAG, "white list responce header:" + jsonObject);
            return jsonObject;
        }
        Logger.debug(TAG, "white list request header:" + jsonObject);
        return jsonObject;
    }

    private JsonObject getConfigHeaderData(HashMap<String, String> map, boolean z11) {
        JsonObject jsonObject = new JsonObject();
        if (!isUrlBlackListEnabled() && !isUrlWhiteListEnabled()) {
            log.mo117454a("white list and black list is empty");
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!isBlackHeaderMatchDefault(entry.getKey())) {
                    jsonObject.addProperty(entry.getKey(), entry.getValue());
                }
            }
            return jsonObject;
        }
        if (!isUrlBlackListEnabled()) {
            log.mo117454a("white url list");
            return filterWhiteListHeader(map, z11);
        }
        log.mo117454a("black url list url:" + this.url);
        return filterBlackListHeader(map, z11);
    }

    private String getErrorMsg() {
        int i11;
        String str = this.errMsg;
        if (str == null || (i11 = this.statusCode) == 200) {
            return "";
        }
        HttpLibType httpLibType = this.httpLibType;
        return ((httpLibType == HttpLibType.URLConnection || httpLibType == HttpLibType.HttpClient) && i11 <= 600 && i11 >= 400) ? "" : str;
    }

    private String getErrorStackTrace() {
        String str = this.errStackTrace;
        return (str == null || this.statusCode == 200) ? "" : str;
    }

    private void getHeaderData() {
        if (!NBSNetworkCallbackManager.instance.isEnableNetworkContentRecord()) {
            this.networkHeaderAndBody.add(ConfigurationName.REQUEST_HEADERS, new JsonObject());
            return;
        }
        if (NBSNetworkCallbackManager.instance.isRequestHeaderCallbackEnabled() && !isWebViewData()) {
            log.mo117454a("filter request header by user");
            this.networkHeaderAndBody.add(ConfigurationName.REQUEST_HEADERS, NBSNetworkCallbackManager.instance.invokeRequestHeaderCallback(this.url, this.requestHeaderParam));
        } else if (this.requestHeaderParam.size() <= 0) {
            this.networkHeaderAndBody.add(ConfigurationName.REQUEST_HEADERS, new JsonObject());
        } else {
            this.networkHeaderAndBody.add(ConfigurationName.REQUEST_HEADERS, getConfigHeaderData(this.requestHeaderParam, false));
        }
    }

    private void getResHeaderData() {
        if (!NBSNetworkCallbackManager.instance.isEnableNetworkContentRecord()) {
            this.networkHeaderAndBody.add(ConfigurationName.RESPONSE_HEADERS, new JsonObject());
            return;
        }
        if (NBSNetworkCallbackManager.instance.isRespHeaderCallbackEnabled() && !isWebViewData()) {
            this.networkHeaderAndBody.add(ConfigurationName.RESPONSE_HEADERS, NBSNetworkCallbackManager.instance.invokeRespHeaderCallback(this.url, this.responseHeaderParam));
        } else if (this.responseHeaderParam.size() <= 0) {
            this.networkHeaderAndBody.add(ConfigurationName.RESPONSE_HEADERS, new JsonObject());
        } else {
            this.networkHeaderAndBody.add(ConfigurationName.RESPONSE_HEADERS, getConfigHeaderData(this.responseHeaderParam, true));
        }
    }

    private void processRequestBody() {
        if (!NBSNetworkCallbackManager.instance.isEnableNetworkContentRecord()) {
            this.networkHeaderAndBody.add("requestBody", new JsonPrimitive(""));
            return;
        }
        if (!NBSNetworkCallbackManager.instance.isRequestBodyCallbackEnabled() || isWebViewData() || !C29682ag.m119683s(this.contentType)) {
            this.networkHeaderAndBody.add("requestBody", new JsonPrimitive(C29713x.m120068a(getNetworkBody(this.requestBody), (int) C29682ag.m119679o())));
        } else {
            this.networkHeaderAndBody.add("requestBody", new JsonPrimitive(C29713x.m120068a(NBSNetworkCallbackManager.instance.invokeRequestBodyCallback(this.url, this.requestBody), (int) C29682ag.m119679o())));
        }
    }

    private void processResponseBody() {
        if (!NBSNetworkCallbackManager.instance.isEnableNetworkContentRecord()) {
            this.networkHeaderAndBody.add("responseBody", new JsonPrimitive(""));
            return;
        }
        if (!NBSNetworkCallbackManager.instance.isRespBodyCallbackEnabled() || isWebViewData() || !C29682ag.m119683s(this.contentType)) {
            this.networkHeaderAndBody.add("responseBody", new JsonPrimitive(C29713x.m120068a(getNetworkBody(this.responseBody), (int) C29682ag.m119679o())));
        } else {
            this.networkHeaderAndBody.add("responseBody", new JsonPrimitive(C29713x.m120068a(NBSNetworkCallbackManager.instance.invokeRespBodyCallback(this.url, this.responseBody), (int) C29682ag.m119679o())));
        }
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive(check(this.url)));
        jsonArray.add(new JsonPrimitive(""));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.requestMethod.ordinal())));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.httpLibType.ordinal())));
        jsonArray.add(new JsonPrimitive(this.f111053IP));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(calcTotalTime())));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.time_to_dns)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.time_to_connect)));
        int i11 = this.time_first_package;
        if (i11 == -1) {
            i11 = 0;
        }
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(i11)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.time_ssl_handshake)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.statusCode)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(caclErrorCode())));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.bytesSent)));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.bytesReceived)));
        jsonArray.add(this.appData == null ? null : new JsonPrimitive(this.appData));
        String str = this.contentType;
        if (str == null) {
            str = "";
        }
        jsonArray.add(new JsonPrimitive(str));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.controllerDispatch ? 1 : 0)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.connectType)));
        String str2 = this.cdnVendorName;
        if (str2 == null) {
            str2 = "";
        }
        jsonArray.add(new JsonPrimitive(str2));
        if (C29705p.m119822v().m119883ah()) {
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.app_phase)));
        } else {
            jsonArray.add(new JsonPrimitive((Number) 0));
        }
        int i12 = this.timeToQueueTime;
        if (i12 == -1) {
            i12 = 0;
        }
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(i12)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(calcRemainPackageTime() != -1 ? calcRemainPackageTime() : 0)));
        HashMap<String, JsonObject> map = this.unknown;
        if (map != null) {
            jsonArray.add(C29682ag.m119629c((Map<String, JsonObject>) map));
        } else {
            jsonArray.add(new JsonObject());
        }
        String str3 = this.appDataNew;
        if (str3 == null) {
            str3 = "";
        }
        jsonArray.add(new JsonPrimitive(str3));
        jsonArray.add(new JsonPrimitive(""));
        jsonArray.add(new JsonPrimitive(getHttpData()));
        C29705p c29705pM119822v = C29705p.m119822v();
        String str4 = this.sessionId;
        if (str4 == null) {
            str4 = "";
        }
        jsonArray.add(new JsonPrimitive(new C29250a(c29705pM119822v, str4, getTimestamp().longValue() + getTotalTime()).asJsonObject().toString()));
        JsonObject jsonObject = this.webviewData;
        jsonArray.add(new JsonPrimitive(jsonObject != null ? jsonObject.toString() : ""));
        jsonArray.add(new JsonPrimitive(this.userActionId));
        jsonArray.add(new JsonPrimitive(getErrorMsg()));
        jsonArray.add(new JsonPrimitive(getErrorStackTrace()));
        return jsonArray;
    }

    public void calcFirstpackage() {
        if (C29682ag.m119637d(this.time_first_package) == 0) {
            this.time_first_package = C29682ag.m119637d((((this.totalTime - C29682ag.m119637d(this.time_ssl_handshake)) - C29682ag.m119637d(this.time_to_connect)) - C29682ag.m119637d(this.time_to_dns)) - C29682ag.m119637d(this.remainPkTime));
        }
    }

    public void calcQueueTime() {
        if (this.time_first_package > 0) {
            this.timeToQueueTime = C29682ag.m119637d(((((this.totalTime - C29682ag.m119637d(this.time_ssl_handshake)) - C29682ag.m119637d(this.time_to_connect)) - C29682ag.m119637d(this.time_first_package)) - C29682ag.m119637d(this.time_to_dns)) - C29682ag.m119637d(this.remainPkTime));
        } else {
            this.time_first_package = C29682ag.m119637d(((((this.totalTime - C29682ag.m119637d(this.time_ssl_handshake)) - C29682ag.m119637d(this.time_to_connect)) - C29682ag.m119637d(this.time_first_package)) - C29682ag.m119637d(this.time_to_dns)) - C29682ag.m119637d(this.remainPkTime));
            this.timeToQueueTime = 0;
        }
    }

    public int calcTotalTime() {
        return this.totalTime;
    }

    public void correctDataInfo() {
        InterfaceC29242e interfaceC29242e = log;
        interfaceC29242e.mo117454a(String.format("before connecttime:%d, ssl:%d, remainpktime:%d, firstpk:%d, dns:%d, alltime:%d, queuetime:%d", Integer.valueOf(this.time_to_connect), Integer.valueOf(this.time_ssl_handshake), Integer.valueOf(this.remainPkTime), Integer.valueOf(this.time_first_package), Integer.valueOf(this.time_to_dns), Integer.valueOf(this.totalTime), Integer.valueOf(this.timeToQueueTime)));
        checkActionData();
        calcFirstpackage();
        calcQueueTime();
        interfaceC29242e.mo117454a(String.format("after connecttime:%d, ssl:%d, remainpktime:%d, firstpk:%d, dns:%d, alltime:%d, queuetime:%d", Integer.valueOf(this.time_to_connect), Integer.valueOf(this.time_ssl_handshake), Integer.valueOf(this.remainPkTime), Integer.valueOf(this.time_first_package), Integer.valueOf(this.time_to_dns), Integer.valueOf(this.totalTime), Integer.valueOf(this.timeToQueueTime)));
    }

    public String getAddressAllStr() {
        return this.addressAllStr;
    }

    public int getAllTime() {
        return C29682ag.m119637d(this.time_to_dns) + C29682ag.m119637d(this.time_to_connect) + C29682ag.m119637d(this.time_ssl_handshake) + C29682ag.m119637d(this.time_first_package) + C29682ag.m119637d(this.remainPkTime) + C29682ag.m119637d(this.timeToQueueTime);
    }

    public String getAppData() {
        return this.appData;
    }

    public String getAppDataNew() {
        return this.appDataNew;
    }

    public int getAppPhase() {
        return this.app_phase;
    }

    public long getBytesReceived() {
        return this.bytesReceived;
    }

    public long getBytesSent() {
        return this.bytesSent;
    }

    public String getCarrier() {
        return this.carrier;
    }

    public String getCdnVendorName() {
        return this.cdnVendorName;
    }

    public String getContentType() {
        return this.contentType;
    }

    public Map getDataTag() {
        return this.dataTag;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public HttpLibType getHttpLibType() {
        return this.httpLibType;
    }

    public String getIP() {
        return this.f111053IP;
    }

    public int getRemainPkTime() {
        return this.remainPkTime;
    }

    public RequestMethodType getRequestMethod() {
        return this.requestMethod;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getSuuid() {
        return this.suuid;
    }

    public int getTime_first_package() {
        return this.time_first_package;
    }

    public int getTime_ssl_handshake() {
        return this.time_ssl_handshake;
    }

    public int getTime_to_connect() {
        return this.time_to_connect;
    }

    public int getTime_to_dns() {
        return this.time_to_dns;
    }

    public Long getTimestamp() {
        return this.timestamp;
    }

    public int getTotalTime() {
        return this.totalTime;
    }

    public HashMap<String, JsonObject> getUnknown() {
        return this.unknown;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUrlParams() {
        return this.urlParams;
    }

    public boolean isOk2DnsFromThread() {
        return this.isOk2DnsFromThread;
    }

    public boolean isOkhttp3() {
        C29245h.m117495v("isOkhttp3 : " + this.isOkhttp3);
        C29245h.m117495v("isOkhttp3 : " + C29705p.m119822v().f112304d);
        return this.isOkhttp3 && C29705p.m119822v().f112304d;
    }

    public boolean isWebViewData() {
        HttpLibType httpLibType = this.httpLibType;
        return httpLibType == HttpLibType.Webview || httpLibType == HttpLibType.WebviewAJAX || httpLibType == HttpLibType.WebViewResource;
    }

    public void setAddressAllStr(String str) {
        this.addressAllStr = str;
    }

    public void setAppData(String str) {
        this.appData = str;
    }

    public void setAppDataNew(String str) {
        this.appDataNew = str;
    }

    public void setAppPhase(int i11) {
        this.app_phase = i11;
    }

    public void setBytesReceived(long j11) {
        this.bytesReceived = j11;
    }

    public void setBytesSent(long j11) {
        this.bytesSent = j11;
    }

    public void setCarrier(String str) {
        this.carrier = str;
    }

    public void setCdnVendorName(String str) {
        this.cdnVendorName = str;
    }

    public void setConnectType(int i11) {
        this.connectType = i11;
    }

    public void setContentType(String str) {
        this.contentType = str;
    }

    public void setDataTag(Map map) {
        this.dataTag = map;
    }

    public void setErrorCode(int i11) {
        int i12 = this.statusCode;
        if (i12 >= 100 && i12 <= 600 && i11 != 905) {
            log.mo117454a("setErrorCode :  重置为0 ... url + " + this.url);
            this.errorCode = 0;
            return;
        }
        log.mo117454a("setErrorCode  : " + i11 + " ......url" + this.url);
        this.errorCode = i11;
    }

    public void setErrorInfo(String str, String str2) {
        if (str == null) {
            str = "";
        }
        this.errMsg = str;
        if (str2 == null) {
            str2 = "";
        }
        this.errStackTrace = str2;
    }

    public void setHttpLibType(HttpLibType httpLibType) {
        this.httpLibType = httpLibType;
    }

    public void setIP(String str) {
        this.f111053IP = str;
    }

    public void setOk2DnsFromThread(boolean z11) {
        this.isOk2DnsFromThread = z11;
    }

    public void setOkhttp3(boolean z11) {
        this.isOkhttp3 = z11;
    }

    public void setRemainPkTime(int i11) {
        this.remainPkTime = i11;
    }

    public void setRequestBody(String str) {
        this.requestBody = str;
    }

    public void setRequestMethod(RequestMethodType requestMethodType) {
        this.requestMethod = requestMethodType;
    }

    public void setResponseBody(String str) {
        this.responseBody = str;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    public void setStatusCode(int i11) {
        this.statusCode = i11;
    }

    public void setSuuid(String str) {
        this.suuid = str;
    }

    public void setTimeToQueueTime(int i11) {
        this.timeToQueueTime = i11;
    }

    public void setTime_first_package(int i11) {
        this.time_first_package = i11;
    }

    public void setTime_ssl_handshake(int i11) {
        this.time_ssl_handshake = i11;
    }

    public void setTime_to_connect(int i11) {
        this.time_to_connect = i11;
    }

    public void setTime_to_dns(int i11) {
        this.time_to_dns = i11;
    }

    public void setTimestamp(Long l11) {
        this.timestamp = l11;
    }

    public void setTotalTime(int i11) {
        this.totalTime = i11;
    }

    public void setUnknown(HashMap<String, JsonObject> map) {
        this.unknown = map;
    }

    public void setUrlParams(String str) {
        this.urlParams = str;
    }

    public void setUserActionId(String str) {
        if (str == null) {
            str = "";
        }
        this.userActionId = str;
    }

    public void setWebviewData(JsonObject jsonObject) {
        if (jsonObject == null) {
            return;
        }
        this.webviewData = jsonObject;
    }

    public String toString() {
        return "[url=" + this.url + ", carrier=" + this.carrier + ", totalTime(include timeQueueTime)=" + calcTotalTime() + ", statusCode=" + this.statusCode + ", errorCode=" + this.errorCode + ", bytesSent=" + this.bytesSent + ", bytesReceived=" + this.bytesReceived + ", appData=" + this.appData + ", timestamp=" + this.timestamp + ", totalTime=" + this.totalTime + ", urlParams=" + this.urlParams + ", requestMethod=" + this.requestMethod + ", httpLibType=" + this.httpLibType + ", IP = " + this.f111053IP + ", time_to_dns = " + this.time_to_dns + ", time_to_connect = " + this.time_to_connect + ",time_to_ssl= " + this.time_ssl_handshake + ", time_first_package =" + this.time_first_package + ",content_type=" + this.contentType + ",ctl_flag=" + (this.controllerDispatch ? 1 : 0) + ",connectType=" + this.connectType + ",cdnVendorName=" + this.cdnVendorName + ",app_phase=" + this.app_phase + ", timeQueueTime:" + this.timeToQueueTime + ", remainPkTime:" + calcRemainPackageTime() + ", webviewData" + this.webviewData + ",userActionId:" + this.userActionId + ", errMsg:" + getErrorMsg() + ", errStack:" + getErrorStackTrace() + ",requestBody:" + this.networkHeaderAndBody + "]";
    }

    public ActionData() {
        HttpLibType httpLibType = HttpLibType.URLConnection;
        this.httpLibType = httpLibType;
        this.f111053IP = "";
        this.time_to_dns = -1;
        this.time_to_connect = -1;
        this.time_ssl_handshake = -1;
        this.time_first_package = 0;
        this.timeToQueueTime = 0;
        this.remainPkTime = 0;
        this.unknown = new HashMap<>();
        this.app_phase = 0;
        this.isOkhttp3 = false;
        this.addressAllStr = "";
        this.requestMethod = RequestMethodType.GET;
        this.httpLibType = httpLibType;
        this.requestHeaderParam = new HashMap<>();
        this.responseHeaderParam = new HashMap<>();
        this.networkHeaderAndBody = new JsonObject();
        this.sessionId = NBSBitmapBeansControl.getInstance().getSessionId();
        this.requestBody = "";
        this.responseBody = "";
        this.userActionId = "";
        this.errMsg = "";
        this.errStackTrace = "";
        this.webviewData = null;
    }

    private String check(String str) {
        if (str.length() >= 1024) {
            return str.substring(0, 1024);
        }
        return str;
    }

    private String getHttpData() {
        if (!C29705p.m119822v().m119868aE().m119994b()) {
            Logger.debug(TAG, "isRecordNetworkEnabled false, get Http data return empty");
            return "";
        }
        getHeaderData();
        getResHeaderData();
        processRequestBody();
        processResponseBody();
        return C29682ag.m119614b(this.networkHeaderAndBody).toString();
    }

    private String getNetworkBody(String str) {
        if (!isUrlBlackListEnabled() && !isUrlWhiteListEnabled()) {
            log.mo117454a("network body white list and black list is empty");
            return str;
        }
        if (!isUrlBlackListEnabled()) {
            log.mo117454a("network body white url list");
            if (!findUrlInList(HarvestConfiguration.getDefaultHarvestConfiguration().getUrlParamArray())) {
                return "";
            }
        } else {
            log.mo117454a("network body black url list url:" + this.url);
            if (findUrlInList(HarvestConfiguration.getDefaultHarvestConfiguration().getUrlParamBlackArray())) {
                return "";
            }
        }
        return str;
    }

    private boolean isBlackHeaderMatchDefault(String str) {
        if (C29713x.m120074c(str) || str.equalsIgnoreCase("authorization") || str.equalsIgnoreCase("cookie") || str.equalsIgnoreCase("proxy-authorization") || str.equalsIgnoreCase(RFC2109Spec.SET_COOKIE_KEY)) {
            return true;
        }
        return false;
    }

    private boolean isUrlBlackListEnabled() {
        return HarvestConfiguration.getDefaultHarvestConfiguration().isUrlBlackListEnabled();
    }

    private boolean isUrlWhiteListEnabled() {
        return HarvestConfiguration.getDefaultHarvestConfiguration().isUrlWhiteListEnabled();
    }

    public void checkActionData() {
        if (conutHttpTime()) {
            if (this.isOkhttp3) {
                this.totalTime = getAllTime();
                return;
            }
            int i11 = this.time_ssl_handshake;
            int i12 = this.totalTime;
            if (i11 >= i12) {
                this.time_ssl_handshake = -1;
            }
            if (this.time_to_connect >= i12) {
                this.time_to_connect = -1;
            }
            if (this.time_to_dns >= i12) {
                this.time_to_dns = -1;
            }
            if (this.remainPkTime >= i12) {
                this.remainPkTime = -1;
            }
            if (this.time_first_package >= i12) {
                this.time_first_package = -1;
            }
            if (conutHttpTime()) {
                this.time_to_connect = -1;
            }
            if (conutHttpTime()) {
                this.time_ssl_handshake = -1;
            }
            if (conutHttpTime()) {
                this.remainPkTime = -1;
            }
            if (conutHttpTime()) {
                this.time_first_package = -1;
            }
            if (conutHttpTime()) {
                this.timeToQueueTime = 0;
            }
        }
    }

    public void setUrl(String str) {
        if (str.length() > 1024) {
            str = str.substring(0, 1024);
        }
        this.url = str;
    }
}
