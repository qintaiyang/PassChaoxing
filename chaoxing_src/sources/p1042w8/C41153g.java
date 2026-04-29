package p1042w8;

import android.annotation.SuppressLint;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w8.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41153g {

    /* renamed from: a */
    public WebSettings f149440a;

    /* renamed from: a */
    public final String m166503a(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt <= 31 || cCharAt >= 127) {
                stringBuffer.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: b */
    public WebSettings m166504b() {
        return this.f149440a;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: c */
    public void m166505c(WebView webView, int i11) {
        WebSettings settings = webView.getSettings();
        this.f149440a = settings;
        settings.setJavaScriptEnabled(true);
        this.f149440a.setAllowFileAccessFromFileURLs(false);
        this.f149440a.setSavePassword(false);
        this.f149440a.setSupportZoom(true);
        this.f149440a.setBuiltInZoomControls(true);
        this.f149440a.setUseWideViewPort(true);
        this.f149440a.setLoadWithOverviewMode(true);
        this.f149440a.setDisplayZoomControls(false);
        this.f149440a.setTextZoom(100);
        this.f149440a.setPluginState(WebSettings.PluginState.ON);
        this.f149440a.setAllowFileAccess(true);
        this.f149440a.setSaveFormData(false);
        this.f149440a.setSavePassword(false);
        this.f149440a.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        this.f149440a.setCacheMode(i11);
        this.f149440a.setDomStorageEnabled(true);
        this.f149440a.setDatabasePath(webView.getContext().getCacheDir().getAbsolutePath());
        this.f149440a.setDatabaseEnabled(true);
        this.f149440a.setAllowFileAccessFromFileURLs(false);
        this.f149440a.setUserAgentString(m166503a(this.f149440a.getUserAgentString()));
        this.f149440a.setMixedContentMode(0);
        this.f149440a.setMediaPlaybackRequiresUserGesture(false);
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
        webView.setScrollBarStyle(0);
        webView.setBackgroundColor(-1);
        webView.setHorizontalScrollBarEnabled(true);
        webView.setVerticalScrollBarEnabled(true);
        webView.requestFocus(130);
    }
}
