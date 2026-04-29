package com.networkbench.agent.impl.instrumentation;

import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.webview.C29730f;
import com.tencent.smtt.sdk.WebChromeClient;
import com.tencent.smtt.sdk.WebView;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSWebLoadInstrumentX5 {
    public static void loadDataWithBaseURL(Object obj, String str, String str2, String str3, String str4, String str5) {
        if (obj instanceof WebView) {
            C29705p.f112214B.mo117454a("webViewProxy instanceof WebView");
            loadDataWithBaseURL((WebView) obj, str, str2, str3, str4, str5);
        }
    }

    private static void loadUrl(WebView webView, String str) {
        configNBSWebChromeClient(webView);
        webView.loadUrl(str);
    }

    private static void configNBSWebChromeClient(WebView webView) {
        if (C29705p.m119822v().m119975w()) {
            try {
                if (Harvest.isHttp_network_enabled() && Harvest.isWebView_enabled()) {
                    WebChromeClient webChromeClient = webView.getWebChromeClient();
                    if (webChromeClient instanceof C29730f) {
                        C29705p.f112214B.mo117454a(" nbs webchromeclientX5 already existed  ");
                    } else {
                        webView.setWebChromeClient(new C29730f(webChromeClient));
                        C29705p.f112214B.mo117454a("set nbs webchromeclientX5 success");
                    }
                    NBSWebChromeX5Client.addWebViewBridge(webView);
                }
            } catch (Throwable th2) {
                C29705p.f112214B.mo117455a("set nbs webchromeclientX5 failed:", th2);
            }
        }
    }

    private static void loadUrl(WebView webView, String str, Map<String, String> map) {
        configNBSWebChromeClient(webView);
        webView.loadUrl(str, map);
    }

    private static void loadDataWithBaseURL(WebView webView, String str, String str2, String str3, String str4, String str5) {
        configNBSWebChromeClient(webView);
        webView.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    public static void loadUrl(Object obj, String str) {
        if (obj instanceof WebView) {
            C29705p.f112214B.mo117454a("webViewProxy instanceof x5WebView");
            loadUrl((WebView) obj, str);
        }
    }

    public static void loadUrl(Object obj, String str, Map<String, String> map) {
        if (obj instanceof WebView) {
            C29705p.f112214B.mo117454a("webViewProxy instanceof WebView");
            loadUrl((WebView) obj, str, map);
        }
    }
}
