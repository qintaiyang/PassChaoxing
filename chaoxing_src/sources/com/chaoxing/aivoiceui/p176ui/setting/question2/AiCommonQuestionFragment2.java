package com.chaoxing.aivoiceui.p176ui.setting.question2;

import a5.d;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.chaoxing.aicore.persistent.find.bean.AiCommonQuestionTab;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p176ui.setting.question2.AiCommonQuestionFragment2;
import com.chaoxing.aivoiceui.p176ui.view.AiToolbar;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiCommonQuestionFragment2 extends AiBaseFragment {

    /* renamed from: e */
    public AiToolbar f17016e;

    /* renamed from: f */
    public ImageView f17017f;

    /* renamed from: g */
    public AiCommonQuestionIndicator2 f17018g;

    /* renamed from: h */
    public ViewPager2 f17019h;

    /* renamed from: i */
    public AiCommonQuestionPagerAdapter2 f17020i;

    /* renamed from: j */
    public AiQuestionViewModel f17021j;

    /* renamed from: A9 */
    private void m18711A9() {
        this.f17016e.setTitle(getString(C5421R.string.cxai_frequently_asked_questions));
        boolean zM15797a = d.e().m15749k().m15797a();
        this.f17016e.getTagView().setVisibility(zM15797a ? 8 : 0);
        this.f17017f.setVisibility(zM15797a ? 8 : 0);
    }

    /* renamed from: B9 */
    private void m18712B9() {
        this.f17019h.setUserInputEnabled(false);
        this.f17019h.setOffscreenPageLimit(1);
        AiCommonQuestionPagerAdapter2 aiCommonQuestionPagerAdapter2 = new AiCommonQuestionPagerAdapter2(this);
        this.f17020i = aiCommonQuestionPagerAdapter2;
        this.f17019h.setAdapter(aiCommonQuestionPagerAdapter2);
        this.f17018g.setupWithViewPager(this.f17019h);
    }

    /* renamed from: u9 */
    public static AiCommonQuestionFragment2 m18717u9() {
        return new AiCommonQuestionFragment2();
    }

    /* renamed from: v9 */
    private void m18718v9() {
        this.f17021j.m18743c().observe(getViewLifecycleOwner(), new Observer() { // from class: r8.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f20343a.m18722x9((List) obj);
            }
        });
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f17016e = (AiToolbar) view.findViewById(C5421R.id.toolbar);
        this.f17018g = (AiCommonQuestionIndicator2) view.findViewById(C5421R.id.indicator_question);
        this.f17019h = (ViewPager2) view.findViewById(C5421R.id.vp_question);
        this.f17017f = (ImageView) view.findViewById(C5421R.id.iv_color_bg);
        this.f17016e.setCallback(new AiToolbar.InterfaceC5617a() { // from class: r8.c
            @Override // com.chaoxing.aivoiceui.p176ui.view.AiToolbar.InterfaceC5617a
            /* renamed from: a */
            public final void mo18865a(AiToolbar aiToolbar, View view2) {
                this.f20345a.m18720y9(aiToolbar, view2);
            }
        });
        m18718v9();
        m18716t9();
    }

    /* renamed from: x9 */
    public final void m18722x9(List<AiCommonQuestionTab> list) {
        this.f17020i.m18731o(list);
        this.f17018g.setData(list);
    }

    /* renamed from: q9 */
    public static /* synthetic */ WindowInsetsCompat m18713q9(AiCommonQuestionFragment2 aiCommonQuestionFragment2, View view, WindowInsetsCompat windowInsetsCompat) {
        aiCommonQuestionFragment2.getClass();
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        if (d.e().m15749k().m15797a()) {
            aiCommonQuestionFragment2.f17016e.setPadding(insets.left, insets.f24885top, insets.right, 0);
        }
        return windowInsetsCompat;
    }

    /* renamed from: t9 */
    private void m18716t9() {
        m18721z9();
        m18711A9();
        m18712B9();
        this.f17021j.m18744d();
    }

    /* renamed from: w9 */
    private void m18719w9() {
        AiBaseFragment.BackMode backMode;
        if (d.e().m15749k().m15797a()) {
            backMode = AiBaseFragment.BackMode.activity_back;
        } else {
            backMode = AiBaseFragment.BackMode.root_fragment_back;
        }
        m17292n9(backMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y9 */
    public void m18720y9(AiToolbar aiToolbar, View view) {
        if (view == aiToolbar.getBackView()) {
            m18719w9();
        }
    }

    /* renamed from: z9 */
    private void m18721z9() {
        ViewCompat.setOnApplyWindowInsetsListener(requireView(), new OnApplyWindowInsetsListener() { // from class: r8.b
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return AiCommonQuestionFragment2.m18713q9(this.f20344a, view, windowInsetsCompat);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f17021j = (AiQuestionViewModel) new ViewModelProvider(this).get(AiQuestionViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_fragment_common_question, viewGroup, false);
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
