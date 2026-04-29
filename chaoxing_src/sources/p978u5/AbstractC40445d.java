package p978u5;

import android.text.TextUtils;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.persistent.message.C5807m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC40445d extends AbstractC40454m {

    /* renamed from: I */
    public String f147650I;

    /* renamed from: J */
    public boolean f147651J;

    /* renamed from: K */
    public boolean f147652K;

    /* renamed from: A0 */
    public void m164389A0(String question) {
        this.f147650I = question;
    }

    /* renamed from: B0 */
    public void m164390B0(boolean relWithPre) {
        this.f147651J = relWithPre;
    }

    /* renamed from: w0 */
    public String mo164391w0() {
        return TextUtils.isEmpty(this.f147650I) ? "" : this.f147650I;
    }

    /* renamed from: x0 */
    public boolean m164392x0() {
        return this.f147652K;
    }

    /* renamed from: y0 */
    public boolean m164393y0() {
        return this.f147651J;
    }

    /* renamed from: z0 */
    public void m164394z0(boolean json) {
        this.f147652K = json;
    }

    public AbstractC40445d() {
        String uid = AiAccountManager.m18917c().m18919d().getUid();
        this.f147685c = TextUtils.isEmpty(uid) ? "guest" : uid;
        this.f147686d = C5807m.f17072a;
    }
}
