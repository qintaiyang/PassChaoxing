package p062c8;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.coze.C5704f;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.C5924n;
import com.chaoxing.aicore.request.C5929s;
import java.util.ArrayList;
import java.util.List;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c8.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3150b extends AbstractC3149a {

    /* renamed from: a */
    public final AiCozeConfig f3779a;

    @Override // p062c8.AbstractC3149a
    /* renamed from: d */
    public void mo5299d(AbstractC40454m abstractC40454m) {
        abstractC40454m.m164471f0(this.f3779a.getRobotId());
        abstractC40454m.m164450P(this.f3779a.getAppId());
        abstractC40454m.m164494r0(C5704f.m19112g().m19117h(this.f3779a.getRobotId()));
    }

    public C3150b(@NonNull AiCozeConfig aiCozeConfig) {
        this.f3779a = aiCozeConfig;
    }

    @Override // p062c8.AbstractC3149a
    /* renamed from: c */
    public void mo5298c(AbstractC40445d abstractC40445d, String str, List<AiAnalysisFile> list, RequestExtra requestExtra, AiPlatform aiPlatform) {
        String strM164439A = abstractC40445d.m164439A();
        if (!TextUtils.isEmpty(strM164439A) && !list.isEmpty()) {
            C5929s c5929s = new C5929s();
            c5929s.f17397c = this.f3779a;
            c5929s.f17400f = strM164439A;
            c5929s.f17402h.m134990f(requestExtra);
            c5929s.f17402h.mo134988d(RequestExtra.f17157h, new ArrayList(list));
            c5929s.f17404j = aiPlatform;
            C5924n.m20104Y().mo4551e(abstractC40445d, str, c5929s);
        }
    }

    @Override // p062c8.AbstractC3149a
    /* renamed from: e */
    public void mo5300e(AbstractC40445d abstractC40445d, String str, RequestExtra requestExtra, AiPlatform aiPlatform) {
        String strM164439A = abstractC40445d.m164439A();
        if (TextUtils.isEmpty(strM164439A)) {
            return;
        }
        C5929s c5929s = new C5929s();
        c5929s.f17397c = this.f3779a;
        c5929s.f17400f = strM164439A;
        c5929s.f17404j = aiPlatform;
        c5929s.f17402h.m134990f(requestExtra);
        C5924n.m20104Y().mo4551e(abstractC40445d, str, c5929s);
    }
}
