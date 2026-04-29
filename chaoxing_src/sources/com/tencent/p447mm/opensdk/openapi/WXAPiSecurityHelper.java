package com.tencent.p447mm.opensdk.openapi;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.iflytek.cloud.SpeechEvent;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.p447mm.opensdk.modelbase.BaseReq;
import com.tencent.p447mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.p447mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.p447mm.opensdk.utils.C30373d;
import com.tencent.p447mm.opensdk.utils.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONArray;
import org.json.JSONObject;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class WXAPiSecurityHelper {
    private static final int MAX_STORE_KEY = 100;
    private static final int MAX_STORE_VALUE = 2048;
    private static final String SECURITY_KEY_TIMESTAMP_SECOND = "security_key_timestamp_second";
    private static final String STORE_VALUE_DATA = "security_key_resp";
    private static final String TAG = "MicroMsg.SDK.WXAPiSecurityHelper";
    private final Context context;
    private final CopyOnWriteArraySet<String> overtimeSyncReqSet = new CopyOnWriteArraySet<>();

    /* renamed from: sp */
    private final SharedPreferences f115599sp;

    public static class ExtraSecurityCheckRes {
        public static final int Directly_NoPass = 1;
        public static final int Directly_Pass = 0;
        public static final int Need_Deep_Check = 2;
    }

    public interface IHttpCheckCallback {
        void onHttpCheckFinish(PromiseShareRule promiseShareRule);
    }

    public interface ISecurityCheck {
        void onCheckFinish(boolean z11);
    }

    public interface ISecuritySyncCheck {
        void onSyncCheckFinish(boolean z11);
    }

    public static class PassContext {
        String appid;
        String inputUrl;
        PromiseShareRule localRule;
        String reqSessionId;
        String version;

        private PassContext() {
            this.reqSessionId = "";
            this.appid = "";
            this.inputUrl = "";
            this.version = "";
            this.localRule = new PromiseShareRule();
        }
    }

    public static class PromiseShareRule {
        String appidInRule;
        String buffer;
        public long nextRequestIntervalSecond;
        String orgJsonData;
        String reqAppid;
        int state;
        List<UrlRule> urlRuleList;
        long userWaitTimeMs;

        private PromiseShareRule() {
            this.orgJsonData = "";
            this.reqAppid = "";
            this.appidInRule = "";
            this.urlRuleList = new ArrayList();
            this.buffer = "";
        }

        public long getLegalReqInterval() {
            long j11 = this.nextRequestIntervalSecond;
            if (j11 <= 0 || j11 >= 86400) {
                j11 = 3600;
            }
            Log.m122978d(WXAPiSecurityHelper.TAG, "getLegalReqInterval = ".concat(String.valueOf(j11)));
            return j11;
        }

        public long getLegalUserWaitTime() {
            long j11 = this.userWaitTimeMs;
            if (j11 <= 100 || j11 >= 60000) {
                j11 = 5000;
            }
            Log.m122978d(WXAPiSecurityHelper.TAG, "getLegalUserWaitTime = ".concat(String.valueOf(j11)));
            return j11;
        }
    }

    public static class UrlRule {
        String host;
        List<String> mustQueryKey;

        private UrlRule() {
            this.host = "";
            this.mustQueryKey = new ArrayList();
        }
    }

    public static class WXSecurityData {
        String appid;
        long lastStoreTimeStampSecond;
        String respDataJson;

        private WXSecurityData() {
            this.appid = "";
            this.respDataJson = "";
        }

        public boolean isBasicParamsAllowed() {
            long j11 = this.lastStoreTimeStampSecond;
            return (!((j11 > 0L ? 1 : (j11 == 0L ? 0 : -1)) > 0 && (j11 > (System.currentTimeMillis() / 1000) ? 1 : (j11 == (System.currentTimeMillis() / 1000) ? 0 : -1)) < 0) || C30373d.m122991b(this.appid) || C30373d.m122991b(this.respDataJson)) ? false : true;
        }
    }

    public static class CheckRuleResult {
        public static final int NoPass = 2;
        public static final int Pass = 1;
        public static final int Unknown = 0;

        private CheckRuleResult() {
        }
    }

    public static class RuleState {
        public static final int InRule = 1;
        public static final int None = 0;
        public static final int NotInRule = 2;

        private RuleState() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int checkRuleCanPass(String str, PromiseShareRule promiseShareRule) {
        String str2;
        Log.m122978d(TAG, "checkRuleCanPass, start check!");
        if (promiseShareRule.orgJsonData.length() > 2048) {
            Log.m122982w(TAG, "response json is too long!");
            return 0;
        }
        int i11 = promiseShareRule.state;
        if (i11 == 2) {
            str2 = "checkRuleCanPass, not in rule";
        } else {
            if (i11 != 1 || !promiseShareRule.appidInRule.equals(promiseShareRule.reqAppid)) {
                Log.m122978d(TAG, "checkRuleCanPass, unknown");
                return 0;
            }
            if (promiseShareRule.urlRuleList.size() == 0) {
                str2 = "checkRuleCanPass, urlRuleList empty!";
            } else {
                boolean zCheckUrlParametersLegal = checkUrlParametersLegal(str, promiseShareRule);
                Log.m122978d(TAG, "checkRuleCanPass, urlCheckResult = ".concat(String.valueOf(zCheckUrlParametersLegal)));
                if (!zCheckUrlParametersLegal) {
                    Log.m122978d(TAG, "checkRuleCanPass, no pass");
                    return 2;
                }
                str2 = "checkRuleCanPass, pass";
            }
        }
        Log.m122978d(TAG, str2);
        return 1;
    }

    private void doRequestAsync(PassContext passContext) {
        Log.m122978d(TAG, "doRequestAsync");
        doRequest(passContext, new IHttpCheckCallback() { // from class: com.tencent.mm.opensdk.openapi.WXAPiSecurityHelper.3
            @Override // com.tencent.mm.opensdk.openapi.WXAPiSecurityHelper.IHttpCheckCallback
            public void onHttpCheckFinish(PromiseShareRule promiseShareRule) {
                WXAPiSecurityHelper.this.storeIfNecessary(promiseShareRule);
            }
        });
    }

    private void doRequestSync(final PassContext passContext, final ISecuritySyncCheck iSecuritySyncCheck) {
        Log.m122980i(TAG, "requestId = " + passContext.reqSessionId);
        final Timer timer = new Timer(passContext.reqSessionId);
        timer.schedule(new TimerTask() { // from class: com.tencent.mm.opensdk.openapi.WXAPiSecurityHelper.4
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                Log.m122980i(WXAPiSecurityHelper.TAG, "sync request overtime, requestId = " + passContext.reqSessionId);
                WXAPiSecurityHelper.this.overtimeSyncReqSet.add(passContext.reqSessionId);
                ISecuritySyncCheck iSecuritySyncCheck2 = iSecuritySyncCheck;
                if (iSecuritySyncCheck2 != null) {
                    iSecuritySyncCheck2.onSyncCheckFinish(true);
                }
            }
        }, passContext.localRule.getLegalUserWaitTime());
        doRequest(passContext, new IHttpCheckCallback() { // from class: com.tencent.mm.opensdk.openapi.WXAPiSecurityHelper.5
            @Override // com.tencent.mm.opensdk.openapi.WXAPiSecurityHelper.IHttpCheckCallback
            public void onHttpCheckFinish(PromiseShareRule promiseShareRule) {
                ISecuritySyncCheck iSecuritySyncCheck2;
                timer.cancel();
                if (WXAPiSecurityHelper.this.overtimeSyncReqSet.contains(passContext.reqSessionId)) {
                    WXAPiSecurityHelper.this.overtimeSyncReqSet.remove(passContext.reqSessionId);
                } else if (iSecuritySyncCheck != null) {
                    int iCheckRuleCanPass = WXAPiSecurityHelper.this.checkRuleCanPass(passContext.inputUrl, promiseShareRule);
                    boolean z11 = true;
                    if (iCheckRuleCanPass == 1) {
                        iSecuritySyncCheck2 = iSecuritySyncCheck;
                    } else {
                        if (iCheckRuleCanPass == 2) {
                            iSecuritySyncCheck2 = iSecuritySyncCheck;
                        } else {
                            int iCheckRuleCanPass2 = WXAPiSecurityHelper.this.checkRuleCanPass(passContext.inputUrl, WXAPiSecurityHelper.this.convert2ShareRule(passContext.appid, WXAPiSecurityHelper.this.getStoredData(passContext.appid).respDataJson));
                            ISecuritySyncCheck iSecuritySyncCheck3 = iSecuritySyncCheck;
                            if (iCheckRuleCanPass2 != 2) {
                                iSecuritySyncCheck2 = iSecuritySyncCheck3;
                            } else {
                                iSecuritySyncCheck2 = iSecuritySyncCheck3;
                            }
                        }
                        z11 = false;
                    }
                    iSecuritySyncCheck2.onSyncCheckFinish(z11);
                }
                WXAPiSecurityHelper.this.storeIfNecessary(promiseShareRule);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void extraSecurityCheckDoCallback(final ISecurityCheck iSecurityCheck, final boolean z11) {
        if (iSecurityCheck != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.mm.opensdk.openapi.WXAPiSecurityHelper.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    Log.m122978d(WXAPiSecurityHelper.TAG, "has got result, callback on Main Thread.");
                    iSecurityCheck.onCheckFinish(z11);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    private String getStoreKey(String str) {
        return "security_key_appid_".concat(String.valueOf(str));
    }

    public void commitSp(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.f115599sp.edit();
        editorEdit.putString(getStoreKey(str), str2);
        editorEdit.commit();
    }

    public PromiseShareRule convert2ShareRule(String str, String str2) {
        PromiseShareRule promiseShareRule = new PromiseShareRule();
        promiseShareRule.reqAppid = str;
        promiseShareRule.orgJsonData = str2;
        if (C30373d.m122991b(str2)) {
            Log.m122978d(TAG, "convert2ShareRule: jsonRespData is empty");
            return promiseShareRule;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            promiseShareRule.state = jSONObject.optInt("state", 0);
            promiseShareRule.appidInRule = jSONObject.optString("appid_rule", "");
            promiseShareRule.userWaitTimeMs = jSONObject.optLong("wait_time", 0L);
            promiseShareRule.nextRequestIntervalSecond = jSONObject.optLong("interval", 0L);
            promiseShareRule.buffer = jSONObject.optString(SpeechEvent.KEY_EVENT_TTS_BUFFER, "");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rules");
            if (jSONArrayOptJSONArray != null) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i11);
                    UrlRule urlRule = new UrlRule();
                    urlRule.host = jSONObject2.optString("host");
                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("querys");
                    if (jSONArrayOptJSONArray2 != null) {
                        for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                            if (!C30373d.m122991b(jSONArrayOptJSONArray2.optString(i12, ""))) {
                                urlRule.mustQueryKey.add(jSONArrayOptJSONArray2.optString(i12, ""));
                            }
                        }
                    }
                    promiseShareRule.urlRuleList.add(urlRule);
                }
            }
            return promiseShareRule;
        } catch (Exception e11) {
            Log.m122979e(TAG, "coverJson2ShareRule fail, ex = " + e11.getMessage());
            return promiseShareRule;
        }
    }

    public String cookStoreJson(String str, PromiseShareRule promiseShareRule) {
        if (promiseShareRule != null && !C30373d.m122991b(str)) {
            try {
                int i11 = promiseShareRule.state;
                if (i11 != 2) {
                    return i11 == 1 ? covertShareRule2Json(promiseShareRule) : "";
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("state", promiseShareRule.state);
                jSONObject.put("interval", promiseShareRule.getLegalReqInterval());
                jSONObject.put(SpeechEvent.KEY_EVENT_TTS_BUFFER, promiseShareRule.buffer.length() > 64 ? "" : promiseShareRule.buffer);
                return jSONObject.toString();
            } catch (Exception e11) {
                Log.m122979e(TAG, "storeCheckResp fail, ex = " + e11.getMessage());
            }
        }
        return "";
    }

    public String covertShareRule2Json(PromiseShareRule promiseShareRule) {
        if (promiseShareRule == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("state", promiseShareRule.state);
            jSONObject.put("appid_rule", promiseShareRule.appidInRule);
            jSONObject.put("wait_time", promiseShareRule.userWaitTimeMs);
            jSONObject.put("interval", promiseShareRule.nextRequestIntervalSecond);
            jSONObject.put(SpeechEvent.KEY_EVENT_TTS_BUFFER, promiseShareRule.buffer.length() > 64 ? "" : promiseShareRule.buffer);
            JSONArray jSONArray = new JSONArray();
            for (UrlRule urlRule : promiseShareRule.urlRuleList) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("host", urlRule.host);
                jSONObject2.put("querys", new JSONArray((Collection) urlRule.mustQueryKey));
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("rules", jSONArray);
            return jSONObject.toString();
        } catch (Exception e11) {
            Log.m122979e(TAG, "covertShareRule2Json fail, ex = " + e11.getMessage());
            return "";
        }
    }

    public int doExtraSecurityCheck(String str, String str2, String str3, final ISecurityCheck iSecurityCheck) {
        Log.m122980i(TAG, "doExtraSecurityCheck: start!");
        if (C30373d.m122991b(str) || C30373d.m122991b(str3)) {
            Log.m122979e(TAG, "doExtraSecurityCheck: appid or inputurl is empty!");
            return 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        PassContext passContext = new PassContext();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(jCurrentTimeMillis);
        sb2.append(new Random().nextInt(9999));
        passContext.reqSessionId = String.format("%s", sb2.toString());
        passContext.appid = str;
        passContext.inputUrl = str3;
        passContext.version = str2;
        WXSecurityData storedData = getStoredData(str);
        if (this.context.getPackageManager().checkPermission("android.permission.INTERNET", this.context.getPackageName()) != 0) {
            Log.m122982w(TAG, "doExtraSecurityCheck: No Internet permission!");
            return 0;
        }
        if (!storedData.isBasicParamsAllowed()) {
            Log.m122978d(TAG, "doExtraSecurityCheck: local data illegal!");
            doRequestAsync(passContext);
            return 0;
        }
        PromiseShareRule promiseShareRuleConvert2ShareRule = convert2ShareRule(passContext.appid, storedData.respDataJson);
        passContext.localRule = promiseShareRuleConvert2ShareRule;
        boolean z11 = (storedData.lastStoreTimeStampSecond + promiseShareRuleConvert2ShareRule.getLegalReqInterval()) * 1000 < System.currentTimeMillis();
        Log.m122978d(TAG, "doExtraSecurityCheck: needDoNextReq: " + z11 + ", last req time stamp:" + storedData.lastStoreTimeStampSecond);
        if (!z11) {
            int iCheckRuleCanPass = checkRuleCanPass(passContext.inputUrl, passContext.localRule);
            Log.m122978d(TAG, "doExtraSecurityCheck: no needDoNextReq, read local rule: ".concat(String.valueOf(iCheckRuleCanPass)));
            return iCheckRuleCanPass == 2 ? 1 : 0;
        }
        Log.m122978d(TAG, "doExtraSecurityCheck: needDoNextReq, state: " + passContext.localRule.state);
        if (passContext.localRule.state != 1) {
            doRequestAsync(passContext);
            return 0;
        }
        doRequestSync(passContext, new ISecuritySyncCheck() { // from class: com.tencent.mm.opensdk.openapi.WXAPiSecurityHelper.1
            @Override // com.tencent.mm.opensdk.openapi.WXAPiSecurityHelper.ISecuritySyncCheck
            public void onSyncCheckFinish(boolean z12) {
                WXAPiSecurityHelper.this.extraSecurityCheckDoCallback(iSecurityCheck, z12);
            }
        });
        return 2;
    }

    public WXSecurityData getStoredData(String str) {
        String str2;
        WXSecurityData wXSecurityData = new WXSecurityData();
        Log.m122978d(TAG, "getStoredData, appid = ".concat(String.valueOf(str)));
        try {
            if (this.f115599sp.contains(getStoreKey(str))) {
                JSONObject jSONObject = new JSONObject(this.f115599sp.getString(getStoreKey(str), ""));
                long jOptLong = jSONObject.optLong(SECURITY_KEY_TIMESTAMP_SECOND);
                String strOptString = jSONObject.optString(STORE_VALUE_DATA);
                wXSecurityData.appid = str;
                wXSecurityData.lastStoreTimeStampSecond = jOptLong;
                wXSecurityData.respDataJson = strOptString;
                str2 = "getStoredData, Ok, appid = " + str + "timeStampSecond: " + wXSecurityData.lastStoreTimeStampSecond;
            } else {
                str2 = "getStoredData, fail, not exist!";
            }
            Log.m122978d(TAG, str2);
            return wXSecurityData;
        } catch (Exception e11) {
            Log.m122979e(TAG, "getStoredData fail, ex = " + e11.getMessage());
            return wXSecurityData;
        }
    }

    public StringBuffer postHttpRequest(String str, String str2, String str3) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            String strEncode = URLEncoder.encode(str, "UTF-8");
            String strEncode2 = URLEncoder.encode(str3, "UTF-8");
            String str4 = String.format("https://mp.weixin.qq.com/publicpoc/opensdkconf?action=GetShareConf&appid=%s&sdkVersion=%s&buffer=%s", strEncode, str2, strEncode2);
            Log.m122978d(TAG, "request http, url = " + str4 + ", appid = " + strEncode + ", version = " + str2 + ", buffer = " + strEncode2);
            HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str4).openConnection());
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setReadTimeout(60000);
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            Log.m122980i(TAG, "http respCode = ".concat(String.valueOf(responseCode)));
            if (responseCode == 200) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    stringBuffer.append(line);
                }
                Log.m122978d(TAG, "http response = ".concat(String.valueOf(stringBuffer)));
                bufferedReader.close();
            }
            httpURLConnection.disconnect();
            return stringBuffer;
        } catch (Exception e11) {
            Log.m122979e(TAG, "http request fail, ex = " + e11.getMessage());
            return stringBuffer;
        }
    }

    public WXAPiSecurityHelper(Context context) {
        this.context = context;
        this.f115599sp = context.getSharedPreferences("__wx_opensdk_sp__", 0);
    }

    private boolean checkUrlParametersLegal(String str, PromiseShareRule promiseShareRule) {
        boolean z11;
        Uri uri = Uri.parse(str);
        String host = uri.getHost();
        if (C30373d.m122991b(host)) {
            Log.m122980i(TAG, "checkUrlParameters, host empty!");
            return false;
        }
        for (int i11 = 0; i11 < promiseShareRule.urlRuleList.size(); i11++) {
            UrlRule urlRule = promiseShareRule.urlRuleList.get(i11);
            if (host.equals(urlRule.host)) {
                int i12 = 0;
                for (int i13 = 0; i13 < urlRule.mustQueryKey.size(); i13++) {
                    try {
                        String str2 = urlRule.mustQueryKey.get(i13);
                        Log.m122978d(TAG, "checkRuleCanPass, key = ".concat(String.valueOf(str2)));
                        if (!C30373d.m122991b(uri.getQueryParameter(str2))) {
                            i12++;
                        }
                    } catch (Exception e11) {
                        Log.m122979e(TAG, "checkRuleCanPass, parse fail, e = %s" + e11.getMessage());
                    }
                }
                if (i12 == urlRule.mustQueryKey.size()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                Log.m122978d(TAG, "checkRuleCanPass, rule.host = " + urlRule.host + ", queryOk = " + z11);
                return z11;
            }
        }
        return false;
    }

    private void doRequest(final PassContext passContext, final IHttpCheckCallback iHttpCheckCallback) {
        C30373d.m122989b().submit(new Runnable() { // from class: com.tencent.mm.opensdk.openapi.WXAPiSecurityHelper.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws IOException {
                NBSRunnableInstrumentation.preRunMethod(this);
                WXAPiSecurityHelper wXAPiSecurityHelper = WXAPiSecurityHelper.this;
                PassContext passContext2 = passContext;
                iHttpCheckCallback.onHttpCheckFinish(WXAPiSecurityHelper.this.convert2ShareRule(passContext.appid, wXAPiSecurityHelper.postHttpRequest(passContext2.appid, passContext2.version, passContext2.localRule.buffer).toString()));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    private void storeCheckResp(String str, PromiseShareRule promiseShareRule) {
        String strCookStoreJson = cookStoreJson(str, promiseShareRule);
        Log.m122978d(TAG, "cookStoreJson = ".concat(String.valueOf(strCookStoreJson)));
        if (C30373d.m122991b(strCookStoreJson)) {
            Log.m122982w(TAG, "cookStoreJson get null!");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(SECURITY_KEY_TIMESTAMP_SECOND, System.currentTimeMillis() / 1000);
            jSONObject.put(STORE_VALUE_DATA, strCookStoreJson);
            commitSp(str, jSONObject.toString());
        } catch (Exception e11) {
            Log.m122979e(TAG, "storeCheckResp fail, ex = " + e11.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storeIfNecessary(PromiseShareRule promiseShareRule) {
        Log.m122978d(TAG, "storeIfNecessary");
        if (!C30373d.m122991b(promiseShareRule.reqAppid) && promiseShareRule.reqAppid.length() <= 100) {
            if (!C30373d.m122991b(promiseShareRule.orgJsonData) && promiseShareRule.orgJsonData.length() <= 2048) {
                if (promiseShareRule.state == 1 && promiseShareRule.reqAppid.equals(promiseShareRule.appidInRule)) {
                    Log.m122978d(TAG, "storeIfNecessary, in rule");
                    storeCheckResp(promiseShareRule.reqAppid, promiseShareRule);
                }
                if (promiseShareRule.state == 2) {
                    Log.m122978d(TAG, "storeIfNecessary, not rule");
                    storeCheckResp(promiseShareRule.reqAppid, promiseShareRule);
                    return;
                }
                return;
            }
            Log.m122980i(TAG, "store fail! response json illegal!");
            return;
        }
        Log.m122980i(TAG, "store fail! reqAppid illegal!");
    }

    public String extractMayNeedDoSecurityCheckUrl(String str, BaseReq baseReq) {
        if (baseReq.getType() != 2) {
            return "";
        }
        SendMessageToWX.Req req = (SendMessageToWX.Req) baseReq;
        if (req.message.getType() != 5) {
            return "";
        }
        WXWebpageObject wXWebpageObject = (WXWebpageObject) req.message.mediaObject;
        if (C30373d.m122991b(wXWebpageObject.webpageUrl)) {
            Log.m122980i(TAG, "webpageUrl empty, don't need check.");
            return "";
        }
        Log.m122980i(TAG, "need check.");
        return wXWebpageObject.webpageUrl;
    }

    public String getLocalStoredJson(String str) {
        return getStoredData(str).respDataJson;
    }
}
