package com.arthenica.ffmpegkit;

import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4549g {

    /* renamed from: b */
    public static final String f9887b = "id";

    /* renamed from: c */
    public static final String f9888c = "time_base";

    /* renamed from: d */
    public static final String f9889d = "start";

    /* renamed from: e */
    public static final String f9890e = "start_time";

    /* renamed from: f */
    public static final String f9891f = "end";

    /* renamed from: g */
    public static final String f9892g = "end_time";

    /* renamed from: h */
    public static final String f9893h = "tags";

    /* renamed from: a */
    public final JSONObject f9894a;

    /* renamed from: a */
    public JSONObject m12200a() {
        return this.f9894a;
    }

    /* renamed from: b */
    public Long m12201b() {
        return m12204e("end");
    }

    /* renamed from: c */
    public String m12202c() {
        return m12208i("end_time");
    }

    /* renamed from: d */
    public Long m12203d() {
        return m12204e("id");
    }

    /* renamed from: g */
    public Long m12206g() {
        return m12204e("start");
    }

    /* renamed from: h */
    public String m12207h() {
        return m12208i("start_time");
    }

    /* renamed from: j */
    public JSONObject m12209j() {
        return m12205f("tags");
    }

    /* renamed from: k */
    public String m12210k() {
        return m12208i("time_base");
    }

    public C4549g(JSONObject jSONObject) {
        this.f9894a = jSONObject;
    }

    /* renamed from: e */
    public Long m12204e(String str) {
        JSONObject jSONObjectM12200a = m12200a();
        if (jSONObjectM12200a == null || !jSONObjectM12200a.has(str)) {
            return null;
        }
        return Long.valueOf(jSONObjectM12200a.optLong(str));
    }

    /* renamed from: f */
    public JSONObject m12205f(String str) {
        JSONObject jSONObjectM12200a = m12200a();
        if (jSONObjectM12200a == null) {
            return null;
        }
        return jSONObjectM12200a.optJSONObject(str);
    }

    /* renamed from: i */
    public String m12208i(String str) {
        JSONObject jSONObjectM12200a = m12200a();
        if (jSONObjectM12200a == null || !jSONObjectM12200a.has(str)) {
            return null;
        }
        return jSONObjectM12200a.optString(str);
    }
}
