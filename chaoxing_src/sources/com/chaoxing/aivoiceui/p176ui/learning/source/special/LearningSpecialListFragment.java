package com.chaoxing.aivoiceui.p176ui.learning.source.special;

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
import com.chaoxing.aicore.platform.learning.model.LearningSpecial;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p176ui.AiBottomDialogFragment;
import com.chaoxing.aivoiceui.p176ui.learning.source.LearningSourceCategoryFragment;
import com.chaoxing.aivoiceui.p176ui.learning.source.LearningSourceViewModel;
import com.chaoxing.aivoiceui.p176ui.learning.source.adapter.LearningSpecialListAdapter;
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
public class LearningSpecialListFragment extends AiBaseFragment implements c, View.OnClickListener {

    /* renamed from: e */
    public TextView f16963e;

    /* renamed from: f */
    public TextView f16964f;

    /* renamed from: g */
    public SwipeRecyclerView f16965g;

    /* renamed from: h */
    public LearningSpecialListAdapter f16966h;

    /* renamed from: i */
    public LearningSourceViewModel f16967i;

    /* renamed from: j */
    public String f16968j;

    /* renamed from: k */
    public LearningSource f16969k;

    /* renamed from: B9 */
    private void m18632B9() {
        this.f16965g.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f16965g.setOnItemClickListener(this);
        LearningSpecialListAdapter learningSpecialListAdapter = new LearningSpecialListAdapter(this.f16967i.m18580l());
        this.f16966h = learningSpecialListAdapter;
        this.f16965g.setAdapter(learningSpecialListAdapter);
    }

    /* renamed from: t9 */
    public static Fragment m18636t9(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        return fragment instanceof LearningSourceCategoryFragment ? fragment : m18636t9(fragment.requireParentFragment());
    }

    /* renamed from: w9 */
    public static LearningSpecialListFragment m18639w9(String str, LearningSource learningSource) {
        LearningSpecialListFragment learningSpecialListFragment = new LearningSpecialListFragment();
        Bundle bundle = new Bundle();
        bundle.putString("robotId", str);
        bundle.putParcelable("special_source", learningSource);
        learningSpecialListFragment.setArguments(bundle);
        return learningSpecialListFragment;
    }

    /* renamed from: x9 */
    private void m18640x9() {
        this.f16967i.m18579k().observe(getViewLifecycleOwner(), new Observer() { // from class: p8.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f20010a.m18643A9((List) obj);
            }
        });
        this.f16967i.m18577i().observe(getViewLifecycleOwner(), new Observer() { // from class: p8.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f20011a.m18642z9(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z9 */
    public void m18642z9(Object obj) {
        this.f16966h.notifyDataSetChanged();
    }

    /* renamed from: A9 */
    public final void m18643A9(List<LearningSpecial> list) {
        if (list == null) {
            return;
        }
        this.f16966h.m18603r(list);
    }

    /* renamed from: a */
    public void m18644a(View view, int i9) {
        LearningSpecial learningSpecialM18602q = this.f16966h.m18602q(i9);
        if (this.f16967i.m18587s(learningSpecialM18602q)) {
            this.f16967i.m18594z(learningSpecialM18602q);
        } else {
            this.f16967i.m18591w(learningSpecialM18602q);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f16965g = view.findViewById(C5421R.id.rv_source);
        this.f16963e = (TextView) view.findViewById(C5421R.id.tv_pre);
        this.f16964f = (TextView) view.findViewById(C5421R.id.tv_confirm);
        this.f16963e.setOnClickListener(this);
        this.f16964f.setOnClickListener(this);
        m18640x9();
        m18638v9();
    }

    /* renamed from: s9 */
    private void m18635s9() {
        LearningSpecial learningSpecial;
        m18641y9();
        List<LearningSpecial> listM18580l = this.f16967i.m18580l();
        C6108a c6108a = new C6108a();
        c6108a.f18878a = 3;
        if (!listM18580l.isEmpty()) {
            learningSpecial = listM18580l.get(0);
        } else {
            learningSpecial = null;
        }
        c6108a.f18881d = learningSpecial;
        EventBus.getDefault().post(c6108a);
    }

    /* renamed from: u9 */
    private void m18637u9() {
        LearningSpecialFragment learningSpecialFragment = (LearningSpecialFragment) m17287i9(getParentFragment(), LearningSpecialFragment.class);
        if (learningSpecialFragment != null) {
            learningSpecialFragment.m18631u9();
        }
    }

    /* renamed from: v9 */
    private void m18638v9() {
        String str;
        if (getArguments() != null) {
            this.f16968j = getArguments().getString("robotId");
            this.f16969k = (LearningSource) getArguments().getParcelable("special_source");
        }
        if (TextUtils.isEmpty(this.f16968j)) {
            str = "";
        } else {
            str = this.f16968j;
        }
        this.f16968j = str;
        LearningSource learningSource = this.f16969k;
        if (learningSource == null) {
            learningSource = new LearningSource();
        }
        this.f16969k = learningSource;
        m18632B9();
        this.f16967i.m18578j(this.f16968j, this.f16969k);
    }

    /* renamed from: y9 */
    private void m18641y9() {
        AiBottomDialogFragment aiBottomDialogFragmentM17290l9 = m17290l9(getParentFragment());
        if (aiBottomDialogFragmentM17290l9 != null) {
            aiBottomDialogFragmentM17290l9.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16963e) {
            m18637u9();
        } else if (view == this.f16964f) {
            m18635s9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f16967i = (LearningSourceViewModel) new ViewModelProvider(m18636t9(requireParentFragment())).get(LearningSourceViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_learning_fragment_analysis_special_list, viewGroup, false);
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
