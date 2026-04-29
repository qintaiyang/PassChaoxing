package p1148z7;

import android.app.Application;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.find.bean.FindAgent;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.AiChatParams;
import com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue;
import java.util.List;
import p006a5.C0092b;
import p1075x6.C41313a;
import p1147z6.C41879b;
import p537e6.C32733e;
import p615h5.AbstractC33542a;
import p978u5.C40449h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z7.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41885a extends AiPrologue {

    /* renamed from: h */
    public final boolean f151986h;

    /* renamed from: i */
    public final boolean f151987i;

    /* renamed from: j */
    public long f151988j;

    @Override // com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue
    /* renamed from: d */
    public boolean mo21394d() {
        this.f151988j = 300L;
        Application applicationM385g = C0092b.m378f().m385g();
        String string = AiAccountManager.m18917c().m18919d().getIndustry() == 28 ? applicationM385g.getString(C5947R.string.cxai_star_prologue_28) : applicationM385g.getString(C5947R.string.cxai_star_prologue);
        C40449h c40449hM21391b = AiPrologue.m21391b(AiPrologue.f18295a, AiPlatform.star);
        c40449hM21391b.m164411E0(string);
        MessageCenter.m19324q().m19330F(c40449hM21391b, new MessageSetting(300L));
        return true;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue
    /* renamed from: e */
    public void mo21395e() {
        if (this.f151987i) {
            m169334m();
            m169333l();
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue
    /* renamed from: f */
    public boolean mo21396f() {
        List<AiGuideQuestion> listM133116e = this.f151986h ? C32733e.m133113d().m133116e(3) : null;
        if (listM133116e == null || listM133116e.isEmpty()) {
            MessageCenter.m19324q().m19335p(AiPrologue.f18296b, new MessageSetting());
            return true;
        }
        C40449h c40449hM21392c = AiPrologue.m21392c(AiPrologue.f18296b, AiPlatform.star);
        c40449hM21392c.m164415I0(listM133116e);
        MessageCenter.m19324q().m19330F(c40449hM21392c, new MessageSetting(900L));
        this.f151988j += 900;
        return true;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue
    /* renamed from: h */
    public String mo21398h() {
        return AiPlatform.star.name() + "_" + m21397g();
    }

    /* renamed from: n */
    public long m169335n() {
        return this.f151988j;
    }

    public C41885a(AiChatParams aiChatParams) {
        this.f151986h = aiChatParams.isShowPrologueQuestion();
        this.f151987i = aiChatParams.isShowOtherPrologues();
    }

    /* renamed from: l */
    public final void m169333l() {
        AbstractC33542a abstractC33542aMo91621M = C41879b.m169325b().mo91621M();
        if (abstractC33542aMo91621M == null) {
            return;
        }
        List<FindAgent> listM135774b = abstractC33542aMo91621M.m135774b();
        if (listM135774b != null && !listM135774b.isEmpty()) {
            C40449h c40449hM19384d = C5807m.m19384d(AiPrologue.f18298d);
            c40449hM19384d.m164413G0(3);
            c40449hM19384d.m164411E0("您有以下进行中的实践任务：");
            c40449hM19384d.m164414H0(listM135774b);
            c40449hM19384d.m164417K0(false);
            c40449hM19384d.m164418L0(true);
            c40449hM19384d.m164465c0(AiPlatform.star);
            MessageCenter.m19324q().m19330F(c40449hM19384d, new MessageSetting(this.f151988j + 600));
            this.f151988j += 600;
            return;
        }
        MessageCenter.m19324q().m19335p(AiPrologue.f18298d, new MessageSetting());
    }

    /* renamed from: m */
    public final void m169334m() {
        List<StudentAffairsRobot> listM167152h = C41313a.m167147f().m167152h();
        if (listM167152h != null && !listM167152h.isEmpty()) {
            C40449h c40449hM19384d = C5807m.m19384d(AiPrologue.f18297c);
            c40449hM19384d.m164413G0(2);
            c40449hM19384d.m164411E0("智能体推荐：");
            c40449hM19384d.m164412F0(C41313a.m167147f().m167151g());
            c40449hM19384d.m164416J0(listM167152h);
            c40449hM19384d.m164417K0(false);
            c40449hM19384d.m164418L0(true);
            c40449hM19384d.m164465c0(AiPlatform.star);
            MessageCenter.m19324q().m19330F(c40449hM19384d, new MessageSetting(this.f151988j + 600));
            this.f151988j += 600;
            return;
        }
        MessageCenter.m19324q().m19335p(AiPrologue.f18297c, new MessageSetting());
    }
}
