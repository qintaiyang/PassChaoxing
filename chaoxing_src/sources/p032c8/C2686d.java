package p032c8;

import a5.a;
import a5.b;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.C5380f;
import com.chaoxing.aicore.request.C5403s;
import java.util.List;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c8.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C2686d extends AbstractC2683a {

    /* renamed from: a */
    public final AiRobotConfig f2242a;

    @Override // p032c8.AbstractC2683a
    /* renamed from: d */
    public void mo2225d(AbstractC7384m abstractC7384m) {
        abstractC7384m.m24693f0(this.f2242a.getRobotId());
    }

    @Override // p032c8.AbstractC2683a
    /* renamed from: e */
    public void mo2226e(AbstractC7375d abstractC7375d, String str, RequestExtra requestExtra, AiPlatform aiPlatform) {
        C5403s c5403s = new C5403s();
        c5403s.f15669b = this.f2242a;
        c5403s.f15677j = aiPlatform;
        c5403s.f15675h.m19911f(requestExtra);
        C5380f.m16717r().mo16520e(abstractC7375d, str, c5403s);
        a.m(b.f().g());
    }

    public C2686d(@NonNull AiRobotConfig aiRobotConfig) {
        this.f2242a = aiRobotConfig;
    }

    @Override // p032c8.AbstractC2683a
    /* renamed from: c */
    public void mo2224c(AbstractC7375d abstractC7375d, String str, List<AiAnalysisFile> list, RequestExtra requestExtra, AiPlatform aiPlatform) {
    }
}
