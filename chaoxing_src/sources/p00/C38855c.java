package p00;

import org.json.JSONObject;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p00.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C38855c {

    /* renamed from: a */
    public JSONObject f141678a;

    /* renamed from: b */
    public String f141679b;

    /* renamed from: c */
    public String f141680c;

    /* renamed from: d */
    public String f141681d;

    /* renamed from: a */
    public static C38855c m158654a(String str, JSONObject jSONObject) {
        try {
            C38855c c38855c = new C38855c();
            c38855c.f141678a = jSONObject;
            c38855c.f141679b = str;
            c38855c.f141681d = jSONObject.getString("msg");
            c38855c.f141680c = jSONObject.getString("opt");
            return c38855c;
        } catch (Exception unused) {
            return null;
        }
    }

    public String toString() {
        return "RKLPSMessage{data=" + this.f141678a + ", sender=" + this.f141680c + ", receiver=" + this.f141679b + ", msgBody=" + this.f141681d + C37850f.f139769d;
    }
}
