package cn.com.chinatelecom.account.api;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.p068a.C3229d;
import cn.com.chinatelecom.account.api.p069b.C3231a;
import cn.com.chinatelecom.account.api.p070c.C3239c;
import cn.com.chinatelecom.account.api.p071d.C3247b;
import cn.com.chinatelecom.account.api.p071d.C3251f;
import cn.com.chinatelecom.account.api.p071d.C3252g;
import cn.com.chinatelecom.account.api.p071d.C3255j;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.json.JSONObject;

/* renamed from: cn.com.chinatelecom.account.api.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3225a {

    /* renamed from: a */
    public static String f4021a = "";

    /* renamed from: b */
    public static String f4022b = "";

    /* renamed from: c */
    public static Context f4023c = null;

    /* renamed from: d */
    public static InterfaceC3245d f4024d = null;

    /* renamed from: e */
    public static boolean f4025e = false;

    /* renamed from: f */
    public static Handler f4026f = new Handler(Looper.getMainLooper());

    /* renamed from: g */
    private static final String f4027g = "a";

    /* renamed from: h */
    private static volatile C3225a f4028h;

    /* renamed from: a */
    public static C3225a m5671a() {
        if (f4028h == null) {
            synchronized (C3225a.class) {
                try {
                    if (f4028h == null) {
                        f4028h = new C3225a();
                    }
                } finally {
                }
            }
        }
        return f4028h;
    }

    /* renamed from: a */
    public void m5675a(Context context, String str, String str2, InterfaceC3245d interfaceC3245d) {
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
        f4023c = context;
        C3239c.m5735a(f4023c);
        f4021a = str;
        f4022b = str2;
        f4024d = interfaceC3245d;
    }

    /* renamed from: b */
    public boolean m5679b() {
        Context context = f4023c;
        if (context != null) {
            return C3252g.m5839d(context);
        }
        throw new IllegalArgumentException("Please call the init method");
    }

    /* renamed from: c */
    public String m5680c() {
        Context context = f4023c;
        if (context != null) {
            return C3252g.m5832a(context, false);
        }
        throw new IllegalArgumentException("Please call the init method");
    }

    /* renamed from: a */
    public void m5676a(CtSetting ctSetting, int i11, InterfaceC3236c interfaceC3236c) {
        m5672a(f4027g, "called requestPreLogin()");
        if (interfaceC3236c == null) {
            return;
        }
        if (f4023c == null || TextUtils.isEmpty(f4021a) || TextUtils.isEmpty(f4022b)) {
            m5674a((String) null, C3255j.m5865e(), interfaceC3236c);
            return;
        }
        if (!C3252g.m5836b(f4023c)) {
            m5674a((String) null, C3255j.m5859a(), interfaceC3236c);
            return;
        }
        if (C3252g.m5838c(f4023c)) {
            new C3231a(f4023c, f4021a, f4022b).m5707a(C3229d.m5688a(C3247b.f4142e), ctSetting, i11, interfaceC3236c);
        } else if (C3252g.m5839d(f4023c)) {
            new C3231a(f4023c, f4021a, f4022b).m5708b(C3229d.m5688a(C3247b.f4142e), ctSetting, i11, interfaceC3236c);
        } else {
            m5674a((String) null, C3255j.m5864d(), interfaceC3236c);
        }
    }

    /* renamed from: a */
    public void m5677a(CtSetting ctSetting, InterfaceC3236c interfaceC3236c) {
        m5676a(ctSetting, C3230b.f4042d, interfaceC3236c);
    }

    /* renamed from: a */
    public static void m5672a(String str, String str2) {
        if (f4024d != null) {
            f4024d.mo5766a("CT_" + str, str2);
        }
    }

    /* renamed from: a */
    public void m5678a(String str, String str2, String str3) {
        C3252g.f4179a = str;
        C3252g.f4180b = str2;
        C3252g.f4181c = str3;
    }

    /* renamed from: a */
    public static void m5673a(String str, String str2, Throwable th2) {
        if (f4024d != null) {
            f4024d.mo5767a("CT_" + str, str2, th2);
        }
    }

    /* renamed from: a */
    public static void m5674a(final String str, final JSONObject jSONObject, final InterfaceC3236c interfaceC3236c) {
        f4026f.post(new Runnable() { // from class: cn.com.chinatelecom.account.api.a.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (interfaceC3236c != null) {
                    try {
                        String str2 = str;
                        if (str2 != null) {
                            jSONObject.put("reqId", str2);
                        }
                        interfaceC3236c.mo5726a(jSONObject.toString());
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    C3251f.m5828c(str);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }
}
