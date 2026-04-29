package com.chaoxing.aivoiceui.p176ui.chat;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.aicommon.utils.C5134e;
import com.chaoxing.aicore.coze.bean.CozeDataModel2;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p176ui.AiChatParams;
import com.chaoxing.aivoiceui.p176ui.C5465a;
import com.chaoxing.aivoiceui.p176ui.C5467c;
import com.chaoxing.aivoiceui.p176ui.chat.MultiPlatformChatFragment;
import com.chaoxing.aivoiceui.p176ui.coze.MultiPlatformViewModel;
import com.chaoxing.aivoiceui.p176ui.coze.menu.CozeMenuFragment;
import com.chaoxing.aivoiceui.p176ui.view.AiErrorView;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p198e8.C5804a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MultiPlatformChatFragment extends AiBaseFragment {

    /* renamed from: r */
    public static final String f16088r = "chat_params";

    /* renamed from: e */
    public DrawerLayout f16089e;

    /* renamed from: f */
    public View f16090f;

    /* renamed from: g */
    public AiErrorView f16091g;

    /* renamed from: h */
    public View f16092h;

    /* renamed from: i */
    public RelativeLayout f16093i;

    /* renamed from: j */
    public FrameLayout f16094j;

    /* renamed from: k */
    public View f16095k;

    /* renamed from: l */
    public MultiPlatformViewModel f16096l;

    /* renamed from: m */
    public AiChatParams f16097m = new AiChatParams();

    /* renamed from: n */
    public final DrawerLayout.DrawerListener f16098n = new C5480a();

    /* renamed from: o */
    public final Observer<CozeDataModel2<List<MultiPlatformAgent>>> f16099o = new Observer() { // from class: l7.j0
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            MultiPlatformChatFragment.m17539u9(this.f19047a, (CozeDataModel2) obj);
        }
    };

    /* renamed from: p */
    public final Observer<MultiPlatformAgent> f16100p = new Observer() { // from class: l7.k0
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            MultiPlatformChatFragment.m17538t9(this.f19049a, (MultiPlatformAgent) obj);
        }
    };

    /* renamed from: q */
    public final Observer<Boolean> f16101q = new Observer() { // from class: l7.l0
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            MultiPlatformChatFragment.m17537s9(this.f19051a, (Boolean) obj);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.MultiPlatformChatFragment$a */
    public class C5480a extends DrawerLayout.SimpleDrawerListener {
        public C5480a() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerClosed(View view) {
            MultiPlatformChatFragment.this.f16092h.setVisibility(4);
            MultiPlatformChatFragment.this.m17294p9(true);
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerOpened(View view) {
            MultiPlatformChatFragment.this.m17294p9(false);
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerSlide(View view, float f10) {
            MultiPlatformChatFragment.this.f16092h.setAlpha(f10);
            MultiPlatformChatFragment.this.f16092h.setVisibility(f10 > 0.0f ? 0 : 4);
            MultiPlatformChatFragment.this.f16093i.setTranslationX((int) (view.getMeasuredWidth() * 0.84f * f10));
        }
    }

    /* renamed from: D9 */
    public static MultiPlatformChatFragment m17529D9(MultiPlatformAgent multiPlatformAgent) {
        return m17530E9(multiPlatformAgent, false);
    }

    /* renamed from: B9 */
    private void m17527B9() {
        this.f16090f.setVisibility(8);
    }

    /* renamed from: F9 */
    public static MultiPlatformChatFragment m17531F9(AiChatParams aiChatParams) {
        MultiPlatformChatFragment multiPlatformChatFragment = new MultiPlatformChatFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("chat_params", aiChatParams);
        multiPlatformChatFragment.setArguments(bundle);
        return multiPlatformChatFragment;
    }

    /* renamed from: G9 */
    private void m17532G9() {
        this.f16096l.m18396e().observe(getViewLifecycleOwner(), this.f16099o);
        this.f16096l.m18400i().observe(getViewLifecycleOwner(), this.f16100p);
        this.f16096l.m18397f().observe(getViewLifecycleOwner(), this.f16101q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I9 */
    public void m17533I9(int i9) {
        if (i9 == 100) {
            m17544A9();
        }
    }

    /* renamed from: L9 */
    private void m17534L9() {
        this.f16090f.setVisibility(0);
    }

    /* renamed from: r9 */
    public static /* synthetic */ void m17536r9(MultiPlatformChatFragment multiPlatformChatFragment) {
        multiPlatformChatFragment.f16093i.measure(0, 0);
        int measuredWidth = multiPlatformChatFragment.f16093i.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = C5134e.m15544a(multiPlatformChatFragment.requireActivity()).getWidth();
        }
        DrawerLayout.LayoutParams layoutParams = (DrawerLayout.LayoutParams) multiPlatformChatFragment.f16094j.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = measuredWidth;
        multiPlatformChatFragment.f16094j.setLayoutParams(layoutParams);
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m17537s9(MultiPlatformChatFragment multiPlatformChatFragment, Boolean bool) {
        if (bool == Boolean.TRUE) {
            multiPlatformChatFragment.m17546J9();
        } else {
            multiPlatformChatFragment.m17552z9();
        }
    }

    /* renamed from: u9 */
    public static /* synthetic */ void m17539u9(MultiPlatformChatFragment multiPlatformChatFragment, CozeDataModel2 cozeDataModel2) {
        if (cozeDataModel2 != null) {
            multiPlatformChatFragment.getClass();
            if (cozeDataModel2.isStatus()) {
                multiPlatformChatFragment.f16096l.m18394c((List) cozeDataModel2.getData());
                return;
            }
        }
        multiPlatformChatFragment.m17527B9();
        multiPlatformChatFragment.f16091g.m18855d(C5804a.m19555a(100), 100);
    }

    /* renamed from: H9 */
    public void m17545H9() {
        this.f16096l.m18393b(1);
    }

    /* renamed from: J9 */
    public void m17546J9() {
        this.f16089e.openDrawer(GravityCompat.START, true);
    }

    /* renamed from: K9 */
    public final void m17547K9() {
        this.f16089e.setDrawerLockMode(1);
        this.f16089e.setScrimColor(0);
        getChildFragmentManager().beginTransaction().replace(C5421R.id.fl_menu, CozeMenuFragment.m18412t9(this.f16097m.getCozeCourse())).commitAllowingStateLoss();
        m17288j9().post(new Runnable() { // from class: l7.h0
            @Override // java.lang.Runnable
            public final void run() {
                MultiPlatformChatFragment.m17536r9(this.f19042a);
            }
        });
    }

    /* renamed from: M9 */
    public final void m17548M9() {
        this.f16095k.setVisibility(8);
        this.f16096l.m18400i().postValue(C5465a.m17318a(this.f16097m.getAgentId()));
    }

    /* renamed from: N9 */
    public final void m17549N9() {
        this.f16097m.setPlatform(AiPlatform.coze);
        getChildFragmentManager().beginTransaction().replace(C5421R.id.fl_platform, CozeChatFragment.m17488Ka(this.f16097m)).commitAllowingStateLoss();
    }

    /* renamed from: O9 */
    public final void m17550O9() {
        this.f16097m.setPlatform(AiPlatform.learning);
        getChildFragmentManager().beginTransaction().replace(C5421R.id.fl_platform, LearningChatFragment.m17515Ja(this.f16097m)).commitAllowingStateLoss();
    }

    /* renamed from: P9 */
    public final void m17551P9() {
        this.f16097m.setPlatform(AiPlatform.robot);
        getChildFragmentManager().beginTransaction().replace(C5421R.id.fl_platform, RobotChatFragment.m17558Ia(this.f16097m)).commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f16089e.removeDrawerListener(this.f16098n);
        super.onDestroyView();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f16089e = (DrawerLayout) view.findViewById(C5421R.id.drawer_container);
        this.f16092h = view.findViewById(C5421R.id.view_overlay);
        this.f16090f = view.findViewById(C5421R.id.view_loading);
        this.f16091g = (AiErrorView) view.findViewById(C5421R.id.view_error);
        this.f16093i = (RelativeLayout) view.findViewById(C5421R.id.rl_container);
        this.f16094j = (FrameLayout) view.findViewById(C5421R.id.fl_menu);
        this.f16095k = view.findViewById(C5421R.id.view_placeholder);
        this.f16089e.addDrawerListener(this.f16098n);
        this.f16091g.setCallback(new AiErrorView.InterfaceC5614a() { // from class: l7.m0
            @Override // com.chaoxing.aivoiceui.p176ui.view.AiErrorView.InterfaceC5614a
            /* renamed from: a */
            public final void mo18857a(int i9) {
                this.f19053a.m17533I9(i9);
            }
        });
        m17532G9();
        m17528C9();
    }

    /* renamed from: z9 */
    public void m17552z9() {
        this.f16095k.setVisibility(8);
        if (this.f16089e.isOpen()) {
            this.f16089e.close();
        }
    }

    /* renamed from: C9 */
    private void m17528C9() {
        AiChatParams aiChatParams;
        if (getArguments() != null) {
            aiChatParams = (AiChatParams) getArguments().getParcelable("chat_params");
        } else {
            aiChatParams = null;
        }
        if (aiChatParams == null) {
            aiChatParams = this.f16097m;
        }
        this.f16097m = aiChatParams;
        m17547K9();
        if (this.f16097m.isShowCozeMenu()) {
            m17544A9();
        } else {
            m17548M9();
        }
    }

    /* renamed from: E9 */
    public static MultiPlatformChatFragment m17530E9(MultiPlatformAgent multiPlatformAgent, boolean z9) {
        C5465a.m17319b(multiPlatformAgent.getAgentId(), multiPlatformAgent);
        AiChatParams aiChatParams = new AiChatParams();
        aiChatParams.setAgentId(multiPlatformAgent.getAgentId());
        aiChatParams.setUseToolbar(z9);
        aiChatParams.setUseGlobalSetting(true);
        aiChatParams.setPlatform(multiPlatformAgent.getPlatform());
        aiChatParams.setCozeCourse(multiPlatformAgent.getCozeCourse());
        return m17531F9(aiChatParams);
    }

    /* renamed from: t9 */
    public static /* synthetic */ void m17538t9(final MultiPlatformChatFragment multiPlatformChatFragment, MultiPlatformAgent multiPlatformAgent) {
        multiPlatformChatFragment.m17527B9();
        if (multiPlatformAgent == null) {
            multiPlatformChatFragment.f16091g.m18856e(C5804a.m19555a(102), 102, false);
            return;
        }
        C5467c.m17329a().mo1978g();
        if (multiPlatformAgent.getPlatform() == AiPlatform.coze) {
            multiPlatformChatFragment.m17549N9();
        } else if (multiPlatformAgent.getPlatform() == AiPlatform.robot) {
            multiPlatformChatFragment.m17551P9();
        } else if (multiPlatformAgent.getPlatform() == AiPlatform.learning) {
            multiPlatformChatFragment.m17550O9();
        }
        multiPlatformChatFragment.m17288j9().postDelayed(new Runnable() { // from class: l7.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.f19044a.m17552z9();
            }
        }, 200L);
    }

    /* renamed from: A9 */
    public final void m17544A9() {
        m17534L9();
        this.f16091g.setVisibility(8);
        if (this.f16097m.getCozeCourse() != null) {
            this.f16096l.m18395d(this.f16097m.getCozeCourse());
        } else {
            this.f16096l.m18396e().postValue(null);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment
    /* renamed from: o9 */
    public void mo17293o9(boolean z9) {
        Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(C5421R.id.fl_platform);
        if ((fragmentFindFragmentById instanceof AiBaseFragment) && fragmentFindFragmentById.isAdded()) {
            ((AiBaseFragment) fragmentFindFragmentById).mo17293o9(z9);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f16096l = (MultiPlatformViewModel) new ViewModelProvider(this).get(MultiPlatformViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_fragment_multi_platform, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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
