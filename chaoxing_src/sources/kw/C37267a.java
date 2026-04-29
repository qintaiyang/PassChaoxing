package kw;

import android.annotation.SuppressLint;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kw.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C37267a implements InterfaceC37269c {

    /* renamed from: a */
    public WebSettings f137605a;

    @Override // kw.InterfaceC37269c
    /* renamed from: b */
    public WebSettings mo153229b() {
        return this.f137605a;
    }

    /* renamed from: c */
    public final String m153230c(String userAgent) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = userAgent.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = userAgent.charAt(i11);
            if (cCharAt <= 31 || cCharAt >= 127) {
                stringBuffer.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }

    @Override // kw.InterfaceC37269c
    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: a */
    public InterfaceC37269c mo153228a(WebView webView, int cacheMode) {
        WebSettings settings = webView.getSettings();
        this.f137605a = settings;
        settings.setJavaScriptEnabled(true);
        this.f137605a.setAllowFileAccessFromFileURLs(false);
        this.f137605a.setSavePassword(false);
        this.f137605a.setSupportZoom(true);
        this.f137605a.setBuiltInZoomControls(true);
        this.f137605a.setUseWideViewPort(true);
        this.f137605a.setLoadWithOverviewMode(true);
        this.f137605a.setDisplayZoomControls(false);
        this.f137605a.setTextZoom(100);
        this.f137605a.setPluginState(WebSettings.PluginState.ON);
        this.f137605a.setAllowFileAccess(true);
        this.f137605a.setSaveFormData(false);
        this.f137605a.setSavePassword(false);
        this.f137605a.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        this.f137605a.setCacheMode(cacheMode);
        this.f137605a.setDomStorageEnabled(true);
        this.f137605a.setDatabasePath(webView.getContext().getCacheDir().getAbsolutePath());
        this.f137605a.setDatabaseEnabled(true);
        this.f137605a.setAllowFileAccessFromFileURLs(false);
        String str = this.f137605a.getUserAgentString() + WebClient.f100158l;
        WebClient.f100159m = str;
        C6335d.m22917b().m22960c("webview_defaultWebSetting_study_ua_" + WebClient.f100158l);
        C6335d.m22917b().m22960c("webview_defaultWebSetting_ua_" + str);
        this.f137605a.setUserAgentString(m153230c(str));
        this.f137605a.setMixedContentMode(0);
        this.f137605a.setMediaPlaybackRequiresUserGesture(false);
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
        webView.setScrollBarStyle(0);
        webView.setBackgroundColor(-1);
        m153231d(webView);
        webView.setHorizontalScrollBarEnabled(true);
        webView.setVerticalScrollBarEnabled(true);
        webView.requestFocus(130);
        return this;
    }

    /* renamed from: d */
    public final void m153231d(WebView webView) {
    }
}
