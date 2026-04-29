package com.chaoxing.aivoiceui.p176ui.chat;

import a6.a;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.aicommon.utils.C5138i;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aicore.data.AiRelationQuestion;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.setting.AgentSetting;
import com.chaoxing.aicore.platform.robot.C5330e;
import com.chaoxing.aicore.platform.robot.model.RobotDataModel;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiChatParams;
import com.chaoxing.aivoiceui.p176ui.C5466b;
import com.chaoxing.aivoiceui.p176ui.C5467c;
import com.chaoxing.aivoiceui.p176ui.chat.RobotChatFragment;
import com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue;
import com.chaoxing.aivoiceui.p176ui.chat.selection.ViewOnClickListenerC5549d;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiChatRecyclerView;
import com.chaoxing.aivoiceui.p176ui.coze.MultiPlatformViewModel;
import com.chaoxing.aivoiceui.p176ui.coze.view.CozeToolBar;
import com.chaoxing.aivoiceui.p176ui.dislike.DislikeParam;
import java.util.List;
import p032c8.AbstractC2683a;
import p257k5.C6099a;
import p333r6.AbstractC6767b;
import p343s5.C7203p;
import p343s5.C7207t;
import p363u5.AbstractC7384m;
import p393x5.C7755a;
import p393x5.C7756b;
import p415z7.C7917d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RobotChatFragment extends AiBaseChatFragment {

    /* renamed from: R */
    public MultiPlatformViewModel f16103R;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Na */
    public void m17562Na(int i9) {
        if (i9 == 1) {
            m17568Ga();
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: E9 */
    public AbstractC6767b mo17377E9() {
        return null;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: Z9 */
    public void mo17403Z9() {
        m17557Ha(true);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: na */
    public boolean mo17422na(String str) {
        return false;
    }

    /* renamed from: Ha */
    private void m17557Ha(boolean z9) {
        MultiPlatformAgent multiPlatformAgentM18399h = this.f16103R.m18399h();
        if (multiPlatformAgentM18399h == null || multiPlatformAgentM18399h.getNativeAgent() == null) {
            return;
        }
        AiRobotConfig aiRobotConfig = (AiRobotConfig) multiPlatformAgentM18399h.getNativeAgnet(AiRobotConfig.class);
        boolean z10 = false;
        boolean z11 = (z9 || TextUtils.isEmpty(this.f16028D.getLocateMsgId())) ? false : true;
        long jM17472p = this.f16029E.m17472p();
        C7203p c7203p = new C7203p(AiAccountManager.m15657c().m15659d().getUid());
        c7203p.f22619b = aiRobotConfig.getRobotId();
        c7203p.f22620c = !z9 ? C5330e.m16359e().m16364g(aiRobotConfig) : null;
        c7203p.f22623f = this.f16028D.getPlatform().name();
        c7203p.f22624g = 20;
        if (!z9 && !new C7917d(aiRobotConfig).m18149i()) {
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

    /* renamed from: Ia */
    public static RobotChatFragment m17558Ia(AiChatParams aiChatParams) {
        RobotChatFragment robotChatFragment = new RobotChatFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("chat_params", aiChatParams);
        robotChatFragment.setArguments(bundle);
        return robotChatFragment;
    }

    /* renamed from: La */
    private void m17560La() {
        String strM18401j = this.f16103R.m18401j();
        AgentSetting agentSettingM25380b = C7755a.m25380b(strM18401j, this.f16028D.getPlatform());
        agentSettingM25380b.setEnableReadMsg(!agentSettingM25380b.isEnableReadMsg());
        this.f16047l.setEnableReadMsg(agentSettingM25380b.isEnableReadMsg());
        C7755a.m25382d(strM18401j, agentSettingM25380b, this.f16028D.getPlatform());
        if (agentSettingM25380b.isEnableReadMsg()) {
            return;
        }
        this.f16029E.m17452D();
    }

    /* renamed from: Pa */
    private void m17564Pa(MultiPlatformAgent multiPlatformAgent) {
        if (multiPlatformAgent == null || multiPlatformAgent.getNativeAgent() == null) {
            return;
        }
        this.f16042g.setVisibility(8);
        m17433ta();
        CozeCourse cozeCourse = this.f16028D.getCozeCourse();
        C5330e.m16359e().m16366j((AiRobotConfig) multiPlatformAgent.getNativeAgnet(AiRobotConfig.class), cozeCourse).observe(this, new Observer() { // from class: l7.q0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotChatFragment.m17555Ea(this.f19064a, (Boolean) obj);
            }
        });
    }

    /* renamed from: Qa */
    private void m17565Qa() {
        this.f16049n.m18346r(true, false);
        this.f16029E.m17461e(true);
        this.f16051p.m17635n();
        this.f16049n.setRefreshEnabled(true);
    }

    /* renamed from: Ra */
    private void m17566Ra(MultiPlatformAgent multiPlatformAgent) {
        if (multiPlatformAgent == null || multiPlatformAgent.getNativeAgent() == null) {
            return;
        }
        AiRobotConfig aiRobotConfig = (AiRobotConfig) multiPlatformAgent.getNativeAgnet(AiRobotConfig.class);
        this.f16047l.setTitle(aiRobotConfig.getRobotName());
        this.f16047l.setEnableReadMsg(C7755a.m25380b(aiRobotConfig.getRobotId(), this.f16028D.getPlatform()).isEnableReadMsg());
        this.f16047l.setMenuVisible(this.f16028D.isShowCozeMenu());
        this.f16051p.m17647z(C5421R.drawable.cxai_ic_chat_robot_avatar, false);
        this.f16051p.m17633A(aiRobotConfig.getRobotIcon(), false);
        if (TextUtils.isEmpty(aiRobotConfig.getRobotName())) {
            return;
        }
        C7207t.m24157m(aiRobotConfig, this.f16028D.getCozeCourse());
    }

    /* renamed from: Sa */
    private void m17567Sa(AbstractC7384m abstractC7384m) {
        DislikeParam dislikeParam = new DislikeParam();
        dislikeParam.robotId = abstractC7384m.m24715r();
        dislikeParam.messageId = abstractC7384m.m24662B();
        dislikeParam.conversationId = abstractC7384m.m24661A();
        dislikeParam.content = abstractC7384m.mo16146u0();
        C5466b.m17322c(this, dislikeParam);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: F9 */
    public String mo17378F9() {
        return this.f16103R.m18401j();
    }

    /* renamed from: Ga */
    public final void m17568Ga() {
        MultiPlatformAgent multiPlatformAgentM18399h = this.f16103R.m18399h();
        if (multiPlatformAgentM18399h == null || multiPlatformAgentM18399h.getNativeAgent() == null) {
            return;
        }
        C5330e.m16358d((AiRobotConfig) multiPlatformAgentM18399h.getNativeAgnet(AiRobotConfig.class), this.f16028D.getCozeCourse()).observe(this, new Observer() { // from class: l7.n0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotChatFragment.m17556Fa(this.f19055a, (RobotDataModel) obj);
            }
        });
    }

    /* renamed from: Ka */
    public void m17569Ka(View view) {
        CozeToolBar cozeToolBar = this.f16047l;
        if (view == cozeToolBar.f16831b) {
            m17559Ja();
        } else if (view == cozeToolBar.f16833d) {
            m17560La();
        } else if (view == cozeToolBar.f16834e) {
            m17568Ga();
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: M9 */
    public void mo17386M9() {
        MultiPlatformAgent multiPlatformAgentM18399h = this.f16103R.m18399h();
        m17566Ra(multiPlatformAgentM18399h);
        m17564Pa(multiPlatformAgentM18399h);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: P9 */
    public boolean mo17390P9() {
        return this.f16028D.isUseGlobalSetting() ? C7756b.m25388f() : C7755a.m25380b(this.f16103R.m18401j(), this.f16028D.getPlatform()).isEnableReadMsg();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ga */
    public AiPlatform mo17411ga() {
        return AiPlatform.robot;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ma */
    public void mo17421ma(String str) {
        MultiPlatformAgent multiPlatformAgentM18399h = this.f16103R.m18399h();
        RequestExtra requestExtra = new RequestExtra();
        requestExtra.mo19909d(RequestExtra.f15426d, this.f16028D.getCozeCourse());
        AbstractC2683a.m2222f((AiRobotConfig) multiPlatformAgentM18399h.getNativeAgnet(AiRobotConfig.class)).m2229i(str, requestExtra, this.f16028D.getPlatform());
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
        MultiPlatformAgent multiPlatformAgentM18399h = this.f16103R.m18399h();
        if (multiPlatformAgentM18399h == null) {
            return;
        }
        if (this.f16028D.getPrologueMode() == 1) {
            state = AiPrologue.State.force_show;
        }
        if (state == AiPrologue.State.show || state == AiPrologue.State.force_show) {
            new C7917d((AiRobotConfig) multiPlatformAgentM18399h.getNativeAgnet(AiRobotConfig.class)).m18150k(state);
        }
    }

    /* renamed from: Ea */
    public static /* synthetic */ void m17555Ea(RobotChatFragment robotChatFragment, Boolean bool) {
        robotChatFragment.m17382I9();
        robotChatFragment.m17557Ha(false);
    }

    /* renamed from: Fa */
    public static /* synthetic */ void m17556Fa(RobotChatFragment robotChatFragment, RobotDataModel robotDataModel) {
        String msg;
        robotChatFragment.getClass();
        if (robotDataModel.getStatusCode() != 1) {
            if (TextUtils.isEmpty(robotDataModel.getMsg())) {
                msg = "新建会话失败~";
            } else {
                msg = robotDataModel.getMsg();
            }
            C5138i.m15597k(robotChatFragment.requireContext(), msg).m15614s();
            return;
        }
        robotChatFragment.m17565Qa();
        robotChatFragment.mo17436wa(AiPrologue.State.force_show);
    }

    /* renamed from: Ja */
    private void m17559Ja() {
        m17376D9();
        MultiPlatformChatFragment multiPlatformChatFragment = (MultiPlatformChatFragment) m17287i9(getParentFragment(), MultiPlatformChatFragment.class);
        if (multiPlatformChatFragment != null) {
            multiPlatformChatFragment.m17546J9();
        }
    }

    /* renamed from: Ma */
    private void m17561Ma(MultiPlatformAgent multiPlatformAgent) {
        a requestConfig = multiPlatformAgent.getRequestConfig();
        String strB = requestConfig.b();
        if (requestConfig.e()) {
            mo17421ma(strB);
        } else {
            this.f16055t.setInputText(strB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Oa */
    public void m17563Oa(MultiPlatformAgent multiPlatformAgent) {
        if (!TextUtils.isEmpty(multiPlatformAgent.getRequestConfig().b())) {
            m17561Ma(multiPlatformAgent);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment, p279m7.InterfaceC6246f
    /* renamed from: N6 */
    public void mo17387N6(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view, AbstractC7384m abstractC7384m) {
        if (view == viewOnClickListenerC5549d.m18181f()) {
            m17567Sa(abstractC7384m);
            viewOnClickListenerC5549d.m18180e();
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: N9 */
    public void mo17388N9() {
        super.mo17388N9();
        this.f16047l.setCallback(new CozeToolBar.InterfaceC5583a() { // from class: l7.p0
            @Override // com.chaoxing.aivoiceui.p176ui.coze.view.CozeToolBar.InterfaceC5583a
            /* renamed from: a */
            public final void mo18417a(View view) {
                this.f19061a.m17569Ka(view);
            }
        });
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: S9 */
    public void mo17394S9() {
        super.mo17394S9();
        this.f16103R.m18398g().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.o0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f19057a.m17562Na(((Integer) obj).intValue());
            }
        });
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
        final MultiPlatformAgent multiPlatformAgentM18399h = this.f16103R.m18399h();
        if (!c6099a.m20453c() && multiPlatformAgentM18399h != null && multiPlatformAgentM18399h.getRequestConfig() != null) {
            m17288j9().postDelayed(new Runnable() { // from class: l7.r0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f19066a.m17563Oa(multiPlatformAgentM18399h);
                }
            }, 400L);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment, p324q7.C6698c.b
    /* renamed from: h0 */
    public void mo17412h0(boolean z9) {
        boolean z10;
        super.mo17412h0(z9);
        if (!z9) {
            if (this.f16103R.m18397f().getValue() == Boolean.TRUE) {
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
        this.f16103R = (MultiPlatformViewModel) new ViewModelProvider(requireParentFragment()).get(MultiPlatformViewModel.class);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: U9 */
    public void mo17396U9(List<AiAnalysisFile> list) {
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ca */
    public void mo17406ca(int i9) {
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: la */
    public void mo17419la(String str) {
    }

    @Override // p279m7.InterfaceC6246f
    /* renamed from: I5 */
    public void mo17490I5(AbstractC7384m abstractC7384m, AiRelationQuestion aiRelationQuestion) {
    }

    @Override // p279m7.InterfaceC6246f
    /* renamed from: t2 */
    public void mo17507t2(AbstractC7384m abstractC7384m, String str) {
    }
}
