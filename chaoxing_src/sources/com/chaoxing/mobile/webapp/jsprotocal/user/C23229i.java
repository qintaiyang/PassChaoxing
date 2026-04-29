package com.chaoxing.mobile.webapp.jsprotocal.user;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_GET_FRIEND_INFO")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.user.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23229i extends AbstractC22898a {

    /* renamed from: l */
    public static final int f85704l = 36995;

    /* renamed from: k */
    public C24207u f85705k;

    public C23229i(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85705k = C24207u.m98746M(activity);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        if (!TextUtils.isEmpty(value)) {
            try {
                String strOptString = new JSONObject(value).optString("puid");
                if (!TextUtils.isEmpty(strOptString)) {
                    int iM98820h0 = this.f85705k.m98820h0(strOptString);
                    int i11 = 1;
                    if (iM98820h0 != 1 && iM98820h0 != 2) {
                        i11 = 0;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", i11);
                    this.f84533d.m106555y(this.f84532c, jSONObject.toString());
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
    }
}
