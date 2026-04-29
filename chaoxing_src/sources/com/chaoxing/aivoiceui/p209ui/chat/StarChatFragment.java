package com.chaoxing.aivoiceui.p209ui.chat;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.config.preset.AiCoze;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aicore.data.AiRelationQuestion;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.chaoxing.aicore.persistent.guide.AiGuideCategory;
import com.chaoxing.aicore.persistent.guide.AiGuideManager;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.platform.star.multimodal.AiChannelVisible;
import com.chaoxing.aicore.platform.star.session.C5871c;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.C5909i;
import com.chaoxing.aicore.request.C5929s;
import com.chaoxing.aicore.request.agent.bean.PPTOption;
import com.chaoxing.aicore.request.agent.bean.PPTOptionData;
import com.chaoxing.aicore.request.agent.bean.PPTTemplate;
import com.chaoxing.aicore.request.agent.bean.PPTTemplateData;
import com.chaoxing.aicore.request.agent.ppt.AgentPPTStructRequester;
import com.chaoxing.aicore.request.agent.ppt.PPTTemplateManager;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiChatParams;
import com.chaoxing.aivoiceui.p209ui.C5991a;
import com.chaoxing.aivoiceui.p209ui.C5992b;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import com.chaoxing.aivoiceui.p209ui.chat.StarChatFragment;
import com.chaoxing.aivoiceui.p209ui.chat.panel.ppt.AiPPTGenerationPanel;
import com.chaoxing.aivoiceui.p209ui.chat.panel.question.category.AiMultimodalBottomFragment;
import com.chaoxing.aivoiceui.p209ui.chat.panel.question.category.AiMultimodalChannelFragment;
import com.chaoxing.aivoiceui.p209ui.chat.panel.translation.AiTranslationPanel;
import com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue;
import com.chaoxing.aivoiceui.p209ui.chat.selection.ViewOnClickListenerC6075d;
import com.chaoxing.aivoiceui.p209ui.dislike.DislikeParam;
import com.chaoxing.aivoiceui.p209ui.view.AiTabBar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import p006a5.C0091a;
import p006a5.C0094d;
import p007a6.C0100a;
import p062c8.AbstractC3149a;
import p1009v5.C40655h;
import p1074x5.C41309b;
import p1075x6.C41313a;
import p1147z6.C41879b;
import p1148z7.C41885a;
import p537e6.C32729a;
import p537e6.C32733e;
import p567f6.C32978c;
import p567f6.C32979d;
import p615h5.AbstractC33542a;
import p675j6.C35078a;
import p707k5.C35263a;
import p802o5.C38095b;
import p911r6.AbstractC39461b;
import p912r7.InterfaceC39478a;
import p942s5.C40005o;
import p942s5.C40006p;
import p978u5.AbstractC40454m;
import p978u5.C40446e;
import p978u5.C40456o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class StarChatFragment extends AiBaseChatFragment {

    /* renamed from: R */
    public StarViewModel f17831R;

    /* renamed from: S */
    public C41885a f17832S;

    /* renamed from: T */
    public C32979d f17833T;

    /* renamed from: U */
    public boolean f17834U;

    /* renamed from: V */
    public final AbstractC33542a.a f17835V = new C6007a();

    /* renamed from: W */
    public final C41313a.b f17836W = new C6008b();

    /* renamed from: X */
    public final AiGuideManager.InterfaceC5775a f17837X = new C6009c();

    /* renamed from: Y */
    public final PPTTemplateManager.InterfaceC5897c f17838Y = new C6010d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.StarChatFragment$a */
    public class C6007a implements AbstractC33542a.a {
        public C6007a() {
        }

        @Override // p615h5.AbstractC33542a.a
        /* renamed from: a */
        public void mo20848a() {
            StarChatFragment starChatFragment = StarChatFragment.this;
            if (starChatFragment.f17834U) {
                starChatFragment.f17832S.m21400k(AiPrologue.State.force_show);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.StarChatFragment$b */
    public class C6008b implements C41313a.b {
        public C6008b() {
        }

        @Override // p1075x6.C41313a.b
        /* renamed from: a */
        public void mo20849a(String str, List<StudentAffairsRobot> list, boolean z11) {
            StarChatFragment starChatFragment = StarChatFragment.this;
            if (starChatFragment.f17834U && z11) {
                starChatFragment.f17832S.m21400k(AiPrologue.State.force_show);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.StarChatFragment$c */
    public class C6009c extends AiGuideManager.C5776b {
        public C6009c() {
        }

        @Override // com.chaoxing.aicore.persistent.guide.AiGuideManager.C5776b, com.chaoxing.aicore.persistent.guide.AiGuideManager.InterfaceC5775a
        /* renamed from: b */
        public void mo19303b(String str) {
            StarChatFragment.this.f17752A.m21149f(str, AiGuideManager.m19290g().m19294i(str));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.StarChatFragment$d */
    public class C6010d implements PPTTemplateManager.InterfaceC5897c {
        public C6010d() {
        }

        @Override // com.chaoxing.aicore.request.agent.ppt.PPTTemplateManager.InterfaceC5897c
        /* renamed from: a */
        public void mo19892a(String str, PPTTemplateData pPTTemplateData) {
            InterfaceC39478a interfaceC39478aM21144a = StarChatFragment.this.f17752A.m21144a("13");
            if (interfaceC39478aM21144a instanceof AiPPTGenerationPanel) {
                ((AiPPTGenerationPanel) interfaceC39478aM21144a).m21163k(str, pPTTemplateData);
            }
        }

        @Override // com.chaoxing.aicore.request.agent.ppt.PPTTemplateManager.InterfaceC5897c
        /* renamed from: b */
        public void mo19893b(PPTOptionData pPTOptionData) {
            InterfaceC39478a interfaceC39478aM21144a = StarChatFragment.this.f17752A.m21144a("13");
            if (interfaceC39478aM21144a instanceof AiPPTGenerationPanel) {
                ((AiPPTGenerationPanel) interfaceC39478aM21144a).setScene(pPTOptionData);
            }
        }
    }

    /* renamed from: Ka */
    private void m20834Ka(boolean z11) {
        boolean z12 = false;
        boolean z13 = (z11 || TextUtils.isEmpty(this.f17755D.getLocateMsgId())) ? false : true;
        C40006p c40006p = new C40006p(AiAccountManager.m18917c().m18919d().getUid());
        c40006p.f145897f = AiPlatform.star.name();
        c40006p.f145898g = 20;
        if (!z11 && !this.f17832S.m21399i()) {
            z12 = true;
        }
        c40006p.f145899h = z12;
        c40006p.f145895d = z13 ? this.f17755D.getLocateMsgTime() : System.currentTimeMillis();
        long jM20731p = z11 ? this.f17756E.m20731p() : System.currentTimeMillis();
        if (jM20731p <= 0) {
            jM20731p = System.currentTimeMillis();
        }
        c40006p.f145896e = jM20731p;
        c40006p.f145900i = z13;
        this.f17756E.m20735t(c40006p, z11);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: Z9 */
    public void mo20662Z9() {
        m20834Ka(true);
    }

    /* renamed from: Ca */
    public static /* synthetic */ void m20829Ca(StarChatFragment starChatFragment, AbstractC40454m abstractC40454m, String str, Boolean bool) {
        starChatFragment.f17756E.m20722g(abstractC40454m);
        AbstractC3149a.m5296f(C0094d.m405e().m134027m()).m5302h(str, abstractC40454m.m164488o());
    }

    /* renamed from: Ea */
    public static /* synthetic */ void m20831Ea(StarChatFragment starChatFragment, AbstractC40454m abstractC40454m, Boolean bool) {
        starChatFragment.f17756E.m20722g(abstractC40454m);
        C40446e c40446eM19398r = C5807m.m19398r(abstractC40454m.m164466d());
        c40446eM19398r.m164458Y(abstractC40454m.m164468e());
        AiAnswerWaitMessage aiAnswerWaitMessageM19395o = C5807m.m19395o();
        MessageCenter.m19324q().m19338v(aiAnswerWaitMessageM19395o);
        C0094d.m406i().m417m(c40446eM19398r, aiAnswerWaitMessageM19395o.m164478j(), new C5929s());
    }

    /* renamed from: Fa */
    public static /* synthetic */ void m20832Fa(long j11, List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        long time = new Date().getTime() + j11;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C40456o c40456o = (C40456o) it.next();
            c40456o.m164454U(time);
            c40456o.m164492q0(time);
            MessageSetting messageSetting = new MessageSetting();
            messageSetting.m19352f(j11);
            MessageCenter.m19324q().m19339w(c40456o, messageSetting);
            j11 += 300;
            time += 50;
        }
    }

    /* renamed from: Na */
    public static StarChatFragment m20835Na(AiChatParams aiChatParams) {
        StarChatFragment starChatFragment = new StarChatFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("chat_params", aiChatParams);
        starChatFragment.setArguments(bundle);
        return starChatFragment;
    }

    /* renamed from: Ua */
    private void m20838Ua(AbstractC40454m abstractC40454m) {
        DislikeParam dislikeParam = new DislikeParam();
        MessageExtra messageExtraM164476i = abstractC40454m.m164476i();
        dislikeParam.content = abstractC40454m.mo19406u0();
        if (messageExtraM164476i != null && TextUtils.equals(messageExtraM164476i.getAgentTag(), AiPlatform.robot.name())) {
            dislikeParam.robotId = abstractC40454m.m164493r();
            dislikeParam.messageId = abstractC40454m.m164440B();
            dislikeParam.conversationId = abstractC40454m.m164439A();
        }
        C5992b.m20581c(this, dislikeParam);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: E9 */
    public AbstractC39461b mo20636E9() {
        return new C32978c();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: F9 */
    public String mo20637F9() {
        return "";
    }

    /* renamed from: Ja */
    public final boolean m20841Ja(String str) {
        AiPPTGenerationPanel aiPPTGenerationPanel = (AiPPTGenerationPanel) this.f17752A.m21144a("13");
        PPTOption selectedScene = aiPPTGenerationPanel.getSelectedScene();
        if (selectedScene == null) {
            Toast.makeText(requireContext(), C5947R.string.cxai_select_template_first, 0).show();
            return false;
        }
        PPTTemplate pPTTemplateM21159e = aiPPTGenerationPanel.m21159e(selectedScene.getId());
        if (pPTTemplateM21159e == null) {
            Toast.makeText(requireContext(), C5947R.string.cxai_select_template_first, 0).show();
            return false;
        }
        AgentPPTStructRequester.m19853A(str, selectedScene.getId(), pPTTemplateM21159e);
        C0091a.m360i(getContext());
        return true;
    }

    /* renamed from: La */
    public final boolean m20842La(List<AiAnalysisFile> list) {
        if (this.f17752A.m21148e() && !list.isEmpty() && list.get(0).m18931e() == AnalysisFileType.image) {
            AiTranslationPanel aiTranslationPanel = (AiTranslationPanel) this.f17752A.m21144a("9");
            if (aiTranslationPanel.getVisibility() == 0) {
                C32729a.m133107f().m133108d(aiTranslationPanel.mo21151a("", 1), list.get(0).m18930d());
                return true;
            }
        }
        return false;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: M9 */
    public void mo20645M9() {
        this.f17832S = new C41885a(this.f17755D);
        if (this.f17755D.isShowPrologueQuestion()) {
            C32733e.m133113d().m133118g();
        }
        AiGuideManager.m19290g().m19299n();
        if (!AiAccountManager.m18917c().m18920e()) {
            PPTTemplateManager.m19883j().m19887m();
        }
        m20834Ka(false);
    }

    /* renamed from: Oa */
    public final void m20844Oa(AiGuideCategory aiGuideCategory) {
        if (aiGuideCategory == null || !aiGuideCategory.isSelected()) {
            m20642J9();
        } else if (AiChannelData.isCardPanel(aiGuideCategory.getChannelId())) {
            m20847Ta(aiGuideCategory.getChannelId());
        } else {
            AiGuideManager.m19290g().m19298m(aiGuideCategory.getChannelId());
            m20693ua();
        }
    }

    /* renamed from: Pa */
    public void m20845Pa(View view) {
        if (view == this.f17773k.m22101c()) {
            C5992b.m20585g(this);
        }
    }

    /* renamed from: Ta */
    public final void m20847Ta(String str) {
        m20677ka(AiChannelVisible.gone);
        this.f17752A.m21150g(str);
        this.f17784v.m21095b();
        this.f17781s.m21130b();
        this.f17782t.setInputTheme(1);
        this.f17782t.mo21107a();
        AiGuideManager.m19290g().m19298m(str);
        if (TextUtils.equals(str, "13")) {
            PPTTemplateManager.m19883j().m19887m();
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: V9 */
    public void mo20656V9(AbstractC40454m abstractC40454m) {
        String title = this.f17773k.getTitle();
        String strM20850a = this.f17831R.m20850a(abstractC40454m, title);
        if (TextUtils.equals(title, strM20850a)) {
            return;
        }
        this.f17773k.setTitle(strM20850a);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment, p912r7.InterfaceC39479b
    /* renamed from: X6 */
    public void mo20658X6(InterfaceC39478a interfaceC39478a, View view) {
        if (interfaceC39478a instanceof AiTranslationPanel) {
            m20843Ma((AiTranslationPanel) interfaceC39478a, view);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ga */
    public AiPlatform mo20670ga() {
        return AiPlatform.star;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: la */
    public void mo20678la(String str) {
        if (this.f17833T != null) {
            AbstractC3149a.m5297j().m5305l(this.f17833T.m134052a()).m5301g(str, this.f17783u.getChooseFileList(), new RequestExtra(), AiPlatform.star);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: na */
    public boolean mo20681na(String str) {
        String channelId = this.f17752A.getChannelId();
        String strM21145b = this.f17752A.m21145b(str, 0);
        if (TextUtils.equals(channelId, "6")) {
            C5909i.m20026n(strM21145b, AiCoze.writing);
            C0091a.m351A(getContext());
            return true;
        }
        if (TextUtils.equals(channelId, "9")) {
            C5909i.m20026n(strM21145b, AiCoze.translation);
            C0091a.m377z(getContext());
            return true;
        }
        if (TextUtils.equals(channelId, "12")) {
            C35078a.m139135s(strM21145b);
            C0091a.m363l(getContext());
            return true;
        }
        if (TextUtils.equals(channelId, "13")) {
            return m20841Ja(strM21145b);
        }
        return true;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ra */
    public void mo20689ra() {
        this.f17773k.setVisibility(this.f17755D.isUseToolbar() ? 0 : 8);
        this.f17753B.setVisibility(8);
        this.f17778p.m20906z(C5947R.drawable.cxai_ic_chat_firefly_avatar, true);
        this.f17780r.setEnableVisible(true);
        this.f17782t.setDefHint(getString(C5947R.string.cxai_typing_or_say_star));
        this.f17782t.setDefFocusHint(getString(C5947R.string.cxai_ask_all_questions));
        this.f17782t.setToolSwitchEnable(true);
        this.f17782t.setCameraEnable(true);
        this.f17782t.m21125z();
        this.f17783u.setSupportQuickOptions(true);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: wa */
    public void mo20695wa(AiPrologue.State state) {
        long jM169335n = 300;
        if (state == AiPrologue.State.force_show || TextUtils.isEmpty(this.f17755D.getAgentId())) {
            C41885a c41885a = new C41885a(this.f17755D);
            jM169335n = 300 + (c41885a.m21400k(state) ? c41885a.m169335n() : 0L);
        }
        m20839Ha(jM169335n);
        C40655h.m165396g().m165402k(requireContext(), AiAccountManager.m18917c().m18919d().getUid());
    }

    /* renamed from: Qa */
    private void m20836Qa(MultiPlatformAgent multiPlatformAgent) {
        C0100a requestConfig = multiPlatformAgent.getRequestConfig();
        String strM441b = requestConfig.m441b();
        if (requestConfig.m444e()) {
            mo20680ma(strM441b);
        } else {
            this.f17782t.setInputText(strM441b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ra */
    public void m20837Ra(MultiPlatformAgent multiPlatformAgent) {
        if (!TextUtils.isEmpty(multiPlatformAgent.getRequestConfig().m441b())) {
            m20836Qa(multiPlatformAgent);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment, p1041w7.InterfaceC41144f
    /* renamed from: D7 */
    public void mo20634D7() {
        super.mo20634D7();
        this.f17833T = new C32979d(UUID.randomUUID().toString());
    }

    /* renamed from: Ha */
    public final void m20839Ha(final long j11) {
        C40655h.m165396g().m165402k(requireContext(), AiAccountManager.m18917c().m18919d().getUid()).observe(getViewLifecycleOwner(), new Observer() { // from class: l7.v0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                StarChatFragment.m20832Fa(j11, (List) obj);
            }
        });
    }

    @Override // p762m7.InterfaceC37685f
    /* renamed from: I5 */
    public void mo20749I5(AbstractC40454m abstractC40454m, AiRelationQuestion aiRelationQuestion) {
        if (aiRelationQuestion.getPlatform() == AiPlatform.coze) {
            C5993c.m20588a().mo4015g();
            C5909i.m20027o(aiRelationQuestion);
        } else {
            mo20680ma(aiRelationQuestion.getTitle());
        }
    }

    /* renamed from: Ia */
    public final void m20840Ia() {
        Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(C5947R.id.fl_multimodal_channel);
        if (fragmentFindFragmentById instanceof AiMultimodalChannelFragment) {
            ((AiMultimodalChannelFragment) fragmentFindFragmentById).close();
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: K9 */
    public void mo20643K9() {
        m20840Ia();
        if (this.f17752A.m21148e()) {
            this.f17752A.m21146c();
            this.f17784v.m21094a();
            this.f17781s.m21132d();
            this.f17782t.setInputTheme(0);
            this.f17782t.m21121v("");
            m20677ka(AiChannelVisible.anim_show);
        }
    }

    /* renamed from: Ma */
    public final void m20843Ma(AiTranslationPanel aiTranslationPanel, View view) {
        if (view == aiTranslationPanel.m21328l()) {
            m20696xa();
        } else if (view == aiTranslationPanel.m21327k()) {
            m20697ya();
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment, p762m7.InterfaceC37685f
    /* renamed from: N6 */
    public void mo20646N6(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view, AbstractC40454m abstractC40454m) {
        super.mo20646N6(viewOnClickListenerC6075d, view, abstractC40454m);
        if (view == viewOnClickListenerC6075d.m21430f()) {
            m20838Ua(abstractC40454m);
            viewOnClickListenerC6075d.m21429e();
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: N9 */
    public void mo20647N9() {
        super.mo20647N9();
        this.f17773k.setCallback(new AiTabBar.InterfaceC6142a() { // from class: l7.t0
            @Override // com.chaoxing.aivoiceui.p209ui.view.AiTabBar.InterfaceC6142a
            /* renamed from: a */
            public final void mo22102a(View view) {
                this.f137952a.m20845Pa(view);
            }
        });
        AiGuideManager.m19290g().m19292f(getViewLifecycleOwner(), this.f17837X);
        PPTTemplateManager.m19883j().m19884i(this, this.f17838Y);
        C41313a.m167147f().m167148c(this.f17836W);
        AbstractC33542a abstractC33542aMo91621M = C41879b.m169325b().mo91621M();
        if (abstractC33542aMo91621M != null) {
            abstractC33542aMo91621M.m135773a(this.f17835V);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: P9 */
    public boolean mo20649P9() {
        return C41309b.m167131f();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: S9 */
    public void mo20653S9() {
        super.mo20653S9();
        this.f17756E.m20728m().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.u0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f137955a.m20844Oa((AiGuideCategory) obj);
            }
        });
    }

    /* renamed from: Sa */
    public void m20846Sa() {
        C5993c.m20588a().mo4015g();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: U9 */
    public void mo20655U9(List<AiAnalysisFile> list) {
        if (m20842La(list)) {
            mo20643K9();
            return;
        }
        this.f17781s.m21131c();
        m20677ka(AiChannelVisible.gone);
        m20635D9();
        this.f17783u.m21305s(this.f17783u.m21293g(list, this.f17755D.getPlatform()), this.f17833T);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ba */
    public void mo20664ba(C35263a c35263a) {
        super.mo20664ba(c35263a);
        if (!c35263a.m140340c()) {
            this.f17834U = true;
            C5871c.m19666c();
        }
        final MultiPlatformAgent multiPlatformAgentM20577a = C5991a.m20577a(this.f17755D.getAgentId());
        if (!c35263a.m140340c() && multiPlatformAgentM20577a != null && multiPlatformAgentM20577a.getRequestConfig() != null) {
            m20547j9().postDelayed(new Runnable() { // from class: l7.x0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f137965a.m20837Ra(multiPlatformAgentM20577a);
                }
            }, 400L);
        }
        this.f17831R.m20852c(c35263a.m140338a());
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ha */
    public void mo20672ha(final AbstractC40454m abstractC40454m) {
        C40005o.m162647o(requireContext(), abstractC40454m.m164478j()).observe(this, new Observer() { // from class: l7.s0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                StarChatFragment.m20831Ea(this.f137947a, abstractC40454m, (Boolean) obj);
            }
        });
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ja */
    public void mo20675ja() {
        super.mo20675ja();
        m20846Sa();
        C38095b.m156824e().m156827c();
        C41313a.m167147f().m167159o(this.f17836W);
        AbstractC33542a abstractC33542aMo91621M = C41879b.m169325b().mo91621M();
        if (abstractC33542aMo91621M != null) {
            abstractC33542aMo91621M.m135776d(this.f17835V);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ma */
    public void mo20680ma(String str) {
        AbstractC3149a.m5297j().m5302h(str, AiPlatform.star);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f17831R = (StarViewModel) new ViewModelProvider(this).get(StarViewModel.class);
        this.f17832S = new C41885a(this.f17755D);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: qa */
    public void mo20686qa() {
        super.mo20686qa();
        AiMultimodalChannelFragment aiMultimodalChannelFragmentM21217s9 = AiMultimodalChannelFragment.m21217s9();
        getChildFragmentManager().beginTransaction().replace(C5947R.id.fl_multimodal_channel, aiMultimodalChannelFragmentM21217s9).commitAllowingStateLoss();
        getChildFragmentManager().beginTransaction().replace(C5947R.id.fl_multimodal_bottom_panel, AiMultimodalBottomFragment.m21207m9("")).commitAllowingStateLoss();
        this.f17786x.m21143f(this.f17788z, aiMultimodalChannelFragmentM21217s9);
    }

    @Override // p762m7.InterfaceC37685f
    /* renamed from: t2 */
    public void mo20766t2(final AbstractC40454m abstractC40454m, final String str) {
        C40005o.m162647o(requireContext(), abstractC40454m.m164478j()).observe(this, new Observer() { // from class: l7.w0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                StarChatFragment.m20829Ca(this.f137961a, abstractC40454m, str, (Boolean) obj);
            }
        });
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ca */
    public void mo20665ca(int i11) {
    }
}
