package com.chaoxing.aivoiceui.p176ui.chat;

import a5.a;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicommon.utils.C5138i;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.coze.C5183k;
import com.chaoxing.aicore.data.AiSearchTextResult;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5284o;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiAssistMessage;
import com.chaoxing.aicore.persistent.message.model.AiTipMessage;
import com.chaoxing.aicore.persistent.message.model.MessageReadState;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.persistent.message.stream.C5303c;
import com.chaoxing.aicore.platform.star.multimodal.AiChannelVisible;
import com.chaoxing.aicore.tencent.tts.TencentFlowingTTS;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.C5422a;
import com.chaoxing.aivoiceui.event.AiCheckEvent;
import com.chaoxing.aivoiceui.event.AiSettingEvent;
import com.chaoxing.aivoiceui.p176ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p176ui.AiChatParams;
import com.chaoxing.aivoiceui.p176ui.C5467c;
import com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment;
import com.chaoxing.aivoiceui.p176ui.chat.AiChatViewModel;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.AiChatAdapter;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.RecyclerItemClickListener;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.StickHeaderView;
import com.chaoxing.aivoiceui.p176ui.chat.adapter.widget.MessageBottomBar;
import com.chaoxing.aivoiceui.p176ui.chat.input.AiInputCardContainer;
import com.chaoxing.aivoiceui.p176ui.chat.input.AiInputLayout;
import com.chaoxing.aivoiceui.p176ui.chat.input.VoicePromptView;
import com.chaoxing.aivoiceui.p176ui.chat.keyboard.AiKeyboardRegion;
import com.chaoxing.aivoiceui.p176ui.chat.keyboard.AiPanelLayout;
import com.chaoxing.aivoiceui.p176ui.chat.panel.MultimodalCardPanel;
import com.chaoxing.aivoiceui.p176ui.chat.panel.question.category.BottomChannelFrameLayout;
import com.chaoxing.aivoiceui.p176ui.chat.panel.tool.AiToolPanelFragment;
import com.chaoxing.aivoiceui.p176ui.chat.panel.tool.display.AiChooseFileAnalysisView;
import com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue;
import com.chaoxing.aivoiceui.p176ui.chat.refsource.RefSourceDetailFragment;
import com.chaoxing.aivoiceui.p176ui.chat.selection.C5550e;
import com.chaoxing.aivoiceui.p176ui.chat.selection.C5560o;
import com.chaoxing.aivoiceui.p176ui.chat.selection.ViewOnClickListenerC5549d;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiAnchorView;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiChatItemDecoration;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiChatLoadMoreFooter;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiChatRecyclerView;
import com.chaoxing.aivoiceui.p176ui.chat.widget.GestureRelativeLayout;
import com.chaoxing.aivoiceui.p176ui.coze.view.CozeToolBar;
import com.chaoxing.aivoiceui.p176ui.share.ShareManager;
import com.chaoxing.aivoiceui.p176ui.share.SharePanel;
import com.chaoxing.aivoiceui.p176ui.view.AiErrorView;
import com.chaoxing.aivoiceui.p176ui.view.AiTabBar;
import com.chaoxing.aivoiceui.p176ui.view.AiToolbar;
import com.chaoxing.android.log.d;
import com.chaoxing.android.log.o;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Collections;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p029c5.C2673a;
import p031c7.C2680a;
import p219g7.C5921j;
import p257k5.C6099a;
import p259k7.C6107c;
import p267l5.C6135c;
import p267l5.InterfaceC6134b;
import p279m7.C6248h;
import p279m7.InterfaceC6246f;
import p324q7.C6698c;
import p333r6.AbstractC6767b;
import p334r7.InterfaceC6773a;
import p334r7.InterfaceC6774b;
import p363u5.AbstractC7384m;
import p363u5.C7377f;
import p384w6.AbstractC7690a;
import p385w7.InterfaceC7696f;
import p385w7.InterfaceC7697g;
import p414z6.C7910b;
import p416z8.C7929i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AiBaseChatFragment extends AiBaseFragment implements C6698c.b, InterfaceC6246f, MessageCenter.InterfaceC5257a, InterfaceC7696f, InterfaceC6774b {

    /* renamed from: P */
    public static final int f16023P = 20;

    /* renamed from: Q */
    public static final String f16024Q = "chat_params";

    /* renamed from: A */
    public MultimodalCardPanel f16025A;

    /* renamed from: B */
    public TextView f16026B;

    /* renamed from: C */
    public SharePanel f16027C;

    /* renamed from: E */
    public AiChatViewModel f16029E;

    /* renamed from: F */
    public C6698c f16030F;

    /* renamed from: G */
    public AbstractC7690a f16031G;

    /* renamed from: H */
    public int f16032H;

    /* renamed from: J */
    public boolean f16034J;

    /* renamed from: e */
    public GestureRelativeLayout f16040e;

    /* renamed from: f */
    public View f16041f;

    /* renamed from: g */
    public AiErrorView f16042g;

    /* renamed from: h */
    public StickHeaderView f16043h;

    /* renamed from: i */
    public View f16044i;

    /* renamed from: j */
    public View f16045j;

    /* renamed from: k */
    public AiTabBar f16046k;

    /* renamed from: l */
    public CozeToolBar f16047l;

    /* renamed from: m */
    public AiToolbar f16048m;

    /* renamed from: n */
    public AiChatRecyclerView f16049n;

    /* renamed from: o */
    public LinearLayoutManager f16050o;

    /* renamed from: p */
    public AiChatAdapter f16051p;

    /* renamed from: q */
    public AiChatLoadMoreFooter f16052q;

    /* renamed from: r */
    public BottomChannelFrameLayout f16053r;

    /* renamed from: s */
    public VoicePromptView f16054s;

    /* renamed from: t */
    public AiInputLayout f16055t;

    /* renamed from: u */
    public AiChooseFileAnalysisView f16056u;

    /* renamed from: v */
    public AiInputCardContainer f16057v;

    /* renamed from: w */
    public AiKeyboardRegion f16058w;

    /* renamed from: x */
    public AiPanelLayout f16059x;

    /* renamed from: y */
    public FrameLayout f16060y;

    /* renamed from: z */
    public FrameLayout f16061z;

    /* renamed from: D */
    public AiChatParams f16028D = new AiChatParams();

    /* renamed from: I */
    public final ShareManager f16033I = new ShareManager();

    /* renamed from: K */
    public final RecyclerView.OnItemTouchListener f16035K = new C5473a();

    /* renamed from: L */
    public final AiInputLayout.InterfaceC5516a f16036L = new C5474b();

    /* renamed from: M */
    public final InterfaceC7697g f16037M = new InterfaceC7697g() { // from class: l7.g
        @Override // p385w7.InterfaceC7697g
        /* renamed from: a */
        public final void mo20625a(View view, int i9) {
            AiBaseChatFragment.m17361u9(this.f19039a, view, i9);
        }
    };

    /* renamed from: N */
    public final TencentFlowingTTS.InterfaceC5405a f16038N = new C5475c();

    /* renamed from: O */
    public final InterfaceC6134b f16039O = new C5476d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.AiBaseChatFragment$a */
    public class C5473a extends RecyclerItemClickListener {
        public C5473a() {
        }

        @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.RecyclerItemClickListener
        /* renamed from: b */
        public void mo17440b(View view, int i9) {
            int iM18341l = AiBaseChatFragment.this.f16049n.m18341l(i9);
            AbstractC7384m abstractC7384mM17637p = AiBaseChatFragment.this.f16051p.m17637p(iM18341l);
            if (abstractC7384mM17637p == null || !abstractC7384mM17637p.mo24610H()) {
                return;
            }
            if (!abstractC7384mM17637p.m24665G() && AiBaseChatFragment.this.f16051p.m17638q().size() >= 20) {
                C5138i.m15597k(AiBaseChatFragment.this.requireContext(), String.format(AiBaseChatFragment.this.getString(C5421R.string.cxai_share_limit), 20)).m15609n(17, 0, 0).m15614s();
                return;
            }
            abstractC7384mM17637p.m24695g0(!abstractC7384mM17637p.m24665G());
            AiBaseChatFragment.this.f16051p.notifyItemChanged(iM18341l, new C6248h(C6248h.f19201b));
            AiBaseChatFragment aiBaseChatFragment = AiBaseChatFragment.this;
            aiBaseChatFragment.f16043h.m17657f(aiBaseChatFragment.f16049n, i9, abstractC7384mM17637p);
            AiBaseChatFragment.this.f16033I.m18799r().m25834e(view.findViewById(C5421R.id.csl_content), abstractC7384mM17637p);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.AiBaseChatFragment$b */
    public class C5474b implements AiInputLayout.InterfaceC5516a {
        public C5474b() {
        }

        @Override // com.chaoxing.aivoiceui.p176ui.chat.input.AiInputLayout.InterfaceC5516a
        /* renamed from: a */
        public void mo17441a(AiInputLayout.TouchState touchState) {
            AiBaseChatFragment.this.m17381H9(touchState);
        }

        @Override // com.chaoxing.aivoiceui.p176ui.chat.input.AiInputLayout.InterfaceC5516a
        /* renamed from: b */
        public void mo17442b(View view) {
            if (view == AiBaseChatFragment.this.f16055t.m17860j()) {
                AiBaseChatFragment.this.m17437xa();
            } else if (view == AiBaseChatFragment.this.f16055t.m17855E()) {
                AiBaseChatFragment.this.m17402Y9();
            }
        }

        @Override // com.chaoxing.aivoiceui.p176ui.chat.input.AiInputLayout.InterfaceC5516a
        /* renamed from: c */
        public void mo17443c(String str) {
            AiBaseChatFragment aiBaseChatFragment = AiBaseChatFragment.this;
            boolean zMo17422na = true;
            aiBaseChatFragment.f16034J = true;
            if (aiBaseChatFragment.f16025A.m17897e()) {
                zMo17422na = AiBaseChatFragment.this.mo17422na(str);
            } else if (AiBaseChatFragment.this.f16056u.getVisibility() == 0) {
                AiBaseChatFragment.this.mo17419la(str);
                AiBaseChatFragment.this.f16056u.m18046j();
            } else {
                AiBaseChatFragment.this.mo17421ma(str);
            }
            if (zMo17422na) {
                AiBaseChatFragment.this.mo17384K9();
                AiBaseChatFragment.this.mo17429r8();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.AiBaseChatFragment$c */
    public class C5475c implements TencentFlowingTTS.InterfaceC5405a {
        public C5475c() {
        }

        @Override // com.chaoxing.aicore.tencent.tts.TencentFlowingTTS.InterfaceC5405a
        /* renamed from: a */
        public void mo16918a(String str, TencentFlowingTTS.State state) {
            AiBaseChatFragment.this.f16029E.m17457I(str, state);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.AiBaseChatFragment$d */
    public class C5476d extends C6135c {
        public C5476d() {
        }

        @Override // p267l5.C6135c, p267l5.InterfaceC6134b
        /* renamed from: a */
        public void mo17444a(String str, boolean z9) {
            if (str == null || str.trim().isEmpty()) {
                AiBaseChatFragment.this.m17418ka(AiChannelVisible.anim_show);
                C5138i.m15596j(AiBaseChatFragment.this.requireContext(), C5421R.string.cxai_not_recognize_text).m15609n(17, 0, 0).m15614s();
            } else {
                AiBaseChatFragment.this.f16055t.m17873y(str);
                a.n(AiBaseChatFragment.this.getContext());
            }
        }

        @Override // p267l5.C6135c, p267l5.InterfaceC6134b
        /* renamed from: c */
        public void mo17446c(int i9) {
            AiBaseChatFragment.this.f16055t.setVoiceDecibel(i9);
        }

        @Override // p267l5.C6135c, p267l5.InterfaceC6134b
        /* renamed from: b */
        public void mo17445b(int i9, String str) {
            String strM2185b = C2673a.m2185b(i9);
            if (!TextUtils.isEmpty(strM2185b)) {
                C5138i.m15597k(AiBaseChatFragment.this.getContext(), strM2185b).m15614s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.AiBaseChatFragment$e */
    public class C5477e extends ViewOnClickListenerC5549d.b {

        /* renamed from: a */
        public final /* synthetic */ AbstractC7384m f16066a;

        public C5477e(AbstractC7384m abstractC7384m) {
            this.f16066a = abstractC7384m;
        }

        @Override // com.chaoxing.aivoiceui.p176ui.chat.selection.ViewOnClickListenerC5549d.b, com.chaoxing.aivoiceui.p176ui.chat.selection.ViewOnClickListenerC5549d.a
        /* renamed from: a */
        public void mo17447a(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view) {
            AiBaseChatFragment.this.mo17387N6(viewOnClickListenerC5549d, view, this.f16066a);
        }
    }

    /* renamed from: u9 */
    public static /* synthetic */ void m17361u9(AiBaseChatFragment aiBaseChatFragment, View view, int i9) {
        if (i9 == -1) {
            aiBaseChatFragment.m17374C9();
        } else {
            aiBaseChatFragment.m17380G9(i9);
        }
    }

    /* renamed from: E9 */
    public abstract AbstractC6767b mo17377E9();

    /* renamed from: F9 */
    public abstract String mo17378F9();

    /* renamed from: M9 */
    public abstract void mo17386M9();

    /* renamed from: P9 */
    public abstract boolean mo17390P9();

    /* renamed from: U9 */
    public abstract void mo17396U9(List<AiAnalysisFile> list);

    /* renamed from: Z9 */
    public abstract void mo17403Z9();

    /* renamed from: ca */
    public abstract void mo17406ca(int i9);

    /* renamed from: fa */
    public final void m17409fa(final AbstractC7384m abstractC7384m) {
        abstractC7384m.m24695g0(true);
        EventBus.getDefault().post(AiCheckEvent.m16999b(this.f16028D.getFrom() == 1 ? AiCheckEvent.From.activity_agent : AiCheckEvent.From.home));
        this.f16049n.postDelayed(new Runnable() { // from class: l7.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f19062a.m17432sa(abstractC7384m);
            }
        }, 200L);
    }

    /* renamed from: ga */
    public abstract AiPlatform mo17411ga();

    /* renamed from: la */
    public abstract void mo17419la(String str);

    /* renamed from: ma */
    public abstract void mo17421ma(String str);

    /* renamed from: na */
    public abstract boolean mo17422na(String str);

    /* renamed from: ra */
    public abstract void mo17430ra();

    /* renamed from: wa */
    public abstract void mo17436wa(AiPrologue.State state);

    /* renamed from: t9 */
    public static /* synthetic */ void m17360t9(final AiBaseChatFragment aiBaseChatFragment) {
        aiBaseChatFragment.f16027C.m18807c();
        aiBaseChatFragment.f16027C.post(new Runnable() { // from class: l7.h
            @Override // java.lang.Runnable
            public final void run() {
                AiBaseChatFragment aiBaseChatFragment2 = this.f19041a;
                aiBaseChatFragment2.f16033I.m18799r().m25835f(aiBaseChatFragment2.f16027C.f17068a);
            }
        });
    }

    /* renamed from: w9 */
    public static /* synthetic */ void m17363w9(AiBaseChatFragment aiBaseChatFragment) {
        if (aiBaseChatFragment.f16049n.m18344p()) {
            aiBaseChatFragment.mo17429r8();
        }
    }

    /* renamed from: x9 */
    public static /* synthetic */ void m17364x9(AiBaseChatFragment aiBaseChatFragment, int i9, AbstractC7384m abstractC7384m) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = aiBaseChatFragment.f16049n.findViewHolderForAdapterPosition(i9);
        o oVarU = d.d().u();
        StringBuilder sb = new StringBuilder();
        sb.append("shot start:");
        sb.append(viewHolderFindViewHolderForAdapterPosition != null);
        oVarU.d("shotter::", sb.toString());
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            aiBaseChatFragment.f16033I.m18799r().m25834e(viewHolderFindViewHolderForAdapterPosition.itemView.findViewById(C5421R.id.csl_content), abstractC7384m);
        }
    }

    /* renamed from: y9 */
    public static /* synthetic */ void m17365y9(AiBaseChatFragment aiBaseChatFragment, int i9) {
        if (!aiBaseChatFragment.f16049n.m18344p() || i9 <= 0) {
            return;
        }
        aiBaseChatFragment.f16049n.smoothScrollBy(0, i9 + aiBaseChatFragment.f16032H);
    }

    @Override // p324q7.C6698c.b
    /* renamed from: A4 */
    public void mo17367A4(boolean z9) {
        this.f16040e.setKeyboardState(true);
        m17294p9(false);
        C5550e.m18197c().m18201e(null);
        mo17429r8();
    }

    /* renamed from: B9 */
    public final void m17371B9() {
        this.f16048m.setVisibility(8);
        this.f16049n.setCheckMode(false);
        this.f16049n.removeOnItemTouchListener(this.f16035K);
        this.f16051p.m17645x(false);
        this.f16040e.setPadding(0, 0, 0, 0);
        this.f16043h.m17654c(this.f16049n, false);
        this.f16033I.m18796o();
        this.f16049n.post(new Runnable() { // from class: l7.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f19043a.f16027C.m18806b();
            }
        });
    }

    @Override // p334r7.InterfaceC6774b
    /* renamed from: C6 */
    public void mo17373C6(String str) {
        this.f16055t.m17870v(str);
    }

    /* renamed from: C9 */
    public final void m17374C9() {
        if (this.f16055t.m17855E().m18030b()) {
            return;
        }
        mo17384K9();
        this.f16030F.m22097r(this.f16060y, false);
    }

    @Override // p385w7.InterfaceC7696f
    /* renamed from: D7 */
    public void mo17375D7() {
        this.f16055t.mo17375D7();
    }

    /* renamed from: D9 */
    public void m17376D9() {
        this.f16030F.m22090k();
    }

    @Override // p279m7.InterfaceC6246f
    /* renamed from: G5 */
    public void mo17379G5(boolean z9, int i9) {
        if (i9 < 0 || i9 >= this.f16051p.getItemCount()) {
            return;
        }
        if (z9) {
            this.f16050o.smoothScrollToPosition(this.f16049n, null, i9);
        } else {
            this.f16050o.scrollToPosition(i9);
        }
    }

    /* renamed from: G9 */
    public final void m17380G9(int i9) {
        String strM18047k = this.f16056u.m18047k(i9);
        if (TextUtils.isEmpty(strM18047k)) {
            return;
        }
        this.f16055t.m17873y(strM18047k);
    }

    /* renamed from: H9 */
    public void m17381H9(AiInputLayout.TouchState touchState) {
        this.f16054s.setPromptByTouchState(touchState);
        if (touchState == AiInputLayout.TouchState.start) {
            m17370Aa();
            return;
        }
        if (touchState == AiInputLayout.TouchState.finish) {
            m17294p9(true);
            m17418ka(AiChannelVisible.anim_show);
            a5.d.i().r();
        } else if (touchState == AiInputLayout.TouchState.cancel) {
            m17294p9(true);
            m17418ka(AiChannelVisible.anim_show);
            a5.d.i().d();
        }
    }

    /* renamed from: I9 */
    public void m17382I9() {
        this.f16041f.setVisibility(8);
    }

    /* renamed from: J9 */
    public void m17383J9() {
        this.f16030F.m22091l();
        this.f16059x.mo17887a(this.f16061z);
    }

    /* renamed from: N9 */
    public void mo17388N9() {
        this.f16040e.setCallback(new GestureRelativeLayout.InterfaceC5577b() { // from class: l7.r
            @Override // com.chaoxing.aivoiceui.p176ui.chat.widget.GestureRelativeLayout.InterfaceC5577b
            /* renamed from: a */
            public final void mo18387a() {
                this.f19065a.m17376D9();
            }
        });
        this.f16048m.setCallback(new AiToolbar.InterfaceC5617a() { // from class: l7.s
            @Override // com.chaoxing.aivoiceui.p176ui.view.AiToolbar.InterfaceC5617a
            /* renamed from: a */
            public final void mo18865a(AiToolbar aiToolbar, View view) {
                this.f19068a.m17408ea(aiToolbar, view);
            }
        });
        this.f16049n.setOnRefreshListener(new AiChatRecyclerView.InterfaceC5568f() { // from class: l7.b
            @Override // com.chaoxing.aivoiceui.p176ui.chat.widget.AiChatRecyclerView.InterfaceC5568f
            public final void onRefresh() {
                this.f19028a.mo17403Z9();
            }
        });
        this.f16049n.setLoadMoreListener(new AiChatRecyclerView.InterfaceC5565c() { // from class: l7.c
            @Override // com.chaoxing.aivoiceui.p176ui.chat.widget.AiChatRecyclerView.InterfaceC5565c
            /* renamed from: b */
            public final void mo18350b() {
                this.f19031a.mo17403Z9();
            }
        });
        this.f16049n.setOnBlankSpaceClickListener(new AiChatRecyclerView.InterfaceC5567e() { // from class: l7.d
            @Override // com.chaoxing.aivoiceui.p176ui.chat.widget.AiChatRecyclerView.InterfaceC5567e
            public final void onClick() {
                this.f19033a.m17395T9();
            }
        });
        this.f16042g.setCallback(new AiErrorView.InterfaceC5614a() { // from class: l7.e
            @Override // com.chaoxing.aivoiceui.p176ui.view.AiErrorView.InterfaceC5614a
            /* renamed from: a */
            public final void mo18857a(int i9) {
                this.f19035a.mo17406ca(i9);
            }
        });
        this.f16055t.setCallback(this.f16036L);
        this.f16056u.setFileChooseCallback(this);
        this.f16056u.setFileOptionCallback(this.f16037M);
        this.f16025A.setCallback(this);
        this.f16027C.setCallback(new SharePanel.InterfaceC5611b() { // from class: l7.f
            @Override // com.chaoxing.aivoiceui.p176ui.share.SharePanel.InterfaceC5611b
            /* renamed from: a */
            public final void mo18811a(View view) {
                this.f19037a.m17407da(view);
            }
        });
        EventBus.getDefault().register(this);
        MessageCenter.m16064q().m16071k(this);
    }

    /* renamed from: O9 */
    public final boolean m17389O9(AbstractC7384m abstractC7384m) {
        if ((abstractC7384m instanceof C7377f) && !((C7377f) abstractC7384m).m24621x0()) {
            return true;
        }
        if (!(abstractC7384m instanceof AiAssistMessage)) {
            return false;
        }
        AiAssistMessage aiAssistMessage = (AiAssistMessage) abstractC7384m;
        if (aiAssistMessage.m16157C0() == AiAssistMessage.AType.wake_up) {
            this.f16055t.setInputText("");
        } else if (aiAssistMessage.m16157C0() == AiAssistMessage.AType.rel_question) {
            this.f16029E.m17456H(aiAssistMessage);
        } else if (aiAssistMessage.m16157C0() == AiAssistMessage.AType.wait) {
            this.f16029E.m17455G(aiAssistMessage);
        } else if (aiAssistMessage.m16157C0() == AiAssistMessage.AType.image_info) {
            if (this.f16029E.m17454F(aiAssistMessage)) {
                mo17429r8();
            }
        } else if (aiAssistMessage.m16157C0() == AiAssistMessage.AType.summery) {
            m17400X9(aiAssistMessage);
        }
        return true;
    }

    /* renamed from: Q9 */
    public void m17391Q9(String str) {
        this.f16050o.scrollToPosition(this.f16049n.m18339j(Math.max(this.f16029E.m17477u(str), 0)));
    }

    @Override // p279m7.InterfaceC6246f
    /* renamed from: R2 */
    public void mo17392R2(final int i9) {
        if (this.f16032H == 0) {
            this.f16032H = (int) C5133d.m15540a(requireContext(), 20.0f);
        }
        this.f16049n.post(new Runnable() { // from class: l7.j
            @Override // java.lang.Runnable
            public final void run() {
                AiBaseChatFragment.m17365y9(this.f19045a, i9);
            }
        });
    }

    /* renamed from: R9 */
    public void m17393R9() {
        C6698c c6698c = new C6698c(m17289k9(), this.f16055t, this.f16058w, this.f16059x);
        this.f16030F = c6698c;
        c6698c.m22100u(this);
    }

    @Override // com.chaoxing.aicore.persistent.message.MessageCenter.InterfaceC5257a
    /* renamed from: S8 */
    public void mo16085S8() throws Resources.NotFoundException {
        if (this.f16029E.m17460d()) {
            this.f16055t.m17872x(false);
        }
    }

    /* renamed from: S9 */
    public void mo17394S9() {
        this.f16029E.m17474r().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f19048a.mo17405ba((C6099a) obj);
            }
        });
        this.f16029E.m17473q().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f19050a.m17404aa((AiChatViewModel.C5479b) obj);
            }
        });
        this.f16029E.m17471o().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f19052a.mo17396U9((List) obj);
            }
        });
        this.f16029E.m17470n().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f19054a.f16053r.m17974e((AiChannelVisible) obj);
            }
        });
    }

    /* renamed from: T9 */
    public void m17395T9() {
        if (this.f16030F.m22093n()) {
            return;
        }
        m17376D9();
    }

    @Override // p385w7.InterfaceC7696f
    /* renamed from: Y8 */
    public void mo17401Y8() {
        this.f16055t.mo17401Y8();
        this.f16054s.m17881d();
        m17418ka(AiChannelVisible.anim_show);
    }

    /* renamed from: aa */
    public void m17404aa(AiChatViewModel.C5479b c5479b) {
        this.f16051p.m17634B(c5479b.f16079a, this.f16029E.m17464h(c5479b.f16079a, this.f16051p.m17636o()));
        if (c5479b.f16080b) {
            if (c5479b.f16081c || this.f16049n.m18344p()) {
                mo17429r8();
            }
        }
    }

    /* renamed from: da */
    public void m17407da(View view) {
        List<AbstractC7384m> listM17638q = this.f16051p.m17638q();
        if (listM17638q.isEmpty()) {
            C5138i.m15596j(requireContext(), C5421R.string.cxai_please_select_share_message).m15609n(17, 0, 0).m15614s();
            return;
        }
        Collections.reverse(listM17638q);
        SharePanel sharePanel = this.f16027C;
        if (view == sharePanel.f17069b) {
            this.f16033I.m18801u(requireContext(), listM17638q);
            return;
        }
        if (view == sharePanel.f17070c) {
            this.f16033I.m18804y(requireActivity(), listM17638q);
            return;
        }
        if (view == sharePanel.f17071d) {
            this.f16033I.m18795n(requireActivity(), listM17638q);
        } else if (view == sharePanel.f17072e) {
            this.f16033I.m18793j(requireContext(), listM17638q);
        } else if (view == sharePanel.f17073f) {
            this.f16033I.m18794m(requireContext(), listM17638q);
        }
    }

    @Override // p279m7.InterfaceC6246f
    /* renamed from: g5 */
    public AbstractC7690a mo17410g5(WebView webView) {
        if (this.f16031G == null) {
            this.f16031G = C7910b.m26178b().mo26162l(this, webView);
        }
        return this.f16031G;
    }

    @Override // p324q7.C6698c.b
    /* renamed from: h0 */
    public void mo17412h0(boolean z9) {
        if (z9) {
            return;
        }
        this.f16040e.setKeyboardState(false);
        m17294p9(true);
    }

    public void initView(@NonNull View view) {
        this.f16040e = (GestureRelativeLayout) view.findViewById(C5421R.id.rl_gesture);
        this.f16041f = view.findViewById(C5421R.id.view_loading);
        this.f16042g = (AiErrorView) view.findViewById(C5421R.id.view_error);
        this.f16043h = (StickHeaderView) requireView().findViewById(C5421R.id.view_sticky_header);
        this.f16044i = view.findViewById(C5421R.id.iv_top_tag);
        this.f16045j = view.findViewById(C5421R.id.rl_toolbar_container);
        this.f16046k = (AiTabBar) view.findViewById(C5421R.id.view_tabBar);
        this.f16047l = (CozeToolBar) view.findViewById(C5421R.id.view_coze_toolbar);
        this.f16048m = (AiToolbar) view.findViewById(C5421R.id.view_share_toolbar);
        this.f16049n = (AiChatRecyclerView) view.findViewById(C5421R.id.rv_chat);
        this.f16053r = (BottomChannelFrameLayout) view.findViewById(C5421R.id.fl_multimodal_channel);
        this.f16054s = (VoicePromptView) view.findViewById(C5421R.id.view_voice_prompt);
        AiInputLayout aiInputLayout = (AiInputLayout) view.findViewById(C5421R.id.view_input_layout);
        this.f16055t = aiInputLayout;
        this.f16056u = (AiChooseFileAnalysisView) aiInputLayout.findViewById(C5421R.id.view_choose_file);
        this.f16057v = (AiInputCardContainer) view.findViewById(C5421R.id.card_input_container);
        this.f16058w = (AiKeyboardRegion) view.findViewById(C5421R.id.view_keyboard_region);
        this.f16059x = (AiPanelLayout) view.findViewById(C5421R.id.view_panel_container);
        this.f16060y = (FrameLayout) view.findViewById(C5421R.id.fl_tool_panel);
        this.f16025A = (MultimodalCardPanel) view.findViewById(C5421R.id.panel_multimodal_card_container);
        this.f16061z = (FrameLayout) view.findViewById(C5421R.id.fl_multimodal_bottom_panel);
        this.f16026B = (TextView) view.findViewById(C5421R.id.tv_risk_warning);
        SharePanel sharePanel = (SharePanel) view.findViewById(C5421R.id.view_share_panel);
        this.f16027C = sharePanel;
        sharePanel.m18809e();
    }

    @Override // p385w7.InterfaceC7696f
    /* renamed from: j6 */
    public void mo17415j6(boolean z9) {
        this.f16055t.mo17415j6(z9);
    }

    /* renamed from: ka */
    public void m17418ka(AiChannelVisible aiChannelVisible) {
        boolean zIsAtLeast = aiChannelVisible.isAtLeast(AiChannelVisible.show);
        if (!zIsAtLeast || this.f16056u.getChooseFileList().isEmpty()) {
            if (zIsAtLeast && !this.f16025A.m17897e()) {
                this.f16029E.m17470n().setValue(aiChannelVisible);
            }
            if (zIsAtLeast || !this.f16053r.m17973d()) {
                return;
            }
            this.f16029E.m17470n().setValue(aiChannelVisible);
        }
    }

    @Override // p279m7.InterfaceC6246f
    /* renamed from: m */
    public void mo17420m(View view, int i9) {
        AbstractC7384m abstractC7384mM17637p = this.f16051p.m17637p(this.f16049n.m18341l(i9));
        C5560o c5560o = new C5560o(0);
        c5560o.m18296g(C5284o.m16197e(abstractC7384mM17637p));
        c5560o.m18298i(C5284o.m16198f(abstractC7384mM17637p));
        m17435va(view, abstractC7384mM17637p, c5560o);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment
    /* renamed from: o9 */
    public void mo17293o9(boolean z9) {
        if (z9) {
            m17414ia();
            if (MessageCenter.m16064q().m16074n()) {
                mo17429r8();
            }
        } else {
            m17372Ba();
            m17376D9();
        }
        C6698c c6698c = this.f16030F;
        if (c6698c != null) {
            c6698c.m22099t(z9);
        }
    }

    /* renamed from: oa */
    public final void m17423oa() {
        C7929i.m26269a(this.f16049n);
        this.f16049n.addItemDecoration(new AiChatItemDecoration(requireContext(), 20));
        this.f16052q = new AiChatLoadMoreFooter(getContext());
        this.f16049n.m18337g(new AiAnchorView(getContext()));
        this.f16049n.m18336f(this.f16052q);
        this.f16049n.setLoadMoreView(this.f16052q);
        AiChatAdapter aiChatAdapter = new AiChatAdapter();
        this.f16051p = aiChatAdapter;
        aiChatAdapter.m17644w(this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, true);
        this.f16050o = linearLayoutManager;
        linearLayoutManager.setStackFromEnd(true);
        this.f16049n.setLayoutManager(this.f16050o);
        this.f16049n.setAdapter(this.f16051p);
    }

    @Subscribe
    public void onReceiveAiSettingEvent(AiSettingEvent aiSettingEvent) {
        if (aiSettingEvent.f15743a != AiSettingEvent.Type.speak || aiSettingEvent.f15745c) {
            return;
        }
        this.f16029E.m17452D();
    }

    @Subscribe
    public void onReceiveChatPageRefresh(C2680a c2680a) {
        if (c2680a.f2238b != mo17411ga()) {
            return;
        }
        if (c2680a.f2238b == AiPlatform.star || TextUtils.equals(c2680a.f2237a, mo17378F9())) {
            mo17429r8();
        }
    }

    @Subscribe
    public void onReceiveCheckEvent(AiCheckEvent aiCheckEvent) {
        if (aiCheckEvent.f15741a == AiCheckEvent.CheckType.check) {
            m17439za();
        } else {
            m17371B9();
        }
    }

    @Override // p279m7.InterfaceC6246f
    /* renamed from: p4 */
    public void mo17424p4(String str) {
        this.f16055t.setInputText(str);
        if (this.f16055t.m17861m()) {
            this.f16055t.m17854D();
        }
    }

    @Override // p279m7.InterfaceC6246f
    /* renamed from: p6 */
    public void mo17425p6(AbstractC7384m abstractC7384m) throws Resources.NotFoundException {
        this.f16055t.m17872x(false);
        this.f16049n.post(new Runnable() { // from class: l7.o
            @Override // java.lang.Runnable
            public final void run() {
                AiBaseChatFragment.m17363w9(this.f19056a);
            }
        });
    }

    /* renamed from: pa */
    public void m17426pa() {
        this.f16048m.setLeftText(C5421R.string.cxai_cancel);
        this.f16048m.setTitle(getString(C5421R.string.cxai_choose_share_content));
        this.f16048m.getTagView().setVisibility(this.f16028D.isUseToolbar() ? 0 : 8);
        this.f16044i.setVisibility(this.f16028D.isUseToolbar() ? 0 : 8);
        this.f16056u.m18044h(mo17377E9(), this.f16028D.getPlatform());
    }

    @Override // p324q7.C6698c.b
    /* renamed from: r8 */
    public void mo17429r8() {
        if (!this.f16025A.m17897e() && this.f16051p.getItemCount() > 0) {
            this.f16050o.scrollToPosition(0);
            this.f16049n.setStayBottom(true);
        }
    }

    /* renamed from: sa */
    public final void m17432sa(final AbstractC7384m abstractC7384m) {
        int iM17639r = this.f16051p.m17639r(abstractC7384m);
        if (iM17639r < 0) {
            return;
        }
        final int iM18339j = this.f16049n.m18339j(iM17639r);
        this.f16050o.scrollToPosition(iM18339j);
        this.f16049n.postDelayed(new Runnable() { // from class: l7.p
            @Override // java.lang.Runnable
            public final void run() {
                AiBaseChatFragment.m17364x9(this.f19058a, iM18339j, abstractC7384m);
            }
        }, 200L);
    }

    /* renamed from: ta */
    public void m17433ta() {
        this.f16041f.setVisibility(0);
    }

    /* renamed from: ua */
    public void m17434ua() {
        this.f16030F.m22097r(this.f16061z, true);
        mo17429r8();
    }

    @Override // p334r7.InterfaceC6774b
    /* renamed from: A8 */
    public void mo17368A8() {
        mo17384K9();
        m17376D9();
    }

    /* renamed from: A9 */
    public final boolean m17369A9(AbstractC7384m abstractC7384m) throws Resources.NotFoundException {
        boolean z9 = false;
        if (m17389O9(abstractC7384m)) {
            return false;
        }
        this.f16029E.m17458b(abstractC7384m);
        if (this.f16029E.m17479w(abstractC7384m) && !this.f16029E.m17478v()) {
            z9 = true;
        }
        this.f16055t.m17872x(!z9);
        if (mo17390P9()) {
            this.f16029E.m17451C(abstractC7384m, true);
        }
        return true;
    }

    /* renamed from: Aa */
    public void m17370Aa() {
        if (!C5422a.m16989g(requireContext())) {
            new C5422a().m16993f(this, new C5422a.d());
            return;
        }
        C5467c.m17329a().mo1983l(1, true);
        m17294p9(false);
        this.f16029E.m17452D();
        m17418ka(AiChannelVisible.no_anim_invisible);
    }

    /* renamed from: Ba */
    public void m17372Ba() {
        a5.d.i().k(this.f16039O);
        TencentFlowingTTS.m16905j().m16915n(this.f16038N);
    }

    @Override // com.chaoxing.aicore.persistent.message.MessageCenter.InterfaceC5257a
    /* renamed from: J4 */
    public void mo16083J4(AbstractC7384m abstractC7384m, MessageSetting messageSetting) {
        if (abstractC7384m.m24710o() == mo17411ga()) {
            if (abstractC7384m.m24710o() != AiPlatform.star && !TextUtils.equals(abstractC7384m.m24715r(), mo17378F9())) {
                return;
            }
            this.f16029E.m17453E(abstractC7384m, messageSetting);
            mo17397V9(abstractC7384m);
        }
    }

    @Override // com.chaoxing.aicore.persistent.message.MessageCenter.InterfaceC5257a
    /* renamed from: K2 */
    public void mo16084K2(AbstractC7384m abstractC7384m) throws Resources.NotFoundException {
        if (abstractC7384m.m24710o() == mo17411ga()) {
            if ((abstractC7384m.m24710o() == AiPlatform.star || TextUtils.equals(abstractC7384m.m24715r(), mo17378F9())) && m17369A9(abstractC7384m)) {
                m17398W9(abstractC7384m);
                mo17397V9(abstractC7384m);
                C5467c.m17329a().mo1981j(getContext(), abstractC7384m);
            }
        }
    }

    /* renamed from: L9 */
    public void m17385L9() {
        AiChatParams aiChatParams;
        if (getArguments() != null) {
            aiChatParams = (AiChatParams) getArguments().getParcelable("chat_params");
        } else {
            aiChatParams = null;
        }
        if (aiChatParams == null) {
            aiChatParams = new AiChatParams();
        }
        this.f16028D = aiChatParams;
        m17423oa();
        m17426pa();
        mo17430ra();
        mo17427qa();
        mo17386M9();
    }

    @Override // p279m7.InterfaceC6246f
    /* renamed from: N6 */
    public void mo17387N6(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view, AbstractC7384m abstractC7384m) {
        if (view == viewOnClickListenerC5549d.m18184i()) {
            viewOnClickListenerC5549d.m18180e();
            m17409fa(abstractC7384m);
        }
    }

    /* renamed from: W9 */
    public void m17398W9(AbstractC7384m abstractC7384m) throws Resources.NotFoundException {
        if (abstractC7384m.m24719t().isStreaming()) {
            C5303c c5303cM24717s = abstractC7384m.m24717s();
            if (c5303cM24717s != null) {
                c5303cM24717s.m16233o();
                return;
            }
            return;
        }
        if (abstractC7384m.m24719t() == MessageStreamState.close) {
            mo17425p6(abstractC7384m);
        }
    }

    /* renamed from: X9 */
    public void m17400X9(AiAssistMessage aiAssistMessage) {
        if (TextUtils.equals(aiAssistMessage.m16159E0(), C5183k.f15249e)) {
            this.f16033I.m18803x(aiAssistMessage.m24700j(), aiAssistMessage.m16158D0());
            return;
        }
        if (TextUtils.equals(aiAssistMessage.m16159E0(), C5183k.f15247c)) {
            C5183k.m15891k(requireContext(), this.f16029E.m17467k(aiAssistMessage.m24700j()), aiAssistMessage.m16158D0());
        } else if (TextUtils.equals(aiAssistMessage.m16159E0(), C5183k.f15248d)) {
            C5183k.m15890j(requireContext(), this.f16029E.m17467k(aiAssistMessage.m24700j()), aiAssistMessage.m16162H0(), aiAssistMessage.m16158D0());
        }
    }

    /* renamed from: Y9 */
    public final void m17402Y9() {
        if (AiAccountManager.m15657c().m15660e()) {
            C7910b.m26178b().mo26139G();
        } else {
            if (this.f16055t.m17855E().m18030b()) {
                mo17384K9();
                this.f16030F.m22097r(this.f16060y, false);
                mo17429r8();
                return;
            }
            this.f16030F.m22091l();
        }
    }

    /* renamed from: ba */
    public void mo17405ba(C6099a c6099a) {
        List<AbstractC7384m> listM20451a = c6099a.m20451a();
        this.f16049n.m18346r(listM20451a.isEmpty(), c6099a.m20452b());
        this.f16051p.m17646y(listM20451a, c6099a.m20453c());
        if (c6099a.m20452b()) {
            this.f16052q.mo18326g(listM20451a.isEmpty(), c6099a.m20452b());
            this.f16049n.m18336f(this.f16052q);
        }
        if (!c6099a.m20453c()) {
            if (!TextUtils.isEmpty(this.f16028D.getLocateMsgId())) {
                m17391Q9(this.f16028D.getLocateMsgId());
                return;
            }
            mo17429r8();
            if (this.f16028D.getPrologueMode() != 2) {
                mo17436wa(AiPrologue.State.show);
            }
        }
    }

    /* renamed from: ea */
    public void m17408ea(AiToolbar aiToolbar, View view) {
        if (view == aiToolbar.getLeftView()) {
            EventBus.getDefault().post(AiCheckEvent.m16998a());
        }
    }

    /* renamed from: ia */
    public void m17414ia() {
        a5.d.i().a(this.f16039O);
        TencentFlowingTTS.m16905j().m16906d(this.f16038N);
    }

    /* renamed from: ja */
    public void mo17416ja() {
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        if (this.f16034J && !TextUtils.isEmpty(this.f16028D.getLocateMsgId())) {
            EventBus.getDefault().post(new C2680a(mo17378F9(), mo17411ga()));
        }
        this.f16029E.m17452D();
        C6698c c6698c = this.f16030F;
        if (c6698c != null) {
            c6698c.m22098s();
        }
        this.f16049n.removeOnItemTouchListener(this.f16035K);
        MessageCenter.m16064q().m16082z(this);
        C6107c.m20485d().m20487b();
        C5921j.m19974d().m19976c(getContext());
        this.f16033I.m18792h();
        m17372Ba();
    }

    @Override // p279m7.InterfaceC6246f
    /* renamed from: k3 */
    public void mo17417k3(AbstractC7384m abstractC7384m, AiSearchTextResult aiSearchTextResult, int i9) {
        if (!TextUtils.isEmpty(aiSearchTextResult.getUrl())) {
            C7910b.m26178b().mo26173w(requireContext(), "", aiSearchTextResult.getUrl());
        } else if (aiSearchTextResult.getRefSourceList() != null) {
            RefSourceDetailFragment refSourceDetailFragmentM18160m9 = RefSourceDetailFragment.m18160m9(abstractC7384m.m24700j(), i9);
            refSourceDetailFragmentM18160m9.show(getChildFragmentManager(), refSourceDetailFragmentM18160m9.getClass().getSimpleName());
        }
    }

    @Override // com.chaoxing.aicore.persistent.message.MessageCenter.InterfaceC5257a
    /* renamed from: m4 */
    public void mo16086m4(AiTipMessage aiTipMessage) {
        if (aiTipMessage.m24710o() == mo17411ga()) {
            if (aiTipMessage.m24710o() != AiPlatform.star && !TextUtils.equals(aiTipMessage.m24715r(), mo17378F9())) {
                return;
            }
            this.f16029E.m17459c(aiTipMessage);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f16029E = (AiChatViewModel) new ViewModelProvider(this).get(AiChatViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5421R.layout.cxai_fragment_chat, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        mo17416ja();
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
        mo17293o9(true);
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        mo17293o9(false);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        initView(view);
        mo17388N9();
        m17393R9();
        mo17394S9();
        m17385L9();
    }

    /* renamed from: qa */
    public void mo17427qa() {
        getChildFragmentManager().beginTransaction().replace(C5421R.id.fl_tool_panel, AiToolPanelFragment.m17999A9(this.f16028D), AiToolPanelFragment.class.getSimpleName()).commitNowAllowingStateLoss();
        this.f16059x.m17892f(this.f16060y, this.f16055t.m17855E());
    }

    @Override // p279m7.InterfaceC6246f
    /* renamed from: r6 */
    public void mo17428r6(MessageBottomBar messageBottomBar, View view, AbstractC7384m abstractC7384m) {
        if (view == messageBottomBar.getShareView()) {
            m17409fa(abstractC7384m);
            return;
        }
        if (view == messageBottomBar.getSpeechView()) {
            if (abstractC7384m.m24712p() == MessageReadState.unread) {
                this.f16029E.m17451C(abstractC7384m, false);
                return;
            } else {
                this.f16029E.m17452D();
                return;
            }
        }
        if (view == messageBottomBar.getReanswerView()) {
            mo17413ha(abstractC7384m);
        }
    }

    /* renamed from: va */
    public final void m17435va(View view, AbstractC7384m abstractC7384m, C5560o c5560o) {
        if (!c5560o.m18292c() && !c5560o.m18294e()) {
            return;
        }
        ViewOnClickListenerC5549d viewOnClickListenerC5549d = new ViewOnClickListenerC5549d(getContext());
        viewOnClickListenerC5549d.m18191p(new C5477e(abstractC7384m));
        viewOnClickListenerC5549d.m18193r(view, c5560o);
    }

    /* renamed from: xa */
    public void m17437xa() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(AiToolPanelFragment.class.getSimpleName());
        if (fragmentFindFragmentByTag instanceof AiToolPanelFragment) {
            ((AiToolPanelFragment) fragmentFindFragmentByTag).m18019K9();
        }
    }

    /* renamed from: ya */
    public void m17438ya() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(AiToolPanelFragment.class.getSimpleName());
        if (fragmentFindFragmentByTag instanceof AiToolPanelFragment) {
            ((AiToolPanelFragment) fragmentFindFragmentByTag).m18018J9();
        }
    }

    /* renamed from: za */
    public final void m17439za() {
        m17376D9();
        this.f16048m.setVisibility(0);
        this.f16049n.setCheckMode(true);
        this.f16049n.addOnItemTouchListener(this.f16035K);
        this.f16051p.m17645x(true);
        this.f16040e.setPadding(0, 0, 0, this.f16027C.getPanelHeight() - this.f16057v.getMeasuredHeight());
        this.f16043h.m17654c(this.f16049n, true);
        this.f16049n.post(new Runnable() { // from class: l7.a
            @Override // java.lang.Runnable
            public final void run() {
                AiBaseChatFragment.m17360t9(this.f19026a);
            }
        });
    }

    /* renamed from: K9 */
    public void mo17384K9() {
    }

    /* renamed from: V9 */
    public void mo17397V9(AbstractC7384m abstractC7384m) {
    }

    /* renamed from: ha */
    public void mo17413ha(AbstractC7384m abstractC7384m) {
    }

    @Override // p334r7.InterfaceC6774b
    /* renamed from: X6 */
    public void mo17399X6(InterfaceC6773a interfaceC6773a, View view) {
    }

    @Override // p279m7.InterfaceC6246f
    /* renamed from: s5 */
    public void mo17431s5(AbstractC7384m abstractC7384m, int i9, boolean z9) {
    }
}
