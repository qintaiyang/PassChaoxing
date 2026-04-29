package com.cmic.gen.sdk.p278d;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.d.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25240c extends C25239b {

    /* renamed from: b */
    public static ArrayList<Throwable> f95916b = new ArrayList<>();

    /* renamed from: c */
    private JSONObject f95917c = null;

    /* renamed from: d */
    private JSONArray f95918d;

    /* renamed from: a */
    public void m103168a(JSONObject jSONObject) {
        this.f95917c = jSONObject;
    }

    @Override // com.cmic.gen.sdk.p278d.C25239b
    /* renamed from: a */
    public void mo103143a(JSONArray jSONArray) {
        this.f95918d = jSONArray;
    }

    @Override // com.cmic.gen.sdk.p278d.C25239b, com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: b */
    public JSONObject mo103066b() {
        JSONObject jSONObjectMo103066b = super.mo103066b();
        try {
            jSONObjectMo103066b.put("event", this.f95917c);
            jSONObjectMo103066b.put("exceptionStackTrace", this.f95918d);
            return jSONObjectMo103066b;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObjectMo103066b;
        }
    }
}
