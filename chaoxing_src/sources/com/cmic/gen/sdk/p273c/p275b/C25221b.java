package com.cmic.gen.sdk.p273c.p275b;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.c.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25221b extends AbstractC25227h {

    /* renamed from: a */
    private String f95822a;

    /* renamed from: b */
    private String f95823b;

    /* renamed from: c */
    private String f95824c;

    /* renamed from: d */
    private String f95825d;

    /* renamed from: e */
    private String f95826e;

    /* renamed from: f */
    private String f95827f;

    /* renamed from: g */
    private String f95828g;

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: b */
    public JSONObject mo103066b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", this.f95822a);
            jSONObject.put("apptype", this.f95823b);
            jSONObject.put("phone_ID", this.f95824c);
            jSONObject.put("certflag", this.f95825d);
            jSONObject.put("sdkversion", this.f95826e);
            jSONObject.put("appid", this.f95827f);
            jSONObject.put("expandparams", "");
            jSONObject.put("sign", this.f95828g);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: a */
    public String mo103040a() {
        return this.f95827f;
    }

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: a_ */
    public String mo103065a_(String str) {
        return this.f95822a + this.f95826e + this.f95827f + "iYm0HAnkxQtpvN44";
    }

    /* renamed from: c */
    public void m103068c(String str) {
        this.f95823b = str;
    }

    /* renamed from: d */
    public void m103069d(String str) {
        this.f95824c = str;
    }

    /* renamed from: e */
    public void m103070e(String str) {
        this.f95825d = str;
    }

    /* renamed from: f */
    public void m103071f(String str) {
        this.f95826e = str;
    }

    /* renamed from: g */
    public void m103072g(String str) {
        this.f95827f = str;
    }

    /* renamed from: h */
    public void m103073h(String str) {
        this.f95828g = str;
    }

    /* renamed from: b */
    public void m103067b(String str) {
        this.f95822a = str;
    }
}
