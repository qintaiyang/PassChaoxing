package com.cmic.gen.sdk.p273c.p275b;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.c.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25223d extends AbstractC25227h {

    /* renamed from: a */
    private final String f95830a;

    /* renamed from: b */
    private final String f95831b;

    /* renamed from: c */
    private final String f95832c;

    /* renamed from: d */
    private String f95833d = "authz";

    /* renamed from: e */
    private String f95834e;

    /* renamed from: f */
    private String f95835f;

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: a_ */
    public String mo103065a_(String str) {
        return null;
    }

    /* renamed from: b */
    public void m103074b(String str) {
        this.f95833d = str;
    }

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: a */
    public String mo103040a() {
        return this.f95830a;
    }

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: b */
    public JSONObject mo103066b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ver", this.f95831b);
            jSONObject.put("data", this.f95832c);
            jSONObject.put("operatortype", this.f95835f);
            jSONObject.put("userCapaid", this.f95834e);
            jSONObject.put("funcType", this.f95833d);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: c */
    public void m103075c(String str) {
        this.f95834e = str;
    }

    /* renamed from: d */
    public void m103076d(String str) {
        this.f95835f = str;
    }

    public C25223d(String str, String str2, String str3) {
        this.f95830a = str;
        this.f95831b = str2;
        this.f95832c = str3;
    }
}
