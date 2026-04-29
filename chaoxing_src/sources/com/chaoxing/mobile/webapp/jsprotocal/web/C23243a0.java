package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import com.chaoxing.mobile.webapp.InterfaceC23363v;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_TOOLBAR_TITLE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23243a0 extends AbstractC22898a {
    public C23243a0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public final void m93146G(String title) {
        InterfaceC23363v interfaceC23363v;
        if (!C26117w.m106867s(title) && (interfaceC23363v = this.f84537h) != null) {
            interfaceC23363v.mo93549d4(title);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            m93146G(new JSONObject(value).optString("webTitle"));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
