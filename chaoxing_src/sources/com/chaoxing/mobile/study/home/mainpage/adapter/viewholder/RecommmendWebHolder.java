package com.chaoxing.mobile.study.home.mainpage.adapter.viewholder;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.RecommendType;
import com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p664iw.C34979o;
import p992um.InterfaceC40548b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommmendWebHolder extends AbsHomeRecommendViewHolder implements InterfaceC40548b {

    /* renamed from: n */
    public static final String f81960n = "androidjsbridge";

    /* renamed from: o */
    public static final String f81961o = "jsbridge://";

    /* renamed from: p */
    public static final String f81962p = "NotificationReady";

    /* renamed from: d */
    public View f81963d;

    /* renamed from: e */
    public WebView f81964e;

    /* renamed from: f */
    public View f81965f;

    /* renamed from: g */
    public ImageView f81966g;

    /* renamed from: h */
    public View f81967h;

    /* renamed from: i */
    public View f81968i;

    /* renamed from: j */
    public Handler f81969j;

    /* renamed from: k */
    public List<InterfaceC23018e> f81970k;

    /* renamed from: l */
    public RecommendData f81971l;

    /* renamed from: m */
    public WebViewClient f81972m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommmendWebHolder$a */
    public class ViewOnClickListenerC22220a implements View.OnClickListener {
        public ViewOnClickListenerC22220a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            RecommmendWebHolder.this.f81964e.reload();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommmendWebHolder$b */
    public class C22221b extends C34979o {
        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            if (errorCode == -1) {
                return;
            }
            RecommmendWebHolder.this.m88493A();
            super.onReceivedError(view, errorCode, description, failingUrl);
        }

        public C22221b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            if (RecommmendWebHolder.this.f81971l.getDataType().equals(RecommendType.InterfaceC22186d.f81771b)) {
                RecommmendWebHolder.this.f81965f.setVisibility(0);
            }
            RecommmendWebHolder.this.f81964e.setVisibility(0);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            RecommmendWebHolder.this.f81968i.setVisibility(8);
        }

        @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            if (error.getErrorCode() == -1) {
                return;
            }
            RecommmendWebHolder.this.m88493A();
            super.onReceivedError(view, request, error);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            String string = request.getUrl().toString();
            if (string.startsWith("jsbridge://")) {
                if (string.contains("NotificationReady")) {
                    WebView webView = RecommmendWebHolder.this.f81964e;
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
                WebView webView2 = RecommmendWebHolder.this.f81964e;
                if (!C0264s.m968a(webView2)) {
                    webView2.loadUrl(string);
                } else {
                    NBSWebLoadInstrument.loadUrl((View) webView2, string);
                }
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommmendWebHolder$c */
    public class ViewOnClickListenerC22222c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecommendData f81975a;

        public ViewOnClickListenerC22222c(final RecommendData val$data) {
            this.f81975a = val$data;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (RecommmendWebHolder.this.f81796b != null) {
                RecommmendWebHolder.this.f81796b.mo88683g(view, this.f81975a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommmendWebHolder$d */
    public class C22223d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommmendWebHolder$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ String val$name;
            final /* synthetic */ String val$value;

            public a(final String val$name, final String val$value) {
                this.val$name = val$name;
                this.val$value = val$value;
            }

            /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
            
                r1.execute(r3.val$value);
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    Iterator it = RecommmendWebHolder.this.f81970k.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        InterfaceC23018e interfaceC23018e = (InterfaceC23018e) it.next();
                        if (interfaceC23018e.mo88546b(this.val$name)) {
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C22223d() {
        }

        @JavascriptInterface
        public void postNotification(final String name, final String value) {
            C6335d.m22919d().mo22952m(name);
            RecommmendWebHolder.this.f81969j.post(new a(name, value));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.adapter.viewholder.RecommmendWebHolder$e */
    public interface InterfaceC22224e {
        /* renamed from: a */
        void mo88496a(WebView webView, List<InterfaceC23018e> executors);
    }

    /* renamed from: y */
    private void m88492y(View view, RecommendData data) {
        view.setOnClickListener(new ViewOnClickListenerC22222c(data));
    }

    /* renamed from: A */
    public void m88493A() {
        View view = this.f81968i;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.adapter.AbsHomeRecommendViewHolder
    /* renamed from: j */
    public void mo88334j(RecommendData data) {
        this.f81963d.setVisibility(8);
        this.f81964e.setVisibility(4);
        this.f81965f.setVisibility(8);
        this.f81968i.setVisibility(8);
        if (data == null) {
            return;
        }
        this.f81971l = data;
        WebView webView = this.f81964e;
        String url = data.getUrl();
        if (C0264s.m968a(webView)) {
            NBSWebLoadInstrument.loadUrl((View) webView, url);
        } else {
            webView.loadUrl(url);
        }
        int iM23592a = (int) C6514d.m23592a(this.f81964e.getContext(), data.getWebHeight());
        ViewGroup.LayoutParams layoutParams = this.f81964e.getLayoutParams();
        layoutParams.height = iM23592a;
        this.f81964e.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.f81968i.getLayoutParams();
        layoutParams2.height = iM23592a;
        this.f81968i.setLayoutParams(layoutParams2);
        int iM23592a2 = (int) C6514d.m23592a(this.f81967h.getContext(), 1.0f);
        if (data.getDataType().equals(RecommendType.InterfaceC22186d.f81771b)) {
            m88492y(this.f81966g, data);
        } else if (data.getDataType().equals(RecommendType.InterfaceC22186d.f81770a)) {
            iM23592a2 = (int) C6514d.m23592a(this.f81967h.getContext(), 10.0f);
        }
        ViewGroup.LayoutParams layoutParams3 = this.f81967h.getLayoutParams();
        layoutParams3.height = iM23592a2;
        this.f81967h.setLayoutParams(layoutParams3);
        this.f81963d.setVisibility(0);
    }

    /* renamed from: x */
    public final void m88494x(InterfaceC22224e protocalListener) {
        if (protocalListener != null) {
            protocalListener.mo88496a(this.f81964e, this.f81970k);
        }
    }

    /* renamed from: z */
    public final void m88495z() {
        WebSettings settings = this.f81964e.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDefaultTextEncodingName("utf-8");
        settings.setMixedContentMode(0);
        this.f81964e.setHorizontalScrollBarEnabled(false);
        this.f81964e.setVerticalScrollBarEnabled(false);
    }

    public RecommmendWebHolder(View itemView, InterfaceC22224e protocalListener) {
        super(itemView);
        this.f81969j = new Handler();
        this.f81970k = new ArrayList();
        this.f81972m = new C22221b();
        this.f81963d = itemView.findViewById(C8207R.id.rl_container);
        this.f81965f = itemView.findViewById(C8207R.id.rl_bottom);
        this.f81966g = (ImageView) itemView.findViewById(C8207R.id.iv_del);
        WebView webView = (WebView) itemView.findViewById(C8207R.id.wv_content);
        this.f81964e = webView;
        WebViewClient webViewClient = this.f81972m;
        if (!C0264s.m968a(webView)) {
            webView.setWebViewClient(webViewClient);
        } else {
            NBSWebLoadInstrument.setWebViewClient(webView, webViewClient);
        }
        this.f81967h = itemView.findViewById(C8207R.id.view_divider_bottom);
        View viewFindViewById = itemView.findViewById(C8207R.id.reload);
        this.f81968i = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC22220a());
        m88495z();
        m88494x(protocalListener);
        this.f81964e.addJavascriptInterface(new C22223d(), "androidjsbridge");
    }
}
