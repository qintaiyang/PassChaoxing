package cn.com.chinatelecom.account.sdk.p074ui;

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
import androidx.activity.C0264s;
import cn.com.chinatelecom.account.sdk.AuthPageConfig;
import cn.com.chinatelecom.account.sdk.AuthViewConfig;
import cn.com.chinatelecom.account.sdk.CtAuth;
import cn.com.chinatelecom.account.sdk.p072a.C3267d;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.networkbench.agent.impl.instrumentation.NBSWebViewClient;
import java.lang.reflect.InvocationTargetException;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class PrivacyWebviewActivity extends Activity {

    /* renamed from: a */
    View.OnClickListener f4533a = new View.OnClickListener() { // from class: cn.com.chinatelecom.account.sdk.ui.PrivacyWebviewActivity.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            PrivacyWebviewActivity.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    };

    /* renamed from: b */
    private AuthPageConfig f4534b;

    /* renamed from: c */
    private AuthViewConfig f4535c;

    /* renamed from: d */
    private View f4536d;

    /* renamed from: e */
    private WebView f4537e;

    /* renamed from: f */
    private ProgressBar f4538f;

    /* renamed from: g */
    private String f4539g;

    /* renamed from: h */
    private String f4540h;

    /* renamed from: a */
    private void m6120a() {
        View viewFindViewById = findViewById(this.f4534b.m5898p());
        this.f4536d = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f4533a);
        this.f4537e = (WebView) findViewById(this.f4534b.m5900r());
        this.f4538f = (ProgressBar) findViewById(this.f4534b.m5899q());
    }

    /* renamed from: b */
    private void m6121b() {
        int i11 = this.f4535c.f4367aw;
        if (i11 != 0) {
            View viewFindViewById = findViewById(i11);
            int i12 = this.f4535c.f4373d;
            if (i12 != 0) {
                viewFindViewById.setBackgroundColor(i12);
            }
            AuthViewConfig authViewConfig = this.f4535c;
            int i13 = authViewConfig.f4370az;
            if (i13 != 0 && authViewConfig.f4369ay != 0) {
                View view = this.f4536d;
                if (view instanceof ImageView) {
                    ((ImageView) view).setImageResource(i13);
                }
            }
        }
        int i14 = this.f4535c.f4368ax;
        if (i14 != 0) {
            TextView textView = (TextView) findViewById(i14);
            if (!TextUtils.isEmpty(this.f4540h)) {
                textView.setText(this.f4540h);
            }
            int i15 = this.f4535c.f4378i;
            if (i15 != 0) {
                textView.setTextColor(i15);
            }
            int i16 = this.f4535c.f4379j;
            if (i16 != 0) {
                textView.setTextSize(i16);
            }
        }
    }

    /* renamed from: c */
    private void m6122c() {
        if (TextUtils.isEmpty(this.f4539g)) {
            return;
        }
        WebView webView = this.f4537e;
        String str = this.f4539g;
        if (C0264s.m968a(webView)) {
            NBSWebLoadInstrument.loadUrl((View) webView, str);
        } else {
            webView.loadUrl(str);
        }
    }

    /* renamed from: d */
    private void m6123d() {
        WebSettings settings = this.f4537e.getSettings();
        settings.setTextZoom(100);
        settings.setAllowFileAccess(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setBuiltInZoomControls(true);
        settings.setSavePassword(false);
        this.f4537e.removeJavascriptInterface("searchBoxJavaBridge_");
        this.f4537e.removeJavascriptInterface("accessibility");
        this.f4537e.removeJavascriptInterface("accessibilityTraversal");
        settings.setJavaScriptEnabled(true);
        WebView webView = this.f4537e;
        NBSWebViewClient nBSWebViewClient = new NBSWebViewClient() { // from class: cn.com.chinatelecom.account.sdk.ui.PrivacyWebviewActivity.2
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                return false;
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                if (PrivacyWebviewActivity.this.f4538f != null) {
                    PrivacyWebviewActivity.this.f4538f.setVisibility(4);
                }
                super.onPageFinished(webView2, str);
            }

            @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
            public void onReceivedError(WebView webView2, int i11, String str, String str2) {
                super.onReceivedError(webView2, i11, str, str2);
            }
        };
        if (C0264s.m968a(webView)) {
            NBSWebLoadInstrument.setWebViewClient(webView, nBSWebViewClient);
        } else {
            webView.setWebViewClient(nBSWebViewClient);
        }
        this.f4537e.setWebChromeClient(new WebChromeClient() { // from class: cn.com.chinatelecom.account.sdk.ui.PrivacyWebviewActivity.3
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView2, int i11) {
                super.onProgressChanged(webView2, i11);
                if (PrivacyWebviewActivity.this.f4538f != null) {
                    if (PrivacyWebviewActivity.this.f4538f.getVisibility() != 0) {
                        PrivacyWebviewActivity.this.f4538f.setVisibility(0);
                    }
                    if (i11 > 10) {
                        PrivacyWebviewActivity.this.f4538f.setProgress(i11);
                        PrivacyWebviewActivity.this.f4538f.postInvalidate();
                    }
                }
            }
        });
        this.f4537e.setOnLongClickListener(new View.OnLongClickListener() { // from class: cn.com.chinatelecom.account.sdk.ui.PrivacyWebviewActivity.4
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
        if (this.f4537e.canGoBack()) {
            this.f4537e.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        boolean z11;
        super.onCreate(bundle);
        AuthPageConfig authPageConfigM6072b = C3267d.m6067a().m6072b();
        this.f4534b = authPageConfigM6072b;
        if (authPageConfigM6072b == null) {
            finish();
            return;
        }
        int iM5897o = authPageConfigM6072b.m5897o();
        if (iM5897o == 0) {
            finish();
        }
        this.f4535c = C3267d.m6067a().m6074c();
        setContentView(iM5897o);
        this.f4539g = getIntent().getStringExtra("privacyProtocolUrl");
        String stringExtra = getIntent().getStringExtra("privacyProtocolTitle");
        this.f4540h = stringExtra;
        if (TextUtils.isEmpty(stringExtra)) {
            this.f4540h = CtAuth.CT_PRIVACY_TITLE;
        }
        m6120a();
        m6123d();
        if (this.f4535c != null) {
            m6121b();
            AuthViewConfig authViewConfig = this.f4535c;
            int i11 = authViewConfig.f4339a;
            if (i11 != 0 && (z11 = authViewConfig.f4371b)) {
                C3285e.m6152a(this, i11, z11);
            }
        }
        m6122c();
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
