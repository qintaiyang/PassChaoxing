package com.chaoxing.aivoiceui.p209ui.chat;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.aicommon.utils.C5664i;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aicore.data.AiRelationQuestion;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.setting.AgentSetting;
import com.chaoxing.aicore.platform.robot.C5856e;
import com.chaoxing.aicore.platform.robot.model.RobotDataModel;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiChatParams;
import com.chaoxing.aivoiceui.p209ui.C5992b;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import com.chaoxing.aivoiceui.p209ui.chat.RobotChatFragment;
import com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue;
import com.chaoxing.aivoiceui.p209ui.chat.selection.ViewOnClickListenerC6075d;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiChatRecyclerView;
import com.chaoxing.aivoiceui.p209ui.coze.MultiPlatformViewModel;
import com.chaoxing.aivoiceui.p209ui.coze.view.CozeToolBar;
import com.chaoxing.aivoiceui.p209ui.dislike.DislikeParam;
import java.util.List;
import p007a6.C0100a;
import p062c8.AbstractC3149a;
import p1074x5.C41308a;
import p1074x5.C41309b;
import p1148z7.C41888d;
import p707k5.C35263a;
import p911r6.AbstractC39461b;
import p942s5.C40006p;
import p942s5.C40010t;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RobotChatFragment extends AiBaseChatFragment {

    /* renamed from: R */
    public MultiPlatformViewModel f17830R;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Na */
    public void m20821Na(int i11) {
        if (i11 == 1) {
            m20827Ga();
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: E9 */
    public AbstractC39461b mo20636E9() {
        return null;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: Z9 */
    public void mo20662Z9() {
        m20816Ha(true);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: na */
    public boolean mo20681na(String str) {
        return false;
    }

    /* renamed from: Ha */
    private void m20816Ha(boolean z11) {
        MultiPlatformAgent multiPlatformAgentM21648h = this.f17830R.m21648h();
        if (multiPlatformAgentM21648h == null || multiPlatformAgentM21648h.getNativeAgent() == null) {
            return;
        }
        AiRobotConfig aiRobotConfig = (AiRobotConfig) multiPlatformAgentM21648h.getNativeAgnet(AiRobotConfig.class);
        boolean z12 = false;
        boolean z13 = (z11 || TextUtils.isEmpty(this.f17755D.getLocateMsgId())) ? false : true;
        long jM20731p = this.f17756E.m20731p();
        C40006p c40006p = new C40006p(AiAccountManager.m18917c().m18919d().getUid());
        c40006p.f145893b = aiRobotConfig.getRobotId();
        c40006p.f145894c = !z11 ? C5856e.m19619e().m19624g(aiRobotConfig) : null;
        c40006p.f145897f = this.f17755D.getPlatform().name();
        c40006p.f145898g = 20;
        if (!z11 && !new C41888d(aiRobotConfig).m21399i()) {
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

    /* renamed from: Ia */
    public static RobotChatFragment m20817Ia(AiChatParams aiChatParams) {
        RobotChatFragment robotChatFragment = new RobotChatFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("chat_params", aiChatParams);
        robotChatFragment.setArguments(bundle);
        return robotChatFragment;
    }

    /* renamed from: La */
    private void m20819La() {
        String strM21650j = this.f17830R.m21650j();
        AgentSetting agentSettingM167123b = C41308a.m167123b(strM21650j, this.f17755D.getPlatform());
        agentSettingM167123b.setEnableReadMsg(!agentSettingM167123b.isEnableReadMsg());
        this.f17774l.setEnableReadMsg(agentSettingM167123b.isEnableReadMsg());
        C41308a.m167125d(strM21650j, agentSettingM167123b, this.f17755D.getPlatform());
        if (agentSettingM167123b.isEnableReadMsg()) {
            return;
        }
        this.f17756E.m20711D();
    }

    /* renamed from: Pa */
    private void m20823Pa(MultiPlatformAgent multiPlatformAgent) {
        if (multiPlatformAgent == null || multiPlatformAgent.getNativeAgent() == null) {
            return;
        }
        this.f17769g.setVisibility(8);
        m20692ta();
        CozeCourse cozeCourse = this.f17755D.getCozeCourse();
        C5856e.m19619e().m19626j((AiRobotConfig) multiPlatformAgent.getNativeAgnet(AiRobotConfig.class), cozeCourse).observe(this, new Observer() { // from class: l7.q0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotChatFragment.m20814Ea(this.f137942a, (Boolean) obj);
            }
        });
    }

    /* renamed from: Qa */
    private void m20824Qa() {
        this.f17776n.m21595r(true, false);
        this.f17756E.m20720e(true);
        this.f17778p.m20894n();
        this.f17776n.setRefreshEnabled(true);
    }

    /* renamed from: Ra */
    private void m20825Ra(MultiPlatformAgent multiPlatformAgent) {
        if (multiPlatformAgent == null || multiPlatformAgent.getNativeAgent() == null) {
            return;
        }
        AiRobotConfig aiRobotConfig = (AiRobotConfig) multiPlatformAgent.getNativeAgnet(AiRobotConfig.class);
        this.f17774l.setTitle(aiRobotConfig.getRobotName());
        this.f17774l.setEnableReadMsg(C41308a.m167123b(aiRobotConfig.getRobotId(), this.f17755D.getPlatform()).isEnableReadMsg());
        this.f17774l.setMenuVisible(this.f17755D.isShowCozeMenu());
        this.f17778p.m20906z(C5947R.drawable.cxai_ic_chat_robot_avatar, false);
        this.f17778p.m20892A(aiRobotConfig.getRobotIcon(), false);
        if (TextUtils.isEmpty(aiRobotConfig.getRobotName())) {
            return;
        }
        C40010t.m162672m(aiRobotConfig, this.f17755D.getCozeCourse());
    }

    /* renamed from: Sa */
    private void m20826Sa(AbstractC40454m abstractC40454m) {
        DislikeParam dislikeParam = new DislikeParam();
        dislikeParam.robotId = abstractC40454m.m164493r();
        dislikeParam.messageId = abstractC40454m.m164440B();
        dislikeParam.conversationId = abstractC40454m.m164439A();
        dislikeParam.content = abstractC40454m.mo19406u0();
        C5992b.m20581c(this, dislikeParam);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: F9 */
    public String mo20637F9() {
        return this.f17830R.m21650j();
    }

    /* renamed from: Ga */
    public final void m20827Ga() {
        MultiPlatformAgent multiPlatformAgentM21648h = this.f17830R.m21648h();
        if (multiPlatformAgentM21648h == null || multiPlatformAgentM21648h.getNativeAgent() == null) {
            return;
        }
        C5856e.m19618d((AiRobotConfig) multiPlatformAgentM21648h.getNativeAgnet(AiRobotConfig.class), this.f17755D.getCozeCourse()).observe(this, new Observer() { // from class: l7.n0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotChatFragment.m20815Fa(this.f137933a, (RobotDataModel) obj);
            }
        });
    }

    /* renamed from: Ka */
    public void m20828Ka(View view) {
        CozeToolBar cozeToolBar = this.f17774l;
        if (view == cozeToolBar.f18558b) {
            m20818Ja();
        } else if (view == cozeToolBar.f18560d) {
            m20819La();
        } else if (view == cozeToolBar.f18561e) {
            m20827Ga();
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: M9 */
    public void mo20645M9() {
        MultiPlatformAgent multiPlatformAgentM21648h = this.f17830R.m21648h();
        m20825Ra(multiPlatformAgentM21648h);
        m20823Pa(multiPlatformAgentM21648h);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: P9 */
    public boolean mo20649P9() {
        return this.f17755D.isUseGlobalSetting() ? C41309b.m167131f() : C41308a.m167123b(this.f17830R.m21650j(), this.f17755D.getPlatform()).isEnableReadMsg();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ga */
    public AiPlatform mo20670ga() {
        return AiPlatform.robot;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ma */
    public void mo20680ma(String str) {
        MultiPlatformAgent multiPlatformAgentM21648h = this.f17830R.m21648h();
        RequestExtra requestExtra = new RequestExtra();
        requestExtra.mo134988d(RequestExtra.f17153d, this.f17755D.getCozeCourse());
        AbstractC3149a.m5296f((AiRobotConfig) multiPlatformAgentM21648h.getNativeAgnet(AiRobotConfig.class)).m5303i(str, requestExtra, this.f17755D.getPlatform());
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
        MultiPlatformAgent multiPlatformAgentM21648h = this.f17830R.m21648h();
        if (multiPlatformAgentM21648h == null) {
            return;
        }
        if (this.f17755D.getPrologueMode() == 1) {
            state = AiPrologue.State.force_show;
        }
        if (state == AiPrologue.State.show || state == AiPrologue.State.force_show) {
            new C41888d((AiRobotConfig) multiPlatformAgentM21648h.getNativeAgnet(AiRobotConfig.class)).m21400k(state);
        }
    }

    /* renamed from: Ea */
    public static /* synthetic */ void m20814Ea(RobotChatFragment robotChatFragment, Boolean bool) {
        robotChatFragment.m20641I9();
        robotChatFragment.m20816Ha(false);
    }

    /* renamed from: Fa */
    public static /* synthetic */ void m20815Fa(RobotChatFragment robotChatFragment, RobotDataModel robotDataModel) {
        String msg;
        robotChatFragment.getClass();
        if (robotDataModel.getStatusCode() != 1) {
            if (TextUtils.isEmpty(robotDataModel.getMsg())) {
                msg = "新建会话失败~";
            } else {
                msg = robotDataModel.getMsg();
            }
            C5664i.m18857k(robotChatFragment.requireContext(), msg).m18874s();
            return;
        }
        robotChatFragment.m20824Qa();
        robotChatFragment.mo20695wa(AiPrologue.State.force_show);
    }

    /* renamed from: Ja */
    private void m20818Ja() {
        m20635D9();
        MultiPlatformChatFragment multiPlatformChatFragment = (MultiPlatformChatFragment) m20546i9(getParentFragment(), MultiPlatformChatFragment.class);
        if (multiPlatformChatFragment != null) {
            multiPlatformChatFragment.m20805J9();
        }
    }

    /* renamed from: Ma */
    private void m20820Ma(MultiPlatformAgent multiPlatformAgent) {
        C0100a requestConfig = multiPlatformAgent.getRequestConfig();
        String strM441b = requestConfig.m441b();
        if (requestConfig.m444e()) {
            mo20680ma(strM441b);
        } else {
            this.f17782t.setInputText(strM441b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Oa */
    public void m20822Oa(MultiPlatformAgent multiPlatformAgent) {
        if (!TextUtils.isEmpty(multiPlatformAgent.getRequestConfig().m441b())) {
            m20820Ma(multiPlatformAgent);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment, p762m7.InterfaceC37685f
    /* renamed from: N6 */
    public void mo20646N6(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view, AbstractC40454m abstractC40454m) {
        if (view == viewOnClickListenerC6075d.m21430f()) {
            m20826Sa(abstractC40454m);
            viewOnClickListenerC6075d.m21429e();
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: N9 */
    public void mo20647N9() {
        super.mo20647N9();
        this.f17774l.setCallback(new CozeToolBar.InterfaceC6109a() { // from class: l7.p0
            @Override // com.chaoxing.aivoiceui.p209ui.coze.view.CozeToolBar.InterfaceC6109a
            /* renamed from: a */
            public final void mo21666a(View view) {
                this.f137939a.m20828Ka(view);
            }
        });
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: S9 */
    public void mo20653S9() {
        super.mo20653S9();
        this.f17830R.m21647g().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.o0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f137935a.m20821Na(((Integer) obj).intValue());
            }
        });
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
        final MultiPlatformAgent multiPlatformAgentM21648h = this.f17830R.m21648h();
        if (!c35263a.m140340c() && multiPlatformAgentM21648h != null && multiPlatformAgentM21648h.getRequestConfig() != null) {
            m20547j9().postDelayed(new Runnable() { // from class: l7.r0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f137944a.m20822Oa(multiPlatformAgentM21648h);
                }
            }, 400L);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment, p876q7.C39229c.b
    /* renamed from: h0 */
    public void mo20671h0(boolean z11) {
        boolean z12;
        super.mo20671h0(z11);
        if (!z11) {
            if (this.f17830R.m21646f().getValue() == Boolean.TRUE) {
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
        this.f17830R = (MultiPlatformViewModel) new ViewModelProvider(requireParentFragment()).get(MultiPlatformViewModel.class);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: U9 */
    public void mo20655U9(List<AiAnalysisFile> list) {
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ca */
    public void mo20665ca(int i11) {
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: la */
    public void mo20678la(String str) {
    }

    @Override // p762m7.InterfaceC37685f
    /* renamed from: I5 */
    public void mo20749I5(AbstractC40454m abstractC40454m, AiRelationQuestion aiRelationQuestion) {
    }

    @Override // p762m7.InterfaceC37685f
    /* renamed from: t2 */
    public void mo20766t2(AbstractC40454m abstractC40454m, String str) {
    }
}
