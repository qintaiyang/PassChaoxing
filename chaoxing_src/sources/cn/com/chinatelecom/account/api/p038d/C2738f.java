package cn.com.chinatelecom.account.api.p038d;

import android.content.Context;
import cn.com.chinatelecom.account.api.C2712a;
import cn.com.chinatelecom.account.p034a.C2711c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;
import p234i2.AbstractC6021e;
import p284n2.C6276i;

/* renamed from: cn.com.chinatelecom.account.api.d.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2738f {

    /* renamed from: a */
    private static final String f2473a = "f";

    /* renamed from: b */
    private static int f2474b;

    /* renamed from: c */
    private static Map<String, C2737e> f2475c = new HashMap();

    /* renamed from: d */
    private static List<C2737e> f2476d = new ArrayList();

    /* renamed from: e */
    private static C2737e f2477e = null;

    /* renamed from: a */
    public static synchronized C2737e m2530a(String str) {
        C2737e c2737e;
        try {
            c2737e = f2475c.containsKey(str) ? f2475c.get(str) : null;
            if (c2737e == null) {
                c2737e = new C2737e(str);
                f2475c.put(str, c2737e);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return new C2737e(str);
        }
        return c2737e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m2534b(Context context) {
        if (context == null) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            synchronized (C2738f.class) {
                try {
                    C2737e c2737e = f2477e;
                    if (c2737e != null) {
                        arrayList.add(c2737e.toString());
                        f2477e = null;
                    }
                    Iterator<C2737e> it = f2476d.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().toString());
                    }
                    f2474b = 0;
                    f2476d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            C2711c.m2371a(context, arrayList);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: b */
    public static synchronized void m2535b(String str) {
        try {
            if (f2475c.containsKey(str)) {
                C2737e c2737e = f2475c.get(str);
                f2477e = c2737e;
                c2737e.m2522b();
                f2475c.remove(str);
            }
        } finally {
        }
    }

    /* renamed from: c */
    public static void m2537c(String str) {
        try {
            synchronized (C2738f.class) {
                try {
                    if (f2475c.containsKey(str)) {
                        C2737e c2737e = f2475c.get(str);
                        c2737e.m2522b();
                        f2476d.add(c2737e);
                        f2475c.remove(str);
                    }
                    if (f2474b != 1 && !f2476d.isEmpty()) {
                        f2474b = 1;
                        new Timer().schedule(new TimerTask() { // from class: cn.com.chinatelecom.account.api.d.f.1
                            @Override // java.util.TimerTask, java.lang.Runnable
                            public void run() {
                                C2738f.m2534b(C2712a.f2322c);
                            }
                        }, 8000L);
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m2532a(Context context, String str) {
        C2711c.m2370a(context, str);
    }

    /* renamed from: b */
    public static void m2536b(String str, JSONObject jSONObject, String str2) {
        try {
            int iOptInt = jSONObject.optInt(C6276i.f19320c);
            String strOptString = jSONObject.optString("msg");
            if (iOptInt == 0) {
                m2530a(str).m2516a(iOptInt).m2527e(strOptString);
            } else {
                m2530a(str).m2516a(iOptInt).m2527e(strOptString).m2526d(str2);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: a */
    public static synchronized void m2533a(String str, JSONObject jSONObject, String str2) {
        try {
        } finally {
        }
        if (f2475c.containsKey(str)) {
            f2475c.get(str).m2529g(str2);
            return;
        }
        if (f2476d.size() > 0) {
            for (C2737e c2737e : f2476d) {
                if (c2737e.m2518a() != null && c2737e.m2518a().equals(str) && jSONObject != null) {
                    jSONObject.remove(AbstractC6021e.f18737m);
                    c2737e.m2529g(jSONObject.toString());
                    c2737e.m2529g(str2);
                }
            }
        }
    }
}
