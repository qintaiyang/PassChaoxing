package com.chaoxing.aivoiceui.p176ui.learning.clazz;

import a5.d;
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
import com.chaoxing.aicommon.utils.C5138i;
import com.chaoxing.aicore.platform.learning.model.LearningClazz;
import com.chaoxing.aicore.request.model.AiDataModel;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p176ui.learning.clazz.LearningClazzSearchView;
import com.chaoxing.aivoiceui.p176ui.view.AiToolbar;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import m30.c;
import org.greenrobot.eventbus.EventBus;
import p260k8.C6108a;
import p324q7.C6701f;
import p324q7.C6703h;
import p324q7.InterfaceC6702g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningClazzFragment extends AiBaseFragment implements View.OnClickListener, c, LearningClazzSearchView.InterfaceC5587a {

    /* renamed from: e */
    public AiToolbar f16859e;

    /* renamed from: f */
    public ImageView f16860f;

    /* renamed from: g */
    public LearningClazzSearchView f16861g;

    /* renamed from: h */
    public SwipeRecyclerView f16862h;

    /* renamed from: i */
    public TextView f16863i;

    /* renamed from: j */
    public LearningClazzAdapter f16864j;

    /* renamed from: k */
    public C6701f f16865k;

    /* renamed from: l */
    public LearningClazzViewModel f16866l;

    /* renamed from: m */
    public String f16867m;

    /* renamed from: n */
    public final InterfaceC6702g f16868n = new C5586a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.learning.clazz.LearningClazzFragment$a */
    public class C5586a extends C6703h {
        public C5586a() {
        }

        @Override // p324q7.C6703h, p324q7.InterfaceC6702g
        /* renamed from: d */
        public void mo18495d(boolean z9) {
            LearningClazzFragment.this.f16861g.m18500d(false);
        }

        @Override // p324q7.C6703h, p324q7.InterfaceC6702g
        /* renamed from: e */
        public void mo18496e(int i9, boolean z9) {
            LearningClazzFragment.this.f16861g.m18500d(true);
        }
    }

    /* renamed from: C9 */
    private void m18479C9() {
        this.f16859e.setTitle(getString(C5421R.string.cxai_analyze_clazz));
        boolean zM15797a = d.e().m15749k().m15797a();
        this.f16859e.getTagView().setVisibility(zM15797a ? 8 : 0);
        this.f16860f.setVisibility(zM15797a ? 8 : 0);
    }

    /* renamed from: v9 */
    private void m18485v9() {
        this.f16866l.m18502b(this.f16867m);
    }

    /* renamed from: w9 */
    public static LearningClazzFragment m18486w9(String str) {
        LearningClazzFragment learningClazzFragment = new LearningClazzFragment();
        Bundle bundle = new Bundle();
        bundle.putString("robotId", str);
        learningClazzFragment.setArguments(bundle);
        return learningClazzFragment;
    }

    /* renamed from: x9 */
    private void m18487x9() {
        this.f16866l.m18503c().observe(getViewLifecycleOwner(), new Observer() { // from class: j8.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f18833a.m18494z9((List) obj);
            }
        });
        this.f16866l.m18506f().observe(getViewLifecycleOwner(), new Observer() { // from class: j8.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f18834a.m18489A9((AiDataModel) obj);
            }
        });
    }

    /* renamed from: D9 */
    public final void m18490D9() {
        RecyclerView.ItemAnimator itemAnimator = this.f16862h.getItemAnimator();
        if (itemAnimator instanceof SimpleItemAnimator) {
            itemAnimator.setAddDuration(0L);
            itemAnimator.setChangeDuration(0L);
            itemAnimator.setMoveDuration(0L);
            itemAnimator.setRemoveDuration(0L);
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        }
        this.f16862h.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f16862h.setOnItemClickListener(this);
        LearningClazzAdapter learningClazzAdapter = new LearningClazzAdapter(this.f16866l.m18505e());
        this.f16864j = learningClazzAdapter;
        this.f16862h.setAdapter(learningClazzAdapter);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.learning.clazz.LearningClazzSearchView.InterfaceC5587a
    /* renamed from: K6 */
    public void mo18491K6() {
        List<LearningClazz> listM18504d = this.f16866l.m18504d();
        this.f16864j.m18477r("");
        this.f16864j.m18476q(listM18504d);
    }

    /* renamed from: a */
    public void m18492a(View view, int i9) {
        LearningClazz learningClazzM18473n = this.f16864j.m18473n(i9);
        if (this.f16866l.m18507g(learningClazzM18473n)) {
            this.f16866l.m18510j(learningClazzM18473n);
        } else {
            this.f16866l.m18509i(learningClazzM18473n);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f16859e = (AiToolbar) view.findViewById(C5421R.id.toolbar);
        this.f16861g = (LearningClazzSearchView) view.findViewById(C5421R.id.view_search);
        this.f16862h = view.findViewById(C5421R.id.rv_clazz);
        this.f16863i = (TextView) view.findViewById(C5421R.id.tv_confirm);
        this.f16860f = (ImageView) view.findViewById(C5421R.id.iv_color_bg);
        this.f16859e.setCallback(new AiToolbar.InterfaceC5617a() { // from class: j8.d
            @Override // com.chaoxing.aivoiceui.p176ui.view.AiToolbar.InterfaceC5617a
            /* renamed from: a */
            public final void mo18865a(AiToolbar aiToolbar, View view2) {
                this.f18835a.m18478B9(aiToolbar, view2);
            }
        });
        this.f16863i.setOnClickListener(this);
        this.f16861g.setCallback(this);
        if (d.e().m15749k().m15797a()) {
            this.f16865k = new C6701f(requireContext(), requireView());
        } else {
            this.f16865k = new C6701f(requireContext(), m17289k9());
        }
        this.f16865k.m22119o(this.f16868n);
        m18487x9();
        m18484u9();
    }

    /* renamed from: z9 */
    public final void m18494z9(List<LearningClazz> list) {
        this.f16864j.m18476q(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B9 */
    public void m18478B9(AiToolbar aiToolbar, View view) {
        if (view == aiToolbar.getBackView()) {
            m18488y9();
        }
    }

    /* renamed from: u9 */
    private void m18484u9() {
        String string;
        if (getArguments() != null) {
            string = getArguments().getString("robotId");
        } else {
            string = null;
        }
        this.f16867m = string;
        m18479C9();
        m18490D9();
        m18485v9();
    }

    /* renamed from: y9 */
    private void m18488y9() {
        AiBaseFragment.BackMode backMode;
        if (d.e().m15749k().m15797a()) {
            backMode = AiBaseFragment.BackMode.activity_back;
        } else {
            backMode = AiBaseFragment.BackMode.root_fragment_back;
        }
        m17292n9(backMode);
    }

    /* renamed from: A9 */
    public final void m18489A9(AiDataModel<LearningClazz> aiDataModel) {
        if (aiDataModel.getResult() != 1) {
            C5138i.m15597k(requireContext(), aiDataModel.getErrorMsg()).m15614s();
            return;
        }
        int iM18474o = this.f16864j.m18474o(aiDataModel.getData());
        if (iM18474o >= 0) {
            this.f16864j.notifyItemChanged(iM18474o);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.learning.clazz.LearningClazzSearchView.InterfaceC5587a
    /* renamed from: m7 */
    public void mo18493m7(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f16864j.m18476q(new ArrayList());
        } else {
            this.f16864j.m18477r(str);
            this.f16866l.m18508h(str);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16863i) {
            m18488y9();
            C6108a c6108a = new C6108a();
            c6108a.f18878a = 1;
            c6108a.f18879b = new ArrayList(this.f16866l.m18505e());
            EventBus.getDefault().post(c6108a);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f16866l = (LearningClazzViewModel) new ViewModelProvider(this).get(LearningClazzViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_learning_fragment_analysis_clazz, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f16865k.m22118n(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f16865k.m22118n(true);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
