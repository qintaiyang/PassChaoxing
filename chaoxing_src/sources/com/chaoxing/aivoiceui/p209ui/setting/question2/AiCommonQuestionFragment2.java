package com.chaoxing.aivoiceui.p209ui.setting.question2;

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
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.setting.question2.AiCommonQuestionFragment2;
import com.chaoxing.aivoiceui.p209ui.view.AiToolbar;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p006a5.C0094d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiCommonQuestionFragment2 extends AiBaseFragment {

    /* renamed from: e */
    public AiToolbar f18743e;

    /* renamed from: f */
    public ImageView f18744f;

    /* renamed from: g */
    public AiCommonQuestionIndicator2 f18745g;

    /* renamed from: h */
    public ViewPager2 f18746h;

    /* renamed from: i */
    public AiCommonQuestionPagerAdapter2 f18747i;

    /* renamed from: j */
    public AiQuestionViewModel f18748j;

    /* renamed from: A9 */
    private void m21953A9() {
        this.f18743e.setTitle(getString(C5947R.string.cxai_frequently_asked_questions));
        boolean zM19057a = C0094d.m405e().m19009k().m19057a();
        this.f18743e.getTagView().setVisibility(zM19057a ? 8 : 0);
        this.f18744f.setVisibility(zM19057a ? 8 : 0);
    }

    /* renamed from: B9 */
    private void m21954B9() {
        this.f18746h.setUserInputEnabled(false);
        this.f18746h.setOffscreenPageLimit(1);
        AiCommonQuestionPagerAdapter2 aiCommonQuestionPagerAdapter2 = new AiCommonQuestionPagerAdapter2(this);
        this.f18747i = aiCommonQuestionPagerAdapter2;
        this.f18746h.setAdapter(aiCommonQuestionPagerAdapter2);
        this.f18745g.setupWithViewPager(this.f18746h);
    }

    /* renamed from: u9 */
    public static AiCommonQuestionFragment2 m21959u9() {
        return new AiCommonQuestionFragment2();
    }

    /* renamed from: v9 */
    private void m21960v9() {
        this.f18748j.m21982c().observe(getViewLifecycleOwner(), new Observer() { // from class: r8.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f143271a.m21964x9((List) obj);
            }
        });
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f18743e = (AiToolbar) view.findViewById(C5947R.id.toolbar);
        this.f18745g = (AiCommonQuestionIndicator2) view.findViewById(C5947R.id.indicator_question);
        this.f18746h = (ViewPager2) view.findViewById(C5947R.id.vp_question);
        this.f18744f = (ImageView) view.findViewById(C5947R.id.iv_color_bg);
        this.f18743e.setCallback(new AiToolbar.InterfaceC6143a() { // from class: r8.c
            @Override // com.chaoxing.aivoiceui.p209ui.view.AiToolbar.InterfaceC6143a
            /* renamed from: a */
            public final void mo22104a(AiToolbar aiToolbar, View view2) {
                this.f143273a.m21962y9(aiToolbar, view2);
            }
        });
        m21960v9();
        m21958t9();
    }

    /* renamed from: x9 */
    public final void m21964x9(List<AiCommonQuestionTab> list) {
        this.f18747i.m21970o(list);
        this.f18745g.setData(list);
    }

    /* renamed from: q9 */
    public static /* synthetic */ WindowInsetsCompat m21955q9(AiCommonQuestionFragment2 aiCommonQuestionFragment2, View view, WindowInsetsCompat windowInsetsCompat) {
        aiCommonQuestionFragment2.getClass();
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        if (C0094d.m405e().m19009k().m19057a()) {
            aiCommonQuestionFragment2.f18743e.setPadding(insets.left, insets.f152649top, insets.right, 0);
        }
        return windowInsetsCompat;
    }

    /* renamed from: t9 */
    private void m21958t9() {
        m21963z9();
        m21953A9();
        m21954B9();
        this.f18748j.m21983d();
    }

    /* renamed from: w9 */
    private void m21961w9() {
        AiBaseFragment.BackMode backMode;
        if (C0094d.m405e().m19009k().m19057a()) {
            backMode = AiBaseFragment.BackMode.activity_back;
        } else {
            backMode = AiBaseFragment.BackMode.root_fragment_back;
        }
        m20551n9(backMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y9 */
    public void m21962y9(AiToolbar aiToolbar, View view) {
        if (view == aiToolbar.getBackView()) {
            m21961w9();
        }
    }

    /* renamed from: z9 */
    private void m21963z9() {
        ViewCompat.setOnApplyWindowInsetsListener(requireView(), new OnApplyWindowInsetsListener() { // from class: r8.b
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return AiCommonQuestionFragment2.m21955q9(this.f143272a, view, windowInsetsCompat);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f18748j = (AiQuestionViewModel) new ViewModelProvider(this).get(AiQuestionViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_fragment_common_question, viewGroup, false);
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
