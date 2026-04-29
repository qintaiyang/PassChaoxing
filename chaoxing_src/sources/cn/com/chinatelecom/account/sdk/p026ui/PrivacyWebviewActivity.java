package cn.com.chinatelecom.account.sdk.p026ui;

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
import androidx.activity.C0068s;
import cn.com.chinatelecom.account.sdk.AuthPageConfig;
import cn.com.chinatelecom.account.sdk.AuthViewConfig;
import cn.com.chinatelecom.account.sdk.CtAuth;
import cn.com.chinatelecom.account.sdk.p024a.C2671d;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.networkbench.agent.impl.instrumentation.NBSWebViewClient;
import java.lang.reflect.InvocationTargetException;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class PrivacyWebviewActivity extends Activity {

    /* renamed from: a */
    View.OnClickListener f2590a = new View.OnClickListener() { // from class: cn.com.chinatelecom.account.sdk.ui.PrivacyWebviewActivity.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            PrivacyWebviewActivity.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    };

    /* renamed from: b */
    private AuthPageConfig f2591b;

    /* renamed from: c */
    private AuthViewConfig f2592c;

    /* renamed from: d */
    private View f2593d;

    /* renamed from: e */
    private WebView f2594e;

    /* renamed from: f */
    private ProgressBar f2595f;

    /* renamed from: g */
    private String f2596g;

    /* renamed from: h */
    private String f2597h;

    /* renamed from: a */
    private void m2524a() {
        View viewFindViewById = findViewById(this.f2591b.m2302p());
        this.f2593d = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f2590a);
        this.f2594e = (WebView) findViewById(this.f2591b.m2304r());
        this.f2595f = (ProgressBar) findViewById(this.f2591b.m2303q());
    }

    /* renamed from: b */
    private void m2525b() {
        int i2 = this.f2592c.f2424aw;
        if (i2 != 0) {
            View viewFindViewById = findViewById(i2);
            int i3 = this.f2592c.f2430d;
            if (i3 != 0) {
                viewFindViewById.setBackgroundColor(i3);
            }
            AuthViewConfig authViewConfig = this.f2592c;
            int i4 = authViewConfig.f2427az;
            if (i4 != 0 && authViewConfig.f2426ay != 0) {
                View view = this.f2593d;
                if (view instanceof ImageView) {
                    ((ImageView) view).setImageResource(i4);
                }
            }
        }
        int i5 = this.f2592c.f2425ax;
        if (i5 != 0) {
            TextView textView = (TextView) findViewById(i5);
            if (!TextUtils.isEmpty(this.f2597h)) {
                textView.setText(this.f2597h);
            }
            int i6 = this.f2592c.f2435i;
            if (i6 != 0) {
                textView.setTextColor(i6);
            }
            int i7 = this.f2592c.f2436j;
            if (i7 != 0) {
                textView.setTextSize(i7);
            }
        }
    }

    /* renamed from: c */
    private void m2526c() {
        if (TextUtils.isEmpty(this.f2596g)) {
            return;
        }
        WebView webView = this.f2594e;
        String str = this.f2596g;
        if (C0068s.m32a(webView)) {
            NBSWebLoadInstrument.loadUrl(webView, str);
        } else {
            webView.loadUrl(str);
        }
    }

    /* renamed from: d */
    private void m2527d() {
        WebSettings settings = this.f2594e.getSettings();
        settings.setTextZoom(100);
        settings.setAllowFileAccess(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setBuiltInZoomControls(true);
        settings.setSavePassword(false);
        this.f2594e.removeJavascriptInterface("searchBoxJavaBridge_");
        this.f2594e.removeJavascriptInterface("accessibility");
        this.f2594e.removeJavascriptInterface("accessibilityTraversal");
        settings.setJavaScriptEnabled(true);
        WebView webView = this.f2594e;
        NBSWebViewClient nBSWebViewClient = new NBSWebViewClient() { // from class: cn.com.chinatelecom.account.sdk.ui.PrivacyWebviewActivity.2
            public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public void onPageFinished(WebView webView2, String str) {
                if (PrivacyWebviewActivity.this.f2595f != null) {
                    PrivacyWebviewActivity.this.f2595f.setVisibility(4);
                }
                super/*android.webkit.WebViewClient*/.onPageFinished(webView2, str);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public void onReceivedError(WebView webView2, int i2, String str, String str2) {
                super/*android.webkit.WebViewClient*/.onReceivedError(webView2, i2, str, str2);
            }
        };
        if (C0068s.m32a(webView)) {
            NBSWebLoadInstrument.setWebViewClient(webView, nBSWebViewClient);
        } else {
            webView.setWebViewClient(nBSWebViewClient);
        }
        this.f2594e.setWebChromeClient(new WebChromeClient() { // from class: cn.com.chinatelecom.account.sdk.ui.PrivacyWebviewActivity.3
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView2, int i2) {
                super.onProgressChanged(webView2, i2);
                if (PrivacyWebviewActivity.this.f2595f != null) {
                    if (PrivacyWebviewActivity.this.f2595f.getVisibility() != 0) {
                        PrivacyWebviewActivity.this.f2595f.setVisibility(0);
                    }
                    if (i2 > 10) {
                        PrivacyWebviewActivity.this.f2595f.setProgress(i2);
                        PrivacyWebviewActivity.this.f2595f.postInvalidate();
                    }
                }
            }
        });
        this.f2594e.setOnLongClickListener(new View.OnLongClickListener() { // from class: cn.com.chinatelecom.account.sdk.ui.PrivacyWebviewActivity.4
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
        if (this.f2594e.canGoBack()) {
            this.f2594e.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        super.onCreate(bundle);
        AuthPageConfig authPageConfigM2476b = C2671d.m2471a().m2476b();
        this.f2591b = authPageConfigM2476b;
        if (authPageConfigM2476b == null) {
            finish();
            return;
        }
        int iM2301o = authPageConfigM2476b.m2301o();
        if (iM2301o == 0) {
            finish();
        }
        this.f2592c = C2671d.m2471a().m2478c();
        setContentView(iM2301o);
        this.f2596g = getIntent().getStringExtra("privacyProtocolUrl");
        String stringExtra = getIntent().getStringExtra("privacyProtocolTitle");
        this.f2597h = stringExtra;
        if (TextUtils.isEmpty(stringExtra)) {
            this.f2597h = CtAuth.CT_PRIVACY_TITLE;
        }
        m2524a();
        m2527d();
        if (this.f2592c != null) {
            m2525b();
            AuthViewConfig authViewConfig = this.f2592c;
            int i2 = authViewConfig.f2396a;
            if (i2 != 0 && (z = authViewConfig.f2428b)) {
                C2689e.m2556a(this, i2, z);
            }
        }
        m2526c();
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
