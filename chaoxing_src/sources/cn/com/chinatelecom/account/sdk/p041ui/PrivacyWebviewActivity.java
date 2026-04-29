package cn.com.chinatelecom.account.sdk.p041ui;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.C0069s;
import cn.com.chinatelecom.account.sdk.AuthPageConfig;
import cn.com.chinatelecom.account.sdk.AuthViewConfig;
import cn.com.chinatelecom.account.sdk.CtAuth;
import cn.com.chinatelecom.account.sdk.p039a.C2754d;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.networkbench.agent.impl.instrumentation.NBSWebViewClient;
import java.lang.reflect.InvocationTargetException;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class PrivacyWebviewActivity extends Activity {

    /* renamed from: a */
    View.OnClickListener f2832a = new View.OnClickListener() { // from class: cn.com.chinatelecom.account.sdk.ui.PrivacyWebviewActivity.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            PrivacyWebviewActivity.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    };

    /* renamed from: b */
    private AuthPageConfig f2833b;

    /* renamed from: c */
    private AuthViewConfig f2834c;

    /* renamed from: d */
    private View f2835d;

    /* renamed from: e */
    private WebView f2836e;

    /* renamed from: f */
    private ProgressBar f2837f;

    /* renamed from: g */
    private String f2838g;

    /* renamed from: h */
    private String f2839h;

    /* renamed from: a */
    private void m2829a() {
        View viewFindViewById = findViewById(this.f2833b.m2607p());
        this.f2835d = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f2832a);
        this.f2836e = (WebView) findViewById(this.f2833b.m2609r());
        this.f2837f = (ProgressBar) findViewById(this.f2833b.m2608q());
    }

    /* renamed from: b */
    private void m2830b() {
        int i9 = this.f2834c.f2666aw;
        if (i9 != 0) {
            View viewFindViewById = findViewById(i9);
            int i10 = this.f2834c.f2672d;
            if (i10 != 0) {
                viewFindViewById.setBackgroundColor(i10);
            }
            AuthViewConfig authViewConfig = this.f2834c;
            int i11 = authViewConfig.f2669az;
            if (i11 != 0 && authViewConfig.f2668ay != 0) {
                View view = this.f2835d;
                if (view instanceof ImageView) {
                    ((ImageView) view).setImageResource(i11);
                }
            }
        }
        int i12 = this.f2834c.f2667ax;
        if (i12 != 0) {
            TextView textView = (TextView) findViewById(i12);
            if (!TextUtils.isEmpty(this.f2839h)) {
                textView.setText(this.f2839h);
            }
            int i13 = this.f2834c.f2677i;
            if (i13 != 0) {
                textView.setTextColor(i13);
            }
            int i14 = this.f2834c.f2678j;
            if (i14 != 0) {
                textView.setTextSize(i14);
            }
        }
    }

    /* renamed from: c */
    private void m2831c() {
        if (TextUtils.isEmpty(this.f2838g)) {
            return;
        }
        WebView webView = this.f2836e;
        String str = this.f2838g;
        if (C0069s.m32a(webView)) {
            NBSWebLoadInstrument.loadUrl(webView, str);
        } else {
            webView.loadUrl(str);
        }
    }

    /* renamed from: d */
    private void m2832d() {
        WebSettings settings = this.f2836e.getSettings();
        settings.setTextZoom(100);
        settings.setAllowFileAccess(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setBuiltInZoomControls(true);
        settings.setSavePassword(false);
        this.f2836e.removeJavascriptInterface("searchBoxJavaBridge_");
        this.f2836e.removeJavascriptInterface("accessibility");
        this.f2836e.removeJavascriptInterface("accessibilityTraversal");
        settings.setJavaScriptEnabled(true);
        WebView webView = this.f2836e;
        NBSWebViewClient nBSWebViewClient = new NBSWebViewClient() { // from class: cn.com.chinatelecom.account.sdk.ui.PrivacyWebviewActivity.2
            public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public void onPageFinished(WebView webView2, String str) {
                if (PrivacyWebviewActivity.this.f2837f != null) {
                    PrivacyWebviewActivity.this.f2837f.setVisibility(4);
                }
                super/*android.webkit.WebViewClient*/.onPageFinished(webView2, str);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public void onReceivedError(WebView webView2, int i9, String str, String str2) {
                super/*android.webkit.WebViewClient*/.onReceivedError(webView2, i9, str, str2);
            }
        };
        if (C0069s.m32a(webView)) {
            NBSWebLoadInstrument.setWebViewClient(webView, nBSWebViewClient);
        } else {
            webView.setWebViewClient(nBSWebViewClient);
        }
        this.f2836e.setWebChromeClient(new WebChromeClient() { // from class: cn.com.chinatelecom.account.sdk.ui.PrivacyWebviewActivity.3
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView2, int i9) {
                super.onProgressChanged(webView2, i9);
                if (PrivacyWebviewActivity.this.f2837f != null) {
                    if (PrivacyWebviewActivity.this.f2837f.getVisibility() != 0) {
                        PrivacyWebviewActivity.this.f2837f.setVisibility(0);
                    }
                    if (i9 > 10) {
                        PrivacyWebviewActivity.this.f2837f.setProgress(i9);
                        PrivacyWebviewActivity.this.f2837f.postInvalidate();
                    }
                }
            }
        });
        this.f2836e.setOnLongClickListener(new View.OnLongClickListener() { // from class: cn.com.chinatelecom.account.sdk.ui.PrivacyWebviewActivity.4
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                NBSActionInstrumentation.onLongClickEventEnter(view);
                NBSActionInstrumentation.onLongClickEventExit();
                return true;
            }
        });
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.f2836e.canGoBack()) {
            this.f2836e.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        boolean z9;
        super.onCreate(bundle);
        AuthPageConfig authPageConfigM2781b = C2754d.m2776a().m2781b();
        this.f2833b = authPageConfigM2781b;
        if (authPageConfigM2781b == null) {
            finish();
            return;
        }
        int iM2606o = authPageConfigM2781b.m2606o();
        if (iM2606o == 0) {
            finish();
        }
        this.f2834c = C2754d.m2776a().m2783c();
        setContentView(iM2606o);
        this.f2838g = getIntent().getStringExtra("privacyProtocolUrl");
        String stringExtra = getIntent().getStringExtra("privacyProtocolTitle");
        this.f2839h = stringExtra;
        if (TextUtils.isEmpty(stringExtra)) {
            this.f2839h = CtAuth.CT_PRIVACY_TITLE;
        }
        m2829a();
        m2832d();
        if (this.f2834c != null) {
            m2830b();
            AuthViewConfig authViewConfig = this.f2834c;
            int i9 = authViewConfig.f2638a;
            if (i9 != 0 && (z9 = authViewConfig.f2670b)) {
                C2772e.m2861a(this, i9, z9);
            }
        }
        m2831c();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
    }
}
