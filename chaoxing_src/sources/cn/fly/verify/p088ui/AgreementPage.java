package cn.fly.verify.p088ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.http.SslError;
import android.text.TextUtils;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.C0264s;
import cn.fly.tools.FakeActivity;
import cn.fly.tools.utils.ResHelper;
import cn.fly.verify.C3563ag;
import cn.fly.verify.C3585k;
import cn.fly.verify.C3634v;
import cn.fly.verify.OAuthPageEventCallback;
import cn.fly.verify.datatype.LandUiSettings;
import cn.fly.verify.datatype.UiSettings;
import cn.fly.verify.p088ui.BasePage;
import cn.fly.verify.util.C3616e;
import cn.fly.verify.util.C3623l;
import cn.fly.verify.util.C3626o;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.networkbench.agent.impl.instrumentation.NBSWebViewClient;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AgreementPage extends BasePage {
    private static final String TAG = "AgreementPage";
    private WebView agreementWv;
    private LandUiSettings landUiSettings;
    private int privacyType;
    private ProgressBar progressBar;
    private C3563ag settings;
    private boolean showCustomTitleText = false;
    private String title;
    private UiSettings uiSettings;
    private String url;
    private OAuthPageEventCallback.OAuthPageEventWrapper wrapper;

    /* JADX WARN: Removed duplicated region for block: B:35:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void initView() {
        TextView textView;
        String strM8651by;
        this.agreementWv = (WebView) findViewByResName("fly_verify_page_agreement_wv");
        this.progressBar = (ProgressBar) findViewByResName("fly_verify_page_progressBar");
        C3563ag c3563ag = this.settings;
        if (c3563ag != null) {
            this.centerTv.setTextColor(c3563ag.m8621bK());
            this.centerTv.setTypeface(this.settings.m8622bL() ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            this.centerTv.setTextSize(this.settings.m8620bJ());
            this.centerTv.setVisibility(this.settings.m8623bM() ? 8 : 0);
            if (this.privacyType == 0 && !TextUtils.isEmpty(this.settings.m8648bv())) {
                textView = this.centerTv;
                strM8651by = this.settings.m8648bv();
            } else if (this.privacyType == 1 && !TextUtils.isEmpty(this.settings.m8649bw())) {
                textView = this.centerTv;
                strM8651by = this.settings.m8649bw();
            } else if (this.privacyType != 2 || TextUtils.isEmpty(this.settings.m8650bx())) {
                if (this.privacyType == 3 && !TextUtils.isEmpty(this.settings.m8651by())) {
                    textView = this.centerTv;
                    strM8651by = this.settings.m8651by();
                }
                this.leftIv.setScaleType(this.settings.m8619bI());
                this.leftIv.setImageDrawable(this.settings.m8652bz());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ResHelper.dipToPx(this.activity, 50), ResHelper.dipToPx(this.activity, 50));
                layoutParams.width = ResHelper.dipToPx(this.activity, this.settings.m8617bG());
                layoutParams.width = ResHelper.dipToPx(this.activity, this.settings.m8618bH());
                this.leftIv.setLayoutParams(layoutParams);
                this.leftIv.setVisibility(!this.settings.m8616bF() ? 4 : 0);
            } else {
                textView = this.centerTv;
                strM8651by = this.settings.m8650bx();
            }
            textView.setText(strM8651by);
            this.showCustomTitleText = true;
            this.leftIv.setScaleType(this.settings.m8619bI());
            this.leftIv.setImageDrawable(this.settings.m8652bz());
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(ResHelper.dipToPx(this.activity, 50), ResHelper.dipToPx(this.activity, 50));
            layoutParams2.width = ResHelper.dipToPx(this.activity, this.settings.m8617bG());
            layoutParams2.width = ResHelper.dipToPx(this.activity, this.settings.m8618bH());
            this.leftIv.setLayoutParams(layoutParams2);
            this.leftIv.setVisibility(!this.settings.m8616bF() ? 4 : 0);
        }
        if (C3616e.m9050m() >= 11) {
            this.agreementWv.removeJavascriptInterface("searchBoxJavaBridge_");
        }
        this.agreementWv.postDelayed(new Runnable() { // from class: cn.fly.verify.ui.AgreementPage.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                WebView webView = AgreementPage.this.agreementWv;
                String str = AgreementPage.this.url;
                if (!C0264s.m968a(webView)) {
                    webView.loadUrl(str);
                } else {
                    NBSWebLoadInstrument.loadUrl((View) webView, str);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 500L);
        final WebSettings settings = this.agreementWv.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        C3623l.m9084a(new C3616e.a<Boolean>() { // from class: cn.fly.verify.ui.AgreementPage.2
            @Override // cn.fly.verify.util.C3616e.a
            public void onResult(Boolean bool, Throwable th2) {
                WebSettings webSettings;
                int i11;
                if (bool.booleanValue()) {
                    webSettings = settings;
                    i11 = 2;
                } else {
                    webSettings = settings;
                    i11 = 1;
                }
                webSettings.setCacheMode(i11);
            }
        });
        settings.setAllowFileAccess(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setDefaultTextEncodingName("utf-8");
        settings.setDomStorageEnabled(true);
        settings.setSavePassword(false);
        WebView webView = this.agreementWv;
        NBSWebViewClient nBSWebViewClient = new NBSWebViewClient() { // from class: cn.fly.verify.ui.AgreementPage.3
            @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView2, SslErrorHandler sslErrorHandler, SslError sslError) {
                Toast.makeText(((FakeActivity) AgreementPage.this).activity.getApplicationContext(), ResHelper.getStringRes(((FakeActivity) AgreementPage.this).activity.getApplicationContext(), "fly_verify_page_one_key_login_agreement_ssl_error"), 0).show();
                sslErrorHandler.cancel();
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                C3634v.m9147a("shouldOverrideUrlLoading Url: " + str);
                if (C0264s.m968a(webView2)) {
                    NBSWebLoadInstrument.loadUrl((View) webView2, str);
                    return true;
                }
                webView2.loadUrl(str);
                return true;
            }
        };
        if (C0264s.m968a(webView)) {
            NBSWebLoadInstrument.setWebViewClient(webView, nBSWebViewClient);
        } else {
            webView.setWebViewClient(nBSWebViewClient);
        }
        this.agreementWv.setWebChromeClient(new WebChromeClient() { // from class: cn.fly.verify.ui.AgreementPage.4
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView2, int i11) {
                AgreementPage.this.progressBar.setProgress(i11);
                if (i11 == 100) {
                    AgreementPage.this.progressBar.setVisibility(8);
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView2, String str) {
                super.onReceivedTitle(webView2, str);
                if (!AgreementPage.this.showCustomTitleText) {
                    AgreementPage.this.centerTv.setText(str);
                }
            }
        });
    }

    @Override // cn.fly.verify.p088ui.BasePage
    public void onViewCreated(Throwable th2) {
        Activity activity = this.activity;
        if (activity == null) {
            return;
        }
        C3563ag c3563agM9127a = C3626o.m9127a(activity.getResources().getConfiguration().orientation);
        this.settings = c3563agM9127a;
        C3626o.m9137b(this.activity, c3563agM9127a);
        C3563ag c3563ag = this.settings;
        if ((c3563ag == null || !c3563ag.m8596as()) && C3616e.m9050m() >= 21) {
            this.activity.getWindow().clearFlags(Integer.MIN_VALUE);
        }
        C3626o.m9136b(this.activity);
        Intent intent = this.activity.getIntent();
        this.url = intent.getStringExtra("extra_agreement_url");
        this.privacyType = intent.getIntExtra("privacyType", -1);
        initView();
    }

    @Override // cn.fly.verify.p088ui.BasePage
    public int getContentViewId() {
        return ResHelper.getLayoutRes(getContext(), "fly_verify_page_agreement");
    }

    @Override // cn.fly.tools.FakeActivity
    public void onDestroy() {
        OAuthPageEventCallback.AgreementPageClosedCallback agreementPageClosedCallback;
        super.onDestroy();
        OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapperM8892h = C3585k.m8878a().m8892h();
        this.wrapper = oAuthPageEventWrapperM8892h;
        if (oAuthPageEventWrapperM8892h != null && (agreementPageClosedCallback = oAuthPageEventWrapperM8892h.agreementPageClosed) != null) {
            agreementPageClosedCallback.handle();
        }
    }

    @Override // cn.fly.verify.p088ui.BasePage
    public void getTitleStyle(BasePage.TitleStyle titleStyle) {
    }
}
