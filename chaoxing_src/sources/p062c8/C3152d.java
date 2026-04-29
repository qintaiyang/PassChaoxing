package p062c8;

import androidx.annotation.NonNull;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.C5906f;
import com.chaoxing.aicore.request.C5929s;
import java.util.List;
import p006a5.C0091a;
import p006a5.C0092b;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c8.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3152d extends AbstractC3149a {

    /* renamed from: a */
    public final AiRobotConfig f3781a;

    @Override // p062c8.AbstractC3149a
    /* renamed from: d */
    public void mo5299d(AbstractC40454m abstractC40454m) {
        abstractC40454m.m164471f0(this.f3781a.getRobotId());
    }

    @Override // p062c8.AbstractC3149a
    /* renamed from: e */
    public void mo5300e(AbstractC40445d abstractC40445d, String str, RequestExtra requestExtra, AiPlatform aiPlatform) {
        C5929s c5929s = new C5929s();
        c5929s.f17396b = this.f3781a;
        c5929s.f17404j = aiPlatform;
        c5929s.f17402h.m134990f(requestExtra);
        C5906f.m19976r().mo4551e(abstractC40445d, str, c5929s);
        C0091a.m364m(C0092b.m378f().m385g());
    }

    public C3152d(@NonNull AiRobotConfig aiRobotConfig) {
        this.f3781a = aiRobotConfig;
    }

    @Override // p062c8.AbstractC3149a
    /* renamed from: c */
    public void mo5298c(AbstractC40445d abstractC40445d, String str, List<AiAnalysisFile> list, RequestExtra requestExtra, AiPlatform aiPlatform) {
    }
}
