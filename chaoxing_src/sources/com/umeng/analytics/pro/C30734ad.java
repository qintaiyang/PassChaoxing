package com.umeng.analytics.pro;

import com.umeng.ccg.C30869a;
import java.util.ArrayList;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.ad */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30734ad extends C30732ab {

    /* renamed from: a */
    private String f117723a;

    /* renamed from: b */
    private String f117724b;

    /* renamed from: d */
    public String m125120d() {
        return this.f117723a;
    }

    /* renamed from: c */
    public void m125119c(String str) {
        this.f117723a = str;
    }

    /* renamed from: d */
    public void m125121d(String str) {
        this.f117724b = str;
    }

    /* renamed from: e */
    public String m125122e() {
        return this.f117724b;
    }

    public C30734ad(String str, ArrayList<InterfaceC30733ac> arrayList) {
        super(str, arrayList);
        this.f117723a = "";
        this.f117724b = "";
    }

    @Override // com.umeng.analytics.pro.C30732ab, com.umeng.analytics.pro.InterfaceC30740aj
    /* renamed from: a */
    public JSONObject mo125110a(String str, JSONObject jSONObject) {
        JSONObject jSONObjectMo125110a = super.mo125110a(str, jSONObject);
        if (jSONObjectMo125110a != null) {
            try {
                jSONObjectMo125110a.put(C30869a.f118771v, this.f117723a);
                jSONObjectMo125110a.put("action", this.f117724b);
            } catch (Throwable unused) {
            }
        }
        return jSONObjectMo125110a;
    }

    @Override // com.umeng.analytics.pro.C30732ab, com.umeng.analytics.pro.InterfaceC30740aj
    /* renamed from: b */
    public void mo125114b(String str, JSONObject jSONObject) {
        super.mo125114b(str, jSONObject);
        if (jSONObject.has("action")) {
            m125121d(jSONObject.optString("action"));
        }
        if (jSONObject.has(C30869a.f118771v)) {
            m125119c(jSONObject.optString(C30869a.f118771v));
        }
    }
}
