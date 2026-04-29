package com.chaoxing.aivoiceui.p209ui.chat;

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
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicommon.utils.C5664i;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.coze.C5709k;
import com.chaoxing.aicore.data.AiSearchTextResult;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5810o;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiAssistMessage;
import com.chaoxing.aicore.persistent.message.model.AiTipMessage;
import com.chaoxing.aicore.persistent.message.model.MessageReadState;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.persistent.message.stream.C5829c;
import com.chaoxing.aicore.platform.star.multimodal.AiChannelVisible;
import com.chaoxing.aicore.tencent.tts.TencentFlowingTTS;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.C5948a;
import com.chaoxing.aivoiceui.event.AiCheckEvent;
import com.chaoxing.aivoiceui.event.AiSettingEvent;
import com.chaoxing.aivoiceui.p209ui.AiBaseFragment;
import com.chaoxing.aivoiceui.p209ui.AiChatParams;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment;
import com.chaoxing.aivoiceui.p209ui.chat.AiChatViewModel;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.AiChatAdapter;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.RecyclerItemClickListener;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.StickHeaderView;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.widget.MessageBottomBar;
import com.chaoxing.aivoiceui.p209ui.chat.input.AiInputCardContainer;
import com.chaoxing.aivoiceui.p209ui.chat.input.AiInputLayout;
import com.chaoxing.aivoiceui.p209ui.chat.input.VoicePromptView;
import com.chaoxing.aivoiceui.p209ui.chat.keyboard.AiKeyboardRegion;
import com.chaoxing.aivoiceui.p209ui.chat.keyboard.AiPanelLayout;
import com.chaoxing.aivoiceui.p209ui.chat.panel.MultimodalCardPanel;
import com.chaoxing.aivoiceui.p209ui.chat.panel.question.category.BottomChannelFrameLayout;
import com.chaoxing.aivoiceui.p209ui.chat.panel.tool.AiToolPanelFragment;
import com.chaoxing.aivoiceui.p209ui.chat.panel.tool.display.AiChooseFileAnalysisView;
import com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue;
import com.chaoxing.aivoiceui.p209ui.chat.refsource.RefSourceDetailFragment;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6076e;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6086o;
import com.chaoxing.aivoiceui.p209ui.chat.selection.ViewOnClickListenerC6075d;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiAnchorView;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiChatItemDecoration;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiChatLoadMoreFooter;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiChatRecyclerView;
import com.chaoxing.aivoiceui.p209ui.chat.widget.GestureRelativeLayout;
import com.chaoxing.aivoiceui.p209ui.coze.view.CozeToolBar;
import com.chaoxing.aivoiceui.p209ui.share.ShareManager;
import com.chaoxing.aivoiceui.p209ui.share.SharePanel;
import com.chaoxing.aivoiceui.p209ui.view.AiErrorView;
import com.chaoxing.aivoiceui.p209ui.view.AiTabBar;
import com.chaoxing.aivoiceui.p209ui.view.AiToolbar;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Collections;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p006a5.C0091a;
import p006a5.C0094d;
import p059c5.C3122a;
import p061c7.C3144a;
import p1040w6.AbstractC41137a;
import p1041w7.InterfaceC41144f;
import p1041w7.InterfaceC41145g;
import p1147z6.C41879b;
import p1149z8.C41902i;
import p599g7.C33271j;
import p707k5.C35263a;
import p709k7.C35281c;
import p734l5.C37326c;
import p734l5.InterfaceC37325b;
import p762m7.C37687h;
import p762m7.InterfaceC37685f;
import p876q7.C39229c;
import p911r6.AbstractC39461b;
import p912r7.InterfaceC39478a;
import p912r7.InterfaceC39479b;
import p978u5.AbstractC40454m;
import p978u5.C40447f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AiBaseChatFragment extends AiBaseFragment implements C39229c.b, InterfaceC37685f, MessageCenter.InterfaceC5783a, InterfaceC41144f, InterfaceC39479b {

    /* renamed from: P */
    public static final int f17750P = 20;

    /* renamed from: Q */
    public static final String f17751Q = "chat_params";

    /* renamed from: A */
    public MultimodalCardPanel f17752A;

    /* renamed from: B */
    public TextView f17753B;

    /* renamed from: C */
    public SharePanel f17754C;

    /* renamed from: E */
    public AiChatViewModel f17756E;

    /* renamed from: F */
    public C39229c f17757F;

    /* renamed from: G */
    public AbstractC41137a f17758G;

    /* renamed from: H */
    public int f17759H;

    /* renamed from: J */
    public boolean f17761J;

    /* renamed from: e */
    public GestureRelativeLayout f17767e;

    /* renamed from: f */
    public View f17768f;

    /* renamed from: g */
    public AiErrorView f17769g;

    /* renamed from: h */
    public StickHeaderView f17770h;

    /* renamed from: i */
    public View f17771i;

    /* renamed from: j */
    public View f17772j;

    /* renamed from: k */
    public AiTabBar f17773k;

    /* renamed from: l */
    public CozeToolBar f17774l;

    /* renamed from: m */
    public AiToolbar f17775m;

    /* renamed from: n */
    public AiChatRecyclerView f17776n;

    /* renamed from: o */
    public LinearLayoutManager f17777o;

    /* renamed from: p */
    public AiChatAdapter f17778p;

    /* renamed from: q */
    public AiChatLoadMoreFooter f17779q;

    /* renamed from: r */
    public BottomChannelFrameLayout f17780r;

    /* renamed from: s */
    public VoicePromptView f17781s;

    /* renamed from: t */
    public AiInputLayout f17782t;

    /* renamed from: u */
    public AiChooseFileAnalysisView f17783u;

    /* renamed from: v */
    public AiInputCardContainer f17784v;

    /* renamed from: w */
    public AiKeyboardRegion f17785w;

    /* renamed from: x */
    public AiPanelLayout f17786x;

    /* renamed from: y */
    public FrameLayout f17787y;

    /* renamed from: z */
    public FrameLayout f17788z;

    /* renamed from: D */
    public AiChatParams f17755D = new AiChatParams();

    /* renamed from: I */
    public final ShareManager f17760I = new ShareManager();

    /* renamed from: K */
    public final RecyclerView.OnItemTouchListener f17762K = new C5999a();

    /* renamed from: L */
    public final AiInputLayout.InterfaceC6042a f17763L = new C6000b();

    /* renamed from: M */
    public final InterfaceC41145g f17764M = new InterfaceC41145g() { // from class: l7.g
        @Override // p1041w7.InterfaceC41145g
        /* renamed from: a */
        public final void mo153604a(View view, int i11) {
            AiBaseChatFragment.m20620u9(this.f137917a, view, i11);
        }
    };

    /* renamed from: N */
    public final TencentFlowingTTS.InterfaceC5931a f17765N = new C6001c();

    /* renamed from: O */
    public final InterfaceC37325b f17766O = new C6002d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.AiBaseChatFragment$a */
    public class C5999a extends RecyclerItemClickListener {
        public C5999a() {
        }

        @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.RecyclerItemClickListener
        /* renamed from: b */
        public void mo20699b(View view, int i11) {
            int iM21590l = AiBaseChatFragment.this.f17776n.m21590l(i11);
            AbstractC40454m abstractC40454mM20896p = AiBaseChatFragment.this.f17778p.m20896p(iM21590l);
            if (abstractC40454mM20896p == null || !abstractC40454mM20896p.mo164388H()) {
                return;
            }
            if (!abstractC40454mM20896p.m164443G() && AiBaseChatFragment.this.f17778p.m20897q().size() >= 20) {
                C5664i.m18857k(AiBaseChatFragment.this.requireContext(), String.format(AiBaseChatFragment.this.getString(C5947R.string.cxai_share_limit), 20)).m18869n(17, 0, 0).m18874s();
                return;
            }
            abstractC40454mM20896p.m164473g0(!abstractC40454mM20896p.m164443G());
            AiBaseChatFragment.this.f17778p.notifyItemChanged(iM21590l, new C37687h(C37687h.f138776b));
            AiBaseChatFragment aiBaseChatFragment = AiBaseChatFragment.this;
            aiBaseChatFragment.f17770h.m20916f(aiBaseChatFragment.f17776n, i11, abstractC40454mM20896p);
            AiBaseChatFragment.this.f17760I.m22038r().m168117e(view.findViewById(C5947R.id.csl_content), abstractC40454mM20896p);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.AiBaseChatFragment$b */
    public class C6000b implements AiInputLayout.InterfaceC6042a {
        public C6000b() {
        }

        @Override // com.chaoxing.aivoiceui.p209ui.chat.input.AiInputLayout.InterfaceC6042a
        /* renamed from: a */
        public void mo20700a(AiInputLayout.TouchState touchState) {
            AiBaseChatFragment.this.m20640H9(touchState);
        }

        @Override // com.chaoxing.aivoiceui.p209ui.chat.input.AiInputLayout.InterfaceC6042a
        /* renamed from: b */
        public void mo20701b(View view) {
            if (view == AiBaseChatFragment.this.f17782t.m21111j()) {
                AiBaseChatFragment.this.m20696xa();
            } else if (view == AiBaseChatFragment.this.f17782t.m21106E()) {
                AiBaseChatFragment.this.m20661Y9();
            }
        }

        @Override // com.chaoxing.aivoiceui.p209ui.chat.input.AiInputLayout.InterfaceC6042a
        /* renamed from: c */
        public void mo20702c(String str) {
            AiBaseChatFragment aiBaseChatFragment = AiBaseChatFragment.this;
            boolean zMo20681na = true;
            aiBaseChatFragment.f17761J = true;
            if (aiBaseChatFragment.f17752A.m21148e()) {
                zMo20681na = AiBaseChatFragment.this.mo20681na(str);
            } else if (AiBaseChatFragment.this.f17783u.getVisibility() == 0) {
                AiBaseChatFragment.this.mo20678la(str);
                AiBaseChatFragment.this.f17783u.m21296j();
            } else {
                AiBaseChatFragment.this.mo20680ma(str);
            }
            if (zMo20681na) {
                AiBaseChatFragment.this.mo20643K9();
                AiBaseChatFragment.this.mo20688r8();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.AiBaseChatFragment$c */
    public class C6001c implements TencentFlowingTTS.InterfaceC5931a {
        public C6001c() {
        }

        @Override // com.chaoxing.aicore.tencent.tts.TencentFlowingTTS.InterfaceC5931a
        /* renamed from: a */
        public void mo20177a(String str, TencentFlowingTTS.State state) {
            AiBaseChatFragment.this.f17756E.m20716I(str, state);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.AiBaseChatFragment$d */
    public class C6002d extends C37326c {
        public C6002d() {
        }

        @Override // p734l5.C37326c, p734l5.InterfaceC37325b
        /* renamed from: a */
        public void mo20703a(String str, boolean z11) {
            if (str == null || str.trim().isEmpty()) {
                AiBaseChatFragment.this.m20677ka(AiChannelVisible.anim_show);
                C5664i.m18856j(AiBaseChatFragment.this.requireContext(), C5947R.string.cxai_not_recognize_text).m18869n(17, 0, 0).m18874s();
            } else {
                AiBaseChatFragment.this.f17782t.m21124y(str);
                C0091a.m365n(AiBaseChatFragment.this.getContext());
            }
        }

        @Override // p734l5.C37326c, p734l5.InterfaceC37325b
        /* renamed from: c */
        public void mo20705c(int i11) {
            AiBaseChatFragment.this.f17782t.setVoiceDecibel(i11);
        }

        @Override // p734l5.C37326c, p734l5.InterfaceC37325b
        /* renamed from: b */
        public void mo20704b(int i11, String str) {
            String strM5146b = C3122a.m5146b(i11);
            if (!TextUtils.isEmpty(strM5146b)) {
                C5664i.m18857k(AiBaseChatFragment.this.getContext(), strM5146b).m18874s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.AiBaseChatFragment$e */
    public class C6003e extends ViewOnClickListenerC6075d.b {

        /* renamed from: a */
        public final /* synthetic */ AbstractC40454m f17793a;

        public C6003e(AbstractC40454m abstractC40454m) {
            this.f17793a = abstractC40454m;
        }

        @Override // com.chaoxing.aivoiceui.p209ui.chat.selection.ViewOnClickListenerC6075d.b, com.chaoxing.aivoiceui.p209ui.chat.selection.ViewOnClickListenerC6075d.a
        /* renamed from: a */
        public void mo20706a(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view) {
            AiBaseChatFragment.this.mo20646N6(viewOnClickListenerC6075d, view, this.f17793a);
        }
    }

    /* renamed from: u9 */
    public static /* synthetic */ void m20620u9(AiBaseChatFragment aiBaseChatFragment, View view, int i11) {
        if (i11 == -1) {
            aiBaseChatFragment.m20633C9();
        } else {
            aiBaseChatFragment.m20639G9(i11);
        }
    }

    /* renamed from: E9 */
    public abstract AbstractC39461b mo20636E9();

    /* renamed from: F9 */
    public abstract String mo20637F9();

    /* renamed from: M9 */
    public abstract void mo20645M9();

    /* renamed from: P9 */
    public abstract boolean mo20649P9();

    /* renamed from: U9 */
    public abstract void mo20655U9(List<AiAnalysisFile> list);

    /* renamed from: Z9 */
    public abstract void mo20662Z9();

    /* renamed from: ca */
    public abstract void mo20665ca(int i11);

    /* renamed from: fa */
    public final void m20668fa(final AbstractC40454m abstractC40454m) {
        abstractC40454m.m164473g0(true);
        EventBus.getDefault().post(AiCheckEvent.m20258b(this.f17755D.getFrom() == 1 ? AiCheckEvent.From.activity_agent : AiCheckEvent.From.home));
        this.f17776n.postDelayed(new Runnable() { // from class: l7.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f137940a.m20691sa(abstractC40454m);
            }
        }, 200L);
    }

    /* renamed from: ga */
    public abstract AiPlatform mo20670ga();

    /* renamed from: la */
    public abstract void mo20678la(String str);

    /* renamed from: ma */
    public abstract void mo20680ma(String str);

    /* renamed from: na */
    public abstract boolean mo20681na(String str);

    /* renamed from: ra */
    public abstract void mo20689ra();

    /* renamed from: wa */
    public abstract void mo20695wa(AiPrologue.State state);

    /* renamed from: t9 */
    public static /* synthetic */ void m20619t9(final AiBaseChatFragment aiBaseChatFragment) {
        aiBaseChatFragment.f17754C.m22046c();
        aiBaseChatFragment.f17754C.post(new Runnable() { // from class: l7.h
            @Override // java.lang.Runnable
            public final void run() {
                AiBaseChatFragment aiBaseChatFragment2 = this.f137919a;
                aiBaseChatFragment2.f17760I.m22038r().m168118f(aiBaseChatFragment2.f17754C.f18795a);
            }
        });
    }

    /* renamed from: w9 */
    public static /* synthetic */ void m20622w9(AiBaseChatFragment aiBaseChatFragment) {
        if (aiBaseChatFragment.f17776n.m21593p()) {
            aiBaseChatFragment.mo20688r8();
        }
    }

    /* renamed from: x9 */
    public static /* synthetic */ void m20623x9(AiBaseChatFragment aiBaseChatFragment, int i11, AbstractC40454m abstractC40454m) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = aiBaseChatFragment.f17776n.findViewHolderForAdapterPosition(i11);
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("shot start:");
        sb2.append(viewHolderFindViewHolderForAdapterPosition != null);
        abstractC6346oM23008u.mo22905d("shotter::", sb2.toString());
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            aiBaseChatFragment.f17760I.m22038r().m168117e(viewHolderFindViewHolderForAdapterPosition.itemView.findViewById(C5947R.id.csl_content), abstractC40454m);
        }
    }

    /* renamed from: y9 */
    public static /* synthetic */ void m20624y9(AiBaseChatFragment aiBaseChatFragment, int i11) {
        if (!aiBaseChatFragment.f17776n.m21593p() || i11 <= 0) {
            return;
        }
        aiBaseChatFragment.f17776n.smoothScrollBy(0, i11 + aiBaseChatFragment.f17759H);
    }

    @Override // p876q7.C39229c.b
    /* renamed from: A4 */
    public void mo20626A4(boolean z11) {
        this.f17767e.setKeyboardState(true);
        m20553p9(false);
        C6076e.m21446c().m21450e(null);
        mo20688r8();
    }

    /* renamed from: B9 */
    public final void m20630B9() {
        this.f17775m.setVisibility(8);
        this.f17776n.setCheckMode(false);
        this.f17776n.removeOnItemTouchListener(this.f17762K);
        this.f17778p.m20904x(false);
        this.f17767e.setPadding(0, 0, 0, 0);
        this.f17770h.m20913c(this.f17776n, false);
        this.f17760I.m22035o();
        this.f17776n.post(new Runnable() { // from class: l7.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f137921a.f17754C.m22045b();
            }
        });
    }

    @Override // p912r7.InterfaceC39479b
    /* renamed from: C6 */
    public void mo20632C6(String str) {
        this.f17782t.m21121v(str);
    }

    /* renamed from: C9 */
    public final void m20633C9() {
        if (this.f17782t.m21106E().m21280b()) {
            return;
        }
        mo20643K9();
        this.f17757F.m159647r(this.f17787y, false);
    }

    @Override // p1041w7.InterfaceC41144f
    /* renamed from: D7 */
    public void mo20634D7() {
        this.f17782t.mo20634D7();
    }

    /* renamed from: D9 */
    public void m20635D9() {
        this.f17757F.m159640k();
    }

    @Override // p762m7.InterfaceC37685f
    /* renamed from: G5 */
    public void mo20638G5(boolean z11, int i11) {
        if (i11 < 0 || i11 >= this.f17778p.getItemCount()) {
            return;
        }
        if (z11) {
            this.f17777o.smoothScrollToPosition(this.f17776n, null, i11);
        } else {
            this.f17777o.scrollToPosition(i11);
        }
    }

    /* renamed from: G9 */
    public final void m20639G9(int i11) {
        String strM21297k = this.f17783u.m21297k(i11);
        if (TextUtils.isEmpty(strM21297k)) {
            return;
        }
        this.f17782t.m21124y(strM21297k);
    }

    /* renamed from: H9 */
    public void m20640H9(AiInputLayout.TouchState touchState) {
        this.f17781s.setPromptByTouchState(touchState);
        if (touchState == AiInputLayout.TouchState.start) {
            m20629Aa();
            return;
        }
        if (touchState == AiInputLayout.TouchState.finish) {
            m20553p9(true);
            m20677ka(AiChannelVisible.anim_show);
            C0094d.m406i().m422r();
        } else if (touchState == AiInputLayout.TouchState.cancel) {
            m20553p9(true);
            m20677ka(AiChannelVisible.anim_show);
            C0094d.m406i().m410d();
        }
    }

    /* renamed from: I9 */
    public void m20641I9() {
        this.f17768f.setVisibility(8);
    }

    /* renamed from: J9 */
    public void m20642J9() {
        this.f17757F.m159641l();
        this.f17786x.mo21138a(this.f17788z);
    }

    /* renamed from: N9 */
    public void mo20647N9() {
        this.f17767e.setCallback(new GestureRelativeLayout.InterfaceC6103b() { // from class: l7.r
            @Override // com.chaoxing.aivoiceui.p209ui.chat.widget.GestureRelativeLayout.InterfaceC6103b
            /* renamed from: a */
            public final void mo21636a() {
                this.f137943a.m20635D9();
            }
        });
        this.f17775m.setCallback(new AiToolbar.InterfaceC6143a() { // from class: l7.s
            @Override // com.chaoxing.aivoiceui.p209ui.view.AiToolbar.InterfaceC6143a
            /* renamed from: a */
            public final void mo22104a(AiToolbar aiToolbar, View view) {
                this.f137946a.m20667ea(aiToolbar, view);
            }
        });
        this.f17776n.setOnRefreshListener(new AiChatRecyclerView.InterfaceC6094f() { // from class: l7.b
            @Override // com.chaoxing.aivoiceui.p209ui.chat.widget.AiChatRecyclerView.InterfaceC6094f
            public final void onRefresh() {
                this.f137906a.mo20662Z9();
            }
        });
        this.f17776n.setLoadMoreListener(new AiChatRecyclerView.InterfaceC6091c() { // from class: l7.c
            @Override // com.chaoxing.aivoiceui.p209ui.chat.widget.AiChatRecyclerView.InterfaceC6091c
            /* renamed from: b */
            public final void mo21599b() {
                this.f137909a.mo20662Z9();
            }
        });
        this.f17776n.setOnBlankSpaceClickListener(new AiChatRecyclerView.InterfaceC6093e() { // from class: l7.d
            @Override // com.chaoxing.aivoiceui.p209ui.chat.widget.AiChatRecyclerView.InterfaceC6093e
            public final void onClick() {
                this.f137911a.m20654T9();
            }
        });
        this.f17769g.setCallback(new AiErrorView.InterfaceC6140a() { // from class: l7.e
            @Override // com.chaoxing.aivoiceui.p209ui.view.AiErrorView.InterfaceC6140a
            /* renamed from: a */
            public final void mo22096a(int i11) {
                this.f137913a.mo20665ca(i11);
            }
        });
        this.f17782t.setCallback(this.f17763L);
        this.f17783u.setFileChooseCallback(this);
        this.f17783u.setFileOptionCallback(this.f17764M);
        this.f17752A.setCallback(this);
        this.f17754C.setCallback(new SharePanel.InterfaceC6137b() { // from class: l7.f
            @Override // com.chaoxing.aivoiceui.p209ui.share.SharePanel.InterfaceC6137b
            /* renamed from: a */
            public final void mo22050a(View view) {
                this.f137915a.m20666da(view);
            }
        });
        EventBus.getDefault().register(this);
        MessageCenter.m19324q().m19331k(this);
    }

    /* renamed from: O9 */
    public final boolean m20648O9(AbstractC40454m abstractC40454m) {
        if ((abstractC40454m instanceof C40447f) && !((C40447f) abstractC40454m).m164399x0()) {
            return true;
        }
        if (!(abstractC40454m instanceof AiAssistMessage)) {
            return false;
        }
        AiAssistMessage aiAssistMessage = (AiAssistMessage) abstractC40454m;
        if (aiAssistMessage.m19417C0() == AiAssistMessage.AType.wake_up) {
            this.f17782t.setInputText("");
        } else if (aiAssistMessage.m19417C0() == AiAssistMessage.AType.rel_question) {
            this.f17756E.m20715H(aiAssistMessage);
        } else if (aiAssistMessage.m19417C0() == AiAssistMessage.AType.wait) {
            this.f17756E.m20714G(aiAssistMessage);
        } else if (aiAssistMessage.m19417C0() == AiAssistMessage.AType.image_info) {
            if (this.f17756E.m20713F(aiAssistMessage)) {
                mo20688r8();
            }
        } else if (aiAssistMessage.m19417C0() == AiAssistMessage.AType.summery) {
            m20659X9(aiAssistMessage);
        }
        return true;
    }

    /* renamed from: Q9 */
    public void m20650Q9(String str) {
        this.f17777o.scrollToPosition(this.f17776n.m21588j(Math.max(this.f17756E.m20736u(str), 0)));
    }

    @Override // p762m7.InterfaceC37685f
    /* renamed from: R2 */
    public void mo20651R2(final int i11) {
        if (this.f17759H == 0) {
            this.f17759H = (int) C5659d.m18810a(requireContext(), 20.0f);
        }
        this.f17776n.post(new Runnable() { // from class: l7.j
            @Override // java.lang.Runnable
            public final void run() {
                AiBaseChatFragment.m20624y9(this.f137923a, i11);
            }
        });
    }

    /* renamed from: R9 */
    public void m20652R9() {
        C39229c c39229c = new C39229c(m20548k9(), this.f17782t, this.f17785w, this.f17786x);
        this.f17757F = c39229c;
        c39229c.m159650u(this);
    }

    @Override // com.chaoxing.aicore.persistent.message.MessageCenter.InterfaceC5783a
    /* renamed from: S8 */
    public void mo19345S8() throws Resources.NotFoundException {
        if (this.f17756E.m20719d()) {
            this.f17782t.m21123x(false);
        }
    }

    /* renamed from: S9 */
    public void mo20653S9() {
        this.f17756E.m20733r().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f137926a.mo20664ba((C35263a) obj);
            }
        });
        this.f17756E.m20732q().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f137928a.m20663aa((AiChatViewModel.C6005b) obj);
            }
        });
        this.f17756E.m20730o().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f137930a.mo20655U9((List) obj);
            }
        });
        this.f17756E.m20729n().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f137932a.f17780r.m21225e((AiChannelVisible) obj);
            }
        });
    }

    /* renamed from: T9 */
    public void m20654T9() {
        if (this.f17757F.m159643n()) {
            return;
        }
        m20635D9();
    }

    @Override // p1041w7.InterfaceC41144f
    /* renamed from: Y8 */
    public void mo20660Y8() {
        this.f17782t.mo20660Y8();
        this.f17781s.m21132d();
        m20677ka(AiChannelVisible.anim_show);
    }

    /* renamed from: aa */
    public void m20663aa(AiChatViewModel.C6005b c6005b) {
        this.f17778p.m20893B(c6005b.f17806a, this.f17756E.m20723h(c6005b.f17806a, this.f17778p.m20895o()));
        if (c6005b.f17807b) {
            if (c6005b.f17808c || this.f17776n.m21593p()) {
                mo20688r8();
            }
        }
    }

    /* renamed from: da */
    public void m20666da(View view) {
        List<AbstractC40454m> listM20897q = this.f17778p.m20897q();
        if (listM20897q.isEmpty()) {
            C5664i.m18856j(requireContext(), C5947R.string.cxai_please_select_share_message).m18869n(17, 0, 0).m18874s();
            return;
        }
        Collections.reverse(listM20897q);
        SharePanel sharePanel = this.f17754C;
        if (view == sharePanel.f18796b) {
            this.f17760I.m22040u(requireContext(), listM20897q);
            return;
        }
        if (view == sharePanel.f18797c) {
            this.f17760I.m22043y(requireActivity(), listM20897q);
            return;
        }
        if (view == sharePanel.f18798d) {
            this.f17760I.m22034n(requireActivity(), listM20897q);
        } else if (view == sharePanel.f18799e) {
            this.f17760I.m22032j(requireContext(), listM20897q);
        } else if (view == sharePanel.f18800f) {
            this.f17760I.m22033m(requireContext(), listM20897q);
        }
    }

    @Override // p762m7.InterfaceC37685f
    /* renamed from: g5 */
    public AbstractC41137a mo20669g5(WebView webView) {
        if (this.f17758G == null) {
            this.f17758G = C41879b.m169325b().mo91640l(this, webView);
        }
        return this.f17758G;
    }

    @Override // p876q7.C39229c.b
    /* renamed from: h0 */
    public void mo20671h0(boolean z11) {
        if (z11) {
            return;
        }
        this.f17767e.setKeyboardState(false);
        m20553p9(true);
    }

    public void initView(@NonNull View view) {
        this.f17767e = (GestureRelativeLayout) view.findViewById(C5947R.id.rl_gesture);
        this.f17768f = view.findViewById(C5947R.id.view_loading);
        this.f17769g = (AiErrorView) view.findViewById(C5947R.id.view_error);
        this.f17770h = (StickHeaderView) requireView().findViewById(C5947R.id.view_sticky_header);
        this.f17771i = view.findViewById(C5947R.id.iv_top_tag);
        this.f17772j = view.findViewById(C5947R.id.rl_toolbar_container);
        this.f17773k = (AiTabBar) view.findViewById(C5947R.id.view_tabBar);
        this.f17774l = (CozeToolBar) view.findViewById(C5947R.id.view_coze_toolbar);
        this.f17775m = (AiToolbar) view.findViewById(C5947R.id.view_share_toolbar);
        this.f17776n = (AiChatRecyclerView) view.findViewById(C5947R.id.rv_chat);
        this.f17780r = (BottomChannelFrameLayout) view.findViewById(C5947R.id.fl_multimodal_channel);
        this.f17781s = (VoicePromptView) view.findViewById(C5947R.id.view_voice_prompt);
        AiInputLayout aiInputLayout = (AiInputLayout) view.findViewById(C5947R.id.view_input_layout);
        this.f17782t = aiInputLayout;
        this.f17783u = (AiChooseFileAnalysisView) aiInputLayout.findViewById(C5947R.id.view_choose_file);
        this.f17784v = (AiInputCardContainer) view.findViewById(C5947R.id.card_input_container);
        this.f17785w = (AiKeyboardRegion) view.findViewById(C5947R.id.view_keyboard_region);
        this.f17786x = (AiPanelLayout) view.findViewById(C5947R.id.view_panel_container);
        this.f17787y = (FrameLayout) view.findViewById(C5947R.id.fl_tool_panel);
        this.f17752A = (MultimodalCardPanel) view.findViewById(C5947R.id.panel_multimodal_card_container);
        this.f17788z = (FrameLayout) view.findViewById(C5947R.id.fl_multimodal_bottom_panel);
        this.f17753B = (TextView) view.findViewById(C5947R.id.tv_risk_warning);
        SharePanel sharePanel = (SharePanel) view.findViewById(C5947R.id.view_share_panel);
        this.f17754C = sharePanel;
        sharePanel.m22048e();
    }

    @Override // p1041w7.InterfaceC41144f
    /* renamed from: j6 */
    public void mo20674j6(boolean z11) {
        this.f17782t.mo20674j6(z11);
    }

    /* renamed from: ka */
    public void m20677ka(AiChannelVisible aiChannelVisible) {
        boolean zIsAtLeast = aiChannelVisible.isAtLeast(AiChannelVisible.show);
        if (!zIsAtLeast || this.f17783u.getChooseFileList().isEmpty()) {
            if (zIsAtLeast && !this.f17752A.m21148e()) {
                this.f17756E.m20729n().setValue(aiChannelVisible);
            }
            if (zIsAtLeast || !this.f17780r.m21224d()) {
                return;
            }
            this.f17756E.m20729n().setValue(aiChannelVisible);
        }
    }

    @Override // p762m7.InterfaceC37685f
    /* renamed from: m */
    public void mo20679m(View view, int i11) {
        AbstractC40454m abstractC40454mM20896p = this.f17778p.m20896p(this.f17776n.m21590l(i11));
        C6086o c6086o = new C6086o(0);
        c6086o.m21545g(C5810o.m19457e(abstractC40454mM20896p));
        c6086o.m21547i(C5810o.m19458f(abstractC40454mM20896p));
        m20694va(view, abstractC40454mM20896p, c6086o);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment
    /* renamed from: o9 */
    public void mo20552o9(boolean z11) {
        if (z11) {
            m20673ia();
            if (MessageCenter.m19324q().m19334n()) {
                mo20688r8();
            }
        } else {
            m20631Ba();
            m20635D9();
        }
        C39229c c39229c = this.f17757F;
        if (c39229c != null) {
            c39229c.m159649t(z11);
        }
    }

    /* renamed from: oa */
    public final void m20682oa() {
        C41902i.m169432a(this.f17776n);
        this.f17776n.addItemDecoration(new AiChatItemDecoration(requireContext(), 20));
        this.f17779q = new AiChatLoadMoreFooter(getContext());
        this.f17776n.m21586g(new AiAnchorView(getContext()));
        this.f17776n.m21585f(this.f17779q);
        this.f17776n.setLoadMoreView(this.f17779q);
        AiChatAdapter aiChatAdapter = new AiChatAdapter();
        this.f17778p = aiChatAdapter;
        aiChatAdapter.m20903w(this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, true);
        this.f17777o = linearLayoutManager;
        linearLayoutManager.setStackFromEnd(true);
        this.f17776n.setLayoutManager(this.f17777o);
        this.f17776n.setAdapter(this.f17778p);
    }

    @Subscribe
    public void onReceiveAiSettingEvent(AiSettingEvent aiSettingEvent) {
        if (aiSettingEvent.f17470a != AiSettingEvent.Type.speak || aiSettingEvent.f17472c) {
            return;
        }
        this.f17756E.m20711D();
    }

    @Subscribe
    public void onReceiveChatPageRefresh(C3144a c3144a) {
        if (c3144a.f3777b != mo20670ga()) {
            return;
        }
        if (c3144a.f3777b == AiPlatform.star || TextUtils.equals(c3144a.f3776a, mo20637F9())) {
            mo20688r8();
        }
    }

    @Subscribe
    public void onReceiveCheckEvent(AiCheckEvent aiCheckEvent) {
        if (aiCheckEvent.f17468a == AiCheckEvent.CheckType.check) {
            m20698za();
        } else {
            m20630B9();
        }
    }

    @Override // p762m7.InterfaceC37685f
    /* renamed from: p4 */
    public void mo20683p4(String str) {
        this.f17782t.setInputText(str);
        if (this.f17782t.m21112m()) {
            this.f17782t.m21105D();
        }
    }

    @Override // p762m7.InterfaceC37685f
    /* renamed from: p6 */
    public void mo20684p6(AbstractC40454m abstractC40454m) throws Resources.NotFoundException {
        this.f17782t.m21123x(false);
        this.f17776n.post(new Runnable() { // from class: l7.o
            @Override // java.lang.Runnable
            public final void run() {
                AiBaseChatFragment.m20622w9(this.f137934a);
            }
        });
    }

    /* renamed from: pa */
    public void m20685pa() {
        this.f17775m.setLeftText(C5947R.string.cxai_cancel);
        this.f17775m.setTitle(getString(C5947R.string.cxai_choose_share_content));
        this.f17775m.getTagView().setVisibility(this.f17755D.isUseToolbar() ? 0 : 8);
        this.f17771i.setVisibility(this.f17755D.isUseToolbar() ? 0 : 8);
        this.f17783u.m21294h(mo20636E9(), this.f17755D.getPlatform());
    }

    @Override // p876q7.C39229c.b
    /* renamed from: r8 */
    public void mo20688r8() {
        if (!this.f17752A.m21148e() && this.f17778p.getItemCount() > 0) {
            this.f17777o.scrollToPosition(0);
            this.f17776n.setStayBottom(true);
        }
    }

    /* renamed from: sa */
    public final void m20691sa(final AbstractC40454m abstractC40454m) {
        int iM20898r = this.f17778p.m20898r(abstractC40454m);
        if (iM20898r < 0) {
            return;
        }
        final int iM21588j = this.f17776n.m21588j(iM20898r);
        this.f17777o.scrollToPosition(iM21588j);
        this.f17776n.postDelayed(new Runnable() { // from class: l7.p
            @Override // java.lang.Runnable
            public final void run() {
                AiBaseChatFragment.m20623x9(this.f137936a, iM21588j, abstractC40454m);
            }
        }, 200L);
    }

    /* renamed from: ta */
    public void m20692ta() {
        this.f17768f.setVisibility(0);
    }

    /* renamed from: ua */
    public void m20693ua() {
        this.f17757F.m159647r(this.f17788z, true);
        mo20688r8();
    }

    @Override // p912r7.InterfaceC39479b
    /* renamed from: A8 */
    public void mo20627A8() {
        mo20643K9();
        m20635D9();
    }

    /* renamed from: A9 */
    public final boolean m20628A9(AbstractC40454m abstractC40454m) throws Resources.NotFoundException {
        boolean z11 = false;
        if (m20648O9(abstractC40454m)) {
            return false;
        }
        this.f17756E.m20717b(abstractC40454m);
        if (this.f17756E.m20738w(abstractC40454m) && !this.f17756E.m20737v()) {
            z11 = true;
        }
        this.f17782t.m21123x(!z11);
        if (mo20649P9()) {
            this.f17756E.m20710C(abstractC40454m, true);
        }
        return true;
    }

    /* renamed from: Aa */
    public void m20629Aa() {
        if (!C5948a.m20248g(requireContext())) {
            new C5948a().m20252f(this, new C5948a.d());
            return;
        }
        C5993c.m20588a().mo4020l(1, true);
        m20553p9(false);
        this.f17756E.m20711D();
        m20677ka(AiChannelVisible.no_anim_invisible);
    }

    /* renamed from: Ba */
    public void m20631Ba() {
        C0094d.m406i().m415k(this.f17766O);
        TencentFlowingTTS.m20164j().m20174n(this.f17765N);
    }

    @Override // com.chaoxing.aicore.persistent.message.MessageCenter.InterfaceC5783a
    /* renamed from: J4 */
    public void mo19343J4(AbstractC40454m abstractC40454m, MessageSetting messageSetting) {
        if (abstractC40454m.m164488o() == mo20670ga()) {
            if (abstractC40454m.m164488o() != AiPlatform.star && !TextUtils.equals(abstractC40454m.m164493r(), mo20637F9())) {
                return;
            }
            this.f17756E.m20712E(abstractC40454m, messageSetting);
            mo20656V9(abstractC40454m);
        }
    }

    @Override // com.chaoxing.aicore.persistent.message.MessageCenter.InterfaceC5783a
    /* renamed from: K2 */
    public void mo19344K2(AbstractC40454m abstractC40454m) throws Resources.NotFoundException {
        if (abstractC40454m.m164488o() == mo20670ga()) {
            if ((abstractC40454m.m164488o() == AiPlatform.star || TextUtils.equals(abstractC40454m.m164493r(), mo20637F9())) && m20628A9(abstractC40454m)) {
                m20657W9(abstractC40454m);
                mo20656V9(abstractC40454m);
                C5993c.m20588a().mo4018j(getContext(), abstractC40454m);
            }
        }
    }

    /* renamed from: L9 */
    public void m20644L9() {
        AiChatParams aiChatParams;
        if (getArguments() != null) {
            aiChatParams = (AiChatParams) getArguments().getParcelable("chat_params");
        } else {
            aiChatParams = null;
        }
        if (aiChatParams == null) {
            aiChatParams = new AiChatParams();
        }
        this.f17755D = aiChatParams;
        m20682oa();
        m20685pa();
        mo20689ra();
        mo20686qa();
        mo20645M9();
    }

    @Override // p762m7.InterfaceC37685f
    /* renamed from: N6 */
    public void mo20646N6(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view, AbstractC40454m abstractC40454m) {
        if (view == viewOnClickListenerC6075d.m21433i()) {
            viewOnClickListenerC6075d.m21429e();
            m20668fa(abstractC40454m);
        }
    }

    /* renamed from: W9 */
    public void m20657W9(AbstractC40454m abstractC40454m) throws Resources.NotFoundException {
        if (abstractC40454m.m164497t().isStreaming()) {
            C5829c c5829cM164495s = abstractC40454m.m164495s();
            if (c5829cM164495s != null) {
                c5829cM164495s.m19493o();
                return;
            }
            return;
        }
        if (abstractC40454m.m164497t() == MessageStreamState.close) {
            mo20684p6(abstractC40454m);
        }
    }

    /* renamed from: X9 */
    public void m20659X9(AiAssistMessage aiAssistMessage) {
        if (TextUtils.equals(aiAssistMessage.m19419E0(), C5709k.f16976e)) {
            this.f17760I.m22042x(aiAssistMessage.m164478j(), aiAssistMessage.m19418D0());
            return;
        }
        if (TextUtils.equals(aiAssistMessage.m19419E0(), C5709k.f16974c)) {
            C5709k.m19151k(requireContext(), this.f17756E.m20726k(aiAssistMessage.m164478j()), aiAssistMessage.m19418D0());
        } else if (TextUtils.equals(aiAssistMessage.m19419E0(), C5709k.f16975d)) {
            C5709k.m19150j(requireContext(), this.f17756E.m20726k(aiAssistMessage.m164478j()), aiAssistMessage.m19422H0(), aiAssistMessage.m19418D0());
        }
    }

    /* renamed from: Y9 */
    public final void m20661Y9() {
        if (AiAccountManager.m18917c().m18920e()) {
            C41879b.m169325b().mo91615G();
        } else {
            if (this.f17782t.m21106E().m21280b()) {
                mo20643K9();
                this.f17757F.m159647r(this.f17787y, false);
                mo20688r8();
                return;
            }
            this.f17757F.m159641l();
        }
    }

    /* renamed from: ba */
    public void mo20664ba(C35263a c35263a) {
        List<AbstractC40454m> listM140338a = c35263a.m140338a();
        this.f17776n.m21595r(listM140338a.isEmpty(), c35263a.m140339b());
        this.f17778p.m20905y(listM140338a, c35263a.m140340c());
        if (c35263a.m140339b()) {
            this.f17779q.mo21575g(listM140338a.isEmpty(), c35263a.m140339b());
            this.f17776n.m21585f(this.f17779q);
        }
        if (!c35263a.m140340c()) {
            if (!TextUtils.isEmpty(this.f17755D.getLocateMsgId())) {
                m20650Q9(this.f17755D.getLocateMsgId());
                return;
            }
            mo20688r8();
            if (this.f17755D.getPrologueMode() != 2) {
                mo20695wa(AiPrologue.State.show);
            }
        }
    }

    /* renamed from: ea */
    public void m20667ea(AiToolbar aiToolbar, View view) {
        if (view == aiToolbar.getLeftView()) {
            EventBus.getDefault().post(AiCheckEvent.m20257a());
        }
    }

    /* renamed from: ia */
    public void m20673ia() {
        C0094d.m406i().m407a(this.f17766O);
        TencentFlowingTTS.m20164j().m20165d(this.f17765N);
    }

    /* renamed from: ja */
    public void mo20675ja() {
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        if (this.f17761J && !TextUtils.isEmpty(this.f17755D.getLocateMsgId())) {
            EventBus.getDefault().post(new C3144a(mo20637F9(), mo20670ga()));
        }
        this.f17756E.m20711D();
        C39229c c39229c = this.f17757F;
        if (c39229c != null) {
            c39229c.m159648s();
        }
        this.f17776n.removeOnItemTouchListener(this.f17762K);
        MessageCenter.m19324q().m19342z(this);
        C35281c.m140425d().m140427b();
        C33271j.m135051d().m135053c(getContext());
        this.f17760I.m22031h();
        m20631Ba();
    }

    @Override // p762m7.InterfaceC37685f
    /* renamed from: k3 */
    public void mo20676k3(AbstractC40454m abstractC40454m, AiSearchTextResult aiSearchTextResult, int i11) {
        if (!TextUtils.isEmpty(aiSearchTextResult.getUrl())) {
            C41879b.m169325b().mo91651w(requireContext(), "", aiSearchTextResult.getUrl());
        } else if (aiSearchTextResult.getRefSourceList() != null) {
            RefSourceDetailFragment refSourceDetailFragmentM21410m9 = RefSourceDetailFragment.m21410m9(abstractC40454m.m164478j(), i11);
            refSourceDetailFragmentM21410m9.show(getChildFragmentManager(), refSourceDetailFragmentM21410m9.getClass().getSimpleName());
        }
    }

    @Override // com.chaoxing.aicore.persistent.message.MessageCenter.InterfaceC5783a
    /* renamed from: m4 */
    public void mo19346m4(AiTipMessage aiTipMessage) {
        if (aiTipMessage.m164488o() == mo20670ga()) {
            if (aiTipMessage.m164488o() != AiPlatform.star && !TextUtils.equals(aiTipMessage.m164493r(), mo20637F9())) {
                return;
            }
            this.f17756E.m20718c(aiTipMessage);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f17756E = (AiChatViewModel) new ViewModelProvider(this).get(AiChatViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C5947R.layout.cxai_fragment_chat, viewGroup, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        mo20675ja();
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
        mo20552o9(true);
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        mo20552o9(false);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.AiBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        initView(view);
        mo20647N9();
        m20652R9();
        mo20653S9();
        m20644L9();
    }

    /* renamed from: qa */
    public void mo20686qa() {
        getChildFragmentManager().beginTransaction().replace(C5947R.id.fl_tool_panel, AiToolPanelFragment.m21250A9(this.f17755D), AiToolPanelFragment.class.getSimpleName()).commitNowAllowingStateLoss();
        this.f17786x.m21143f(this.f17787y, this.f17782t.m21106E());
    }

    @Override // p762m7.InterfaceC37685f
    /* renamed from: r6 */
    public void mo20687r6(MessageBottomBar messageBottomBar, View view, AbstractC40454m abstractC40454m) {
        if (view == messageBottomBar.getShareView()) {
            m20668fa(abstractC40454m);
            return;
        }
        if (view == messageBottomBar.getSpeechView()) {
            if (abstractC40454m.m164490p() == MessageReadState.unread) {
                this.f17756E.m20710C(abstractC40454m, false);
                return;
            } else {
                this.f17756E.m20711D();
                return;
            }
        }
        if (view == messageBottomBar.getReanswerView()) {
            mo20672ha(abstractC40454m);
        }
    }

    /* renamed from: va */
    public final void m20694va(View view, AbstractC40454m abstractC40454m, C6086o c6086o) {
        if (!c6086o.m21541c() && !c6086o.m21543e()) {
            return;
        }
        ViewOnClickListenerC6075d viewOnClickListenerC6075d = new ViewOnClickListenerC6075d(getContext());
        viewOnClickListenerC6075d.m21440p(new C6003e(abstractC40454m));
        viewOnClickListenerC6075d.m21442r(view, c6086o);
    }

    /* renamed from: xa */
    public void m20696xa() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(AiToolPanelFragment.class.getSimpleName());
        if (fragmentFindFragmentByTag instanceof AiToolPanelFragment) {
            ((AiToolPanelFragment) fragmentFindFragmentByTag).m21270K9();
        }
    }

    /* renamed from: ya */
    public void m20697ya() {
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(AiToolPanelFragment.class.getSimpleName());
        if (fragmentFindFragmentByTag instanceof AiToolPanelFragment) {
            ((AiToolPanelFragment) fragmentFindFragmentByTag).m21269J9();
        }
    }

    /* renamed from: za */
    public final void m20698za() {
        m20635D9();
        this.f17775m.setVisibility(0);
        this.f17776n.setCheckMode(true);
        this.f17776n.addOnItemTouchListener(this.f17762K);
        this.f17778p.m20904x(true);
        this.f17767e.setPadding(0, 0, 0, this.f17754C.getPanelHeight() - this.f17784v.getMeasuredHeight());
        this.f17770h.m20913c(this.f17776n, true);
        this.f17776n.post(new Runnable() { // from class: l7.a
            @Override // java.lang.Runnable
            public final void run() {
                AiBaseChatFragment.m20619t9(this.f137904a);
            }
        });
    }

    /* renamed from: K9 */
    public void mo20643K9() {
    }

    /* renamed from: V9 */
    public void mo20656V9(AbstractC40454m abstractC40454m) {
    }

    /* renamed from: ha */
    public void mo20672ha(AbstractC40454m abstractC40454m) {
    }

    @Override // p912r7.InterfaceC39479b
    /* renamed from: X6 */
    public void mo20658X6(InterfaceC39478a interfaceC39478a, View view) {
    }

    @Override // p762m7.InterfaceC37685f
    /* renamed from: s5 */
    public void mo20690s5(AbstractC40454m abstractC40454m, int i11, boolean z11) {
    }
}
