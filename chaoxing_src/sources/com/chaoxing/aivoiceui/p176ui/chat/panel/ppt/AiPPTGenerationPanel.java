package com.chaoxing.aivoiceui.p176ui.chat.panel.ppt;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicore.data.AiPanelPPTData;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.chaoxing.aicore.request.agent.bean.PPTOption;
import com.chaoxing.aicore.request.agent.bean.PPTOptionData;
import com.chaoxing.aicore.request.agent.bean.PPTTemplate;
import com.chaoxing.aicore.request.agent.bean.PPTTemplateData;
import com.chaoxing.aicore.request.agent.ppt.PPTTemplateManager;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.c;
import p334r7.InterfaceC6773a;
import p334r7.InterfaceC6774b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiPPTGenerationPanel extends RelativeLayout implements InterfaceC6773a, View.OnClickListener {

    /* renamed from: g */
    public static final int f16401g = 38;

    /* renamed from: a */
    public ImageView f16402a;

    /* renamed from: b */
    public AiPPTSceneAdapter f16403b;

    /* renamed from: c */
    public AiPPTTemplateAdapter f16404c;

    /* renamed from: d */
    public LinearLayoutManager f16405d;

    /* renamed from: e */
    public AiPanelPPTData f16406e;

    /* renamed from: f */
    public InterfaceC6774b f16407f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.ppt.AiPPTGenerationPanel$a */
    public static class C5518a extends RecyclerView.ItemDecoration {

        /* renamed from: a */
        public final int f16408a;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            rect.right = this.f16408a;
        }

        public C5518a(Context context) {
            this.f16408a = (int) C5133d.m15540a(context, 8.0f);
        }
    }

    public AiPPTGenerationPanel(Context context) {
        this(context, null);
    }

    public AiPPTGenerationPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: g */
    private void m17906g() {
        if (this.f16407f == null || this.f16406e == null || getVisibility() != 0) {
            return;
        }
        this.f16407f.mo17373C6(this.f16406e.getHint());
    }

    /* renamed from: d */
    public void m17907d() {
        this.f16404c.m17941r();
    }

    /* renamed from: e */
    public PPTTemplate m17908e(String str) {
        return this.f16404c.m17937n(str);
    }

    @Override // p334r7.InterfaceC6773a
    public String getChannelId() {
        return AiChannelData.channel_ppt;
    }

    public PPTOption getSelectedScene() {
        return this.f16403b.m17915p();
    }

    /* renamed from: h */
    public final void m17909h(View view, int i9) {
        m17911j(this.f16403b.m17913n(i9));
    }

    /* renamed from: i */
    public final void m17910i(View view, int i9) {
        this.f16404c.m17942s(this.f16404c.m17939p(i9));
    }

    /* renamed from: j */
    public final void m17911j(@NonNull PPTOption pPTOption) {
        this.f16403b.m17916q(pPTOption);
        PPTTemplateManager.m16624j().m16629n(pPTOption.getId());
    }

    /* renamed from: k */
    public void m17912k(String str, PPTTemplateData pPTTemplateData) {
        PPTOption selectedScene;
        if (pPTTemplateData == null || pPTTemplateData.getList() == null || (selectedScene = getSelectedScene()) == null || !TextUtils.equals(selectedScene.getId(), str)) {
            return;
        }
        List<PPTTemplate> list = pPTTemplateData.getList();
        this.f16404c.m17943t(str, list);
        if (this.f16404c.m17937n(str) == null && !list.isEmpty()) {
            this.f16404c.m17942s(list.get(0));
        }
        int iM17938o = this.f16404c.m17938o(str);
        this.f16405d.scrollToPositionWithOffset(iM17938o, iM17938o > 0 ? (int) C5133d.m15540a(getContext(), 38.0f) : 0);
    }

    @Override // p334r7.InterfaceC6773a
    public void setCallback(InterfaceC6774b interfaceC6774b) {
        this.f16407f = interfaceC6774b;
    }

    public void setScene(PPTOptionData pPTOptionData) {
        if (pPTOptionData == null || pPTOptionData.getSuit_scene() == null) {
            return;
        }
        List<PPTOption> suit_scene = pPTOptionData.getSuit_scene();
        this.f16403b.m17917r(suit_scene);
        if (suit_scene.isEmpty()) {
            return;
        }
        m17911j(suit_scene.get(0));
    }

    public AiPPTGenerationPanel(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17905f();
    }

    /* renamed from: f */
    private void m17905f() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_panel_ppt, this);
        this.f16402a = (ImageView) viewInflate.findViewById(C5421R.id.iv_close);
        SwipeRecyclerView swipeRecyclerViewFindViewById = viewInflate.findViewById(C5421R.id.rv_ppt_scene);
        SwipeRecyclerView swipeRecyclerViewFindViewById2 = viewInflate.findViewById(C5421R.id.rv_ppt_template);
        this.f16402a.setOnClickListener(this);
        swipeRecyclerViewFindViewById.setOnItemClickListener(new c() { // from class: s7.a
            /* renamed from: a */
            public final void m24170a(View view, int i9) {
                this.f22639a.m17909h(view, i9);
            }
        });
        swipeRecyclerViewFindViewById2.setOnItemClickListener(new c() { // from class: s7.b
            /* renamed from: a */
            public final void m24171a(View view, int i9) {
                this.f22640a.m17910i(view, i9);
            }
        });
        swipeRecyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        AiPPTSceneAdapter aiPPTSceneAdapter = new AiPPTSceneAdapter();
        this.f16403b = aiPPTSceneAdapter;
        swipeRecyclerViewFindViewById.setAdapter(aiPPTSceneAdapter);
        swipeRecyclerViewFindViewById2.addItemDecoration(new C5518a(getContext()));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        this.f16405d = linearLayoutManager;
        swipeRecyclerViewFindViewById2.setLayoutManager(linearLayoutManager);
        AiPPTTemplateAdapter aiPPTTemplateAdapter = new AiPPTTemplateAdapter();
        this.f16404c = aiPPTTemplateAdapter;
        swipeRecyclerViewFindViewById2.setAdapter(aiPPTTemplateAdapter);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC6774b interfaceC6774b;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16402a && (interfaceC6774b = this.f16407f) != null) {
            interfaceC6774b.mo17368A8();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // p334r7.InterfaceC6773a
    public void setData(AiChannelData aiChannelData) {
        this.f16406e = aiChannelData.getPptData();
        m17906g();
        setScene(PPTTemplateManager.m16624j().m16626k());
    }

    @Override // p334r7.InterfaceC6773a
    /* renamed from: a */
    public String mo17900a(String str, int i9) {
        return str;
    }
}
