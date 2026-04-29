package com.chaoxing.mobile.webapp.jsprotocal.media;

import android.app.Activity;
import com.chaoxing.mobile.live.C16651j3;
import com.chaoxing.mobile.live.LiveActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_LIVE_NATIVEUI")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23086h extends AbstractC22898a {

    /* renamed from: k */
    public Activity f85207k;

    /* renamed from: G */
    private void m92597G(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            C16651j3.m64723q(this.f85207k, jSONObject.optString(LiveActivity.f58543C), jSONObject.optString("source"), jSONObject.optString(LiveActivity.f58545E));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23086h(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85207k = activity;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92597G(value);
    }
}
