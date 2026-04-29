package com.fanzhou.p295ui;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.C0264s;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import kw.C37267a;
import kw.C37268b;
import p010a9.C0112b;
import p664iw.C34976l;
import p664iw.C34977m;
import p664iw.ViewOnTouchListenerC34983s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class WebBrowser extends RightFlingFinishActivity implements GestureDetector.OnGestureListener {

    /* renamed from: c */
    public String f100151c;

    /* renamed from: d */
    public WebClient f100152d;

    /* renamed from: e */
    public Button f100153e;

    /* renamed from: f */
    public TextView f100154f;

    /* renamed from: b */
    public final String f100150b = WebBrowser.class.getSimpleName();

    /* renamed from: g */
    public AbstractC26089e f100155g = new C26081b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.fanzhou.ui.WebBrowser$a */
    public class ViewOnClickListenerC26080a implements View.OnClickListener {
        public ViewOnClickListenerC26080a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            WebBrowser.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.ui.WebBrowser$b */
    public class C26081b extends AbstractC26089e {
        public C26081b() {
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public boolean onOverridUrlLoading(WebView webView, String url) {
            WebBrowser.this.m106511X4(webView, url);
            return true;
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public void onPageFinished(WebView view, String url) {
            WebBrowser.this.m106512a5(view, url);
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            WebBrowser.this.m106513b5(view, url, favicon);
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            WebBrowser.this.m106514c5(view, errorCode, description, failingUrl);
        }

        @Override // com.fanzhou.p295ui.AbstractC26089e
        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            WebBrowser.this.m106515e5(view, handler, error);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent arg0) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent arg0, MotionEvent arg1, float arg2, float arg3) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent arg0) {
        return false;
    }

    /* renamed from: W4 */
    public void m106510W4() {
        if (this.f100152d.m106532b()) {
            this.f100152d.m106543m();
        } else {
            finish();
        }
    }

    /* renamed from: f5 */
    public void m106516f5() {
        setContentView(C25727R.layout.webviewer);
    }

    public void injectViews() {
        this.f100153e = (Button) findViewById(C25727R.id.btnBack);
        TextView textView = (TextView) findViewById(C25727R.id.tvTitle);
        this.f100154f = textView;
        textView.setText(getIntent().getStringExtra("title"));
        this.f100154f.setVisibility(0);
        this.f100153e.setOnClickListener(new ViewOnClickListenerC26080a());
    }

    /* renamed from: U4 */
    public void m106509U4() {
        this.f100151c = getIntent().getStringExtra("url");
    }

    /* renamed from: X4 */
    public void m106511X4(WebView webView, String url) {
        if (!C0264s.m968a(webView)) {
            webView.loadUrl(url);
        } else {
            NBSWebLoadInstrument.loadUrl((View) webView, url);
        }
    }

    /* renamed from: e5 */
    public void m106515e5(WebView view, SslErrorHandler handler, SslError error) {
        if (!C0112b.m563d() && !C0112b.m561b()) {
            handler.cancel();
        } else {
            handler.proceed();
        }
    }

    @Override // com.fanzhou.p295ui.RightFlingFinishActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m106510W4();
    }

    @Override // com.fanzhou.p295ui.RightFlingFinishActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m106516f5();
        injectViews();
        this.f100152d = WebClient.m106517N((WebView) findViewById(C25727R.id.webview)).setWebAppSettings(new C37267a()).setWebViewClient(new C34977m()).setWebChromeClient(new C34976l(this)).setWebDownloadListener(new C37268b(this)).create();
        LinearLayout linearLayout = (LinearLayout) findViewById(C25727R.id.webviewer);
        WebClient webClient = this.f100152d;
        webClient.m106526I(new ViewOnTouchListenerC34983s(linearLayout, webClient));
        this.f100152d.m106525H(this.f100155g);
        m106509U4();
        String str = this.f100151c;
        if (str != null) {
            this.f100152d.loadUrl(str);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f100152d.m106534d();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent arg0, MotionEvent arg1, float arg2, float arg3) {
        boolean z11;
        if (arg1.getX() - arg0.getX() > Math.abs(arg1.getY() - arg0.getY())) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (arg1.getX() - arg0.getX() <= 50.0f || Math.abs(arg2) <= 50.0f || !z11) {
            return false;
        }
        finish();
        return true;
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent arg0) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent arg0) {
    }

    /* renamed from: a5 */
    public void m106512a5(WebView view, String url) {
    }

    /* renamed from: b5 */
    public void m106513b5(WebView view, String url, Bitmap favicon) {
    }

    /* renamed from: c5 */
    public void m106514c5(WebView view, int errorCode, String description, String failingUrl) {
    }
}
