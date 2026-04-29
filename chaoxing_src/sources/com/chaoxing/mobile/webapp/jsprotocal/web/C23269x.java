package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_VOLUME_CONTROL")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23269x extends AbstractC22898a {
    /* renamed from: G */
    private void m93226G(String value) {
        try {
            int iOptInt = new JSONObject(value).optInt("enable");
            WebViewerParams webViewerParams = this.f84535f;
            if (webViewerParams != null) {
                webViewerParams.setVolumeEnable(iOptInt);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23269x(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m93226G(value);
    }
}
