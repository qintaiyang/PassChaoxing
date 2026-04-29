package q10;

import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q10.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C39170h {

    /* renamed from: e */
    public static final String f142441e = "RKCloudRoomResponse";

    /* renamed from: a */
    public final String f142442a;

    /* renamed from: b */
    public final Integer f142443b;

    /* renamed from: c */
    public final JSONObject f142444c;

    /* renamed from: d */
    public final JSONObject f142445d;

    /* renamed from: a */
    public JSONObject m159564a() {
        return this.f142444c;
    }

    /* renamed from: b */
    public JSONObject m159565b() {
        return this.f142445d;
    }

    /* renamed from: c */
    public String m159566c() {
        return this.f142442a;
    }

    /* renamed from: d */
    public Integer m159567d() {
        return this.f142443b;
    }

    public String toString() {
        return "RKCloudRoomResponse{method='" + this.f142442a + "', responseId=" + this.f142443b + ", data=" + this.f142444c + ", extData=" + this.f142445d + '}';
    }

    public C39170h(String str, Integer num, JSONObject jSONObject, JSONObject jSONObject2) {
        this.f142442a = str;
        this.f142443b = num;
        this.f142444c = jSONObject;
        this.f142445d = jSONObject2;
    }
}
