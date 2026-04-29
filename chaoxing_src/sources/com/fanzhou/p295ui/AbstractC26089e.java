package com.fanzhou.p295ui;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.ui.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC26089e {
    public abstract boolean onOverridUrlLoading(WebView webView, String url);

    public abstract void onPageFinished(WebView view, String url);

    public abstract void onPageStarted(WebView view, String url, Bitmap favicon);

    public abstract void onReceivedError(WebView view, int errorCode, String description, String failingUrl);

    public abstract void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error);

    public void onGoBackOrForward(int step) {
    }

    public void onReceivedTitle(WebView view, String title) {
    }

    public void onUpdateVisitedHistory(WebView view, String url, boolean isReload) {
    }
}
