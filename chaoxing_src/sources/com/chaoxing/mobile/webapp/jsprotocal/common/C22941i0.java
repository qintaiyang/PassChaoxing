package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import android.text.TextUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_DISPLAY_MESSAGE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22941i0 extends AbstractC22898a {
    public C22941i0(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public void m92150G(String value) {
        if (!TextUtils.isEmpty(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                String strOptString = jSONObject.optString("message");
                int iOptInt = jSONObject.optInt("gravity", 0);
                if (!TextUtils.isEmpty(strOptString)) {
                    if (iOptInt == 1) {
                        C6518a.m23606k(m91909j(), strOptString).m23618n(17, 0, 0).m23623s();
                    } else {
                        C6518a.m23606k(m91909j(), strOptString).m23623s();
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92150G(value);
    }
}
