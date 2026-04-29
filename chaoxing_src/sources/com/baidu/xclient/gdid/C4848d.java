package com.baidu.xclient.gdid;

import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.baidu.mshield.p122b.p123a.C4506e;
import com.baidu.mshield.p122b.p123a.C4508g;
import com.baidu.mshield.p122b.p124b.C4509a;
import com.baidu.mshield.p122b.p127e.C4515a;
import com.baidu.xclient.gdid.jni.C4864b;
import com.baidu.xclient.gdid.jni.C4865c;
import com.baidu.xclient.gdid.p169b.C4846a;
import com.baidu.xclient.gdid.p170d.C4849a;
import com.baidu.xclient.gdid.p170d.C4850b;
import com.baidu.xclient.gdid.p171g.C4853a;
import com.baidu.xclient.gdid.p172i.C4856a;
import com.baidu.xclient.gdid.p173j.C4857a;
import com.baidu.xclient.gdid.p173j.C4859c;
import com.baidu.xclient.gdid.p173j.C4860d;
import com.baidu.xclient.gdid.p173j.C4861e;
import com.baidu.xclient.gdid.p173j.HandlerThreadC4858b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.xclient.gdid.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4848d {

    /* renamed from: a */
    public static volatile C4848d f13729a = null;

    /* renamed from: b */
    public static Context f13730b = null;

    /* renamed from: c */
    public static String f13731c = "";

    /* renamed from: d */
    public static String f13732d = "";

    /* renamed from: e */
    public static final HashMap<String, String> f13733e = new HashMap<>();

    /* renamed from: f */
    public C4850b f13734f;

    /* renamed from: h */
    public String f13736h;

    /* renamed from: g */
    public AtomicBoolean f13735g = new AtomicBoolean(false);

    /* renamed from: i */
    public ConcurrentHashMap<String, String> f13737i = new ConcurrentHashMap<>();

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
                C4848d.this.m13730g();
                C4848d.this.m13719a(true, true);
            } catch (Throwable th) {
                C4860d.m13849a(th);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @NBSInstrumented
    /* renamed from: com.baidu.xclient.gdid.d$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(C4848d c4848d) {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C4855h.m13819a().m13821a(C4848d.f13730b);
            } catch (Throwable th) {
                C4860d.m13849a(th);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static C4848d m13707a() {
        if (f13729a == null) {
            synchronized (C4848d.class) {
                try {
                    if (f13729a == null) {
                        f13729a = new C4848d();
                    }
                } finally {
                }
            }
        }
        return f13729a;
    }

    /* renamed from: b */
    public String m13720b(String str) {
        return C4865c.m13882a(f13730b).m13892d(str);
    }

    /* renamed from: c */
    public String m13725c(String str) {
        try {
            HashMap<String, String> map = f13733e;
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
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return "";
        }
    }

    /* renamed from: d */
    public synchronized String[] m13727d() {
        String[] strArr = {"", ""};
        String str = this.f13736h;
        if (TextUtils.isEmpty(str)) {
            return strArr;
        }
        String str2 = this.f13737i.get(str);
        strArr[0] = str;
        strArr[1] = str2;
        return strArr;
    }

    /* renamed from: a */
    public Object m13709a(int i9, Object obj, Object obj2, Object obj3) {
        return C4865c.m13882a(f13730b).m13883a(i9, obj, obj2, obj3);
    }

    /* renamed from: b */
    public void m13721b() {
        try {
            m13731h();
            this.f13735g.set(false);
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }

    /* renamed from: c */
    public JSONObject m13726c() {
        try {
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb = new StringBuilder();
            m13717a(jSONObject, sb);
            m13715a(jSONObject);
            m13723b(jSONObject, sb);
            m13722b(jSONObject);
            jSONObject.put("15057", sb);
            jSONObject.put("15006", TextUtils.isEmpty(C4865c.m13882a(f13730b).m13884a()) ? 1 : 0);
            return jSONObject;
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return null;
        }
    }

    /* renamed from: e */
    public String m13728e() {
        return "";
    }

    /* renamed from: f */
    public final void m13729f() {
        JSONObject jSONObjectM13726c;
        try {
            if (C4860d.m13850a(f13730b) && C4515a.m12040d(f13730b) && (jSONObjectM13726c = m13726c()) != null) {
                if (!new C4853a(f13730b, null).m13811a(C4860d.m13848a(f13730b, jSONObjectM13726c, "1072101").toString())) {
                    C4855h.m13819a().m13821a(f13730b);
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                C4851e.m13737e().m13778g(jCurrentTimeMillis);
                C4851e.m13737e().m13758c(jCurrentTimeMillis);
            }
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }

    /* renamed from: g */
    public final void m13730g() {
        try {
            this.f13734f = new C4850b();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(C4850b.f13742a);
            f13730b.registerReceiver(this.f13734f, intentFilter);
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }

    /* renamed from: h */
    public final void m13731h() {
        try {
            f13730b.unregisterReceiver(this.f13734f);
            this.f13734f = null;
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }

    /* renamed from: a */
    public String m13710a(Context context) {
        try {
            String strM13725c = m13725c("p");
            if (!TextUtils.isEmpty(strM13725c)) {
                return strM13725c;
            }
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
        return context.getPackageName();
    }

    /* renamed from: b */
    public final void m13722b(JSONObject jSONObject) {
        try {
            jSONObject.put("12006", C4515a.m12037c(f13730b, "screen_brightness"));
        } catch (Throwable unused) {
            try {
                jSONObject.put("12006", -1);
            } catch (Throwable th) {
                try {
                    C4860d.m13849a(th);
                } catch (Throwable th2) {
                    C4860d.m13849a(th2);
                }
            }
        }
    }

    /* renamed from: i */
    public final void m13732i() {
        JSONObject jSONObject;
        String strM13798p = C4851e.m13737e().m13798p();
        String strM13803u = C4851e.m13737e().m13803u();
        C4851e.m13737e().m13802t();
        if (TextUtils.isEmpty(strM13803u)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(strM13803u);
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
        }
        if (!TextUtils.isEmpty(strM13798p)) {
            this.f13737i.put(strM13798p, jSONObject.toString());
            this.f13736h = strM13798p;
        }
    }

    /* renamed from: a */
    public String m13711a(String str) {
        return C4865c.m13882a(f13730b).m13885a(str);
    }

    /* renamed from: b */
    public final void m13723b(JSONObject jSONObject, StringBuilder sb) {
        StringBuilder sb2;
        String str;
        try {
            m13716a(jSONObject, "02018", C4859c.m13845a("02018", m13725c("arid"), sb));
            jSONObject.put("02015", m13725c("arv"));
            jSONObject.put("02016", m13725c("arl"));
            jSONObject.put("02002", C4865c.m13882a(f13730b).m13895f());
            jSONObject.put("02003", m13725c("mod"));
            jSONObject.put("02004", C4865c.m13882a(f13730b).m13900k());
            jSONObject.put("02005", C4865c.m13882a(f13730b).m13899j());
            jSONObject.put("02006", C4865c.m13882a(f13730b).m13898i());
            jSONObject.put("02007", C4865c.m13882a(f13730b).m13897h());
            jSONObject.put("02008", C4865c.m13882a(f13730b).m13896g());
            jSONObject.put("15023", C4856a.m13823a());
            jSONObject.put("15021", C4856a.m13829c());
            jSONObject.put("15020", C4856a.m13827b());
            jSONObject.put("15022", C4856a.m13832d());
            String strM12001b = C4508g.m12001b(f13730b);
            String strM12003c = C4508g.m12003c(f13730b);
            jSONObject.put("15029", strM12001b);
            jSONObject.put("15030", strM12003c);
            m13716a(jSONObject, "15048", C4864b.m13870a(f13730b).m13871a());
            m13716a(jSONObject, "p", C4506e.m11993c() ? "1" : "0");
            m13716a(jSONObject, "s", C4865c.m13882a(f13730b).m13884a());
            m13716a(jSONObject, "11005", String.valueOf(C4506e.m11992b()));
            String strM11991a = C4506e.m11991a();
            if (!TextUtils.isEmpty(strM11991a)) {
                if (strM11991a.contains("64")) {
                    sb2 = new StringBuilder();
                    str = "64 ";
                } else {
                    sb2 = new StringBuilder();
                    str = "32 ";
                }
                sb2.append(str);
                sb2.append(strM11991a);
                strM11991a = sb2.toString();
            }
            m13716a(jSONObject, "11003", strM11991a);
            m13716a(jSONObject, "02010", C4856a.m13825a(f13730b));
            m13716a(jSONObject, "02012", C4856a.m13828b(f13730b));
            m13716a(jSONObject, "02059", C4865c.m13882a(f13730b).m13893e());
            try {
                C4861e c4861e = new C4861e();
                c4861e.m13859a(10, 10);
                String strGlGetString = c4861e.f13771f.glGetString(7937);
                m13716a(jSONObject, "20081", c4861e.f13771f.glGetString(7936));
                m13716a(jSONObject, "20082", strGlGetString);
                c4861e.m13860b();
            } catch (Throwable th) {
                C4860d.m13849a(th);
            }
            m13716a(jSONObject, "12001", C4856a.m13830c(f13730b));
            m13716a(jSONObject, "12007", String.valueOf(C4856a.m13831d(f13730b)));
            m13716a(jSONObject, "06011", String.valueOf(C4856a.m13833e(f13730b)));
            m13716a(jSONObject, "06012", String.valueOf(C4856a.m13836f(f13730b) ? 1 : 0));
        } catch (Throwable th2) {
            C4860d.m13849a(th2);
        }
    }

    /* renamed from: a */
    public void m13712a(Context context, String str, String str2) {
        try {
            if (this.f13735g.get()) {
                return;
            }
            f13730b = context;
            f13731c = str;
            f13732d = str2;
            m13732i();
            this.f13735g.set(true);
            new Thread(new a()).start();
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }

    /* renamed from: b */
    public final void m13724b(boolean z9) {
        if (z9) {
            HandlerThreadC4858b.m13842b().postDelayed(new b(this), 65000L);
        } else {
            C4855h.m13819a().m13821a(f13730b);
        }
    }

    /* renamed from: a */
    public void m13713a(Context context, String str, String str2, HashMap<String, String> map) {
        f13730b = context;
        f13731c = str;
        f13732d = str2;
        if (map != null) {
            HashMap<String, String> map2 = f13733e;
            synchronized (map2) {
                map2.putAll(map);
            }
        }
    }

    /* renamed from: a */
    public void m13714a(HashMap<String, String> map) {
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                synchronized (f13733e) {
                    try {
                        for (String str : map.keySet()) {
                            f13733e.put(str, map.get(str));
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                C4860d.m13849a(th);
            }
        }
    }

    /* renamed from: a */
    public final void m13715a(JSONObject jSONObject) {
        try {
            m13716a(jSONObject, "15027", C4846a.m13698a(f13730b));
            m13716a(jSONObject, "15003", C4509a.m12004a(f13730b));
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }

    /* renamed from: a */
    public final void m13716a(JSONObject jSONObject, String str, String str2) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            jSONObject.put(str, str2);
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }

    /* renamed from: a */
    public final void m13717a(JSONObject jSONObject, StringBuilder sb) {
        try {
            m13716a(jSONObject, "15200", "C");
            m13716a(jSONObject, "01001", C4857a.m13840a(f13730b));
            m13716a(jSONObject, "15017", (String) C4860d.m13855c(f13730b).first);
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }

    /* renamed from: a */
    public void m13718a(boolean z9) {
        if (C4851e.m13737e().m13804v()) {
            return;
        }
        if (C4851e.m13737e().m13805w()) {
            m13724b(z9);
            return;
        }
        long jM13781h = C4851e.m13737e().m13781h();
        if (System.currentTimeMillis() - jM13781h < C4851e.m13737e().m13785i()) {
            m13724b(z9);
        } else {
            m13729f();
        }
    }

    /* renamed from: a */
    public void m13719a(boolean z9, boolean z10) {
        try {
            C4847c.m13703a().m13704a(f13730b);
            m13718a(z9);
            if (z10) {
                long jM13793l = C4851e.m13737e().m13793l();
                long jM13795m = C4851e.m13737e().m13795m();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j9 = jCurrentTimeMillis - jM13793l;
                if (j9 >= jM13795m) {
                    C4851e.m13737e().m13768e(jCurrentTimeMillis);
                } else {
                    jM13795m -= j9;
                }
                C4849a.m13733a(f13730b, jM13795m);
            }
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }
}
