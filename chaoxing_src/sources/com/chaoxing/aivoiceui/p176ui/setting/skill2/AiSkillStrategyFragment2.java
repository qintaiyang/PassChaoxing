package com.chaoxing.aivoiceui.p176ui.setting.skill2;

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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicore.persistent.find.bean.AiSkillStrategy;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p176ui.C5466b;
import com.chaoxing.aivoiceui.p176ui.setting.skill2.AiSkillStrategyAdapter2;
import com.chaoxing.aivoiceui.p176ui.setting.skill2.AiSkillStrategyFragment2;
import com.chaoxing.aivoiceui.p176ui.view.AiToolbar;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiSkillStrategyFragment2 extends AiBaseFragment implements AiSkillStrategyAdapter2.InterfaceC5607b {

    /* renamed from: e */
    public AiToolbar f17047e;

    /* renamed from: f */
    public ImageView f17048f;

    /* renamed from: g */
    public RecyclerView f17049g;

    /* renamed from: h */
    public AiSkillStrategyAdapter2 f17050h;

    /* renamed from: i */
    public AiSkillStrategyViewModel f17051i;

    /* renamed from: A9 */
    private void m18753A9() {
        this.f17047e.setTitle(getString(C5421R.string.cxai_skill_strategy));
        boolean zM15797a = d.e().m15749k().m15797a();
        this.f17047e.getTagView().setVisibility(zM15797a ? 8 : 0);
        this.f17048f.setVisibility(zM15797a ? 8 : 0);
    }

    /* renamed from: B9 */
    private void m18754B9() {
        this.f17049g.setLayoutManager(new LinearLayoutManager(getContext()));
        AiSkillStrategyAdapter2 aiSkillStrategyAdapter2 = new AiSkillStrategyAdapter2();
        this.f17050h = aiSkillStrategyAdapter2;
        aiSkillStrategyAdapter2.m18751q(this);
        this.f17049g.setAdapter(this.f17050h);
    }

    /* renamed from: u9 */
    public static AiSkillStrategyFragment2 m18759u9() {
        return new AiSkillStrategyFragment2();
    }

    /* renamed from: v9 */
    private void m18760v9() {
        this.f17051i.m18767c().observe(getViewLifecycleOwner(), new Observer() { // from class: s8.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f22647a.m18764x9((List) obj);
            }
        });
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        this.f17047e = (AiToolbar) view.findViewById(C5421R.id.toolbar);
        this.f17049g = (RecyclerView) view.findViewById(C5421R.id.rv_skill_strategy);
        this.f17048f = (ImageView) view.findViewById(C5421R.id.iv_color_bg);
        this.f17047e.setCallback(new AiToolbar.InterfaceC5617a() { // from class: s8.b
            @Override // com.chaoxing.aivoiceui.p176ui.view.AiToolbar.InterfaceC5617a
            /* renamed from: a */
            public final void mo18865a(AiToolbar aiToolbar, View view2) {
                this.f22646a.m18762y9(aiToolbar, view2);
            }
        });
        m18760v9();
        m18758t9();
    }

    /* renamed from: x9 */
    public final void m18764x9(List<AiSkillStrategy> list) {
        this.f17050h.m18750p(list);
    }

    /* renamed from: r9 */
    public static /* synthetic */ WindowInsetsCompat m18756r9(AiSkillStrategyFragment2 aiSkillStrategyFragment2, View view, WindowInsetsCompat windowInsetsCompat) {
        aiSkillStrategyFragment2.getClass();
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        if (d.e().m15749k().m15797a()) {
            aiSkillStrategyFragment2.f17047e.setPadding(insets.left, insets.f24885top, insets.right, 0);
        }
        return windowInsetsCompat;
    }

    /* renamed from: t9 */
    private void m18758t9() {
        m18763z9();
        m18753A9();
        m18754B9();
        this.f17051i.m18768d();
    }

    /* renamed from: w9 */
    private void m18761w9() {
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
    public void m18762y9(AiToolbar aiToolbar, View view) {
        if (view == aiToolbar.getBackView()) {
            m18761w9();
        }
    }

    /* renamed from: z9 */
    private void m18763z9() {
        ViewCompat.setOnApplyWindowInsetsListener(requireView(), new OnApplyWindowInsetsListener() { // from class: s8.d
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return AiSkillStrategyFragment2.m18756r9(this.f22648a, view, windowInsetsCompat);
            }
        });
    }

    @Override // com.chaoxing.aivoiceui.p176ui.setting.skill2.AiSkillStrategyAdapter2.InterfaceC5607b
    /* renamed from: V2 */
    public void mo18752V2(AiSkillStrategy aiSkillStrategy, int i9) {
        C5466b.m17328i(this, "", aiSkillStrategy.getUrl());
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f17051i = (AiSkillStrategyViewModel) new ViewModelProvider(this).get(AiSkillStrategyViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_fragment_skill_strategy, viewGroup, false);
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
