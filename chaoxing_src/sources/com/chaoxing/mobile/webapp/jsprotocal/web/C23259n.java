package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import android.view.WindowManager;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CUSTOM_STATUSBAR")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23259n extends AbstractC22898a {
    /* renamed from: G */
    public void m93156G(String value) {
        try {
            int iOptInt = new JSONObject(value).optInt("hidden", 0);
            WindowManager.LayoutParams attributes = m91909j().getWindow().getAttributes();
            if (iOptInt == 1) {
                attributes.flags |= 1024;
                m91909j().getWindow().setAttributes(attributes);
            } else {
                attributes.flags &= -1025;
                m91909j().getWindow().setAttributes(attributes);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C23259n(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        WindowManager.LayoutParams attributes = m91909j().getWindow().getAttributes();
        attributes.flags &= -1025;
        m91909j().getWindow().setAttributes(attributes);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m93156G(value);
    }
}
