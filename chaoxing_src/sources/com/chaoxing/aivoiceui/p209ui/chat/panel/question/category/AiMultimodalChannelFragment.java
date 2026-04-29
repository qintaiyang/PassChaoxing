package com.chaoxing.aivoiceui.p209ui.chat.panel.question.category;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.persistent.guide.AiGuideCategory;
import com.chaoxing.aicore.persistent.guide.AiGuideManager;
import com.chaoxing.aicore.platform.star.multimodal.AiChannelVisible;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.image.AiPhotoQAActivity;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment;
import com.chaoxing.aivoiceui.p209ui.chat.AiChatViewModel;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import m30.InterfaceC37621c;
import p006a5.C0091a;
import p1147z6.C41879b;
import p760m5.C37656a;
import p876q7.InterfaceC39238l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiMultimodalChannelFragment extends AiBaseFragment implements InterfaceC39238l {

    /* renamed from: e */
    public SwipeRecyclerView f18172e;

    /* renamed from: f */
    public AiGuideCategoryAdapter f18173f;

    /* renamed from: g */
    public RecyclerView.LayoutManager f18174g;

    /* renamed from: h */
    public AiChatViewModel f18175h;

    /* renamed from: i */
    public DeepThinkView f18176i;

    /* renamed from: j */
    public final AiGuideManager.InterfaceC5775a f18177j = new C6051a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.question.category.AiMultimodalChannelFragment$a */
    public class C6051a extends AiGuideManager.C5776b {
        public C6051a() {
        }

        @Override // com.chaoxing.aicore.persistent.guide.AiGuideManager.C5776b, com.chaoxing.aicore.persistent.guide.AiGuideManager.InterfaceC5775a
        /* renamed from: a */
        public void mo19302a() {
            AiMultimodalChannelFragment.this.f18173f.m21199r(AiGuideManager.m19290g().m19293h());
            AiMultimodalChannelFragment aiMultimodalChannelFragment = AiMultimodalChannelFragment.this;
            AiBaseChatFragment aiBaseChatFragment = (AiBaseChatFragment) aiMultimodalChannelFragment.m20546i9(aiMultimodalChannelFragment.getParentFragment(), AiBaseChatFragment.class);
            if (aiBaseChatFragment != null) {
                aiBaseChatFragment.m20677ka(AiChannelVisible.anim_show);
            }
        }
    }

    @Override // p876q7.InterfaceC39238l
    public void close() {
        setCurrentItem(-1);
    }

    /* renamed from: s9 */
    public static AiMultimodalChannelFragment m21217s9() {
        return new AiMultimodalChannelFragment();
    }

    private void setCurrentItem(int i11) {
        this.f18173f.m21200s(i11);
        if (i11 != -1) {
            this.f18174g.smoothScrollToPosition(this.f18172e, new RecyclerView.State(), i11);
        }
    }

    /* renamed from: a */
    public void m21218a(View view, int i11) {
        AiGuideCategory aiGuideCategoryM21197o = this.f18173f.m21197o(i11);
        if (aiGuideCategoryM21197o == null) {
            return;
        }
        setCurrentItem(i11);
        if (!aiGuideCategoryM21197o.isSelected()) {
            this.f18175h.m20709B(aiGuideCategoryM21197o);
            return;
        }
        C0091a.m353b(getContext(), aiGuideCategoryM21197o.getChannelId());
        if (TextUtils.equals(aiGuideCategoryM21197o.getChannelId(), "10")) {
            AiPhotoQAActivity.m20294U4(getContext());
        } else if (TextUtils.equals(aiGuideCategoryM21197o.getItemType(), "web")) {
            C41879b.m169325b().mo91651w(getContext(), aiGuideCategoryM21197o.getTitle(), aiGuideCategoryM21197o.getUrl());
        } else {
            this.f18175h.m20709B(aiGuideCategoryM21197o);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) view.findViewById(C5947R.id.rv_multimodal_channel);
        this.f18172e = swipeRecyclerView;
        swipeRecyclerView.setOnItemClickListener(new InterfaceC37621c() { // from class: t7.a
            @Override // m30.InterfaceC37621c
            /* renamed from: a */
            public final void mo20919a(View view2, int i11) {
                this.f146511a.m21218a(view2, i11);
            }
        });
        AiGuideManager.m19290g().m19292f(getViewLifecycleOwner(), this.f18177j);
        m21216r9();
    }

    /* renamed from: t9 */
    public final void m21219t9() {
        DeepThinkView deepThinkView = new DeepThinkView(getContext());
        this.f18176i = deepThinkView;
        deepThinkView.setDeepSeekState(C37656a.m154719c());
    }

    /* renamed from: u9 */
    public final void m21220u9() {
        this.f18172e.setHorizontalScrollBarEnabled(false);
        this.f18172e.m131410c(this.f18176i);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        this.f18174g = linearLayoutManager;
        this.f18172e.setLayoutManager(linearLayoutManager);
        AiGuideCategoryAdapter aiGuideCategoryAdapter = new AiGuideCategoryAdapter();
        this.f18173f = aiGuideCategoryAdapter;
        this.f18172e.setAdapter(aiGuideCategoryAdapter);
    }

    /* renamed from: r9 */
    private void m21216r9() {
        m21219t9();
        m21220u9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f18175h = (AiChatViewModel) new ViewModelProvider(requireParentFragment()).get(AiChatViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_fragment_multimodal_channel, viewGroup, false);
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

    @Override // p876q7.InterfaceC39238l
    public void open() {
    }
}
