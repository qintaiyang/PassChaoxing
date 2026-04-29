package p062c8;

import androidx.annotation.NonNull;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import java.util.List;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c8.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC3149a {
    /* renamed from: c */
    public abstract void mo5298c(AbstractC40445d abstractC40445d, String str, List<AiAnalysisFile> list, RequestExtra requestExtra, AiPlatform aiPlatform);

    /* renamed from: e */
    public abstract void mo5300e(AbstractC40445d abstractC40445d, String str, RequestExtra requestExtra, AiPlatform aiPlatform);

    /* renamed from: a */
    public static C3150b m5294a(@NonNull AiCozeConfig aiCozeConfig) {
        return new C3150b(aiCozeConfig);
    }

    /* renamed from: b */
    public static C3151c m5295b(@NonNull LearningRobot learningRobot) {
        return new C3151c(learningRobot);
    }

    /* renamed from: f */
    public static C3152d m5296f(@NonNull AiRobotConfig aiRobotConfig) {
        return new C3152d(aiRobotConfig);
    }

    /* renamed from: j */
    public static C3153e m5297j() {
        return new C3153e();
    }

    /* renamed from: h */
    public void m5302h(String str, AiPlatform aiPlatform) {
        m5303i(str, new RequestExtra(), aiPlatform);
    }

    /* renamed from: g */
    public void m5301g(String str, @NonNull List<AiAnalysisFile> list, RequestExtra requestExtra, AiPlatform aiPlatform) {
        AbstractC40454m abstractC40454mM19396p;
        AbstractC40445d abstractC40445dM19398r = C5807m.m19398r(str);
        abstractC40445dM19398r.m164465c0(aiPlatform);
        mo5299d(abstractC40445dM19398r);
        MessageCenter.m19324q().m19327B(abstractC40445dM19398r);
        for (int i11 = 0; i11 < list.size(); i11++) {
            AiAnalysisFile aiAnalysisFile = list.get(i11);
            if (aiAnalysisFile.m18931e() == AnalysisFileType.image) {
                abstractC40454mM19396p = C5807m.m19397q(aiAnalysisFile.m18930d());
            } else if (aiAnalysisFile.m18931e() != AnalysisFileType.file && aiAnalysisFile.m18931e() != AnalysisFileType.cloud_file) {
                abstractC40454mM19396p = null;
            } else {
                abstractC40454mM19396p = C5807m.m19396p(aiAnalysisFile.m18929c());
            }
            if (abstractC40454mM19396p != null) {
                long j11 = (i11 + 1) * 10;
                abstractC40454mM19396p.m164454U(System.currentTimeMillis() + j11);
                abstractC40454mM19396p.m164492q0(System.currentTimeMillis() + j11);
                abstractC40454mM19396p.m164465c0(aiPlatform);
                mo5299d(abstractC40454mM19396p);
                MessageCenter.m19324q().m19327B(abstractC40454mM19396p);
            }
        }
        AbstractC40454m abstractC40454mM19395o = C5807m.m19395o();
        abstractC40454mM19395o.m164465c0(aiPlatform);
        mo5299d(abstractC40454mM19395o);
        MessageCenter.m19324q().m19327B(abstractC40454mM19395o);
        mo5298c(abstractC40445dM19398r, abstractC40454mM19395o.m164478j(), list, requestExtra, aiPlatform);
    }

    /* renamed from: i */
    public void m5303i(String str, RequestExtra requestExtra, AiPlatform aiPlatform) {
        C5993c.m20588a().mo4015g();
        AbstractC40445d abstractC40445dM19398r = C5807m.m19398r(str);
        abstractC40445dM19398r.m164465c0(aiPlatform);
        mo5299d(abstractC40445dM19398r);
        MessageCenter.m19324q().m19327B(abstractC40445dM19398r);
        AbstractC40454m abstractC40454mM19395o = C5807m.m19395o();
        abstractC40454mM19395o.m164465c0(aiPlatform);
        mo5299d(abstractC40454mM19395o);
        MessageCenter.m19324q().m19327B(abstractC40454mM19395o);
        mo5300e(abstractC40445dM19398r, abstractC40454mM19395o.m164478j(), requestExtra, aiPlatform);
    }

    /* renamed from: d */
    public void mo5299d(AbstractC40454m abstractC40454m) {
    }
}
