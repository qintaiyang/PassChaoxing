package p363u5;

import android.text.TextUtils;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.persistent.message.C5281m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7372a extends AbstractC7384m {
    public AbstractC7372a() {
        this.f22986c = C5281m.f15345a;
        String uid = AiAccountManager.m15657c().m15659d().getUid();
        this.f22987d = TextUtils.isEmpty(uid) ? C5281m.f15346b : uid;
    }
}
