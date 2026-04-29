package com.baidu.sec.privacy.p164d;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.geofence.GeoFence;
import com.baidu.sec.privacy.p163b.C4797b;
import com.baidu.sec.privacy.p167f.C4805a;
import com.baidu.sec.privacy.p167f.C4807c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4799a {

    /* renamed from: a */
    public static JSONObject f13636a = null;

    /* renamed from: b */
    public static boolean f13637b = true;

    /* renamed from: c */
    public static SharedPreferences f13638c = null;

    /* renamed from: d */
    public static SharedPreferences.Editor f13639d = null;

    /* renamed from: e */
    public static String f13640e = "sofire";

    /* renamed from: f */
    public static HashSet<Integer> f13641f = new HashSet<>();

    /* renamed from: g */
    public static HashSet<Integer> f13642g = new HashSet<>();

    /* renamed from: h */
    public static boolean f13643h = true;

    /* renamed from: i */
    public static SharedPreferences.OnSharedPreferenceChangeListener f13644i = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.d.a$a */
    public class a implements SharedPreferences.OnSharedPreferenceChangeListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.baidu.sec.privacy.d.a$a$a, reason: collision with other inner class name */
        public class RunnableC7980a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ SharedPreferences f13645a;

            /* renamed from: b */
            public final /* synthetic */ String f13646b;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC7980a(a aVar, SharedPreferences sharedPreferences, String str) {
                this.f13645a = sharedPreferences;
                this.f13646b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C4799a.m13524c(this.f13645a.getString(this.f13646b, ""));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if (C4800b.f13648b.equals(str)) {
                new Thread(new RunnableC7980a(this, sharedPreferences, str)).start();
            }
        }
    }

    /* renamed from: a */
    public static boolean m13515a() {
        return f13637b;
    }

    /* renamed from: b */
    public static void m13518b(String str) {
        try {
            SharedPreferences sharedPreferences = C4797b.m13500a().getSharedPreferences("prv_config", 0);
            f13638c = sharedPreferences;
            f13639d = sharedPreferences.edit();
            f13640e = str;
            m13524c(C4800b.m13526a(str, f13644i));
        } catch (Throwable th) {
            C4807c.m13589a(th);
        }
    }

    /* renamed from: c */
    public static void m13524c(String str) {
        try {
            f13636a = null;
            f13641f.clear();
            f13642g.clear();
            f13643h = true;
            try {
                f13636a = new JSONObject(str);
            } catch (Throwable unused) {
                f13636a = new JSONObject();
            }
            m13523c();
        } catch (Throwable th) {
            C4807c.m13589a(th);
        }
    }

    /* renamed from: a */
    public static boolean m13516a(int i9) {
        try {
            return f13642g.contains(Integer.valueOf(i9));
        } catch (Throwable th) {
            C4807c.m13589a(th);
            return false;
        }
    }

    /* renamed from: a */
    public static String m13514a(String str, String str2) {
        try {
            String string = f13638c.getString(str, str2);
            if (TextUtils.isEmpty(string)) {
                return str2;
            }
            try {
                return C4805a.m13571a(string);
            } catch (Exception unused) {
                return str2;
            }
        } catch (Throwable th) {
            C4807c.m13589a(th);
            return str2;
        }
    }

    /* renamed from: b */
    public static boolean m13522b(int i9) {
        try {
            if (C4800b.m13530b(f13640e)) {
                return !f13641f.contains(Integer.valueOf(i9));
            }
            return false;
        } catch (Throwable th) {
            C4807c.m13589a(th);
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m13517a(String str) {
        return f13638c.contains(str);
    }

    /* renamed from: a */
    public static long m13513a(String str, long j9) {
        return f13638c.getLong(str, j9);
    }

    /* renamed from: c */
    public static void m13523c() {
        if (f13636a.optInt("0", 1) == 1) {
            f13637b = true;
        } else {
            f13637b = false;
        }
        JSONArray jSONArrayOptJSONArray = f13636a.optJSONArray("1");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i9 = 0; i9 < length; i9++) {
                try {
                    f13641f.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(i9)));
                } catch (JSONException unused) {
                }
            }
        }
        JSONArray jSONArrayOptJSONArray2 = f13636a.optJSONArray("3");
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i10 = 0; i10 < length2; i10++) {
                try {
                    f13642g.add(Integer.valueOf(jSONArrayOptJSONArray2.getInt(i10)));
                } catch (JSONException unused2) {
                }
            }
        }
        if (f13636a.optInt(GeoFence.BUNDLE_KEY_LOCERRORCODE, 1) == 1) {
            f13643h = true;
        } else {
            f13643h = false;
        }
    }

    /* renamed from: a */
    public static int m13512a(String str, int i9) {
        return f13638c.getInt(str, i9);
    }

    /* renamed from: b */
    public static void m13520b(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            f13639d.putString(str, C4805a.m13572a(str2.getBytes()));
            f13639d.putLong(str + "la_in", System.currentTimeMillis());
            f13639d.commit();
        } catch (Throwable th) {
            C4807c.m13589a(th);
        }
    }

    /* renamed from: b */
    public static void m13519b(String str, int i9) {
        try {
            f13639d.putInt(str, i9);
            f13639d.putLong(str + "la_in", System.currentTimeMillis());
            f13639d.commit();
        } catch (Throwable th) {
            C4807c.m13589a(th);
        }
    }

    /* renamed from: b */
    public static boolean m13521b() {
        return f13643h;
    }
}
