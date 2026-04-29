package com.networkbench.agent.impl.webview.p431a;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.WebResourceResponse;
import com.alipay.mobile.nebula.appcenter.api.H5ContentProvider;
import com.alipay.mobile.nebula.webview.APHttpAuthHandler;
import com.alipay.mobile.nebula.webview.APSslErrorHandler;
import com.alipay.mobile.nebula.webview.APWebResourceRequest;
import com.alipay.mobile.nebula.webview.APWebView;
import com.alipay.mobile.nebula.webview.APWebViewClient;
import com.alipay.mobile.nebulacore.web.H5WebViewClient;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.webview.C29734j;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.webview.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29718b extends H5WebViewClient {

    /* renamed from: b */
    private APWebViewClient f112380b;

    /* renamed from: c */
    private String f112381c = "";

    public WebResourceResponse shouldInterceptRequest(APWebView aPWebView, APWebResourceRequest aPWebResourceRequest) {
        return this.f112380b.shouldInterceptRequest(aPWebView, aPWebResourceRequest);
    }

    public void doUpdateVisitedHistory(APWebView aPWebView, String str, boolean z11) {
        this.f112380b.doUpdateVisitedHistory(aPWebView, str, z11);
    }

    public String getJSBridge() {
        return this.f112380b.getJSBridge();
    }

    public String getPageUrl() {
        return this.f112380b.getPageUrl();
    }

    public String getRedirectUrl() {
        H5WebViewClient h5WebViewClient = this.f112380b;
        return h5WebViewClient instanceof H5WebViewClient ? h5WebViewClient.getRedirectUrl() : "";
    }

    public Map getRequestMap() {
        return this.f112380b.getRequestMap();
    }

    public String getShareUrl() {
        H5WebViewClient h5WebViewClient = this.f112380b;
        return h5WebViewClient instanceof H5WebViewClient ? h5WebViewClient.getShareUrl() : "";
    }

    public void onFirstVisuallyRender(APWebView aPWebView) {
        this.f112380b.onFirstVisuallyRender(aPWebView);
    }

    public void onFormResubmission(APWebView aPWebView, Message message, Message message2) {
        this.f112380b.onFormResubmission(aPWebView, message, message2);
    }

    public void onLoadResource(APWebView aPWebView, String str) {
        this.f112380b.onLoadResource(aPWebView, str);
    }

    public void onPageFinished(APWebView aPWebView, String str, long j11) {
        this.f112380b.onPageFinished(aPWebView, str, j11);
    }

    public void onPageStarted(APWebView aPWebView, String str, Bitmap bitmap) {
        this.f112380b.onPageStarted(aPWebView, str, bitmap);
        this.f112381c = str;
        C29245h.m117476d("onPageStarted: " + str + ", APWebView class:" + aPWebView.getClass().getName() + ", ss:" + aPWebView);
        if (Harvest.isHttp_network_enabled() && Harvest.isWebView_enabled()) {
            C29245h.m117476d("begin add javascriptBridge");
        }
    }

    public void onReceivedHttpAuthRequest(APWebView aPWebView, APHttpAuthHandler aPHttpAuthHandler, String str, String str2) {
        this.f112380b.onReceivedHttpAuthRequest(aPWebView, aPHttpAuthHandler, str, str2);
    }

    public void onReceivedHttpError(APWebView aPWebView, int i11, String str) {
        this.f112380b.onReceivedHttpError(aPWebView, i11, str);
    }

    public void onReceivedLoginRequest(APWebView aPWebView, String str, String str2, String str3) {
        this.f112380b.onReceivedLoginRequest(aPWebView, str, str2, str3);
    }

    public void onReceivedResponseHeader(Map<String, List<String>> map) {
        this.f112380b.onReceivedResponseHeader(map);
    }

    public void onRelease() {
        H5WebViewClient h5WebViewClient = this.f112380b;
        if (h5WebViewClient instanceof H5WebViewClient) {
            h5WebViewClient.onRelease();
        }
    }

    public void onResourceFinishLoad(APWebView aPWebView, String str, long j11) {
        this.f112380b.onResourceFinishLoad(aPWebView, str, j11);
    }

    public void onResourceResponse(APWebView aPWebView, HashMap<String, String> map) {
        this.f112380b.onResourceResponse(aPWebView, map);
    }

    public void onScaleChanged(APWebView aPWebView, float f11, float f12) {
        this.f112380b.onScaleChanged(aPWebView, f11, f12);
    }

    public void onTooManyRedirects(APWebView aPWebView, Message message, Message message2) {
        this.f112380b.onTooManyRedirects(aPWebView, message, message2);
    }

    public void onUnhandledKeyEvent(APWebView aPWebView, KeyEvent keyEvent) {
        this.f112380b.onUnhandledKeyEvent(aPWebView, keyEvent);
    }

    public void onWebViewEvent(APWebView aPWebView, int i11, Object obj) {
        this.f112380b.onWebViewEvent(aPWebView, i11, obj);
    }

    public void setCheckingUrl(String str) {
        H5WebViewClient h5WebViewClient = this.f112380b;
        if (h5WebViewClient instanceof H5WebViewClient) {
            h5WebViewClient.setCheckingUrl(str);
        }
    }

    public void setWebProvider(H5ContentProvider h5ContentProvider) {
        H5WebViewClient h5WebViewClient = this.f112380b;
        if (h5WebViewClient instanceof H5WebViewClient) {
            h5WebViewClient.setWebProvider(h5ContentProvider);
        }
    }

    @TargetApi(11)
    public WebResourceResponse shouldInterceptRequest(APWebView aPWebView, String str) {
        return this.f112380b.shouldInterceptRequest(aPWebView, str);
    }

    public boolean shouldInterceptResponse(APWebView aPWebView, HashMap<String, String> map) {
        return this.f112380b.shouldInterceptResponse(aPWebView, map);
    }

    public boolean shouldOverrideKeyEvent(APWebView aPWebView, KeyEvent keyEvent) {
        return this.f112380b.shouldOverrideKeyEvent(aPWebView, keyEvent);
    }

    public boolean shouldOverrideUrlLoading(APWebView aPWebView, String str) {
        return this.f112380b.shouldOverrideUrlLoading(aPWebView, str);
    }

    public boolean shouldOverrideUrlLoadingForUC(APWebView aPWebView, String str, int i11) {
        return this.f112380b.shouldOverrideUrlLoadingForUC(aPWebView, str, i11);
    }

    public C29718b(APWebViewClient aPWebViewClient) {
        this.f112380b = aPWebViewClient;
    }

    public void onReceivedError(APWebView aPWebView, int i11, String str, String str2) {
        if (C29705p.m119822v().m119881af() && C29705p.m119822v().m119846X()) {
            try {
                if (Harvest.isHttp_network_enabled() && Harvest.isWebView_enabled()) {
                    C29705p.f112214B.mo117454a("onReceivedError below23 errorcode:" + i11 + ", description:" + str + ", failingUrl:" + str2);
                    C29734j.m120292a(i11, str, str2);
                }
            } catch (Exception unused) {
                C29705p.f112214B.mo117461e("onReceivedError processErrorBelow23 error!");
            }
        }
        this.f112380b.onReceivedError(aPWebView, i11, str, str2);
    }

    public void onReceivedSslError(APWebView aPWebView, APSslErrorHandler aPSslErrorHandler, SslError sslError) {
        if (C29705p.m119822v().m119881af() && C29705p.m119822v().m119846X()) {
            try {
                if (Harvest.isHttp_network_enabled() && Harvest.isWebView_enabled()) {
                    C29705p.f112214B.mo117454a("onReceivedSslError up 23 ");
                    C29734j.m120293a(sslError, this.f112381c);
                }
            } catch (Exception unused) {
                C29705p.f112214B.mo117461e("onReceivedSslError processSslError error!");
            }
        }
        this.f112380b.onReceivedSslError(aPWebView, aPSslErrorHandler, sslError);
    }
}
