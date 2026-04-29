package p234i2;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import b2.a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p026c2.C2655a;
import p026c2.C2656b;
import p180d2.C5692a;
import p180d2.C5693b;
import p192e2.C5793b;
import p224h2.C5978a;
import p264l2.C6120a;
import p264l2.C6121b;
import p274m2.C6221c;
import p284n2.C6270c;
import p284n2.C6271d;
import p284n2.C6277j;
import p284n2.C6278k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i2.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC6021e {

    /* renamed from: c */
    public static final String f18727c = "msp-gzip";

    /* renamed from: d */
    public static final String f18728d = "Msp-Param";

    /* renamed from: e */
    public static final String f18729e = "Operation-Type";

    /* renamed from: f */
    public static final String f18730f = "content-type";

    /* renamed from: g */
    public static final String f18731g = "Version";

    /* renamed from: h */
    public static final String f18732h = "AppId";

    /* renamed from: i */
    public static final String f18733i = "des-mode";

    /* renamed from: j */
    public static final String f18734j = "namespace";

    /* renamed from: k */
    public static final String f18735k = "api_name";

    /* renamed from: l */
    public static final String f18736l = "api_version";

    /* renamed from: m */
    public static final String f18737m = "data";

    /* renamed from: n */
    public static final String f18738n = "params";

    /* renamed from: o */
    public static final String f18739o = "public_key";

    /* renamed from: p */
    public static final String f18740p = "device";

    /* renamed from: q */
    public static final String f18741q = "action";

    /* renamed from: r */
    public static final String f18742r = "type";

    /* renamed from: s */
    public static final String f18743s = "method";

    /* renamed from: a */
    public boolean f18744a = true;

    /* renamed from: b */
    public boolean f18745b = true;

    /* renamed from: e */
    public static String m20297e(C5978a.b bVar, String str) {
        Map<String, List<String>> map;
        List<String> list;
        if (bVar == null || str == null || (map = bVar.f18658a) == null || (list = map.get(str)) == null) {
            return null;
        }
        return TextUtils.join(",", list);
    }

    /* renamed from: c */
    public C6018b m20303c(C6120a c6120a, Context context, String str, String str2) throws Throwable {
        return m20304d(c6120a, context, str, str2, true);
    }

    /* renamed from: i */
    public abstract JSONObject mo20308i() throws JSONException;

    /* renamed from: j */
    public static JSONObject m20298j(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", str);
        jSONObject2.put(f18743s, str2);
        jSONObject.put("action", jSONObject2);
        return jSONObject;
    }

    /* renamed from: k */
    public static boolean m20299k(C5978a.b bVar) {
        return Boolean.valueOf(m20297e(bVar, f18727c)).booleanValue();
    }

    /* renamed from: l */
    public static boolean m20300l(String str) throws JSONException {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            jSONObject = new JSONObject(str).getJSONObject(f18737m);
        } catch (JSONException e10) {
            C6271d.m20878e(e10);
        }
        if (!jSONObject.has("params")) {
            return false;
        }
        String strOptString = jSONObject.getJSONObject("params").optString(f18739o, null);
        if (!TextUtils.isEmpty(strOptString)) {
            C5793b.m19443e(strOptString);
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public C6018b m20301a(C6120a c6120a, Context context) throws Throwable {
        return mo20302b(c6120a, context, "");
    }

    /* renamed from: d */
    public C6018b m20304d(C6120a c6120a, Context context, String str, String str2, boolean z9) throws Throwable {
        C6271d.m20880g(C5692a.f17686x, "Packet: " + str2);
        C6019c c6019c = new C6019c(this.f18745b);
        C6018b c6018b = new C6018b(mo20309m(), mo20306g(c6120a, str, mo20308i()));
        Map<String, String> mapMo20307h = mo20307h(false, str);
        C6020d c6020dM20294c = c6019c.m20294c(c6018b, this.f18744a, mapMo20307h.get("iSr"));
        C5978a.b bVarM20101b = C5978a.m20101b(context, new C5978a.a(str2, mo20307h(c6020dM20294c.m20296b(), str), c6020dM20294c.m20295a()));
        if (bVarM20101b == null) {
            throw new RuntimeException("Response is null.");
        }
        C6018b c6018bM20293b = c6019c.m20293b(new C6020d(m20299k(bVarM20101b), bVarM20101b.f18660c), mapMo20307h.get("iSr"));
        return (c6018bM20293b != null && m20300l(c6018bM20293b.m20285b()) && z9) ? m20304d(c6120a, context, str, str2, false) : c6018bM20293b;
    }

    /* renamed from: f */
    public String m20305f(HashMap<String, String> map, HashMap<String, String> map2) throws JSONException {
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
        jSONObject.put(f18737m, jSONObject2);
        return jSONObject.toString();
    }

    /* renamed from: h */
    public Map<String, String> mo20307h(boolean z9, String str) {
        HashMap map = new HashMap();
        map.put(f18727c, String.valueOf(z9));
        map.put(f18729e, "alipay.msp.cashier.dispatch.bytes");
        map.put(f18730f, "application/octet-stream");
        map.put(f18731g, "2.0");
        map.put(f18732h, "TAOBAO");
        map.put(f18728d, C6017a.m20278a(str));
        map.put(f18733i, "CBC");
        return map;
    }

    /* renamed from: m */
    public String mo20309m() throws JSONException {
        HashMap<String, String> map = new HashMap<>();
        map.put(f18740p, Build.MODEL);
        map.put("namespace", "com.alipay.mobilecashier");
        map.put(f18735k, "com.alipay.mcpay");
        map.put(f18736l, mo20310n());
        return m20305f(map, new HashMap<>());
    }

    /* renamed from: n */
    public String mo20310n() {
        return "4.9.0";
    }

    /* renamed from: b */
    public C6018b mo20302b(C6120a c6120a, Context context, String str) throws Throwable {
        return m20303c(c6120a, context, str, C6277j.m20917b(context));
    }

    /* renamed from: g */
    public String mo20306g(C6120a c6120a, String str, JSONObject jSONObject) throws JSONException {
        C6121b c6121bM20536e = C6121b.m20536e();
        C6221c c6221cM20671a = C6221c.m20671a(c6121bM20536e.m20540c());
        JSONObject jSONObjectM20873a = C6270c.m20873a(new JSONObject(), jSONObject);
        try {
            jSONObjectM20873a.put(C5693b.f17692d, str);
            jSONObjectM20873a.put("tid", c6221cM20671a.m20680i());
            jSONObjectM20873a.put(C5693b.f17690b, c6121bM20536e.m20538a().m19456d(c6120a, c6221cM20671a));
            jSONObjectM20873a.put(C5693b.f17693e, C6278k.m20922E(c6120a, c6121bM20536e.m20540c(), a.d));
            jSONObjectM20873a.put(C5693b.f17694f, C6278k.m20942Y(c6121bM20536e.m20540c()));
            jSONObjectM20873a.put(C5693b.f17696h, C5692a.f17668f);
            jSONObjectM20873a.put(C5693b.f17695g, c6121bM20536e.m20541d());
            jSONObjectM20873a.put(C5693b.f17698j, c6221cM20671a.m20679h());
            jSONObjectM20873a.put(C5693b.f17699k, C5793b.m19445g(c6121bM20536e.m20540c()));
        } catch (Throwable th) {
            C2655a.m2065e(c6120a, C2656b.f2125l, "BodyErr", th);
            C6271d.m20878e(th);
        }
        return jSONObjectM20873a.toString();
    }
}
