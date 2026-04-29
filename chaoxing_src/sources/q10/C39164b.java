package q10;

import org.json.JSONObject;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q10.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C39164b {

    /* renamed from: d */
    public static final String f142409d = "RKCloudMessageRequest";

    /* renamed from: a */
    public final String f142410a;

    /* renamed from: b */
    public final String f142411b;

    /* renamed from: c */
    public final JSONObject f142412c;

    /* renamed from: a */
    public JSONObject m159519a() {
        return this.f142412c;
    }

    /* renamed from: b */
    public String m159520b() {
        return this.f142411b;
    }

    /* renamed from: c */
    public String m159521c() {
        return this.f142410a;
    }

    public String toString() {
        return "RKCloudMessageRequest{requestId=" + this.f142410a + ", method=" + this.f142411b + ", data=" + this.f142412c + C37850f.f139769d;
    }

    public C39164b(JSONObject jSONObject) {
        this.f142410a = jSONObject.optString("id");
        this.f142411b = jSONObject.optString("method");
        this.f142412c = jSONObject.optJSONObject("data");
    }
}
