package com.chaoxing.aivoiceui.p209ui.chat;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.aicommon.utils.C5664i;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.config.preset.AiCoze;
import com.chaoxing.aicore.coze.C5704f;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.coze.bean.CozeDataModel;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aicore.data.AiRelationQuestion;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.setting.AgentSetting;
import com.chaoxing.aicore.platform.star.multimodal.AiChannelVisible;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiChatParams;
import com.chaoxing.aivoiceui.p209ui.C5992b;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import com.chaoxing.aivoiceui.p209ui.chat.CozeChatFragment;
import com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue;
import com.chaoxing.aivoiceui.p209ui.chat.selection.ViewOnClickListenerC6075d;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiChatRecyclerView;
import com.chaoxing.aivoiceui.p209ui.coze.CozeViewModel;
import com.chaoxing.aivoiceui.p209ui.coze.MultiPlatformViewModel;
import com.chaoxing.aivoiceui.p209ui.coze.view.CozeToolBar;
import com.chaoxing.aivoiceui.p209ui.dislike.DislikeParam;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p007a6.C0100a;
import p062c8.AbstractC3149a;
import p1074x5.C41308a;
import p1074x5.C41309b;
import p1148z7.C41886b;
import p1149z8.C41901h;
import p539e8.C32738a;
import p674j5.C35054f;
import p674j5.C35055g;
import p707k5.C35263a;
import p911r6.AbstractC39461b;
import p942s5.C40005o;
import p942s5.C40006p;
import p942s5.C40010t;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeChatFragment extends AiBaseChatFragment {

    /* renamed from: R */
    public CozeViewModel f17809R;

    /* renamed from: S */
    public MultiPlatformViewModel f17810S;

    /* renamed from: T */
    public C35055g f17811T;

    /* renamed from: Qa */
    public final void m20757Qa(int i11) {
        if (i11 == 1) {
            m20748Ha();
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: Z9 */
    public void mo20662Z9() {
        m20750Ia(true);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: na */
    public boolean mo20681na(String str) {
        return false;
    }

    /* renamed from: Ea */
    public static /* synthetic */ void m20744Ea(CozeChatFragment cozeChatFragment, AbstractC40454m abstractC40454m, String str, Boolean bool) {
        cozeChatFragment.f17756E.m20722g(abstractC40454m);
        cozeChatFragment.mo20680ma(str);
    }

    /* renamed from: Ga */
    public static /* synthetic */ void m20746Ga(CozeChatFragment cozeChatFragment, CozeDataModel cozeDataModel) {
        cozeChatFragment.f17774l.f18561e.setEnabled(true);
        cozeChatFragment.f17810S.m21642b(0);
        if (cozeDataModel.getResult() != 1) {
            C5664i.m18856j(cozeChatFragment.getContext(), C5947R.string.cxai_create_agent_conversation_failed).m18874s();
        } else {
            cozeChatFragment.m20762Va();
            cozeChatFragment.mo20695wa(AiPrologue.State.force_show);
        }
    }

    /* renamed from: Ka */
    public static CozeChatFragment m20747Ka(AiChatParams aiChatParams) {
        CozeChatFragment cozeChatFragment = new CozeChatFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("chat_params", aiChatParams);
        cozeChatFragment.setArguments(bundle);
        return cozeChatFragment;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: E9 */
    public AbstractC39461b mo20636E9() {
        return new C35054f();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: F9 */
    public String mo20637F9() {
        return this.f17810S.m21650j();
    }

    /* renamed from: Ha */
    public final void m20748Ha() {
        MultiPlatformAgent multiPlatformAgentM21648h = this.f17810S.m21648h();
        if (multiPlatformAgentM21648h == null || multiPlatformAgentM21648h.getNativeAgent() == null) {
            return;
        }
        this.f17774l.f18561e.setEnabled(false);
        C5993c.m20588a().mo4015g();
        CozeCourse cozeCourse = this.f17755D.getCozeCourse();
        AiCozeConfig aiCozeConfig = (AiCozeConfig) multiPlatformAgentM21648h.getNativeAgnet(AiCozeConfig.class);
        C5704f.m19111f(aiCozeConfig.getAppId(), aiCozeConfig.getRobotId(), cozeCourse).observe(getViewLifecycleOwner(), new Observer() { // from class: l7.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CozeChatFragment.m20746Ga(this.f137968a, (CozeDataModel) obj);
            }
        });
    }

    /* renamed from: Ia */
    public final void m20750Ia(boolean z11) {
        String strM21650j = this.f17810S.m21650j();
        AiCozeConfig aiCozeConfigM19119j = C5704f.m19112g().m19119j(strM21650j);
        long jM20731p = this.f17756E.m20731p();
        boolean z12 = false;
        boolean z13 = (z11 || TextUtils.isEmpty(this.f17755D.getLocateMsgId())) ? false : true;
        C40006p c40006p = new C40006p(AiAccountManager.m18917c().m18919d().getUid());
        c40006p.f145893b = strM21650j;
        c40006p.f145894c = !z11 ? C5704f.m19112g().m19117h(strM21650j) : null;
        c40006p.f145897f = this.f17755D.getPlatform().name();
        c40006p.f145898g = 20;
        if (!z11 && !new C41886b(aiCozeConfigM19119j).m21399i()) {
            z12 = true;
        }
        c40006p.f145899h = z12;
        c40006p.f145895d = z13 ? this.f17755D.getLocateMsgTime() : System.currentTimeMillis();
        if (jM20731p <= 0) {
            jM20731p = System.currentTimeMillis();
        }
        c40006p.f145896e = jM20731p;
        c40006p.f145900i = z13;
        this.f17756E.m20735t(c40006p, z11);
    }

    /* renamed from: Ja */
    public final void m20751Ja(AiCozeConfig aiCozeConfig) {
        this.f17774l.setTopTagVisible(!Objects.equals(AiCoze.course_video.getRobotId(), aiCozeConfig.getRobotId()));
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: M9 */
    public void mo20645M9() {
        MultiPlatformAgent multiPlatformAgentM21648h = this.f17810S.m21648h();
        m20764Xa(multiPlatformAgentM21648h);
        m20761Ua(multiPlatformAgentM21648h);
    }

    /* renamed from: Ma */
    public void m20753Ma(View view) {
        CozeToolBar cozeToolBar = this.f17774l;
        if (view == cozeToolBar.f18558b) {
            m20752La();
        } else if (view == cozeToolBar.f18560d) {
            m20754Na();
        } else if (view == cozeToolBar.f18561e) {
            m20748Ha();
        }
    }

    /* renamed from: Na */
    public final void m20754Na() {
        String strM21650j = this.f17810S.m21650j();
        AgentSetting agentSettingM167123b = C41308a.m167123b(strM21650j, this.f17755D.getPlatform());
        agentSettingM167123b.setEnableReadMsg(!agentSettingM167123b.isEnableReadMsg());
        this.f17774l.setEnableReadMsg(agentSettingM167123b.isEnableReadMsg());
        C41308a.m167125d(strM21650j, agentSettingM167123b, this.f17755D.getPlatform());
        if (agentSettingM167123b.isEnableReadMsg()) {
            return;
        }
        this.f17756E.m20711D();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: P9 */
    public boolean mo20649P9() {
        return this.f17755D.isUseGlobalSetting() ? C41309b.m167131f() : C41308a.m167123b(this.f17810S.m21650j(), this.f17755D.getPlatform()).isEnableReadMsg();
    }

    /* renamed from: Pa */
    public final void m20756Pa(MultiPlatformAgent multiPlatformAgent) {
        AiCozeConfig aiCozeConfig = (AiCozeConfig) multiPlatformAgent.getNativeAgnet(AiCozeConfig.class);
        C0100a requestConfig = multiPlatformAgent.getRequestConfig();
        String strM441b = requestConfig.m441b();
        List<AiAnalysisFile> listM440a = requestConfig.m440a();
        if (!requestConfig.m444e()) {
            this.f17811T = new C35055g(aiCozeConfig.getAppId());
            this.f17783u.m21305s(this.f17783u.m21293g(listM440a, this.f17755D.getPlatform()), this.f17811T);
            this.f17782t.setInputText(strM441b);
            return;
        }
        RequestExtra requestExtra = new RequestExtra();
        requestExtra.mo134988d(RequestExtra.f17153d, this.f17755D.getCozeCourse());
        requestExtra.mo134988d(RequestExtra.f17154e, requestConfig.m442c());
        requestExtra.mo134988d(RequestExtra.f17155f, requestConfig.m443d());
        AbstractC3149a.m5294a(aiCozeConfig).m5301g(strM441b, listM440a, requestExtra, this.f17755D.getPlatform());
    }

    /* renamed from: Ta */
    public final void m20760Ta(AbstractC40454m abstractC40454m, boolean z11) {
        MultiPlatformAgent multiPlatformAgentM21648h = this.f17810S.m21648h();
        if (multiPlatformAgentM21648h == null || multiPlatformAgentM21648h.getNativeAgent() == null) {
            return;
        }
        this.f17809R.m21639c(abstractC40454m, (AiCozeConfig) multiPlatformAgentM21648h.getNativeAgnet(AiCozeConfig.class), this.f17755D.getCozeCourse(), z11);
        this.f17756E.m20712E(abstractC40454m, new MessageSetting());
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: U9 */
    public void mo20655U9(List<AiAnalysisFile> list) {
        this.f17781s.m21131c();
        m20677ka(AiChannelVisible.gone);
        m20635D9();
        this.f17783u.m21305s(this.f17783u.m21293g(list, this.f17755D.getPlatform()), this.f17811T);
        mo20688r8();
    }

    /* renamed from: Ua */
    public final void m20761Ua(MultiPlatformAgent multiPlatformAgent) {
        if (multiPlatformAgent == null || multiPlatformAgent.getNativeAgent() == null) {
            return;
        }
        this.f17769g.setVisibility(8);
        m20692ta();
        this.f17809R.m21640d(multiPlatformAgent, this.f17755D.getCozeCourse());
    }

    /* renamed from: Va */
    public final void m20762Va() {
        this.f17776n.m21595r(true, false);
        this.f17756E.m20720e(true);
        this.f17778p.m20894n();
        this.f17776n.setRefreshEnabled(true);
    }

    /* renamed from: Wa */
    public final void m20763Wa(String str, List<AiAnalysisFile> list) {
        MultiPlatformAgent multiPlatformAgentM21648h = this.f17810S.m21648h();
        if (multiPlatformAgentM21648h == null || multiPlatformAgentM21648h.getNativeAgent() == null) {
            return;
        }
        if (!Objects.equals(AiCoze.course_video.config().getRobotId(), ((AiCozeConfig) multiPlatformAgentM21648h.getNativeAgnet(AiCozeConfig.class)).getRobotId()) || this.f17755D.getCozeCourse() == null || this.f17755D.getCozeCourse().getReportParams() == null) {
            return;
        }
        HashMap<String, String> reportParams = this.f17755D.getCozeCourse().getReportParams();
        if (list != null && !list.isEmpty() && list.get(0).m18930d() != null) {
            reportParams.put("askObjectId", list.get(0).m18930d().getCx_cs_objectId());
        }
        C41901h.m169431a(str, this.f17755D.getCozeCourse().getReportParams());
    }

    /* renamed from: Xa */
    public final void m20764Xa(MultiPlatformAgent multiPlatformAgent) {
        if (multiPlatformAgent == null || multiPlatformAgent.getNativeAgent() == null) {
            return;
        }
        AiCozeConfig aiCozeConfig = (AiCozeConfig) multiPlatformAgent.getNativeAgnet(AiCozeConfig.class);
        this.f17782t.setToolSwitchEnable(aiCozeConfig.isUpload());
        this.f17782t.setCameraEnable(aiCozeConfig.isUpload());
        m20751Ja(aiCozeConfig);
        this.f17774l.setTitle(aiCozeConfig.getRobotName());
        this.f17774l.setEnableReadMsg(C41308a.m167123b(aiCozeConfig.getRobotId(), this.f17755D.getPlatform()).isEnableReadMsg());
        this.f17774l.setNewConVisible(true);
        this.f17774l.setMenuVisible(this.f17755D.isShowCozeMenu());
        this.f17778p.m20906z(C5947R.drawable.cxai_ic_chat_robot_avatar, false);
        this.f17778p.m20892A(aiCozeConfig.getRobotIcon(), false);
        if (TextUtils.isEmpty(aiCozeConfig.getRobotName())) {
            return;
        }
        C40010t.m162668i(aiCozeConfig, this.f17755D.getCozeCourse());
    }

    /* renamed from: Ya */
    public final void m20765Ya(AbstractC40454m abstractC40454m) {
        MultiPlatformAgent multiPlatformAgentM21648h = this.f17810S.m21648h();
        if (multiPlatformAgentM21648h == null || multiPlatformAgentM21648h.getNativeAgent() == null) {
            return;
        }
        AiCozeConfig aiCozeConfig = (AiCozeConfig) multiPlatformAgentM21648h.getNativeAgnet(AiCozeConfig.class);
        DislikeParam dislikeParam = new DislikeParam();
        dislikeParam.appId = aiCozeConfig.getAppId();
        dislikeParam.robotId = aiCozeConfig.getRobotId();
        dislikeParam.messageId = abstractC40454m.m164440B();
        dislikeParam.conversationId = abstractC40454m.m164439A();
        CozeCourse cozeCourse = this.f17755D.getCozeCourse();
        if (cozeCourse != null) {
            dislikeParam.courseId = cozeCourse.getCourseId();
            dislikeParam.clazzId = cozeCourse.getClazzId();
        }
        dislikeParam.agent = 1;
        dislikeParam.content = abstractC40454m.mo19406u0();
        C5992b.m20581c(this, dislikeParam);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ca */
    public void mo20665ca(int i11) {
        if (i11 == 103) {
            m20761Ua(this.f17810S.m21648h());
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ga */
    public AiPlatform mo20670ga() {
        return AiPlatform.coze;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: la */
    public void mo20678la(String str) {
        this.f17756E.m20721f();
        List<AiAnalysisFile> chooseFileList = this.f17783u.getChooseFileList();
        MultiPlatformAgent multiPlatformAgentM21648h = this.f17810S.m21648h();
        RequestExtra requestExtra = new RequestExtra();
        requestExtra.mo134988d(RequestExtra.f17153d, this.f17755D.getCozeCourse());
        if (multiPlatformAgentM21648h.getRequestConfig() != null) {
            requestExtra.mo134988d(RequestExtra.f17155f, multiPlatformAgentM21648h.getRequestConfig().m443d());
        }
        AbstractC3149a.m5294a((AiCozeConfig) multiPlatformAgentM21648h.getNativeAgnet(AiCozeConfig.class)).m5301g(str, chooseFileList, requestExtra, this.f17755D.getPlatform());
        m20763Wa(str, chooseFileList);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ma */
    public void mo20680ma(String str) {
        this.f17756E.m20721f();
        MultiPlatformAgent multiPlatformAgentM21648h = this.f17810S.m21648h();
        RequestExtra requestExtra = new RequestExtra();
        requestExtra.mo134988d(RequestExtra.f17153d, this.f17755D.getCozeCourse());
        if (multiPlatformAgentM21648h.getRequestConfig() != null) {
            requestExtra.mo134988d(RequestExtra.f17155f, multiPlatformAgentM21648h.getRequestConfig().m443d());
        }
        AbstractC3149a.m5294a((AiCozeConfig) multiPlatformAgentM21648h.getNativeAgnet(AiCozeConfig.class)).m5303i(str, requestExtra, this.f17755D.getPlatform());
        m20763Wa(str, null);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ra */
    public void mo20689ra() {
        this.f17774l.setNewConVisible(true);
        this.f17774l.setVisibility(this.f17755D.isUseToolbar() ? 0 : 8);
        this.f17753B.setVisibility(0);
        this.f17780r.setEnableVisible(false);
        this.f17782t.setDefHint(getString(C5947R.string.cxai_type_or_voice_input));
        this.f17782t.setToolSwitchEnable(false);
        this.f17782t.setCameraEnable(false);
        this.f17782t.m21125z();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: wa */
    public void mo20695wa(AiPrologue.State state) {
        if (this.f17810S.m21648h() == null) {
            return;
        }
        if (this.f17755D.getPrologueMode() == 1) {
            state = AiPrologue.State.force_show;
        }
        if (state == AiPrologue.State.show || state == AiPrologue.State.force_show) {
            new C41886b(C5704f.m19112g().m19119j(this.f17810S.m21650j())).m21400k(state);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment, p1041w7.InterfaceC41144f
    /* renamed from: D7 */
    public void mo20634D7() {
        super.mo20634D7();
        this.f17811T = new C35055g(((AiCozeConfig) this.f17810S.m21648h().getNativeAgnet(AiCozeConfig.class)).getAppId());
    }

    @Override // p762m7.InterfaceC37685f
    /* renamed from: I5 */
    public void mo20749I5(AbstractC40454m abstractC40454m, AiRelationQuestion aiRelationQuestion) {
        mo20680ma(aiRelationQuestion.getTitle());
    }

    /* renamed from: La */
    public final void m20752La() {
        m20635D9();
        MultiPlatformChatFragment multiPlatformChatFragment = (MultiPlatformChatFragment) m20546i9(getParentFragment(), MultiPlatformChatFragment.class);
        if (multiPlatformChatFragment != null) {
            multiPlatformChatFragment.m20805J9();
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment, p762m7.InterfaceC37685f
    /* renamed from: N6 */
    public void mo20646N6(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view, AbstractC40454m abstractC40454m) {
        boolean z11;
        super.mo20646N6(viewOnClickListenerC6075d, view, abstractC40454m);
        if (view == viewOnClickListenerC6075d.m21430f()) {
            m20765Ya(abstractC40454m);
            m20760Ta(abstractC40454m, false);
            viewOnClickListenerC6075d.m21429e();
        } else if (view == viewOnClickListenerC6075d.m21431g()) {
            if (abstractC40454m.m164476i() != null && abstractC40454m.m164476i().getPraiseCount() > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            m20760Ta(abstractC40454m, !z11);
            Toast.makeText(requireContext(), "已提交", 0).show();
            viewOnClickListenerC6075d.m21429e();
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: N9 */
    public void mo20647N9() {
        super.mo20647N9();
        this.f17774l.setCallback(new CozeToolBar.InterfaceC6109a() { // from class: l7.w
            @Override // com.chaoxing.aivoiceui.p209ui.coze.view.CozeToolBar.InterfaceC6109a
            /* renamed from: a */
            public final void mo21666a(View view) {
                this.f137960a.m20753Ma(view);
            }
        });
    }

    /* renamed from: Oa */
    public final void m20755Oa(MultiPlatformAgent multiPlatformAgent) {
        C0100a requestConfig = multiPlatformAgent.getRequestConfig();
        String strM441b = requestConfig.m441b();
        if (requestConfig.m444e()) {
            RequestExtra requestExtra = new RequestExtra();
            requestExtra.mo134988d(RequestExtra.f17153d, this.f17755D.getCozeCourse());
            requestExtra.mo134988d(RequestExtra.f17154e, requestConfig.m442c());
            requestExtra.mo134988d(RequestExtra.f17155f, requestConfig.m443d());
            AbstractC3149a.m5294a((AiCozeConfig) multiPlatformAgent.getNativeAgnet(AiCozeConfig.class)).m5303i(strM441b, requestExtra, this.f17755D.getPlatform());
            return;
        }
        this.f17782t.setInputText(strM441b);
    }

    /* renamed from: Ra */
    public final void m20758Ra(CozeDataModel<Void> cozeDataModel) {
        m20641I9();
        if (cozeDataModel.getResult() != 1) {
            this.f17769g.m22094d(C32738a.m133139a(103), 103);
            return;
        }
        AiCozeConfig aiCozeConfig = (AiCozeConfig) this.f17810S.m21648h().getNativeAgnet(AiCozeConfig.class);
        if (aiCozeConfig != null && aiCozeConfig.isUseOwnIcon()) {
            this.f17778p.m20892A(aiCozeConfig.getRobotIcon(), false);
        }
        m20750Ia(false);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: S9 */
    public void mo20653S9() {
        super.mo20653S9();
        this.f17809R.m21638b().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f137964a.m20758Ra((CozeDataModel) obj);
            }
        });
        this.f17810S.m21647g().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f137967a.m20757Qa(((Integer) obj).intValue());
            }
        });
    }

    /* renamed from: Sa */
    public final void m20759Sa(MultiPlatformAgent multiPlatformAgent) {
        List<AiAnalysisFile> listM440a = multiPlatformAgent.getRequestConfig().m440a();
        if (listM440a != null && !listM440a.isEmpty()) {
            m20756Pa(multiPlatformAgent);
        } else if (!TextUtils.isEmpty(multiPlatformAgent.getRequestConfig().m441b())) {
            m20755Oa(multiPlatformAgent);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ba */
    public void mo20664ba(C35263a c35263a) {
        boolean z11;
        List<AbstractC40454m> listM140338a = c35263a.m140338a();
        if (this.f17776n.m21592o() && c35263a.m140340c() && !listM140338a.isEmpty()) {
            this.f17776n.m21598u(300L);
        }
        AiChatRecyclerView aiChatRecyclerView = this.f17776n;
        if (!c35263a.m140340c() && !c35263a.m140339b()) {
            z11 = true;
        } else {
            z11 = false;
        }
        aiChatRecyclerView.setRefreshEnabled(z11);
        super.mo20664ba(c35263a);
        final MultiPlatformAgent multiPlatformAgentM21648h = this.f17810S.m21648h();
        if (!c35263a.m140340c() && multiPlatformAgentM21648h.getRequestConfig() != null) {
            m20547j9().postDelayed(new Runnable() { // from class: l7.u
                @Override // java.lang.Runnable
                public final void run() {
                    this.f137953a.m20759Sa(multiPlatformAgentM21648h);
                }
            }, 200L);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment, p876q7.C39229c.b
    /* renamed from: h0 */
    public void mo20671h0(boolean z11) {
        boolean z12;
        super.mo20671h0(z11);
        if (!z11) {
            if (this.f17810S.m21646f().getValue() == Boolean.TRUE) {
                z12 = true;
            } else {
                z12 = false;
            }
            m20553p9(!z12);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ja */
    public void mo20675ja() {
        super.mo20675ja();
        C5993c.m20588a().mo4015g();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f17809R = (CozeViewModel) new ViewModelProvider(this).get(CozeViewModel.class);
        this.f17810S = (MultiPlatformViewModel) new ViewModelProvider(requireParentFragment()).get(MultiPlatformViewModel.class);
    }

    @Override // p762m7.InterfaceC37685f
    /* renamed from: t2 */
    public void mo20766t2(final AbstractC40454m abstractC40454m, final String str) {
        C40005o.m162647o(requireContext(), abstractC40454m.m164478j()).observe(this, new Observer() { // from class: l7.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CozeChatFragment.m20744Ea(this.f137956a, abstractC40454m, str, (Boolean) obj);
            }
        });
    }
}
