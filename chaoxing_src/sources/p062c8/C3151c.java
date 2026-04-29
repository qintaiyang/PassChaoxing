package p062c8;

import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.C5927q;
import com.chaoxing.aicore.request.C5929s;
import java.util.List;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c8.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3151c extends AbstractC3149a {

    /* renamed from: a */
    public final LearningRobot f3780a;

    @Override // p062c8.AbstractC3149a
    /* renamed from: d */
    public void mo5299d(AbstractC40454m abstractC40454m) {
        LearningRobot learningRobot = this.f3780a;
        if (learningRobot != null) {
            abstractC40454m.m164471f0(learningRobot.getRobotId());
        }
    }

    @Override // p062c8.AbstractC3149a
    /* renamed from: e */
    public void mo5300e(AbstractC40445d abstractC40445d, String str, RequestExtra requestExtra, AiPlatform aiPlatform) {
        C5929s c5929s = new C5929s();
        c5929s.f17399e = this.f3780a;
        c5929s.f17404j = aiPlatform;
        c5929s.f17402h.m134990f(requestExtra);
        C5927q.m20121Q().mo4551e(abstractC40445d, str, c5929s);
    }

    public C3151c(LearningRobot learningRobot) {
        this.f3780a = learningRobot;
    }

    @Override // p062c8.AbstractC3149a
    /* renamed from: c */
    public void mo5298c(AbstractC40445d abstractC40445d, String str, List<AiAnalysisFile> list, RequestExtra requestExtra, AiPlatform aiPlatform) {
        if (list.isEmpty()) {
            return;
        }
        C5929s c5929s = new C5929s();
        c5929s.f17399e = this.f3780a;
        c5929s.f17404j = aiPlatform;
        c5929s.f17402h.m134990f(requestExtra);
        C5927q.m20121Q().mo4551e(abstractC40445d, str, c5929s);
    }
}
