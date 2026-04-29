package com.chaoxing.aivoiceui.p176ui.web;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import androidx.activity.C0069s;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.chaoxing.aicore.web.AiWebParams;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.web.view.WebToolbar;
import com.chaoxing.aivoiceui.p176ui.web.webview.ScrollWebView;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import p386w8.AbstractC7705h;
import p386w8.C7701d;
import p386w8.C7702e;
import p386w8.C7704g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DefaultAiWebFragment extends Fragment implements View.OnClickListener {

    /* renamed from: d */
    public WebToolbar f17166d;

    /* renamed from: e */
    public ScrollWebView f17167e;

    /* renamed from: f */
    public View f17168f;

    /* renamed from: g */
    public View f17169g;

    /* renamed from: h */
    public AiWebParams f17170h;

    /* renamed from: i */
    public final AbstractC7705h f17171i = new C5624a();

    /* renamed from: j */
    public final WebToolbar.InterfaceC5626a f17172j = new C5625b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.web.DefaultAiWebFragment$a */
    public class C5624a extends AbstractC7705h {
        @Override // p386w8.AbstractC7705h
        /* renamed from: b */
        public boolean mo18928b(WebView webView, String str) {
            return false;
        }

        public C5624a() {
        }

        @Override // p386w8.AbstractC7705h
        /* renamed from: c */
        public void mo18929c(WebView webView, String str) {
            DefaultAiWebFragment.this.m18921n9();
        }

        @Override // p386w8.AbstractC7705h
        /* renamed from: d */
        public void mo18930d(WebView webView, String str, Bitmap bitmap) {
            DefaultAiWebFragment.this.m18924s9();
        }

        @Override // p386w8.AbstractC7705h
        /* renamed from: e */
        public void mo18931e(WebView webView, int i9, String str, String str2) {
            DefaultAiWebFragment.this.m18927t9();
        }

        @Override // p386w8.AbstractC7705h
        /* renamed from: g */
        public void mo18933g(WebView webView, String str) {
            if (TextUtils.isEmpty(DefaultAiWebFragment.this.f17170h.getTitle())) {
                DefaultAiWebFragment.this.f17166d.setTitle(str);
            }
        }

        @Override // p386w8.AbstractC7705h
        /* renamed from: f */
        public void mo18932f(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            sslErrorHandler.cancel();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.web.DefaultAiWebFragment$b */
    public class C5625b implements WebToolbar.InterfaceC5626a {
        public C5625b() {
        }

        @Override // com.chaoxing.aivoiceui.p176ui.web.view.WebToolbar.InterfaceC5626a
        /* renamed from: j */
        public void mo18934j() {
            DefaultAiWebFragment.this.getActivity().onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n9 */
    public void m18921n9() {
        this.f17168f.setVisibility(8);
    }

    /* renamed from: r9 */
    public static DefaultAiWebFragment m18923r9(AiWebParams aiWebParams) {
        DefaultAiWebFragment defaultAiWebFragment = new DefaultAiWebFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("web_params", aiWebParams);
        defaultAiWebFragment.setArguments(bundle);
        return defaultAiWebFragment;
    }

    /* renamed from: o9 */
    public final void m18925o9() {
        this.f17169g.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f17166d = (WebToolbar) view.findViewById(C5421R.id.webToolbar);
        this.f17167e = (ScrollWebView) view.findViewById(C5421R.id.webview);
        this.f17168f = view.findViewById(C5421R.id.view_loading);
        this.f17169g = view.findViewById(C5421R.id.rl_reload);
        this.f17166d.setWebToolbarCallback(this.f17172j);
        this.f17169g.setOnClickListener(this);
        m18926q9();
        m18922p9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.webkit.WebViewClient, w8.e] */
    /* renamed from: q9 */
    public final void m18926q9() {
        new C7704g().m25207c(this.f17167e, -1);
        ?? c7702e = new C7702e();
        c7702e.m25204b(this.f17171i);
        C7701d c7701d = new C7701d(getActivity());
        c7701d.m25203e(this.f17171i);
        this.f17167e.setWebViewClient(c7702e);
        this.f17167e.setWebChromeClient(c7701d);
    }

    /* renamed from: t9 */
    public final void m18927t9() {
        this.f17169g.setVisibility(0);
    }

    /* renamed from: p9 */
    private void m18922p9() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f17170h = (AiWebParams) arguments.getParcelable("web_params");
        }
        AiWebParams aiWebParams = this.f17170h;
        if (aiWebParams == null) {
            aiWebParams = new AiWebParams();
        }
        this.f17170h = aiWebParams;
        this.f17166d.setTitle(aiWebParams.getTitle());
        if (this.f17170h.isShowToolbar()) {
            this.f17166d.setVisibility(0);
        } else {
            this.f17166d.setVisibility(8);
        }
        String url = this.f17170h.getUrl();
        ScrollWebView scrollWebView = this.f17167e;
        if (!C0069s.m32a(scrollWebView)) {
            scrollWebView.loadUrl(url);
        } else {
            NBSWebLoadInstrument.loadUrl(scrollWebView, url);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s9 */
    public void m18924s9() {
        m18925o9();
        this.f17168f.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f17169g) {
            this.f17167e.reload();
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
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_fragment_web_default, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z9) {
        super.onHiddenChanged(z9);
        FragmentTrackHelper.trackOnHiddenChanged(this, z9);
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
    public void setUserVisibleHint(boolean z9) {
        super.setUserVisibleHint(z9);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z9);
    }
}
