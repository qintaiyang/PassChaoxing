package com.chaoxing.aivoiceui.p176ui.chat;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.aicommon.utils.C5138i;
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
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiChatParams;
import com.chaoxing.aivoiceui.p176ui.C5466b;
import com.chaoxing.aivoiceui.p176ui.C5467c;
import com.chaoxing.aivoiceui.p176ui.chat.LearningChatFragment;
import com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiChatRecyclerView;
import com.chaoxing.aivoiceui.p176ui.coze.MultiPlatformViewModel;
import com.chaoxing.aivoiceui.p176ui.coze.view.CozeToolBar;
import com.chaoxing.aivoiceui.p176ui.learning.LearningViewModel;
import com.chaoxing.aivoiceui.p176ui.learning.channel.LearningChannelFragment;
import com.chaoxing.aivoiceui.p176ui.learning.panel.question.LearningQuestionFragment;
import java.util.List;
import p019b6.C2607d;
import p030c6.C2678b;
import p030c6.C2679c;
import p032c8.AbstractC2683a;
import p198e8.C5804a;
import p257k5.C6099a;
import p333r6.AbstractC6767b;
import p343s5.C7203p;
import p343s5.C7207t;
import p363u5.AbstractC7384m;
import p415z7.C7916c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningChatFragment extends AiBaseChatFragment {

    /* renamed from: R */
    public MultiPlatformViewModel f16085R;

    /* renamed from: S */
    public LearningViewModel f16086S;

    /* renamed from: T */
    public C2679c f16087T;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Na */
    public void m17517Na(int i9) {
        if (i9 == 1) {
            m17518Oa();
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: P9 */
    public boolean mo17390P9() {
        return false;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: Z9 */
    public void mo17403Z9() {
        m17514Ia(true);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: na */
    public boolean mo17422na(String str) {
        return false;
    }

    /* renamed from: Ga */
    public static /* synthetic */ void m17512Ga(LearningChatFragment learningChatFragment, LearningSource learningSource) {
        learningChatFragment.f16086S.m18444f().postValue(Boolean.TRUE);
        learningChatFragment.f16086S.m18450l(learningSource);
        learningChatFragment.mo17421ma(learningSource.getDataSourceName());
    }

    /* renamed from: Ia */
    private void m17514Ia(boolean z9) {
        String strM18401j = this.f16085R.m18401j();
        long jM17472p = this.f16029E.m17472p();
        String strM1961i = C2607d.m1954g().m1961i(strM18401j);
        boolean z10 = false;
        boolean z11 = (z9 || TextUtils.isEmpty(this.f16028D.getLocateMsgId())) ? false : true;
        C7203p c7203p = new C7203p(AiAccountManager.m15657c().m15659d().getUid());
        c7203p.f22619b = strM18401j;
        c7203p.f22623f = this.f16028D.getPlatform().name();
        c7203p.f22624g = 20;
        c7203p.f22621d = z11 ? this.f16028D.getLocateMsgTime() : System.currentTimeMillis();
        if (jM17472p <= 0) {
            jM17472p = System.currentTimeMillis();
        }
        c7203p.f22622e = jM17472p;
        if (!z11 && TextUtils.isEmpty(strM1961i)) {
            z10 = true;
        }
        c7203p.f22625h = z10;
        c7203p.f22626i = z11;
        this.f16029E.m17476t(c7203p, z9);
    }

    /* renamed from: Ja */
    public static LearningChatFragment m17515Ja(AiChatParams aiChatParams) {
        LearningChatFragment learningChatFragment = new LearningChatFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("chat_params", aiChatParams);
        learningChatFragment.setArguments(bundle);
        return learningChatFragment;
    }

    /* renamed from: Oa */
    private void m17518Oa() {
        LearningRobot learningRobotM18447i = this.f16086S.m18447i();
        this.f16086S.m18441c();
        C2607d.m1952d(learningRobotM18447i.getRobotId(), System.currentTimeMillis(), C2607d.m1954g().m1961i(learningRobotM18447i.getRobotId()));
        C2607d.m1954g().m1959e();
    }

    /* renamed from: Ra */
    private void m17519Ra(MultiPlatformAgent multiPlatformAgent) {
        if (multiPlatformAgent == null || multiPlatformAgent.getNativeAgent() == null) {
            return;
        }
        this.f16042g.setVisibility(8);
        m17433ta();
        LearningRobot learningRobot = (LearningRobot) multiPlatformAgent.getNativeAgnet(LearningRobot.class);
        this.f16086S.m18453p(learningRobot, this.f16028D.getCozeCourse());
        C7207t.m24155k(learningRobot, this.f16028D.getCozeCourse());
    }

    /* renamed from: Ta */
    private void m17520Ta(MultiPlatformAgent multiPlatformAgent) {
        if (multiPlatformAgent == null || multiPlatformAgent.getNativeAgent() == null) {
            return;
        }
        LearningRobot learningRobot = (LearningRobot) multiPlatformAgent.getNativeAgnet(LearningRobot.class);
        this.f16047l.setTitle(learningRobot.getRobotName());
        this.f16051p.m17647z(C5421R.drawable.cxai_ic_chat_robot_avatar, false);
        this.f16051p.m17633A(learningRobot.getRobotIcon(), false);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: E9 */
    public AbstractC6767b mo17377E9() {
        return new C2678b();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: F9 */
    public String mo17378F9() {
        return this.f16085R.m18401j();
    }

    /* renamed from: Ka */
    public final void m17521Ka(boolean z9) {
        if (z9) {
            m17434ua();
        } else {
            m17383J9();
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: M9 */
    public void mo17386M9() {
        MultiPlatformAgent multiPlatformAgentM18399h = this.f16085R.m18399h();
        m17520Ta(multiPlatformAgentM18399h);
        m17519Ra(multiPlatformAgentM18399h);
        m17418ka(AiChannelVisible.anim_show);
    }

    /* renamed from: Ma */
    public void m17522Ma(View view) {
        CozeToolBar cozeToolBar = this.f16047l;
        if (view == cozeToolBar.f16831b) {
            m17516La();
        } else if (view == cozeToolBar.f16834e) {
            m17518Oa();
        }
    }

    /* renamed from: Sa */
    public final void m17525Sa() {
        this.f16049n.m18346r(true, false);
        this.f16029E.m17461e(true);
        this.f16051p.m17635n();
        this.f16049n.setRefreshEnabled(true);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: U9 */
    public void mo17396U9(List<AiAnalysisFile> list) {
        this.f16054s.m17880c();
        m17418ka(AiChannelVisible.gone);
        m17376D9();
        boolean zIsEmpty = this.f16056u.getChooseFileList().isEmpty();
        List<AiAnalysisFile> listM18043g = this.f16056u.m18043g(list, this.f16028D.getPlatform());
        if (listM18043g.isEmpty()) {
            return;
        }
        if (zIsEmpty) {
            m17526Ua();
            return;
        }
        C2679c c2679c = this.f16087T;
        if (c2679c != null) {
            this.f16056u.m18055s(listM18043g, c2679c);
        }
    }

    /* renamed from: Ua */
    public final void m17526Ua() {
        C2607d.m1951c(this.f16086S.m18447i()).observe(this, new Observer() { // from class: l7.g0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LearningChatFragment.m17508Ca(this.f19040a, (LearningDataModel) obj);
            }
        });
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ca */
    public void mo17406ca(int i9) {
        if (i9 == 104) {
            m17519Ra(this.f16085R.m18399h());
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ga */
    public AiPlatform mo17411ga() {
        return AiPlatform.learning;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: la */
    public void mo17419la(String str) {
        this.f16086S.m18441c();
        this.f16086S.m18444f().postValue(Boolean.TRUE);
        LearningRobot learningRobotM18447i = this.f16086S.m18447i();
        List<AiAnalysisFile> chooseFileList = this.f16056u.getChooseFileList();
        if (this.f16087T != null) {
            C2607d.m1954g().m1965q(learningRobotM18447i.getRobotId(), this.f16087T.m2216a());
        }
        AbstractC2683a.m2221b(learningRobotM18447i).m2227g(str, chooseFileList, new RequestExtra(), this.f16028D.getPlatform());
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ma */
    public void mo17421ma(String str) {
        AbstractC2683a.m2221b(this.f16086S.m18447i()).m2228h(str, this.f16028D.getPlatform());
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: ra */
    public void mo17430ra() {
        this.f16047l.setSpeakVisible(false);
        this.f16047l.setNewConVisible(true);
        this.f16047l.f16834e.setImageResource(C5421R.drawable.cxai_ic_clear_context);
        this.f16047l.setVisibility(this.f16028D.isUseToolbar() ? 0 : 8);
        this.f16026B.setVisibility(0);
        this.f16053r.setEnableVisible(true);
        this.f16055t.setDefHint(getString(C5421R.string.cxai_type_or_voice_input));
        this.f16055t.setToolSwitchEnable(true);
        this.f16055t.setCameraEnable(false);
        this.f16055t.m17874z();
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment, p279m7.InterfaceC6246f
    /* renamed from: s5 */
    public void mo17431s5(AbstractC7384m abstractC7384m, int i9, boolean z9) {
        this.f16086S.m18454q(abstractC7384m, i9, z9);
        if (i9 == 2 && z9) {
            C5466b.m17324e(this, this.f16086S.m18447i().getRobotId(), abstractC7384m.m24662B());
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: wa */
    public void mo17436wa(AiPrologue.State state) {
        new C7916c((LearningRobot) this.f16085R.m18399h().getNativeAgnet(LearningRobot.class)).m18150k(state);
    }

    /* renamed from: Ca */
    public static /* synthetic */ void m17508Ca(LearningChatFragment learningChatFragment, LearningDataModel learningDataModel) {
        learningChatFragment.getClass();
        if (learningDataModel.getResult() == 1 && !TextUtils.isEmpty((CharSequence) learningDataModel.getData())) {
            C2679c c2679c = new C2679c();
            learningChatFragment.f16087T = c2679c;
            c2679c.m2219d(learningChatFragment.f16086S.m18447i());
            learningChatFragment.f16087T.m2218c((String) learningDataModel.getData());
            learningChatFragment.f16056u.m18055s(learningChatFragment.f16056u.getUploadWaitList(), learningChatFragment.f16087T);
            learningChatFragment.mo17429r8();
            return;
        }
        learningChatFragment.f16056u.m18046j();
        C5138i.m15596j(learningChatFragment.requireContext(), C5421R.string.cxai_creaet_conversation_failed).m15614s();
    }

    /* renamed from: La */
    private void m17516La() {
        m17376D9();
        MultiPlatformChatFragment multiPlatformChatFragment = (MultiPlatformChatFragment) m17287i9(getParentFragment(), MultiPlatformChatFragment.class);
        if (multiPlatformChatFragment != null) {
            multiPlatformChatFragment.m17546J9();
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment, p385w7.InterfaceC7696f
    /* renamed from: D7 */
    public void mo17375D7() {
        super.mo17375D7();
        this.f16087T = null;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: N9 */
    public void mo17388N9() {
        super.mo17388N9();
        this.f16047l.setCallback(new CozeToolBar.InterfaceC5583a() { // from class: l7.a0
            @Override // com.chaoxing.aivoiceui.p176ui.coze.view.CozeToolBar.InterfaceC5583a
            /* renamed from: a */
            public final void mo18417a(View view) {
                this.f19027a.m17522Ma(view);
            }
        });
    }

    /* renamed from: Pa */
    public final void m17523Pa(LearningDataModel<LearningRobot> learningDataModel) {
        m17382I9();
        if (learningDataModel.getResult() != 1) {
            this.f16042g.m18855d(C5804a.m19555a(104), 104);
            return;
        }
        if (TextUtils.isEmpty(C2607d.m1954g().m1961i(this.f16085R.m18401j())) && TextUtils.isEmpty(this.f16028D.getLocateMsgId())) {
            m17525Sa();
            mo17436wa(AiPrologue.State.force_show);
        } else {
            m17514Ia(false);
        }
    }

    /* renamed from: Qa */
    public final void m17524Qa(final LearningSource learningSource) {
        m17376D9();
        m17288j9().postDelayed(new Runnable() { // from class: l7.b0
            @Override // java.lang.Runnable
            public final void run() {
                LearningChatFragment.m17512Ga(this.f19029a, learningSource);
            }
        }, 200L);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: S9 */
    public void mo17394S9() {
        super.mo17394S9();
        this.f16086S.m18448j().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f19032a.m17523Pa((LearningDataModel) obj);
            }
        });
        this.f16086S.m18445g().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f19034a.m17521Ka(((Boolean) obj).booleanValue());
            }
        });
        this.f16086S.m18446h().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f19036a.m17524Qa((LearningSource) obj);
            }
        });
        this.f16085R.m18398g().observe(getViewLifecycleOwner(), new Observer() { // from class: l7.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f19038a.m17517Na(((Integer) obj).intValue());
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
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment, p324q7.C6698c.b
    /* renamed from: h0 */
    public void mo17412h0(boolean z9) {
        boolean z10;
        super.mo17412h0(z9);
        if (!z9) {
            if (this.f16085R.m18397f().getValue() == Boolean.TRUE) {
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
        this.f16085R = (MultiPlatformViewModel) new ViewModelProvider(requireParentFragment()).get(MultiPlatformViewModel.class);
        this.f16086S = (LearningViewModel) new ViewModelProvider(this).get(LearningViewModel.class);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.AiBaseChatFragment
    /* renamed from: qa */
    public void mo17427qa() {
        super.mo17427qa();
        LearningChannelFragment learningChannelFragmentM18460v9 = LearningChannelFragment.m18460v9();
        getChildFragmentManager().beginTransaction().replace(C5421R.id.fl_multimodal_channel, learningChannelFragmentM18460v9).commitAllowingStateLoss();
        getChildFragmentManager().beginTransaction().replace(C5421R.id.fl_multimodal_bottom_panel, LearningQuestionFragment.m18541u9()).commitAllowingStateLoss();
        this.f16059x.m17892f(this.f16061z, learningChannelFragmentM18460v9);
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
