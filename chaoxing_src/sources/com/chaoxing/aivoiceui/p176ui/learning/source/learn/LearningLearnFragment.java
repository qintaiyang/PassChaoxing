package com.chaoxing.aivoiceui.p176ui.learning.source.learn;

import a5.d;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.aicore.platform.learning.model.LearningSource;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p176ui.learning.source.LearningSourceCategory;
import com.chaoxing.aivoiceui.p176ui.learning.source.LearningSourceViewModel;
import com.chaoxing.aivoiceui.p176ui.learning.source.adapter.LearningSourceAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.c;
import org.greenrobot.eventbus.EventBus;
import p260k8.C6108a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningLearnFragment extends AiBaseFragment implements c, View.OnClickListener {

    /* renamed from: e */
    public TextView f16950e;

    /* renamed from: f */
    public TextView f16951f;

    /* renamed from: g */
    public SwipeRecyclerView f16952g;

    /* renamed from: h */
    public LearningSourceAdapter f16953h;

    /* renamed from: i */
    public LearningSourceViewModel f16954i;

    /* renamed from: j */
    public LearningSourceCategory f16955j;

    /* renamed from: u9 */
    private void m18609u9() {
        this.f16954i.m18574f(this.f16955j.getRobotId());
    }

    /* renamed from: v9 */
    public static LearningLearnFragment m18610v9(LearningSourceCategory learningSourceCategory) {
        LearningLearnFragment learningLearnFragment = new LearningLearnFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("category", learningSourceCategory);
        learningLearnFragment.setArguments(bundle);
        return learningLearnFragment;
    }

    /* renamed from: w9 */
    private void m18611w9() {
        this.f16954i.m18576h().observe(getViewLifecycleOwner(), new Observer() { // from class: o8.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f19558a.m18615y9((List) obj);
            }
        });
        this.f16954i.m18577i().observe(getViewLifecycleOwner(), new Observer() { // from class: o8.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f19559a.m18616z9(obj);
            }
        });
    }

    /* renamed from: A9 */
    public final void m18613A9() {
        this.f16952g.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f16952g.setOnItemClickListener(this);
        LearningSourceAdapter learningSourceAdapter = new LearningSourceAdapter(this.f16954i.m18575g());
        this.f16953h = learningSourceAdapter;
        this.f16952g.setAdapter(learningSourceAdapter);
    }

    /* renamed from: a */
    public void m18614a(View view, int i9) {
        LearningSource learningSourceM18595n = this.f16953h.m18595n(i9);
        if (this.f16954i.m18586r(learningSourceM18595n)) {
            this.f16954i.m18592x(learningSourceM18595n);
        } else {
            this.f16954i.m18589u(learningSourceM18595n);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f16950e = (TextView) view.findViewById(C5421R.id.tv_prompt);
        this.f16952g = view.findViewById(C5421R.id.rv_source);
        TextView textView = (TextView) view.findViewById(C5421R.id.tv_confirm);
        this.f16951f = textView;
        textView.setOnClickListener(this);
        m18611w9();
        m18608t9();
    }

    /* renamed from: y9 */
    public final void m18615y9(List<LearningSource> list) {
        this.f16953h.m18596o(list);
    }

    /* renamed from: z9 */
    public final void m18616z9(Object obj) {
        this.f16953h.notifyDataSetChanged();
    }

    /* renamed from: s9 */
    private void m18607s9() {
        LearningSource learningSource;
        m18612x9();
        List<LearningSource> listM18575g = this.f16954i.m18575g();
        C6108a c6108a = new C6108a();
        c6108a.f18878a = 2;
        if (!listM18575g.isEmpty()) {
            learningSource = listM18575g.get(0);
        } else {
            learningSource = null;
        }
        c6108a.f18880c = learningSource;
        EventBus.getDefault().post(c6108a);
    }

    /* renamed from: t9 */
    private void m18608t9() {
        LearningSourceCategory learningSourceCategory;
        if (getArguments() != null) {
            learningSourceCategory = (LearningSourceCategory) getArguments().getParcelable("category");
        } else {
            learningSourceCategory = null;
        }
        this.f16955j = learningSourceCategory;
        if (learningSourceCategory == null) {
            learningSourceCategory = new LearningSourceCategory();
        }
        this.f16955j = learningSourceCategory;
        this.f16950e.setText(learningSourceCategory.getPrompt());
        m18613A9();
        m18609u9();
    }

    /* renamed from: x9 */
    private void m18612x9() {
        AiBaseFragment.BackMode backMode;
        if (d.e().m15749k().m15797a()) {
            backMode = AiBaseFragment.BackMode.activity_back;
        } else {
            backMode = AiBaseFragment.BackMode.root_fragment_back;
        }
        m17292n9(backMode);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16951f) {
            m18607s9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f16954i = (LearningSourceViewModel) new ViewModelProvider(requireParentFragment()).get(LearningSourceViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_learning_fragment_analysis_learn, viewGroup, false);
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
