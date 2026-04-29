package com.chaoxing.mobile.webapp.jsprotocal.subject;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.ReadSubjectController;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_FLOAT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.subject.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23219j extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("specialImageUrl");
            String strOptString2 = jSONObject.optString("specialUrl");
            boolean zOptBoolean = jSONObject.optBoolean("folatValue", false);
            ReadSubjectController.m91829n(this.f84530a, strOptString, strOptString2, zOptBoolean);
            if (zOptBoolean) {
                return;
            }
            ReadSubjectController.m91825h().m91830g();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C23219j(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
    }
}
