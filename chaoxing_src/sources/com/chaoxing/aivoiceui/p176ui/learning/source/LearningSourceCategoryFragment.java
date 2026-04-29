package com.chaoxing.aivoiceui.p176ui.learning.source;

import a5.d;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p176ui.learning.source.adapter.LearningSourcePagerAdapter;
import com.chaoxing.aivoiceui.p176ui.view.AiToolbar;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningSourceCategoryFragment extends AiBaseFragment {

    /* renamed from: e */
    public AiToolbar f16907e;

    /* renamed from: f */
    public ImageView f16908f;

    /* renamed from: g */
    public LearningSourceIndicator f16909g;

    /* renamed from: h */
    public ViewPager2 f16910h;

    /* renamed from: i */
    public LearningSourcePagerAdapter f16911i;

    /* renamed from: j */
    public LearningSourceViewModel f16912j;

    /* renamed from: k */
    public String f16913k;

    /* renamed from: s9 */
    private void m18555s9() {
        List<LearningSourceCategory> listM18573e = this.f16912j.m18573e(this.f16913k);
        this.f16909g.setData(listM18573e);
        this.f16911i.m18598o(listM18573e);
    }

    /* renamed from: t9 */
    public static LearningSourceCategoryFragment m18556t9(String str) {
        LearningSourceCategoryFragment learningSourceCategoryFragment = new LearningSourceCategoryFragment();
        Bundle bundle = new Bundle();
        bundle.putString("robotId", str);
        learningSourceCategoryFragment.setArguments(bundle);
        return learningSourceCategoryFragment;
    }

    /* renamed from: x9 */
    private void m18560x9() {
        this.f16907e.setTitle(getString(C5421R.string.cxai_analyze_data));
        boolean zM15797a = d.e().m15749k().m15797a();
        this.f16907e.getTagView().setVisibility(zM15797a ? 8 : 0);
        this.f16908f.setVisibility(zM15797a ? 8 : 0);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f16907e = (AiToolbar) view.findViewById(C5421R.id.toolbar);
        this.f16909g = (LearningSourceIndicator) view.findViewById(C5421R.id.indicator_source);
        this.f16910h = (ViewPager2) view.findViewById(C5421R.id.vp_source);
        this.f16908f = (ImageView) view.findViewById(C5421R.id.iv_color_bg);
        this.f16907e.setCallback(new AiToolbar.InterfaceC5617a() { // from class: n8.b
            @Override // com.chaoxing.aivoiceui.p176ui.view.AiToolbar.InterfaceC5617a
            /* renamed from: a */
            public final void mo18865a(AiToolbar aiToolbar, View view2) {
                this.f19422a.m18559w9(aiToolbar, view2);
            }
        });
        m18557u9();
        m18554r9();
    }

    /* renamed from: y9 */
    public final void m18561y9() {
        this.f16910h.setUserInputEnabled(false);
        this.f16910h.setOffscreenPageLimit(1);
        LearningSourcePagerAdapter learningSourcePagerAdapter = new LearningSourcePagerAdapter(this);
        this.f16911i = learningSourcePagerAdapter;
        this.f16910h.setAdapter(learningSourcePagerAdapter);
        this.f16909g.setupWithViewPager(this.f16910h);
    }

    /* renamed from: r9 */
    private void m18554r9() {
        String string;
        if (getArguments() != null) {
            string = getArguments().getString("robotId");
        } else {
            string = null;
        }
        this.f16913k = string;
        m18560x9();
        m18561y9();
        m18555s9();
    }

    /* renamed from: v9 */
    private void m18558v9() {
        AiBaseFragment.BackMode backMode;
        if (d.e().m15749k().m15797a()) {
            backMode = AiBaseFragment.BackMode.activity_back;
        } else {
            backMode = AiBaseFragment.BackMode.root_fragment_back;
        }
        m17292n9(backMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w9 */
    public void m18559w9(AiToolbar aiToolbar, View view) {
        if (view == aiToolbar.getBackView()) {
            m18558v9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f16912j = (LearningSourceViewModel) new ViewModelProvider(this).get(LearningSourceViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_learning_fragment_analysis_source_category, viewGroup, false);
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
    private void m18557u9() {
    }
}
