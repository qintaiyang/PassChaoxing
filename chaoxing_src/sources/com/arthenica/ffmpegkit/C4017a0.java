package com.arthenica.ffmpegkit;

import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4017a0 {

    /* renamed from: b */
    public static final String f8138b = "index";

    /* renamed from: c */
    public static final String f8139c = "codec_type";

    /* renamed from: d */
    public static final String f8140d = "codec_name";

    /* renamed from: e */
    public static final String f8141e = "codec_long_name";

    /* renamed from: f */
    public static final String f8142f = "pix_fmt";

    /* renamed from: g */
    public static final String f8143g = "width";

    /* renamed from: h */
    public static final String f8144h = "height";

    /* renamed from: i */
    public static final String f8145i = "bit_rate";

    /* renamed from: j */
    public static final String f8146j = "sample_rate";

    /* renamed from: k */
    public static final String f8147k = "sample_fmt";

    /* renamed from: l */
    public static final String f8148l = "channel_layout";

    /* renamed from: m */
    public static final String f8149m = "sample_aspect_ratio";

    /* renamed from: n */
    public static final String f8150n = "display_aspect_ratio";

    /* renamed from: o */
    public static final String f8151o = "avg_frame_rate";

    /* renamed from: p */
    public static final String f8152p = "r_frame_rate";

    /* renamed from: q */
    public static final String f8153q = "time_base";

    /* renamed from: r */
    public static final String f8154r = "codec_time_base";

    /* renamed from: s */
    public static final String f8155s = "tags";

    /* renamed from: a */
    public final JSONObject f8156a;

    /* renamed from: a */
    public JSONObject m8896a() {
        return this.f8156a;
    }

    /* renamed from: b */
    public String m8897b() {
        return m8913r(f8151o);
    }

    /* renamed from: c */
    public String m8898c() {
        return m8913r("bit_rate");
    }

    /* renamed from: d */
    public String m8899d() {
        return m8913r("channel_layout");
    }

    /* renamed from: e */
    public String m8900e() {
        return m8913r("codec_name");
    }

    /* renamed from: f */
    public String m8901f() {
        return m8913r("codec_long_name");
    }

    /* renamed from: g */
    public String m8902g() {
        return m8913r(f8154r);
    }

    /* renamed from: h */
    public String m8903h() {
        return m8913r(f8150n);
    }

    /* renamed from: i */
    public String m8904i() {
        return m8913r(f8142f);
    }

    /* renamed from: j */
    public Long m8905j() {
        return m8907l("height");
    }

    /* renamed from: k */
    public Long m8906k() {
        return m8907l("index");
    }

    /* renamed from: n */
    public String m8909n() {
        return m8913r(f8152p);
    }

    /* renamed from: o */
    public String m8910o() {
        return m8913r(f8149m);
    }

    /* renamed from: p */
    public String m8911p() {
        return m8913r(f8147k);
    }

    /* renamed from: q */
    public String m8912q() {
        return m8913r("sample_rate");
    }

    /* renamed from: s */
    public JSONObject m8914s() {
        return m8908m("tags");
    }

    /* renamed from: t */
    public String m8915t() {
        return m8913r("time_base");
    }

    /* renamed from: u */
    public String m8916u() {
        return m8913r(f8139c);
    }

    /* renamed from: v */
    public Long m8917v() {
        return m8907l("width");
    }

    public C4017a0(JSONObject jSONObject) {
        this.f8156a = jSONObject;
    }

    /* renamed from: l */
    public Long m8907l(String str) {
        JSONObject jSONObjectM8896a = m8896a();
        if (jSONObjectM8896a == null || !jSONObjectM8896a.has(str)) {
            return null;
        }
        return Long.valueOf(jSONObjectM8896a.optLong(str));
    }

    /* renamed from: m */
    public JSONObject m8908m(String str) {
        JSONObject jSONObjectM8896a = m8896a();
        if (jSONObjectM8896a == null) {
            return null;
        }
        return jSONObjectM8896a.optJSONObject(str);
    }

    /* renamed from: r */
    public String m8913r(String str) {
        JSONObject jSONObjectM8896a = m8896a();
        if (jSONObjectM8896a == null || !jSONObjectM8896a.has(str)) {
            return null;
        }
        return jSONObjectM8896a.optString(str);
    }
}
