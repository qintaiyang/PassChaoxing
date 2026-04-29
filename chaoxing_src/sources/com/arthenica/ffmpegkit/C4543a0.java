package com.arthenica.ffmpegkit;

import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4543a0 {

    /* renamed from: b */
    public static final String f9865b = "index";

    /* renamed from: c */
    public static final String f9866c = "codec_type";

    /* renamed from: d */
    public static final String f9867d = "codec_name";

    /* renamed from: e */
    public static final String f9868e = "codec_long_name";

    /* renamed from: f */
    public static final String f9869f = "pix_fmt";

    /* renamed from: g */
    public static final String f9870g = "width";

    /* renamed from: h */
    public static final String f9871h = "height";

    /* renamed from: i */
    public static final String f9872i = "bit_rate";

    /* renamed from: j */
    public static final String f9873j = "sample_rate";

    /* renamed from: k */
    public static final String f9874k = "sample_fmt";

    /* renamed from: l */
    public static final String f9875l = "channel_layout";

    /* renamed from: m */
    public static final String f9876m = "sample_aspect_ratio";

    /* renamed from: n */
    public static final String f9877n = "display_aspect_ratio";

    /* renamed from: o */
    public static final String f9878o = "avg_frame_rate";

    /* renamed from: p */
    public static final String f9879p = "r_frame_rate";

    /* renamed from: q */
    public static final String f9880q = "time_base";

    /* renamed from: r */
    public static final String f9881r = "codec_time_base";

    /* renamed from: s */
    public static final String f9882s = "tags";

    /* renamed from: a */
    public final JSONObject f9883a;

    /* renamed from: a */
    public JSONObject m12177a() {
        return this.f9883a;
    }

    /* renamed from: b */
    public String m12178b() {
        return m12194r(f9878o);
    }

    /* renamed from: c */
    public String m12179c() {
        return m12194r("bit_rate");
    }

    /* renamed from: d */
    public String m12180d() {
        return m12194r("channel_layout");
    }

    /* renamed from: e */
    public String m12181e() {
        return m12194r("codec_name");
    }

    /* renamed from: f */
    public String m12182f() {
        return m12194r("codec_long_name");
    }

    /* renamed from: g */
    public String m12183g() {
        return m12194r(f9881r);
    }

    /* renamed from: h */
    public String m12184h() {
        return m12194r(f9877n);
    }

    /* renamed from: i */
    public String m12185i() {
        return m12194r(f9869f);
    }

    /* renamed from: j */
    public Long m12186j() {
        return m12188l("height");
    }

    /* renamed from: k */
    public Long m12187k() {
        return m12188l("index");
    }

    /* renamed from: n */
    public String m12190n() {
        return m12194r(f9879p);
    }

    /* renamed from: o */
    public String m12191o() {
        return m12194r(f9876m);
    }

    /* renamed from: p */
    public String m12192p() {
        return m12194r(f9874k);
    }

    /* renamed from: q */
    public String m12193q() {
        return m12194r("sample_rate");
    }

    /* renamed from: s */
    public JSONObject m12195s() {
        return m12189m("tags");
    }

    /* renamed from: t */
    public String m12196t() {
        return m12194r("time_base");
    }

    /* renamed from: u */
    public String m12197u() {
        return m12194r(f9866c);
    }

    /* renamed from: v */
    public Long m12198v() {
        return m12188l("width");
    }

    public C4543a0(JSONObject jSONObject) {
        this.f9883a = jSONObject;
    }

    /* renamed from: l */
    public Long m12188l(String str) {
        JSONObject jSONObjectM12177a = m12177a();
        if (jSONObjectM12177a == null || !jSONObjectM12177a.has(str)) {
            return null;
        }
        return Long.valueOf(jSONObjectM12177a.optLong(str));
    }

    /* renamed from: m */
    public JSONObject m12189m(String str) {
        JSONObject jSONObjectM12177a = m12177a();
        if (jSONObjectM12177a == null) {
            return null;
        }
        return jSONObjectM12177a.optJSONObject(str);
    }

    /* renamed from: r */
    public String m12194r(String str) {
        JSONObject jSONObjectM12177a = m12177a();
        if (jSONObjectM12177a == null || !jSONObjectM12177a.has(str)) {
            return null;
        }
        return jSONObjectM12177a.optString(str);
    }
}
