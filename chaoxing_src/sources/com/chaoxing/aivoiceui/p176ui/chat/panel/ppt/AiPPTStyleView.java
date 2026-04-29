package com.chaoxing.aivoiceui.p176ui.chat.panel.ppt;

import a5.a;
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
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.request.agent.bean.PPTOption;
import com.chaoxing.aicore.request.agent.bean.PPTOptionData;
import com.chaoxing.aicore.request.agent.bean.PPTTemplate;
import com.chaoxing.aicore.request.agent.bean.PPTTemplateData;
import com.chaoxing.aicore.request.agent.ppt.C5374c;
import com.chaoxing.aicore.request.agent.ppt.PPTTemplateManager;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.panel.ppt.AiPPTGenerationPanel;
import com.hjq.shape.layout.ShapeRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.c;
import p363u5.C7387p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiPPTStyleView extends ShapeRelativeLayout implements LifecycleOwner, View.OnClickListener {

    /* renamed from: k */
    public static final int f16413k = 30;

    /* renamed from: l */
    public static final int f16414l = 38;

    /* renamed from: c */
    public final LifecycleRegistry f16415c;

    /* renamed from: d */
    public RelativeLayout f16416d;

    /* renamed from: e */
    public AiPPTSceneAdapter f16417e;

    /* renamed from: f */
    public LinearLayoutManager f16418f;

    /* renamed from: g */
    public AiPPTTemplateAdapter f16419g;

    /* renamed from: h */
    public LinearLayoutManager f16420h;

    /* renamed from: i */
    public C7387p f16421i;

    /* renamed from: j */
    public final PPTTemplateManager.InterfaceC5371c f16422j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.ppt.AiPPTStyleView$a */
    public class C5520a implements PPTTemplateManager.InterfaceC5371c {
        public C5520a() {
        }

        @Override // com.chaoxing.aicore.request.agent.ppt.PPTTemplateManager.InterfaceC5371c
        /* renamed from: a */
        public void mo16633a(String str, PPTTemplateData pPTTemplateData) {
            AiPPTStyleView.this.m17936r(str, pPTTemplateData, TextUtils.equals(str, AiPPTStyleView.this.f16421i.m24731A0().getSceneId()) ? AiPPTStyleView.this.f16421i.m24731A0().getTemplateId() : null);
        }

        @Override // com.chaoxing.aicore.request.agent.ppt.PPTTemplateManager.InterfaceC5371c
        /* renamed from: b */
        public void mo16634b(PPTOptionData pPTOptionData) {
            AiPPTStyleView aiPPTStyleView = AiPPTStyleView.this;
            aiPPTStyleView.m17935q(pPTOptionData, aiPPTStyleView.f16421i.m24731A0().getSceneId());
        }
    }

    public AiPPTStyleView(Context context) {
        this(context, null);
    }

    public AiPPTStyleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public final void m17928f() {
        if (this.f16421i.m24731A0().getCreateState() == 0) {
            return;
        }
        if (getVisibility() == 0) {
            m17933o();
        }
        if (TextUtils.isEmpty(this.f16421i.m24731A0().getTemplateId())) {
            Toast.makeText(getContext(), C5421R.string.cxai_select_template_first, 0).show();
        } else {
            C5374c.m16653s(this.f16421i);
            a.c(getContext());
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f16415c;
    }

    @Nullable
    /* renamed from: j */
    public final PPTTemplate m17929j(String str, String str2, List<PPTTemplate> list) {
        PPTTemplate pPTTemplateM17937n = this.f16419g.m17937n(str);
        if (pPTTemplateM17937n != null) {
            return pPTTemplateM17937n;
        }
        PPTTemplate pPTTemplateM17925h = m17925h(str2, list);
        return (pPTTemplateM17925h != null || list.isEmpty()) ? pPTTemplateM17925h : list.get(0);
    }

    /* renamed from: l */
    public final void m17930l(View view, int i9) {
        m17934p(this.f16417e.m17913n(i9));
    }

    /* renamed from: m */
    public final void m17931m(View view, int i9) {
        this.f16419g.m17942s(this.f16419g.m17939p(i9));
    }

    /* renamed from: o */
    public final void m17933o() {
        PPTOption pPTOptionM17915p = this.f16417e.m17915p();
        String id = pPTOptionM17915p != null ? pPTOptionM17915p.getId() : null;
        PPTTemplate pPTTemplateM17937n = TextUtils.isEmpty(id) ? null : this.f16419g.m17937n(id);
        if (TextUtils.isEmpty(id) || pPTTemplateM17937n == null) {
            return;
        }
        this.f16421i.m24731A0().setSceneId(id);
        this.f16421i.m24731A0().setTemplateId(pPTTemplateM17937n.getId());
        this.f16421i.m24731A0().setTemplateImg(pPTTemplateM17937n.getCover_img());
        MessageCenter.m16064q().m16069E(this.f16421i, new MessageSetting(false));
    }

    /* renamed from: p */
    public final void m17934p(@NonNull PPTOption pPTOption) {
        this.f16417e.m17916q(pPTOption);
        PPTTemplateManager.m16624j().m16629n(pPTOption.getId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public final void m17935q(PPTOptionData pPTOptionData, String str) {
        if (pPTOptionData == null || pPTOptionData.getSuit_scene() == null) {
            return;
        }
        this.f16417e.m17917r(pPTOptionData.getSuit_scene());
        PPTOption pPTOptionM17926i = m17926i(pPTOptionData.getSuit_scene(), str);
        if (pPTOptionM17926i != null) {
            m17934p(pPTOptionM17926i);
        }
        int iM17914o = pPTOptionM17926i == null ? 0 : this.f16417e.m17914o(pPTOptionM17926i);
        this.f16418f.scrollToPositionWithOffset(iM17914o, iM17914o > 0 ? (int) C5133d.m15540a(getContext(), 30.0f) : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public final void m17936r(String str, PPTTemplateData pPTTemplateData, String str2) {
        PPTOption pPTOptionM17915p;
        if (pPTTemplateData == null || pPTTemplateData.getList() == null || (pPTOptionM17915p = this.f16417e.m17915p()) == null || !TextUtils.equals(pPTOptionM17915p.getId(), str)) {
            return;
        }
        List<PPTTemplate> list = pPTTemplateData.getList();
        this.f16419g.m17943t(str, list);
        PPTTemplate pPTTemplateM17929j = m17929j(str, str2, list);
        if (pPTTemplateM17929j != null) {
            this.f16419g.m17942s(pPTTemplateM17929j);
        }
        int iM17938o = this.f16419g.m17938o(str);
        int iM15540a = (int) C5133d.m15540a(getContext(), 38.0f);
        LinearLayoutManager linearLayoutManager = this.f16420h;
        if (iM17938o <= 0) {
            iM15540a = 0;
        }
        linearLayoutManager.scrollToPositionWithOffset(iM17938o, iM15540a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setData(C7387p c7387p) {
        this.f16415c.setCurrentState(Lifecycle.State.RESUMED);
        this.f16421i = c7387p;
        PPTTemplateManager.m16624j().m16625i(this, this.f16422j);
        PPTOptionData pPTOptionDataM16626k = PPTTemplateManager.m16624j().m16626k();
        m17935q(pPTOptionDataM16626k, c7387p.m24731A0().getSceneId());
        if (pPTOptionDataM16626k == null) {
            PPTTemplateManager.m16624j().m16628m();
        }
        setVisibility(0);
    }

    public AiPPTStyleView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f16415c = lifecycleRegistry;
        this.f16422j = new C5520a();
        lifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);
        m17927k();
    }

    /* renamed from: g */
    public static PPTOption m17924g(String str, List<PPTOption> list) {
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
    public static PPTTemplate m17925h(String str, List<PPTTemplate> list) {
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
    public static PPTOption m17926i(List<PPTOption> list, String str) {
        PPTOption pPTOptionM17924g = m17924g(str, list);
        if (pPTOptionM17924g == null && !list.isEmpty()) {
            return list.get(0);
        }
        return pPTOptionM17924g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    private void m17927k() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_panel_ppt_style, this);
        this.f16416d = (RelativeLayout) viewInflate.findViewById(C5421R.id.rl_ppt_create);
        SwipeRecyclerView swipeRecyclerViewFindViewById = viewInflate.findViewById(C5421R.id.rv_ppt_scene);
        SwipeRecyclerView swipeRecyclerViewFindViewById2 = viewInflate.findViewById(C5421R.id.rv_ppt_template);
        this.f16416d.setOnClickListener(this);
        swipeRecyclerViewFindViewById.setOnItemClickListener(new c() { // from class: s7.c
            /* renamed from: a */
            public final void m24172a(View view, int i9) {
                this.f22641a.m17930l(view, i9);
            }
        });
        swipeRecyclerViewFindViewById2.setOnItemClickListener(new c() { // from class: s7.d
            /* renamed from: a */
            public final void m24173a(View view, int i9) {
                this.f22642a.m17931m(view, i9);
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        this.f16418f = linearLayoutManager;
        swipeRecyclerViewFindViewById.setLayoutManager(linearLayoutManager);
        AiPPTSceneAdapter aiPPTSceneAdapter = new AiPPTSceneAdapter();
        this.f16417e = aiPPTSceneAdapter;
        aiPPTSceneAdapter.m17918s(-1);
        swipeRecyclerViewFindViewById.setAdapter(this.f16417e);
        swipeRecyclerViewFindViewById2.addItemDecoration(new AiPPTGenerationPanel.C5518a(getContext()));
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(getContext(), 0, false);
        this.f16420h = linearLayoutManager2;
        swipeRecyclerViewFindViewById2.setLayoutManager(linearLayoutManager2);
        AiPPTTemplateAdapter aiPPTTemplateAdapter = new AiPPTTemplateAdapter();
        this.f16419g = aiPPTTemplateAdapter;
        swipeRecyclerViewFindViewById2.setAdapter(aiPPTTemplateAdapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public void m17932n() {
        PPTTemplateManager.m16624j().m16632q(this);
        this.f16419g.m17941r();
        setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16416d) {
            m17928f();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
