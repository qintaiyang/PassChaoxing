package com.networkbench.agent.impl.instrumentation;

import android.text.TextUtils;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.webview.C29729e;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSWebLoadInstrument {

    /* renamed from: a */
    protected static InterfaceC29242e f111242a = C29243f.m117462a();
    public static int WEBVIEW_TAG = 201609280;

    public static void loadDataWithBaseURL(View view, String str, String str2, String str3, String str4, String str5) {
        if (view instanceof WebView) {
            C29705p.f112214B.mo117454a("webViewProxy instanceof WebView");
            loadDataWithBaseURL((WebView) view, str, str2, str3, str4, str5);
            return;
        }
        if (isX5WebView(view)) {
            NBSWebLoadInstrumentX5.loadDataWithBaseURL(view, str, str2, str3, str4, str5);
            return;
        }
        C29705p.f112214B.mo117454a("webViewProxy not instanceof WebView or x5webview");
        try {
            Method methodFindMethod = findMethod(view, "loadDataWithBaseURL", String.class, String.class, String.class, String.class, String.class);
            if (methodFindMethod != null) {
                methodFindMethod.setAccessible(true);
                methodFindMethod.invoke(view, str, str2, str3, str4, str5);
            }
        } catch (Throwable th2) {
            C29705p.f112214B.mo117455a("webViewProxy loadUrl map error", th2);
        }
    }

    public static void loadUrl(WebView webView, String str) {
        if (C29705p.m119822v().m119975w()) {
            try {
                if (Harvest.isHttp_network_enabled() && Harvest.isWebView_enabled()) {
                    WebChromeClient defaultWebChromeClient = NBSWebChromeClient.getDefaultWebChromeClient(webView);
                    if (defaultWebChromeClient instanceof C29729e) {
                        C29705p.f112214B.mo117454a(" nbs webchromeclient already existed  ");
                    } else {
                        webView.setWebChromeClient(new C29729e(defaultWebChromeClient));
                        C29705p.f112214B.mo117454a("set nbs webchromeclient success");
                    }
                }
            } catch (Throwable th2) {
                C29705p.f112214B.mo117455a("set nbs webchromeclient failed:", th2);
            }
        }
        webView.loadUrl(str);
    }

    private static boolean isX5WebView(Object obj) {
        try {
            if (!(obj instanceof com.tencent.smtt.sdk.WebView)) {
                return false;
            }
            C29705p.f112214B.mo117454a("webViewProxy instanceof x5 webview");
            return true;
        } catch (Throwable th2) {
            C29705p.f112214B.mo117454a("isX5Webview:" + th2.getMessage());
            return false;
        }
    }

    public static void setWebViewClient(WebView webView, WebViewClient webViewClient) {
        try {
            if (Harvest.isHttp_network_enabled() && Harvest.isWebView_enabled()) {
                webView.getSettings().setJavaScriptEnabled(true);
                webView.addJavascriptInterface(new NBSJavaScriptBridge(), ConfigurationName.NBS_JS_BRIDGE_NAME);
                webView.addJavascriptInterface(new NBSJSBridgeDom(), "nbsDOMChanged");
                int i11 = WEBVIEW_TAG;
                webView.setTag(i11, Integer.valueOf(i11));
                C29705p.f112214B.mo117454a("add nbsJsBridge  nbsDOMChanged  success");
            }
            if (Harvest.isHttp_network_enabled() && C29705p.m119822v().m119887al() && Harvest.isWebView_enabled() && C29705p.m119822v().m119963p()) {
                String userAgentString = webView.getSettings().getUserAgentString();
                if (!TextUtils.isEmpty(userAgentString) && !userAgentString.contains(C29705p.f112233v)) {
                    webView.getSettings().setUserAgentString(userAgentString + " " + C29705p.f112233v + "/" + crocessHeaderStr());
                }
            }
        } catch (Throwable th2) {
            C29705p.f112214B.mo117455a("set user agent failed:", th2);
        }
        webView.setWebViewClient(webViewClient);
    }

    private static String crocessHeaderStr() {
        if (C29705p.m119822v().m119887al()) {
            String strM119816a = C29705p.m119816a(C29705p.m119822v().m119890ao(), C29705p.m119817as());
            if (!TextUtils.isEmpty(strM119816a)) {
                return strM119816a;
            }
            return "";
        }
        return "";
    }

    private static Method findMethod(Object obj, String str, Class<?>... clsArr) throws NoSuchMethodException, SecurityException {
        Method declaredMethod = null;
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                declaredMethod = superclass.getDeclaredMethod(str, clsArr);
            } catch (NoSuchMethodException e11) {
                C29705p.f112214B.mo117454a("NoSuchMethodException:" + e11.getMessage());
            }
            if (declaredMethod != null) {
                return declaredMethod;
            }
        }
        return null;
    }

    public static void loadUrl(WebView webView, String str, Map<String, String> map) {
        if (C29705p.m119822v().m119975w()) {
            try {
                if (Harvest.isHttp_network_enabled() && Harvest.isWebView_enabled()) {
                    WebChromeClient defaultWebChromeClient = NBSWebChromeClient.getDefaultWebChromeClient(webView);
                    if (defaultWebChromeClient instanceof C29729e) {
                        C29705p.f112214B.mo117454a(" nbs webchromeclient already existed  ");
                    } else {
                        webView.setWebChromeClient(new C29729e(defaultWebChromeClient));
                        C29705p.f112214B.mo117454a("set nbs webchromeclient success");
                    }
                }
            } catch (Throwable th2) {
                C29705p.f112214B.mo117455a("set nbs webchromeclient failed:", th2);
            }
        }
        webView.loadUrl(str, map);
    }

    public static void loadDataWithBaseURL(WebView webView, String str, String str2, String str3, String str4, String str5) {
        if (C29705p.m119822v().m119975w()) {
            try {
                if (Harvest.isHttp_network_enabled() && Harvest.isWebView_enabled()) {
                    WebChromeClient defaultWebChromeClient = NBSWebChromeClient.getDefaultWebChromeClient(webView);
                    if (defaultWebChromeClient instanceof C29729e) {
                        C29705p.f112214B.mo117454a(" nbs webchromeclient already existed  ");
                    } else {
                        webView.setWebChromeClient(new C29729e(defaultWebChromeClient));
                        C29705p.f112214B.mo117454a("set nbs webchromeclient success");
                    }
                }
            } catch (Throwable th2) {
                C29705p.f112214B.mo117455a("set nbs webchromeclient failed:", th2);
            }
        }
        webView.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    public static void loadUrl(View view, String str) {
        if (view instanceof WebView) {
            C29705p.f112214B.mo117454a("webViewProxy instanceof WebView");
            loadUrl((WebView) view, str);
            return;
        }
        if (isX5WebView(view)) {
            NBSWebLoadInstrumentX5.loadUrl(view, str);
            return;
        }
        C29705p.f112214B.mo117454a("webViewProxy not instanceof WebView or x5webview");
        try {
            Method methodFindMethod = findMethod(view, "loadUrl", String.class);
            if (methodFindMethod != null) {
                methodFindMethod.setAccessible(true);
                methodFindMethod.invoke(view, str);
            }
        } catch (Throwable th2) {
            C29705p.f112214B.mo117455a("webViewProxy loadUrl error", th2);
        }
    }

    public static void loadUrl(View view, String str, Map<String, String> map) {
        if (view instanceof WebView) {
            C29705p.f112214B.mo117454a("webViewProxy instanceof WebView");
            loadUrl((WebView) view, str, map);
            return;
        }
        if (isX5WebView(view)) {
            NBSWebLoadInstrumentX5.loadUrl(view, str, map);
            return;
        }
        C29705p.f112214B.mo117454a("webViewProxy not instanceof WebView or x5webview");
        try {
            Method methodFindMethod = findMethod(view, "loadUrl", String.class, Map.class);
            if (methodFindMethod != null) {
                methodFindMethod.setAccessible(true);
                methodFindMethod.invoke(view, str, map);
            }
        } catch (Throwable th2) {
            C29705p.f112214B.mo117455a("webViewProxy loadUrl map error", th2);
        }
    }
}
