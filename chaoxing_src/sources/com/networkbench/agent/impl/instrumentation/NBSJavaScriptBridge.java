package com.networkbench.agent.impl.instrumentation;

import android.webkit.JavascriptInterface;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HarvestConfiguration;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.webview.C29737m;
import com.networkbench.com.google.gson.Gson;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import me.C37737b;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSJavaScriptBridge {
    private static InterfaceC29242e log = C29243f.m117462a();
    private static String METHOD = "method";
    private static String PARAMS = "params";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class NBSWebViewResult {
        public String resultData;
        public String resultType;
    }

    @JavascriptInterface
    public void onEvent(String str) {
        if (Harvest.isWebView_enabled()) {
            log.mo117454a("onWebViewEvent : " + str);
            NBSAppAgent.onEvent(str);
        }
    }

    public static Map<String, Object> JsonToHashMap(JSONObject jSONObject) {
        HashMap map = new HashMap();
        try {
            Iterator itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String strValueOf = String.valueOf(itKeys.next());
                map.put(strValueOf, jSONObject.get(strValueOf).toString());
            }
            return map;
        } catch (Throwable th2) {
            C29245h.m117475c("JsonToHashMap has an error : ", th2);
            return map;
        }
    }

    @JavascriptInterface
    public static void logJsResult(String str) {
        try {
            NBSWebViewResult nBSWebViewResult = new NBSWebViewResult();
            nBSWebViewResult.resultType = "pageInfo";
            nBSWebViewResult.resultData = str;
            C29680ae.m119551a(nBSWebViewResult);
        } catch (Throwable th2) {
            C29245h.m117475c("logJsResult has an error : ", th2);
        }
    }

    @JavascriptInterface
    public static void logRes(String str) {
        try {
            log.mo117454a("NBSJavascriptBrige logRes:" + str);
            C29737m.m120327c(str);
        } catch (Throwable th2) {
            C29245h.m117475c("logRes has an error : ", th2);
        }
    }

    private void toggleDataCollect(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String str2 = (String) jSONObject.get(METHOD);
            JSONObject jSONObject2 = jSONObject.getJSONObject(PARAMS);
            if (jSONObject2 != null) {
                if (str2.equals("setBusinessLine")) {
                    NBSAppAgent.setBusinessLine((String) jSONObject2.get("key"), (String) jSONObject2.get("value"));
                    return;
                }
                if (str2.equals("reportError")) {
                    NBSAppAgent.reportErrorWeb((String) jSONObject2.get("message"), m118544a(jSONObject2.getJSONObject("metaData")), jSONObject2.getString("exception"), 2);
                } else if (str2.equals("onEvent")) {
                    NBSAppAgent.onEvent((String) jSONObject2.get("eventID"), (String) jSONObject2.get("eventTag"), m118544a(jSONObject2.getJSONObject("eventProperties")));
                } else if (str2.equals("reportEvent")) {
                    NBSAppAgent.reportEvent((String) jSONObject2.get("name"), m118544a(jSONObject2.getJSONObject(C37737b.f139187u)));
                }
            }
        } catch (Throwable th2) {
            C29245h.m117475c("toggleDataCollect has an error : ", th2);
        }
    }

    /* renamed from: a */
    public static Map<String, Object> m118544a(JSONObject jSONObject) {
        return JsonToHashMap(jSONObject);
    }

    @JavascriptInterface
    public static void logJsError(String str, String str2, String str3, String str4, int i11, int i12, String str5, String str6, int i13, int i14, String str7, long j11, int i15) {
        C29737m.m120322a(str, str2, str3, str4, i11, i12, str5, str6, i13, i14, str7, j11, i15);
    }

    @JavascriptInterface
    public static void postMessage(String str) {
        try {
            C29737m.m120331g(str);
        } catch (Throwable th2) {
            C29245h.m117475c("postMessage has an error : ", th2);
        }
    }

    @JavascriptInterface
    public int its() {
        if (HarvestConfiguration.getDefaultHarvestConfiguration() != null) {
            return HarvestConfiguration.getDefaultHarvestConfiguration().getSlowDomThreshold();
        }
        return 2100;
    }

    @JavascriptInterface
    public void parseArguments(String str) {
        try {
            toggleDataCollect(str);
        } catch (Throwable th2) {
            C29245h.m117475c("parseArguments has an error : ", th2);
        }
    }

    @JavascriptInterface
    public int sfp() {
        if (HarvestConfiguration.getDefaultHarvestConfiguration() != null) {
            return HarvestConfiguration.getDefaultHarvestConfiguration().getSlowFirstPaintThreshold();
        }
        return 1400;
    }

    @JavascriptInterface
    public int sfs() {
        if (HarvestConfiguration.getDefaultHarvestConfiguration() != null) {
            return HarvestConfiguration.getDefaultHarvestConfiguration().getSlowFirstScreenThreshold();
        }
        return HarvestConfiguration.S_FIRSTSCREEN_THR;
    }

    @JavascriptInterface
    public int spt() {
        if (HarvestConfiguration.getDefaultHarvestConfiguration() != null) {
            return HarvestConfiguration.getDefaultHarvestConfiguration().getSlowPageThreshold();
        }
        return 7000;
    }

    @JavascriptInterface
    public void onEvent(String str, String str2, String str3) {
        Map map;
        if (Harvest.isWebView_enabled()) {
            try {
                map = (Map) new Gson().fromJson(str3, (Class) new HashMap().getClass());
            } catch (Throwable unused) {
                map = null;
            }
            NBSAppAgent.onEvent(str, str2, map);
        }
    }

    @JavascriptInterface
    public void logDebug(String str) {
    }
}
