package com.chaoxing.aivoiceui.p209ui.chat.panel.question.category;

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
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.AiChatViewModel;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiMultimodalBottomFragment extends Fragment {

    /* renamed from: j */
    public static final String f18162j = "selected_channel_id";

    /* renamed from: d */
    public ViewPager2 f18163d;

    /* renamed from: e */
    public AiMultimodalBottomPagerAdapter f18164e;

    /* renamed from: f */
    public String f18165f;

    /* renamed from: g */
    public AiChatViewModel f18166g;

    /* renamed from: h */
    public final Observer<AiGuideCategory> f18167h = new C6049a();

    /* renamed from: i */
    public final AiGuideManager.InterfaceC5775a f18168i = new C6050b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.question.category.AiMultimodalBottomFragment$a */
    public class C6049a implements Observer<AiGuideCategory> {
        public C6049a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(AiGuideCategory aiGuideCategory) {
            AiMultimodalBottomFragment.this.m21209n9(aiGuideCategory.getChannelId());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.question.category.AiMultimodalBottomFragment$b */
    public class C6050b extends AiGuideManager.C5776b {
        public C6050b() {
        }

        @Override // com.chaoxing.aicore.persistent.guide.AiGuideManager.C5776b, com.chaoxing.aicore.persistent.guide.AiGuideManager.InterfaceC5775a
        /* renamed from: a */
        public void mo19302a() {
            AiMultimodalBottomFragment.this.m21208l9();
        }
    }

    /* renamed from: m9 */
    public static AiMultimodalBottomFragment m21207m9(String str) {
        AiMultimodalBottomFragment aiMultimodalBottomFragment = new AiMultimodalBottomFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f18162j, str);
        aiMultimodalBottomFragment.setArguments(bundle);
        return aiMultimodalBottomFragment;
    }

    /* renamed from: n9 */
    public final void m21209n9(String str) {
        int iM21213o = this.f18164e.m21213o(str);
        if (iM21213o != -1) {
            this.f18163d.setCurrentItem(iM21213o, false);
        }
    }

    /* renamed from: o9 */
    public final void m21210o9() {
        this.f18163d.setUserInputEnabled(false);
        this.f18163d.setOffscreenPageLimit(1);
        AiMultimodalBottomPagerAdapter aiMultimodalBottomPagerAdapter = new AiMultimodalBottomPagerAdapter(this);
        this.f18164e = aiMultimodalBottomPagerAdapter;
        this.f18163d.setAdapter(aiMultimodalBottomPagerAdapter);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f18163d = (ViewPager2) view.findViewById(C5947R.id.vp_multimodal);
        this.f18166g.m20728m().observe(getViewLifecycleOwner(), this.f18167h);
        AiGuideManager.m19290g().m19292f(getViewLifecycleOwner(), this.f18168i);
        m21206k9();
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    /* renamed from: k9 */
    private void m21206k9() {
        String string;
        m21210o9();
        if (getArguments() != null) {
            string = getArguments().getString(f18162j);
        } else {
            string = "";
        }
        this.f18165f = string;
        m21208l9();
    }

    /* renamed from: l9 */
    public final void m21208l9() {
        List<AiGuideCategory> listM19293h = AiGuideManager.m19290g().m19293h();
        if (!listM19293h.isEmpty()) {
            this.f18164e.m21214p(listM19293h);
            m21209n9(this.f18165f);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f18166g = (AiChatViewModel) new ViewModelProvider(requireParentFragment()).get(AiChatViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_fragment_multimodal_bottom, viewGroup, false);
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
