package p671j2;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p502d2.C32376a;
import p643i2.AbstractC33807e;
import p643i2.C33804b;
import p731l2.C37307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j2.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C35030d extends AbstractC33807e {

    /* renamed from: t */
    public static final String f132494t = "log_v";

    @Override // p643i2.AbstractC33807e
    /* renamed from: i */
    public JSONObject mo136837i() throws JSONException {
        return null;
    }

    @Override // p643i2.AbstractC33807e
    /* renamed from: b */
    public C33804b mo136831b(C37307a c37307a, Context context, String str) throws Throwable {
        return m136833d(c37307a, context, str, C32376a.f125323c, true);
    }

    @Override // p643i2.AbstractC33807e
    /* renamed from: h */
    public Map<String, String> mo136836h(boolean z11, String str) {
        HashMap map = new HashMap();
        map.put(AbstractC33807e.f129174c, String.valueOf(z11));
        map.put("content-type", "application/octet-stream");
        map.put(AbstractC33807e.f129180i, "CBC");
        return map;
    }

    @Override // p643i2.AbstractC33807e
    /* renamed from: m */
    public String mo136838m() throws JSONException {
        HashMap<String, String> map = new HashMap<>();
        map.put("api_name", "/sdk/log");
        map.put(AbstractC33807e.f129183l, "1.0.0");
        HashMap<String, String> map2 = new HashMap<>();
        map2.put(f132494t, "1.0");
        return m136834f(map, map2);
    }

    @Override // p643i2.AbstractC33807e
    /* renamed from: g */
    public String mo136835g(C37307a c37307a, String str, JSONObject jSONObject) {
        return str;
    }
}
