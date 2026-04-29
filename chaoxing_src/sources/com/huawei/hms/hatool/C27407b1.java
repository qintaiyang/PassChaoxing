package com.huawei.hms.hatool;

import android.text.TextUtils;
import me.C37737b;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.b1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27407b1 implements InterfaceC27446o1 {

    /* renamed from: a */
    private String f103197a;

    /* renamed from: b */
    private String f103198b;

    /* renamed from: c */
    private String f103199c;

    /* renamed from: d */
    private String f103200d;

    /* renamed from: e */
    private String f103201e;

    /* renamed from: f */
    private String f103202f;

    @Override // com.huawei.hms.hatool.InterfaceC27446o1
    /* renamed from: a */
    public JSONObject mo110133a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.f103197a);
        jSONObject.put("eventtime", this.f103200d);
        jSONObject.put("event", this.f103198b);
        jSONObject.put("event_session_name", this.f103201e);
        jSONObject.put("first_session_event", this.f103202f);
        if (TextUtils.isEmpty(this.f103199c)) {
            return null;
        }
        jSONObject.put(C37737b.f139187u, new JSONObject(this.f103199c));
        return jSONObject;
    }

    /* renamed from: b */
    public String m110136b() {
        return this.f103200d;
    }

    /* renamed from: c */
    public String m110138c() {
        return this.f103197a;
    }

    /* renamed from: d */
    public JSONObject m110140d() throws JSONException {
        JSONObject jSONObjectMo110133a = mo110133a();
        jSONObjectMo110133a.put(C37737b.f139187u, C27441n.m110336b(this.f103199c, C27445o0.m110359d().m110363a()));
        return jSONObjectMo110133a;
    }

    /* renamed from: a */
    public void m110134a(String str) {
        this.f103199c = str;
    }

    /* renamed from: b */
    public void m110137b(String str) {
        this.f103198b = str;
    }

    /* renamed from: c */
    public void m110139c(String str) {
        this.f103200d = str;
    }

    /* renamed from: d */
    public void m110141d(String str) {
        this.f103197a = str;
    }

    /* renamed from: e */
    public void m110142e(String str) {
        this.f103202f = str;
    }

    /* renamed from: f */
    public void m110143f(String str) {
        this.f103201e = str;
    }

    /* renamed from: a */
    public void m110135a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f103198b = jSONObject.optString("event");
        this.f103199c = C27441n.m110334a(jSONObject.optString(C37737b.f139187u), C27445o0.m110359d().m110363a());
        this.f103197a = jSONObject.optString("type");
        this.f103200d = jSONObject.optString("eventtime");
        this.f103201e = jSONObject.optString("event_session_name");
        this.f103202f = jSONObject.optString("first_session_event");
    }
}
