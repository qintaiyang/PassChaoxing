package cn.fly.verify.p055ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.C0069s;
import cn.fly.tools.FakeActivity;
import cn.fly.tools.utils.ResHelper;
import cn.fly.verify.C3047ag;
import cn.fly.verify.C3069k;
import cn.fly.verify.C3118v;
import cn.fly.verify.OAuthPageEventCallback;
import cn.fly.verify.datatype.LandUiSettings;
import cn.fly.verify.datatype.UiSettings;
import cn.fly.verify.p055ui.BasePage;
import cn.fly.verify.util.C3100e;
import cn.fly.verify.util.C3107l;
import cn.fly.verify.util.C3110o;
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
    private C3047ag settings;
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
        String strM5360by;
        this.agreementWv = (WebView) findViewByResName("fly_verify_page_agreement_wv");
        this.progressBar = (ProgressBar) findViewByResName("fly_verify_page_progressBar");
        C3047ag c3047ag = this.settings;
        if (c3047ag != null) {
            this.centerTv.setTextColor(c3047ag.m5330bK());
            this.centerTv.setTypeface(this.settings.m5331bL() ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
            this.centerTv.setTextSize(this.settings.m5329bJ());
            this.centerTv.setVisibility(this.settings.m5332bM() ? 8 : 0);
            if (this.privacyType == 0 && !TextUtils.isEmpty(this.settings.m5357bv())) {
                textView = this.centerTv;
                strM5360by = this.settings.m5357bv();
            } else if (this.privacyType == 1 && !TextUtils.isEmpty(this.settings.m5358bw())) {
                textView = this.centerTv;
                strM5360by = this.settings.m5358bw();
            } else if (this.privacyType != 2 || TextUtils.isEmpty(this.settings.m5359bx())) {
                if (this.privacyType == 3 && !TextUtils.isEmpty(this.settings.m5360by())) {
                    textView = this.centerTv;
                    strM5360by = this.settings.m5360by();
                }
                this.leftIv.setScaleType(this.settings.m5328bI());
                this.leftIv.setImageDrawable(this.settings.m5361bz());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ResHelper.dipToPx(this.activity, 50), ResHelper.dipToPx(this.activity, 50));
                layoutParams.width = ResHelper.dipToPx(this.activity, this.settings.m5326bG());
                layoutParams.width = ResHelper.dipToPx(this.activity, this.settings.m5327bH());
                this.leftIv.setLayoutParams(layoutParams);
                this.leftIv.setVisibility(!this.settings.m5325bF() ? 4 : 0);
            } else {
                textView = this.centerTv;
                strM5360by = this.settings.m5359bx();
            }
            textView.setText(strM5360by);
            this.showCustomTitleText = true;
            this.leftIv.setScaleType(this.settings.m5328bI());
            this.leftIv.setImageDrawable(this.settings.m5361bz());
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(ResHelper.dipToPx(this.activity, 50), ResHelper.dipToPx(this.activity, 50));
            layoutParams2.width = ResHelper.dipToPx(this.activity, this.settings.m5326bG());
            layoutParams2.width = ResHelper.dipToPx(this.activity, this.settings.m5327bH());
            this.leftIv.setLayoutParams(layoutParams2);
            this.leftIv.setVisibility(!this.settings.m5325bF() ? 4 : 0);
        }
        if (C3100e.m5759m() >= 11) {
            this.agreementWv.removeJavascriptInterface("searchBoxJavaBridge_");
        }
        this.agreementWv.postDelayed(new Runnable() { // from class: cn.fly.verify.ui.AgreementPage.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                WebView webView = AgreementPage.this.agreementWv;
                String str = AgreementPage.this.url;
                if (!C0069s.m32a(webView)) {
                    webView.loadUrl(str);
                } else {
                    NBSWebLoadInstrument.loadUrl(webView, str);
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
        C3107l.m5793a(new C3100e.a<Boolean>() { // from class: cn.fly.verify.ui.AgreementPage.2
            @Override // cn.fly.verify.util.C3100e.a
            public void onResult(Boolean bool, Throwable th) {
                WebSettings webSettings;
                int i9;
                if (bool.booleanValue()) {
                    webSettings = settings;
                    i9 = 2;
                } else {
                    webSettings = settings;
                    i9 = 1;
                }
                webSettings.setCacheMode(i9);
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
            public void onReceivedSslError(WebView webView2, SslErrorHandler sslErrorHandler, SslError sslError) {
                Toast.makeText(((FakeActivity) AgreementPage.this).activity.getApplicationContext(), ResHelper.getStringRes(((FakeActivity) AgreementPage.this).activity.getApplicationContext(), "fly_verify_page_one_key_login_agreement_ssl_error"), 0).show();
                sslErrorHandler.cancel();
            }

            public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                C3118v.m5856a("shouldOverrideUrlLoading Url: " + str);
                if (C0069s.m32a(webView2)) {
                    NBSWebLoadInstrument.loadUrl(webView2, str);
                    return true;
                }
                webView2.loadUrl(str);
                return true;
            }
        };
        if (C0069s.m32a(webView)) {
            NBSWebLoadInstrument.setWebViewClient(webView, nBSWebViewClient);
        } else {
            webView.setWebViewClient(nBSWebViewClient);
        }
        this.agreementWv.setWebChromeClient(new WebChromeClient() { // from class: cn.fly.verify.ui.AgreementPage.4
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView2, int i9) {
                AgreementPage.this.progressBar.setProgress(i9);
                if (i9 == 100) {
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

    @Override // cn.fly.verify.p055ui.BasePage
    public void onViewCreated(Throwable th) {
        Activity activity = this.activity;
        if (activity == null) {
            return;
        }
        C3047ag c3047agM5836a = C3110o.m5836a(activity.getResources().getConfiguration().orientation);
        this.settings = c3047agM5836a;
        C3110o.m5846b(this.activity, c3047agM5836a);
        C3047ag c3047ag = this.settings;
        if ((c3047ag == null || !c3047ag.m5305as()) && C3100e.m5759m() >= 21) {
            this.activity.getWindow().clearFlags(Integer.MIN_VALUE);
        }
        C3110o.m5845b(this.activity);
        Intent intent = this.activity.getIntent();
        this.url = intent.getStringExtra("extra_agreement_url");
        this.privacyType = intent.getIntExtra("privacyType", -1);
        initView();
    }

    @Override // cn.fly.verify.p055ui.BasePage
    public int getContentViewId() {
        return ResHelper.getLayoutRes(getContext(), "fly_verify_page_agreement");
    }

    @Override // cn.fly.tools.FakeActivity
    public void onDestroy() {
        OAuthPageEventCallback.AgreementPageClosedCallback agreementPageClosedCallback;
        super.onDestroy();
        OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapperM5601h = C3069k.m5587a().m5601h();
        this.wrapper = oAuthPageEventWrapperM5601h;
        if (oAuthPageEventWrapperM5601h != null && (agreementPageClosedCallback = oAuthPageEventWrapperM5601h.agreementPageClosed) != null) {
            agreementPageClosedCallback.handle();
        }
    }

    @Override // cn.fly.verify.p055ui.BasePage
    public void getTitleStyle(BasePage.TitleStyle titleStyle) {
    }
}
