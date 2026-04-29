package com.chaoxing.aivoiceui.p176ui.chat.panel.question.category;

import a5.a;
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
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.image.AiPhotoQAActivity;
import com.chaoxing.aivoiceui.p176ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment;
import com.chaoxing.aivoiceui.p176ui.chat.AiChatViewModel;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import m30.c;
import p277m5.C6233a;
import p324q7.InterfaceC6707l;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiMultimodalChannelFragment extends AiBaseFragment implements InterfaceC6707l {

    /* renamed from: e */
    public SwipeRecyclerView f16445e;

    /* renamed from: f */
    public AiGuideCategoryAdapter f16446f;

    /* renamed from: g */
    public RecyclerView.LayoutManager f16447g;

    /* renamed from: h */
    public AiChatViewModel f16448h;

    /* renamed from: i */
    public DeepThinkView f16449i;

    /* renamed from: j */
    public final AiGuideManager.InterfaceC5249a f16450j = new C5525a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.question.category.AiMultimodalChannelFragment$a */
    public class C5525a extends AiGuideManager.C5250b {
        public C5525a() {
        }

        @Override // com.chaoxing.aicore.persistent.guide.AiGuideManager.C5250b, com.chaoxing.aicore.persistent.guide.AiGuideManager.InterfaceC5249a
        /* renamed from: a */
        public void mo16042a() {
            AiMultimodalChannelFragment.this.f16446f.m17948r(AiGuideManager.m16030g().m16033h());
            AiMultimodalChannelFragment aiMultimodalChannelFragment = AiMultimodalChannelFragment.this;
            AiBaseChatFragment aiBaseChatFragment = (AiBaseChatFragment) aiMultimodalChannelFragment.m17287i9(aiMultimodalChannelFragment.getParentFragment(), AiBaseChatFragment.class);
            if (aiBaseChatFragment != null) {
                aiBaseChatFragment.m17418ka(AiChannelVisible.anim_show);
            }
        }
    }

    @Override // p324q7.InterfaceC6707l
    public void close() {
        setCurrentItem(-1);
    }

    /* renamed from: s9 */
    public static AiMultimodalChannelFragment m17966s9() {
        return new AiMultimodalChannelFragment();
    }

    private void setCurrentItem(int i9) {
        this.f16446f.m17949s(i9);
        if (i9 != -1) {
            this.f16447g.smoothScrollToPosition(this.f16445e, new RecyclerView.State(), i9);
        }
    }

    /* renamed from: a */
    public void m17967a(View view, int i9) {
        AiGuideCategory aiGuideCategoryM17946o = this.f16446f.m17946o(i9);
        if (aiGuideCategoryM17946o == null) {
            return;
        }
        setCurrentItem(i9);
        if (!aiGuideCategoryM17946o.isSelected()) {
            this.f16448h.m17450B(aiGuideCategoryM17946o);
            return;
        }
        a.b(getContext(), aiGuideCategoryM17946o.getChannelId());
        if (TextUtils.equals(aiGuideCategoryM17946o.getChannelId(), "10")) {
            AiPhotoQAActivity.m17035U4(getContext());
        } else if (TextUtils.equals(aiGuideCategoryM17946o.getItemType(), "web")) {
            C7910b.m26178b().mo26173w(getContext(), aiGuideCategoryM17946o.getTitle(), aiGuideCategoryM17946o.getUrl());
        } else {
            this.f16448h.m17450B(aiGuideCategoryM17946o);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        SwipeRecyclerView swipeRecyclerViewFindViewById = view.findViewById(C5421R.id.rv_multimodal_channel);
        this.f16445e = swipeRecyclerViewFindViewById;
        swipeRecyclerViewFindViewById.setOnItemClickListener(new c() { // from class: t7.a
            /* renamed from: a */
            public final void m24479a(View view2, int i9) {
                this.f22820a.m17967a(view2, i9);
            }
        });
        AiGuideManager.m16030g().m16032f(getViewLifecycleOwner(), this.f16450j);
        m17965r9();
    }

    /* renamed from: t9 */
    public final void m17968t9() {
        DeepThinkView deepThinkView = new DeepThinkView(getContext());
        this.f16449i = deepThinkView;
        deepThinkView.setDeepSeekState(C6233a.m20726c());
    }

    /* renamed from: u9 */
    public final void m17969u9() {
        this.f16445e.setHorizontalScrollBarEnabled(false);
        this.f16445e.c(this.f16449i);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        this.f16447g = linearLayoutManager;
        this.f16445e.setLayoutManager(linearLayoutManager);
        AiGuideCategoryAdapter aiGuideCategoryAdapter = new AiGuideCategoryAdapter();
        this.f16446f = aiGuideCategoryAdapter;
        this.f16445e.setAdapter(aiGuideCategoryAdapter);
    }

    /* renamed from: r9 */
    private void m17965r9() {
        m17968t9();
        m17969u9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f16448h = (AiChatViewModel) new ViewModelProvider(requireParentFragment()).get(AiChatViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_fragment_multimodal_channel, viewGroup, false);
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

    @Override // p324q7.InterfaceC6707l
    public void open() {
    }
}
