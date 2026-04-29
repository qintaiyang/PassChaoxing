package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;
import org.json.JSONObject;
import p968ts.C40347a;
import p968ts.C40349c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_WEBSOCKET")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22988g extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C33960f.m137127c(value)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            if (jSONObject.has("socketControl") && jSONObject.optInt("socketControl") == 0) {
                C40347a.m163806c().m163813i();
                if (ClassCastScreenManager.m101093h().m101129m() == 0) {
                    C40349c.m163836b().m163844j(C8104e.m30969l().m30979m());
                    return;
                }
                return;
            }
            String strOptString = jSONObject.optString("teaUid");
            if (C33960f.m137127c(strOptString)) {
                return;
            }
            C40347a.m163806c().m163811g(strOptString);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C22988g(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
