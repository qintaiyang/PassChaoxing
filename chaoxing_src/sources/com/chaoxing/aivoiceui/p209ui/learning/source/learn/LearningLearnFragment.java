package com.chaoxing.aivoiceui.p209ui.learning.source.learn;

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
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.learning.source.LearningSourceCategory;
import com.chaoxing.aivoiceui.p209ui.learning.source.LearningSourceViewModel;
import com.chaoxing.aivoiceui.p209ui.learning.source.adapter.LearningSourceAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.InterfaceC37621c;
import org.greenrobot.eventbus.EventBus;
import p006a5.C0094d;
import p710k8.C35285a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningLearnFragment extends AiBaseFragment implements InterfaceC37621c, View.OnClickListener {

    /* renamed from: e */
    public TextView f18677e;

    /* renamed from: f */
    public TextView f18678f;

    /* renamed from: g */
    public SwipeRecyclerView f18679g;

    /* renamed from: h */
    public LearningSourceAdapter f18680h;

    /* renamed from: i */
    public LearningSourceViewModel f18681i;

    /* renamed from: j */
    public LearningSourceCategory f18682j;

    /* renamed from: u9 */
    private void m21855u9() {
        this.f18681i.m21820f(this.f18682j.getRobotId());
    }

    /* renamed from: v9 */
    public static LearningLearnFragment m21856v9(LearningSourceCategory learningSourceCategory) {
        LearningLearnFragment learningLearnFragment = new LearningLearnFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("category", learningSourceCategory);
        learningLearnFragment.setArguments(bundle);
        return learningLearnFragment;
    }

    /* renamed from: w9 */
    private void m21857w9() {
        this.f18681i.m21822h().observe(getViewLifecycleOwner(), new Observer() { // from class: o8.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f140706a.m21860y9((List) obj);
            }
        });
        this.f18681i.m21823i().observe(getViewLifecycleOwner(), new Observer() { // from class: o8.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f140707a.m21861z9(obj);
            }
        });
    }

    /* renamed from: A9 */
    public final void m21859A9() {
        this.f18679g.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f18679g.setOnItemClickListener(this);
        LearningSourceAdapter learningSourceAdapter = new LearningSourceAdapter(this.f18681i.m21821g());
        this.f18680h = learningSourceAdapter;
        this.f18679g.setAdapter(learningSourceAdapter);
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int i11) {
        LearningSource learningSourceM21841n = this.f18680h.m21841n(i11);
        if (this.f18681i.m21832r(learningSourceM21841n)) {
            this.f18681i.m21838x(learningSourceM21841n);
        } else {
            this.f18681i.m21835u(learningSourceM21841n);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f18677e = (TextView) view.findViewById(C5947R.id.tv_prompt);
        this.f18679g = (SwipeRecyclerView) view.findViewById(C5947R.id.rv_source);
        TextView textView = (TextView) view.findViewById(C5947R.id.tv_confirm);
        this.f18678f = textView;
        textView.setOnClickListener(this);
        m21857w9();
        m21854t9();
    }

    /* renamed from: y9 */
    public final void m21860y9(List<LearningSource> list) {
        this.f18680h.m21842o(list);
    }

    /* renamed from: z9 */
    public final void m21861z9(Object obj) {
        this.f18680h.notifyDataSetChanged();
    }

    /* renamed from: s9 */
    private void m21853s9() {
        LearningSource learningSource;
        m21858x9();
        List<LearningSource> listM21821g = this.f18681i.m21821g();
        C35285a c35285a = new C35285a();
        c35285a.f133268a = 2;
        if (!listM21821g.isEmpty()) {
            learningSource = listM21821g.get(0);
        } else {
            learningSource = null;
        }
        c35285a.f133270c = learningSource;
        EventBus.getDefault().post(c35285a);
    }

    /* renamed from: t9 */
    private void m21854t9() {
        LearningSourceCategory learningSourceCategory;
        if (getArguments() != null) {
            learningSourceCategory = (LearningSourceCategory) getArguments().getParcelable("category");
        } else {
            learningSourceCategory = null;
        }
        this.f18682j = learningSourceCategory;
        if (learningSourceCategory == null) {
            learningSourceCategory = new LearningSourceCategory();
        }
        this.f18682j = learningSourceCategory;
        this.f18677e.setText(learningSourceCategory.getPrompt());
        m21859A9();
        m21855u9();
    }

    /* renamed from: x9 */
    private void m21858x9() {
        AiBaseFragment.BackMode backMode;
        if (C0094d.m405e().m19009k().m19057a()) {
            backMode = AiBaseFragment.BackMode.activity_back;
        } else {
            backMode = AiBaseFragment.BackMode.root_fragment_back;
        }
        m20551n9(backMode);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18678f) {
            m21853s9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f18681i = (LearningSourceViewModel) new ViewModelProvider(requireParentFragment()).get(LearningSourceViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_learning_fragment_analysis_learn, viewGroup, false);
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
