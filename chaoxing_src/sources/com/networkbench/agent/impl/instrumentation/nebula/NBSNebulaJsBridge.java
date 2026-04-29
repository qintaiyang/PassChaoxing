package com.networkbench.agent.impl.instrumentation.nebula;

import android.webkit.JavascriptInterface;
import com.networkbench.agent.impl.harvest.HarvestConfiguration;
import com.networkbench.agent.impl.instrumentation.NBSJavaScriptBridge;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.webview.C29737m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSNebulaJsBridge {
    private static InterfaceC29242e log = C29243f.m117462a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class NBSWebViewResult {
        public String resultData;
        public String resultType;
    }

    @JavascriptInterface
    @com.uc.webview.export.JavascriptInterface
    public static void logJsResult(String str) {
        NBSJavaScriptBridge.NBSWebViewResult nBSWebViewResult = new NBSJavaScriptBridge.NBSWebViewResult();
        nBSWebViewResult.resultType = "pageInfo";
        nBSWebViewResult.resultData = str;
        C29680ae.m119551a(nBSWebViewResult);
    }

    @JavascriptInterface
    @com.uc.webview.export.JavascriptInterface
    public static void logRes(String str) {
        log.mo117454a("NBSJavascriptBrige logRes:" + str);
        C29737m.m120327c(str);
    }

    @JavascriptInterface
    @com.uc.webview.export.JavascriptInterface
    public static void postMessage(String str) {
        NBSJavaScriptBridge.NBSWebViewResult nBSWebViewResult = new NBSJavaScriptBridge.NBSWebViewResult();
        nBSWebViewResult.resultType = "browserData";
        nBSWebViewResult.resultData = str;
        C29680ae.m119551a(nBSWebViewResult);
    }

    @JavascriptInterface
    @com.uc.webview.export.JavascriptInterface
    public static void logJsError(String str, String str2, String str3, String str4, int i11, int i12, String str5, String str6, int i13, int i14, String str7, long j11, int i15) {
        C29737m.m120322a(str, str2, str3, str4, i11, i12, str5, str6, i13, i14, str7, j11, i15);
    }

    @JavascriptInterface
    @com.uc.webview.export.JavascriptInterface
    public int its() {
        if (HarvestConfiguration.getDefaultHarvestConfiguration() != null) {
            return HarvestConfiguration.getDefaultHarvestConfiguration().getSlowDomThreshold();
        }
        return 2100;
    }

    @JavascriptInterface
    @com.uc.webview.export.JavascriptInterface
    public int sfp() {
        if (HarvestConfiguration.getDefaultHarvestConfiguration() != null) {
            return HarvestConfiguration.getDefaultHarvestConfiguration().getSlowFirstPaintThreshold();
        }
        return 1400;
    }

    @JavascriptInterface
    @com.uc.webview.export.JavascriptInterface
    public int sfs() {
        if (HarvestConfiguration.getDefaultHarvestConfiguration() != null) {
            return HarvestConfiguration.getDefaultHarvestConfiguration().getSlowFirstScreenThreshold();
        }
        return HarvestConfiguration.S_FIRSTSCREEN_THR;
    }

    @JavascriptInterface
    @com.uc.webview.export.JavascriptInterface
    public int spt() {
        if (HarvestConfiguration.getDefaultHarvestConfiguration() != null) {
            return HarvestConfiguration.getDefaultHarvestConfiguration().getSlowPageThreshold();
        }
        return 7000;
    }

    @JavascriptInterface
    @com.uc.webview.export.JavascriptInterface
    public void logDebug(String str) {
    }
}
