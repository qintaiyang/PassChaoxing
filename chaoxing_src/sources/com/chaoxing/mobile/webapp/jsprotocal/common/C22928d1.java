package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import android.text.TextUtils;
import com.chaoxing.mobile.webapp.ForceOprationMsgEvent;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SHOW_MESSAGE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.d1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22928d1 extends AbstractC22898a {
    public C22928d1(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        String strOptString;
        if (TextUtils.isEmpty(value)) {
            return;
        }
        try {
            strOptString = new JSONObject(value).optString("message");
        } catch (JSONException e11) {
            e11.printStackTrace();
            strOptString = "";
        }
        EventBus.getDefault().post(new ForceOprationMsgEvent(1, strOptString));
    }
}
