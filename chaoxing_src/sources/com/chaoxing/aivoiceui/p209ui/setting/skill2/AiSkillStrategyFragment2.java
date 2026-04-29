package com.chaoxing.aivoiceui.p209ui.setting.skill2;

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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.persistent.find.bean.AiSkillStrategy;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.C5992b;
import com.chaoxing.aivoiceui.p209ui.setting.skill2.AiSkillStrategyAdapter2;
import com.chaoxing.aivoiceui.p209ui.setting.skill2.AiSkillStrategyFragment2;
import com.chaoxing.aivoiceui.p209ui.view.AiToolbar;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p006a5.C0094d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiSkillStrategyFragment2 extends AiBaseFragment implements AiSkillStrategyAdapter2.InterfaceC6133b {

    /* renamed from: e */
    public AiToolbar f18774e;

    /* renamed from: f */
    public ImageView f18775f;

    /* renamed from: g */
    public RecyclerView f18776g;

    /* renamed from: h */
    public AiSkillStrategyAdapter2 f18777h;

    /* renamed from: i */
    public AiSkillStrategyViewModel f18778i;

    /* renamed from: A9 */
    private void m21992A9() {
        this.f18774e.setTitle(getString(C5947R.string.cxai_skill_strategy));
        boolean zM19057a = C0094d.m405e().m19009k().m19057a();
        this.f18774e.getTagView().setVisibility(zM19057a ? 8 : 0);
        this.f18775f.setVisibility(zM19057a ? 8 : 0);
    }

    /* renamed from: B9 */
    private void m21993B9() {
        this.f18776g.setLayoutManager(new LinearLayoutManager(getContext()));
        AiSkillStrategyAdapter2 aiSkillStrategyAdapter2 = new AiSkillStrategyAdapter2();
        this.f18777h = aiSkillStrategyAdapter2;
        aiSkillStrategyAdapter2.m21990q(this);
        this.f18776g.setAdapter(this.f18777h);
    }

    /* renamed from: u9 */
    public static AiSkillStrategyFragment2 m21998u9() {
        return new AiSkillStrategyFragment2();
    }

    /* renamed from: v9 */
    private void m21999v9() {
        this.f18778i.m22006c().observe(getViewLifecycleOwner(), new Observer() { // from class: s8.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f145938a.m22003x9((List) obj);
            }
        });
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f18774e = (AiToolbar) view.findViewById(C5947R.id.toolbar);
        this.f18776g = (RecyclerView) view.findViewById(C5947R.id.rv_skill_strategy);
        this.f18775f = (ImageView) view.findViewById(C5947R.id.iv_color_bg);
        this.f18774e.setCallback(new AiToolbar.InterfaceC6143a() { // from class: s8.b
            @Override // com.chaoxing.aivoiceui.p209ui.view.AiToolbar.InterfaceC6143a
            /* renamed from: a */
            public final void mo22104a(AiToolbar aiToolbar, View view2) {
                this.f145937a.m22001y9(aiToolbar, view2);
            }
        });
        m21999v9();
        m21997t9();
    }

    /* renamed from: x9 */
    public final void m22003x9(List<AiSkillStrategy> list) {
        this.f18777h.m21989p(list);
    }

    /* renamed from: r9 */
    public static /* synthetic */ WindowInsetsCompat m21995r9(AiSkillStrategyFragment2 aiSkillStrategyFragment2, View view, WindowInsetsCompat windowInsetsCompat) {
        aiSkillStrategyFragment2.getClass();
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        if (C0094d.m405e().m19009k().m19057a()) {
            aiSkillStrategyFragment2.f18774e.setPadding(insets.left, insets.f152649top, insets.right, 0);
        }
        return windowInsetsCompat;
    }

    /* renamed from: t9 */
    private void m21997t9() {
        m22002z9();
        m21992A9();
        m21993B9();
        this.f18778i.m22007d();
    }

    /* renamed from: w9 */
    private void m22000w9() {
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
    public void m22001y9(AiToolbar aiToolbar, View view) {
        if (view == aiToolbar.getBackView()) {
            m22000w9();
        }
    }

    /* renamed from: z9 */
    private void m22002z9() {
        ViewCompat.setOnApplyWindowInsetsListener(requireView(), new OnApplyWindowInsetsListener() { // from class: s8.d
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return AiSkillStrategyFragment2.m21995r9(this.f145939a, view, windowInsetsCompat);
            }
        });
    }

    @Override // com.chaoxing.aivoiceui.p209ui.setting.skill2.AiSkillStrategyAdapter2.InterfaceC6133b
    /* renamed from: V2 */
    public void mo21991V2(AiSkillStrategy aiSkillStrategy, int i11) {
        C5992b.m20587i(this, "", aiSkillStrategy.getUrl());
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f18778i = (AiSkillStrategyViewModel) new ViewModelProvider(this).get(AiSkillStrategyViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_fragment_skill_strategy, viewGroup, false);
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
