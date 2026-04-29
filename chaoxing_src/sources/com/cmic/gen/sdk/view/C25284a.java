package com.cmic.gen.sdk.view;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.view.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25284a {

    /* renamed from: a */
    private String f96207a;

    /* renamed from: b */
    private String f96208b;

    /* renamed from: c */
    private String f96209c;

    /* renamed from: d */
    private String f96210d;

    /* renamed from: e */
    private String f96211e;

    /* renamed from: f */
    private String f96212f;

    /* renamed from: g */
    private String f96213g;

    /* renamed from: h */
    private String f96214h;

    /* renamed from: i */
    private String f96215i;

    /* renamed from: j */
    private String f96216j;

    /* renamed from: k */
    private String f96217k;

    /* renamed from: a */
    public void m103421a(String str) {
        this.f96212f = str;
    }

    /* renamed from: a */
    public JSONObject m103420a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("authPageOut", this.f96208b);
            jSONObject.put("authPageIn", this.f96207a);
            jSONObject.put("authClickSuccess", this.f96210d);
            jSONObject.put("timeOnAuthPage", this.f96211e);
            jSONObject.put("authClickFailed", this.f96209c);
            jSONObject.put("authPrivacyState", this.f96212f);
            jSONObject.put("PrivacyNotSelectedToast", this.f96213g);
            jSONObject.put("PrivacyNotSelectedPopup", this.f96214h);
            jSONObject.put("PrivacyNotSelectedShake", this.f96215i);
            jSONObject.put("PrivacyNotSelectedCustom", this.f96216j);
            jSONObject.put("brandButton", this.f96217k);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: b */
    public void m103422b(String str) {
        this.f96209c = str;
    }

    /* renamed from: c */
    public void m103423c(String str) {
        this.f96210d = str;
    }

    /* renamed from: d */
    public void m103424d(String str) {
        this.f96211e = str;
    }

    /* renamed from: e */
    public void m103425e(String str) {
        this.f96213g = str;
    }

    /* renamed from: f */
    public void m103426f(String str) {
        this.f96214h = str;
    }

    /* renamed from: g */
    public void m103427g(String str) {
        this.f96215i = str;
    }

    /* renamed from: h */
    public void m103428h(String str) {
        this.f96216j = str;
    }

    /* renamed from: i */
    public void m103429i(String str) {
        this.f96217k = str;
    }

    /* renamed from: j */
    public void m103430j(String str) {
        this.f96207a = str;
    }

    /* renamed from: k */
    public void m103431k(String str) {
        this.f96208b = str;
    }
}
