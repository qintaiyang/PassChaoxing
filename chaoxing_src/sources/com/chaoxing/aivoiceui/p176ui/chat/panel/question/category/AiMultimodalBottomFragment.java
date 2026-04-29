package com.chaoxing.aivoiceui.p176ui.chat.panel.question.category;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.chaoxing.aicore.persistent.guide.AiGuideCategory;
import com.chaoxing.aicore.persistent.guide.AiGuideManager;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.AiChatViewModel;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiMultimodalBottomFragment extends Fragment {

    /* renamed from: j */
    public static final String f16435j = "selected_channel_id";

    /* renamed from: d */
    public ViewPager2 f16436d;

    /* renamed from: e */
    public AiMultimodalBottomPagerAdapter f16437e;

    /* renamed from: f */
    public String f16438f;

    /* renamed from: g */
    public AiChatViewModel f16439g;

    /* renamed from: h */
    public final Observer<AiGuideCategory> f16440h = new C5523a();

    /* renamed from: i */
    public final AiGuideManager.InterfaceC5249a f16441i = new C5524b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.question.category.AiMultimodalBottomFragment$a */
    public class C5523a implements Observer<AiGuideCategory> {
        public C5523a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(AiGuideCategory aiGuideCategory) {
            AiMultimodalBottomFragment.this.m17958n9(aiGuideCategory.getChannelId());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.question.category.AiMultimodalBottomFragment$b */
    public class C5524b extends AiGuideManager.C5250b {
        public C5524b() {
        }

        @Override // com.chaoxing.aicore.persistent.guide.AiGuideManager.C5250b, com.chaoxing.aicore.persistent.guide.AiGuideManager.InterfaceC5249a
        /* renamed from: a */
        public void mo16042a() {
            AiMultimodalBottomFragment.this.m17957l9();
        }
    }

    /* renamed from: m9 */
    public static AiMultimodalBottomFragment m17956m9(String str) {
        AiMultimodalBottomFragment aiMultimodalBottomFragment = new AiMultimodalBottomFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f16435j, str);
        aiMultimodalBottomFragment.setArguments(bundle);
        return aiMultimodalBottomFragment;
    }

    /* renamed from: n9 */
    public final void m17958n9(String str) {
        int iM17962o = this.f16437e.m17962o(str);
        if (iM17962o != -1) {
            this.f16436d.setCurrentItem(iM17962o, false);
        }
    }

    /* renamed from: o9 */
    public final void m17959o9() {
        this.f16436d.setUserInputEnabled(false);
        this.f16436d.setOffscreenPageLimit(1);
        AiMultimodalBottomPagerAdapter aiMultimodalBottomPagerAdapter = new AiMultimodalBottomPagerAdapter(this);
        this.f16437e = aiMultimodalBottomPagerAdapter;
        this.f16436d.setAdapter(aiMultimodalBottomPagerAdapter);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f16436d = (ViewPager2) view.findViewById(C5421R.id.vp_multimodal);
        this.f16439g.m17469m().observe(getViewLifecycleOwner(), this.f16440h);
        AiGuideManager.m16030g().m16032f(getViewLifecycleOwner(), this.f16441i);
        m17955k9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    /* renamed from: k9 */
    private void m17955k9() {
        String string;
        m17959o9();
        if (getArguments() != null) {
            string = getArguments().getString(f16435j);
        } else {
            string = "";
        }
        this.f16438f = string;
        m17957l9();
    }

    /* renamed from: l9 */
    public final void m17957l9() {
        List<AiGuideCategory> listM16033h = AiGuideManager.m16030g().m16033h();
        if (!listM16033h.isEmpty()) {
            this.f16437e.m17963p(listM16033h);
            m17958n9(this.f16438f);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f16439g = (AiChatViewModel) new ViewModelProvider(requireParentFragment()).get(AiChatViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_fragment_multimodal_bottom, viewGroup, false);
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
