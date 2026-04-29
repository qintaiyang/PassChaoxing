package p386w8;

import android.annotation.SuppressLint;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import p179d1.InterfaceC5687r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w8.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7704g {

    /* renamed from: a */
    public WebSettings f23656a;

    /* renamed from: a */
    public final String m25205a(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        for (int i9 = 0; i9 < length; i9++) {
            char cCharAt = str.charAt(i9);
            if (cCharAt <= 31 || cCharAt >= 127) {
                stringBuffer.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: b */
    public WebSettings m25206b() {
        return this.f23656a;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: c */
    public void m25207c(WebView webView, int i9) {
        WebSettings settings = webView.getSettings();
        this.f23656a = settings;
        settings.setJavaScriptEnabled(true);
        this.f23656a.setAllowFileAccessFromFileURLs(false);
        this.f23656a.setSavePassword(false);
        this.f23656a.setSupportZoom(true);
        this.f23656a.setBuiltInZoomControls(true);
        this.f23656a.setUseWideViewPort(true);
        this.f23656a.setLoadWithOverviewMode(true);
        this.f23656a.setDisplayZoomControls(false);
        this.f23656a.setTextZoom(100);
        this.f23656a.setPluginState(WebSettings.PluginState.ON);
        this.f23656a.setAllowFileAccess(true);
        this.f23656a.setSaveFormData(false);
        this.f23656a.setSavePassword(false);
        this.f23656a.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        this.f23656a.setCacheMode(i9);
        this.f23656a.setDomStorageEnabled(true);
        this.f23656a.setDatabasePath(webView.getContext().getCacheDir().getAbsolutePath());
        this.f23656a.setDatabaseEnabled(true);
        this.f23656a.setAllowFileAccessFromFileURLs(false);
        this.f23656a.setUserAgentString(m25205a(this.f23656a.getUserAgentString()));
        this.f23656a.setMixedContentMode(0);
        this.f23656a.setMediaPlaybackRequiresUserGesture(false);
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
        webView.setScrollBarStyle(0);
        webView.setBackgroundColor(-1);
        webView.setHorizontalScrollBarEnabled(true);
        webView.setVerticalScrollBarEnabled(true);
        webView.requestFocus(InterfaceC5687r.f17579r0);
    }
}
