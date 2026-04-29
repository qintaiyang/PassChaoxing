package com.chaoxing.mobile.webapp.jsprotocal.screencast;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SCREEN_CAST_STATUS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.screencast.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23192h extends AbstractC22898a {
    public C23192h(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    private void m92999G(String value) {
        try {
            int iM101129m = ClassCastScreenManager.m101093h().m101129m();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", iM101129m);
            m91917r(this.f84532c, jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92999G(value);
    }
}
