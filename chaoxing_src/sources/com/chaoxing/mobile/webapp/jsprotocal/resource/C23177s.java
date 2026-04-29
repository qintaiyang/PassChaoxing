package com.chaoxing.mobile.webapp.jsprotocal.resource;

import android.app.Activity;
import android.content.Context;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.C21267t;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_RES_RECENTLY")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.resource.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23177s extends AbstractC22898a {

    /* renamed from: k */
    public Context f85564k;

    public C23177s(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85564k = activity.getApplicationContext();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!C26117w.m106867s(value)) {
            try {
                Resource resourceM83997d = C21267t.m83997d(new JSONObject(value));
                if (resourceM83997d != null) {
                    int iM83846c = C21234p.m83846c(this.f85564k, resourceM83997d);
                    JSONObject jSONObject = new JSONObject(value);
                    jSONObject.put("status", iM83846c);
                    m91916q(jSONObject.toString());
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
