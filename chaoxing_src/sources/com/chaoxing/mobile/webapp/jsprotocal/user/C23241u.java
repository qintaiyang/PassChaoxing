package com.chaoxing.mobile.webapp.jsprotocal.user;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_USERINFO")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23241u extends AbstractC22898a {
    public C23241u(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String str) {
        if (C26117w.m106865q(str) || AccountManager.m97946E().m98012c0()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("passportID");
            String strOptString2 = jSONObject.optString("source");
            String strOptString3 = jSONObject.optString("UserID");
            if (C26117w.m106865q(strOptString) && C26117w.m106865q(strOptString3)) {
                C6518a.m23606k(this.f84530a, "puid和uid不能同时为空").m23623s();
                return;
            }
            Intent intentM101055b = C24702w.m101055b(m91910k().getContext(), strOptString, strOptString3);
            intentM101055b.putExtra("puid", strOptString);
            intentM101055b.putExtra("uid", strOptString3);
            intentM101055b.putExtra("showUnit", C26117w.m106852d(strOptString2, "zhuanti") ? 1 : 0);
            m91910k().startActivity(intentM101055b);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
