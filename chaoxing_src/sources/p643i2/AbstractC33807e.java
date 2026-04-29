package p643i2;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p038b2.C2853a;
import p056c2.C3086a;
import p056c2.C3087b;
import p502d2.C32376a;
import p502d2.C32377b;
import p533e2.C32696b;
import p612h2.C33528a;
import p731l2.C37307a;
import p731l2.C37308b;
import p757m2.C37609c;
import p774n2.C37847c;
import p774n2.C37848d;
import p774n2.C37854j;
import p774n2.C37855k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i2.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC33807e {

    /* renamed from: c */
    public static final String f129174c = "msp-gzip";

    /* renamed from: d */
    public static final String f129175d = "Msp-Param";

    /* renamed from: e */
    public static final String f129176e = "Operation-Type";

    /* renamed from: f */
    public static final String f129177f = "content-type";

    /* renamed from: g */
    public static final String f129178g = "Version";

    /* renamed from: h */
    public static final String f129179h = "AppId";

    /* renamed from: i */
    public static final String f129180i = "des-mode";

    /* renamed from: j */
    public static final String f129181j = "namespace";

    /* renamed from: k */
    public static final String f129182k = "api_name";

    /* renamed from: l */
    public static final String f129183l = "api_version";

    /* renamed from: m */
    public static final String f129184m = "data";

    /* renamed from: n */
    public static final String f129185n = "params";

    /* renamed from: o */
    public static final String f129186o = "public_key";

    /* renamed from: p */
    public static final String f129187p = "device";

    /* renamed from: q */
    public static final String f129188q = "action";

    /* renamed from: r */
    public static final String f129189r = "type";

    /* renamed from: s */
    public static final String f129190s = "method";

    /* renamed from: a */
    public boolean f129191a = true;

    /* renamed from: b */
    public boolean f129192b = true;

    /* renamed from: e */
    public static String m136826e(C33528a.b bVar, String str) {
        Map<String, List<String>> map;
        List<String> list;
        if (bVar == null || str == null || (map = bVar.f128338a) == null || (list = map.get(str)) == null) {
            return null;
        }
        return TextUtils.join(",", list);
    }

    /* renamed from: c */
    public C33804b m136832c(C37307a c37307a, Context context, String str, String str2) throws Throwable {
        return m136833d(c37307a, context, str, str2, true);
    }

    /* renamed from: i */
    public abstract JSONObject mo136837i() throws JSONException;

    /* renamed from: j */
    public static JSONObject m136827j(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", str);
        jSONObject2.put("method", str2);
        jSONObject.put("action", jSONObject2);
        return jSONObject;
    }

    /* renamed from: k */
    public static boolean m136828k(C33528a.b bVar) {
        return Boolean.valueOf(m136826e(bVar, f129174c)).booleanValue();
    }

    /* renamed from: l */
    public static boolean m136829l(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            jSONObject = new JSONObject(str).getJSONObject("data");
        } catch (JSONException e11) {
            C37848d.m155690e(e11);
        }
        if (!jSONObject.has("params")) {
            return false;
        }
        String strOptString = jSONObject.getJSONObject("params").optString(f129186o, null);
        if (!TextUtils.isEmpty(strOptString)) {
            C32696b.m132989e(strOptString);
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public C33804b m136830a(C37307a c37307a, Context context) throws Throwable {
        return mo136831b(c37307a, context, "");
    }

    /* renamed from: d */
    public C33804b m136833d(C37307a c37307a, Context context, String str, String str2, boolean z11) throws Throwable {
        C37848d.m155692g(C32376a.f125344x, "Packet: " + str2);
        C33805c c33805c = new C33805c(this.f129192b);
        C33804b c33804b = new C33804b(mo136838m(), mo136835g(c37307a, str, mo136837i()));
        Map<String, String> mapMo136836h = mo136836h(false, str);
        C33806d c33806dM136823c = c33805c.m136823c(c33804b, this.f129191a, mapMo136836h.get("iSr"));
        C33528a.b bVarM135715b = C33528a.m135715b(context, new C33528a.a(str2, mo136836h(c33806dM136823c.m136825b(), str), c33806dM136823c.m136824a()));
        if (bVarM135715b == null) {
            throw new RuntimeException("Response is null.");
        }
        C33804b c33804bM136822b = c33805c.m136822b(new C33806d(m136828k(bVarM135715b), bVarM135715b.f128340c), mapMo136836h.get("iSr"));
        return (c33804bM136822b != null && m136829l(c33804bM136822b.m136814b()) && z11) ? m136833d(c37307a, context, str, str2, false) : c33804bM136822b;
    }

    /* renamed from: f */
    public String m136834f(HashMap<String, String> map, HashMap<String, String> map2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
        }
        if (map2 != null) {
            JSONObject jSONObject3 = new JSONObject();
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                jSONObject3.put(entry2.getKey(), entry2.getValue());
            }
            jSONObject2.put("params", jSONObject3);
        }
        jSONObject.put("data", jSONObject2);
        return jSONObject.toString();
    }

    /* renamed from: h */
    public Map<String, String> mo136836h(boolean z11, String str) {
        HashMap map = new HashMap();
        map.put(f129174c, String.valueOf(z11));
        map.put(f129176e, "alipay.msp.cashier.dispatch.bytes");
        map.put("content-type", "application/octet-stream");
        map.put(f129178g, "2.0");
        map.put(f129179h, "TAOBAO");
        map.put(f129175d, C33803a.m136807a(str));
        map.put(f129180i, "CBC");
        return map;
    }

    /* renamed from: m */
    public String mo136838m() throws JSONException {
        HashMap<String, String> map = new HashMap<>();
        map.put("device", Build.MODEL);
        map.put("namespace", "com.alipay.mobilecashier");
        map.put("api_name", "com.alipay.mcpay");
        map.put(f129183l, mo136839n());
        return m136834f(map, new HashMap<>());
    }

    /* renamed from: n */
    public String mo136839n() {
        return "4.9.0";
    }

    /* renamed from: b */
    public C33804b mo136831b(C37307a c37307a, Context context, String str) throws Throwable {
        return m136832c(c37307a, context, str, C37854j.m155729b(context));
    }

    /* renamed from: g */
    public String mo136835g(C37307a c37307a, String str, JSONObject jSONObject) {
        C37308b c37308bM153502e = C37308b.m153502e();
        C37609c c37609cM154580a = C37609c.m154580a(c37308bM153502e.m153506c());
        JSONObject jSONObjectM155685a = C37847c.m155685a(new JSONObject(), jSONObject);
        try {
            jSONObjectM155685a.put(C32377b.f125350d, str);
            jSONObjectM155685a.put("tid", c37609cM154580a.m154589i());
            jSONObjectM155685a.put(C32377b.f125348b, c37308bM153502e.m153504a().m133002d(c37307a, c37609cM154580a));
            jSONObjectM155685a.put(C32377b.f125351e, C37855k.m155734E(c37307a, c37308bM153502e.m153506c(), C2853a.f2835d));
            jSONObjectM155685a.put(C32377b.f125352f, C37855k.m155754Y(c37308bM153502e.m153506c()));
            jSONObjectM155685a.put(C32377b.f125354h, C32376a.f125326f);
            jSONObjectM155685a.put("utdid", c37308bM153502e.m153507d());
            jSONObjectM155685a.put(C32377b.f125356j, c37609cM154580a.m154588h());
            jSONObjectM155685a.put(C32377b.f125357k, C32696b.m132991g(c37308bM153502e.m153506c()));
        } catch (Throwable th2) {
            C3086a.m4971e(c37307a, C3087b.f3582l, "BodyErr", th2);
            C37848d.m155690e(th2);
        }
        return jSONObjectM155685a.toString();
    }
}
