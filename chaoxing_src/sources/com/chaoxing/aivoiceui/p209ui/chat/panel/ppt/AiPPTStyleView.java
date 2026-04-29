package com.chaoxing.aivoiceui.p209ui.chat.panel.ppt;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.request.agent.bean.PPTOption;
import com.chaoxing.aicore.request.agent.bean.PPTOptionData;
import com.chaoxing.aicore.request.agent.bean.PPTTemplate;
import com.chaoxing.aicore.request.agent.bean.PPTTemplateData;
import com.chaoxing.aicore.request.agent.ppt.C5900c;
import com.chaoxing.aicore.request.agent.ppt.PPTTemplateManager;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.panel.ppt.AiPPTGenerationPanel;
import com.hjq.shape.layout.ShapeRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.InterfaceC37621c;
import p006a5.C0091a;
import p978u5.C40457p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiPPTStyleView extends ShapeRelativeLayout implements LifecycleOwner, View.OnClickListener {

    /* renamed from: k */
    public static final int f18140k = 30;

    /* renamed from: l */
    public static final int f18141l = 38;

    /* renamed from: c */
    public final LifecycleRegistry f18142c;

    /* renamed from: d */
    public RelativeLayout f18143d;

    /* renamed from: e */
    public AiPPTSceneAdapter f18144e;

    /* renamed from: f */
    public LinearLayoutManager f18145f;

    /* renamed from: g */
    public AiPPTTemplateAdapter f18146g;

    /* renamed from: h */
    public LinearLayoutManager f18147h;

    /* renamed from: i */
    public C40457p f18148i;

    /* renamed from: j */
    public final PPTTemplateManager.InterfaceC5897c f18149j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.ppt.AiPPTStyleView$a */
    public class C6046a implements PPTTemplateManager.InterfaceC5897c {
        public C6046a() {
        }

        @Override // com.chaoxing.aicore.request.agent.ppt.PPTTemplateManager.InterfaceC5897c
        /* renamed from: a */
        public void mo19892a(String str, PPTTemplateData pPTTemplateData) {
            AiPPTStyleView.this.m21187r(str, pPTTemplateData, TextUtils.equals(str, AiPPTStyleView.this.f18148i.m164509A0().getSceneId()) ? AiPPTStyleView.this.f18148i.m164509A0().getTemplateId() : null);
        }

        @Override // com.chaoxing.aicore.request.agent.ppt.PPTTemplateManager.InterfaceC5897c
        /* renamed from: b */
        public void mo19893b(PPTOptionData pPTOptionData) {
            AiPPTStyleView aiPPTStyleView = AiPPTStyleView.this;
            aiPPTStyleView.m21186q(pPTOptionData, aiPPTStyleView.f18148i.m164509A0().getSceneId());
        }
    }

    public AiPPTStyleView(Context context) {
        this(context, null);
    }

    public AiPPTStyleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: f */
    public final void m21179f() {
        if (this.f18148i.m164509A0().getCreateState() == 0) {
            return;
        }
        if (getVisibility() == 0) {
            m21184o();
        }
        if (TextUtils.isEmpty(this.f18148i.m164509A0().getTemplateId())) {
            Toast.makeText(getContext(), C5947R.string.cxai_select_template_first, 0).show();
        } else {
            C5900c.m19912s(this.f18148i);
            C0091a.m354c(getContext());
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f18142c;
    }

    @Nullable
    /* renamed from: j */
    public final PPTTemplate m21180j(String str, String str2, List<PPTTemplate> list) {
        PPTTemplate pPTTemplateM21188n = this.f18146g.m21188n(str);
        if (pPTTemplateM21188n != null) {
            return pPTTemplateM21188n;
        }
        PPTTemplate pPTTemplateM21176h = m21176h(str2, list);
        return (pPTTemplateM21176h != null || list.isEmpty()) ? pPTTemplateM21176h : list.get(0);
    }

    /* renamed from: l */
    public final void m21181l(View view, int i11) {
        m21185p(this.f18144e.m21164n(i11));
    }

    /* renamed from: m */
    public final void m21182m(View view, int i11) {
        this.f18146g.m21193s(this.f18146g.m21190p(i11));
    }

    /* renamed from: o */
    public final void m21184o() {
        PPTOption pPTOptionM21166p = this.f18144e.m21166p();
        String id2 = pPTOptionM21166p != null ? pPTOptionM21166p.getId() : null;
        PPTTemplate pPTTemplateM21188n = TextUtils.isEmpty(id2) ? null : this.f18146g.m21188n(id2);
        if (TextUtils.isEmpty(id2) || pPTTemplateM21188n == null) {
            return;
        }
        this.f18148i.m164509A0().setSceneId(id2);
        this.f18148i.m164509A0().setTemplateId(pPTTemplateM21188n.getId());
        this.f18148i.m164509A0().setTemplateImg(pPTTemplateM21188n.getCover_img());
        MessageCenter.m19324q().m19329E(this.f18148i, new MessageSetting(false));
    }

    /* renamed from: p */
    public final void m21185p(@NonNull PPTOption pPTOption) {
        this.f18144e.m21167q(pPTOption);
        PPTTemplateManager.m19883j().m19888n(pPTOption.getId());
    }

    /* renamed from: q */
    public final void m21186q(PPTOptionData pPTOptionData, String str) {
        if (pPTOptionData == null || pPTOptionData.getSuit_scene() == null) {
            return;
        }
        this.f18144e.m21168r(pPTOptionData.getSuit_scene());
        PPTOption pPTOptionM21177i = m21177i(pPTOptionData.getSuit_scene(), str);
        if (pPTOptionM21177i != null) {
            m21185p(pPTOptionM21177i);
        }
        int iM21165o = pPTOptionM21177i == null ? 0 : this.f18144e.m21165o(pPTOptionM21177i);
        this.f18145f.scrollToPositionWithOffset(iM21165o, iM21165o > 0 ? (int) C5659d.m18810a(getContext(), 30.0f) : 0);
    }

    /* renamed from: r */
    public final void m21187r(String str, PPTTemplateData pPTTemplateData, String str2) {
        PPTOption pPTOptionM21166p;
        if (pPTTemplateData == null || pPTTemplateData.getList() == null || (pPTOptionM21166p = this.f18144e.m21166p()) == null || !TextUtils.equals(pPTOptionM21166p.getId(), str)) {
            return;
        }
        List<PPTTemplate> list = pPTTemplateData.getList();
        this.f18146g.m21194t(str, list);
        PPTTemplate pPTTemplateM21180j = m21180j(str, str2, list);
        if (pPTTemplateM21180j != null) {
            this.f18146g.m21193s(pPTTemplateM21180j);
        }
        int iM21189o = this.f18146g.m21189o(str);
        int iM18810a = (int) C5659d.m18810a(getContext(), 38.0f);
        LinearLayoutManager linearLayoutManager = this.f18147h;
        if (iM21189o <= 0) {
            iM18810a = 0;
        }
        linearLayoutManager.scrollToPositionWithOffset(iM21189o, iM18810a);
    }

    public void setData(C40457p c40457p) {
        this.f18142c.setCurrentState(Lifecycle.State.RESUMED);
        this.f18148i = c40457p;
        PPTTemplateManager.m19883j().m19884i(this, this.f18149j);
        PPTOptionData pPTOptionDataM19885k = PPTTemplateManager.m19883j().m19885k();
        m21186q(pPTOptionDataM19885k, c40457p.m164509A0().getSceneId());
        if (pPTOptionDataM19885k == null) {
            PPTTemplateManager.m19883j().m19887m();
        }
        setVisibility(0);
    }

    public AiPPTStyleView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f18142c = lifecycleRegistry;
        this.f18149j = new C6046a();
        lifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);
        m21178k();
    }

    /* renamed from: g */
    public static PPTOption m21175g(String str, List<PPTOption> list) {
        if (!TextUtils.isEmpty(str) && list != null) {
            for (PPTOption pPTOption : list) {
                if (TextUtils.equals(str, pPTOption.getId())) {
                    return pPTOption;
                }
            }
        }
        return null;
    }

    /* renamed from: h */
    public static PPTTemplate m21176h(String str, List<PPTTemplate> list) {
        if (!TextUtils.isEmpty(str) && list != null) {
            for (PPTTemplate pPTTemplate : list) {
                if (TextUtils.equals(str, pPTTemplate.getId())) {
                    return pPTTemplate;
                }
            }
        }
        return null;
    }

    /* renamed from: i */
    public static PPTOption m21177i(List<PPTOption> list, String str) {
        PPTOption pPTOptionM21175g = m21175g(str, list);
        if (pPTOptionM21175g == null && !list.isEmpty()) {
            return list.get(0);
        }
        return pPTOptionM21175g;
    }

    /* renamed from: k */
    private void m21178k() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_panel_ppt_style, this);
        this.f18143d = (RelativeLayout) viewInflate.findViewById(C5947R.id.rl_ppt_create);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) viewInflate.findViewById(C5947R.id.rv_ppt_scene);
        SwipeRecyclerView swipeRecyclerView2 = (SwipeRecyclerView) viewInflate.findViewById(C5947R.id.rv_ppt_template);
        this.f18143d.setOnClickListener(this);
        swipeRecyclerView.setOnItemClickListener(new InterfaceC37621c() { // from class: s7.c
            @Override // m30.InterfaceC37621c
            /* renamed from: a */
            public final void mo20919a(View view, int i11) {
                this.f145932a.m21181l(view, i11);
            }
        });
        swipeRecyclerView2.setOnItemClickListener(new InterfaceC37621c() { // from class: s7.d
            @Override // m30.InterfaceC37621c
            /* renamed from: a */
            public final void mo20919a(View view, int i11) {
                this.f145933a.m21182m(view, i11);
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        this.f18145f = linearLayoutManager;
        swipeRecyclerView.setLayoutManager(linearLayoutManager);
        AiPPTSceneAdapter aiPPTSceneAdapter = new AiPPTSceneAdapter();
        this.f18144e = aiPPTSceneAdapter;
        aiPPTSceneAdapter.m21169s(-1);
        swipeRecyclerView.setAdapter(this.f18144e);
        swipeRecyclerView2.addItemDecoration(new AiPPTGenerationPanel.C6044a(getContext()));
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(getContext(), 0, false);
        this.f18147h = linearLayoutManager2;
        swipeRecyclerView2.setLayoutManager(linearLayoutManager2);
        AiPPTTemplateAdapter aiPPTTemplateAdapter = new AiPPTTemplateAdapter();
        this.f18146g = aiPPTTemplateAdapter;
        swipeRecyclerView2.setAdapter(aiPPTTemplateAdapter);
    }

    /* renamed from: n */
    public void m21183n() {
        PPTTemplateManager.m19883j().m19891q(this);
        this.f18146g.m21192r();
        setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18143d) {
            m21179f();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
