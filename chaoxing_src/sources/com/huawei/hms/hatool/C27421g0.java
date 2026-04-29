package com.huawei.hms.hatool;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27421g0 {

    /* renamed from: c */
    private static C27421g0 f103222c;

    /* renamed from: a */
    private Context f103223a;

    /* renamed from: b */
    private final Object f103224b = new Object();

    /* renamed from: a */
    public static C27421g0 m110196a() {
        if (f103222c == null) {
            m110198b();
        }
        return f103222c;
    }

    /* renamed from: b */
    private static synchronized void m110198b() {
        if (f103222c == null) {
            f103222c = new C27421g0();
        }
    }

    /* renamed from: a */
    private JSONObject m110197a(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (JSONException unused) {
                C27460v.m110471b("hmsSdk", "Exception occured when transferring bundle to json");
            }
        }
        return jSONObject;
    }

    /* renamed from: b */
    public void m110203b(String str, int i11, String str2, LinkedHashMap<String, String> linkedHashMap) {
        C27414e.m110166a().m110172a(str, i11, str2, m110197a(linkedHashMap), System.currentTimeMillis());
    }

    private C27421g0() {
    }

    /* renamed from: a */
    public void m110199a(Context context) {
        synchronized (this.f103224b) {
            try {
                if (this.f103223a == null) {
                    this.f103223a = context;
                    C27414e.m110166a().m110169a(context);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public void m110200a(String str, int i11) {
        C27414e.m110166a().m110170a(str, i11);
    }

    /* renamed from: a */
    public void m110201a(String str, int i11, String str2, LinkedHashMap<String, String> linkedHashMap) {
        C27414e.m110166a().m110171a(str, i11, str2, m110197a(linkedHashMap));
    }

    /* renamed from: a */
    public void m110202a(String str, Context context, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_constants", str3);
            C27414e.m110166a().m110171a(str, 0, str2, jSONObject);
        } catch (JSONException unused) {
            C27460v.m110479f("hmsSdk", "onEvent():JSON structure Exception!");
        }
    }
}
