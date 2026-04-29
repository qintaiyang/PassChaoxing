package com.chaoxing.aivoiceui.p209ui.web;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.chaoxing.aicore.web.AiWebParams;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.view.AiToolbar;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p006a5.C0094d;
import p1147z6.C41879b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiWebFragment extends AiBaseFragment {

    /* renamed from: e */
    public AiToolbar f18891e;

    /* renamed from: f */
    public ImageView f18892f;

    /* renamed from: s9 */
    public static AiWebFragment m22151s9(AiWebParams aiWebParams) {
        AiWebFragment aiWebFragment = new AiWebFragment();
        Bundle bundle = new Bundle();
        bundle.putString("title", aiWebParams.getTitle());
        bundle.putString("url", aiWebParams.getUrl());
        aiWebFragment.setArguments(bundle);
        return aiWebFragment;
    }

    /* renamed from: t9 */
    private void m22152t9() {
        m20551n9(AiBaseFragment.BackMode.root_fragment_back);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f18891e = (AiToolbar) view.findViewById(C5947R.id.toolbar);
        this.f18892f = (ImageView) view.findViewById(C5947R.id.iv_color_bg);
        this.f18891e.setCallback(new AiToolbar.InterfaceC6143a() { // from class: v8.a
            @Override // com.chaoxing.aivoiceui.p209ui.view.AiToolbar.InterfaceC6143a
            /* renamed from: a */
            public final void mo22104a(AiToolbar aiToolbar, View view2) {
                this.f148302a.m22153u9(aiToolbar, view2);
            }
        });
        m22150r9();
    }

    /* renamed from: r9 */
    private void m22150r9() {
        int i11;
        String string;
        String string2;
        boolean zM19057a = C0094d.m405e().m19009k().m19057a();
        ImageView imageView = this.f18892f;
        if (zM19057a) {
            i11 = 8;
        } else {
            i11 = 0;
        }
        imageView.setVisibility(i11);
        if (getArguments() != null) {
            string = getArguments().getString("title");
            string2 = getArguments().getString("url");
        } else {
            string = "";
            string2 = "";
        }
        this.f18891e.setTitle(string);
        AiWebParams aiWebParams = new AiWebParams();
        aiWebParams.setUrl(string2);
        aiWebParams.setShowToolbar(false);
        Fragment fragmentMo91609A = C41879b.m169325b().mo91609A(getContext(), aiWebParams);
        if (fragmentMo91609A == null) {
            fragmentMo91609A = DefaultAiWebFragment.m22162r9(aiWebParams);
        }
        getChildFragmentManager().beginTransaction().replace(C5947R.id.fl_container, fragmentMo91609A).commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u9 */
    public void m22153u9(AiToolbar aiToolbar, View view) {
        if (view == aiToolbar.getBackView()) {
            m22152t9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_fragment_web, viewGroup, false);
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
