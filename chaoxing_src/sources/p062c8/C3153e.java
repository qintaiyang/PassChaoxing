package p062c8;

import android.text.TextUtils;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.platform.star.session.AiSession;
import com.chaoxing.aicore.platform.star.session.C5869a;
import com.chaoxing.aicore.platform.star.session.C5871c;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.C5928r;
import com.chaoxing.aicore.request.C5929s;
import com.chaoxing.aicore.request.agent.HuoshanRequester;
import java.util.ArrayList;
import java.util.List;
import p006a5.C0091a;
import p006a5.C0092b;
import p006a5.C0094d;
import p777n5.C37876b;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;
import p978u5.C40461t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c8.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3153e extends AbstractC3149a {

    /* renamed from: a */
    public String f3782a;

    @Override // p062c8.AbstractC3149a
    /* renamed from: c */
    public void mo5298c(AbstractC40445d abstractC40445d, String str, List<AiAnalysisFile> list, RequestExtra requestExtra, AiPlatform aiPlatform) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (list.get(0).m18931e() == AnalysisFileType.image) {
            C5929s c5929s = new C5929s();
            c5929s.f17402h.m134990f(requestExtra);
            c5929s.f17402h.mo134988d(RequestExtra.f17157h, new ArrayList(list));
            HuoshanRequester.m19817u().mo4551e(abstractC40445d, str, c5929s);
            return;
        }
        AiSession aiSessionM19661h = C5869a.m19661h(1);
        aiSessionM19661h.setSessionId(this.f3782a);
        C5871c.m19678o(aiSessionM19661h);
        C5929s c5929s2 = new C5929s();
        c5929s2.f17400f = aiSessionM19661h.getSessionId();
        c5929s2.f17402h.m134990f(requestExtra);
        c5929s2.f17402h.mo134988d(RequestExtra.f17157h, new ArrayList(list));
        C5928r.m20149b().m20152d(abstractC40445d, str, c5929s2);
        C0091a.m361j(C0092b.m378f().m385g());
    }

    @Override // p062c8.AbstractC3149a
    /* renamed from: d */
    public void mo5299d(AbstractC40454m abstractC40454m) {
        if (TextUtils.isEmpty(this.f3782a)) {
            return;
        }
        abstractC40454m.m164494r0(this.f3782a);
    }

    /* renamed from: k */
    public final boolean m5304k(String str, String str2) {
        if (!TextUtils.equals(str2, "小星小星")) {
            return false;
        }
        C40461t c40461tM19394n = C5807m.m19394n(C37876b.m155859d());
        c40461tM19394n.m164458Y(str);
        MessageExtra messageExtra = new MessageExtra();
        messageExtra.setDislike(0);
        c40461tM19394n.m164457X(messageExtra);
        c40461tM19394n.m164454U(System.currentTimeMillis() + 100);
        c40461tM19394n.m164492q0(System.currentTimeMillis() + 100);
        MessageCenter.m19324q().m19339w(c40461tM19394n, new MessageSetting(400L));
        return true;
    }

    /* renamed from: l */
    public C3153e m5305l(String str) {
        this.f3782a = str;
        return this;
    }

    @Override // p062c8.AbstractC3149a
    /* renamed from: e */
    public void mo5300e(AbstractC40445d abstractC40445d, String str, RequestExtra requestExtra, AiPlatform aiPlatform) {
        if (m5304k(str, abstractC40445d.mo164391w0())) {
            return;
        }
        C5929s c5929s = new C5929s();
        c5929s.f17402h.m134990f(requestExtra);
        C0094d.m406i().m417m(abstractC40445d, str, c5929s);
        C0091a.m364m(C0092b.m378f().m385g());
    }
}
