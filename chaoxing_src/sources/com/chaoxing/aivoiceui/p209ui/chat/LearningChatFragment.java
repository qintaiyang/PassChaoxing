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
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aicore.data.AiRelationQuestion;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.platform.learning.model.LearningDataModel;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aicore.platform.learning.model.LearningSource;
import com.chaoxing.aicore.platform.star.multimodal.AiChannelVisible;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiChatParams;
import com.chaoxing.aivoiceui.p209ui.C5992b;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import com.chaoxing.aivoiceui.p209ui.chat.LearningChatFragment;
import com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiChatRecyclerView;
import com.chaoxing.aivoiceui.p209ui.coze.MultiPlatformViewModel;
import com.chaoxing.aivoiceui.p209ui.coze.view.CozeToolBar;
import com.chaoxing.aivoiceui.p209ui.learning.LearningViewModel;
import com.chaoxing.aivoiceui.p209ui.learning.channel.LearningChannelFragment;
import com.chaoxing.aivoiceui.p209ui.learning.panel.question.LearningQuestionFragment;
import java.util.List;
import p042b6.C2884d;
import p060c6.C3141b;
import p060c6.C3142c;
import p062c8.AbstractC3149a;
import p1148z7.C41887c;
import p539e8.C32738a;
import p707k5.C35263a;
import p911r6.AbstractC39461b;
import p942s5.C40006p;
import p942s5.C40010t;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningChatFragment extends AiBaseChatFragment {

    /* renamed from: R */
    public MultiPlatformViewModel f17812R;

    /* renamed from: S */
    public LearningViewModel f17813S;

    /* renamed from: T */
    public C3142c f17814T;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Na */
    public void m20776Na(int i11) {
        if (i11 == 1) {
            m20777Oa();
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: P9 */
    public boolean mo20649P9() {
        return false;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: Z9 */
    public void mo20662Z9() {
        m20773Ia(true);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: na */
    public boolean mo20681na(String str) {
        return false;
    }

    /* renamed from: Ga */
    public static /* synthetic */ void m20771Ga(LearningChatFragment learningChatFragment, LearningSource learningSource) {
        learningChatFragment.f17813S.m21693f().postValue(Boolean.TRUE);
        learningChatFragment.f17813S.m21699l(learningSource);
        learningChatFragment.mo20680ma(learningSource.getDataSourceName());
    }

    /* renamed from: Ia */
    private void m20773Ia(boolean z11) {
        String strM21650j = this.f17812R.m21650j();
        long jM20731p = this.f17756E.m20731p();
        String strM3990i = C2884d.m3983g().m3990i(strM21650j);
        boolean z12 = false;
        boolean z13 = (z11 || TextUtils.isEmpty(this.f17755D.getLocateMsgId())) ? false : true;
        C40006p c40006p = new C40006p(AiAccountManager.m18917c().m18919d().getUid());
        c40006p.f145893b = strM21650j;
        c40006p.f145897f = this.f17755D.getPlatform().name();
        c40006p.f145898g = 20;
        c40006p.f145895d = z13 ? this.f17755D.getLocateMsgTime() : System.currentTimeMillis();
        if (jM20731p <= 0) {
            jM20731p = System.currentTimeMillis();
        }
        c40006p.f145896e = jM20731p;
        if (!z13 && TextUtils.isEmpty(strM3990i)) {
            z12 = true;
        }
        c40006p.f145899h = z12;
        c40006p.f145900i = z13;
        this.f17756E.m20735t(c40006p, z11);
    }

    /* renamed from: Ja */
    public static LearningChatFragment m20774Ja(AiChatParams aiChatParams) {
        LearningChatFragment learningChatFragment = new LearningChatFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("chat_params", aiChatParams);
        learningChatFragment.setArguments(bundle);
        return learningChatFragment;
    }

    /* renamed from: Oa */
    private void m20777Oa() {
        LearningRobot learningRobotM21696i = this.f17813S.m21696i();
        this.f17813S.m21690c();
        C2884d.m3981d(learningRobotM21696i.getRobotId(), System.currentTimeMillis(), C2884d.m3983g().m3990i(learningRobotM21696i.getRobotId()));
        C2884d.m3983g().m3988e();
    }

    /* renamed from: Ra */
    private void m20778Ra(MultiPlatformAgent multiPlatformAgent) {
        if (multiPlatformAgent == null || multiPlatformAgent.getNativeAgent() == null) {
            return;
        }
        this.f17769g.setVisibility(8);
        m20692ta();
        LearningRobot learningRobot = (LearningRobot) multiPlatformAgent.getNativeAgnet(LearningRobot.class);
        this.f17813S.m21702p(learningRobot, this.f17755D.getCozeCourse());
        C40010t.m162670k(learningRobot, this.f17755D.getCozeCourse());
    }

    /* renamed from: Ta */
    private void m20779Ta(MultiPlatformAgent multiPlatformAgent) {
        if (multiPlatformAgent == null || multiPlatformAgent.getNativeAgent() == null) {
            return;
        }
        LearningRobot learningRobot = (LearningRobot) multiPlatformAgent.getNativeAgnet(LearningRobot.class);
        this.f17774l.setTitle(learningRobot.getRobotName());
        this.f17778p.m20906z(C5947R.drawable.cxai_ic_chat_robot_avatar, false);
        this.f17778p.m20892A(learningRobot.getRobotIcon(), false);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: E9 */
    public AbstractC39461b mo20636E9() {
        return new C3141b();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: F9 */
    public String mo20637F9() {
        return this.f17812R.m21650j();
    }

    /* renamed from: Ka */
    public final void m20780Ka(boolean z11) {
        if (z11) {
            m20693ua();
        } else {
            m20642J9();
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: M9 */
    public void mo20645M9() {
        MultiPlatformAgent multiPlatformAgentM21648h = this.f17812R.m21648h();
        m20779Ta(multiPlatformAgentM21648h);
        m20778Ra(multiPlatformAgentM21648h);
        m20677ka(AiChannelVisible.anim_show);
    }

    /* renamed from: Ma */
    public void m20781Ma(View view) {
        CozeToolBar cozeToolBar = this.f17774l;
        if (view == cozeToolBar.f18558b) {
            m20775La();
        } else if (view == cozeToolBar.f18561e) {
            m20777Oa();
        }
    }

    /* renamed from: Sa */
    public final void m20784Sa() {
        this.f17776n.m21595r(true, false);
        this.f17756E.m20720e(true);
        this.f17778p.m20894n();
        this.f17776n.setRefreshEnabled(true);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: U9 */
    public void mo20655U9(List<AiAnalysisFile> list) {
        this.f17781s.m21131c();
        m20677ka(AiChannelVisible.gone);
        m20635D9();
        boolean zIsEmpty = this.f17783u.getChooseFileList().isEmpty();
        List<AiAnalysisFile> listM21293g = this.f17783u.m21293g(list, this.f17755D.getPlatform());
        if (listM21293g.isEmpty()) {
            return;
        }
        if (zIsEmpty) {
            m20785Ua();
            return;
        }
        C3142c c3142c = this.f17814T;
        if (c3142c != null) {
            this.f17783u.m21305s(listM21293g, c3142c);
        }
    }

    /* renamed from: Ua */
    public final void m20785Ua() {
        C2884d.m3980c(this.f17813S.m21696i()).observe(this, new Observer() { // from class: l7.g0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LearningChatFragment.m20767Ca(this.f137918a, (LearningDataModel) obj);
            }
        });
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ca */
    public void mo20665ca(int i11) {
        if (i11 == 104) {
            m20778Ra(this.f17812R.m21648h());
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ga */
    public AiPlatform mo20670ga() {
        return AiPlatform.learning;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: la */
    public void mo20678la(String str) {
        this.f17813S.m21690c();
        this.f17813S.m21693f().postValue(Boolean.TRUE);
        LearningRobot learningRobotM21696i = this.f17813S.m21696i();
        List<AiAnalysisFile> chooseFileList = this.f17783u.getChooseFileList();
        if (this.f17814T != null) {
            C2884d.m3983g().m3994q(learningRobotM21696i.getRobotId(), this.f17814T.m5286a());
        }
        AbstractC3149a.m5295b(learningRobotM21696i).m5301g(str, chooseFileList, new RequestExtra(), this.f17755D.getPlatform());
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ma */
    public void mo20680ma(String str) {
        AbstractC3149a.m5295b(this.f17813S.m21696i()).m5302h(str, this.f17755D.getPlatform());
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: ra */
    public void mo20689ra() {
        this.f17774l.setSpeakVisible(false);
        this.f17774l.setNewConVisible(true);
        this.f17774l.f18561e.setImageResource(C5947R.drawable.cxai_ic_clear_context);
        this.f17774l.setVisibility(this.f17755D.isUseToolbar() ? 0 : 8);
        this.f17753B.setVisibility(0);
        this.f17780r.setEnableVisible(true);
        this.f17782t.setDefHint(getString(C5947R.string.cxai_type_or_voice_input));
        this.f17782t.setToolSwitchEnable(true);
        this.f17782t.setCameraEnable(false);
        this.f17782t.m21125z();
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment, p762m7.InterfaceC37685f
    /* renamed from: s5 */
    public void mo20690s5(AbstractC40454m abstractC40454m, int i11, boolean z11) {
        this.f17813S.m21703q(abstractC40454m, i11, z11);
        if (i11 == 2 && z11) {
            C5992b.m20583e(this, this.f17813S.m21696i().getRobotId(), abstractC40454m.m164440B());
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: wa */
    public void mo20695wa(AiPrologue.State state) {
        new C41887c((LearningRobot) this.f17812R.m21648h().getNativeAgnet(LearningRobot.class)).m21400k(state);
    }

    /* renamed from: Ca */
    public static /* synthetic */ void m20767Ca(LearningChatFragment learningChatFragment, LearningDataModel learningDataModel) {
        learningChatFragment.getClass();
        if (learningDataModel.getResult() == 1 && !TextUtils.isEmpty((CharSequence) learningDataModel.getData())) {
            C3142c c3142c = new C3142c();
            learningChatFragment.f17814T = c3142c;
            c3142c.m5289d(learningChatFragment.f17813S.m21696i());
            learningChatFragment.f17814T.m5288c((String) learningDataModel.getData());
            learningChatFragment.f17783u.m21305s(learningChatFragment.f17783u.getUploadWaitList(), learningChatFragment.f17814T);
            learningChatFragment.mo20688r8();
            return;
        }
        learningChatFragment.f17783u.m21296j();
        C5664i.m18856j(learningChatFragment.requireContext(), C5947R.string.cxai_creaet_conversation_failed).m18874s();
    }

    /* renamed from: La */
    private void m20775La() {
        m20635D9();
        MultiPlatformChatFragment multiPlatformChatFragment = (MultiPlatformChatFragment) m20546i9(getParentFragment(), MultiPlatformChatFragment.class);
        if (multiPlatformChatFragment != null) {
            multiPlatformChatFragment.m20805J9();
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment, p1041w7.InterfaceC41144f
    /* renamed from: D7 */
    public void mo20634D7() {
        super.mo20634D7();
        this.f17814T = null;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: N9 */
    public void mo20647N9() {
        super.mo20647N9();
        this.f17774l.setCallback(new CozeToolBar.InterfaceC6109a() { // from class: l7.a0
            @Override // com.chaoxing.aivoiceui.p209ui.coze.view.CozeToolBar.InterfaceC6109a
            /* renamed from: a */
            public final void mo21666a(View view) {
                this.f137905a.m20781Ma(view);
            }
        });
    }

    /* renamed from: Pa */
    public final void m20782Pa(LearningDataModel<LearningRobot> learningDataModel) {
        m20641I9();
        if (learningDataModel.getResult() != 1) {
            this.f17769g.m22094d(C32738a.m133139a(104), 104);
            return;
        }
        if (TextUtils.isEmpty(C2884d.m3983g().m3990i(this.f17812R.m21650j())) && TextUtils.isEmpty(this.f17755D.getLocateMsgId())) {
            m20784Sa();
            mo20695wa(AiPrologue.State.force_show);
        } else {
            m20773Ia(false);
        }
    }

    /* renamed from: Qa */
    public final void m20783Qa(final LearningSource learningSource) {
        m20635D9();
        m20547j9().postDelayed(new Runnable() { // from class: l7.b0
            @Override // java.lang.Runnable
            public final void run() {
                LearningChatFragment.m20771Ga(this.f137907a, learningSource);
            }
        }, 200L);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: S9 */
    public void mo20653S9() {
        super.mo20653S9();
        this.f17813S.m21697j().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f137910a.m20782Pa((LearningDataModel) obj);
            }
        });
        this.f17813S.m21694g().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f137912a.m20780Ka(((Boolean) obj).booleanValue());
            }
        });
        this.f17813S.m21695h().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f137914a.m20783Qa((LearningSource) obj);
            }
        });
        this.f17812R.m21647g().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f137916a.m20776Na(((Integer) obj).intValue());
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
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment, p876q7.C39229c.b
    /* renamed from: h0 */
    public void mo20671h0(boolean z11) {
        boolean z12;
        super.mo20671h0(z11);
        if (!z11) {
            if (this.f17812R.m21646f().getValue() == Boolean.TRUE) {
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
        this.f17812R = (MultiPlatformViewModel) new ViewModelProvider(requireParentFragment()).get(MultiPlatformViewModel.class);
        this.f17813S = (LearningViewModel) new ViewModelProvider(this).get(LearningViewModel.class);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.AiBaseChatFragment
    /* renamed from: qa */
    public void mo20686qa() {
        super.mo20686qa();
        LearningChannelFragment learningChannelFragmentM21709v9 = LearningChannelFragment.m21709v9();
        getChildFragmentManager().beginTransaction().replace(C5947R.id.fl_multimodal_channel, learningChannelFragmentM21709v9).commitAllowingStateLoss();
        getChildFragmentManager().beginTransaction().replace(C5947R.id.fl_multimodal_bottom_panel, LearningQuestionFragment.m21788u9()).commitAllowingStateLoss();
        this.f17786x.m21143f(this.f17788z, learningChannelFragmentM21709v9);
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
