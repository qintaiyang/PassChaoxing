package p415z7;

import a5.b;
import android.app.Application;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.find.bean.FindAgent;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.AiChatParams;
import com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue;
import java.util.List;
import p196e6.C5802e;
import p227h5.AbstractC5985a;
import p363u5.C7379h;
import p394x6.C7759a;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z7.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7914a extends AiPrologue {

    /* renamed from: h */
    public final boolean f24705h;

    /* renamed from: i */
    public final boolean f24706i;

    /* renamed from: j */
    public long f24707j;

    @Override // com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue
    /* renamed from: d */
    public boolean mo18144d() {
        this.f24707j = 300L;
        Application applicationG = b.f().g();
        String string = AiAccountManager.m15657c().m15659d().getIndustry() == 28 ? applicationG.getString(C5421R.string.cxai_star_prologue_28) : applicationG.getString(C5421R.string.cxai_star_prologue);
        C7379h c7379hM18141b = AiPrologue.m18141b(AiPrologue.f16568a, AiPlatform.star);
        c7379hM18141b.m24633E0(string);
        MessageCenter.m16064q().m16070F(c7379hM18141b, new MessageSetting(300L));
        return true;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue
    /* renamed from: e */
    public void mo18145e() {
        if (this.f24706i) {
            m26184m();
            m26183l();
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue
    /* renamed from: f */
    public boolean mo18146f() {
        List<AiGuideQuestion> listM19541e = this.f24705h ? C5802e.m19538d().m19541e(3) : null;
        if (listM19541e == null || listM19541e.isEmpty()) {
            MessageCenter.m16064q().m16075p(AiPrologue.f16569b, new MessageSetting());
            return true;
        }
        C7379h c7379hM18142c = AiPrologue.m18142c(AiPrologue.f16569b, AiPlatform.star);
        c7379hM18142c.m24637I0(listM19541e);
        MessageCenter.m16064q().m16070F(c7379hM18142c, new MessageSetting(900L));
        this.f24707j += 900;
        return true;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue
    /* renamed from: h */
    public String mo18148h() {
        return AiPlatform.star.name() + "_" + m18147g();
    }

    /* renamed from: n */
    public long m26185n() {
        return this.f24707j;
    }

    public C7914a(AiChatParams aiChatParams) {
        this.f24705h = aiChatParams.isShowPrologueQuestion();
        this.f24706i = aiChatParams.isShowOtherPrologues();
    }

    /* renamed from: l */
    public final void m26183l() {
        AbstractC5985a abstractC5985aMo26145M = C7910b.m26178b().mo26145M();
        if (abstractC5985aMo26145M == null) {
            return;
        }
        List<FindAgent> listM20143b = abstractC5985aMo26145M.m20143b();
        if (listM20143b != null && !listM20143b.isEmpty()) {
            C7379h c7379hM16124d = C5281m.m16124d(AiPrologue.f16571d);
            c7379hM16124d.m24635G0(3);
            c7379hM16124d.m24633E0("您有以下进行中的实践任务：");
            c7379hM16124d.m24636H0(listM20143b);
            c7379hM16124d.m24639K0(false);
            c7379hM16124d.m24640L0(true);
            c7379hM16124d.m24687c0(AiPlatform.star);
            MessageCenter.m16064q().m16070F(c7379hM16124d, new MessageSetting(this.f24707j + 600));
            this.f24707j += 600;
            return;
        }
        MessageCenter.m16064q().m16075p(AiPrologue.f16571d, new MessageSetting());
    }

    /* renamed from: m */
    public final void m26184m() {
        List<StudentAffairsRobot> listM25409h = C7759a.m25404f().m25409h();
        if (listM25409h != null && !listM25409h.isEmpty()) {
            C7379h c7379hM16124d = C5281m.m16124d(AiPrologue.f16570c);
            c7379hM16124d.m24635G0(2);
            c7379hM16124d.m24633E0("智能体推荐：");
            c7379hM16124d.m24634F0(C7759a.m25404f().m25408g());
            c7379hM16124d.m24638J0(listM25409h);
            c7379hM16124d.m24639K0(false);
            c7379hM16124d.m24640L0(true);
            c7379hM16124d.m24687c0(AiPlatform.star);
            MessageCenter.m16064q().m16070F(c7379hM16124d, new MessageSetting(this.f24707j + 600));
            this.f24707j += 600;
            return;
        }
        MessageCenter.m16064q().m16075p(AiPrologue.f16570c, new MessageSetting());
    }
}
