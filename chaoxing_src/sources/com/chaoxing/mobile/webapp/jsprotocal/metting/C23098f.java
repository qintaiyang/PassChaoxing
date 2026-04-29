package com.chaoxing.mobile.webapp.jsprotocal.metting;

import android.app.Activity;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;
import p584ft.C33147g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_GET_KETANGDATA_RESULT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.metting.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23098f extends AbstractC22898a {

    /* renamed from: k */
    public static final String f85229k = "ClientMeetingInfoJsExecutor";

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C33147g.m134601b(1000L)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            String strM41976T4 = LessonOnlineManager.m41729V3().m41976T4();
            String strM42239x4 = LessonOnlineManager.m41729V3().m42239x4();
            jSONObject2.put("uuid", strM41976T4);
            jSONObject2.put("qrcode", strM42239x4);
            jSONObject.put("meetData", jSONObject2);
            m91916q(jSONObject.toString());
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z(f85229k, e11);
        }
    }

    public C23098f(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
