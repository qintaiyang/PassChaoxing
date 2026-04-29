package com.baidu.sec.privacy.p197d;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.sec.privacy.p196b.C5323b;
import com.baidu.sec.privacy.p200f.C5331a;
import com.baidu.sec.privacy.p200f.C5333c;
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
public class C5325a {

    /* renamed from: a */
    public static JSONObject f15363a = null;

    /* renamed from: b */
    public static boolean f15364b = true;

    /* renamed from: c */
    public static SharedPreferences f15365c = null;

    /* renamed from: d */
    public static SharedPreferences.Editor f15366d = null;

    /* renamed from: e */
    public static String f15367e = "sofire";

    /* renamed from: f */
    public static HashSet<Integer> f15368f = new HashSet<>();

    /* renamed from: g */
    public static HashSet<Integer> f15369g = new HashSet<>();

    /* renamed from: h */
    public static boolean f15370h = true;

    /* renamed from: i */
    public static SharedPreferences.OnSharedPreferenceChangeListener f15371i = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.d.a$a */
    public class a implements SharedPreferences.OnSharedPreferenceChangeListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.baidu.sec.privacy.d.a$a$a, reason: collision with other inner class name */
        public class RunnableC42047a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ SharedPreferences f15372a;

            /* renamed from: b */
            public final /* synthetic */ String f15373b;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42047a(a aVar, SharedPreferences sharedPreferences, String str) {
                this.f15372a = sharedPreferences;
                this.f15373b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C5325a.m16805c(this.f15372a.getString(this.f15373b, ""));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if (C5326b.f15375b.equals(str)) {
                new Thread(new RunnableC42047a(this, sharedPreferences, str)).start();
            }
        }
    }

    /* renamed from: a */
    public static boolean m16796a() {
        return f15364b;
    }

    /* renamed from: b */
    public static void m16799b(String str) {
        try {
            SharedPreferences sharedPreferences = C5323b.m16781a().getSharedPreferences("prv_config", 0);
            f15365c = sharedPreferences;
            f15366d = sharedPreferences.edit();
            f15367e = str;
            m16805c(C5326b.m16807a(str, f15371i));
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
        }
    }

    /* renamed from: c */
    public static void m16805c(String str) {
        try {
            f15363a = null;
            f15368f.clear();
            f15369g.clear();
            f15370h = true;
            try {
                f15363a = new JSONObject(str);
            } catch (Throwable unused) {
                f15363a = new JSONObject();
            }
            m16804c();
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
        }
    }

    /* renamed from: a */
    public static boolean m16797a(int i11) {
        try {
            return f15369g.contains(Integer.valueOf(i11));
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
            return false;
        }
    }

    /* renamed from: a */
    public static String m16795a(String str, String str2) {
        try {
            String string = f15365c.getString(str, str2);
            if (TextUtils.isEmpty(string)) {
                return str2;
            }
            try {
                return C5331a.m16852a(string);
            } catch (Exception unused) {
                return str2;
            }
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
            return str2;
        }
    }

    /* renamed from: b */
    public static boolean m16803b(int i11) {
        try {
            if (C5326b.m16811b(f15367e)) {
                return !f15368f.contains(Integer.valueOf(i11));
            }
            return false;
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m16798a(String str) {
        return f15365c.contains(str);
    }

    /* renamed from: a */
    public static long m16794a(String str, long j11) {
        return f15365c.getLong(str, j11);
    }

    /* renamed from: c */
    public static void m16804c() {
        if (f15363a.optInt("0", 1) == 1) {
            f15364b = true;
        } else {
            f15364b = false;
        }
        JSONArray jSONArrayOptJSONArray = f15363a.optJSONArray("1");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i11 = 0; i11 < length; i11++) {
                try {
                    f15368f.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(i11)));
                } catch (JSONException unused) {
                }
            }
        }
        JSONArray jSONArrayOptJSONArray2 = f15363a.optJSONArray("3");
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i12 = 0; i12 < length2; i12++) {
                try {
                    f15369g.add(Integer.valueOf(jSONArrayOptJSONArray2.getInt(i12)));
                } catch (JSONException unused2) {
                }
            }
        }
        if (f15363a.optInt("4", 1) == 1) {
            f15370h = true;
        } else {
            f15370h = false;
        }
    }

    /* renamed from: a */
    public static int m16793a(String str, int i11) {
        return f15365c.getInt(str, i11);
    }

    /* renamed from: b */
    public static void m16801b(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            f15366d.putString(str, C5331a.m16853a(str2.getBytes()));
            f15366d.putLong(str + "la_in", System.currentTimeMillis());
            f15366d.commit();
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
        }
    }

    /* renamed from: b */
    public static void m16800b(String str, int i11) {
        try {
            f15366d.putInt(str, i11);
            f15366d.putLong(str + "la_in", System.currentTimeMillis());
            f15366d.commit();
        } catch (Throwable th2) {
            C5333c.m16870a(th2);
        }
    }

    /* renamed from: b */
    public static boolean m16802b() {
        return f15370h;
    }
}
