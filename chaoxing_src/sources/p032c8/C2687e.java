package p032c8;

import a5.a;
import a5.b;
import a5.d;
import android.text.TextUtils;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.platform.star.session.AiSession;
import com.chaoxing.aicore.platform.star.session.C5343a;
import com.chaoxing.aicore.platform.star.session.C5345c;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.C5402r;
import com.chaoxing.aicore.request.C5403s;
import com.chaoxing.aicore.request.agent.HuoshanRequester;
import java.util.ArrayList;
import java.util.List;
import p287n5.C6291b;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;
import p363u5.C7391t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c8.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C2687e extends AbstractC2683a {

    /* renamed from: a */
    public String f2243a;

    @Override // p032c8.AbstractC2683a
    /* renamed from: c */
    public void mo2224c(AbstractC7375d abstractC7375d, String str, List<AiAnalysisFile> list, RequestExtra requestExtra, AiPlatform aiPlatform) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (list.get(0).m15671e() == AnalysisFileType.image) {
            C5403s c5403s = new C5403s();
            c5403s.f15675h.m19911f(requestExtra);
            c5403s.f15675h.mo19909d(RequestExtra.f15430h, new ArrayList(list));
            HuoshanRequester.m16558u().mo16520e(abstractC7375d, str, c5403s);
            return;
        }
        AiSession aiSessionM16401h = C5343a.m16401h(1);
        aiSessionM16401h.setSessionId(this.f2243a);
        C5345c.m16418o(aiSessionM16401h);
        C5403s c5403s2 = new C5403s();
        c5403s2.f15673f = aiSessionM16401h.getSessionId();
        c5403s2.f15675h.m19911f(requestExtra);
        c5403s2.f15675h.mo19909d(RequestExtra.f15430h, new ArrayList(list));
        C5402r.m16890b().m16893d(abstractC7375d, str, c5403s2);
        a.j(b.f().g());
    }

    @Override // p032c8.AbstractC2683a
    /* renamed from: d */
    public void mo2225d(AbstractC7384m abstractC7384m) {
        if (TextUtils.isEmpty(this.f2243a)) {
            return;
        }
        abstractC7384m.m24716r0(this.f2243a);
    }

    /* renamed from: k */
    public final boolean m2230k(String str, String str2) {
        if (!TextUtils.equals(str2, "小星小星")) {
            return false;
        }
        C7391t c7391tM16134n = C5281m.m16134n(C6291b.m20997d());
        c7391tM16134n.m24680Y(str);
        MessageExtra messageExtra = new MessageExtra();
        messageExtra.setDislike(0);
        c7391tM16134n.m24679X(messageExtra);
        c7391tM16134n.m24676U(System.currentTimeMillis() + 100);
        c7391tM16134n.m24714q0(System.currentTimeMillis() + 100);
        MessageCenter.m16064q().m16079w(c7391tM16134n, new MessageSetting(400L));
        return true;
    }

    /* renamed from: l */
    public C2687e m2231l(String str) {
        this.f2243a = str;
        return this;
    }

    @Override // p032c8.AbstractC2683a
    /* renamed from: e */
    public void mo2226e(AbstractC7375d abstractC7375d, String str, RequestExtra requestExtra, AiPlatform aiPlatform) {
        if (m2230k(str, abstractC7375d.mo24613w0())) {
            return;
        }
        C5403s c5403s = new C5403s();
        c5403s.f15675h.m19911f(requestExtra);
        d.i().m(abstractC7375d, str, c5403s);
        a.m(b.f().g());
    }
}
