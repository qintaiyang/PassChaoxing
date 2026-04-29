package com.networkbench.agent.impl.instrumentation.nebula;

import android.annotation.TargetApi;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import androidx.annotation.RequiresApi;
import com.networkbench.C29104R;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.webview.C29734j;
import com.networkbench.agent.impl.webview.JsPageUtil;
import com.uc.webview.export.WebView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSNebulaWebChromeClient {
    private static int injectMax = 0;
    public static int progressControl = 15;

    /* renamed from: a */
    private static void m118578a(WebView webView) {
        try {
            webView.evaluateJavascript("javascript:(function() {var parent = document.getElementsByTagName('head').item(0);var script = document.createElement('script');script.type = 'text/javascript';script.innerHTML = " + C29734j.m120309g(m118581c(webView)) + "if(!parent) return;parent.appendChild(script)})()", new ValueCallback<String>() { // from class: com.networkbench.agent.impl.instrumentation.nebula.NBSNebulaWebChromeClient.1
                @Override // android.webkit.ValueCallback
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onReceiveValue(String str) {
                }
            });
        } catch (Throwable th2) {
            C29245h.m117476d("evaluateJs error:" + th2.getMessage());
        }
    }

    @TargetApi(19)
    /* renamed from: b */
    private static void m118580b(WebView webView) {
        try {
            C29245h.m117476d("injectScriptFile begin");
            if (TextUtils.isEmpty(C29705p.m119822v().m119974u())) {
                webView.evaluateJavascript("javascript:(function() {var parent = document.getElementsByTagName('head').item(0);var script = document.createElement('script');script.type = 'text/javascript';script.innerHTML = " + JsPageUtil.JsInjectHeight + ";if(!parent) return;parent.appendChild(script)})()", new ValueCallback<String>() { // from class: com.networkbench.agent.impl.instrumentation.nebula.NBSNebulaWebChromeClient.2
                    @Override // android.webkit.ValueCallback
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onReceiveValue(String str) {
                    }
                });
                return;
            }
            webView.evaluateJavascript("javascript:(function() {var parent = document.getElementsByTagName('head').item(0);var script = document.createElement('script');script.type = 'text/javascript';script.innerHTML = " + JsPageUtil.JsInjectHeight + getUserIdString() + ";if(!parent) return;parent.appendChild(script)})()", new ValueCallback<String>() { // from class: com.networkbench.agent.impl.instrumentation.nebula.NBSNebulaWebChromeClient.3
                @Override // android.webkit.ValueCallback
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onReceiveValue(String str) {
                }
            });
        } catch (Throwable th2) {
            C29245h.m117476d(th2.getMessage());
        }
    }

    /* renamed from: c */
    private static String m118581c(WebView webView) {
        return webView.getTag(C29104R.string.webview_uuid_tag) == null ? "" : webView.getTag(C29104R.string.webview_uuid_tag).toString();
    }

    public static void initJSMonitor(WebView webView, int i11) {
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
                    m118578a(webView);
                    m118579a(webView, JsPageUtil.jsWithResourceTiming);
                    m118580b(webView);
                    injectMax++;
                }
                if (i11 >= 100) {
                    injectMax = 0;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static String getUserIdString() {
        try {
            return String.format("window.localStorage.setItem('TY_USER_ID', '%s');", C29705p.m119822v().m119974u());
        } catch (Exception unused) {
            return "";
        }
    }

    @RequiresApi(api = 19)
    /* renamed from: a */
    private static void m118579a(WebView webView, String str) {
        try {
            webView.evaluateJavascript("javascript:(function() {var parent = document.getElementsByTagName('head').item(0);var script = document.createElement('script');script.type = 'text/javascript';script.innerHTML = " + str + ";if(!parent) return;parent.appendChild(script)})()", new ValueCallback<String>() { // from class: com.networkbench.agent.impl.instrumentation.nebula.NBSNebulaWebChromeClient.4
                @Override // android.webkit.ValueCallback
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onReceiveValue(String str2) {
                }
            });
        } catch (Throwable th2) {
            C29245h.m117476d("evaluateJs error:" + th2.getMessage());
        }
    }
}
