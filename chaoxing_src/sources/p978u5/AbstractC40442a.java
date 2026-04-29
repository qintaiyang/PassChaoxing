package p978u5;

import android.text.TextUtils;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.persistent.message.C5807m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC40442a extends AbstractC40454m {
    public AbstractC40442a() {
        this.f147685c = C5807m.f17072a;
        String uid = AiAccountManager.m18917c().m18919d().getUid();
        this.f147686d = TextUtils.isEmpty(uid) ? "guest" : uid;
    }
}
