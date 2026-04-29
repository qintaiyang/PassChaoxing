package com.arthenica.ffmpegkit;

import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4032p {

    /* renamed from: d */
    public static final String f8176d = "format";

    /* renamed from: e */
    public static final String f8177e = "filename";

    /* renamed from: f */
    public static final String f8178f = "format_name";

    /* renamed from: g */
    public static final String f8179g = "format_long_name";

    /* renamed from: h */
    public static final String f8180h = "start_time";

    /* renamed from: i */
    public static final String f8181i = "duration";

    /* renamed from: j */
    public static final String f8182j = "size";

    /* renamed from: k */
    public static final String f8183k = "bit_rate";

    /* renamed from: l */
    public static final String f8184l = "tags";

    /* renamed from: a */
    public final JSONObject f8185a;

    /* renamed from: b */
    public final List<C4017a0> f8186b;

    /* renamed from: c */
    public final List<C4023g> f8187c;

    /* renamed from: a */
    public JSONObject m8990a() {
        return this.f8185a;
    }

    /* renamed from: b */
    public String m8991b() {
        return m9005p("bit_rate");
    }

    /* renamed from: c */
    public List<C4023g> m8992c() {
        return this.f8187c;
    }

    /* renamed from: d */
    public String m8993d() {
        return m9005p("duration");
    }

    /* renamed from: e */
    public String m8994e() {
        return m9005p(f8177e);
    }

    /* renamed from: f */
    public String m8995f() {
        return m9005p(f8178f);
    }

    /* renamed from: g */
    public JSONObject m8996g() {
        return this.f8185a.optJSONObject("format");
    }

    /* renamed from: i */
    public String m8998i() {
        return m9005p(f8179g);
    }

    /* renamed from: m */
    public String m9002m() {
        return m9005p("size");
    }

    /* renamed from: n */
    public String m9003n() {
        return m9005p("start_time");
    }

    /* renamed from: o */
    public List<C4017a0> m9004o() {
        return this.f8186b;
    }

    /* renamed from: r */
    public JSONObject m9007r() {
        return m8997h("tags");
    }

    public C4032p(JSONObject jSONObject, List<C4017a0> list, List<C4023g> list2) {
        this.f8185a = jSONObject;
        this.f8186b = list;
        this.f8187c = list2;
    }

    /* renamed from: h */
    public JSONObject m8997h(String str) {
        JSONObject jSONObjectM8996g = m8996g();
        if (jSONObjectM8996g == null) {
            return null;
        }
        return jSONObjectM8996g.optJSONObject(str);
    }

    /* renamed from: j */
    public Long m8999j(String str) {
        JSONObject jSONObjectM8996g = m8996g();
        if (jSONObjectM8996g == null || !jSONObjectM8996g.has(str)) {
            return null;
        }
        return Long.valueOf(jSONObjectM8996g.optLong(str));
    }

    /* renamed from: k */
    public Long m9000k(String str) {
        JSONObject jSONObjectM8990a = m8990a();
        if (jSONObjectM8990a == null || !jSONObjectM8990a.has(str)) {
            return null;
        }
        return Long.valueOf(jSONObjectM8990a.optLong(str));
    }

    /* renamed from: l */
    public JSONObject m9001l(String str) {
        JSONObject jSONObjectM8990a = m8990a();
        if (jSONObjectM8990a == null) {
            return null;
        }
        return jSONObjectM8990a.optJSONObject(str);
    }

    /* renamed from: p */
    public String m9005p(String str) {
        JSONObject jSONObjectM8996g = m8996g();
        if (jSONObjectM8996g == null || !jSONObjectM8996g.has(str)) {
            return null;
        }
        return jSONObjectM8996g.optString(str);
    }

    /* renamed from: q */
    public String m9006q(String str) {
        JSONObject jSONObjectM8990a = m8990a();
        if (jSONObjectM8990a == null || !jSONObjectM8990a.has(str)) {
            return null;
        }
        return jSONObjectM8990a.optString(str);
    }
}
