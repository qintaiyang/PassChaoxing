package com.chaoxing.aivoiceui.p209ui.learning.source.special;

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
public class LearningSpecialFragment extends AiBaseFragment implements InterfaceC37621c, View.OnClickListener {

    /* renamed from: e */
    public TextView f18683e;

    /* renamed from: f */
    public TextView f18684f;

    /* renamed from: g */
    public SwipeRecyclerView f18685g;

    /* renamed from: h */
    public LearningSourceAdapter f18686h;

    /* renamed from: i */
    public LearningSourceViewModel f18687i;

    /* renamed from: j */
    public LearningSourceCategory f18688j;

    /* renamed from: k */
    public Fragment f18689k;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A9 */
    public void m21862A9(List<LearningSource> list) {
        this.f18686h.m21842o(list);
        m21872C9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B9 */
    public void m21863B9(Object obj) {
        this.f18686h.notifyDataSetChanged();
        m21872C9();
    }

    /* renamed from: D9 */
    private void m21864D9() {
        this.f18685g.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f18685g.setOnItemClickListener(this);
        LearningSourceAdapter learningSourceAdapter = new LearningSourceAdapter(this.f18687i.m21828n());
        this.f18686h = learningSourceAdapter;
        this.f18685g.setAdapter(learningSourceAdapter);
    }

    /* renamed from: w9 */
    private void m21868w9() {
        this.f18687i.m21827m(this.f18688j.getRobotId());
    }

    /* renamed from: x9 */
    public static LearningSpecialFragment m21869x9(LearningSourceCategory learningSourceCategory) {
        LearningSpecialFragment learningSpecialFragment = new LearningSpecialFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("category", learningSourceCategory);
        learningSpecialFragment.setArguments(bundle);
        return learningSpecialFragment;
    }

    /* renamed from: y9 */
    private void m21870y9() {
        this.f18687i.m21829o().observe(getViewLifecycleOwner(), new Observer() { // from class: p8.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f141926a.m21862A9((List) obj);
            }
        });
        this.f18687i.m21823i().observe(getViewLifecycleOwner(), new Observer() { // from class: p8.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f141927a.m21863B9(obj);
            }
        });
    }

    /* renamed from: C9 */
    public final void m21872C9() {
        this.f18684f.setText(getString(!this.f18687i.m21828n().isEmpty() ? C5947R.string.cxai_next_step : C5947R.string.cxai_yes));
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int i11) {
        LearningSource learningSourceM21841n = this.f18686h.m21841n(i11);
        if (this.f18687i.m21834t(learningSourceM21841n)) {
            this.f18687i.m21839y(learningSourceM21841n);
        } else {
            this.f18687i.m21836v(learningSourceM21841n);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f18683e = (TextView) view.findViewById(C5947R.id.tv_prompt);
        this.f18685g = (SwipeRecyclerView) view.findViewById(C5947R.id.rv_source);
        TextView textView = (TextView) view.findViewById(C5947R.id.tv_next);
        this.f18684f = textView;
        textView.setOnClickListener(this);
        m21870y9();
        m21867v9();
    }

    /* renamed from: s9 */
    public final void m21873s9() {
        if (this.f18687i.m21821g().isEmpty()) {
            m21871z9();
            C35285a c35285a = new C35285a();
            c35285a.f133268a = 3;
            c35285a.f133271d = null;
            EventBus.getDefault().post(c35285a);
        }
    }

    /* renamed from: t9 */
    public void m21874t9() {
        List<LearningSource> listM21828n = this.f18687i.m21828n();
        if (listM21828n.isEmpty()) {
            return;
        }
        LearningSource learningSource = listM21828n.get(0);
        if (TextUtils.equals(learningSource.getDataSourceType(), "34")) {
            this.f18689k = LearningSpecialTopicListFragment.m21896w9(this.f18688j.getRobotId(), learningSource);
        } else {
            this.f18689k = LearningSpecialListFragment.m21883w9(this.f18688j.getRobotId(), learningSource);
        }
        getChildFragmentManager().beginTransaction().replace(C5947R.id.fl_next, this.f18689k).commitAllowingStateLoss();
    }

    /* renamed from: u9 */
    public void m21875u9() {
        if (this.f18689k != null) {
            getChildFragmentManager().beginTransaction().remove(this.f18689k).commitAllowingStateLoss();
            this.f18689k = null;
        }
    }

    /* renamed from: v9 */
    private void m21867v9() {
        LearningSourceCategory learningSourceCategory;
        if (getArguments() != null) {
            learningSourceCategory = (LearningSourceCategory) getArguments().getParcelable("category");
        } else {
            learningSourceCategory = null;
        }
        this.f18688j = learningSourceCategory;
        if (learningSourceCategory == null) {
            learningSourceCategory = new LearningSourceCategory();
        }
        this.f18688j = learningSourceCategory;
        this.f18683e.setText(learningSourceCategory.getPrompt());
        m21864D9();
        m21868w9();
        m21872C9();
    }

    /* renamed from: z9 */
    private void m21871z9() {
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
        if (view == this.f18684f) {
            if (this.f18687i.m21828n().isEmpty()) {
                m21873s9();
            } else {
                m21874t9();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f18687i = (LearningSourceViewModel) new ViewModelProvider(requireParentFragment()).get(LearningSourceViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_learning_fragment_analysis_special, viewGroup, false);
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
