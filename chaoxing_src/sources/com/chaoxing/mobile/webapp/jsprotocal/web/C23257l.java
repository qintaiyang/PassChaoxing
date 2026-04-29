package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import com.chaoxing.mobile.webapp.InterfaceC23363v;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SWIPE_EXIT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23257l extends AbstractC22898a {
    public C23257l(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public void m93155G(String value) {
        if (!C26117w.m106867s(value)) {
            try {
                if (new JSONObject(value).optInt("forbiddenFlag", 0) == 1) {
                    InterfaceC23363v interfaceC23363v = this.f84537h;
                    if (interfaceC23363v != null) {
                        interfaceC23363v.mo93530U8(true);
                        return;
                    } else {
                        if (m91910k() != null) {
                            m91910k().mo93530U8(true);
                            return;
                        }
                        return;
                    }
                }
                InterfaceC23363v interfaceC23363v2 = this.f84537h;
                if (interfaceC23363v2 != null) {
                    interfaceC23363v2.mo93530U8(false);
                } else if (m91910k() != null) {
                    m91910k().mo93530U8(false);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m93155G(value);
    }
}
