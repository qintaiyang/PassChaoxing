package com.networkbench.agent.impl.webview.p431a;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.ValueCallback;
import androidx.annotation.RequiresApi;
import com.alipay.mobile.nebula.webview.APFileChooserParams;
import com.alipay.mobile.nebula.webview.APJsPromptResult;
import com.alipay.mobile.nebula.webview.APJsResult;
import com.alipay.mobile.nebula.webview.APWebChromeClient;
import com.alipay.mobile.nebula.webview.APWebView;
import com.alipay.mobile.nebulacore.web.H5WebChromeClient;
import com.networkbench.C29104R;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.webview.C29734j;
import com.networkbench.agent.impl.webview.JsPageUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.webview.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29717a extends H5WebChromeClient {

    /* renamed from: a */
    public static int f112377a = 15;

    /* renamed from: c */
    private static int f112378c;

    /* renamed from: b */
    private APWebChromeClient f112379b;

    /* renamed from: a */
    public static void m120120a(APWebView aPWebView, int i11) {
        if (i11 < f112377a) {
            return;
        }
        try {
            if (C29705p.m119822v().m119881af() && Harvest.isHttp_network_enabled()) {
                C29245h.m117485l("webview  initJSMonitor gather  begin NBSH5WebChromeClient!!");
                if (aPWebView.getSettings().getJavaScriptEnabled()) {
                    C29245h.m117476d("javascript has enable!");
                } else {
                    aPWebView.getSettings().setJavaScriptEnabled(true);
                }
                if (f112378c < 10) {
                    m120119a(aPWebView);
                    m120121a(aPWebView, JsPageUtil.jsWithResourceTiming);
                    m120122b(aPWebView);
                    f112378c++;
                }
                if (i11 >= 100) {
                    f112378c = 0;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void openFileChooser(ValueCallback valueCallback, boolean z11) {
        this.f112379b.openFileChooser(valueCallback, z11);
    }

    @TargetApi(19)
    /* renamed from: b */
    private static void m120122b(APWebView aPWebView) {
        try {
            C29245h.m117476d("injectScriptFile begin");
            if (TextUtils.isEmpty(C29705p.m119822v().m119974u())) {
                aPWebView.evaluateJavascript("javascript:(function() {var parent = document.getElementsByTagName('head').item(0);var script = document.createElement('script');script.type = 'text/javascript';script.innerHTML = " + JsPageUtil.JsInjectHeight + ";if(!parent) return;parent.appendChild(script)})()", new ValueCallback<String>() { // from class: com.networkbench.agent.impl.webview.a.a.3
                    @Override // android.webkit.ValueCallback
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onReceiveValue(String str) {
                    }
                });
                return;
            }
            aPWebView.evaluateJavascript("javascript:(function() {var parent = document.getElementsByTagName('head').item(0);var script = document.createElement('script');script.type = 'text/javascript';script.innerHTML = " + JsPageUtil.JsInjectHeight + m120118a() + ";if(!parent) return;parent.appendChild(script)})()", new ValueCallback<String>() { // from class: com.networkbench.agent.impl.webview.a.a.4
                @Override // android.webkit.ValueCallback
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onReceiveValue(String str) {
                }
            });
        } catch (Throwable th2) {
            C29245h.m117476d(th2.getMessage());
        }
    }

    public Bitmap getDefaultVideoPoster() {
        return this.f112379b.getDefaultVideoPoster();
    }

    public View getVideoLoadingProgressView() {
        return this.f112379b.getVideoLoadingProgressView();
    }

    public void getVisitedHistory(ValueCallback<String[]> valueCallback) {
        this.f112379b.getVisitedHistory(valueCallback);
    }

    public void onCloseWindow(APWebView aPWebView) {
        this.f112379b.onCloseWindow(aPWebView);
    }

    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        return this.f112379b.onConsoleMessage(consoleMessage);
    }

    public boolean onCreateWindow(APWebView aPWebView, boolean z11, boolean z12, Message message) {
        return this.f112379b.onCreateWindow(aPWebView, z11, z12, message);
    }

    public void onGeolocationPermissionsHidePrompt() {
        this.f112379b.onGeolocationPermissionsHidePrompt();
    }

    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        this.f112379b.onGeolocationPermissionsShowPrompt(str, callback);
    }

    public void onHideCustomView() {
        this.f112379b.onHideCustomView();
    }

    public boolean onJsAlert(APWebView aPWebView, String str, String str2, APJsResult aPJsResult) {
        return this.f112379b.onJsAlert(aPWebView, str, str2, aPJsResult);
    }

    public boolean onJsBeforeUnload(APWebView aPWebView, String str, String str2, APJsResult aPJsResult) {
        return this.f112379b.onJsBeforeUnload(aPWebView, str, str2, aPJsResult);
    }

    public boolean onJsConfirm(APWebView aPWebView, String str, String str2, APJsResult aPJsResult) {
        return this.f112379b.onJsConfirm(aPWebView, str, str2, aPJsResult);
    }

    public boolean onJsPrompt(APWebView aPWebView, String str, String str2, String str3, APJsPromptResult aPJsPromptResult) {
        return this.f112379b.onJsPrompt(aPWebView, str, str2, str3, aPJsPromptResult);
    }

    public void onReceivedIcon(APWebView aPWebView, Bitmap bitmap) {
        this.f112379b.onReceivedIcon(aPWebView, bitmap);
    }

    public void onReceivedTitle(APWebView aPWebView, String str) {
        this.f112379b.onReceivedTitle(aPWebView, str);
    }

    public void onReceivedTouchIconUrl(APWebView aPWebView, String str, boolean z11) {
        this.f112379b.onReceivedTouchIconUrl(aPWebView, str, z11);
    }

    public void onRelease() {
        H5WebChromeClient h5WebChromeClient = this.f112379b;
        if (h5WebChromeClient instanceof H5WebChromeClient) {
            h5WebChromeClient.onRelease();
        }
    }

    public void onRequestFocus(APWebView aPWebView) {
        this.f112379b.onRequestFocus(aPWebView);
    }

    public void onShowCustomView(View view, APWebChromeClient.CustomViewCallback customViewCallback) {
        this.f112379b.onShowCustomView(view, customViewCallback);
    }

    public void openFileChooser(ValueCallback valueCallback, boolean z11, APFileChooserParams aPFileChooserParams) {
        this.f112379b.openFileChooser(valueCallback, z11, aPFileChooserParams);
    }

    public C29717a(APWebChromeClient aPWebChromeClient) {
        this.f112379b = aPWebChromeClient;
    }

    /* renamed from: c */
    private static String m120123c(APWebView aPWebView) {
        if (aPWebView.getView().getTag(C29104R.string.webview_uuid_tag) == null) {
            return "";
        }
        return aPWebView.getView().getTag(C29104R.string.webview_uuid_tag).toString();
    }

    public void onProgressChanged(APWebView aPWebView, int i11) {
        m120120a(aPWebView, i11);
        this.f112379b.onProgressChanged(aPWebView, i11);
        C29705p.f112214B.mo117454a("MyWebChromeClient onProgressChanged new Progress:" + i11);
    }

    /* renamed from: a */
    private static void m120119a(APWebView aPWebView) {
        try {
            aPWebView.evaluateJavascript("javascript:(function() {var parent = document.getElementsByTagName('head').item(0);var script = document.createElement('script');script.type = 'text/javascript';script.innerHTML = " + C29734j.m120309g(m120123c(aPWebView)) + "if(!parent) return;parent.appendChild(script)})()", new ValueCallback<String>() { // from class: com.networkbench.agent.impl.webview.a.a.1
                @Override // android.webkit.ValueCallback
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onReceiveValue(String str) {
                }
            });
        } catch (Throwable th2) {
            C29245h.m117476d("evaluateJs error:" + th2.getMessage());
            th2.printStackTrace();
        }
    }

    @RequiresApi(api = 19)
    /* renamed from: a */
    private static void m120121a(APWebView aPWebView, String str) {
        try {
            aPWebView.evaluateJavascript("javascript:(function() {var parent = document.getElementsByTagName('head').item(0);var script = document.createElement('script');script.type = 'text/javascript';script.innerHTML = " + str + ";if(!parent) return;parent.appendChild(script)})()", new ValueCallback<String>() { // from class: com.networkbench.agent.impl.webview.a.a.2
                @Override // android.webkit.ValueCallback
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onReceiveValue(String str2) {
                }
            });
        } catch (Throwable th2) {
            C29245h.m117476d("evaluateJs error:" + th2.getMessage());
        }
    }

    /* renamed from: a */
    public static String m120118a() {
        try {
            return String.format("window.localStorage.setItem('TY_USER_ID', '%s');", C29705p.m119822v().m119974u());
        } catch (Exception unused) {
            return "";
        }
    }
}
