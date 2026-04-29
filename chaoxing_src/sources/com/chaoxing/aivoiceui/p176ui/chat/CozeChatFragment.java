package com.chaoxing.aivoiceui.p176ui.chat;

import a6.a;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.aicommon.utils.C5138i;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.config.preset.AiCoze;
import com.chaoxing.aicore.coze.C5178f;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.coze.bean.CozeDataModel;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aicore.data.AiRelationQuestion;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.setting.AgentSetting;
import com.chaoxing.aicore.platform.star.multimodal.AiChannelVisible;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiChatParams;
import com.chaoxing.aivoiceui.p176ui.C5466b;
import com.chaoxing.aivoiceui.p176ui.C5467c;
import com.chaoxing.aivoiceui.p176ui.chat.CozeChatFragment;
import com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue;
import com.chaoxing.aivoiceui.p176ui.chat.selection.ViewOnClickListenerC5549d;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiChatRecyclerView;
import com.chaoxing.aivoiceui.p176ui.coze.CozeViewModel;
import com.chaoxing.aivoiceui.p176ui.coze.MultiPlatformViewModel;
import com.chaoxing.aivoiceui.p176ui.coze.view.CozeToolBar;
import com.chaoxing.aivoiceui.p176ui.dislike.DislikeParam;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p032c8.AbstractC2683a;
import p198e8.C5804a;
import p247j5.C6080f;
import p247j5.C6081g;
import p257k5.C6099a;
import p333r6.AbstractC6767b;
import p343s5.C7202o;
import p343s5.C7203p;
import p343s5.C7207t;
import p363u5.AbstractC7384m;
import p393x5.C7755a;
import p393x5.C7756b;
import p415z7.C7915b;
import p416z8.C7928h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeChatFragment extends AiBaseChatFragment {

    /* renamed from: R */
    public CozeViewModel f16082R;

    /* renamed from: S */
    public MultiPlatformViewModel f16083S;

    /* renamed from: T */
    public C6081g f16084T;

    /* renamed from: Qa */
    public final void m17498Qa(int i9) {
        if (i9 == 1) {
            m17489Ha();
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: Z9 */
    public void mo17403Z9() {
        m17491Ia(true);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: na */
    public boolean mo17422na(String str) {
        return false;
    }

    /* renamed from: Ea */
    public static /* synthetic */ void m17485Ea(CozeChatFragment cozeChatFragment, AbstractC7384m abstractC7384m, String str, Boolean bool) {
        cozeChatFragment.f16029E.m17463g(abstractC7384m);
        cozeChatFragment.mo17421ma(str);
    }

    /* renamed from: Ga */
    public static /* synthetic */ void m17487Ga(CozeChatFragment cozeChatFragment, CozeDataModel cozeDataModel) {
        cozeChatFragment.f16047l.f16834e.setEnabled(true);
        cozeChatFragment.f16083S.m18393b(0);
        if (cozeDataModel.getResult() != 1) {
            C5138i.m15596j(cozeChatFragment.getContext(), C5421R.string.cxai_create_agent_conversation_failed).m15614s();
        } else {
            cozeChatFragment.m17503Va();
            cozeChatFragment.mo17436wa(AiPrologue.State.force_show);
        }
    }

    /* renamed from: Ka */
    public static CozeChatFragment m17488Ka(AiChatParams aiChatParams) {
        CozeChatFragment cozeChatFragment = new CozeChatFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("chat_params", aiChatParams);
        cozeChatFragment.setArguments(bundle);
        return cozeChatFragment;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: E9 */
    public AbstractC6767b mo17377E9() {
        return new C6080f();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: F9 */
    public String mo17378F9() {
        return this.f16083S.m18401j();
    }

    /* renamed from: Ha */
    public final void m17489Ha() {
        MultiPlatformAgent multiPlatformAgentM18399h = this.f16083S.m18399h();
        if (multiPlatformAgentM18399h == null || multiPlatformAgentM18399h.getNativeAgent() == null) {
            return;
        }
        this.f16047l.f16834e.setEnabled(false);
        C5467c.m17329a().mo1978g();
        CozeCourse cozeCourse = this.f16028D.getCozeCourse();
        AiCozeConfig aiCozeConfig = (AiCozeConfig) multiPlatformAgentM18399h.getNativeAgnet(AiCozeConfig.class);
        C5178f.m15851f(aiCozeConfig.getAppId(), aiCozeConfig.getRobotId(), cozeCourse).observe(getViewLifecycleOwner(), new Observer() { // from class: l7.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CozeChatFragment.m17487Ga(this.f19090a, (CozeDataModel) obj);
            }
        });
    }

    /* renamed from: Ia */
    public final void m17491Ia(boolean z9) {
        String strM18401j = this.f16083S.m18401j();
        AiCozeConfig aiCozeConfigM15859j = C5178f.m15852g().m15859j(strM18401j);
        long jM17472p = this.f16029E.m17472p();
        boolean z10 = false;
        boolean z11 = (z9 || TextUtils.isEmpty(this.f16028D.getLocateMsgId())) ? false : true;
        C7203p c7203p = new C7203p(AiAccountManager.m15657c().m15659d().getUid());
        c7203p.f22619b = strM18401j;
        c7203p.f22620c = !z9 ? C5178f.m15852g().m15857h(strM18401j) : null;
        c7203p.f22623f = this.f16028D.getPlatform().name();
        c7203p.f22624g = 20;
        if (!z9 && !new C7915b(aiCozeConfigM15859j).m18149i()) {
            z10 = true;
        }
        c7203p.f22625h = z10;
        c7203p.f22621d = z11 ? this.f16028D.getLocateMsgTime() : System.currentTimeMillis();
        if (jM17472p <= 0) {
            jM17472p = System.currentTimeMillis();
        }
        c7203p.f22622e = jM17472p;
        c7203p.f22626i = z11;
        this.f16029E.m17476t(c7203p, z9);
    }

    /* renamed from: Ja */
    public final void m17492Ja(AiCozeConfig aiCozeConfig) {
        this.f16047l.setTopTagVisible(!Objects.equals(AiCoze.course_video.getRobotId(), aiCozeConfig.getRobotId()));
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: M9 */
    public void mo17386M9() {
        MultiPlatformAgent multiPlatformAgentM18399h = this.f16083S.m18399h();
        m17505Xa(multiPlatformAgentM18399h);
        m17502Ua(multiPlatformAgentM18399h);
    }

    /* renamed from: Ma */
    public void m17494Ma(View view) {
        CozeToolBar cozeToolBar = this.f16047l;
        if (view == cozeToolBar.f16831b) {
            m17493La();
        } else if (view == cozeToolBar.f16833d) {
            m17495Na();
        } else if (view == cozeToolBar.f16834e) {
            m17489Ha();
        }
    }

    /* renamed from: Na */
    public final void m17495Na() {
        String strM18401j = this.f16083S.m18401j();
        AgentSetting agentSettingM25380b = C7755a.m25380b(strM18401j, this.f16028D.getPlatform());
        agentSettingM25380b.setEnableReadMsg(!agentSettingM25380b.isEnableReadMsg());
        this.f16047l.setEnableReadMsg(agentSettingM25380b.isEnableReadMsg());
        C7755a.m25382d(strM18401j, agentSettingM25380b, this.f16028D.getPlatform());
        if (agentSettingM25380b.isEnableReadMsg()) {
            return;
        }
        this.f16029E.m17452D();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: P9 */
    public boolean mo17390P9() {
        return this.f16028D.isUseGlobalSetting() ? C7756b.m25388f() : C7755a.m25380b(this.f16083S.m18401j(), this.f16028D.getPlatform()).isEnableReadMsg();
    }

    /* renamed from: Pa */
    public final void m17497Pa(MultiPlatformAgent multiPlatformAgent) {
        AiCozeConfig aiCozeConfig = (AiCozeConfig) multiPlatformAgent.getNativeAgnet(AiCozeConfig.class);
        a requestConfig = multiPlatformAgent.getRequestConfig();
        String strB = requestConfig.b();
        List<AiAnalysisFile> listA = requestConfig.a();
        if (!requestConfig.e()) {
            this.f16084T = new C6081g(aiCozeConfig.getAppId());
            this.f16056u.m18055s(this.f16056u.m18043g(listA, this.f16028D.getPlatform()), this.f16084T);
            this.f16055t.setInputText(strB);
            return;
        }
        RequestExtra requestExtra = new RequestExtra();
        requestExtra.mo19909d(RequestExtra.f15426d, this.f16028D.getCozeCourse());
        requestExtra.mo19909d(RequestExtra.f15427e, requestConfig.c());
        requestExtra.mo19909d(RequestExtra.f15428f, requestConfig.d());
        AbstractC2683a.m2220a(aiCozeConfig).m2227g(strB, listA, requestExtra, this.f16028D.getPlatform());
    }

    /* renamed from: Ta */
    public final void m17501Ta(AbstractC7384m abstractC7384m, boolean z9) {
        MultiPlatformAgent multiPlatformAgentM18399h = this.f16083S.m18399h();
        if (multiPlatformAgentM18399h == null || multiPlatformAgentM18399h.getNativeAgent() == null) {
            return;
        }
        this.f16082R.m18390c(abstractC7384m, (AiCozeConfig) multiPlatformAgentM18399h.getNativeAgnet(AiCozeConfig.class), this.f16028D.getCozeCourse(), z9);
        this.f16029E.m17453E(abstractC7384m, new MessageSetting());
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: U9 */
    public void mo17396U9(List<AiAnalysisFile> list) {
        this.f16054s.m17880c();
        m17418ka(AiChannelVisible.gone);
        m17376D9();
        this.f16056u.m18055s(this.f16056u.m18043g(list, this.f16028D.getPlatform()), this.f16084T);
        mo17429r8();
    }

    /* renamed from: Ua */
    public final void m17502Ua(MultiPlatformAgent multiPlatformAgent) {
        if (multiPlatformAgent == null || multiPlatformAgent.getNativeAgent() == null) {
            return;
        }
        this.f16042g.setVisibility(8);
        m17433ta();
        this.f16082R.m18391d(multiPlatformAgent, this.f16028D.getCozeCourse());
    }

    /* renamed from: Va */
    public final void m17503Va() {
        this.f16049n.m18346r(true, false);
        this.f16029E.m17461e(true);
        this.f16051p.m17635n();
        this.f16049n.setRefreshEnabled(true);
    }

    /* renamed from: Wa */
    public final void m17504Wa(String str, List<AiAnalysisFile> list) {
        MultiPlatformAgent multiPlatformAgentM18399h = this.f16083S.m18399h();
        if (multiPlatformAgentM18399h == null || multiPlatformAgentM18399h.getNativeAgent() == null) {
            return;
        }
        if (!Objects.equals(AiCoze.course_video.config().getRobotId(), ((AiCozeConfig) multiPlatformAgentM18399h.getNativeAgnet(AiCozeConfig.class)).getRobotId()) || this.f16028D.getCozeCourse() == null || this.f16028D.getCozeCourse().getReportParams() == null) {
            return;
        }
        HashMap<String, String> reportParams = this.f16028D.getCozeCourse().getReportParams();
        if (list != null && !list.isEmpty() && list.get(0).m15670d() != null) {
            reportParams.put("askObjectId", list.get(0).m15670d().getCx_cs_objectId());
        }
        C7928h.m26268a(str, this.f16028D.getCozeCourse().getReportParams());
    }

    /* renamed from: Xa */
    public final void m17505Xa(MultiPlatformAgent multiPlatformAgent) {
        if (multiPlatformAgent == null || multiPlatformAgent.getNativeAgent() == null) {
            return;
        }
        AiCozeConfig aiCozeConfig = (AiCozeConfig) multiPlatformAgent.getNativeAgnet(AiCozeConfig.class);
        this.f16055t.setToolSwitchEnable(aiCozeConfig.isUpload());
        this.f16055t.setCameraEnable(aiCozeConfig.isUpload());
        m17492Ja(aiCozeConfig);
        this.f16047l.setTitle(aiCozeConfig.getRobotName());
        this.f16047l.setEnableReadMsg(C7755a.m25380b(aiCozeConfig.getRobotId(), this.f16028D.getPlatform()).isEnableReadMsg());
        this.f16047l.setNewConVisible(true);
        this.f16047l.setMenuVisible(this.f16028D.isShowCozeMenu());
        this.f16051p.m17647z(C5421R.drawable.cxai_ic_chat_robot_avatar, false);
        this.f16051p.m17633A(aiCozeConfig.getRobotIcon(), false);
        if (TextUtils.isEmpty(aiCozeConfig.getRobotName())) {
            return;
        }
        C7207t.m24153i(aiCozeConfig, this.f16028D.getCozeCourse());
    }

    /* renamed from: Ya */
    public final void m17506Ya(AbstractC7384m abstractC7384m) {
        MultiPlatformAgent multiPlatformAgentM18399h = this.f16083S.m18399h();
        if (multiPlatformAgentM18399h == null || multiPlatformAgentM18399h.getNativeAgent() == null) {
            return;
        }
        AiCozeConfig aiCozeConfig = (AiCozeConfig) multiPlatformAgentM18399h.getNativeAgnet(AiCozeConfig.class);
        DislikeParam dislikeParam = new DislikeParam();
        dislikeParam.appId = aiCozeConfig.getAppId();
        dislikeParam.robotId = aiCozeConfig.getRobotId();
        dislikeParam.messageId = abstractC7384m.m24662B();
        dislikeParam.conversationId = abstractC7384m.m24661A();
        CozeCourse cozeCourse = this.f16028D.getCozeCourse();
        if (cozeCourse != null) {
            dislikeParam.courseId = cozeCourse.getCourseId();
            dislikeParam.clazzId = cozeCourse.getClazzId();
        }
        dislikeParam.agent = 1;
        dislikeParam.content = abstractC7384m.mo16146u0();
        C5466b.m17322c(this, dislikeParam);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ca */
    public void mo17406ca(int i9) {
        if (i9 == 103) {
            m17502Ua(this.f16083S.m18399h());
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ga */
    public AiPlatform mo17411ga() {
        return AiPlatform.coze;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: la */
    public void mo17419la(String str) {
        this.f16029E.m17462f();
        List<AiAnalysisFile> chooseFileList = this.f16056u.getChooseFileList();
        MultiPlatformAgent multiPlatformAgentM18399h = this.f16083S.m18399h();
        RequestExtra requestExtra = new RequestExtra();
        requestExtra.mo19909d(RequestExtra.f15426d, this.f16028D.getCozeCourse());
        if (multiPlatformAgentM18399h.getRequestConfig() != null) {
            requestExtra.mo19909d(RequestExtra.f15428f, multiPlatformAgentM18399h.getRequestConfig().d());
        }
        AbstractC2683a.m2220a((AiCozeConfig) multiPlatformAgentM18399h.getNativeAgnet(AiCozeConfig.class)).m2227g(str, chooseFileList, requestExtra, this.f16028D.getPlatform());
        m17504Wa(str, chooseFileList);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ma */
    public void mo17421ma(String str) {
        this.f16029E.m17462f();
        MultiPlatformAgent multiPlatformAgentM18399h = this.f16083S.m18399h();
        RequestExtra requestExtra = new RequestExtra();
        requestExtra.mo19909d(RequestExtra.f15426d, this.f16028D.getCozeCourse());
        if (multiPlatformAgentM18399h.getRequestConfig() != null) {
            requestExtra.mo19909d(RequestExtra.f15428f, multiPlatformAgentM18399h.getRequestConfig().d());
        }
        AbstractC2683a.m2220a((AiCozeConfig) multiPlatformAgentM18399h.getNativeAgnet(AiCozeConfig.class)).m2229i(str, requestExtra, this.f16028D.getPlatform());
        m17504Wa(str, null);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ra */
    public void mo17430ra() {
        this.f16047l.setNewConVisible(true);
        this.f16047l.setVisibility(this.f16028D.isUseToolbar() ? 0 : 8);
        this.f16026B.setVisibility(0);
        this.f16053r.setEnableVisible(false);
        this.f16055t.setDefHint(getString(C5421R.string.cxai_type_or_voice_input));
        this.f16055t.setToolSwitchEnable(false);
        this.f16055t.setCameraEnable(false);
        this.f16055t.m17874z();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: wa */
    public void mo17436wa(AiPrologue.State state) {
        if (this.f16083S.m18399h() == null) {
            return;
        }
        if (this.f16028D.getPrologueMode() == 1) {
            state = AiPrologue.State.force_show;
        }
        if (state == AiPrologue.State.show || state == AiPrologue.State.force_show) {
            new C7915b(C5178f.m15852g().m15859j(this.f16083S.m18401j())).m18150k(state);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment, p385w7.InterfaceC7696f
    /* renamed from: D7 */
    public void mo17375D7() {
        super.mo17375D7();
        this.f16084T = new C6081g(((AiCozeConfig) this.f16083S.m18399h().getNativeAgnet(AiCozeConfig.class)).getAppId());
    }

    @Override // p279m7.InterfaceC6246f
    /* renamed from: I5 */
    public void mo17490I5(AbstractC7384m abstractC7384m, AiRelationQuestion aiRelationQuestion) {
        mo17421ma(aiRelationQuestion.getTitle());
    }

    /* renamed from: La */
    public final void m17493La() {
        m17376D9();
        MultiPlatformChatFragment multiPlatformChatFragment = (MultiPlatformChatFragment) m17287i9(getParentFragment(), MultiPlatformChatFragment.class);
        if (multiPlatformChatFragment != null) {
            multiPlatformChatFragment.m17546J9();
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment, p279m7.InterfaceC6246f
    /* renamed from: N6 */
    public void mo17387N6(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view, AbstractC7384m abstractC7384m) {
        boolean z9;
        super.mo17387N6(viewOnClickListenerC5549d, view, abstractC7384m);
        if (view == viewOnClickListenerC5549d.m18181f()) {
            m17506Ya(abstractC7384m);
            m17501Ta(abstractC7384m, false);
            viewOnClickListenerC5549d.m18180e();
        } else if (view == viewOnClickListenerC5549d.m18182g()) {
            if (abstractC7384m.m24698i() != null && abstractC7384m.m24698i().getPraiseCount() > 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            m17501Ta(abstractC7384m, !z9);
            Toast.makeText(requireContext(), "已提交", 0).show();
            viewOnClickListenerC5549d.m18180e();
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: N9 */
    public void mo17388N9() {
        super.mo17388N9();
        this.f16047l.setCallback(new CozeToolBar.InterfaceC5583a() { // from class: l7.w
            @Override // com.chaoxing.aivoiceui.p176ui.coze.view.CozeToolBar.InterfaceC5583a
            /* renamed from: a */
            public final void mo18417a(View view) {
                this.f19082a.m17494Ma(view);
            }
        });
    }

    /* renamed from: Oa */
    public final void m17496Oa(MultiPlatformAgent multiPlatformAgent) {
        a requestConfig = multiPlatformAgent.getRequestConfig();
        String strB = requestConfig.b();
        if (requestConfig.e()) {
            RequestExtra requestExtra = new RequestExtra();
            requestExtra.mo19909d(RequestExtra.f15426d, this.f16028D.getCozeCourse());
            requestExtra.mo19909d(RequestExtra.f15427e, requestConfig.c());
            requestExtra.mo19909d(RequestExtra.f15428f, requestConfig.d());
            AbstractC2683a.m2220a((AiCozeConfig) multiPlatformAgent.getNativeAgnet(AiCozeConfig.class)).m2229i(strB, requestExtra, this.f16028D.getPlatform());
            return;
        }
        this.f16055t.setInputText(strB);
    }

    /* renamed from: Ra */
    public final void m17499Ra(CozeDataModel<Void> cozeDataModel) {
        m17382I9();
        if (cozeDataModel.getResult() != 1) {
            this.f16042g.m18855d(C5804a.m19555a(103), 103);
            return;
        }
        AiCozeConfig aiCozeConfig = (AiCozeConfig) this.f16083S.m18399h().getNativeAgnet(AiCozeConfig.class);
        if (aiCozeConfig != null && aiCozeConfig.isUseOwnIcon()) {
            this.f16051p.m17633A(aiCozeConfig.getRobotIcon(), false);
        }
        m17491Ia(false);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: S9 */
    public void mo17394S9() {
        super.mo17394S9();
        this.f16082R.m18389b().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f19086a.m17499Ra((CozeDataModel) obj);
            }
        });
        this.f16083S.m18398g().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f19089a.m17498Qa(((Integer) obj).intValue());
            }
        });
    }

    /* renamed from: Sa */
    public final void m17500Sa(MultiPlatformAgent multiPlatformAgent) {
        List listA = multiPlatformAgent.getRequestConfig().a();
        if (listA != null && !listA.isEmpty()) {
            m17497Pa(multiPlatformAgent);
        } else if (!TextUtils.isEmpty(multiPlatformAgent.getRequestConfig().b())) {
            m17496Oa(multiPlatformAgent);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ba */
    public void mo17405ba(C6099a c6099a) {
        boolean z9;
        List<AbstractC7384m> listM20451a = c6099a.m20451a();
        if (this.f16049n.m18343o() && c6099a.m20453c() && !listM20451a.isEmpty()) {
            this.f16049n.m18349u(300L);
        }
        AiChatRecyclerView aiChatRecyclerView = this.f16049n;
        if (!c6099a.m20453c() && !c6099a.m20452b()) {
            z9 = true;
        } else {
            z9 = false;
        }
        aiChatRecyclerView.setRefreshEnabled(z9);
        super.mo17405ba(c6099a);
        final MultiPlatformAgent multiPlatformAgentM18399h = this.f16083S.m18399h();
        if (!c6099a.m20453c() && multiPlatformAgentM18399h.getRequestConfig() != null) {
            m17288j9().postDelayed(new Runnable() { // from class: l7.u
                @Override // java.lang.Runnable
                public final void run() {
                    this.f19075a.m17500Sa(multiPlatformAgentM18399h);
                }
            }, 200L);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment, p324q7.C6698c.b
    /* renamed from: h0 */
    public void mo17412h0(boolean z9) {
        boolean z10;
        super.mo17412h0(z9);
        if (!z9) {
            if (this.f16083S.m18397f().getValue() == Boolean.TRUE) {
                z10 = true;
            } else {
                z10 = false;
            }
            m17294p9(!z10);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ja */
    public void mo17416ja() {
        super.mo17416ja();
        C5467c.m17329a().mo1978g();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f16082R = (CozeViewModel) new ViewModelProvider(this).get(CozeViewModel.class);
        this.f16083S = (MultiPlatformViewModel) new ViewModelProvider(requireParentFragment()).get(MultiPlatformViewModel.class);
    }

    @Override // p279m7.InterfaceC6246f
    /* renamed from: t2 */
    public void mo17507t2(final AbstractC7384m abstractC7384m, final String str) {
        C7202o.m24132o(requireContext(), abstractC7384m.m24700j()).observe(this, new Observer() { // from class: l7.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CozeChatFragment.m17485Ea(this.f19078a, abstractC7384m, str, (Boolean) obj);
            }
        });
    }
}
