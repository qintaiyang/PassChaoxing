package p026c2;

import android.content.Context;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import p180d2.C5692a;
import p192e2.C5792a;
import p244j2.C6069d;
import p244j2.C6070e;
import p264l2.C6120a;
import p284n2.C6271d;
import p284n2.C6274g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2655a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c2.a$a */
    public static final class a {

        /* renamed from: a */
        public static final String f2070a = "RecordPref";

        /* renamed from: b */
        public static final String f2071b = "alipay_cashier_statistic_record";

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: c2.a$a$a, reason: collision with other inner class name */
        public static final class C7947a {

            /* renamed from: a */
            public final LinkedHashMap<String, String> f2072a = new LinkedHashMap<>();

            public C7947a() {
            }

            /* renamed from: a */
            public String m2075a() {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, String> entry : this.f2072a.entrySet()) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(entry.getKey()).put(entry.getValue());
                        jSONArray.put(jSONArray2);
                    }
                    return jSONArray.toString();
                } catch (Throwable th) {
                    C6271d.m20878e(th);
                    return new JSONArray().toString();
                }
            }

            public C7947a(String str) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i9);
                        this.f2072a.put(jSONArray2.getString(0), jSONArray2.getString(1));
                    }
                } catch (Throwable th) {
                    C6271d.m20878e(th);
                }
            }
        }

        /* renamed from: a */
        public static synchronized int m2070a(Context context, String str) {
            C6271d.m20880g(f2070a, "stat remove " + str);
            if (context != null && !TextUtils.isEmpty(str)) {
                C7947a c7947aM2071b = m2071b(context);
                if (c7947aM2071b.f2072a.isEmpty()) {
                    return 0;
                }
                try {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, String> entry : c7947aM2071b.f2072a.entrySet()) {
                        if (str.equals(entry.getValue())) {
                            arrayList.add(entry.getKey());
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        c7947aM2071b.f2072a.remove((String) it.next());
                    }
                    m2073d(context, c7947aM2071b);
                    return arrayList.size();
                } catch (Throwable th) {
                    C6271d.m20878e(th);
                    int size = c7947aM2071b.f2072a.size();
                    m2073d(context, new C7947a());
                    return size;
                }
            }
            return 0;
        }

        /* renamed from: b */
        public static synchronized C7947a m2071b(Context context) {
            try {
                String strM20904b = C6274g.m20904b(null, context, f2071b, null);
                if (TextUtils.isEmpty(strM20904b)) {
                    return new C7947a();
                }
                return new C7947a(strM20904b);
            } catch (Throwable th) {
                C6271d.m20878e(th);
                return new C7947a();
            }
        }

        /* renamed from: c */
        public static synchronized String m2072c(Context context, String str, String str2) {
            try {
                C6271d.m20880g(f2070a, "stat append " + str2 + " , " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    if (TextUtils.isEmpty(str2)) {
                        str2 = UUID.randomUUID().toString();
                    }
                    C7947a c7947aM2071b = m2071b(context);
                    if (c7947aM2071b.f2072a.size() > 20) {
                        c7947aM2071b.f2072a.clear();
                    }
                    c7947aM2071b.f2072a.put(str2, str);
                    m2073d(context, c7947aM2071b);
                    return str2;
                }
                return null;
            } finally {
            }
        }

        /* renamed from: d */
        public static synchronized void m2073d(Context context, C7947a c7947a) {
            if (c7947a == null) {
                try {
                    c7947a = new C7947a();
                } finally {
                }
            }
            C6274g.m20907e(null, context, f2071b, c7947a.m2075a());
        }

        /* renamed from: e */
        public static synchronized String m2074e(Context context) {
            C6271d.m20880g(f2070a, "stat peek");
            if (context == null) {
                return null;
            }
            C7947a c7947aM2071b = m2071b(context);
            if (c7947aM2071b.f2072a.isEmpty()) {
                return null;
            }
            try {
                return c7947aM2071b.f2072a.entrySet().iterator().next().getValue();
            } catch (Throwable th) {
                C6271d.m20878e(th);
                return null;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c2.a$b */
    public static final class b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: c2.a$b$a */
        public static class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f2073a;

            /* renamed from: b */
            public final /* synthetic */ Context f2074b;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a(String str, Context context) {
                this.f2073a = str;
                this.f2074b = context;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!TextUtils.isEmpty(this.f2073a) && !b.m2080e(this.f2074b, this.f2073a)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                for (int i9 = 0; i9 < 4; i9++) {
                    String strM2074e = a.m2074e(this.f2074b);
                    if (TextUtils.isEmpty(strM2074e) || !b.m2080e(this.f2074b, strM2074e)) {
                        break;
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* renamed from: a */
        public static synchronized void m2076a(Context context) {
            m2078c(context, null, null);
        }

        /* renamed from: b */
        public static synchronized void m2077b(Context context, C2656b c2656b, String str, String str2) {
            if (context == null || c2656b == null || str == null) {
                return;
            }
            m2078c(context, c2656b.m2094e(str), str2);
        }

        /* renamed from: c */
        public static synchronized void m2078c(Context context, String str, String str2) {
            if (context == null) {
                return;
            }
            try {
                if (!TextUtils.isEmpty(str)) {
                    a.m2072c(context, str, str2);
                }
                new Thread(new a(str, context)).start();
            } catch (Throwable th) {
                throw th;
            }
        }

        /* renamed from: e */
        public static synchronized boolean m2080e(Context context, String str) {
            try {
                C6271d.m20880g(C5692a.f17686x, "stat sub " + str);
                try {
                    if ((C5792a.m19402H().m19426p() ? new C6069d() : new C6070e()).mo20302b(null, context, str) == null) {
                        return false;
                    }
                    a.m2070a(context, str);
                    return true;
                } catch (Throwable th) {
                    C6271d.m20878e(th);
                    return false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c2.a$c */
    public static final class c {

        /* renamed from: a */
        public static final String f2075a = "alipay_cashier_statistic_v";

        /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
        /* renamed from: a */
        public static synchronized long m2081a(Context context) {
            long j9;
            String strM20904b;
            try {
                strM20904b = C6274g.m20904b(null, context, f2075a, null);
            } catch (Throwable unused) {
            }
            j9 = (!TextUtils.isEmpty(strM20904b) ? Long.parseLong(strM20904b) : 0L) + 1;
            try {
                C6274g.m20907e(null, context, f2075a, Long.toString(j9));
            } catch (Throwable unused2) {
            }
            return j9;
        }
    }

    /* renamed from: a */
    public static synchronized void m2061a(Context context) {
        b.m2076a(context);
    }

    /* renamed from: b */
    public static synchronized void m2062b(Context context, C6120a c6120a, String str, String str2) {
        if (context == null || c6120a == null) {
            return;
        }
        try {
            a.m2072c(context, c6120a.f18925i.m2094e(str), str2);
        } finally {
        }
    }

    /* renamed from: c */
    public static void m2063c(C6120a c6120a, String str, String str2) {
        if (c6120a == null) {
            return;
        }
        c6120a.f18925i.m2095g(str, str2);
    }

    /* renamed from: d */
    public static void m2064d(C6120a c6120a, String str, String str2, String str3) {
        if (c6120a == null) {
            return;
        }
        c6120a.f18925i.m2096h(str, str2, str3);
    }

    /* renamed from: e */
    public static void m2065e(C6120a c6120a, String str, String str2, Throwable th) {
        if (c6120a == null) {
            return;
        }
        c6120a.f18925i.m2097i(str, str2, th);
    }

    /* renamed from: f */
    public static void m2066f(C6120a c6120a, String str, String str2, Throwable th, String str3) {
        if (c6120a == null) {
            return;
        }
        c6120a.f18925i.m2098j(str, str2, th, str3);
    }

    /* renamed from: g */
    public static void m2067g(C6120a c6120a, String str, Throwable th) {
        if (c6120a == null || th == null) {
            return;
        }
        c6120a.f18925i.m2097i(str, th.getClass().getSimpleName(), th);
    }

    /* renamed from: h */
    public static synchronized void m2068h(Context context, C6120a c6120a, String str, String str2) {
        if (context == null || c6120a == null) {
            return;
        }
        b.m2077b(context, c6120a.f18925i, str, str2);
    }

    /* renamed from: i */
    public static void m2069i(C6120a c6120a, String str, String str2, String str3) {
        if (c6120a == null) {
            return;
        }
        c6120a.f18925i.m2099n(str, str2, str3);
    }
}
