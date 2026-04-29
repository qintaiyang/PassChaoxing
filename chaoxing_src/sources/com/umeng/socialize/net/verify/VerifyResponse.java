package com.umeng.socialize.net.verify;

import com.umeng.socialize.net.base.SocializeReseponse;
import com.umeng.socialize.utils.SLog;
import com.umeng.socialize.utils.UmengText;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class VerifyResponse extends SocializeReseponse {

    /* renamed from: a */
    private int f120833a;

    /* renamed from: b */
    private boolean f120834b;

    public VerifyResponse(Integer num, JSONObject jSONObject) {
        super(null);
        this.f120833a = num.intValue();
        this.f120834b = false;
        parseJsonObject(jSONObject);
    }

    @Override // com.umeng.socialize.net.base.SocializeReseponse
    public boolean isHttpOK() {
        return this.f120833a == 200;
    }

    @Override // com.umeng.socialize.net.base.SocializeReseponse
    public boolean isOk() {
        return this.f120834b;
    }

    public void parseJsonObject(JSONObject jSONObject) {
        try {
            if (jSONObject.getString("result").startsWith("success")) {
                this.f120834b = true;
            } else {
                this.f120834b = false;
            }
        } catch (JSONException e11) {
            SLog.error(UmengText.NET.PARSEERROR, e11);
        }
    }
}
