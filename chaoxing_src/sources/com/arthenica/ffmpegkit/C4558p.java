package com.arthenica.ffmpegkit;

import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4558p {

    /* renamed from: d */
    public static final String f9903d = "format";

    /* renamed from: e */
    public static final String f9904e = "filename";

    /* renamed from: f */
    public static final String f9905f = "format_name";

    /* renamed from: g */
    public static final String f9906g = "format_long_name";

    /* renamed from: h */
    public static final String f9907h = "start_time";

    /* renamed from: i */
    public static final String f9908i = "duration";

    /* renamed from: j */
    public static final String f9909j = "size";

    /* renamed from: k */
    public static final String f9910k = "bit_rate";

    /* renamed from: l */
    public static final String f9911l = "tags";

    /* renamed from: a */
    public final JSONObject f9912a;

    /* renamed from: b */
    public final List<C4543a0> f9913b;

    /* renamed from: c */
    public final List<C4549g> f9914c;

    /* renamed from: a */
    public JSONObject m12271a() {
        return this.f9912a;
    }

    /* renamed from: b */
    public String m12272b() {
        return m12286p("bit_rate");
    }

    /* renamed from: c */
    public List<C4549g> m12273c() {
        return this.f9914c;
    }

    /* renamed from: d */
    public String m12274d() {
        return m12286p("duration");
    }

    /* renamed from: e */
    public String m12275e() {
        return m12286p("filename");
    }

    /* renamed from: f */
    public String m12276f() {
        return m12286p(f9905f);
    }

    /* renamed from: g */
    public JSONObject m12277g() {
        return this.f9912a.optJSONObject("format");
    }

    /* renamed from: i */
    public String m12279i() {
        return m12286p(f9906g);
    }

    /* renamed from: m */
    public String m12283m() {
        return m12286p("size");
    }

    /* renamed from: n */
    public String m12284n() {
        return m12286p("start_time");
    }

    /* renamed from: o */
    public List<C4543a0> m12285o() {
        return this.f9913b;
    }

    /* renamed from: r */
    public JSONObject m12288r() {
        return m12278h("tags");
    }

    public C4558p(JSONObject jSONObject, List<C4543a0> list, List<C4549g> list2) {
        this.f9912a = jSONObject;
        this.f9913b = list;
        this.f9914c = list2;
    }

    /* renamed from: h */
    public JSONObject m12278h(String str) {
        JSONObject jSONObjectM12277g = m12277g();
        if (jSONObjectM12277g == null) {
            return null;
        }
        return jSONObjectM12277g.optJSONObject(str);
    }

    /* renamed from: j */
    public Long m12280j(String str) {
        JSONObject jSONObjectM12277g = m12277g();
        if (jSONObjectM12277g == null || !jSONObjectM12277g.has(str)) {
            return null;
        }
        return Long.valueOf(jSONObjectM12277g.optLong(str));
    }

    /* renamed from: k */
    public Long m12281k(String str) {
        JSONObject jSONObjectM12271a = m12271a();
        if (jSONObjectM12271a == null || !jSONObjectM12271a.has(str)) {
            return null;
        }
        return Long.valueOf(jSONObjectM12271a.optLong(str));
    }

    /* renamed from: l */
    public JSONObject m12282l(String str) {
        JSONObject jSONObjectM12271a = m12271a();
        if (jSONObjectM12271a == null) {
            return null;
        }
        return jSONObjectM12271a.optJSONObject(str);
    }

    /* renamed from: p */
    public String m12286p(String str) {
        JSONObject jSONObjectM12277g = m12277g();
        if (jSONObjectM12277g == null || !jSONObjectM12277g.has(str)) {
            return null;
        }
        return jSONObjectM12277g.optString(str);
    }

    /* renamed from: q */
    public String m12287q(String str) {
        JSONObject jSONObjectM12271a = m12271a();
        if (jSONObjectM12271a == null || !jSONObjectM12271a.has(str)) {
            return null;
        }
        return jSONObjectM12271a.optString(str);
    }
}
