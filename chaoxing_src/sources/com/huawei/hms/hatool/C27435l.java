package com.huawei.hms.hatool;

import org.json.JSONException;
import org.json.JSONObject;
import p1096xr.C41468i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27435l extends AbstractC27456t {

    /* renamed from: b */
    private String f103278b = "";

    /* renamed from: c */
    private String f103279c = "";

    /* renamed from: d */
    private String f103280d = "";

    /* renamed from: e */
    private String f103281e = "";

    /* renamed from: f */
    protected String f103282f = "";

    /* renamed from: g */
    private String f103283g;

    @Override // com.huawei.hms.hatool.InterfaceC27446o1
    /* renamed from: a */
    public JSONObject mo110133a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("androidid", this.f103347a);
        jSONObject.put(C41468i.f150785a, this.f103283g);
        jSONObject.put("uuid", this.f103282f);
        jSONObject.put("upid", this.f103281e);
        jSONObject.put("imei", this.f103278b);
        jSONObject.put("sn", this.f103279c);
        jSONObject.put("udid", this.f103280d);
        return jSONObject;
    }

    /* renamed from: b */
    public void m110296b(String str) {
        this.f103278b = str;
    }

    /* renamed from: c */
    public void m110297c(String str) {
        this.f103283g = str;
    }

    /* renamed from: d */
    public void m110298d(String str) {
        this.f103279c = str;
    }

    /* renamed from: e */
    public void m110299e(String str) {
        this.f103280d = str;
    }

    /* renamed from: f */
    public void m110300f(String str) {
        this.f103281e = str;
    }

    /* renamed from: g */
    public void m110301g(String str) {
        this.f103282f = str;
    }
}
