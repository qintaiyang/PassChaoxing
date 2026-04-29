package com.chaoxing.mobile.webapp.jsprotocal.user;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_ABOUTUSER")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23232l extends AbstractC22898a {
    public C23232l(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            int iOptInt = jSONObject.optInt("puid");
            jSONObject.optString("realname");
            jSONObject.optInt("sex");
            this.f84530a.startActivity(C24702w.m101054a(m91910k().getContext(), iOptInt + ""));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
