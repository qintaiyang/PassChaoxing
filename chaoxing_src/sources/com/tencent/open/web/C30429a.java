package com.tencent.open.web;

import android.webkit.WebSettings;
import android.webkit.WebView;
import com.tencent.open.log.SLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.web.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30429a {
    /* renamed from: a */
    public static void m123328a(WebView webView) {
        if (webView == null) {
            return;
        }
        m123330b(webView);
        WebSettings settings = webView.getSettings();
        if (settings != null) {
            m123327a(settings);
            m123329b(settings);
        }
    }

    /* renamed from: b */
    private static void m123330b(WebView webView) {
        webView.removeJavascriptInterface("searchBoxJavaBridge_");
        webView.removeJavascriptInterface("accessibility");
        webView.removeJavascriptInterface("accessibilityTraversal");
    }

    /* renamed from: b */
    private static void m123329b(WebSettings webSettings) {
        webSettings.setJavaScriptEnabled(true);
    }

    /* renamed from: a */
    private static void m123327a(WebSettings webSettings) {
        try {
            webSettings.setSavePassword(false);
            webSettings.setAllowFileAccess(false);
            webSettings.setAllowFileAccessFromFileURLs(false);
            webSettings.setAllowUniversalAccessFromFileURLs(false);
        } catch (Exception e11) {
            SLog.m123117e("WebViewUtils", "Exception", e11);
        }
    }
}
