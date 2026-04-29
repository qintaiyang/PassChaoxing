package com.chaoxing.mobile.webapp.jsprotocal.user;

import android.app.Activity;
import com.chaoxing.mobile.login.RefreshDataEvent;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24070g0;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_REFRESH_CERTIFY_STATUS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23237q extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.q$a */
    public class a implements InterfaceC24070g0 {

        /* renamed from: a */
        public final /* synthetic */ int f85708a;

        public a(final int val$finalStatus) {
            this.f85708a = val$finalStatus;
        }

        @Override // com.chaoxing.study.account.InterfaceC24070g0
        /* renamed from: a */
        public boolean mo65079a(Account account) {
            account.setIsCertify(this.f85708a);
            return true;
        }
    }

    public C23237q(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        int iOptInt = 2;
        if (!C26117w.m106865q(value)) {
            try {
                iOptInt = new JSONObject(value).optInt("certifyStatus");
                AccountManager.m97946E().m98006X0(new a(iOptInt));
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        EventBus.getDefault().post(new RefreshDataEvent(iOptInt, value));
    }
}
