package com.networkbench.agent.impl.instrumentation;

import android.annotation.TargetApi;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.networkbench.C29104R;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29693d;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.webview.C29734j;
import com.networkbench.agent.impl.webview.JsPageUtil;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSWebChromeClient {

    /* renamed from: a */
    protected static InterfaceC29242e f111240a = C29243f.m117462a();
    private static int injectMax = 0;
    public static int progressControl = 15;

    @RequiresApi(api = 19)
    private static void evaluateJs(WebView webView, String str) {
        try {
            webView.evaluateJavascript("javascript:(function() {var parent = document.getElementsByTagName('head').item(0);var script = document.createElement('script');script.type = 'text/javascript';script.innerHTML = " + str + ";if(!parent) return;parent.appendChild(script)})()", new ValueCallback<String>() { // from class: com.networkbench.agent.impl.instrumentation.NBSWebChromeClient.3
                @Override // android.webkit.ValueCallback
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
            webView.evaluateJavascript("javascript:(function() {var parent = document.getElementsByTagName('head').item(0);var script = document.createElement('script');script.type = 'text/javascript';script.innerHTML = " + C29734j.m120309g(getUUIDFromWebView(webView)) + "if(!parent) return;parent.appendChild(script)})()", new ValueCallback<String>() { // from class: com.networkbench.agent.impl.instrumentation.NBSWebChromeClient.4
                @Override // android.webkit.ValueCallback
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onReceiveValue(String str) {
                }
            });
        } catch (Throwable th2) {
            C29245h.m117476d("evaluateJs error:" + th2.getMessage());
        }
    }

    public static WebChromeClient getDefaultWebChromeClient(WebView webView) {
        return Build.VERSION.SDK_INT >= 26 ? webView.getWebChromeClient() : getWebChromeClientReflect(webView);
    }

    private static String getUUIDFromWebView(WebView webView) {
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
                    evaluateSessionJs(webView);
                    injectScriptFile(webView);
                    evaluateJs(webView, JsPageUtil.jsWithResourceTiming);
                    injectMax++;
                }
                if (i11 >= 100) {
                    C29245h.m117476d("initJSMonitor newProgress == 100 , injectMax reset  0 , ");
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
            if (TextUtils.isEmpty(C29705p.m119822v().m119974u())) {
                webView.evaluateJavascript("javascript:(function() {var parent = document.getElementsByTagName('head').item(0);var script = document.createElement('script');script.type = 'text/javascript';script.innerHTML = " + JsPageUtil.JsInjectHeight + ";if(!parent) return;parent.appendChild(script)})()", new ValueCallback<String>() { // from class: com.networkbench.agent.impl.instrumentation.NBSWebChromeClient.1
                    @Override // android.webkit.ValueCallback
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onReceiveValue(String str) {
                    }
                });
                return;
            }
            webView.evaluateJavascript("javascript:(function() {var parent = document.getElementsByTagName('head').item(0);var script = document.createElement('script');script.type = 'text/javascript';script.innerHTML = " + JsPageUtil.JsInjectHeight + getUserIdString() + ";if(!parent) return;parent.appendChild(script)})()", new ValueCallback<String>() { // from class: com.networkbench.agent.impl.instrumentation.NBSWebChromeClient.2
                @Override // android.webkit.ValueCallback
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onReceiveValue(String str) {
                }
            });
        } catch (Throwable th2) {
            C29245h.m117476d(th2.getMessage());
        }
    }

    public static String getUserIdString() {
        try {
            return String.format("window.localStorage.setItem('TY_USER_ID', '%s');", C29705p.m119822v().m119974u());
        } catch (Exception unused) {
            return "";
        }
    }

    public static WebChromeClient getWebChromeClientReflect(WebView webView) {
        Object obj;
        try {
            Field declaredField = WebView.class.getDeclaredField("mProvider");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(webView);
            String name = obj2.getClass().getName();
            f111240a.mo117454a("mProviderRealClass:" + name);
            Field declaredField2 = obj2.getClass().getDeclaredField("mContentsClientAdapter");
            declaredField2.setAccessible(true);
            Object obj3 = declaredField2.get(obj2);
            Field declaredField3 = obj3.getClass().getDeclaredField("mWebChromeClient");
            declaredField3.setAccessible(true);
            obj = declaredField3.get(obj3);
        } catch (C29693d unused) {
            throw new RuntimeException("webchromeclient type is error");
        } catch (Throwable th2) {
            f111240a.mo117455a("getWebChromeClientReflect error:", th2);
        }
        if (obj != null) {
            f111240a.mo117454a("mWebChromeClient class name:" + obj.getClass().getName());
            if (obj instanceof WebChromeClient) {
                return (WebChromeClient) obj;
            }
            f111240a.mo117461e("webchromeclient type is error");
            throw new C29693d("webchromeclient type is error");
        }
        f111240a.mo117454a("mWebChromeClient == null");
        f111240a.mo117460d("getWebChromeClientReflect not find webchromeclient");
        return null;
    }
}
