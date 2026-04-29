package com.fanzhou.refresh.extras;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebView;
import androidx.activity.C0264s;
import com.fanzhou.refresh.PullToRefreshBase;
import com.fanzhou.refresh.PullToRefreshWebView;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PullToRefreshWebView2 extends PullToRefreshWebView {

    /* renamed from: S */
    public static final String f98964S = "ptr";

    /* renamed from: T */
    public static final String f98965T = "javascript:isReadyForPullDown();";

    /* renamed from: U */
    public static final String f98966U = "javascript:isReadyForPullUp();";

    /* renamed from: P */
    public C25876a f98967P;

    /* renamed from: Q */
    public final AtomicBoolean f98968Q;

    /* renamed from: R */
    public final AtomicBoolean f98969R;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.refresh.extras.PullToRefreshWebView2$a */
    public final class C25876a {
        public C25876a() {
        }

        /* renamed from: a */
        public void m105699a(boolean response) {
            PullToRefreshWebView2.this.f98968Q.set(response);
        }

        /* renamed from: b */
        public void m105700b(boolean response) {
            PullToRefreshWebView2.this.f98969R.set(response);
        }
    }

    public PullToRefreshWebView2(Context context) {
        super(context);
        this.f98968Q = new AtomicBoolean(false);
        this.f98969R = new AtomicBoolean(false);
    }

    @Override // com.fanzhou.refresh.PullToRefreshWebView, com.fanzhou.refresh.PullToRefreshBase
    @SuppressLint({"JavascriptInterface"})
    /* renamed from: V */
    public WebView mo105666r(Context context, AttributeSet attrs, int viewType) {
        WebView webViewMo105666r = super.mo105666r(context, attrs, 0);
        C25876a c25876a = new C25876a();
        this.f98967P = c25876a;
        webViewMo105666r.addJavascriptInterface(c25876a, f98964S);
        return webViewMo105666r;
    }

    @Override // com.fanzhou.refresh.PullToRefreshWebView, com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: x */
    public boolean mo105632x() {
        WebView refreshableView = getRefreshableView();
        if (!C0264s.m968a(refreshableView)) {
            refreshableView.loadUrl(f98966U);
        } else {
            NBSWebLoadInstrument.loadUrl((View) refreshableView, f98966U);
        }
        return this.f98969R.get();
    }

    @Override // com.fanzhou.refresh.PullToRefreshWebView, com.fanzhou.refresh.PullToRefreshBase
    /* renamed from: y */
    public boolean mo105633y() {
        WebView refreshableView = getRefreshableView();
        if (!C0264s.m968a(refreshableView)) {
            refreshableView.loadUrl(f98965T);
        } else {
            NBSWebLoadInstrument.loadUrl((View) refreshableView, f98965T);
        }
        return this.f98968Q.get();
    }

    public PullToRefreshWebView2(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f98968Q = new AtomicBoolean(false);
        this.f98969R = new AtomicBoolean(false);
    }

    public PullToRefreshWebView2(Context context, PullToRefreshBase.Mode mode) {
        super(context, mode);
        this.f98968Q = new AtomicBoolean(false);
        this.f98969R = new AtomicBoolean(false);
    }
}
