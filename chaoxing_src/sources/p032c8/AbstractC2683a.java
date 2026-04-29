package p032c8;

import androidx.annotation.NonNull;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aivoiceui.p176ui.C5467c;
import java.util.List;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c8.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC2683a {
    /* renamed from: c */
    public abstract void mo2224c(AbstractC7375d abstractC7375d, String str, List<AiAnalysisFile> list, RequestExtra requestExtra, AiPlatform aiPlatform);

    /* renamed from: e */
    public abstract void mo2226e(AbstractC7375d abstractC7375d, String str, RequestExtra requestExtra, AiPlatform aiPlatform);

    /* renamed from: a */
    public static C2684b m2220a(@NonNull AiCozeConfig aiCozeConfig) {
        return new C2684b(aiCozeConfig);
    }

    /* renamed from: b */
    public static C2685c m2221b(@NonNull LearningRobot learningRobot) {
        return new C2685c(learningRobot);
    }

    /* renamed from: f */
    public static C2686d m2222f(@NonNull AiRobotConfig aiRobotConfig) {
        return new C2686d(aiRobotConfig);
    }

    /* renamed from: j */
    public static C2687e m2223j() {
        return new C2687e();
    }

    /* renamed from: h */
    public void m2228h(String str, AiPlatform aiPlatform) {
        m2229i(str, new RequestExtra(), aiPlatform);
    }

    /* renamed from: g */
    public void m2227g(String str, @NonNull List<AiAnalysisFile> list, RequestExtra requestExtra, AiPlatform aiPlatform) {
        AbstractC7384m abstractC7384mM16136p;
        AbstractC7375d abstractC7375dM16138r = C5281m.m16138r(str);
        abstractC7375dM16138r.m24687c0(aiPlatform);
        mo2225d(abstractC7375dM16138r);
        MessageCenter.m16064q().m16067B(abstractC7375dM16138r);
        for (int i9 = 0; i9 < list.size(); i9++) {
            AiAnalysisFile aiAnalysisFile = list.get(i9);
            if (aiAnalysisFile.m15671e() == AnalysisFileType.image) {
                abstractC7384mM16136p = C5281m.m16137q(aiAnalysisFile.m15670d());
            } else if (aiAnalysisFile.m15671e() != AnalysisFileType.file && aiAnalysisFile.m15671e() != AnalysisFileType.cloud_file) {
                abstractC7384mM16136p = null;
            } else {
                abstractC7384mM16136p = C5281m.m16136p(aiAnalysisFile.m15669c());
            }
            if (abstractC7384mM16136p != null) {
                long j9 = (i9 + 1) * 10;
                abstractC7384mM16136p.m24676U(System.currentTimeMillis() + j9);
                abstractC7384mM16136p.m24714q0(System.currentTimeMillis() + j9);
                abstractC7384mM16136p.m24687c0(aiPlatform);
                mo2225d(abstractC7384mM16136p);
                MessageCenter.m16064q().m16067B(abstractC7384mM16136p);
            }
        }
        AbstractC7384m abstractC7384mM16135o = C5281m.m16135o();
        abstractC7384mM16135o.m24687c0(aiPlatform);
        mo2225d(abstractC7384mM16135o);
        MessageCenter.m16064q().m16067B(abstractC7384mM16135o);
        mo2224c(abstractC7375dM16138r, abstractC7384mM16135o.m24700j(), list, requestExtra, aiPlatform);
    }

    /* renamed from: i */
    public void m2229i(String str, RequestExtra requestExtra, AiPlatform aiPlatform) {
        C5467c.m17329a().mo1978g();
        AbstractC7375d abstractC7375dM16138r = C5281m.m16138r(str);
        abstractC7375dM16138r.m24687c0(aiPlatform);
        mo2225d(abstractC7375dM16138r);
        MessageCenter.m16064q().m16067B(abstractC7375dM16138r);
        AbstractC7384m abstractC7384mM16135o = C5281m.m16135o();
        abstractC7384mM16135o.m24687c0(aiPlatform);
        mo2225d(abstractC7384mM16135o);
        MessageCenter.m16064q().m16067B(abstractC7384mM16135o);
        mo2226e(abstractC7375dM16138r, abstractC7384mM16135o.m24700j(), requestExtra, aiPlatform);
    }

    /* renamed from: d */
    public void mo2225d(AbstractC7384m abstractC7384m) {
    }
}
