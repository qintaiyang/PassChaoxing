package com.umeng.commonsdk.vchannel;

import android.content.Context;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.vchannel.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30967b {

    /* renamed from: b */
    private String f119487b;

    /* renamed from: a */
    private String f119486a = "_$unknown";

    /* renamed from: c */
    private long f119488c = 0;

    /* renamed from: d */
    private long f119489d = 0;

    /* renamed from: e */
    private String f119490e = C30966a.f119485j;

    /* renamed from: f */
    private Map<String, Object> f119491f = null;

    /* renamed from: a */
    public String m126505a() {
        return this.f119486a;
    }

    /* renamed from: a */
    public void m126507a(String str) {
        this.f119486a = str;
    }

    /* renamed from: b */
    public long m126509b() {
        return this.f119488c;
    }

    /* renamed from: c */
    public Map<String, Object> m126510c() {
        return this.f119491f;
    }

    /* renamed from: d */
    public JSONObject m126511d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", this.f119486a);
            jSONObject.put("pn", this.f119487b);
            jSONObject.put("ds", this.f119489d);
            jSONObject.put("ts", this.f119488c);
            Map<String, Object> map = this.f119491f;
            if (map != null && map.size() > 0) {
                for (String str : this.f119491f.keySet()) {
                    jSONObject.put(str, this.f119491f.get(str));
                }
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(this.f119490e, jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("ekv", jSONArray2);
            return jSONObject3;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append("id:" + this.f119486a + ",");
        sb2.append("pn:" + this.f119487b + ",");
        sb2.append("ts:" + this.f119488c + ",");
        Map<String, Object> map = this.f119491f;
        if (map != null && map.size() > 0) {
            for (String str : this.f119491f.keySet()) {
                Object obj = this.f119491f.get(str);
                sb2.append(obj == null ? str + ": null," : str + ": " + obj.toString() + ",");
            }
        }
        sb2.append("ds:" + this.f119489d + "]");
        return sb2.toString();
    }

    public C30967b(Context context) {
        this.f119487b = UMGlobalContext.getInstance(context).getProcessName(context);
    }

    /* renamed from: a */
    public void m126506a(long j11) {
        this.f119488c = j11;
    }

    /* renamed from: a */
    public void m126508a(Map<String, Object> map) {
        this.f119491f = map;
    }
}
