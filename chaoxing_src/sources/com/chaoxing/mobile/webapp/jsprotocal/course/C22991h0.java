package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import com.chaoxing.fanya.PPTActiveController;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_WEB_PPTLIFECYCLE_STATUS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22991h0 extends AbstractC22898a {
    public C22991h0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String str) {
        boolean zM25587f = PPTActiveController.m25585e().m25587f();
        String strM101131o = ClassCastScreenManager.m101093h().m101131o(this.f84530a);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("showStatus", zM25587f ? 1 : 0);
            jSONObject.put("data", strM101131o);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        m91916q(jSONObject.toString());
    }
}
