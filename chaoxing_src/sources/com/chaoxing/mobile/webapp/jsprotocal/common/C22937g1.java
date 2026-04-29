package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_STATUS_BAR_HEIGHT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.g1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22937g1 extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        int iM23599d = C6515e.m23599d(this.f84530a);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("statusBarHeight", C6514d.m23593b(this.f84530a, iM23599d));
            m91916q(jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C22937g1(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
