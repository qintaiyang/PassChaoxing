package com.chaoxing.mobile.webapp.jsprotocal.screencast;

import android.app.Activity;
import com.chaoxing.mobile.course.screenRecorder.C11621e;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import ie.C33960f;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SCREEN_RECORDER_STATUS")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.screencast.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23197m extends AbstractC22898a {
    public C23197m(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (C33960f.m137127c(value)) {
            return;
        }
        try {
            C11621e.m44782z().m44795M(new JSONObject(value).optInt("showFloatWindow", -1));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
