package com.networkbench.agent.impl.instrumentation;

import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import com.networkbench.agent.impl.asyncaction.InterfaceC29115e;
import com.networkbench.agent.impl.data.type.C29297f;
import com.networkbench.agent.impl.data.type.EnumC29308q;
import com.networkbench.agent.impl.data.type.SlowStartState;
import com.networkbench.agent.impl.harvest.HttpLibType;
import com.networkbench.agent.impl.harvest.RequestMethodType;
import com.networkbench.agent.impl.p374a.p375a.C29106a;
import com.networkbench.agent.impl.p374a.p375a.C29107b;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.socket.C29645n;
import com.networkbench.agent.impl.socket.C29649r;
import com.networkbench.agent.impl.socket.C29650s;
import com.networkbench.agent.impl.socket.p425a.EnumC29630b;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29698i;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29706q;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.BaseMonitor;
import com.umeng.analytics.pro.C30836f;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSTransactionState {
    private static final String TAG = "NBSAgent.NBSTransactionState";
    public static final int URLLIMIT = 1024;
    private static final InterfaceC29242e log = C29243f.m117462a();

    /* renamed from: a */
    String f111232a;
    private String addressAllStr;
    private String allGetRequestParams;
    private Map<String, String> apmsList;
    private String appData;
    private String appDataNew;
    private int appPhase;
    private UUID attachedUnit;
    private long bytesReceived;
    private long bytesSent;
    private String carrier;
    private String cdnVendorName;
    private String contentType;
    private Map dataTag;
    private int dnsElapse;
    private long endTime;
    private int errorCode;
    private C29106a errorData;
    private String exception;
    private int firstPacketPeriod;
    private String formattedUrlParams;
    private boolean hasInvokeSetTrace;
    public volatile boolean hasParseUrlParams;
    private HttpLibType httpLibType;
    private String ipAddress;
    public boolean isConnect;
    private boolean isNetworkErrorExist;
    private boolean isOk2DnsFromThread;
    private boolean isOkhttp3;
    public int remainPackage;
    private String requestBody;
    private String requestHeaderIdValue;
    public HashMap<String, String> requestHeaderParam;
    private RequestMethodType requestMethod;
    private String responseBody;
    public HashMap<String, String> responseHeaderParam;
    private String sessionId;
    private int sslHandShakeTime;
    private long startTime;
    private EnumC29448a state;
    private int statusCode;
    private int tcpHandShakeTime;
    private InterfaceC29115e traceMetrics;
    private C29107b transactionData;
    private String url;
    private C29650s urlBuilder;
    private String urlParams;
    private String userActionId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.instrumentation.NBSTransactionState$a */
    public enum EnumC29448a {
        READY,
        SENT,
        COMPLETE
    }

    public NBSTransactionState() {
        this(false);
    }

    public void setStatusCode(int i11) {
        this.isConnect = true;
        if (isComplete()) {
            this.statusCode = i11;
            log.mo117461e("setStatusCode(...) called on TransactionState in " + this.state.toString() + " state");
        } else {
            this.statusCode = i11;
            if (i11 == 200) {
                log.mo117459c("set status code:" + i11);
            }
        }
        if (this.statusCode == 0) {
            this.statusCode = -1;
        }
    }

    public NBSTransactionState(boolean z11) {
        this.hasParseUrlParams = false;
        this.statusCode = 0;
        this.appDataNew = "";
        this.isNetworkErrorExist = false;
        this.requestHeaderIdValue = "";
        this.isConnect = false;
        this.apmsList = new ConcurrentHashMap();
        this.exception = null;
        this.formattedUrlParams = null;
        this.urlParams = null;
        this.urlBuilder = new C29650s();
        this.addressAllStr = "";
        this.isOk2DnsFromThread = false;
        this.hasInvokeSetTrace = false;
        this.ipAddress = "";
        this.firstPacketPeriod = -1;
        this.userActionId = "";
        this.requestHeaderParam = new HashMap<>();
        this.responseHeaderParam = new HashMap<>();
        this.f111232a = "";
        this.isOkhttp3 = false;
        try {
            this.dataTag = C29705p.m119822v().m119922f();
            initMembers();
            if (!z11) {
                setTraces();
            }
            this.appPhase = C29297f.f110663a.m117913a();
        } catch (Throwable th2) {
            log.mo117461e("error init NBSTransactionState e:" + th2.getMessage());
        }
    }

    private String checkAppDataNew(String str) {
        try {
            C29245h.m117489p("checkAppDataNew  " + str);
            if (!C29705p.m119822v().m119905b()) {
                C29245h.m117489p("checkAppDataNew  apms" + C29705p.m119822v().m119905b());
                return str;
            }
            JSONObject jSONObject = TextUtils.isEmpty(str) ? new JSONObject() : new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray(C29705p.m119822v().m119849a().toString());
            C29245h.m117489p("checkAppDataNew apmsIssue" + jSONArray.toString());
            for (int i11 = 0; i11 < checkSize(jSONArray.length()); i11++) {
                String string = jSONArray.getString(i11);
                C29245h.m117489p("checkAppDataNew   headerValue" + string);
                if (checkRepetition(string)) {
                    Map<String, String> map = this.apmsList;
                    if (map != null) {
                        for (String str2 : map.keySet()) {
                            if (str2.equalsIgnoreCase(string)) {
                                String str3 = this.apmsList.get(str2);
                                jSONObject2.put(str2, str3);
                                C29245h.m117489p("checkAppDataNew checkRepetition!  headerValue   res" + str3);
                            }
                        }
                    }
                } else {
                    if (!TextUtils.isEmpty(this.f111232a)) {
                        jSONObject2.put(string, this.f111232a);
                    }
                    C29245h.m117489p("checkAppDataNew checkRepetition  headerValue" + string);
                }
            }
            jSONObject.put("apms", jSONObject2);
            C29245h.m117489p("checkAppDataNew  apmsJson" + jSONObject.toString());
            return jSONObject.toString();
        } catch (Throwable th2) {
            C29245h.m117489p("setAppDataNew JSONException has error " + th2.getLocalizedMessage());
            return "";
        }
    }

    private void checkAppPhase(C29107b c29107b) {
        if (this.appPhase != C29297f.f110663a.m117913a()) {
            c29107b.m116798i(0);
        }
    }

    private boolean checkRepetition(String str) {
        Map<String, String> map = this.apmsList;
        if (map == null) {
            return false;
        }
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (it.next().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    private int checkSize(int i11) {
        return i11 < 10 ? i11 : C29705p.f112221c;
    }

    private String getTrimmedUrl(String str) {
        int iIndexOf = str.indexOf(63);
        if (iIndexOf < 0 && (iIndexOf = str.indexOf(59)) < 0) {
            iIndexOf = str.length();
        }
        return str.substring(0, iIndexOf);
    }

    private boolean isWebViewData() {
        HttpLibType httpLibType = this.httpLibType;
        return httpLibType == HttpLibType.Webview || httpLibType == HttpLibType.WebviewAJAX || httpLibType == HttpLibType.WebViewResource;
    }

    private void setInfoIfHttpClientLib(C29107b c29107b) {
        c29107b.m116785d(C29680ae.m119556d(this.addressAllStr));
        C29645n c29645nM119201e = C29649r.m119218a().m119201e(this.addressAllStr);
        if (c29645nM119201e != null) {
            c29107b.m116788e(c29645nM119201e.m119192a());
            c29107b.m116768a(c29645nM119201e.m119194b());
        }
        String strM119559e = C29680ae.m119559e(this.addressAllStr);
        if (!TextUtils.isEmpty(strM119559e)) {
            this.ipAddress = strM119559e;
        }
        c29107b.m116782c(this.ipAddress);
    }

    private void setInfoIfOkhttpLib(C29107b c29107b, String str) {
        if (this.isOk2DnsFromThread) {
            c29107b.m116796h(C29649r.m119221b(str) + c29107b.m116758C());
        }
        if (c29107b.m116802m() <= 0) {
            c29107b.m116785d(C29680ae.m119548a(str));
        }
        if (c29107b.m116804o() <= 0) {
            c29107b.m116788e(C29649r.m119218a().m119199c(str));
        }
        if (c29107b.m116776b() <= 0) {
            c29107b.m116768a(C29649r.m119218a().m119200d(str));
        }
    }

    private C29107b toTransactionData() {
        if (!isComplete()) {
            log.mo117461e("toTransactionData() called on incomplete TransactionState");
        }
        if (this.url == null) {
            log.mo117460d("Attempted to convert a TransactionState instance with no URL into a TransactionData");
            return null;
        }
        C29245h.m117489p("requestHeaderParam : " + this.requestHeaderParam.size());
        C29245h.m117489p("responseHeaderParam : " + this.responseHeaderParam.size());
        log.mo117454a("firstpktime:" + this.firstPacketPeriod + ", remainPackage:" + this.remainPackage);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("this.statusCode :  ");
        sb2.append(this.statusCode);
        C29245h.m117496w(sb2.toString());
        C29245h.m117496w("this.errorCode :  " + this.errorCode);
        if (this.transactionData == null) {
            String trimmedUrl = getTrimmedUrl(this.url);
            String str = this.carrier;
            long j11 = this.endTime;
            long j12 = this.startTime;
            this.transactionData = new C29107b(trimmedUrl, str, (int) (j11 - j12), this.statusCode, this.errorCode, this.bytesSent, this.bytesReceived, this.appData, this.formattedUrlParams, this.urlParams, this.requestMethod, this.httpLibType, this.dnsElapse, this.ipAddress, this.tcpHandShakeTime, this.sslHandShakeTime, this.firstPacketPeriod, this.cdnVendorName, this.contentType, this.appPhase, this.userActionId, this.allGetRequestParams, this.remainPackage, this.requestHeaderParam, this.responseHeaderParam, this.appDataNew, j12, this.requestHeaderIdValue, j11, this.requestBody, this.responseBody);
        }
        this.transactionData.m116774a(this.dataTag);
        checkAppPhase(this.transactionData);
        this.transactionData.m116786d(this.addressAllStr);
        this.transactionData.m116779b(this.isOk2DnsFromThread);
        this.transactionData.m116775a(this.isOkhttp3);
        this.transactionData.m116792f(this.sessionId);
        if (!isWebViewData()) {
            setOtherTimeInfo(this.transactionData);
        }
        return this.transactionData;
    }

    public boolean checkAmpsHeader(String str) {
        return checkHeader(str, this.apmsList);
    }

    public void endOkTcpData() {
        C29107b c29107b = this.transactionData;
        if (c29107b != null) {
            c29107b.m116785d(this.tcpHandShakeTime);
            this.transactionData.m116781c(this.sslHandShakeTime);
            this.transactionData.m116788e(this.firstPacketPeriod);
            this.transactionData.m116768a(this.remainPackage);
        }
    }

    public String getAllGetRequestParams() {
        return this.allGetRequestParams;
    }

    public Map<String, String> getApmsList() {
        return this.apmsList;
    }

    public int getAppPhase() {
        return this.appPhase;
    }

    public UUID getAttachedUnit() {
        return this.attachedUnit;
    }

    public long getBytesReceived() {
        return this.bytesReceived;
    }

    public String getCdnVendorName() {
        return this.cdnVendorName;
    }

    public String getConfigIpAddress() {
        String str = this.url;
        if (str == null) {
            return "";
        }
        String strM119980a = C29706q.m119980a(str);
        if (TextUtils.isEmpty(strM119980a)) {
            return "";
        }
        String strM119554c = C29680ae.m119554c(strM119980a);
        if (!TextUtils.isEmpty(strM119554c)) {
            this.ipAddress = strM119554c;
        }
        if (this.httpLibType == HttpLibType.HttpClient) {
            String strM119559e = C29680ae.m119559e(this.addressAllStr);
            if (!TextUtils.isEmpty(strM119559e)) {
                this.ipAddress = strM119559e;
            }
        }
        return this.ipAddress;
    }

    public String getContentType() {
        return this.contentType;
    }

    public int getDnsElapse() {
        return this.dnsElapse;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public C29106a getErrorData() {
        return this.errorData;
    }

    public String getException() {
        return this.exception;
    }

    public int getFirstPacketPeriod() {
        return this.firstPacketPeriod;
    }

    public String getFormattedUrlParams() {
        return this.formattedUrlParams;
    }

    public HttpLibType getHttpLibType() {
        return this.httpLibType;
    }

    public String getIpAddress() {
        return this.ipAddress;
    }

    public String getRequestMethod() {
        return this.requestMethod.name();
    }

    public RequestMethodType getRequestMethodType() {
        return this.requestMethod;
    }

    public int getSslHandShakeTime() {
        return this.sslHandShakeTime;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public EnumC29448a getState() {
        return this.state;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public int getTcpHandShakeTime() {
        return this.tcpHandShakeTime;
    }

    public C29107b getTransactionData() {
        return this.transactionData;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUrlParams() {
        return this.urlParams;
    }

    public boolean isComplete() {
        return this.state.ordinal() >= EnumC29448a.COMPLETE.ordinal();
    }

    public boolean isError() {
        int i11 = this.statusCode;
        return i11 >= 400 || i11 == -1;
    }

    public boolean isNetworkExist() {
        return this.isNetworkErrorExist;
    }

    public boolean isOkhttp3() {
        return this.isOkhttp3;
    }

    public boolean isSent() {
        return this.state.ordinal() >= EnumC29448a.SENT.ordinal();
    }

    public JsonObject networkForActionTrace(long j11) {
        JsonObject jsonObject = new JsonObject();
        try {
            jsonObject.add("offset", new JsonPrimitive((Number) Long.valueOf(this.startTime - j11)));
            jsonObject.add("url", new JsonPrimitive(getUrl()));
            jsonObject.add(RemoteMessageConst.MessageBody.PARAM, this.formattedUrlParams == null ? new JsonPrimitive("") : new JsonPrimitive(this.formattedUrlParams));
            jsonObject.add("method", new JsonPrimitive((Number) Integer.valueOf(this.requestMethod.ordinal())));
            jsonObject.add("hc", new JsonPrimitive((Number) Integer.valueOf(this.statusCode)));
            jsonObject.add("ec", new JsonPrimitive((Number) Integer.valueOf(this.errorCode)));
            jsonObject.add(C30836f.f118351ac, new JsonPrimitive((Number) Long.valueOf(this.endTime - this.startTime)));
            jsonObject.add(BaseMonitor.COUNT_POINT_DNS, new JsonPrimitive((Number) Integer.valueOf(this.dnsElapse)));
            jsonObject.add("tcp", new JsonPrimitive((Number) Integer.valueOf(this.tcpHandShakeTime)));
            jsonObject.add("ssl", new JsonPrimitive((Number) Integer.valueOf(this.sslHandShakeTime)));
            jsonObject.add("fp", new JsonPrimitive((Number) Integer.valueOf(this.firstPacketPeriod)));
            jsonObject.add("rp", new JsonPrimitive((Number) Integer.valueOf(this.remainPackage)));
            jsonObject.add("lq", new JsonPrimitive((Number) 0));
            jsonObject.add("bs", new JsonPrimitive((Number) Long.valueOf(this.bytesSent)));
            jsonObject.add(BrightRemindSetting.BRIGHT_REMIND, new JsonPrimitive((Number) Long.valueOf(this.bytesReceived)));
            JsonPrimitive jsonPrimitive = null;
            jsonObject.add(MapBundleKey.MapObjKey.OBJ_TEXT, this.appData == null ? null : new JsonPrimitive(this.appData));
            if (isEnableBrsAgent()) {
                if (this.appDataNew != null) {
                    jsonPrimitive = new JsonPrimitive(this.appDataNew);
                }
                jsonObject.add("txn", jsonPrimitive);
            }
            return jsonObject;
        } catch (Throwable th2) {
            log.mo117455a("completeSegmentParams has an error ", th2);
            return jsonObject;
        }
    }

    public JsonObject networkForTrace() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("host", new JsonPrimitive(this.ipAddress));
        jsonObject.add("url", new JsonPrimitive(getUrl()));
        jsonObject.add("httpStatus", new JsonPrimitive((Number) Integer.valueOf(this.statusCode)));
        jsonObject.add(Constants.KEY_ERROR_CODE, new JsonPrimitive((Number) Integer.valueOf(this.errorCode)));
        jsonObject.add("bytesSent", new JsonPrimitive((Number) Long.valueOf(this.bytesSent)));
        jsonObject.add("bytesReceived", new JsonPrimitive((Number) Long.valueOf(this.bytesReceived)));
        jsonObject.add(BaseMonitor.COUNT_POINT_DNS, new JsonPrimitive((Number) Integer.valueOf(this.dnsElapse)));
        jsonObject.add("conn", new JsonPrimitive((Number) Integer.valueOf(this.tcpHandShakeTime)));
        jsonObject.add("fp", new JsonPrimitive((Number) Integer.valueOf(this.firstPacketPeriod)));
        jsonObject.add("ssl", new JsonPrimitive((Number) Integer.valueOf(this.sslHandShakeTime)));
        jsonObject.add("txData", this.appData == null ? null : new JsonPrimitive(this.appData));
        if (isEnableBrsAgent()) {
            jsonObject.add("txDataNew", this.appDataNew != null ? new JsonPrimitive(this.appDataNew) : null);
        }
        return jsonObject;
    }

    public void resetStartTimeStamp(long j11) {
        this.startTime = j11;
    }

    public void setAddress(String str) {
        this.urlBuilder.m119228a(str);
    }

    public void setAddressAllStr(String str) {
        this.addressAllStr = str;
    }

    public void setAllGetRequestParams(String str) {
        this.allGetRequestParams = str;
    }

    public void setAttachedTrace(InterfaceC29115e interfaceC29115e, UUID uuid) {
        this.traceMetrics = interfaceC29115e;
        this.attachedUnit = uuid;
        NBSTraceUnit nBSTraceUnitMo116834b = interfaceC29115e.mo116834b();
        if (nBSTraceUnitMo116834b == null || nBSTraceUnitMo116834b.unitType != EnumC29308q.OPERATE_ACTION_ROOT_UNIT) {
            return;
        }
        this.userActionId = this.traceMetrics.mo116834b().metricName;
        Logger.debug(TAG, "set network userActionId attach operate value:" + this.userActionId);
    }

    public void setBytesReceived(long j11) {
        this.bytesReceived = j11;
        log.mo117459c(j11 + "bytes received");
    }

    public void setBytesReceivedContent(long j11) {
        if (this.bytesReceived <= 0) {
            this.bytesReceived = j11;
            log.mo117459c(j11 + "bytes received");
        }
    }

    public void setBytesSentAfterComplete(long j11) {
        log.mo117459c("After Complete " + j11 + " bytes sent.");
        this.bytesSent = j11;
        this.state = EnumC29448a.SENT;
    }

    public void setCdnVendorName(String str) {
        this.cdnVendorName = str;
    }

    public void setContentType(String str) {
        this.contentType = str;
    }

    public void setDnsElapse(int i11) {
        this.dnsElapse = i11;
    }

    public void setEndTime(long j11) {
        UUID uuid;
        this.endTime = j11;
        InterfaceC29115e interfaceC29115e = this.traceMetrics;
        if (interfaceC29115e == null || (uuid = this.attachedUnit) == null) {
            return;
        }
        interfaceC29115e.mo116833a(uuid);
    }

    public void setErrorCode(int i11, String str) {
        this.errorCode = i11;
        this.exception = str;
        log.mo117454a("errorCode:" + this.errorCode + ", errorInfo:" + this.exception);
    }

    public void setErrorDataInfo(String str, Map<String, Object> map, String str2) {
        int i11;
        C29106a c29106a = this.errorData;
        c29106a.f109749b = map;
        HttpLibType httpLibType = this.httpLibType;
        if ((httpLibType == HttpLibType.URLConnection || httpLibType == HttpLibType.HttpClient) && (i11 = this.statusCode) <= 600 && i11 >= 400) {
            c29106a.f109748a = "";
            c29106a.f109750c = "";
        } else {
            c29106a.f109748a = str;
            c29106a.f109750c = str2;
        }
        this.isNetworkErrorExist = true;
    }

    public void setFirstPacketPeriod(int i11) {
        this.firstPacketPeriod = i11;
    }

    public void setFormattedUrlParams(String str) {
        String str2 = this.urlParams;
        if (str2 != null && !str2.isEmpty()) {
            if (str.isEmpty()) {
                str = this.urlParams;
            } else {
                str = this.urlParams + "&" + str;
            }
        }
        if (str.endsWith("&")) {
            str = str.substring(0, str.length() - 1);
        }
        if (str == null || str.length() <= 1024) {
            this.formattedUrlParams = str;
        } else {
            this.formattedUrlParams = str.substring(0, 1024);
        }
        this.hasParseUrlParams = true;
    }

    public void setHttpLibType(HttpLibType httpLibType) {
        this.httpLibType = httpLibType;
    }

    public void setOk2DnsFromThread(boolean z11) {
        this.isOk2DnsFromThread = z11;
    }

    public void setOtherTimeInfo(C29107b c29107b) {
        String str;
        if (c29107b == null || (str = this.url) == null) {
            return;
        }
        String strM119980a = C29706q.m119980a(str);
        if (C29682ag.m119682r(strM119980a)) {
            return;
        }
        if (this.statusCode == 901) {
            this.ipAddress = "";
            return;
        }
        String strM119554c = C29680ae.m119554c(strM119980a);
        if (!C29682ag.m119682r(strM119554c)) {
            this.ipAddress = strM119554c;
        }
        if (C29682ag.m119682r(this.ipAddress) && c29107b.m116756A() == HttpLibType.OkHttp) {
            Map<String, String> map = C29649r.f112018b;
            this.ipAddress = map.get(strM119980a) != null ? map.get(strM119980a) : "";
        }
        if (C29682ag.m119682r(this.ipAddress)) {
            try {
                InetAddress[] allByName = InetAddress.getAllByName(strM119980a);
                if (allByName != null) {
                    this.ipAddress = allByName[0].getHostAddress();
                }
            } catch (Throwable unused) {
            }
        }
        c29107b.m116782c(this.ipAddress);
    }

    public void setPort(int i11) {
        this.urlBuilder.m119226a(i11);
    }

    public void setRemainPackage(int i11) {
        this.remainPackage = i11;
    }

    public void setRequestBody(String str) {
        if (str == null) {
            return;
        }
        this.requestBody = str;
    }

    public void setRequestHeaderIdValue(String str) {
        log.mo117454a("setRequestHeaderIdValue:" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.requestHeaderIdValue = str;
    }

    public void setRequestMethod(RequestMethodType requestMethodType) {
        this.requestMethod = requestMethodType;
    }

    public void setResponseBody(String str) {
        if (str == null) {
            return;
        }
        this.responseBody = str;
    }

    public void setSslHandShakeTime(int i11) {
        this.sslHandShakeTime = i11;
    }

    public void setState(int i11) {
        EnumC29448a enumC29448a = EnumC29448a.READY;
        if (i11 == enumC29448a.ordinal()) {
            this.state = enumC29448a;
            return;
        }
        EnumC29448a enumC29448a2 = EnumC29448a.SENT;
        if (i11 == enumC29448a2.ordinal()) {
            this.state = enumC29448a2;
            return;
        }
        EnumC29448a enumC29448a3 = EnumC29448a.COMPLETE;
        if (i11 == enumC29448a3.ordinal()) {
            this.state = enumC29448a3;
        }
    }

    public void setTcpHandShakeTime(int i11) {
        this.tcpHandShakeTime = i11;
    }

    public void setTraces() {
        if (this.hasInvokeSetTrace) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            NBSTraceEngine.enterMethod("", SlowStartState.SegmentType.NETWORK.getValue(), EnumC29308q.UNIT_TYPE_FOR_NETWORK);
        }
        this.hasInvokeSetTrace = true;
    }

    @VisibleForTesting
    public void setTransactionData(C29107b c29107b) {
        this.transactionData = c29107b;
    }

    public void setUUid(String str) {
        this.f111232a = str;
    }

    public void setUrlParams(String str) {
        this.urlParams = str;
    }

    public void setokhttp3(boolean z11) {
        this.isOkhttp3 = z11;
    }

    public String toString() {
        return "NBSTransactionState{hasParseUrlParams=" + this.hasParseUrlParams + ", url='" + this.url + "', statusCode=" + this.statusCode + ", errorCode=" + this.errorCode + ", bytesSent=" + this.bytesSent + ", bytesReceived=" + this.bytesReceived + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", state=" + this.state + ", addressAllStr='" + this.addressAllStr + "', requestMethod=" + this.requestMethod + ", httpLibType=" + this.httpLibType + ", isOk2DnsFromThread=" + this.isOk2DnsFromThread + ", dnsElapse=" + this.dnsElapse + ", ipAddress='" + this.ipAddress + "', tcpHandShakeTime=" + this.tcpHandShakeTime + ", firstPacketPeriod=" + this.firstPacketPeriod + ", remainPackage=" + this.remainPackage + ", sslHandShakeTime=" + this.sslHandShakeTime + ", uuid='" + this.f111232a + "', isOkhttp3=" + this.isOkhttp3 + ", thread Name = " + Thread.currentThread().getName() + '}';
    }

    private boolean checkHeader(String str, Map<String, String> map) {
        boolean z11;
        String next;
        Iterator<String> it = map.keySet().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.equalsIgnoreCase(str)) {
                    z11 = true;
                    break;
                }
            } else {
                z11 = false;
                next = "";
                break;
            }
        }
        if (!TextUtils.isEmpty(next)) {
            map.remove(next);
        }
        return z11;
    }

    private void initMembers() {
        this.startTime = System.currentTimeMillis();
        this.tcpHandShakeTime = -1;
        this.sslHandShakeTime = -1;
        this.carrier = "Other";
        this.state = EnumC29448a.READY;
        this.errorCode = EnumC29630b.OK.m119152a();
        this.requestMethod = RequestMethodType.GET;
        this.httpLibType = HttpLibType.URLConnection;
        this.dnsElapse = -1;
        this.ipAddress = "";
        this.errorData = new C29106a();
        this.sessionId = NBSBitmapBeansControl.getInstance().getSessionId();
        this.requestBody = "";
        this.responseBody = "";
    }

    private boolean isEnableBrsAgent() {
        return C29705p.m119822v().m119844V();
    }

    private boolean isEqualsToNBSRequestHeader(String str) {
        if (TextUtils.isEmpty(str) || !str.equalsIgnoreCase(C29705p.m119822v().f112308h)) {
            return false;
        }
        return true;
    }

    public boolean checkTransparentHeader(String str) {
        if (C29713x.m120074c(str)) {
            return false;
        }
        return C29698i.m119798a().m119804b(str);
    }

    public C29107b end() {
        setEndState();
        return toTransactionData();
    }

    public C29107b endWithEndTimeStamp(long j11) {
        setEndState();
        setEndTime(j11);
        return toTransactionData();
    }

    public C29107b newend() {
        if (!isComplete()) {
            this.state = EnumC29448a.COMPLETE;
        }
        return toTransactionData();
    }

    public void setAppData(String str) {
        if (!isComplete()) {
            this.appData = str;
            "".equals(str);
            return;
        }
        log.mo117461e("setAppData(...) called on TransactionState in " + this.state.toString() + " state");
    }

    public void setAppDataNew(String str) {
        if (!isComplete()) {
            this.appDataNew = checkAppDataNew(str);
            return;
        }
        log.mo117461e("setAppDataNew(...) called on TransactionState in " + this.state.toString() + " state");
    }

    public void setBytesSent(long j11) {
        if (!isComplete()) {
            log.mo117459c(j11 + " bytes sent");
            this.bytesSent = j11;
            this.state = EnumC29448a.SENT;
            return;
        }
        log.mo117461e("setBytesSent(...) called on TransactionState in " + this.state.toString() + " state");
    }

    public void setEndState() {
        if (!isComplete()) {
            this.state = EnumC29448a.COMPLETE;
            setEndTime(System.currentTimeMillis());
            NBSTraceEngine.notifyObserverAddNetworkToSegment(this);
            C29705p.m119822v().m119938i(this.bytesReceived);
        }
    }

    public void setIpAddress(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str == null) {
            str = "";
        }
        this.ipAddress = str;
    }

    public void setNBSRequestHeader(String str, String str2) {
        try {
            if (C29705p.m119822v().m119887al() && isEqualsToNBSRequestHeader(str)) {
                setRequestHeaderIdValue(str2);
            }
        } catch (Throwable th2) {
            log.mo117460d("setting value error:" + th2.getMessage());
        }
    }

    public void setUrl(String str) {
        String strM119592a = C29682ag.m119592a(str);
        if (strM119592a == null) {
            return;
        }
        if (strM119592a.length() > 1024) {
            strM119592a = strM119592a.substring(0, 1024);
        }
        if (!isSent()) {
            this.url = strM119592a;
            return;
        }
        log.mo117461e("setUrl(...) called on TransactionState in " + this.state.toString() + " state");
    }

    public void setCarrier(String str) {
    }
}
