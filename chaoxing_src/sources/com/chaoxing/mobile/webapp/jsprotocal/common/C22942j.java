package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import androidx.exifinterface.media.ExifInterface;
import com.chaoxing.mobile.webapp.InterfaceC23363v;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_FORCE_ORIENTATION")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22942j extends AbstractC22898a {
    public C22942j(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    private void m92151G(String value) {
        if (!C26117w.m106865q(value)) {
            try {
                int iOptInt = new JSONObject(value).optInt(ExifInterface.TAG_ORIENTATION, 0);
                InterfaceC23363v interfaceC23363v = this.f84537h;
                if (interfaceC23363v != null) {
                    interfaceC23363v.mo93518O7(iOptInt);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92151G(value);
    }
}
