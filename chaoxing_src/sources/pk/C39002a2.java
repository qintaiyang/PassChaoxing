package pk;

import com.chaoxing.study.account.AccountManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pk.a2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C39002a2 {
    /* renamed from: a */
    public static int m159036a() {
        try {
            if (C39006b2.m159040a().m159045f()) {
                return Integer.parseInt(C39006b2.m159040a().m159041b().getWfwfid());
            }
            if (AccountManager.m97946E().m97999U().getWfwfid() <= 0) {
                return Integer.parseInt(AccountManager.m97946E().m97999U().getFid());
            }
            return (int) AccountManager.m97946E().m97999U().getWfwfid();
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }
}
