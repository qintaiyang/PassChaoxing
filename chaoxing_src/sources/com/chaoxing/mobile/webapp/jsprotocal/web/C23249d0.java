package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import com.chaoxing.mobile.webapp.InterfaceC23363v;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_MONITOR_TOP_VIEW")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23249d0 extends AbstractC22898a {
    public C23249d0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        InterfaceC23363v interfaceC23363v;
        if (!C26117w.m106865q(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                int iOptInt = jSONObject.optInt("enable", -1);
                long jOptLong = jSONObject.optLong("timeInternal", 30000L);
                if (iOptInt != -1 && (interfaceC23363v = this.f84537h) != null) {
                    interfaceC23363v.mo93504F8(iOptInt, jOptLong);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
