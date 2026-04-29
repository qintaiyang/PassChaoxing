package p056c2;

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
import p502d2.C32376a;
import p533e2.C32695a;
import p671j2.C35030d;
import p671j2.C35031e;
import p731l2.C37307a;
import p774n2.C37848d;
import p774n2.C37851g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3086a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c2.a$a */
    public static final class a {

        /* renamed from: a */
        public static final String f3527a = "RecordPref";

        /* renamed from: b */
        public static final String f3528b = "alipay_cashier_statistic_record";

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: c2.a$a$a, reason: collision with other inner class name */
        public static final class C42010a {

            /* renamed from: a */
            public final LinkedHashMap<String, String> f3529a = new LinkedHashMap<>();

            public C42010a() {
            }

            /* renamed from: a */
            public String m4981a() {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, String> entry : this.f3529a.entrySet()) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(entry.getKey()).put(entry.getValue());
                        jSONArray.put(jSONArray2);
                    }
                    return jSONArray.toString();
                } catch (Throwable th2) {
                    C37848d.m155690e(th2);
                    return new JSONArray().toString();
                }
            }

            public C42010a(String str) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i11);
                        this.f3529a.put(jSONArray2.getString(0), jSONArray2.getString(1));
                    }
                } catch (Throwable th2) {
                    C37848d.m155690e(th2);
                }
            }
        }

        /* renamed from: a */
        public static synchronized int m4976a(Context context, String str) {
            C37848d.m155692g(f3527a, "stat remove " + str);
            if (context != null && !TextUtils.isEmpty(str)) {
                C42010a c42010aM4977b = m4977b(context);
                if (c42010aM4977b.f3529a.isEmpty()) {
                    return 0;
                }
                try {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry<String, String> entry : c42010aM4977b.f3529a.entrySet()) {
                        if (str.equals(entry.getValue())) {
                            arrayList.add(entry.getKey());
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        c42010aM4977b.f3529a.remove((String) it.next());
                    }
                    m4979d(context, c42010aM4977b);
                    return arrayList.size();
                } catch (Throwable th2) {
                    C37848d.m155690e(th2);
                    int size = c42010aM4977b.f3529a.size();
                    m4979d(context, new C42010a());
                    return size;
                }
            }
            return 0;
        }

        /* renamed from: b */
        public static synchronized C42010a m4977b(Context context) {
            try {
                String strM155716b = C37851g.m155716b(null, context, f3528b, null);
                if (TextUtils.isEmpty(strM155716b)) {
                    return new C42010a();
                }
                return new C42010a(strM155716b);
            } catch (Throwable th2) {
                C37848d.m155690e(th2);
                return new C42010a();
            }
        }

        /* renamed from: c */
        public static synchronized String m4978c(Context context, String str, String str2) {
            try {
                C37848d.m155692g(f3527a, "stat append " + str2 + " , " + str);
                if (context != null && !TextUtils.isEmpty(str)) {
                    if (TextUtils.isEmpty(str2)) {
                        str2 = UUID.randomUUID().toString();
                    }
                    C42010a c42010aM4977b = m4977b(context);
                    if (c42010aM4977b.f3529a.size() > 20) {
                        c42010aM4977b.f3529a.clear();
                    }
                    c42010aM4977b.f3529a.put(str2, str);
                    m4979d(context, c42010aM4977b);
                    return str2;
                }
                return null;
            } finally {
            }
        }

        /* renamed from: d */
        public static synchronized void m4979d(Context context, C42010a c42010a) {
            if (c42010a == null) {
                try {
                    c42010a = new C42010a();
                } finally {
                }
            }
            C37851g.m155719e(null, context, f3528b, c42010a.m4981a());
        }

        /* renamed from: e */
        public static synchronized String m4980e(Context context) {
            C37848d.m155692g(f3527a, "stat peek");
            if (context == null) {
                return null;
            }
            C42010a c42010aM4977b = m4977b(context);
            if (c42010aM4977b.f3529a.isEmpty()) {
                return null;
            }
            try {
                return c42010aM4977b.f3529a.entrySet().iterator().next().getValue();
            } catch (Throwable th2) {
                C37848d.m155690e(th2);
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
            public final /* synthetic */ String f3530a;

            /* renamed from: b */
            public final /* synthetic */ Context f3531b;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a(String str, Context context) {
                this.f3530a = str;
                this.f3531b = context;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!TextUtils.isEmpty(this.f3530a) && !b.m4986e(this.f3531b, this.f3530a)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                for (int i11 = 0; i11 < 4; i11++) {
                    String strM4980e = a.m4980e(this.f3531b);
                    if (TextUtils.isEmpty(strM4980e) || !b.m4986e(this.f3531b, strM4980e)) {
                        break;
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* renamed from: a */
        public static synchronized void m4982a(Context context) {
            m4984c(context, null, null);
        }

        /* renamed from: b */
        public static synchronized void m4983b(Context context, C3087b c3087b, String str, String str2) {
            if (context == null || c3087b == null || str == null) {
                return;
            }
            m4984c(context, c3087b.m5000e(str), str2);
        }

        /* renamed from: c */
        public static synchronized void m4984c(Context context, String str, String str2) {
            if (context == null) {
                return;
            }
            try {
                if (!TextUtils.isEmpty(str)) {
                    a.m4978c(context, str, str2);
                }
                new Thread(new a(str, context)).start();
            } catch (Throwable th2) {
                throw th2;
            }
        }

        /* renamed from: e */
        public static synchronized boolean m4986e(Context context, String str) {
            try {
                C37848d.m155692g(C32376a.f125344x, "stat sub " + str);
                try {
                    if ((C32695a.m132948H().m132972p() ? new C35030d() : new C35031e()).mo136831b(null, context, str) == null) {
                        return false;
                    }
                    a.m4976a(context, str);
                    return true;
                } catch (Throwable th2) {
                    C37848d.m155690e(th2);
                    return false;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c2.a$c */
    public static final class c {

        /* renamed from: a */
        public static final String f3532a = "alipay_cashier_statistic_v";

        /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
        /* renamed from: a */
        public static synchronized long m4987a(Context context) {
            long j11;
            String strM155716b;
            try {
                strM155716b = C37851g.m155716b(null, context, f3532a, null);
            } catch (Throwable unused) {
            }
            j11 = (!TextUtils.isEmpty(strM155716b) ? Long.parseLong(strM155716b) : 0L) + 1;
            try {
                C37851g.m155719e(null, context, f3532a, Long.toString(j11));
            } catch (Throwable unused2) {
            }
            return j11;
        }
    }

    /* renamed from: a */
    public static synchronized void m4967a(Context context) {
        b.m4982a(context);
    }

    /* renamed from: b */
    public static synchronized void m4968b(Context context, C37307a c37307a, String str, String str2) {
        if (context == null || c37307a == null) {
            return;
        }
        try {
            a.m4978c(context, c37307a.f137789i.m5000e(str), str2);
        } finally {
        }
    }

    /* renamed from: c */
    public static void m4969c(C37307a c37307a, String str, String str2) {
        if (c37307a == null) {
            return;
        }
        c37307a.f137789i.m5001g(str, str2);
    }

    /* renamed from: d */
    public static void m4970d(C37307a c37307a, String str, String str2, String str3) {
        if (c37307a == null) {
            return;
        }
        c37307a.f137789i.m5002h(str, str2, str3);
    }

    /* renamed from: e */
    public static void m4971e(C37307a c37307a, String str, String str2, Throwable th2) {
        if (c37307a == null) {
            return;
        }
        c37307a.f137789i.m5003i(str, str2, th2);
    }

    /* renamed from: f */
    public static void m4972f(C37307a c37307a, String str, String str2, Throwable th2, String str3) {
        if (c37307a == null) {
            return;
        }
        c37307a.f137789i.m5004j(str, str2, th2, str3);
    }

    /* renamed from: g */
    public static void m4973g(C37307a c37307a, String str, Throwable th2) {
        if (c37307a == null || th2 == null) {
            return;
        }
        c37307a.f137789i.m5003i(str, th2.getClass().getSimpleName(), th2);
    }

    /* renamed from: h */
    public static synchronized void m4974h(Context context, C37307a c37307a, String str, String str2) {
        if (context == null || c37307a == null) {
            return;
        }
        b.m4983b(context, c37307a.f137789i, str, str2);
    }

    /* renamed from: i */
    public static void m4975i(C37307a c37307a, String str, String str2, String str3) {
        if (c37307a == null) {
            return;
        }
        c37307a.f137789i.m5005n(str, str2, str3);
    }
}
