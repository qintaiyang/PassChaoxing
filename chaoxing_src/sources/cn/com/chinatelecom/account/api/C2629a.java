package cn.com.chinatelecom.account.api;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.p020a.C2633d;
import cn.com.chinatelecom.account.api.p021b.C2635a;
import cn.com.chinatelecom.account.api.p022c.C2643c;
import cn.com.chinatelecom.account.api.p023d.C2651b;
import cn.com.chinatelecom.account.api.p023d.C2655f;
import cn.com.chinatelecom.account.api.p023d.C2656g;
import cn.com.chinatelecom.account.api.p023d.C2659j;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONObject;

/* renamed from: cn.com.chinatelecom.account.api.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2629a {

    /* renamed from: a */
    public static String f2078a = "";

    /* renamed from: b */
    public static String f2079b = "";

    /* renamed from: c */
    public static Context f2080c = null;

    /* renamed from: d */
    public static InterfaceC2649d f2081d = null;

    /* renamed from: e */
    public static boolean f2082e = false;

    /* renamed from: f */
    public static Handler f2083f = new Handler(Looper.getMainLooper());

    /* renamed from: g */
    private static final String f2084g = "a";

    /* renamed from: h */
    private static volatile C2629a f2085h;

    /* renamed from: a */
    public static C2629a m2075a() {
        if (f2085h == null) {
            synchronized (C2629a.class) {
                try {
                    if (f2085h == null) {
                        f2085h = new C2629a();
                    }
                } finally {
                }
            }
        }
        return f2085h;
    }

    /* renamed from: a */
    public void m2079a(Context context, String str, String str2, InterfaceC2649d interfaceC2649d) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null!");
        }
        if (str == null) {
            throw new IllegalArgumentException("appId must not be null!");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("appSecret must not be null!");
        }
        if (!(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        f2080c = context;
        C2643c.m2139a(f2080c);
        f2078a = str;
        f2079b = str2;
        f2081d = interfaceC2649d;
    }

    /* renamed from: b */
    public boolean m2083b() {
        Context context = f2080c;
        if (context != null) {
            return C2656g.m2243d(context);
        }
        throw new IllegalArgumentException("Please call the init method");
    }

    /* renamed from: c */
    public String m2084c() {
        Context context = f2080c;
        if (context != null) {
            return C2656g.m2236a(context, false);
        }
        throw new IllegalArgumentException("Please call the init method");
    }

    /* renamed from: a */
    public void m2080a(CtSetting ctSetting, int i2, InterfaceC2640c interfaceC2640c) {
        m2076a(f2084g, "called requestPreLogin()");
        if (interfaceC2640c == null) {
            return;
        }
        if (f2080c == null || TextUtils.isEmpty(f2078a) || TextUtils.isEmpty(f2079b)) {
            m2078a((String) null, C2659j.m2269e(), interfaceC2640c);
            return;
        }
        if (!C2656g.m2240b(f2080c)) {
            m2078a((String) null, C2659j.m2263a(), interfaceC2640c);
            return;
        }
        if (C2656g.m2242c(f2080c)) {
            new C2635a(f2080c, f2078a, f2079b).m2111a(C2633d.m2092a(C2651b.f2199e), ctSetting, i2, interfaceC2640c);
        } else if (C2656g.m2243d(f2080c)) {
            new C2635a(f2080c, f2078a, f2079b).m2112b(C2633d.m2092a(C2651b.f2199e), ctSetting, i2, interfaceC2640c);
        } else {
            m2078a((String) null, C2659j.m2268d(), interfaceC2640c);
        }
    }

    /* renamed from: a */
    public void m2081a(CtSetting ctSetting, InterfaceC2640c interfaceC2640c) {
        m2080a(ctSetting, C2634b.f2099d, interfaceC2640c);
    }

    /* renamed from: a */
    public static void m2076a(String str, String str2) {
        if (f2081d != null) {
            f2081d.mo2170a("CT_" + str, str2);
        }
    }

    /* renamed from: a */
    public void m2082a(String str, String str2, String str3) {
        C2656g.f2236a = str;
        C2656g.f2237b = str2;
        C2656g.f2238c = str3;
    }

    /* renamed from: a */
    public static void m2077a(String str, String str2, Throwable th) {
        if (f2081d != null) {
            f2081d.mo2171a("CT_" + str, str2, th);
        }
    }

    /* renamed from: a */
    public static void m2078a(final String str, final JSONObject jSONObject, final InterfaceC2640c interfaceC2640c) {
        f2083f.post(new Runnable() { // from class: cn.com.chinatelecom.account.api.a.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (interfaceC2640c != null) {
                    try {
                        String str2 = str;
                        if (str2 != null) {
                            jSONObject.put("reqId", str2);
                        }
                        interfaceC2640c.mo2130a(jSONObject.toString());
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    C2655f.m2232c(str);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }
}
