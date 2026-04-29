package com.arthenica.ffmpegkit;

import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4023g {

    /* renamed from: b */
    public static final String f8160b = "id";

    /* renamed from: c */
    public static final String f8161c = "time_base";

    /* renamed from: d */
    public static final String f8162d = "start";

    /* renamed from: e */
    public static final String f8163e = "start_time";

    /* renamed from: f */
    public static final String f8164f = "end";

    /* renamed from: g */
    public static final String f8165g = "end_time";

    /* renamed from: h */
    public static final String f8166h = "tags";

    /* renamed from: a */
    public final JSONObject f8167a;

    /* renamed from: a */
    public JSONObject m8919a() {
        return this.f8167a;
    }

    /* renamed from: b */
    public Long m8920b() {
        return m8923e(f8164f);
    }

    /* renamed from: c */
    public String m8921c() {
        return m8927i(f8165g);
    }

    /* renamed from: d */
    public Long m8922d() {
        return m8923e("id");
    }

    /* renamed from: g */
    public Long m8925g() {
        return m8923e(f8162d);
    }

    /* renamed from: h */
    public String m8926h() {
        return m8927i("start_time");
    }

    /* renamed from: j */
    public JSONObject m8928j() {
        return m8924f("tags");
    }

    /* renamed from: k */
    public String m8929k() {
        return m8927i("time_base");
    }

    public C4023g(JSONObject jSONObject) {
        this.f8167a = jSONObject;
    }

    /* renamed from: e */
    public Long m8923e(String str) {
        JSONObject jSONObjectM8919a = m8919a();
        if (jSONObjectM8919a == null || !jSONObjectM8919a.has(str)) {
            return null;
        }
        return Long.valueOf(jSONObjectM8919a.optLong(str));
    }

    /* renamed from: f */
    public JSONObject m8924f(String str) {
        JSONObject jSONObjectM8919a = m8919a();
        if (jSONObjectM8919a == null) {
            return null;
        }
        return jSONObjectM8919a.optJSONObject(str);
    }

    /* renamed from: i */
    public String m8927i(String str) {
        JSONObject jSONObjectM8919a = m8919a();
        if (jSONObjectM8919a == null || !jSONObjectM8919a.has(str)) {
            return null;
        }
        return jSONObjectM8919a.optString(str);
    }
}
