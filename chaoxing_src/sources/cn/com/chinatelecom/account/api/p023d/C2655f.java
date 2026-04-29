package cn.com.chinatelecom.account.api.p023d;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import cn.com.chinatelecom.account.api.C2629a;
import cn.com.chinatelecom.account.p019a.C2628c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

/* renamed from: cn.com.chinatelecom.account.api.d.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2655f {

    /* renamed from: a */
    private static final String f2231a = "f";

    /* renamed from: b */
    private static int f2232b;

    /* renamed from: c */
    private static Map<String, C2654e> f2233c = new HashMap();

    /* renamed from: d */
    private static List<C2654e> f2234d = new ArrayList();

    /* renamed from: e */
    private static C2654e f2235e = null;

    /* renamed from: a */
    public static synchronized C2654e m2225a(String str) {
        C2654e c2654e;
        try {
            c2654e = f2233c.containsKey(str) ? f2233c.get(str) : null;
            if (c2654e == null) {
                c2654e = new C2654e(str);
                f2233c.put(str, c2654e);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return new C2654e(str);
        }
        return c2654e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m2229b(Context context) {
        if (context == null) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            synchronized (C2655f.class) {
                try {
                    C2654e c2654e = f2235e;
                    if (c2654e != null) {
                        arrayList.add(c2654e.toString());
                        f2235e = null;
                    }
                    Iterator<C2654e> it = f2234d.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().toString());
                    }
                    f2232b = 0;
                    f2234d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            C2628c.m2066a(context, arrayList);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: b */
    public static synchronized void m2230b(String str) {
        try {
            if (f2233c.containsKey(str)) {
                C2654e c2654e = f2233c.get(str);
                f2235e = c2654e;
                c2654e.m2217b();
                f2233c.remove(str);
            }
        } finally {
        }
    }

    /* renamed from: c */
    public static void m2232c(String str) {
        try {
            synchronized (C2655f.class) {
                try {
                    if (f2233c.containsKey(str)) {
                        C2654e c2654e = f2233c.get(str);
                        c2654e.m2217b();
                        f2234d.add(c2654e);
                        f2233c.remove(str);
                    }
                    if (f2232b != 1 && !f2234d.isEmpty()) {
                        f2232b = 1;
                        new Timer().schedule(new TimerTask() { // from class: cn.com.chinatelecom.account.api.d.f.1
                            @Override // java.util.TimerTask, java.lang.Runnable
                            public void run() {
                                C2655f.m2229b(C2629a.f2080c);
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
    public static void m2227a(Context context, String str) {
        C2628c.m2065a(context, str);
    }

    /* renamed from: b */
    public static void m2231b(String str, JSONObject jSONObject, String str2) {
        try {
            int iOptInt = jSONObject.optInt("result");
            String strOptString = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
            if (iOptInt == 0) {
                m2225a(str).m2211a(iOptInt).m2222e(strOptString);
            } else {
                m2225a(str).m2211a(iOptInt).m2222e(strOptString).m2221d(str2);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static synchronized void m2228a(String str, JSONObject jSONObject, String str2) {
        try {
        } finally {
        }
        if (f2233c.containsKey(str)) {
            f2233c.get(str).m2224g(str2);
            return;
        }
        if (f2234d.size() > 0) {
            for (C2654e c2654e : f2234d) {
                if (c2654e.m2213a() != null && c2654e.m2213a().equals(str) && jSONObject != null) {
                    jSONObject.remove("data");
                    c2654e.m2224g(jSONObject.toString());
                    c2654e.m2224g(str2);
                }
            }
        }
    }
}
