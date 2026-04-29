package p244j2;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p180d2.C5692a;
import p234i2.AbstractC6021e;
import p234i2.C6018b;
import p264l2.C6120a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j2.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6069d extends AbstractC6021e {

    /* renamed from: t */
    public static final String f18804t = "log_v";

    @Override // p234i2.AbstractC6021e
    /* renamed from: i */
    public JSONObject mo20308i() throws JSONException {
        return null;
    }

    @Override // p234i2.AbstractC6021e
    /* renamed from: b */
    public C6018b mo20302b(C6120a c6120a, Context context, String str) throws Throwable {
        return m20304d(c6120a, context, str, C5692a.f17665c, true);
    }

    @Override // p234i2.AbstractC6021e
    /* renamed from: h */
    public Map<String, String> mo20307h(boolean z9, String str) {
        HashMap map = new HashMap();
        map.put(AbstractC6021e.f18727c, String.valueOf(z9));
        map.put(AbstractC6021e.f18730f, "application/octet-stream");
        map.put(AbstractC6021e.f18733i, "CBC");
        return map;
    }

    @Override // p234i2.AbstractC6021e
    /* renamed from: m */
    public String mo20309m() throws JSONException {
        HashMap<String, String> map = new HashMap<>();
        map.put(AbstractC6021e.f18735k, "/sdk/log");
        map.put(AbstractC6021e.f18736l, "1.0.0");
        HashMap<String, String> map2 = new HashMap<>();
        map2.put(f18804t, "1.0");
        return m20305f(map, map2);
    }

    @Override // p234i2.AbstractC6021e
    /* renamed from: g */
    public String mo20306g(C6120a c6120a, String str, JSONObject jSONObject) {
        return str;
    }
}
