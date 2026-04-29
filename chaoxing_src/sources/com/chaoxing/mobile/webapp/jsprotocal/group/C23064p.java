package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.app.Activity;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_GROUPRES")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23064p extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString("Groupbbsid");
            C14125v.m54299n(this.f84530a, jSONObject.optString("GroupId"), strOptString, 0, 0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23064p(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
