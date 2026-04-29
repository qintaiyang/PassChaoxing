package p032c8;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.coze.C5178f;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.C5398n;
import com.chaoxing.aicore.request.C5403s;
import java.util.ArrayList;
import java.util.List;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c8.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C2684b extends AbstractC2683a {

    /* renamed from: a */
    public final AiCozeConfig f2240a;

    @Override // p032c8.AbstractC2683a
    /* renamed from: d */
    public void mo2225d(AbstractC7384m abstractC7384m) {
        abstractC7384m.m24693f0(this.f2240a.getRobotId());
        abstractC7384m.m24672P(this.f2240a.getAppId());
        abstractC7384m.m24716r0(C5178f.m15852g().m15857h(this.f2240a.getRobotId()));
    }

    public C2684b(@NonNull AiCozeConfig aiCozeConfig) {
        this.f2240a = aiCozeConfig;
    }

    @Override // p032c8.AbstractC2683a
    /* renamed from: c */
    public void mo2224c(AbstractC7375d abstractC7375d, String str, List<AiAnalysisFile> list, RequestExtra requestExtra, AiPlatform aiPlatform) {
        String strM24661A = abstractC7375d.m24661A();
        if (!TextUtils.isEmpty(strM24661A) && !list.isEmpty()) {
            C5403s c5403s = new C5403s();
            c5403s.f15670c = this.f2240a;
            c5403s.f15673f = strM24661A;
            c5403s.f15675h.m19911f(requestExtra);
            c5403s.f15675h.mo19909d(RequestExtra.f15430h, new ArrayList(list));
            c5403s.f15677j = aiPlatform;
            C5398n.m16845Y().mo16520e(abstractC7375d, str, c5403s);
        }
    }

    @Override // p032c8.AbstractC2683a
    /* renamed from: e */
    public void mo2226e(AbstractC7375d abstractC7375d, String str, RequestExtra requestExtra, AiPlatform aiPlatform) {
        String strM24661A = abstractC7375d.m24661A();
        if (TextUtils.isEmpty(strM24661A)) {
            return;
        }
        C5403s c5403s = new C5403s();
        c5403s.f15670c = this.f2240a;
        c5403s.f15673f = strM24661A;
        c5403s.f15677j = aiPlatform;
        c5403s.f15675h.m19911f(requestExtra);
        C5398n.m16845Y().mo16520e(abstractC7375d, str, c5403s);
    }
}
