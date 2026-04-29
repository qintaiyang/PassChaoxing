package com.chaoxing.aivoiceui.p209ui.learning.clazz;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chaoxing.aicommon.utils.C5664i;
import com.chaoxing.aicore.platform.learning.model.LearningClazz;
import com.chaoxing.aicore.request.model.AiDataModel;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.learning.clazz.LearningClazzSearchView;
import com.chaoxing.aivoiceui.p209ui.view.AiToolbar;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import m30.InterfaceC37621c;
import org.greenrobot.eventbus.EventBus;
import p006a5.C0094d;
import p710k8.C35285a;
import p876q7.C39232f;
import p876q7.C39234h;
import p876q7.InterfaceC39233g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningClazzFragment extends AiBaseFragment implements View.OnClickListener, InterfaceC37621c, LearningClazzSearchView.InterfaceC6113a {

    /* renamed from: e */
    public AiToolbar f18586e;

    /* renamed from: f */
    public ImageView f18587f;

    /* renamed from: g */
    public LearningClazzSearchView f18588g;

    /* renamed from: h */
    public SwipeRecyclerView f18589h;

    /* renamed from: i */
    public TextView f18590i;

    /* renamed from: j */
    public LearningClazzAdapter f18591j;

    /* renamed from: k */
    public C39232f f18592k;

    /* renamed from: l */
    public LearningClazzViewModel f18593l;

    /* renamed from: m */
    public String f18594m;

    /* renamed from: n */
    public final InterfaceC39233g f18595n = new C6112a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.clazz.LearningClazzFragment$a */
    public class C6112a extends C39234h {
        public C6112a() {
        }

        @Override // p876q7.C39234h, p876q7.InterfaceC39233g
        /* renamed from: d */
        public void mo21743d(boolean z11) {
            LearningClazzFragment.this.f18588g.m21748d(false);
        }

        @Override // p876q7.C39234h, p876q7.InterfaceC39233g
        /* renamed from: e */
        public void mo21744e(int i11, boolean z11) {
            LearningClazzFragment.this.f18588g.m21748d(true);
        }
    }

    /* renamed from: C9 */
    private void m21728C9() {
        this.f18586e.setTitle(getString(C5947R.string.cxai_analyze_clazz));
        boolean zM19057a = C0094d.m405e().m19009k().m19057a();
        this.f18586e.getTagView().setVisibility(zM19057a ? 8 : 0);
        this.f18587f.setVisibility(zM19057a ? 8 : 0);
    }

    /* renamed from: v9 */
    private void m21734v9() {
        this.f18593l.m21750b(this.f18594m);
    }

    /* renamed from: w9 */
    public static LearningClazzFragment m21735w9(String str) {
        LearningClazzFragment learningClazzFragment = new LearningClazzFragment();
        Bundle bundle = new Bundle();
        bundle.putString("robotId", str);
        learningClazzFragment.setArguments(bundle);
        return learningClazzFragment;
    }

    /* renamed from: x9 */
    private void m21736x9() {
        this.f18593l.m21751c().observe(getViewLifecycleOwner(), new Observer() { // from class: j8.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f132580a.m21742z9((List) obj);
            }
        });
        this.f18593l.m21754f().observe(getViewLifecycleOwner(), new Observer() { // from class: j8.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f132581a.m21738A9((AiDataModel) obj);
            }
        });
    }

    /* renamed from: D9 */
    public final void m21739D9() {
        RecyclerView.ItemAnimator itemAnimator = this.f18589h.getItemAnimator();
        if (itemAnimator instanceof SimpleItemAnimator) {
            itemAnimator.setAddDuration(0L);
            itemAnimator.setChangeDuration(0L);
            itemAnimator.setMoveDuration(0L);
            itemAnimator.setRemoveDuration(0L);
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        }
        this.f18589h.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f18589h.setOnItemClickListener(this);
        LearningClazzAdapter learningClazzAdapter = new LearningClazzAdapter(this.f18593l.m21753e());
        this.f18591j = learningClazzAdapter;
        this.f18589h.setAdapter(learningClazzAdapter);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.learning.clazz.LearningClazzSearchView.InterfaceC6113a
    /* renamed from: K6 */
    public void mo21740K6() {
        List<LearningClazz> listM21752d = this.f18593l.m21752d();
        this.f18591j.m21726r("");
        this.f18591j.m21725q(listM21752d);
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int i11) {
        LearningClazz learningClazzM21722n = this.f18591j.m21722n(i11);
        if (this.f18593l.m21755g(learningClazzM21722n)) {
            this.f18593l.m21758j(learningClazzM21722n);
        } else {
            this.f18593l.m21757i(learningClazzM21722n);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f18586e = (AiToolbar) view.findViewById(C5947R.id.toolbar);
        this.f18588g = (LearningClazzSearchView) view.findViewById(C5947R.id.view_search);
        this.f18589h = (SwipeRecyclerView) view.findViewById(C5947R.id.rv_clazz);
        this.f18590i = (TextView) view.findViewById(C5947R.id.tv_confirm);
        this.f18587f = (ImageView) view.findViewById(C5947R.id.iv_color_bg);
        this.f18586e.setCallback(new AiToolbar.InterfaceC6143a() { // from class: j8.d
            @Override // com.chaoxing.aivoiceui.p209ui.view.AiToolbar.InterfaceC6143a
            /* renamed from: a */
            public final void mo22104a(AiToolbar aiToolbar, View view2) {
                this.f132582a.m21727B9(aiToolbar, view2);
            }
        });
        this.f18590i.setOnClickListener(this);
        this.f18588g.setCallback(this);
        if (C0094d.m405e().m19009k().m19057a()) {
            this.f18592k = new C39232f(requireContext(), requireView());
        } else {
            this.f18592k = new C39232f(requireContext(), m20548k9());
        }
        this.f18592k.m159669o(this.f18595n);
        m21736x9();
        m21733u9();
    }

    /* renamed from: z9 */
    public final void m21742z9(List<LearningClazz> list) {
        this.f18591j.m21725q(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B9 */
    public void m21727B9(AiToolbar aiToolbar, View view) {
        if (view == aiToolbar.getBackView()) {
            m21737y9();
        }
    }

    /* renamed from: u9 */
    private void m21733u9() {
        String string;
        if (getArguments() != null) {
            string = getArguments().getString("robotId");
        } else {
            string = null;
        }
        this.f18594m = string;
        m21728C9();
        m21739D9();
        m21734v9();
    }

    /* renamed from: y9 */
    private void m21737y9() {
        AiBaseFragment.BackMode backMode;
        if (C0094d.m405e().m19009k().m19057a()) {
            backMode = AiBaseFragment.BackMode.activity_back;
        } else {
            backMode = AiBaseFragment.BackMode.root_fragment_back;
        }
        m20551n9(backMode);
    }

    /* renamed from: A9 */
    public final void m21738A9(AiDataModel<LearningClazz> aiDataModel) {
        if (aiDataModel.getResult() != 1) {
            C5664i.m18857k(requireContext(), aiDataModel.getErrorMsg()).m18874s();
            return;
        }
        int iM21723o = this.f18591j.m21723o(aiDataModel.getData());
        if (iM21723o >= 0) {
            this.f18591j.notifyItemChanged(iM21723o);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.learning.clazz.LearningClazzSearchView.InterfaceC6113a
    /* renamed from: m7 */
    public void mo21741m7(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f18591j.m21725q(new ArrayList());
        } else {
            this.f18591j.m21726r(str);
            this.f18593l.m21756h(str);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18590i) {
            m21737y9();
            C35285a c35285a = new C35285a();
            c35285a.f133268a = 1;
            c35285a.f133269b = new ArrayList(this.f18593l.m21753e());
            EventBus.getDefault().post(c35285a);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f18593l = (LearningClazzViewModel) new ViewModelProvider(this).get(LearningClazzViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_learning_fragment_analysis_clazz, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f18592k.m159668n(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f18592k.m159668n(true);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
