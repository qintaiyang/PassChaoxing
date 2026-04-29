package com.huawei.hms.hatool;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27418f0 extends AbstractC27433k0 {

    /* renamed from: g */
    private String f103221g = "";

    @Override // com.huawei.hms.hatool.InterfaceC27446o1
    /* renamed from: a */
    public JSONObject mo110133a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("protocol_version", "3");
        jSONObject.put("compress_mode", "1");
        jSONObject.put("serviceid", this.f103275d);
        jSONObject.put("appid", this.f103272a);
        jSONObject.put("hmac", this.f103221g);
        jSONObject.put("chifer", this.f103277f);
        jSONObject.put("timestamp", this.f103273b);
        jSONObject.put("servicetag", this.f103274c);
        jSONObject.put("requestid", this.f103276e);
        return jSONObject;
    }

    /* renamed from: g */
    public void m110193g(String str) {
        this.f103221g = str;
    }
}
