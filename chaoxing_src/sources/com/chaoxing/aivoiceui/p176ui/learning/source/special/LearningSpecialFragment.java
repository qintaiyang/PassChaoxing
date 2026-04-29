package com.chaoxing.aivoiceui.p176ui.learning.source.special;

import a5.d;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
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
public class LearningSpecialFragment extends AiBaseFragment implements c, View.OnClickListener {

    /* renamed from: e */
    public TextView f16956e;

    /* renamed from: f */
    public TextView f16957f;

    /* renamed from: g */
    public SwipeRecyclerView f16958g;

    /* renamed from: h */
    public LearningSourceAdapter f16959h;

    /* renamed from: i */
    public LearningSourceViewModel f16960i;

    /* renamed from: j */
    public LearningSourceCategory f16961j;

    /* renamed from: k */
    public Fragment f16962k;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A9 */
    public void m18617A9(List<LearningSource> list) {
        this.f16959h.m18596o(list);
        m18627C9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B9 */
    public void m18618B9(Object obj) {
        this.f16959h.notifyDataSetChanged();
        m18627C9();
    }

    /* renamed from: D9 */
    private void m18619D9() {
        this.f16958g.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f16958g.setOnItemClickListener(this);
        LearningSourceAdapter learningSourceAdapter = new LearningSourceAdapter(this.f16960i.m18582n());
        this.f16959h = learningSourceAdapter;
        this.f16958g.setAdapter(learningSourceAdapter);
    }

    /* renamed from: w9 */
    private void m18623w9() {
        this.f16960i.m18581m(this.f16961j.getRobotId());
    }

    /* renamed from: x9 */
    public static LearningSpecialFragment m18624x9(LearningSourceCategory learningSourceCategory) {
        LearningSpecialFragment learningSpecialFragment = new LearningSpecialFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("category", learningSourceCategory);
        learningSpecialFragment.setArguments(bundle);
        return learningSpecialFragment;
    }

    /* renamed from: y9 */
    private void m18625y9() {
        this.f16960i.m18583o().observe(getViewLifecycleOwner(), new Observer() { // from class: p8.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f20008a.m18617A9((List) obj);
            }
        });
        this.f16960i.m18577i().observe(getViewLifecycleOwner(), new Observer() { // from class: p8.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f20009a.m18618B9(obj);
            }
        });
    }

    /* renamed from: C9 */
    public final void m18627C9() {
        this.f16957f.setText(getString(!this.f16960i.m18582n().isEmpty() ? C5421R.string.cxai_next_step : C5421R.string.cxai_yes));
    }

    /* renamed from: a */
    public void m18628a(View view, int i9) {
        LearningSource learningSourceM18595n = this.f16959h.m18595n(i9);
        if (this.f16960i.m18588t(learningSourceM18595n)) {
            this.f16960i.m18593y(learningSourceM18595n);
        } else {
            this.f16960i.m18590v(learningSourceM18595n);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f16956e = (TextView) view.findViewById(C5421R.id.tv_prompt);
        this.f16958g = view.findViewById(C5421R.id.rv_source);
        TextView textView = (TextView) view.findViewById(C5421R.id.tv_next);
        this.f16957f = textView;
        textView.setOnClickListener(this);
        m18625y9();
        m18622v9();
    }

    /* renamed from: s9 */
    public final void m18629s9() {
        if (this.f16960i.m18575g().isEmpty()) {
            m18626z9();
            C6108a c6108a = new C6108a();
            c6108a.f18878a = 3;
            c6108a.f18881d = null;
            EventBus.getDefault().post(c6108a);
        }
    }

    /* renamed from: t9 */
    public void m18630t9() {
        List<LearningSource> listM18582n = this.f16960i.m18582n();
        if (listM18582n.isEmpty()) {
            return;
        }
        LearningSource learningSource = listM18582n.get(0);
        if (TextUtils.equals(learningSource.getDataSourceType(), "34")) {
            this.f16962k = LearningSpecialTopicListFragment.m18653w9(this.f16961j.getRobotId(), learningSource);
        } else {
            this.f16962k = LearningSpecialListFragment.m18639w9(this.f16961j.getRobotId(), learningSource);
        }
        getChildFragmentManager().beginTransaction().replace(C5421R.id.fl_next, this.f16962k).commitAllowingStateLoss();
    }

    /* renamed from: u9 */
    public void m18631u9() {
        if (this.f16962k != null) {
            getChildFragmentManager().beginTransaction().remove(this.f16962k).commitAllowingStateLoss();
            this.f16962k = null;
        }
    }

    /* renamed from: v9 */
    private void m18622v9() {
        LearningSourceCategory learningSourceCategory;
        if (getArguments() != null) {
            learningSourceCategory = (LearningSourceCategory) getArguments().getParcelable("category");
        } else {
            learningSourceCategory = null;
        }
        this.f16961j = learningSourceCategory;
        if (learningSourceCategory == null) {
            learningSourceCategory = new LearningSourceCategory();
        }
        this.f16961j = learningSourceCategory;
        this.f16956e.setText(learningSourceCategory.getPrompt());
        m18619D9();
        m18623w9();
        m18627C9();
    }

    /* renamed from: z9 */
    private void m18626z9() {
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
        if (view == this.f16957f) {
            if (this.f16960i.m18582n().isEmpty()) {
                m18629s9();
            } else {
                m18630t9();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f16960i = (LearningSourceViewModel) new ViewModelProvider(requireParentFragment()).get(LearningSourceViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_learning_fragment_analysis_special, viewGroup, false);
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
