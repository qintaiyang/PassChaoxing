package q10;

import org.json.JSONObject;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q10.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C39168f {

    /* renamed from: c */
    public static final String f142426c = "RKCloudRoomNotification";

    /* renamed from: a */
    public final String f142427a;

    /* renamed from: b */
    public final JSONObject f142428b;

    /* renamed from: a */
    public JSONObject m159540a() {
        return this.f142428b;
    }

    /* renamed from: b */
    public String m159541b() {
        return this.f142427a;
    }

    public String toString() {
        return "RKCloudRoomNotification{method=" + this.f142427a + ", data=" + this.f142428b + C37850f.f139769d;
    }

    public C39168f(String str, JSONObject jSONObject) {
        this.f142427a = str;
        this.f142428b = jSONObject.optJSONObject("data");
    }
}
