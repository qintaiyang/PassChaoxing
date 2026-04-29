package com.networkbench.agent.impl.instrumentation;

import android.annotation.TargetApi;
import androidx.annotation.RequiresApi;
import com.networkbench.C29104R;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.webview.C29734j;
import com.networkbench.agent.impl.webview.JsPageUtil;
import com.tencent.smtt.sdk.ValueCallback;
import com.tencent.smtt.sdk.WebView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSWebChromeX5Client {

    /* renamed from: a */
    protected static InterfaceC29242e f111241a = C29243f.m117462a();
    private static int injectMax = 0;
    public static int progressControl = 15;

    @RequiresApi(api = 19)
    private static void evaluateJs(WebView webView, String str) {
        try {
            webView.evaluateJavascript("javascript:(function() {var parent = document.getElementsByTagName('head').item(0);var script = document.createElement('script');script.type = 'text/javascript';script.innerHTML = " + str + ";if(!parent) return;parent.appendChild(script)})()", new ValueCallback<String>() { // from class: com.networkbench.agent.impl.instrumentation.NBSWebChromeX5Client.2
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onReceiveValue(String str2) {
                }
            });
        } catch (Throwable th2) {
            C29245h.m117476d("evaluateJs error:" + th2.getMessage());
        }
    }

    private static void evaluateSessionJs(WebView webView) {
        try {
            webView.evaluateJavascript("javascript:(function() {var parent = document.getElementsByTagName('head').item(0);var script = document.createElement('script');script.type = 'text/javascript';script.innerHTML = " + C29734j.m120309g(getUUIDFromWebView(webView)) + "if(!parent) return;parent.appendChild(script)})()", new ValueCallback<String>() { // from class: com.networkbench.agent.impl.instrumentation.NBSWebChromeX5Client.3
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onReceiveValue(String str) {
                }
            });
        } catch (Throwable th2) {
            C29245h.m117476d("evaluateJs error:" + th2.getMessage());
        }
    }

    private static String getUUIDFromWebView(WebView webView) {
        return webView.getTag(C29104R.string.webview_uuid_tag) == null ? "" : webView.getTag(C29104R.string.webview_uuid_tag).toString();
    }

    public static void initJSMonitorX5(WebView webView, int i11) {
        if (i11 < progressControl) {
            return;
        }
        try {
            if (C29705p.m119822v().m119881af() && Harvest.isHttp_network_enabled()) {
                C29245h.m117485l("webview  initJSMonitor gather  begin !!");
                if (webView.getSettings().getJavaScriptEnabled()) {
                    C29245h.m117476d("javascript has enable!");
                } else {
                    webView.getSettings().setJavaScriptEnabled(true);
                }
                if (injectMax < 1) {
                    evaluateSessionJs(webView);
                    evaluateJs(webView, JsPageUtil.jsWithResourceTiming);
                    injectScriptFile(webView);
                    injectMax++;
                }
                if (i11 >= 100) {
                    injectMax = 0;
                }
            }
        } catch (Throwable unused) {
        }
    }

    @TargetApi(19)
    private static void injectScriptFile(WebView webView) {
        try {
            C29245h.m117476d("injectScriptFile begin");
            webView.evaluateJavascript("javascript:(function() {var parent = document.getElementsByTagName('head').item(0);var script = document.createElement('script');script.type = 'text/javascript';script.innerHTML = " + JsPageUtil.JsInjectHeight + getUserIdString() + ";if(!parent) return;parent.appendChild(script)})()", new ValueCallback<String>() { // from class: com.networkbench.agent.impl.instrumentation.NBSWebChromeX5Client.1
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onReceiveValue(String str) {
                }
            });
        } catch (Throwable th2) {
            C29245h.m117476d(th2.getMessage());
        }
    }

    public static void addWebViewBridge(WebView webView) {
        if (!C29705p.m119822v().m119881af() || !Harvest.isHttp_network_enabled()) {
            return;
        }
        webView.addJavascriptInterface(new NBSJavaScriptBridge(), ConfigurationName.NBS_JS_BRIDGE_NAME);
        webView.addJavascriptInterface(new NBSJSBridgeDom(), "nbsDOMChanged");
    }

    public static String getUserIdString() {
        try {
            return String.format("window.localStorage.setItem('TY_USER_ID', '%s');", C29705p.m119822v().m119974u());
        } catch (Exception unused) {
            return "";
        }
    }
}
