package p006a5;

import android.app.Application;
import android.content.Context;
import com.chaoxing.aicommon.utils.C5665j;
import com.chaoxing.aicore.config.C5689c;
import com.chaoxing.aicore.config.preset.AiCoze;
import com.chaoxing.aicore.platform.star.session.AiSession;
import com.chaoxing.aicore.platform.star.session.C5869a;
import com.chaoxing.aicore.platform.star.session.C5871c;
import com.chaoxing.aicore.request.C5909i;
import com.chaoxing.aicore.request.C5928r;
import com.chaoxing.aicore.request.C5929s;
import com.chaoxing.aicore.tencent.tts.TencentFlowingTTS;
import com.google.gson.Gson;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.ConnectionPool;
import okhttp3.Interceptor;
import p1074x5.C41309b;
import p566f5.C32966b;
import p734l5.C37324a;
import p734l5.InterfaceC37325b;
import p734l5.InterfaceC37327d;
import p852p6.C38940a;
import p956t4.C40158a;
import p956t4.C40159b;
import p956t4.C40160c;
import p978u5.AbstractC40445d;
import p979u6.C40475j;
import r80.C39489a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a5.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0094d {

    /* renamed from: c */
    public static final C0094d f292c = new C0094d();

    /* renamed from: a */
    public final C32966b f293a = new C32966b();

    /* renamed from: b */
    public boolean f294b = false;

    /* renamed from: j */
    public void m414j() {
        m409c(true);
        m410d();
        m413h();
    }

    /* renamed from: t */
    public void m424t() {
        this.f294b = false;
        m413h();
    }

    /* renamed from: i */
    public static C0094d m406i() {
        return f292c;
    }

    /* renamed from: g */
    public void m412g(boolean force) {
        this.f294b = force;
        C37324a.m153572f().m153576d();
    }

    /* renamed from: h */
    public void m413h() {
        if (!this.f294b && C41309b.m167132g()) {
            C37324a.m153572f().m153577e();
        }
    }

    /* renamed from: e */
    public static C32966b m405e() {
        return m406i().f293a;
    }

    /* renamed from: a */
    public void m407a(InterfaceC37325b listener) {
        C40475j.m164554g().m164556d(listener);
    }

    /* renamed from: b */
    public void m408b(InterfaceC37327d wakeupListener) {
        C37324a.m153572f().m153574b(wakeupListener);
    }

    /* renamed from: c */
    public void m409c(boolean releaseSession) {
        C5928r.m20149b().m20150a(releaseSession);
    }

    /* renamed from: d */
    public void m410d() {
        C40475j.m164554g().m164558f();
    }

    /* renamed from: f */
    public void m411f() {
        C37324a.m153572f().m153576d();
    }

    /* renamed from: k */
    public void m415k(InterfaceC37325b listener) {
        C40475j.m164554g().m164567p(listener);
    }

    /* renamed from: l */
    public void m416l(InterfaceC37327d wakeupListener) {
        C37324a.m153572f().m153585n(wakeupListener);
    }

    /* renamed from: m */
    public void m417m(AbstractC40445d askMessage, String waitMsgId, C5929s param) {
        List<AiSession> listM19673j = C5871c.m19673j();
        if (param == null) {
            param = new C5929s();
        }
        if (listM19673j.isEmpty()) {
            C5871c.m19666c();
            C5928r.m20149b().m20151c(askMessage, waitMsgId, param);
            return;
        }
        AiSession aiSessionM19655b = C5869a.m19655b(listM19673j);
        List<AiSession> listM19657d = C5869a.m19657d(listM19673j);
        if (aiSessionM19655b != null) {
            param.f17400f = aiSessionM19655b.getSessionId();
            if (!listM19657d.isEmpty()) {
                C5929s c5929s = new C5929s();
                c5929s.f17397c = AiCoze.relation_qa.config();
                c5929s.f17401g = listM19657d;
                param.f17405k = c5929s;
            }
            C5928r.m20149b().m20152d(askMessage, waitMsgId, param);
            return;
        }
        if (!listM19657d.isEmpty()) {
            param.f17397c = AiCoze.relation_qa.config();
            param.f17401g = listM19673j;
            C5909i.m20025k().mo4551e(askMessage, waitMsgId, param);
            return;
        }
        C5928r.m20149b().m20151c(askMessage, waitMsgId, param);
    }

    /* renamed from: n */
    public void m418n(Application context, String userAgent, boolean isBeta, Interceptor cxSignInterceptor) {
        C0092b.m379l(context);
        this.f293a.mo19008j(context);
        m419o(userAgent, isBeta, cxSignInterceptor);
        m420p(context);
    }

    /* renamed from: o */
    public final void m419o(String userAgent, boolean isBeta, Interceptor cxSignInterceptor) {
        C40160c c40160c;
        C40159b.b.C42317b c42317bM163201q = C40159b.m163178k().m163198n(new ConnectionPool(5, 30L, TimeUnit.SECONDS)).m163196l(new C38940a(userAgent)).m163201q(C39489a.m160291g(new Gson()));
        C40158a c40158a = null;
        if (isBeta) {
            c40160c = new C40160c();
        } else {
            c40160c = null;
        }
        C40159b.b.C42317b c42317bM163204t = c42317bM163201q.m163204t(c40160c);
        if (isBeta) {
            c40158a = new C40158a();
        }
        c42317bM163204t.m163203s(c40158a).m163200p(cxSignInterceptor).m163207w();
    }

    /* renamed from: p */
    public final void m420p(Context context) {
        C5665j.m18891k();
        C5689c c5689cM19005g = this.f293a.m19005g();
        if (this.f293a.m19009k().m19062f()) {
            C37324a.m153572f().m153587p(context, c5689cM19005g);
        }
        C40475j.m164554g().m164569r(context, c5689cM19005g);
        TencentFlowingTTS.m20164j().m20175o(c5689cM19005g);
    }

    /* renamed from: q */
    public void m421q() {
        C40475j.m164554g().m164571u();
    }

    /* renamed from: r */
    public void m422r() {
        C40475j.m164554g().m164573w(false);
    }

    /* renamed from: s */
    public void m423s() {
        m411f();
        m410d();
    }
}
