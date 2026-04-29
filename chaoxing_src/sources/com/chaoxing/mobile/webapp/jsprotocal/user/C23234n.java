package com.chaoxing.mobile.webapp.jsprotocal.user;

import android.app.Activity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attention.p216ui.SelfActionFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_ABOUTUSER_USAGELOG")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23234n extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            int iOptInt = jSONObject.optInt("puid");
            int iOptInt2 = jSONObject.optInt("sex");
            String puid = AccountManager.m97946E().m97969F().getPuid();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(iOptInt);
            sb2.append("");
            String string = C26117w.m106852d(puid, sb2.toString()) ? this.f84530a.getString(C8207R.string.something_xuexitong_myAction) : iOptInt2 == 0 ? this.f84530a.getString(C8207R.string.something_xuexitong_herAction) : iOptInt2 == 1 ? this.f84530a.getString(C8207R.string.something_xuexitong_hisAction) : this.f84530a.getString(C8207R.string.something_xuexitong_taAction);
            SelfActionFragment.m32151r9(this.f84530a, string, null, iOptInt + "");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23234n(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
