package com.chaoxing.aivoiceui.p176ui.web;

import a5.d;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.alipay.sdk.widget.C3978d;
import com.chaoxing.aicore.web.AiWebParams;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p176ui.view.AiToolbar;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiWebFragment extends AiBaseFragment {

    /* renamed from: e */
    public AiToolbar f17164e;

    /* renamed from: f */
    public ImageView f17165f;

    /* renamed from: s9 */
    public static AiWebFragment m18912s9(AiWebParams aiWebParams) {
        AiWebFragment aiWebFragment = new AiWebFragment();
        Bundle bundle = new Bundle();
        bundle.putString(C3978d.f8041v, aiWebParams.getTitle());
        bundle.putString("url", aiWebParams.getUrl());
        aiWebFragment.setArguments(bundle);
        return aiWebFragment;
    }

    /* renamed from: t9 */
    private void m18913t9() {
        m17292n9(AiBaseFragment.BackMode.root_fragment_back);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f17164e = (AiToolbar) view.findViewById(C5421R.id.toolbar);
        this.f17165f = (ImageView) view.findViewById(C5421R.id.iv_color_bg);
        this.f17164e.setCallback(new AiToolbar.InterfaceC5617a() { // from class: v8.a
            @Override // com.chaoxing.aivoiceui.p176ui.view.AiToolbar.InterfaceC5617a
            /* renamed from: a */
            public final void mo18865a(AiToolbar aiToolbar, View view2) {
                this.f23155a.m18914u9(aiToolbar, view2);
            }
        });
        m18911r9();
    }

    /* renamed from: r9 */
    private void m18911r9() {
        int i9;
        String string;
        String string2;
        boolean zM15797a = d.e().m15749k().m15797a();
        ImageView imageView = this.f17165f;
        if (zM15797a) {
            i9 = 8;
        } else {
            i9 = 0;
        }
        imageView.setVisibility(i9);
        if (getArguments() != null) {
            string = getArguments().getString(C3978d.f8041v);
            string2 = getArguments().getString("url");
        } else {
            string = "";
            string2 = "";
        }
        this.f17164e.setTitle(string);
        AiWebParams aiWebParams = new AiWebParams();
        aiWebParams.setUrl(string2);
        aiWebParams.setShowToolbar(false);
        Fragment fragmentMo26133A = C7910b.m26178b().mo26133A(getContext(), aiWebParams);
        if (fragmentMo26133A == null) {
            fragmentMo26133A = DefaultAiWebFragment.m18923r9(aiWebParams);
        }
        getChildFragmentManager().beginTransaction().replace(C5421R.id.fl_container, fragmentMo26133A).commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u9 */
    public void m18914u9(AiToolbar aiToolbar, View view) {
        if (view == aiToolbar.getBackView()) {
            m18913t9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_fragment_web, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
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
}
