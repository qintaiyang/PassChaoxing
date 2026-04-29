package com.chaoxing.mobile.webapp.jsprotocal.screencast;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SCREEN_CAST_EVENT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.screencast.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23190f extends AbstractC22898a {

    /* renamed from: k */
    public int f85593k;

    /* renamed from: G */
    public final void m92996G(String type) {
        try {
            JSONObject jSONObject = new JSONObject(type);
            int iOptInt = jSONObject.optInt("resType", -1);
            if (iOptInt != 3 || iOptInt != 4) {
                this.f85593k = iOptInt;
            }
            int iOptInt2 = jSONObject.optInt("opt", -1);
            int iOptInt3 = jSONObject.optInt("openModel", 0);
            String strOptString = jSONObject.optString("url");
            ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
            if (iOptInt2 != -1) {
                if (iOptInt2 == 0) {
                    classCastScreenManagerM101093h.m101140x(iOptInt);
                } else {
                    if (this.f84535f.getScreenCastEnable() == 1) {
                        return;
                    }
                    if (iOptInt3 == 1) {
                        classCastScreenManagerM101093h.m101107L(strOptString, iOptInt, true);
                    } else {
                        classCastScreenManagerM101093h.m101106K(strOptString, iOptInt);
                    }
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23190f(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85593k = -1;
    }

    /* renamed from: H */
    private void m92995H(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        m92996G(value);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        try {
            ClassCastScreenManager.m101093h().m101140x(this.f85593k);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        super.destory();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92995H(value);
    }
}
