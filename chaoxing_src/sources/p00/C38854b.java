package p00;

import com.baidu.platform.comapi.map.MapBundleKey;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p00.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C38854b {

    /* renamed from: a */
    public JSONObject f141672a;

    /* renamed from: b */
    public String f141673b;

    /* renamed from: c */
    public String f141674c;

    /* renamed from: d */
    public String f141675d;

    /* renamed from: e */
    public String f141676e;

    /* renamed from: f */
    public String f141677f;

    /* renamed from: b */
    public static C38854b m158648b(String str, String str2, JSONObject jSONObject) {
        try {
            C38854b c38854b = new C38854b();
            c38854b.f141672a = jSONObject;
            c38854b.f141676e = str;
            c38854b.f141674c = str2;
            c38854b.f141675d = jSONObject.getString("data");
            c38854b.f141673b = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SRC);
            c38854b.f141677f = jSONObject.getString("roomID");
            return c38854b;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public String m158649a() {
        return this.f141675d;
    }

    /* renamed from: c */
    public String m158650c() {
        return this.f141674c;
    }

    /* renamed from: d */
    public String m158651d() {
        return this.f141677f;
    }

    /* renamed from: e */
    public String m158652e() {
        return this.f141673b;
    }

    /* renamed from: f */
    public String m158653f() {
        return this.f141676e;
    }

    public String toString() {
        return "RKLPSCustomMessage{data=" + this.f141672a + ", sender='" + this.f141673b + "', receiver='" + this.f141674c + "', msgBody='" + this.f141675d + "', topic='" + this.f141676e + "', roomID='" + this.f141677f + "'}";
    }
}
