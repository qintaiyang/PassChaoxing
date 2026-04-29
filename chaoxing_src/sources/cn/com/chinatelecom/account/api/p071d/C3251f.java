package cn.com.chinatelecom.account.api.p071d;

import android.content.Context;
import cn.com.chinatelecom.account.api.C3225a;
import cn.com.chinatelecom.account.p067a.C3224c;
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
public class C3251f {

    /* renamed from: a */
    private static final String f4174a = "f";

    /* renamed from: b */
    private static int f4175b;

    /* renamed from: c */
    private static Map<String, C3250e> f4176c = new HashMap();

    /* renamed from: d */
    private static List<C3250e> f4177d = new ArrayList();

    /* renamed from: e */
    private static C3250e f4178e = null;

    /* renamed from: a */
    public static synchronized C3250e m5821a(String str) {
        C3250e c3250e;
        try {
            c3250e = f4176c.containsKey(str) ? f4176c.get(str) : null;
            if (c3250e == null) {
                c3250e = new C3250e(str);
                f4176c.put(str, c3250e);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            return new C3250e(str);
        }
        return c3250e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m5825b(Context context) {
        if (context == null) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            synchronized (C3251f.class) {
                try {
                    C3250e c3250e = f4178e;
                    if (c3250e != null) {
                        arrayList.add(c3250e.toString());
                        f4178e = null;
                    }
                    Iterator<C3250e> it = f4177d.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().toString());
                    }
                    f4175b = 0;
                    f4177d.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            C3224c.m5662a(context, arrayList);
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    /* renamed from: b */
    public static synchronized void m5826b(String str) {
        try {
            if (f4176c.containsKey(str)) {
                C3250e c3250e = f4176c.get(str);
                f4178e = c3250e;
                c3250e.m5813b();
                f4176c.remove(str);
            }
        } finally {
        }
    }

    /* renamed from: c */
    public static void m5828c(String str) {
        try {
            synchronized (C3251f.class) {
                try {
                    if (f4176c.containsKey(str)) {
                        C3250e c3250e = f4176c.get(str);
                        c3250e.m5813b();
                        f4177d.add(c3250e);
                        f4176c.remove(str);
                    }
                    if (f4175b != 1 && !f4177d.isEmpty()) {
                        f4175b = 1;
                        new Timer().schedule(new TimerTask() { // from class: cn.com.chinatelecom.account.api.d.f.1
                            @Override // java.util.TimerTask, java.lang.Runnable
                            public void run() {
                                C3251f.m5825b(C3225a.f4023c);
                            }
                        }, 8000L);
                    }
                } finally {
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m5823a(Context context, String str) {
        C3224c.m5661a(context, str);
    }

    /* renamed from: b */
    public static void m5827b(String str, JSONObject jSONObject, String str2) {
        try {
            int iOptInt = jSONObject.optInt("result");
            String strOptString = jSONObject.optString("msg");
            if (iOptInt == 0) {
                m5821a(str).m5807a(iOptInt).m5818e(strOptString);
            } else {
                m5821a(str).m5807a(iOptInt).m5818e(strOptString).m5817d(str2);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public static synchronized void m5824a(String str, JSONObject jSONObject, String str2) {
        try {
        } finally {
        }
        if (f4176c.containsKey(str)) {
            f4176c.get(str).m5820g(str2);
            return;
        }
        if (f4177d.size() > 0) {
            for (C3250e c3250e : f4177d) {
                if (c3250e.m5809a() != null && c3250e.m5809a().equals(str) && jSONObject != null) {
                    jSONObject.remove("data");
                    c3250e.m5820g(jSONObject.toString());
                    c3250e.m5820g(str2);
                }
            }
        }
    }
}
