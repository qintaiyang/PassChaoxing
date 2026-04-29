package com.chaoxing.mobile.webapp.jsprotocal.user;

import android.app.Activity;
import com.chaoxing.mobile.study.account.C22081a;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_BIND_XUEHAO")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23221a extends AbstractC22898a {
    public C23221a(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public final void m93103G(String ignoreUrl, String bindUrl) {
        C22081a.m88006c(m91910k(), bindUrl, ignoreUrl);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            m93103G(jSONObject.optString("ignoreUrl"), jSONObject.optString("bindUrl"));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
