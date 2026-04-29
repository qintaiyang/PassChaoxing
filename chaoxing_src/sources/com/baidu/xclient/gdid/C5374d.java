package com.baidu.xclient.gdid;

import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p156a.C5032e;
import com.baidu.mshield.p155b.p156a.C5034g;
import com.baidu.mshield.p155b.p157b.C5035a;
import com.baidu.mshield.p155b.p160e.C5041a;
import com.baidu.xclient.gdid.jni.C5390b;
import com.baidu.xclient.gdid.jni.C5391c;
import com.baidu.xclient.gdid.p202b.C5372a;
import com.baidu.xclient.gdid.p203d.C5375a;
import com.baidu.xclient.gdid.p203d.C5376b;
import com.baidu.xclient.gdid.p204g.C5379a;
import com.baidu.xclient.gdid.p205i.C5382a;
import com.baidu.xclient.gdid.p206j.C5383a;
import com.baidu.xclient.gdid.p206j.C5385c;
import com.baidu.xclient.gdid.p206j.C5386d;
import com.baidu.xclient.gdid.p206j.C5387e;
import com.baidu.xclient.gdid.p206j.HandlerThreadC5384b;
import com.chaoxing.core.util.C6774c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.panoramagl.enumerations.PLCameraParameterType;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.xclient.gdid.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5374d {

    /* renamed from: a */
    public static volatile C5374d f15456a = null;

    /* renamed from: b */
    public static Context f15457b = null;

    /* renamed from: c */
    public static String f15458c = "";

    /* renamed from: d */
    public static String f15459d = "";

    /* renamed from: e */
    public static final HashMap<String, String> f15460e = new HashMap<>();

    /* renamed from: f */
    public C5376b f15461f;

    /* renamed from: h */
    public String f15463h;

    /* renamed from: g */
    public AtomicBoolean f15462g = new AtomicBoolean(false);

    /* renamed from: i */
    public ConcurrentHashMap<String, String> f15464i = new ConcurrentHashMap<>();

    @NBSInstrumented
    /* renamed from: com.baidu.xclient.gdid.d$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C5374d.this.m17011g();
                C5374d.this.m17000a(true, true);
            } catch (Throwable th2) {
                C5386d.m17130a(th2);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @NBSInstrumented
    /* renamed from: com.baidu.xclient.gdid.d$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(C5374d c5374d) {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C5381h.m17100a().m17102a(C5374d.f15457b);
            } catch (Throwable th2) {
                C5386d.m17130a(th2);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static C5374d m16988a() {
        if (f15456a == null) {
            synchronized (C5374d.class) {
                try {
                    if (f15456a == null) {
                        f15456a = new C5374d();
                    }
                } finally {
                }
            }
        }
        return f15456a;
    }

    /* renamed from: b */
    public String m17001b(String str) {
        return C5391c.m17163a(f15457b).m17173d(str);
    }

    /* renamed from: c */
    public String m17006c(String str) {
        try {
            HashMap<String, String> map = f15460e;
            if (map.size() <= 0) {
                return "";
            }
            synchronized (map) {
                try {
                    if (!map.containsKey(str)) {
                        return "";
                    }
                    return map.get(str);
                } finally {
                }
            }
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return "";
        }
    }

    /* renamed from: d */
    public synchronized String[] m17008d() {
        String[] strArr = {"", ""};
        String str = this.f15463h;
        if (TextUtils.isEmpty(str)) {
            return strArr;
        }
        String str2 = this.f15464i.get(str);
        strArr[0] = str;
        strArr[1] = str2;
        return strArr;
    }

    /* renamed from: a */
    public Object m16990a(int i11, Object obj, Object obj2, Object obj3) {
        return C5391c.m17163a(f15457b).m17164a(i11, obj, obj2, obj3);
    }

    /* renamed from: b */
    public void m17002b() {
        try {
            m17012h();
            this.f15462g.set(false);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }

    /* renamed from: c */
    public JSONObject m17007c() {
        try {
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb2 = new StringBuilder();
            m16998a(jSONObject, sb2);
            m16996a(jSONObject);
            m17004b(jSONObject, sb2);
            m17003b(jSONObject);
            jSONObject.put("15057", sb2);
            jSONObject.put("15006", TextUtils.isEmpty(C5391c.m17163a(f15457b).m17165a()) ? 1 : 0);
            return jSONObject;
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return null;
        }
    }

    /* renamed from: e */
    public String m17009e() {
        return "";
    }

    /* renamed from: f */
    public final void m17010f() {
        JSONObject jSONObjectM17007c;
        try {
            if (C5386d.m17131a(f15457b) && C5041a.m15321d(f15457b) && (jSONObjectM17007c = m17007c()) != null) {
                if (!new C5379a(f15457b, null).m17092a(C5386d.m17129a(f15457b, jSONObjectM17007c, "1072101").toString())) {
                    C5381h.m17100a().m17102a(f15457b);
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                C5377e.m17018e().m17059g(jCurrentTimeMillis);
                C5377e.m17018e().m17039c(jCurrentTimeMillis);
            }
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }

    /* renamed from: g */
    public final void m17011g() {
        try {
            this.f15461f = new C5376b();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(C5376b.f15469a);
            f15457b.registerReceiver(this.f15461f, intentFilter);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }

    /* renamed from: h */
    public final void m17012h() {
        try {
            f15457b.unregisterReceiver(this.f15461f);
            this.f15461f = null;
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }

    /* renamed from: a */
    public String m16991a(Context context) {
        try {
            String strM17006c = m17006c("p");
            if (!TextUtils.isEmpty(strM17006c)) {
                return strM17006c;
            }
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
        return context.getPackageName();
    }

    /* renamed from: b */
    public final void m17003b(JSONObject jSONObject) {
        try {
            jSONObject.put("12006", C5041a.m15318c(f15457b, C6774c.f20997b));
        } catch (Throwable unused) {
            try {
                jSONObject.put("12006", -1);
            } catch (Throwable th2) {
                try {
                    C5386d.m17130a(th2);
                } catch (Throwable th3) {
                    C5386d.m17130a(th3);
                }
            }
        }
    }

    /* renamed from: i */
    public final void m17013i() {
        JSONObject jSONObject;
        String strM17079p = C5377e.m17018e().m17079p();
        String strM17084u = C5377e.m17018e().m17084u();
        C5377e.m17018e().m17083t();
        if (TextUtils.isEmpty(strM17084u)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(strM17084u);
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
        }
        if (!TextUtils.isEmpty(strM17079p)) {
            this.f15464i.put(strM17079p, jSONObject.toString());
            this.f15463h = strM17079p;
        }
    }

    /* renamed from: a */
    public String m16992a(String str) {
        return C5391c.m17163a(f15457b).m17166a(str);
    }

    /* renamed from: b */
    public final void m17004b(JSONObject jSONObject, StringBuilder sb2) {
        StringBuilder sb3;
        String str;
        try {
            m16997a(jSONObject, "02018", C5385c.m17126a("02018", m17006c("arid"), sb2));
            jSONObject.put("02015", m17006c("arv"));
            jSONObject.put("02016", m17006c("arl"));
            jSONObject.put("02002", C5391c.m17163a(f15457b).m17176f());
            jSONObject.put("02003", m17006c("mod"));
            jSONObject.put("02004", C5391c.m17163a(f15457b).m17181k());
            jSONObject.put("02005", C5391c.m17163a(f15457b).m17180j());
            jSONObject.put("02006", C5391c.m17163a(f15457b).m17179i());
            jSONObject.put("02007", C5391c.m17163a(f15457b).m17178h());
            jSONObject.put("02008", C5391c.m17163a(f15457b).m17177g());
            jSONObject.put("15023", C5382a.m17104a());
            jSONObject.put("15021", C5382a.m17110c());
            jSONObject.put("15020", C5382a.m17108b());
            jSONObject.put("15022", C5382a.m17113d());
            String strM15282b = C5034g.m15282b(f15457b);
            String strM15284c = C5034g.m15284c(f15457b);
            jSONObject.put("15029", strM15282b);
            jSONObject.put("15030", strM15284c);
            m16997a(jSONObject, "15048", C5390b.m17151a(f15457b).m17152a());
            m16997a(jSONObject, "p", C5032e.m15274c() ? "1" : "0");
            m16997a(jSONObject, "s", C5391c.m17163a(f15457b).m17165a());
            m16997a(jSONObject, "11005", String.valueOf(C5032e.m15273b()));
            String strM15272a = C5032e.m15272a();
            if (!TextUtils.isEmpty(strM15272a)) {
                if (strM15272a.contains("64")) {
                    sb3 = new StringBuilder();
                    str = "64 ";
                } else {
                    sb3 = new StringBuilder();
                    str = "32 ";
                }
                sb3.append(str);
                sb3.append(strM15272a);
                strM15272a = sb3.toString();
            }
            m16997a(jSONObject, "11003", strM15272a);
            m16997a(jSONObject, "02010", C5382a.m17106a(f15457b));
            m16997a(jSONObject, "02012", C5382a.m17109b(f15457b));
            m16997a(jSONObject, "02059", C5391c.m17163a(f15457b).m17174e());
            try {
                C5387e c5387e = new C5387e();
                c5387e.m17140a(10, 10);
                String strGlGetString = c5387e.f15498f.glGetString(7937);
                m16997a(jSONObject, "20081", c5387e.f15498f.glGetString(PLCameraParameterType.PLCameraParameterTypeAllZoom));
                m16997a(jSONObject, "20082", strGlGetString);
                c5387e.m17141b();
            } catch (Throwable th2) {
                C5386d.m17130a(th2);
            }
            m16997a(jSONObject, "12001", C5382a.m17111c(f15457b));
            m16997a(jSONObject, "12007", String.valueOf(C5382a.m17112d(f15457b)));
            m16997a(jSONObject, "06011", String.valueOf(C5382a.m17114e(f15457b)));
            m16997a(jSONObject, "06012", String.valueOf(C5382a.m17117f(f15457b) ? 1 : 0));
        } catch (Throwable th3) {
            C5386d.m17130a(th3);
        }
    }

    /* renamed from: a */
    public void m16993a(Context context, String str, String str2) {
        try {
            if (this.f15462g.get()) {
                return;
            }
            f15457b = context;
            f15458c = str;
            f15459d = str2;
            m17013i();
            this.f15462g.set(true);
            new Thread(new a()).start();
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }

    /* renamed from: b */
    public final void m17005b(boolean z11) {
        if (z11) {
            HandlerThreadC5384b.m17123b().postDelayed(new b(this), 65000L);
        } else {
            C5381h.m17100a().m17102a(f15457b);
        }
    }

    /* renamed from: a */
    public void m16994a(Context context, String str, String str2, HashMap<String, String> map) {
        f15457b = context;
        f15458c = str;
        f15459d = str2;
        if (map != null) {
            HashMap<String, String> map2 = f15460e;
            synchronized (map2) {
                map2.putAll(map);
            }
        }
    }

    /* renamed from: a */
    public void m16995a(HashMap<String, String> map) {
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                synchronized (f15460e) {
                    try {
                        for (String str : map.keySet()) {
                            f15460e.put(str, map.get(str));
                        }
                    } finally {
                    }
                }
            } catch (Throwable th2) {
                C5386d.m17130a(th2);
            }
        }
    }

    /* renamed from: a */
    public final void m16996a(JSONObject jSONObject) {
        try {
            m16997a(jSONObject, "15027", C5372a.m16979a(f15457b));
            m16997a(jSONObject, "15003", C5035a.m15285a(f15457b));
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }

    /* renamed from: a */
    public final void m16997a(JSONObject jSONObject, String str, String str2) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            jSONObject.put(str, str2);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }

    /* renamed from: a */
    public final void m16998a(JSONObject jSONObject, StringBuilder sb2) {
        try {
            m16997a(jSONObject, "15200", "C");
            m16997a(jSONObject, "01001", C5383a.m17121a(f15457b));
            m16997a(jSONObject, "15017", (String) C5386d.m17136c(f15457b).first);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }

    /* renamed from: a */
    public void m16999a(boolean z11) {
        if (C5377e.m17018e().m17085v()) {
            return;
        }
        if (C5377e.m17018e().m17086w()) {
            m17005b(z11);
            return;
        }
        long jM17062h = C5377e.m17018e().m17062h();
        if (System.currentTimeMillis() - jM17062h < C5377e.m17018e().m17066i()) {
            m17005b(z11);
        } else {
            m17010f();
        }
    }

    /* renamed from: a */
    public void m17000a(boolean z11, boolean z12) {
        try {
            C5373c.m16984a().m16985a(f15457b);
            m16999a(z11);
            if (z12) {
                long jM17074l = C5377e.m17018e().m17074l();
                long jM17076m = C5377e.m17018e().m17076m();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j11 = jCurrentTimeMillis - jM17074l;
                if (j11 >= jM17076m) {
                    C5377e.m17018e().m17049e(jCurrentTimeMillis);
                } else {
                    jM17076m -= j11;
                }
                C5375a.m17014a(f15457b, jM17076m);
            }
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }
}
