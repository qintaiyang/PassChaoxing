package com.chaoxing.mobile.webapp.jsprotocal.login;

import android.app.Activity;
import android.content.Intent;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.activity.PrivacyPolicyHelper;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_LOGOUT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.login.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23076d extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.login.d$a */
    public class a extends C24062c0 {
        public a() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
            Intent intent = new Intent(C23076d.this.m91909j(), (Class<?>) MainTabActivity.class);
            intent.putExtra(MainTabActivity.f60732Q, true);
            intent.setFlags(67108864);
            intent.addFlags(536870912);
            C23076d.this.m91909j().startActivities(new Intent[]{intent, AccountManager.m97946E().m97995S()});
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C23076d(Activity activity, WebClient webClient) {
        super(activity, webClient);
        AccountManager.m97946E().m98021l((LifecycleOwner) activity, new a());
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        PrivacyPolicyHelper.m31546c(C8104e.m30969l().m30979m());
        AccountManager.m97946E().m98044x0();
    }
}
