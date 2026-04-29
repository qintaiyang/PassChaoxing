package com.networkbench.agent.impl.webview;

import com.networkbench.com.google.gson.GsonBuilder;
import com.networkbench.com.google.gson.reflect.TypeToken;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.webview.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29727c {

    /* renamed from: a */
    String f112511a;

    /* renamed from: b */
    String f112512b;

    /* renamed from: c */
    String f112513c;

    /* renamed from: d */
    Map f112514d;

    /* renamed from: a */
    public static Map<String, Object> m120270a(String str) {
        return (Map) new GsonBuilder().create().fromJson(str, new TypeToken<Map<String, Object>>() { // from class: com.networkbench.agent.impl.webview.c.1
        }.getType());
    }

    public C29727c(String str) throws JSONException {
        this.f112512b = str;
        JSONObject jSONObject = new JSONObject(str).getJSONObject("params").getJSONObject("ri");
        this.f112511a = jSONObject.getString("url");
        this.f112513c = jSONObject.getString("body");
        this.f112514d = m120270a(jSONObject.getJSONObject("header").toString());
    }
}
