package com.chaoxing.aivoiceui.p209ui.web;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.chaoxing.aicore.web.AiWebParams;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.web.view.WebToolbar;
import com.chaoxing.aivoiceui.p209ui.web.webview.ScrollWebView;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import p1042w8.AbstractC41154h;
import p1042w8.C41150d;
import p1042w8.C41151e;
import p1042w8.C41153g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DefaultAiWebFragment extends Fragment implements View.OnClickListener {

    /* renamed from: d */
    public WebToolbar f18893d;

    /* renamed from: e */
    public ScrollWebView f18894e;

    /* renamed from: f */
    public View f18895f;

    /* renamed from: g */
    public View f18896g;

    /* renamed from: h */
    public AiWebParams f18897h;

    /* renamed from: i */
    public final AbstractC41154h f18898i = new C6150a();

    /* renamed from: j */
    public final WebToolbar.InterfaceC6152a f18899j = new C6151b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.web.DefaultAiWebFragment$a */
    public class C6150a extends AbstractC41154h {
        @Override // p1042w8.AbstractC41154h
        /* renamed from: b */
        public boolean mo22167b(WebView webView, String str) {
            return false;
        }

        public C6150a() {
        }

        @Override // p1042w8.AbstractC41154h
        /* renamed from: c */
        public void mo22168c(WebView webView, String str) {
            DefaultAiWebFragment.this.m22160n9();
        }

        @Override // p1042w8.AbstractC41154h
        /* renamed from: d */
        public void mo22169d(WebView webView, String str, Bitmap bitmap) {
            DefaultAiWebFragment.this.m22163s9();
        }

        @Override // p1042w8.AbstractC41154h
        /* renamed from: e */
        public void mo22170e(WebView webView, int i11, String str, String str2) {
            DefaultAiWebFragment.this.m22166t9();
        }

        @Override // p1042w8.AbstractC41154h
        /* renamed from: g */
        public void mo22172g(WebView webView, String str) {
            if (TextUtils.isEmpty(DefaultAiWebFragment.this.f18897h.getTitle())) {
                DefaultAiWebFragment.this.f18893d.setTitle(str);
            }
        }

        @Override // p1042w8.AbstractC41154h
        /* renamed from: f */
        public void mo22171f(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.cancel();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.web.DefaultAiWebFragment$b */
    public class C6151b implements WebToolbar.InterfaceC6152a {
        public C6151b() {
        }

        @Override // com.chaoxing.aivoiceui.p209ui.web.view.WebToolbar.InterfaceC6152a
        /* renamed from: j */
        public void mo22173j() {
            DefaultAiWebFragment.this.getActivity().onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n9 */
    public void m22160n9() {
        this.f18895f.setVisibility(8);
    }

    /* renamed from: r9 */
    public static DefaultAiWebFragment m22162r9(AiWebParams aiWebParams) {
        DefaultAiWebFragment defaultAiWebFragment = new DefaultAiWebFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("web_params", aiWebParams);
        defaultAiWebFragment.setArguments(bundle);
        return defaultAiWebFragment;
    }

    /* renamed from: o9 */
    public final void m22164o9() {
        this.f18896g.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f18893d = (WebToolbar) view.findViewById(C5947R.id.webToolbar);
        this.f18894e = (ScrollWebView) view.findViewById(C5947R.id.webview);
        this.f18895f = view.findViewById(C5947R.id.view_loading);
        this.f18896g = view.findViewById(C5947R.id.rl_reload);
        this.f18893d.setWebToolbarCallback(this.f18899j);
        this.f18896g.setOnClickListener(this);
        m22165q9();
        m22161p9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    /* renamed from: q9 */
    public final void m22165q9() {
        new C41153g().m166505c(this.f18894e, -1);
        C41151e c41151e = new C41151e();
        c41151e.m166502b(this.f18898i);
        C41150d c41150d = new C41150d(getActivity());
        c41150d.m166501e(this.f18898i);
        this.f18894e.setWebViewClient(c41151e);
        this.f18894e.setWebChromeClient(c41150d);
    }

    /* renamed from: t9 */
    public final void m22166t9() {
        this.f18896g.setVisibility(0);
    }

    /* renamed from: p9 */
    private void m22161p9() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f18897h = (AiWebParams) arguments.getParcelable("web_params");
        }
        AiWebParams aiWebParams = this.f18897h;
        if (aiWebParams == null) {
            aiWebParams = new AiWebParams();
        }
        this.f18897h = aiWebParams;
        this.f18893d.setTitle(aiWebParams.getTitle());
        if (this.f18897h.isShowToolbar()) {
            this.f18893d.setVisibility(0);
        } else {
            this.f18893d.setVisibility(8);
        }
        String url = this.f18897h.getUrl();
        ScrollWebView scrollWebView = this.f18894e;
        if (!C0264s.m968a(scrollWebView)) {
            scrollWebView.loadUrl(url);
        } else {
            NBSWebLoadInstrument.loadUrl((View) scrollWebView, url);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s9 */
    public void m22163s9() {
        m22164o9();
        this.f18895f.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18896g) {
            this.f18894e.reload();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_fragment_web_default, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
