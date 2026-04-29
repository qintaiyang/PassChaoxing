package com.meizu.p335c;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28882c {

    /* renamed from: a */
    private final int f108742a;

    /* renamed from: b */
    private final String f108743b;

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", this.f108742a);
            jSONObject.put("body", this.f108743b);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return "[NetResponse] " + jSONObject.toString();
    }

    public C28882c(int i11, String str) {
        this.f108742a = i11;
        this.f108743b = str;
    }
}
