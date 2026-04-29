package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONException;
import org.json.JSONObject;
import p995up.C40551a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_ACCESSIBILITY_STATUS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22946l extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String str) throws RuntimeException {
        boolean zM164958a = C40551a.m164958a(this.f84530a);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isSpokenActive", zM164958a ? 1 : 0);
            m91916q(jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C22946l(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
