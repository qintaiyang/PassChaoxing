package com.cmic.gen.sdk.view;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.C0264s;
import com.cmic.gen.sdk.C25213c;
import com.cmic.gen.sdk.auth.GenAuthnHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.networkbench.agent.impl.instrumentation.NBSWebViewClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.cmic.gen.sdk.view.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DialogC25287d extends Dialog {

    /* renamed from: a */
    private WebView f96221a;

    /* renamed from: b */
    private String f96222b;

    /* renamed from: c */
    private String f96223c;

    /* renamed from: d */
    private LinearLayout f96224d;

    /* renamed from: c */
    private ViewGroup m103442c() {
        View viewFindViewById;
        try {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.f96224d = linearLayout;
            linearLayout.setOrientation(1);
            this.f96224d.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            GenAuthThemeConfig authThemeConfig = GenAuthnHelper.getInstance(getContext()).getAuthThemeConfig();
            int clauseLayoutResID = authThemeConfig.getClauseLayoutResID();
            String str = TextUtils.isEmpty(this.f96223c) ? C25213c.f95769g[authThemeConfig.getAppLanguageType()] : this.f96223c;
            if (authThemeConfig.isGetWebViewTitle()) {
                str = "";
            }
            String str2 = str;
            if (clauseLayoutResID != -1) {
                String clauseLayoutReturnID = authThemeConfig.getClauseLayoutReturnID();
                RelativeLayout relativeLayoutM103449a = C25288e.m103449a(getContext(), getLayoutInflater().inflate(clauseLayoutResID, (ViewGroup) this.f96224d, false), 1118481, C25286c.m103436a(getContext(), clauseLayoutReturnID), str2, null);
                if (!TextUtils.isEmpty(clauseLayoutReturnID) && (viewFindViewById = relativeLayoutM103449a.findViewById(C25286c.m103436a(getContext(), clauseLayoutReturnID))) != null) {
                    viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.cmic.gen.sdk.view.d.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            NBSActionInstrumentation.onClickEventEnter(view);
                            DialogC25287d.this.f96221a.stopLoading();
                            DialogC25287d.this.m103445b();
                            NBSActionInstrumentation.onClickEventExit();
                        }
                    });
                }
                this.f96224d.addView(relativeLayoutM103449a);
            } else {
                this.f96224d.addView(C25288e.m103449a(getContext(), null, 1118481, 2236962, str2, new View.OnClickListener() { // from class: com.cmic.gen.sdk.view.d.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        NBSActionInstrumentation.onClickEventEnter(view);
                        DialogC25287d.this.f96221a.stopLoading();
                        DialogC25287d.this.m103445b();
                        NBSActionInstrumentation.onClickEventExit();
                    }
                }));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return this.f96224d;
    }

    /* renamed from: a */
    public void m103444a() {
        requestWindowFeature(1);
        int i11 = 0;
        getWindow().setFeatureDrawableAlpha(0, 0);
        GenAuthThemeConfig authThemeConfig = GenAuthnHelper.getInstance(getContext()).getAuthThemeConfig();
        int i12 = Build.VERSION.SDK_INT;
        if (authThemeConfig.getStatusBarColor() != 0) {
            getWindow().addFlags(Integer.MIN_VALUE);
            getWindow().clearFlags(67108864);
            getWindow().setStatusBarColor(authThemeConfig.getClauseStatusColor());
            getWindow().setNavigationBarColor(authThemeConfig.getStatusBarColor());
        }
        if (i12 >= 23 && authThemeConfig.isLightColor()) {
            i11 = 8192;
        }
        if (authThemeConfig.isNavHidden()) {
            i11 |= 4098;
        }
        getWindow().getDecorView().setSystemUiVisibility(i11);
        setContentView(m103442c());
    }

    /* renamed from: b */
    public void m103445b() {
        if (this.f96221a.canGoBack()) {
            this.f96221a.goBack();
        } else {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (this.f96224d == null) {
            m103444a();
        }
        if (this.f96221a == null) {
            m103443d();
        }
        super.show();
    }

    public DialogC25287d(Context context, int i11, String str, String str2) {
        super(context, i11);
        try {
            this.f96223c = str;
            this.f96222b = str2;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d */
    private void m103443d() {
        final GenAuthThemeConfig authThemeConfig = GenAuthnHelper.getInstance(getContext()).getAuthThemeConfig();
        WebView webView = new WebView(getContext());
        this.f96221a = webView;
        WebSettings settings = webView.getSettings();
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setSavePassword(false);
        settings.setDomStorageEnabled(authThemeConfig.getWebStorage());
        settings.setJavaScriptEnabled(true);
        this.f96224d.addView(this.f96221a, new LinearLayout.LayoutParams(-1, -1));
        WebView webView2 = this.f96221a;
        NBSWebViewClient nBSWebViewClient = new NBSWebViewClient() { // from class: com.cmic.gen.sdk.view.d.3
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView3, String str) {
                super.onPageFinished(webView3, str);
                if (authThemeConfig.isGetWebViewTitle()) {
                    ((TextView) DialogC25287d.this.f96224d.findViewById(1118481).findViewById(3355443)).setText(DialogC25287d.this.f96221a.getTitle());
                }
            }
        };
        if (!C0264s.m968a(webView2)) {
            webView2.setWebViewClient(nBSWebViewClient);
        } else {
            NBSWebLoadInstrument.setWebViewClient(webView2, nBSWebViewClient);
        }
        WebView webView3 = this.f96221a;
        String str = this.f96222b;
        if (!C0264s.m968a(webView3)) {
            webView3.loadUrl(str);
        } else {
            NBSWebLoadInstrument.loadUrl((View) webView3, str);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        WebView webView = this.f96221a;
        if (webView != null) {
            webView.stopLoading();
        }
    }
}
