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
import com.chaoxing.aicore.platform.learning.model.LearningSpecial;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.AiBottomDialogFragment;
import com.chaoxing.aivoiceui.p209ui.learning.source.LearningSourceCategoryFragment;
import com.chaoxing.aivoiceui.p209ui.learning.source.LearningSourceViewModel;
import com.chaoxing.aivoiceui.p209ui.learning.source.adapter.LearningSpecialListAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.InterfaceC37621c;
import org.greenrobot.eventbus.EventBus;
import p710k8.C35285a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningSpecialListFragment extends AiBaseFragment implements InterfaceC37621c, View.OnClickListener {

    /* renamed from: e */
    public TextView f18690e;

    /* renamed from: f */
    public TextView f18691f;

    /* renamed from: g */
    public SwipeRecyclerView f18692g;

    /* renamed from: h */
    public LearningSpecialListAdapter f18693h;

    /* renamed from: i */
    public LearningSourceViewModel f18694i;

    /* renamed from: j */
    public String f18695j;

    /* renamed from: k */
    public LearningSource f18696k;

    /* renamed from: B9 */
    private void m21876B9() {
        this.f18692g.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f18692g.setOnItemClickListener(this);
        LearningSpecialListAdapter learningSpecialListAdapter = new LearningSpecialListAdapter(this.f18694i.m21826l());
        this.f18693h = learningSpecialListAdapter;
        this.f18692g.setAdapter(learningSpecialListAdapter);
    }

    /* renamed from: t9 */
    public static Fragment m21880t9(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        return fragment instanceof LearningSourceCategoryFragment ? fragment : m21880t9(fragment.requireParentFragment());
    }

    /* renamed from: w9 */
    public static LearningSpecialListFragment m21883w9(String str, LearningSource learningSource) {
        LearningSpecialListFragment learningSpecialListFragment = new LearningSpecialListFragment();
        Bundle bundle = new Bundle();
        bundle.putString("robotId", str);
        bundle.putParcelable("special_source", learningSource);
        learningSpecialListFragment.setArguments(bundle);
        return learningSpecialListFragment;
    }

    /* renamed from: x9 */
    private void m21884x9() {
        this.f18694i.m21825k().observe(getViewLifecycleOwner(), new Observer() { // from class: p8.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f141928a.m21887A9((List) obj);
            }
        });
        this.f18694i.m21823i().observe(getViewLifecycleOwner(), new Observer() { // from class: p8.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f141929a.m21886z9(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z9 */
    public void m21886z9(Object obj) {
        this.f18693h.notifyDataSetChanged();
    }

    /* renamed from: A9 */
    public final void m21887A9(List<LearningSpecial> list) {
        if (list == null) {
            return;
        }
        this.f18693h.m21849r(list);
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int i11) {
        LearningSpecial learningSpecialM21848q = this.f18693h.m21848q(i11);
        if (this.f18694i.m21833s(learningSpecialM21848q)) {
            this.f18694i.m21840z(learningSpecialM21848q);
        } else {
            this.f18694i.m21837w(learningSpecialM21848q);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f18692g = (SwipeRecyclerView) view.findViewById(C5947R.id.rv_source);
        this.f18690e = (TextView) view.findViewById(C5947R.id.tv_pre);
        this.f18691f = (TextView) view.findViewById(C5947R.id.tv_confirm);
        this.f18690e.setOnClickListener(this);
        this.f18691f.setOnClickListener(this);
        m21884x9();
        m21882v9();
    }

    /* renamed from: s9 */
    private void m21879s9() {
        LearningSpecial learningSpecial;
        m21885y9();
        List<LearningSpecial> listM21826l = this.f18694i.m21826l();
        C35285a c35285a = new C35285a();
        c35285a.f133268a = 3;
        if (!listM21826l.isEmpty()) {
            learningSpecial = listM21826l.get(0);
        } else {
            learningSpecial = null;
        }
        c35285a.f133271d = learningSpecial;
        EventBus.getDefault().post(c35285a);
    }

    /* renamed from: u9 */
    private void m21881u9() {
        LearningSpecialFragment learningSpecialFragment = (LearningSpecialFragment) m20546i9(getParentFragment(), LearningSpecialFragment.class);
        if (learningSpecialFragment != null) {
            learningSpecialFragment.m21875u9();
        }
    }

    /* renamed from: v9 */
    private void m21882v9() {
        String str;
        if (getArguments() != null) {
            this.f18695j = getArguments().getString("robotId");
            this.f18696k = (LearningSource) getArguments().getParcelable("special_source");
        }
        if (TextUtils.isEmpty(this.f18695j)) {
            str = "";
        } else {
            str = this.f18695j;
        }
        this.f18695j = str;
        LearningSource learningSource = this.f18696k;
        if (learningSource == null) {
            learningSource = new LearningSource();
        }
        this.f18696k = learningSource;
        m21876B9();
        this.f18694i.m21824j(this.f18695j, this.f18696k);
    }

    /* renamed from: y9 */
    private void m21885y9() {
        AiBottomDialogFragment aiBottomDialogFragmentM20549l9 = m20549l9(getParentFragment());
        if (aiBottomDialogFragmentM20549l9 != null) {
            aiBottomDialogFragmentM20549l9.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18690e) {
            m21881u9();
        } else if (view == this.f18691f) {
            m21879s9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f18694i = (LearningSourceViewModel) new ViewModelProvider(m21880t9(requireParentFragment())).get(LearningSourceViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_learning_fragment_analysis_special_list, viewGroup, false);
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
