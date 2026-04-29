package com.chaoxing.aivoiceui.p209ui.chat.panel.ppt;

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
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicore.data.AiPanelPPTData;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.chaoxing.aicore.request.agent.bean.PPTOption;
import com.chaoxing.aicore.request.agent.bean.PPTOptionData;
import com.chaoxing.aicore.request.agent.bean.PPTTemplate;
import com.chaoxing.aicore.request.agent.bean.PPTTemplateData;
import com.chaoxing.aicore.request.agent.ppt.PPTTemplateManager;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.InterfaceC37621c;
import p912r7.InterfaceC39478a;
import p912r7.InterfaceC39479b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiPPTGenerationPanel extends RelativeLayout implements InterfaceC39478a, View.OnClickListener {

    /* renamed from: g */
    public static final int f18128g = 38;

    /* renamed from: a */
    public ImageView f18129a;

    /* renamed from: b */
    public AiPPTSceneAdapter f18130b;

    /* renamed from: c */
    public AiPPTTemplateAdapter f18131c;

    /* renamed from: d */
    public LinearLayoutManager f18132d;

    /* renamed from: e */
    public AiPanelPPTData f18133e;

    /* renamed from: f */
    public InterfaceC39479b f18134f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.panel.ppt.AiPPTGenerationPanel$a */
    public static class C6044a extends RecyclerView.ItemDecoration {

        /* renamed from: a */
        public final int f18135a;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            rect.right = this.f18135a;
        }

        public C6044a(Context context) {
            this.f18135a = (int) C5659d.m18810a(context, 8.0f);
        }
    }

    public AiPPTGenerationPanel(Context context) {
        this(context, null);
    }

    public AiPPTGenerationPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: g */
    private void m21157g() {
        if (this.f18134f == null || this.f18133e == null || getVisibility() != 0) {
            return;
        }
        this.f18134f.mo20632C6(this.f18133e.getHint());
    }

    /* renamed from: d */
    public void m21158d() {
        this.f18131c.m21192r();
    }

    /* renamed from: e */
    public PPTTemplate m21159e(String str) {
        return this.f18131c.m21188n(str);
    }

    @Override // p912r7.InterfaceC39478a
    public String getChannelId() {
        return "13";
    }

    public PPTOption getSelectedScene() {
        return this.f18130b.m21166p();
    }

    /* renamed from: h */
    public final void m21160h(View view, int i11) {
        m21162j(this.f18130b.m21164n(i11));
    }

    /* renamed from: i */
    public final void m21161i(View view, int i11) {
        this.f18131c.m21193s(this.f18131c.m21190p(i11));
    }

    /* renamed from: j */
    public final void m21162j(@NonNull PPTOption pPTOption) {
        this.f18130b.m21167q(pPTOption);
        PPTTemplateManager.m19883j().m19888n(pPTOption.getId());
    }

    /* renamed from: k */
    public void m21163k(String str, PPTTemplateData pPTTemplateData) {
        PPTOption selectedScene;
        if (pPTTemplateData == null || pPTTemplateData.getList() == null || (selectedScene = getSelectedScene()) == null || !TextUtils.equals(selectedScene.getId(), str)) {
            return;
        }
        List<PPTTemplate> list = pPTTemplateData.getList();
        this.f18131c.m21194t(str, list);
        if (this.f18131c.m21188n(str) == null && !list.isEmpty()) {
            this.f18131c.m21193s(list.get(0));
        }
        int iM21189o = this.f18131c.m21189o(str);
        this.f18132d.scrollToPositionWithOffset(iM21189o, iM21189o > 0 ? (int) C5659d.m18810a(getContext(), 38.0f) : 0);
    }

    @Override // p912r7.InterfaceC39478a
    public void setCallback(InterfaceC39479b interfaceC39479b) {
        this.f18134f = interfaceC39479b;
    }

    public void setScene(PPTOptionData pPTOptionData) {
        if (pPTOptionData == null || pPTOptionData.getSuit_scene() == null) {
            return;
        }
        List<PPTOption> suit_scene = pPTOptionData.getSuit_scene();
        this.f18130b.m21168r(suit_scene);
        if (suit_scene.isEmpty()) {
            return;
        }
        m21162j(suit_scene.get(0));
    }

    public AiPPTGenerationPanel(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21156f();
    }

    /* renamed from: f */
    private void m21156f() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_panel_ppt, this);
        this.f18129a = (ImageView) viewInflate.findViewById(C5947R.id.iv_close);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) viewInflate.findViewById(C5947R.id.rv_ppt_scene);
        SwipeRecyclerView swipeRecyclerView2 = (SwipeRecyclerView) viewInflate.findViewById(C5947R.id.rv_ppt_template);
        this.f18129a.setOnClickListener(this);
        swipeRecyclerView.setOnItemClickListener(new InterfaceC37621c() { // from class: s7.a
            @Override // m30.InterfaceC37621c
            /* renamed from: a */
            public final void mo20919a(View view, int i11) {
                this.f145930a.m21160h(view, i11);
            }
        });
        swipeRecyclerView2.setOnItemClickListener(new InterfaceC37621c() { // from class: s7.b
            @Override // m30.InterfaceC37621c
            /* renamed from: a */
            public final void mo20919a(View view, int i11) {
                this.f145931a.m21161i(view, i11);
            }
        });
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        AiPPTSceneAdapter aiPPTSceneAdapter = new AiPPTSceneAdapter();
        this.f18130b = aiPPTSceneAdapter;
        swipeRecyclerView.setAdapter(aiPPTSceneAdapter);
        swipeRecyclerView2.addItemDecoration(new C6044a(getContext()));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        this.f18132d = linearLayoutManager;
        swipeRecyclerView2.setLayoutManager(linearLayoutManager);
        AiPPTTemplateAdapter aiPPTTemplateAdapter = new AiPPTTemplateAdapter();
        this.f18131c = aiPPTTemplateAdapter;
        swipeRecyclerView2.setAdapter(aiPPTTemplateAdapter);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC39479b interfaceC39479b;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18129a && (interfaceC39479b = this.f18134f) != null) {
            interfaceC39479b.mo20627A8();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // p912r7.InterfaceC39478a
    public void setData(AiChannelData aiChannelData) {
        this.f18133e = aiChannelData.getPptData();
        m21157g();
        setScene(PPTTemplateManager.m19883j().m19885k());
    }

    @Override // p912r7.InterfaceC39478a
    /* renamed from: a */
    public String mo21151a(String str, int i11) {
        return str;
    }
}
