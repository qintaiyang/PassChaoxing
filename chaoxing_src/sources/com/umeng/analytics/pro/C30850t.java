package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30850t {

    /* renamed from: a */
    private static final int f118664a = 0;

    /* renamed from: b */
    private static final int f118665b = 1;

    /* renamed from: c */
    private static final int f118666c = 2;

    /* renamed from: d */
    private static final int f118667d = 3;

    /* renamed from: e */
    private final long f118668e;

    /* renamed from: a */
    public static C30850t m125779a() {
        return a.f118669a;
    }

    /* renamed from: b */
    public void m125785b(JSONObject jSONObject, Context context) {
        int iM125783a = m125783a(context);
        if (iM125783a == 1) {
            if (jSONObject.has(C30836f.f118319L)) {
                jSONObject.remove(C30836f.f118319L);
            }
            if (jSONObject.has(C30836f.f118387n)) {
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray(C30836f.f118387n);
                    int length = jSONArray.length();
                    for (int i11 = 0; i11 < length; i11++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                        if (jSONObject2.has(C30836f.f118335aA)) {
                            jSONObject2.remove(C30836f.f118335aA);
                        }
                        if (jSONObject2.has(C30836f.f118336aB)) {
                            jSONObject2.remove(C30836f.f118336aB);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
            C30841k.m125646a(context).m125663a(false, true);
            return;
        }
        if (iM125783a == 2) {
            if (jSONObject.has(C30836f.f118319L)) {
                jSONObject.remove(C30836f.f118319L);
            }
            if (jSONObject.has(C30836f.f118387n)) {
                jSONObject.remove(C30836f.f118387n);
            }
            try {
                jSONObject.put(C30836f.f118387n, m125782c());
            } catch (Exception unused2) {
            }
            C30841k.m125646a(context).m125663a(false, true);
            return;
        }
        if (iM125783a == 3) {
            if (jSONObject.has(C30836f.f118319L)) {
                jSONObject.remove(C30836f.f118319L);
            }
            jSONObject.remove(C30836f.f118387n);
            C30841k.m125646a(context).m125663a(false, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.t$a */
    public static class a {

        /* renamed from: a */
        public static final C30850t f118669a = new C30850t();

        private a() {
        }
    }

    private C30850t() {
        this.f118668e = 60000L;
    }

    /* renamed from: c */
    private JSONArray m125782c() {
        JSONArray jSONArray = new JSONArray();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", C30731aa.m125089a().m125104d(UMGlobalContext.getAppContext(null)));
            jSONObject.put("start_time", jCurrentTimeMillis);
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
        return jSONArray;
    }

    /* renamed from: a */
    public int m125783a(Context context) {
        return Integer.valueOf(UMEnvelopeBuild.imprintProperty(context, "defcon", String.valueOf(0))).intValue();
    }

    /* renamed from: a */
    private void m125780a(JSONObject jSONObject, boolean z11) {
        if (!z11 && jSONObject.has(C30836f.f118387n)) {
            jSONObject.remove(C30836f.f118387n);
        }
        if (jSONObject.has(C30836f.f118319L)) {
            jSONObject.remove(C30836f.f118319L);
        }
        if (jSONObject.has("error")) {
            jSONObject.remove("error");
        }
        if (jSONObject.has("ekv")) {
            jSONObject.remove("ekv");
        }
        if (jSONObject.has(C30836f.f118333Z)) {
            jSONObject.remove(C30836f.f118333Z);
        }
        if (jSONObject.has(C30836f.f118319L)) {
            jSONObject.remove(C30836f.f118319L);
        }
        if (jSONObject.has("userlevel")) {
            jSONObject.remove("userlevel");
        }
    }

    /* renamed from: a */
    public void m125784a(JSONObject jSONObject, Context context) {
        int iM125783a = m125783a(context);
        if (iM125783a == 1) {
            m125780a(jSONObject, true);
            C30841k.m125646a(context).m125669b(false, true);
        } else {
            if (iM125783a == 2) {
                jSONObject.remove(C30836f.f118387n);
                try {
                    jSONObject.put(C30836f.f118387n, m125781b());
                } catch (Exception unused) {
                }
                m125780a(jSONObject, true);
                C30841k.m125646a(context).m125669b(false, true);
                return;
            }
            if (iM125783a == 3) {
                m125780a(jSONObject, false);
                C30841k.m125646a(context).m125669b(false, true);
            }
        }
    }

    /* renamed from: b */
    private JSONArray m125781b() {
        JSONArray jSONArray = new JSONArray();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", C30731aa.m125089a().m125096a(UMGlobalContext.getAppContext(null)));
            jSONObject.put("start_time", jCurrentTimeMillis);
            jSONObject.put("end_time", jCurrentTimeMillis + 60000);
            jSONObject.put("duration", 60000L);
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
        return jSONArray;
    }
}
