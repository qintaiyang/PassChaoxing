package p661ip;

import ae.C0133a;
import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Recommend;
import com.chaoxing.study.account.model.UserConfig;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_GET_RECOMMEND_CONFIG")
/* renamed from: ip.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34948a extends AbstractC22898a {
    /* renamed from: G */
    public final void m138816G(boolean z11) {
        try {
            UserConfig userConfig = new UserConfig();
            Recommend recommend = new Recommend();
            recommend.setAll(z11 ? 1 : 0);
            userConfig.setRecommend(recommend);
            m91916q(C0133a.m642g(userConfig));
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public C34948a(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        String strM642g;
        if (AccountManager.m97946E().m98012c0()) {
            m138816G(false);
            return;
        }
        UserConfig userConfig = AccountManager.m97946E().m97969F().getUserConfig();
        if (userConfig != null) {
            try {
                strM642g = C0133a.m642g(userConfig);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } else {
            strM642g = null;
        }
        if (C33960f.m137139o(strM642g)) {
            m91916q(strM642g);
        } else {
            m138816G(true);
        }
    }
}
