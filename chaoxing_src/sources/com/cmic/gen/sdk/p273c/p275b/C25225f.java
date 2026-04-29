package com.cmic.gen.sdk.p273c.p275b;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.c.b.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25225f extends AbstractC25227h {

    /* renamed from: a */
    private String f95842a;

    /* renamed from: b */
    private String f95843b;

    /* renamed from: c */
    private String f95844c;

    /* renamed from: b */
    public void m103084b(String str) {
        this.f95842a = str;
    }

    /* renamed from: c */
    public void m103086c(String str) {
        this.f95843b = str;
    }

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: a */
    public String mo103040a() {
        return this.f95842a;
    }

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: a_ */
    public String mo103065a_(String str) {
        return "";
    }

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: b */
    public JSONObject mo103066b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sign", this.f95844c);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: c */
    public String m103085c() {
        return this.f95843b;
    }

    /* renamed from: d */
    public void m103087d(String str) {
        this.f95844c = str;
    }
}
