package com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import p664iw.C34979o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TopicKeyWordView extends RelativeLayout {

    /* renamed from: i */
    public static final String f22096i = "androidjsbridge";

    /* renamed from: j */
    public static final String f22097j = "jsbridge://";

    /* renamed from: k */
    public static final String f22098k = "NotificationReady";

    /* renamed from: a */
    public View f22099a;

    /* renamed from: b */
    public View f22100b;

    /* renamed from: c */
    public WebView f22101c;

    /* renamed from: d */
    public View f22102d;

    /* renamed from: e */
    public TextView f22103e;

    /* renamed from: f */
    public boolean f22104f;

    /* renamed from: g */
    public long f22105g;

    /* renamed from: h */
    public WebViewClient f22106h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.TopicKeyWordView$a */
    public class ViewOnClickListenerC6994a implements View.OnClickListener {
        public ViewOnClickListenerC6994a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicKeyWordView.this.f22101c.reload();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.TopicKeyWordView$b */
    public class ViewOnClickListenerC6995b implements View.OnClickListener {
        public ViewOnClickListenerC6995b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicKeyWordView.this.m25945c(!r2.f22104f);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.ui.TopicKeyWordView$c */
    public class C6996c extends C34979o {
        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            C6335d.m22919d().m23008u().mo22911w("TopicKeyWordView", "WebView onReceivedError errorCode=" + errorCode + ",description=" + description + ",failingUrl=" + failingUrl);
            if (errorCode == -1 || errorCode == -10) {
                return;
            }
            TopicKeyWordView.this.m25948f();
            super.onReceivedError(view, errorCode, description, failingUrl);
        }

        public C6996c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            TopicKeyWordView.this.f22101c.setVisibility(0);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            TopicKeyWordView.this.f22102d.setVisibility(8);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            String string = request.getUrl().toString();
            if (string.startsWith("jsbridge://")) {
                if (string.contains("NotificationReady")) {
                    WebView webView = TopicKeyWordView.this.f22101c;
                    if (!C0264s.m968a(webView)) {
                        webView.loadUrl("javascript:jsBridge.setDevice('android')");
                        return true;
                    }
                    NBSWebLoadInstrument.loadUrl((View) webView, "javascript:jsBridge.setDevice('android')");
                    return true;
                }
                return true;
            }
            if (string.startsWith("http:") || string.startsWith("https:")) {
                WebView webView2 = TopicKeyWordView.this.f22101c;
                if (!C0264s.m968a(webView2)) {
                    webView2.loadUrl(string);
                } else {
                    NBSWebLoadInstrument.loadUrl((View) webView2, string);
                }
                return false;
            }
            return false;
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            C6335d.m22919d().m23008u().mo22911w("TopicKeyWordView", "WebView onReceivedError2 errorCode=" + error.getErrorCode() + ",description=" + error.getDescription().toString() + ",failingUrl=" + request.getUrl().toString());
            if (error.getErrorCode() == -1 || error.getErrorCode() == -10) {
                return;
            }
            TopicKeyWordView.this.m25948f();
            super.onReceivedError(view, request, error);
        }
    }

    public TopicKeyWordView(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public void m25945c(boolean isExpanded) {
        if (!isExpanded) {
            this.f22103e.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
            this.f22100b.setVisibility(8);
            this.f22104f = false;
            return;
        }
        this.f22103e.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_up, 0);
        this.f22100b.setVisibility(0);
        this.f22104f = true;
        long j11 = this.f22105g;
        if (j11 > 0) {
            NBSWebLoadInstrument.loadUrl(this, C21883s.m87310w9(j11));
        }
    }

    public TopicKeyWordView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: e */
    public final void m25947e() {
        WebSettings settings = this.f22101c.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDefaultTextEncodingName("utf-8");
        settings.setMixedContentMode(0);
        this.f22101c.setHorizontalScrollBarEnabled(false);
        this.f22101c.setVerticalScrollBarEnabled(false);
    }

    /* renamed from: f */
    public void m25948f() {
        View view = this.f22102d;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public void loadUrl(String url) {
        WebView webView = this.f22101c;
        if (webView != null) {
            if (C0264s.m968a(webView)) {
                NBSWebLoadInstrument.loadUrl((View) webView, url);
            } else {
                webView.loadUrl(url);
            }
        }
    }

    public void setTopicId(long topicId) {
        this.f22105g = topicId;
    }

    public TopicKeyWordView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f22106h = new C6996c();
        m25946d();
    }

    /* renamed from: d */
    public final void m25946d() {
        View viewInflate = View.inflate(getContext(), C8207R.layout.view_topic_keyword, this);
        this.f22099a = viewInflate;
        this.f22100b = viewInflate.findViewById(C8207R.id.rlContent);
        WebView webView = (WebView) this.f22099a.findViewById(C8207R.id.webView);
        this.f22101c = webView;
        WebViewClient webViewClient = this.f22106h;
        if (!C0264s.m968a(webView)) {
            webView.setWebViewClient(webViewClient);
        } else {
            NBSWebLoadInstrument.setWebViewClient(webView, webViewClient);
        }
        View viewFindViewById = this.f22099a.findViewById(C8207R.id.reload);
        this.f22102d = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f22102d.setOnClickListener(new ViewOnClickListenerC6994a());
        m25947e();
        TextView textView = (TextView) this.f22099a.findViewById(C8207R.id.tvWordCloud);
        this.f22103e = textView;
        textView.setOnClickListener(new ViewOnClickListenerC6995b());
    }
}
