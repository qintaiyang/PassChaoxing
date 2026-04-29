package com.chaoxing.aivoiceui.p209ui.learning.source;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.learning.source.adapter.LearningSourcePagerAdapter;
import com.chaoxing.aivoiceui.p209ui.view.AiToolbar;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p006a5.C0094d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningSourceCategoryFragment extends AiBaseFragment {

    /* renamed from: e */
    public AiToolbar f18634e;

    /* renamed from: f */
    public ImageView f18635f;

    /* renamed from: g */
    public LearningSourceIndicator f18636g;

    /* renamed from: h */
    public ViewPager2 f18637h;

    /* renamed from: i */
    public LearningSourcePagerAdapter f18638i;

    /* renamed from: j */
    public LearningSourceViewModel f18639j;

    /* renamed from: k */
    public String f18640k;

    /* renamed from: s9 */
    private void m21801s9() {
        List<LearningSourceCategory> listM21819e = this.f18639j.m21819e(this.f18640k);
        this.f18636g.setData(listM21819e);
        this.f18638i.m21844o(listM21819e);
    }

    /* renamed from: t9 */
    public static LearningSourceCategoryFragment m21802t9(String str) {
        LearningSourceCategoryFragment learningSourceCategoryFragment = new LearningSourceCategoryFragment();
        Bundle bundle = new Bundle();
        bundle.putString("robotId", str);
        learningSourceCategoryFragment.setArguments(bundle);
        return learningSourceCategoryFragment;
    }

    /* renamed from: x9 */
    private void m21806x9() {
        this.f18634e.setTitle(getString(C5947R.string.cxai_analyze_data));
        boolean zM19057a = C0094d.m405e().m19009k().m19057a();
        this.f18634e.getTagView().setVisibility(zM19057a ? 8 : 0);
        this.f18635f.setVisibility(zM19057a ? 8 : 0);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f18634e = (AiToolbar) view.findViewById(C5947R.id.toolbar);
        this.f18636g = (LearningSourceIndicator) view.findViewById(C5947R.id.indicator_source);
        this.f18637h = (ViewPager2) view.findViewById(C5947R.id.vp_source);
        this.f18635f = (ImageView) view.findViewById(C5947R.id.iv_color_bg);
        this.f18634e.setCallback(new AiToolbar.InterfaceC6143a() { // from class: n8.b
            @Override // com.chaoxing.aivoiceui.p209ui.view.AiToolbar.InterfaceC6143a
            /* renamed from: a */
            public final void mo22104a(AiToolbar aiToolbar, View view2) {
                this.f139920a.m21805w9(aiToolbar, view2);
            }
        });
        m21803u9();
        m21800r9();
    }

    /* renamed from: y9 */
    public final void m21807y9() {
        this.f18637h.setUserInputEnabled(false);
        this.f18637h.setOffscreenPageLimit(1);
        LearningSourcePagerAdapter learningSourcePagerAdapter = new LearningSourcePagerAdapter(this);
        this.f18638i = learningSourcePagerAdapter;
        this.f18637h.setAdapter(learningSourcePagerAdapter);
        this.f18636g.setupWithViewPager(this.f18637h);
    }

    /* renamed from: r9 */
    private void m21800r9() {
        String string;
        if (getArguments() != null) {
            string = getArguments().getString("robotId");
        } else {
            string = null;
        }
        this.f18640k = string;
        m21806x9();
        m21807y9();
        m21801s9();
    }

    /* renamed from: v9 */
    private void m21804v9() {
        AiBaseFragment.BackMode backMode;
        if (C0094d.m405e().m19009k().m19057a()) {
            backMode = AiBaseFragment.BackMode.activity_back;
        } else {
            backMode = AiBaseFragment.BackMode.root_fragment_back;
        }
        m20551n9(backMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w9 */
    public void m21805w9(AiToolbar aiToolbar, View view) {
        if (view == aiToolbar.getBackView()) {
            m21804v9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f18639j = (LearningSourceViewModel) new ViewModelProvider(this).get(LearningSourceViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_learning_fragment_analysis_source_category, viewGroup, false);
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

    /* renamed from: u9 */
    private void m21803u9() {
    }
}
