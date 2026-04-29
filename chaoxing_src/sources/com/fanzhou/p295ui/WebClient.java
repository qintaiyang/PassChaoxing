package com.fanzhou.p295ui;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.activity.C0264s;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.webkit.Page;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import cu.C32300a;
import de.C32522f;
import ie.C33960f;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kw.C37267a;
import kw.InterfaceC37269c;
import org.apache.http.HttpHeaders;
import org.json.JSONException;
import org.json.JSONObject;
import p664iw.AbstractC34985u;
import p664iw.C34965a;
import p664iw.C34966b;
import p697jw.InterfaceC35223a;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class WebClient {

    /* renamed from: l */
    public static String f100158l = "";

    /* renamed from: m */
    public static String f100159m;

    /* renamed from: a */
    public WebView f100160a;

    /* renamed from: b */
    public InterfaceC37269c f100161b;

    /* renamed from: c */
    public C34966b f100162c;

    /* renamed from: d */
    public C34965a f100163d;

    /* renamed from: e */
    public DownloadListener f100164e;

    /* renamed from: f */
    public AbstractC34985u f100165f;

    /* renamed from: g */
    public AbstractC26089e f100166g;

    /* renamed from: h */
    public InterfaceC35223a f100167h;

    /* renamed from: i */
    public int f100168i;

    /* renamed from: j */
    public String f100169j;

    /* renamed from: k */
    public String f100170k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {
        int cacheMode;
        DownloadListener downloadListener;
        InterfaceC37269c webAppSettings;
        C34965a webChromeClient;
        WebView webView;
        C34966b webViewClient;

        private Builder(WebView webView) {
            this.cacheMode = -1;
            this.webView = webView;
        }

        public WebClient create() {
            return new WebClient(this);
        }

        public Builder setCacheMode(int cacheMode) {
            this.cacheMode = cacheMode;
            return this;
        }

        public Builder setWebAppSettings(InterfaceC37269c webAppSettings) {
            this.webAppSettings = webAppSettings;
            return this;
        }

        public Builder setWebChromeClient(C34965a webChromeClient) {
            this.webChromeClient = webChromeClient;
            return this;
        }

        public Builder setWebDownloadListener(DownloadListener downloadListener) {
            this.downloadListener = downloadListener;
            return this;
        }

        public Builder setWebViewClient(C34966b webViewClient) {
            this.webViewClient = webViewClient;
            return this;
        }
    }

    /* renamed from: v */
    public void m106552v(String url, String title, Map<String, String> additionalHttpHeaders) {
        m106551u(url, title, 0, null, additionalHttpHeaders);
    }

    /* renamed from: x */
    public void m106554x(String name) {
        m106535e(String.format("jsBridge.trigger('%s')", name));
    }

    /* renamed from: y */
    public void m106555y(String name, String jsonStr) {
        m106535e(String.format("jsBridge.trigger('%s', %s)", name, jsonStr));
    }

    public WebClient(Builder builder) {
        this.f100168i = -1;
        this.f100160a = builder.webView;
        this.f100168i = builder.cacheMode;
        this.f100161b = builder.webAppSettings;
        this.f100162c = builder.webViewClient;
        this.f100163d = builder.webChromeClient;
        this.f100164e = builder.downloadListener;
        m106548r();
    }

    /* renamed from: N */
    public static Builder m106517N(WebView webView) {
        return new Builder(webView);
    }

    /* renamed from: A */
    public final String m106518A(String url) {
        Matcher matcher = Pattern.compile("special.zhexuezj.cn").matcher(url);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, "special.rhky.com");
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* renamed from: C */
    public void m106520C() {
        WebView webView = this.f100160a;
        if (webView != null) {
            webView.onResume();
        }
    }

    /* renamed from: D */
    public void m106521D(InterfaceC35223a onReloadListener) {
        this.f100167h = onReloadListener;
    }

    /* renamed from: E */
    public void m106522E(String title) {
        this.f100169j = title;
        C34965a c34965a = this.f100163d;
        if (c34965a != null) {
            c34965a.m138869c(title);
        }
    }

    /* renamed from: F */
    public void m106523F(ValueCallback<Uri> mUploadMessage) {
        this.f100163d.m138871e(mUploadMessage);
    }

    /* renamed from: G */
    public void m106524G(String type) {
        C34965a c34965a = this.f100163d;
        if (c34965a != null) {
            c34965a.m138870d(type);
        }
    }

    /* renamed from: H */
    public void m106525H(AbstractC26089e webClientCallback) {
        this.f100166g = webClientCallback;
        this.f100162c.m138875c(webClientCallback);
        this.f100163d.m138872f(webClientCallback);
    }

    /* renamed from: I */
    public void m106526I(AbstractC34985u webContentController) {
        this.f100165f = webContentController;
        this.f100162c.m138876d(webContentController);
        this.f100163d.m138874h(webContentController);
    }

    /* renamed from: J */
    public void m106527J(String webInfo) {
        this.f100170k = webInfo;
    }

    /* renamed from: K */
    public void m106528K() {
        AbstractC34985u abstractC34985u = this.f100165f;
        if (abstractC34985u != null) {
            abstractC34985u.mo138937j("", false);
        }
    }

    /* renamed from: L */
    public void m106529L(String msg) {
        AbstractC34985u abstractC34985u = this.f100165f;
        if (abstractC34985u != null) {
            abstractC34985u.mo138937j(msg, false);
        }
    }

    /* renamed from: M */
    public void m106530M(String msg, boolean clickable) {
        AbstractC34985u abstractC34985u = this.f100165f;
        if (abstractC34985u != null) {
            abstractC34985u.mo138937j(msg, clickable);
        }
    }

    /* renamed from: a */
    public final String m106531a(Map<String, String> postFields) throws UnsupportedEncodingException {
        StringBuilder sb2 = new StringBuilder();
        if (postFields != null) {
            for (Map.Entry<String, String> entry : postFields.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (value == null) {
                    value = "";
                }
                try {
                    value = URLEncoder.encode(value, "UTF-8");
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                if (!C33960f.m137127c(key)) {
                    if (sb2.length() > 0) {
                        sb2.append("&");
                    }
                    sb2.append(key.trim());
                    sb2.append("=");
                    sb2.append(value);
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public boolean m106532b() {
        WebView webView = this.f100160a;
        return webView != null && webView.canGoBack();
    }

    /* renamed from: c */
    public boolean m106533c() {
        WebView webView = this.f100160a;
        return webView != null && webView.canGoForward();
    }

    /* renamed from: d */
    public void m106534d() {
        WebView webView = this.f100160a;
        if (webView != null) {
            try {
                ViewGroup viewGroup = (ViewGroup) webView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(this.f100160a);
                }
                this.f100160a.stopLoading();
                this.f100160a.removeAllViews();
                this.f100160a.destroy();
                this.f100160a = null;
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* renamed from: e */
    public void m106535e(String jsCode) {
        WebView webView = this.f100160a;
        if (webView != null) {
            webView.evaluateJavascript("javascript:" + jsCode, null);
        }
    }

    /* renamed from: f */
    public void m106536f(String text) {
        try {
            Page page = new Page();
            page.setTitle(this.f100160a.getTitle());
            page.setUrl(this.f100160a.getUrl());
            page.setOriginalUrl(this.f100160a.getOriginalUrl());
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("extract", text);
                jSONObject.put("webinfo", this.f100170k);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            Context context = this.f100160a.getContext();
            if (context instanceof MutableContextWrapper) {
                context = ((MutableContextWrapper) context).getBaseContext();
            }
            C32300a.m131644a().m131646b().mo4597c(context, page, jSONObject.toString());
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: g */
    public String m106537g() {
        C34965a c34965a = this.f100163d;
        if (c34965a != null) {
            return c34965a.m138867a();
        }
        return null;
    }

    /* renamed from: h */
    public String m106538h() {
        return this.f100169j;
    }

    /* renamed from: i */
    public ValueCallback<Uri> m106539i() {
        C34965a c34965a = this.f100163d;
        if (c34965a != null) {
            return c34965a.m138868b();
        }
        return null;
    }

    /* renamed from: j */
    public AbstractC34985u m106540j() {
        return this.f100165f;
    }

    /* renamed from: k */
    public WebView m106541k() {
        return this.f100160a;
    }

    /* renamed from: l */
    public WebViewClient m106542l() {
        return this.f100162c;
    }

    public void loadUrl(String url) {
        m106552v(url, "", null);
    }

    /* renamed from: m */
    public void m106543m() {
        WebView webView = this.f100160a;
        if (webView != null) {
            webView.goBack();
        }
        AbstractC26089e abstractC26089e = this.f100166g;
        if (abstractC26089e != null) {
            abstractC26089e.onGoBackOrForward(-1);
        }
    }

    /* renamed from: n */
    public void m106544n(int steps) {
        WebView webView = this.f100160a;
        if (webView != null) {
            webView.goBackOrForward(steps);
        }
        AbstractC26089e abstractC26089e = this.f100166g;
        if (abstractC26089e != null) {
            abstractC26089e.onGoBackOrForward(steps);
        }
    }

    /* renamed from: o */
    public void m106545o() {
        int currentIndex;
        WebView webView = this.f100160a;
        if (webView != null && (currentIndex = webView.copyBackForwardList().getCurrentIndex()) > 0) {
            int i11 = -currentIndex;
            this.f100160a.goBackOrForward(i11);
            AbstractC26089e abstractC26089e = this.f100166g;
            if (abstractC26089e != null) {
                abstractC26089e.onGoBackOrForward(i11);
            }
        }
    }

    /* renamed from: p */
    public void m106546p() {
        WebView webView = this.f100160a;
        if (webView != null) {
            webView.goForward();
        }
        AbstractC26089e abstractC26089e = this.f100166g;
        if (abstractC26089e != null) {
            abstractC26089e.onGoBackOrForward(1);
        }
    }

    /* renamed from: q */
    public void m106547q() {
        AbstractC34985u abstractC34985u = this.f100165f;
        if (abstractC34985u != null) {
            abstractC34985u.mo138933e();
        }
    }

    /* renamed from: r */
    public final void m106548r() {
        if (this.f100161b == null) {
            this.f100161b = new C37267a();
        }
        this.f100161b.mo153228a(this.f100160a, this.f100168i);
        WebView webView = this.f100160a;
        C34966b c34966b = this.f100162c;
        if (C0264s.m968a(webView)) {
            NBSWebLoadInstrument.setWebViewClient(webView, c34966b);
        } else {
            webView.setWebViewClient(c34966b);
        }
        this.f100160a.setWebChromeClient(this.f100163d);
        this.f100160a.setDownloadListener(this.f100164e);
    }

    /* renamed from: s */
    public void m106549s(String html) {
        if (html == null) {
            html = "";
        }
        String str = html;
        WebView webView = this.f100160a;
        if (C0264s.m968a(webView)) {
            NBSWebLoadInstrument.loadDataWithBaseURL((View) webView, (String) null, str, "text/html", "utf-8", (String) null);
        } else {
            webView.loadDataWithBaseURL(null, str, "text/html", "utf-8", null);
        }
    }

    /* renamed from: w */
    public void m106553w() {
        WebView webView = this.f100160a;
        if (webView != null) {
            webView.onPause();
        }
    }

    /* renamed from: z */
    public void m106556z() {
        InterfaceC35223a interfaceC35223a = this.f100167h;
        if (interfaceC35223a != null) {
            interfaceC35223a.mo93633a();
            return;
        }
        WebView webView = this.f100160a;
        if (webView != null) {
            webView.reload();
        }
    }

    /* renamed from: B */
    public final String m106519B(String url) {
        if (C26117w.m106865q(url)) {
            return "";
        }
        if (C39327a.f143040r == 1) {
            if (url.contains("?")) {
                if (!url.contains("m_o_d_e=nightmode")) {
                    return url + "&m_o_d_e=nightmode";
                }
            } else if (!url.contains("m_o_d_e=nightmode")) {
                return url + "?m_o_d_e=nightmode";
            }
            return url;
        }
        return url;
    }

    /* renamed from: t */
    public final void m106550t(String url, int method, Map<String, String> postFields, Map<String, String> additionalHttpHeaders) {
        try {
            String strM106518A = m106518A(m106519B(url));
            if (method == 1) {
                String strM106531a = "";
                if (postFields != null) {
                    strM106531a = m106531a(postFields);
                }
                WebView webView = this.f100160a;
                if (webView != null) {
                    webView.postUrl(strM106518A, strM106531a.getBytes(StandardCharsets.UTF_8));
                    return;
                }
                return;
            }
            if (additionalHttpHeaders == null) {
                additionalHttpHeaders = new HashMap<>();
            }
            additionalHttpHeaders.put(HttpHeaders.ACCEPT_LANGUAGE, C32522f.m132394a());
            WebView webView2 = this.f100160a;
            if (webView2 != null) {
                if (!C0264s.m968a(webView2)) {
                    webView2.loadUrl(strM106518A, additionalHttpHeaders);
                } else {
                    NBSWebLoadInstrument.loadUrl((View) webView2, strM106518A, additionalHttpHeaders);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: u */
    public void m106551u(String url, String title, int method, Map<String, String> postFields, Map<String, String> additionalHttpHeaders) {
        if (C6782k.m24737l(url)) {
            AbstractC34985u abstractC34985u = this.f100165f;
            if (abstractC34985u != null) {
                abstractC34985u.mo138933e();
            }
            AbstractC26089e abstractC26089e = this.f100166g;
            if (abstractC26089e != null) {
                abstractC26089e.onReceivedError(this.f100160a, -2, "url is empty", url);
                return;
            }
            return;
        }
        m106522E(title);
        m106550t(url, method, postFields, additionalHttpHeaders);
    }
}
