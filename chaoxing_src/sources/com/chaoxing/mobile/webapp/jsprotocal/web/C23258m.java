package com.chaoxing.mobile.webapp.jsprotocal.web;

import android.app.Activity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_REFRESH_STATUS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.web.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23258m extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        try {
            int iOptInt = new JSONObject(value).optInt("status");
            if (iOptInt == 1) {
                WebViewerUtil.m93623c().m93629h(iOptInt);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23258m(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
