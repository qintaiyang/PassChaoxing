package com.chaoxing.mobile.webapp.jsprotocal.metting;

import android.app.Activity;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONException;
import org.json.JSONObject;
import p584ft.C33147g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_GET_CXMEETING_MESSAGE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.metting.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23093a extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C33147g.m134601b(1000L)) {
            return;
        }
        if (!LessonOnlineManager.m41732W3(this.f84530a).m42142m5()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("uuid", "");
                jSONObject.put("qrcode", "");
                jSONObject.put("classId", "");
                jSONObject.put("courseId", "");
                m91916q(jSONObject.toString());
                return;
            } catch (JSONException e11) {
                throw new RuntimeException(e11);
            }
        }
        String strM42184r3 = LessonOnlineManager.m41732W3(this.f84530a).m42184r3();
        String strM42229w3 = LessonOnlineManager.m41732W3(this.f84530a).m42229w3();
        String strM42149n3 = LessonOnlineManager.m41732W3(this.f84530a).m42149n3();
        String strM41976T4 = LessonOnlineManager.m41732W3(this.f84530a).m41976T4();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("uuid", strM41976T4);
            jSONObject2.put("qrcode", strM42149n3);
            jSONObject2.put("classId", strM42184r3);
            jSONObject2.put("courseId", strM42229w3);
            m91916q(jSONObject2.toString());
        } catch (JSONException e12) {
            throw new RuntimeException(e12);
        }
    }

    public C23093a(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
