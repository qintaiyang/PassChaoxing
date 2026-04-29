package com.chaoxing.aivoiceui.p176ui.chat;

import a5.a;
import a5.d;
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
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.platform.star.multimodal.AiChannelVisible;
import com.chaoxing.aicore.platform.star.session.C5345c;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.C5383i;
import com.chaoxing.aicore.request.C5403s;
import com.chaoxing.aicore.request.agent.bean.PPTOption;
import com.chaoxing.aicore.request.agent.bean.PPTOptionData;
import com.chaoxing.aicore.request.agent.bean.PPTTemplate;
import com.chaoxing.aicore.request.agent.bean.PPTTemplateData;
import com.chaoxing.aicore.request.agent.ppt.AgentPPTStructRequester;
import com.chaoxing.aicore.request.agent.ppt.PPTTemplateManager;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiChatParams;
import com.chaoxing.aivoiceui.p176ui.C5465a;
import com.chaoxing.aivoiceui.p176ui.C5466b;
import com.chaoxing.aivoiceui.p176ui.C5467c;
import com.chaoxing.aivoiceui.p176ui.chat.StarChatFragment;
import com.chaoxing.aivoiceui.p176ui.chat.panel.ppt.AiPPTGenerationPanel;
import com.chaoxing.aivoiceui.p176ui.chat.panel.question.category.AiMultimodalBottomFragment;
import com.chaoxing.aivoiceui.p176ui.chat.panel.question.category.AiMultimodalChannelFragment;
import com.chaoxing.aivoiceui.p176ui.chat.panel.translation.AiTranslationPanel;
import com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue;
import com.chaoxing.aivoiceui.p176ui.chat.selection.ViewOnClickListenerC5549d;
import com.chaoxing.aivoiceui.p176ui.dislike.DislikeParam;
import com.chaoxing.aivoiceui.p176ui.view.AiTabBar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import p032c8.AbstractC2683a;
import p196e6.C5798a;
import p196e6.C5802e;
import p207f6.C5847c;
import p207f6.C5848d;
import p227h5.AbstractC5985a;
import p248j6.C6084a;
import p257k5.C6099a;
import p297o5.C6334b;
import p333r6.AbstractC6767b;
import p334r7.InterfaceC6773a;
import p343s5.C7202o;
import p343s5.C7203p;
import p363u5.AbstractC7384m;
import p363u5.C7376e;
import p363u5.C7386o;
import p373v5.C7438h;
import p393x5.C7756b;
import p394x6.C7759a;
import p414z6.C7910b;
import p415z7.C7914a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class StarChatFragment extends AiBaseChatFragment {

    /* renamed from: R */
    public StarViewModel f16104R;

    /* renamed from: S */
    public C7914a f16105S;

    /* renamed from: T */
    public C5848d f16106T;

    /* renamed from: U */
    public boolean f16107U;

    /* renamed from: V */
    public final AbstractC5985a.a f16108V = new C5481a();

    /* renamed from: W */
    public final C7759a.b f16109W = new C5482b();

    /* renamed from: X */
    public final AiGuideManager.InterfaceC5249a f16110X = new C5483c();

    /* renamed from: Y */
    public final PPTTemplateManager.InterfaceC5371c f16111Y = new C5484d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.StarChatFragment$a */
    public class C5481a implements AbstractC5985a.a {
        public C5481a() {
        }

        @Override // p227h5.AbstractC5985a.a
        /* renamed from: a */
        public void mo17589a() {
            StarChatFragment starChatFragment = StarChatFragment.this;
            if (starChatFragment.f16107U) {
                starChatFragment.f16105S.m18150k(AiPrologue.State.force_show);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.StarChatFragment$b */
    public class C5482b implements C7759a.b {
        public C5482b() {
        }

        @Override // p394x6.C7759a.b
        /* renamed from: a */
        public void mo17590a(String str, List<StudentAffairsRobot> list, boolean z9) {
            StarChatFragment starChatFragment = StarChatFragment.this;
            if (starChatFragment.f16107U && z9) {
                starChatFragment.f16105S.m18150k(AiPrologue.State.force_show);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.StarChatFragment$c */
    public class C5483c extends AiGuideManager.C5250b {
        public C5483c() {
        }

        @Override // com.chaoxing.aicore.persistent.guide.AiGuideManager.C5250b, com.chaoxing.aicore.persistent.guide.AiGuideManager.InterfaceC5249a
        /* renamed from: b */
        public void mo16043b(String str) {
            StarChatFragment.this.f16025A.m17898f(str, AiGuideManager.m16030g().m16034i(str));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.StarChatFragment$d */
    public class C5484d implements PPTTemplateManager.InterfaceC5371c {
        public C5484d() {
        }

        @Override // com.chaoxing.aicore.request.agent.ppt.PPTTemplateManager.InterfaceC5371c
        /* renamed from: a */
        public void mo16633a(String str, PPTTemplateData pPTTemplateData) {
            InterfaceC6773a interfaceC6773aM17893a = StarChatFragment.this.f16025A.m17893a(AiChannelData.channel_ppt);
            if (interfaceC6773aM17893a instanceof AiPPTGenerationPanel) {
                ((AiPPTGenerationPanel) interfaceC6773aM17893a).m17912k(str, pPTTemplateData);
            }
        }

        @Override // com.chaoxing.aicore.request.agent.ppt.PPTTemplateManager.InterfaceC5371c
        /* renamed from: b */
        public void mo16634b(PPTOptionData pPTOptionData) {
            InterfaceC6773a interfaceC6773aM17893a = StarChatFragment.this.f16025A.m17893a(AiChannelData.channel_ppt);
            if (interfaceC6773aM17893a instanceof AiPPTGenerationPanel) {
                ((AiPPTGenerationPanel) interfaceC6773aM17893a).setScene(pPTOptionData);
            }
        }
    }

    /* renamed from: Ka */
    private void m17575Ka(boolean z9) {
        boolean z10 = false;
        boolean z11 = (z9 || TextUtils.isEmpty(this.f16028D.getLocateMsgId())) ? false : true;
        C7203p c7203p = new C7203p(AiAccountManager.m15657c().m15659d().getUid());
        c7203p.f22623f = AiPlatform.star.name();
        c7203p.f22624g = 20;
        if (!z9 && !this.f16105S.m18149i()) {
            z10 = true;
        }
        c7203p.f22625h = z10;
        c7203p.f22621d = z11 ? this.f16028D.getLocateMsgTime() : System.currentTimeMillis();
        long jM17472p = z9 ? this.f16029E.m17472p() : System.currentTimeMillis();
        if (jM17472p <= 0) {
            jM17472p = System.currentTimeMillis();
        }
        c7203p.f22622e = jM17472p;
        c7203p.f22626i = z11;
        this.f16029E.m17476t(c7203p, z9);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: Z9 */
    public void mo17403Z9() {
        m17575Ka(true);
    }

    /* renamed from: Ca */
    public static /* synthetic */ void m17570Ca(StarChatFragment starChatFragment, AbstractC7384m abstractC7384m, String str, Boolean bool) {
        starChatFragment.f16029E.m17463g(abstractC7384m);
        AbstractC2683a.m2222f(d.e().m19698m()).m2228h(str, abstractC7384m.m24710o());
    }

    /* renamed from: Ea */
    public static /* synthetic */ void m17572Ea(StarChatFragment starChatFragment, AbstractC7384m abstractC7384m, Boolean bool) {
        starChatFragment.f16029E.m17463g(abstractC7384m);
        C7376e c7376eM16138r = C5281m.m16138r(abstractC7384m.m24688d());
        c7376eM16138r.m24680Y(abstractC7384m.m24690e());
        AiAnswerWaitMessage aiAnswerWaitMessageM16135o = C5281m.m16135o();
        MessageCenter.m16064q().m16078v(aiAnswerWaitMessageM16135o);
        d.i().m(c7376eM16138r, aiAnswerWaitMessageM16135o.m24700j(), new C5403s());
    }

    /* renamed from: Fa */
    public static /* synthetic */ void m17573Fa(long j9, List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        long time = new Date().getTime() + j9;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C7386o c7386o = (C7386o) it.next();
            c7386o.m24676U(time);
            c7386o.m24714q0(time);
            MessageSetting messageSetting = new MessageSetting();
            messageSetting.m16092f(j9);
            MessageCenter.m16064q().m16079w(c7386o, messageSetting);
            j9 += 300;
            time += 50;
        }
    }

    /* renamed from: Na */
    public static StarChatFragment m17576Na(AiChatParams aiChatParams) {
        StarChatFragment starChatFragment = new StarChatFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("chat_params", aiChatParams);
        starChatFragment.setArguments(bundle);
        return starChatFragment;
    }

    /* renamed from: Ua */
    private void m17579Ua(AbstractC7384m abstractC7384m) {
        DislikeParam dislikeParam = new DislikeParam();
        MessageExtra messageExtraM24698i = abstractC7384m.m24698i();
        dislikeParam.content = abstractC7384m.mo16146u0();
        if (messageExtraM24698i != null && TextUtils.equals(messageExtraM24698i.getAgentTag(), AiPlatform.robot.name())) {
            dislikeParam.robotId = abstractC7384m.m24715r();
            dislikeParam.messageId = abstractC7384m.m24662B();
            dislikeParam.conversationId = abstractC7384m.m24661A();
        }
        C5466b.m17322c(this, dislikeParam);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: E9 */
    public AbstractC6767b mo17377E9() {
        return new C5847c();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: F9 */
    public String mo17378F9() {
        return "";
    }

    /* renamed from: Ja */
    public final boolean m17582Ja(String str) {
        AiPPTGenerationPanel aiPPTGenerationPanel = (AiPPTGenerationPanel) this.f16025A.m17893a(AiChannelData.channel_ppt);
        PPTOption selectedScene = aiPPTGenerationPanel.getSelectedScene();
        if (selectedScene == null) {
            Toast.makeText(requireContext(), C5421R.string.cxai_select_template_first, 0).show();
            return false;
        }
        PPTTemplate pPTTemplateM17908e = aiPPTGenerationPanel.m17908e(selectedScene.getId());
        if (pPTTemplateM17908e == null) {
            Toast.makeText(requireContext(), C5421R.string.cxai_select_template_first, 0).show();
            return false;
        }
        AgentPPTStructRequester.m16594A(str, selectedScene.getId(), pPTTemplateM17908e);
        a.i(getContext());
        return true;
    }

    /* renamed from: La */
    public final boolean m17583La(List<AiAnalysisFile> list) {
        if (this.f16025A.m17897e() && !list.isEmpty() && list.get(0).m15671e() == AnalysisFileType.image) {
            AiTranslationPanel aiTranslationPanel = (AiTranslationPanel) this.f16025A.m17893a(AiChannelData.channel_translation);
            if (aiTranslationPanel.getVisibility() == 0) {
                C5798a.m19532f().m19533d(aiTranslationPanel.mo17900a("", 1), list.get(0).m15670d());
                return true;
            }
        }
        return false;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: M9 */
    public void mo17386M9() {
        this.f16105S = new C7914a(this.f16028D);
        if (this.f16028D.isShowPrologueQuestion()) {
            C5802e.m19538d().m19543g();
        }
        AiGuideManager.m16030g().m16039n();
        if (!AiAccountManager.m15657c().m15660e()) {
            PPTTemplateManager.m16624j().m16628m();
        }
        m17575Ka(false);
    }

    /* renamed from: Oa */
    public final void m17585Oa(AiGuideCategory aiGuideCategory) {
        if (aiGuideCategory == null || !aiGuideCategory.isSelected()) {
            m17383J9();
        } else if (AiChannelData.isCardPanel(aiGuideCategory.getChannelId())) {
            m17588Ta(aiGuideCategory.getChannelId());
        } else {
            AiGuideManager.m16030g().m16038m(aiGuideCategory.getChannelId());
            m17434ua();
        }
    }

    /* renamed from: Pa */
    public void m17586Pa(View view) {
        if (view == this.f16046k.m18862c()) {
            C5466b.m17326g(this);
        }
    }

    /* renamed from: Ta */
    public final void m17588Ta(String str) {
        m17418ka(AiChannelVisible.gone);
        this.f16025A.m17899g(str);
        this.f16057v.m17844b();
        this.f16054s.m17879b();
        this.f16055t.setInputTheme(1);
        this.f16055t.mo17856a();
        AiGuideManager.m16030g().m16038m(str);
        if (TextUtils.equals(str, AiChannelData.channel_ppt)) {
            PPTTemplateManager.m16624j().m16628m();
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: V9 */
    public void mo17397V9(AbstractC7384m abstractC7384m) {
        String title = this.f16046k.getTitle();
        String strM17591a = this.f16104R.m17591a(abstractC7384m, title);
        if (TextUtils.equals(title, strM17591a)) {
            return;
        }
        this.f16046k.setTitle(strM17591a);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment, p334r7.InterfaceC6774b
    /* renamed from: X6 */
    public void mo17399X6(InterfaceC6773a interfaceC6773a, View view) {
        if (interfaceC6773a instanceof AiTranslationPanel) {
            m17584Ma((AiTranslationPanel) interfaceC6773a, view);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ga */
    public AiPlatform mo17411ga() {
        return AiPlatform.star;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: la */
    public void mo17419la(String str) {
        if (this.f16106T != null) {
            AbstractC2683a.m2223j().m2231l(this.f16106T.m19716a()).m2227g(str, this.f16056u.getChooseFileList(), new RequestExtra(), AiPlatform.star);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: na */
    public boolean mo17422na(String str) {
        String channelId = this.f16025A.getChannelId();
        String strM17894b = this.f16025A.m17894b(str, 0);
        if (TextUtils.equals(channelId, AiChannelData.channel_writing)) {
            C5383i.m16767n(strM17894b, AiCoze.writing);
            a.A(getContext());
            return true;
        }
        if (TextUtils.equals(channelId, AiChannelData.channel_translation)) {
            C5383i.m16767n(strM17894b, AiCoze.translation);
            a.z(getContext());
            return true;
        }
        if (TextUtils.equals(channelId, AiChannelData.channel_text_to_image)) {
            C6084a.m20431s(strM17894b);
            a.l(getContext());
            return true;
        }
        if (TextUtils.equals(channelId, AiChannelData.channel_ppt)) {
            return m17582Ja(strM17894b);
        }
        return true;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ra */
    public void mo17430ra() {
        this.f16046k.setVisibility(this.f16028D.isUseToolbar() ? 0 : 8);
        this.f16026B.setVisibility(8);
        this.f16051p.m17647z(C5421R.drawable.cxai_ic_chat_firefly_avatar, true);
        this.f16053r.setEnableVisible(true);
        this.f16055t.setDefHint(getString(C5421R.string.cxai_typing_or_say_star));
        this.f16055t.setDefFocusHint(getString(C5421R.string.cxai_ask_all_questions));
        this.f16055t.setToolSwitchEnable(true);
        this.f16055t.setCameraEnable(true);
        this.f16055t.m17874z();
        this.f16056u.setSupportQuickOptions(true);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: wa */
    public void mo17436wa(AiPrologue.State state) {
        long jM26185n = 300;
        if (state == AiPrologue.State.force_show || TextUtils.isEmpty(this.f16028D.getAgentId())) {
            C7914a c7914a = new C7914a(this.f16028D);
            jM26185n = 300 + (c7914a.m18150k(state) ? c7914a.m26185n() : 0L);
        }
        m17580Ha(jM26185n);
        C7438h.m24898g().m24904k(requireContext(), AiAccountManager.m15657c().m15659d().getUid());
    }

    /* renamed from: Qa */
    private void m17577Qa(MultiPlatformAgent multiPlatformAgent) {
        a6.a requestConfig = multiPlatformAgent.getRequestConfig();
        String strB = requestConfig.b();
        if (requestConfig.e()) {
            mo17421ma(strB);
        } else {
            this.f16055t.setInputText(strB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ra */
    public void m17578Ra(MultiPlatformAgent multiPlatformAgent) {
        if (!TextUtils.isEmpty(multiPlatformAgent.getRequestConfig().b())) {
            m17577Qa(multiPlatformAgent);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment, p385w7.InterfaceC7696f
    /* renamed from: D7 */
    public void mo17375D7() {
        super.mo17375D7();
        this.f16106T = new C5848d(UUID.randomUUID().toString());
    }

    /* renamed from: Ha */
    public final void m17580Ha(final long j9) {
        C7438h.m24898g().m24904k(requireContext(), AiAccountManager.m15657c().m15659d().getUid()).observe(getViewLifecycleOwner(), new Observer() { // from class: l7.v0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                StarChatFragment.m17573Fa(j9, (List) obj);
            }
        });
    }

    @Override // p279m7.InterfaceC6246f
    /* renamed from: I5 */
    public void mo17490I5(AbstractC7384m abstractC7384m, AiRelationQuestion aiRelationQuestion) {
        if (aiRelationQuestion.getPlatform() == AiPlatform.coze) {
            C5467c.m17329a().mo1978g();
            C5383i.m16768o(aiRelationQuestion);
        } else {
            mo17421ma(aiRelationQuestion.getTitle());
        }
    }

    /* renamed from: Ia */
    public final void m17581Ia() {
        Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(C5421R.id.fl_multimodal_channel);
        if (fragmentFindFragmentById instanceof AiMultimodalChannelFragment) {
            ((AiMultimodalChannelFragment) fragmentFindFragmentById).close();
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: K9 */
    public void mo17384K9() {
        m17581Ia();
        if (this.f16025A.m17897e()) {
            this.f16025A.m17895c();
            this.f16057v.m17843a();
            this.f16054s.m17881d();
            this.f16055t.setInputTheme(0);
            this.f16055t.m17870v("");
            m17418ka(AiChannelVisible.anim_show);
        }
    }

    /* renamed from: Ma */
    public final void m17584Ma(AiTranslationPanel aiTranslationPanel, View view) {
        if (view == aiTranslationPanel.m18078l()) {
            m17437xa();
        } else if (view == aiTranslationPanel.m18077k()) {
            m17438ya();
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment, p279m7.InterfaceC6246f
    /* renamed from: N6 */
    public void mo17387N6(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view, AbstractC7384m abstractC7384m) {
        super.mo17387N6(viewOnClickListenerC5549d, view, abstractC7384m);
        if (view == viewOnClickListenerC5549d.m18181f()) {
            m17579Ua(abstractC7384m);
            viewOnClickListenerC5549d.m18180e();
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: N9 */
    public void mo17388N9() {
        super.mo17388N9();
        this.f16046k.setCallback(new AiTabBar.InterfaceC5616a() { // from class: l7.t0
            @Override // com.chaoxing.aivoiceui.p176ui.view.AiTabBar.InterfaceC5616a
            /* renamed from: a */
            public final void mo18863a(View view) {
                this.f19074a.m17586Pa(view);
            }
        });
        AiGuideManager.m16030g().m16032f(getViewLifecycleOwner(), this.f16110X);
        PPTTemplateManager.m16624j().m16625i(this, this.f16111Y);
        C7759a.m25404f().m25405c(this.f16109W);
        AbstractC5985a abstractC5985aMo26145M = C7910b.m26178b().mo26145M();
        if (abstractC5985aMo26145M != null) {
            abstractC5985aMo26145M.m20142a(this.f16108V);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: P9 */
    public boolean mo17390P9() {
        return C7756b.m25388f();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: S9 */
    public void mo17394S9() {
        super.mo17394S9();
        this.f16029E.m17469m().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.u0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f19077a.m17585Oa((AiGuideCategory) obj);
            }
        });
    }

    /* renamed from: Sa */
    public void m17587Sa() {
        C5467c.m17329a().mo1978g();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: U9 */
    public void mo17396U9(List<AiAnalysisFile> list) {
        if (m17583La(list)) {
            mo17384K9();
            return;
        }
        this.f16054s.m17880c();
        m17418ka(AiChannelVisible.gone);
        m17376D9();
        this.f16056u.m18055s(this.f16056u.m18043g(list, this.f16028D.getPlatform()), this.f16106T);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ba */
    public void mo17405ba(C6099a c6099a) {
        super.mo17405ba(c6099a);
        if (!c6099a.m20453c()) {
            this.f16107U = true;
            C5345c.m16406c();
        }
        final MultiPlatformAgent multiPlatformAgentM17318a = C5465a.m17318a(this.f16028D.getAgentId());
        if (!c6099a.m20453c() && multiPlatformAgentM17318a != null && multiPlatformAgentM17318a.getRequestConfig() != null) {
            m17288j9().postDelayed(new Runnable() { // from class: l7.x0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f19087a.m17578Ra(multiPlatformAgentM17318a);
                }
            }, 400L);
        }
        this.f16104R.m17593c(c6099a.m20451a());
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ha */
    public void mo17413ha(final AbstractC7384m abstractC7384m) {
        C7202o.m24132o(requireContext(), abstractC7384m.m24700j()).observe(this, new Observer() { // from class: l7.s0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                StarChatFragment.m17572Ea(this.f19069a, abstractC7384m, (Boolean) obj);
            }
        });
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ja */
    public void mo17416ja() {
        super.mo17416ja();
        m17587Sa();
        C6334b.m21117e().m21120c();
        C7759a.m25404f().m25416o(this.f16109W);
        AbstractC5985a abstractC5985aMo26145M = C7910b.m26178b().mo26145M();
        if (abstractC5985aMo26145M != null) {
            abstractC5985aMo26145M.m20145d(this.f16108V);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ma */
    public void mo17421ma(String str) {
        AbstractC2683a.m2223j().m2228h(str, AiPlatform.star);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f16104R = (StarViewModel) new ViewModelProvider(this).get(StarViewModel.class);
        this.f16105S = new C7914a(this.f16028D);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: qa */
    public void mo17427qa() {
        super.mo17427qa();
        AiMultimodalChannelFragment aiMultimodalChannelFragmentM17966s9 = AiMultimodalChannelFragment.m17966s9();
        getChildFragmentManager().beginTransaction().replace(C5421R.id.fl_multimodal_channel, aiMultimodalChannelFragmentM17966s9).commitAllowingStateLoss();
        getChildFragmentManager().beginTransaction().replace(C5421R.id.fl_multimodal_bottom_panel, AiMultimodalBottomFragment.m17956m9("")).commitAllowingStateLoss();
        this.f16059x.m17892f(this.f16061z, aiMultimodalChannelFragmentM17966s9);
    }

    @Override // p279m7.InterfaceC6246f
    /* renamed from: t2 */
    public void mo17507t2(final AbstractC7384m abstractC7384m, final String str) {
        C7202o.m24132o(requireContext(), abstractC7384m.m24700j()).observe(this, new Observer() { // from class: l7.w0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                StarChatFragment.m17570Ca(this.f19083a, abstractC7384m, str, (Boolean) obj);
            }
        });
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ca */
    public void mo17406ca(int i9) {
    }
}
