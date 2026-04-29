package cn.com.chinatelecom.account.api;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.p035a.C2716d;
import cn.com.chinatelecom.account.api.p036b.C2718a;
import cn.com.chinatelecom.account.api.p037c.C2726c;
import cn.com.chinatelecom.account.api.p038d.C2734b;
import cn.com.chinatelecom.account.api.p038d.C2738f;
import cn.com.chinatelecom.account.api.p038d.C2739g;
import cn.com.chinatelecom.account.api.p038d.C2742j;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONObject;

/* renamed from: cn.com.chinatelecom.account.api.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2712a {

    /* renamed from: a */
    public static String f2320a = "";

    /* renamed from: b */
    public static String f2321b = "";

    /* renamed from: c */
    public static Context f2322c = null;

    /* renamed from: d */
    public static InterfaceC2732d f2323d = null;

    /* renamed from: e */
    public static boolean f2324e = false;

    /* renamed from: f */
    public static Handler f2325f = new Handler(Looper.getMainLooper());

    /* renamed from: g */
    private static final String f2326g = "a";

    /* renamed from: h */
    private static volatile C2712a f2327h;

    /* renamed from: a */
    public static C2712a m2380a() {
        if (f2327h == null) {
            synchronized (C2712a.class) {
                try {
                    if (f2327h == null) {
                        f2327h = new C2712a();
                    }
                } finally {
                }
            }
        }
        return f2327h;
    }

    /* renamed from: a */
    public void m2384a(Context context, String str, String str2, InterfaceC2732d interfaceC2732d) {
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
        f2322c = context;
        C2726c.m2444a(f2322c);
        f2320a = str;
        f2321b = str2;
        f2323d = interfaceC2732d;
    }

    /* renamed from: b */
    public boolean m2388b() {
        Context context = f2322c;
        if (context != null) {
            return C2739g.m2548d(context);
        }
        throw new IllegalArgumentException("Please call the init method");
    }

    /* renamed from: c */
    public String m2389c() {
        Context context = f2322c;
        if (context != null) {
            return C2739g.m2541a(context, false);
        }
        throw new IllegalArgumentException("Please call the init method");
    }

    /* renamed from: a */
    public void m2385a(CtSetting ctSetting, int i9, InterfaceC2723c interfaceC2723c) {
        m2381a(f2326g, "called requestPreLogin()");
        if (interfaceC2723c == null) {
            return;
        }
        if (f2322c == null || TextUtils.isEmpty(f2320a) || TextUtils.isEmpty(f2321b)) {
            m2383a((String) null, C2742j.m2574e(), interfaceC2723c);
            return;
        }
        if (!C2739g.m2545b(f2322c)) {
            m2383a((String) null, C2742j.m2568a(), interfaceC2723c);
            return;
        }
        if (C2739g.m2547c(f2322c)) {
            new C2718a(f2322c, f2320a, f2321b).m2416a(C2716d.m2397a(C2734b.f2441e), ctSetting, i9, interfaceC2723c);
        } else if (C2739g.m2548d(f2322c)) {
            new C2718a(f2322c, f2320a, f2321b).m2417b(C2716d.m2397a(C2734b.f2441e), ctSetting, i9, interfaceC2723c);
        } else {
            m2383a((String) null, C2742j.m2573d(), interfaceC2723c);
        }
    }

    /* renamed from: a */
    public void m2386a(CtSetting ctSetting, InterfaceC2723c interfaceC2723c) {
        m2385a(ctSetting, C2717b.f2341d, interfaceC2723c);
    }

    /* renamed from: a */
    public static void m2381a(String str, String str2) {
        if (f2323d != null) {
            f2323d.mo2475a("CT_" + str, str2);
        }
    }

    /* renamed from: a */
    public void m2387a(String str, String str2, String str3) {
        C2739g.f2478a = str;
        C2739g.f2479b = str2;
        C2739g.f2480c = str3;
    }

    /* renamed from: a */
    public static void m2382a(String str, String str2, Throwable th) {
        if (f2323d != null) {
            f2323d.mo2476a("CT_" + str, str2, th);
        }
    }

    /* renamed from: a */
    public static void m2383a(final String str, final JSONObject jSONObject, final InterfaceC2723c interfaceC2723c) {
        f2325f.post(new Runnable() { // from class: cn.com.chinatelecom.account.api.a.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (interfaceC2723c != null) {
                    try {
                        String str2 = str;
                        if (str2 != null) {
                            jSONObject.put("reqId", str2);
                        }
                        interfaceC2723c.mo2435a(jSONObject.toString());
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    C2738f.m2537c(str);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }
}
