package com.chaoxing.fanya.aphone.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import p664iw.C34979o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BaseWebView extends WebView {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.view.BaseWebView$a */
    public class C7387a extends C34979o {
        public C7387a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            if (!C0264s.m968a(view)) {
                view.loadUrl(url);
                return true;
            }
            NBSWebLoadInstrument.loadUrl((View) view, url);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.view.BaseWebView$b */
    public class C7388b extends WebChromeClient {
        public C7388b() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView view, String url, String message, JsResult result) {
            C6335d.m22919d().mo22905d("MyWebView", "url:" + url + "\nmessage:" + message);
            C6518a.m23606k(BaseWebView.this.getContext(), message).m23623s();
            return super.onJsAlert(view, url, message, result);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(WebView view, String url, String message, JsResult result) {
            C6335d.m22919d().mo22905d("MyWebView: onJsConfirm", "url:" + url + "\nmessage:" + message);
            return super.onJsConfirm(view, url, message, result);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView view, String url, String message, String defaultValue, JsPromptResult result) {
            C6335d.m22919d().mo22905d("MyWebView: onJsPrompt", "url:" + url + "\nmessage:" + message);
            return super.onJsPrompt(view, url, message, defaultValue, result);
        }
    }

    public BaseWebView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        m27431a();
    }

    @Override // android.webkit.WebView
    public void loadUrl(String url) {
        if (url != null && !url.startsWith("http://") && !url.startsWith("https://")) {
            url = "https://" + url;
        }
        super.loadUrl(url);
    }

    public BaseWebView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m27431a();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* renamed from: a */
    public final void m27431a() {
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setSavePassword(false);
        setWebViewClient(new C7387a());
        setWebChromeClient(new C7388b());
    }

    public BaseWebView(Context context) {
        super(context);
        m27431a();
    }
}
