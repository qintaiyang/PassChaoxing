package com.chaoxing.aivoiceui.p209ui.chat;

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
import com.chaoxing.aicommon.utils.C5660e;
import com.chaoxing.aicore.coze.bean.CozeDataModel2;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.AiChatParams;
import com.chaoxing.aivoiceui.p209ui.C5991a;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import com.chaoxing.aivoiceui.p209ui.chat.MultiPlatformChatFragment;
import com.chaoxing.aivoiceui.p209ui.coze.MultiPlatformViewModel;
import com.chaoxing.aivoiceui.p209ui.coze.menu.CozeMenuFragment;
import com.chaoxing.aivoiceui.p209ui.view.AiErrorView;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p539e8.C32738a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MultiPlatformChatFragment extends AiBaseFragment {

    /* renamed from: r */
    public static final String f17815r = "chat_params";

    /* renamed from: e */
    public DrawerLayout f17816e;

    /* renamed from: f */
    public View f17817f;

    /* renamed from: g */
    public AiErrorView f17818g;

    /* renamed from: h */
    public View f17819h;

    /* renamed from: i */
    public RelativeLayout f17820i;

    /* renamed from: j */
    public FrameLayout f17821j;

    /* renamed from: k */
    public View f17822k;

    /* renamed from: l */
    public MultiPlatformViewModel f17823l;

    /* renamed from: m */
    public AiChatParams f17824m = new AiChatParams();

    /* renamed from: n */
    public final DrawerLayout.DrawerListener f17825n = new C6006a();

    /* renamed from: o */
    public final Observer<CozeDataModel2<List<MultiPlatformAgent>>> f17826o = new Observer() { // from class: l7.j0
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            MultiPlatformChatFragment.m20798u9(this.f137925a, (CozeDataModel2) obj);
        }
    };

    /* renamed from: p */
    public final Observer<MultiPlatformAgent> f17827p = new Observer() { // from class: l7.k0
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            MultiPlatformChatFragment.m20797t9(this.f137927a, (MultiPlatformAgent) obj);
        }
    };

    /* renamed from: q */
    public final Observer<Boolean> f17828q = new Observer() { // from class: l7.l0
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            MultiPlatformChatFragment.m20796s9(this.f137929a, (Boolean) obj);
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.MultiPlatformChatFragment$a */
    public class C6006a extends DrawerLayout.SimpleDrawerListener {
        public C6006a() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerClosed(View view) {
            MultiPlatformChatFragment.this.f17819h.setVisibility(4);
            MultiPlatformChatFragment.this.m20553p9(true);
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerOpened(View view) {
            MultiPlatformChatFragment.this.m20553p9(false);
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerSlide(View view, float f11) {
            MultiPlatformChatFragment.this.f17819h.setAlpha(f11);
            MultiPlatformChatFragment.this.f17819h.setVisibility(f11 > 0.0f ? 0 : 4);
            MultiPlatformChatFragment.this.f17820i.setTranslationX((int) (view.getMeasuredWidth() * 0.84f * f11));
        }
    }

    /* renamed from: D9 */
    public static MultiPlatformChatFragment m20788D9(MultiPlatformAgent multiPlatformAgent) {
        return m20789E9(multiPlatformAgent, false);
    }

    /* renamed from: B9 */
    private void m20786B9() {
        this.f17817f.setVisibility(8);
    }

    /* renamed from: F9 */
    public static MultiPlatformChatFragment m20790F9(AiChatParams aiChatParams) {
        MultiPlatformChatFragment multiPlatformChatFragment = new MultiPlatformChatFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("chat_params", aiChatParams);
        multiPlatformChatFragment.setArguments(bundle);
        return multiPlatformChatFragment;
    }

    /* renamed from: G9 */
    private void m20791G9() {
        this.f17823l.m21645e().observe(getViewLifecycleOwner(), this.f17826o);
        this.f17823l.m21649i().observe(getViewLifecycleOwner(), this.f17827p);
        this.f17823l.m21646f().observe(getViewLifecycleOwner(), this.f17828q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I9 */
    public void m20792I9(int i11) {
        if (i11 == 100) {
            m20803A9();
        }
    }

    /* renamed from: L9 */
    private void m20793L9() {
        this.f17817f.setVisibility(0);
    }

    /* renamed from: r9 */
    public static /* synthetic */ void m20795r9(MultiPlatformChatFragment multiPlatformChatFragment) {
        multiPlatformChatFragment.f17820i.measure(0, 0);
        int measuredWidth = multiPlatformChatFragment.f17820i.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = C5660e.m18814a(multiPlatformChatFragment.requireActivity()).getWidth();
        }
        DrawerLayout.LayoutParams layoutParams = (DrawerLayout.LayoutParams) multiPlatformChatFragment.f17821j.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = measuredWidth;
        multiPlatformChatFragment.f17821j.setLayoutParams(layoutParams);
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m20796s9(MultiPlatformChatFragment multiPlatformChatFragment, Boolean bool) {
        if (bool == Boolean.TRUE) {
            multiPlatformChatFragment.m20805J9();
        } else {
            multiPlatformChatFragment.m20811z9();
        }
    }

    /* renamed from: u9 */
    public static /* synthetic */ void m20798u9(MultiPlatformChatFragment multiPlatformChatFragment, CozeDataModel2 cozeDataModel2) {
        if (cozeDataModel2 != null) {
            multiPlatformChatFragment.getClass();
            if (cozeDataModel2.isStatus()) {
                multiPlatformChatFragment.f17823l.m21643c((List) cozeDataModel2.getData());
                return;
            }
        }
        multiPlatformChatFragment.m20786B9();
        multiPlatformChatFragment.f17818g.m22094d(C32738a.m133139a(100), 100);
    }

    /* renamed from: H9 */
    public void m20804H9() {
        this.f17823l.m21642b(1);
    }

    /* renamed from: J9 */
    public void m20805J9() {
        this.f17816e.openDrawer(GravityCompat.START, true);
    }

    /* renamed from: K9 */
    public final void m20806K9() {
        this.f17816e.setDrawerLockMode(1);
        this.f17816e.setScrimColor(0);
        getChildFragmentManager().beginTransaction().replace(C5947R.id.fl_menu, CozeMenuFragment.m21661t9(this.f17824m.getCozeCourse())).commitAllowingStateLoss();
        m20547j9().post(new Runnable() { // from class: l7.h0
            @Override // java.lang.Runnable
            public final void run() {
                MultiPlatformChatFragment.m20795r9(this.f137920a);
            }
        });
    }

    /* renamed from: M9 */
    public final void m20807M9() {
        this.f17822k.setVisibility(8);
        this.f17823l.m21649i().postValue(C5991a.m20577a(this.f17824m.getAgentId()));
    }

    /* renamed from: N9 */
    public final void m20808N9() {
        this.f17824m.setPlatform(AiPlatform.coze);
        getChildFragmentManager().beginTransaction().replace(C5947R.id.fl_platform, CozeChatFragment.m20747Ka(this.f17824m)).commitAllowingStateLoss();
    }

    /* renamed from: O9 */
    public final void m20809O9() {
        this.f17824m.setPlatform(AiPlatform.learning);
        getChildFragmentManager().beginTransaction().replace(C5947R.id.fl_platform, LearningChatFragment.m20774Ja(this.f17824m)).commitAllowingStateLoss();
    }

    /* renamed from: P9 */
    public final void m20810P9() {
        this.f17824m.setPlatform(AiPlatform.robot);
        getChildFragmentManager().beginTransaction().replace(C5947R.id.fl_platform, RobotChatFragment.m20817Ia(this.f17824m)).commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f17816e.removeDrawerListener(this.f17825n);
        super.onDestroyView();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f17816e = (DrawerLayout) view.findViewById(C5947R.id.drawer_container);
        this.f17819h = view.findViewById(C5947R.id.view_overlay);
        this.f17817f = view.findViewById(C5947R.id.view_loading);
        this.f17818g = (AiErrorView) view.findViewById(C5947R.id.view_error);
        this.f17820i = (RelativeLayout) view.findViewById(C5947R.id.rl_container);
        this.f17821j = (FrameLayout) view.findViewById(C5947R.id.fl_menu);
        this.f17822k = view.findViewById(C5947R.id.view_placeholder);
        this.f17816e.addDrawerListener(this.f17825n);
        this.f17818g.setCallback(new AiErrorView.InterfaceC6140a() { // from class: l7.m0
            @Override // com.chaoxing.aivoiceui.p209ui.view.AiErrorView.InterfaceC6140a
            /* renamed from: a */
            public final void mo22096a(int i11) {
                this.f137931a.m20792I9(i11);
            }
        });
        m20791G9();
        m20787C9();
    }

    /* renamed from: z9 */
    public void m20811z9() {
        this.f17822k.setVisibility(8);
        if (this.f17816e.isOpen()) {
            this.f17816e.close();
        }
    }

    /* renamed from: C9 */
    private void m20787C9() {
        AiChatParams aiChatParams;
        if (getArguments() != null) {
            aiChatParams = (AiChatParams) getArguments().getParcelable("chat_params");
        } else {
            aiChatParams = null;
        }
        if (aiChatParams == null) {
            aiChatParams = this.f17824m;
        }
        this.f17824m = aiChatParams;
        m20806K9();
        if (this.f17824m.isShowCozeMenu()) {
            m20803A9();
        } else {
            m20807M9();
        }
    }

    /* renamed from: E9 */
    public static MultiPlatformChatFragment m20789E9(MultiPlatformAgent multiPlatformAgent, boolean z11) {
        C5991a.m20578b(multiPlatformAgent.getAgentId(), multiPlatformAgent);
        AiChatParams aiChatParams = new AiChatParams();
        aiChatParams.setAgentId(multiPlatformAgent.getAgentId());
        aiChatParams.setUseToolbar(z11);
        aiChatParams.setUseGlobalSetting(true);
        aiChatParams.setPlatform(multiPlatformAgent.getPlatform());
        aiChatParams.setCozeCourse(multiPlatformAgent.getCozeCourse());
        return m20790F9(aiChatParams);
    }

    /* renamed from: t9 */
    public static /* synthetic */ void m20797t9(final MultiPlatformChatFragment multiPlatformChatFragment, MultiPlatformAgent multiPlatformAgent) {
        multiPlatformChatFragment.m20786B9();
        if (multiPlatformAgent == null) {
            multiPlatformChatFragment.f17818g.m22095e(C32738a.m133139a(102), 102, false);
            return;
        }
        C5993c.m20588a().mo4015g();
        if (multiPlatformAgent.getPlatform() == AiPlatform.coze) {
            multiPlatformChatFragment.m20808N9();
        } else if (multiPlatformAgent.getPlatform() == AiPlatform.robot) {
            multiPlatformChatFragment.m20810P9();
        } else if (multiPlatformAgent.getPlatform() == AiPlatform.learning) {
            multiPlatformChatFragment.m20809O9();
        }
        multiPlatformChatFragment.m20547j9().postDelayed(new Runnable() { // from class: l7.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.f137922a.m20811z9();
            }
        }, 200L);
    }

    /* renamed from: A9 */
    public final void m20803A9() {
        m20793L9();
        this.f17818g.setVisibility(8);
        if (this.f17824m.getCozeCourse() != null) {
            this.f17823l.m21644d(this.f17824m.getCozeCourse());
        } else {
            this.f17823l.m21645e().postValue(null);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment
    /* renamed from: o9 */
    public void mo20552o9(boolean z11) {
        Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(C5947R.id.fl_platform);
        if ((fragmentFindFragmentById instanceof AiBaseFragment) && fragmentFindFragmentById.isAdded()) {
            ((AiBaseFragment) fragmentFindFragmentById).mo20552o9(z11);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f17823l = (MultiPlatformViewModel) new ViewModelProvider(this).get(MultiPlatformViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_fragment_multi_platform, viewGroup, false);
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
