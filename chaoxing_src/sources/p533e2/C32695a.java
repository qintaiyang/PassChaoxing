package p533e2;

import android.content.Context;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p056c2.C3086a;
import p056c2.C3087b;
import p643i2.C33804b;
import p671j2.C35028b;
import p731l2.C37307a;
import p731l2.C37308b;
import p774n2.C37848d;
import p774n2.C37851g;
import p774n2.C37855k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C32695a {

    /* renamed from: A */
    public static final boolean f126214A = true;

    /* renamed from: B */
    public static final boolean f126215B = false;

    /* renamed from: C */
    public static final boolean f126216C = true;

    /* renamed from: D */
    public static final boolean f126217D = true;

    /* renamed from: E */
    public static final String f126218E = "";

    /* renamed from: F */
    public static final boolean f126219F = false;

    /* renamed from: G */
    public static final boolean f126220G = false;

    /* renamed from: H */
    public static final boolean f126221H = false;

    /* renamed from: I */
    public static final boolean f126222I = false;

    /* renamed from: J */
    public static final boolean f126223J = true;

    /* renamed from: K */
    public static final String f126224K = "";

    /* renamed from: L */
    public static final boolean f126225L = false;

    /* renamed from: M */
    public static final String f126226M = "";

    /* renamed from: N */
    public static final int f126227N = 1000;

    /* renamed from: O */
    public static final int f126228O = 20000;

    /* renamed from: P */
    public static final String f126229P = "alipay_cashier_dynamic_config";

    /* renamed from: Q */
    public static final String f126230Q = "timeout";

    /* renamed from: R */
    public static final String f126231R = "h5_port_degrade";

    /* renamed from: S */
    public static final String f126232S = "st_sdk_config";

    /* renamed from: T */
    public static final String f126233T = "tbreturl";

    /* renamed from: U */
    public static final String f126234U = "launchAppSwitch";

    /* renamed from: V */
    public static final String f126235V = "configQueryInterval";

    /* renamed from: W */
    public static final String f126236W = "deg_log_mcgw";

    /* renamed from: X */
    public static final String f126237X = "deg_start_srv_first";

    /* renamed from: Y */
    public static final String f126238Y = "prev_jump_dual";

    /* renamed from: Z */
    public static final String f126239Z = "use_sc_only";

    /* renamed from: a0 */
    public static final String f126240a0 = "bind_use_imp";

    /* renamed from: b0 */
    public static final String f126241b0 = "retry_bnd_once";

    /* renamed from: c0 */
    public static final String f126242c0 = "skip_trans";

    /* renamed from: d0 */
    public static final String f126243d0 = "start_trans";

    /* renamed from: e0 */
    public static final String f126244e0 = "up_before_pay";

    /* renamed from: f0 */
    public static final String f126245f0 = "lck_k";

    /* renamed from: g0 */
    public static final String f126246g0 = "use_sc_lck_a";

    /* renamed from: h0 */
    public static final String f126247h0 = "utdid_factor";

    /* renamed from: i0 */
    public static final String f126248i0 = "scheme_pay_2";

    /* renamed from: j0 */
    public static final String f126249j0 = "intercept_batch";

    /* renamed from: k0 */
    public static final String f126250k0 = "bind_with_startActivity";

    /* renamed from: l0 */
    public static C32695a f126251l0 = null;

    /* renamed from: m0 */
    public static final char[] f126252m0 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '+', '/'};

    /* renamed from: v */
    public static final String f126253v = "DynCon";

    /* renamed from: w */
    public static final int f126254w = 10000;

    /* renamed from: x */
    public static final String f126255x = "https://h5.m.taobao.com/mlapp/olist.html";

    /* renamed from: y */
    public static final int f126256y = 10;

    /* renamed from: z */
    public static final boolean f126257z = true;

    /* renamed from: a */
    public int f126258a = 10000;

    /* renamed from: b */
    public boolean f126259b = false;

    /* renamed from: c */
    public String f126260c = f126255x;

    /* renamed from: d */
    public int f126261d = 10;

    /* renamed from: e */
    public boolean f126262e = true;

    /* renamed from: f */
    public boolean f126263f = true;

    /* renamed from: g */
    public boolean f126264g = false;

    /* renamed from: h */
    public boolean f126265h = false;

    /* renamed from: i */
    public boolean f126266i = true;

    /* renamed from: j */
    public boolean f126267j = true;

    /* renamed from: k */
    public String f126268k = "";

    /* renamed from: l */
    public boolean f126269l = false;

    /* renamed from: m */
    public boolean f126270m = false;

    /* renamed from: n */
    public boolean f126271n = false;

    /* renamed from: o */
    public boolean f126272o = false;

    /* renamed from: p */
    public boolean f126273p = true;

    /* renamed from: q */
    public String f126274q = "";

    /* renamed from: r */
    public String f126275r = "";

    /* renamed from: s */
    public boolean f126276s = false;

    /* renamed from: t */
    public List<b> f126277t = null;

    /* renamed from: u */
    public int f126278u = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: e2.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C37307a f126279a;

        /* renamed from: b */
        public final /* synthetic */ Context f126280b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(C37307a c37307a, Context context) {
            this.f126279a = c37307a;
            this.f126280b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C33804b c33804bM136830a = new C35028b().m136830a(this.f126279a, this.f126280b);
                if (c33804bM136830a != null) {
                    C32695a.this.m132971o(c33804bM136830a.m136813a());
                    C32695a.this.m132962e(C37307a.m153485o());
                }
            } catch (Throwable th2) {
                C37848d.m155690e(th2);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e2.a$b */
    public static final class b {

        /* renamed from: a */
        public final String f126282a;

        /* renamed from: b */
        public final int f126283b;

        /* renamed from: c */
        public final String f126284c;

        /* renamed from: d */
        public static JSONObject m132986d(b bVar) {
            if (bVar == null) {
                return null;
            }
            try {
                return new JSONObject().put("pn", bVar.f126282a).put("v", bVar.f126283b).put("pk", bVar.f126284c);
            } catch (JSONException e11) {
                C37848d.m155690e(e11);
                return null;
            }
        }

        /* renamed from: a */
        public static b m132983a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new b(jSONObject.optString("pn"), jSONObject.optInt("v", 0), jSONObject.optString("pk"));
        }

        /* renamed from: b */
        public static List<b> m132984b(JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i11 = 0; i11 < length; i11++) {
                b bVarM132983a = m132983a(jSONArray.optJSONObject(i11));
                if (bVarM132983a != null) {
                    arrayList.add(bVarM132983a);
                }
            }
            return arrayList;
        }

        /* renamed from: c */
        public static JSONArray m132985c(List<b> list) {
            if (list == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<b> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(m132986d(it.next()));
            }
            return jSONArray;
        }

        public b(String str, int i11, String str2) {
            this.f126282a = str;
            this.f126283b = i11;
            this.f126284c = str2;
        }

        public String toString() {
            return String.valueOf(m132986d(this));
        }
    }

    /* renamed from: a */
    public static long m132949a(String str) {
        return m132950b(str, 6);
    }

    /* renamed from: b */
    public static long m132950b(String str, int i11) {
        int iPow = (int) Math.pow(2.0d, i11);
        int length = str.length();
        long j11 = 0;
        int i12 = length;
        for (int i13 = 0; i13 < length; i13++) {
            j11 += Integer.parseInt(String.valueOf(m132953k(str.substring(i13, r5)))) * ((long) Math.pow(iPow, i12 - 1));
            i12--;
        }
        return j11;
    }

    /* renamed from: k */
    public static int m132953k(String str) {
        for (int i11 = 0; i11 < 64; i11++) {
            if (str.equals(String.valueOf(f126252m0[i11]))) {
                return i11;
            }
        }
        return 0;
    }

    /* renamed from: H */
    public static C32695a m132948H() {
        if (f126251l0 == null) {
            C32695a c32695a = new C32695a();
            f126251l0 = c32695a;
            c32695a.m132957D();
        }
        return f126251l0;
    }

    /* renamed from: A */
    public boolean m132954A() {
        return this.f126271n;
    }

    /* renamed from: B */
    public String m132955B() {
        return this.f126260c;
    }

    /* renamed from: C */
    public boolean m132956C() {
        return this.f126273p;
    }

    /* renamed from: E */
    public boolean m132958E() {
        return this.f126259b;
    }

    /* renamed from: F */
    public boolean m132959F() {
        return this.f126272o;
    }

    /* renamed from: I */
    public final JSONObject m132961I() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("timeout", m132978v());
        jSONObject.put(f126231R, m132958E());
        jSONObject.put(f126233T, m132955B());
        jSONObject.put(f126235V, m132969m());
        jSONObject.put(f126234U, b.m132985c(m132979w()));
        jSONObject.put(f126248i0, m132976t());
        jSONObject.put(f126249j0, m132975s());
        jSONObject.put(f126236W, m132972p());
        jSONObject.put(f126237X, m132973q());
        jSONObject.put(f126238Y, m132980x());
        jSONObject.put(f126239Z, m132974r());
        jSONObject.put(f126240a0, m132966i());
        jSONObject.put(f126241b0, m132981y());
        jSONObject.put(f126242c0, m132954A());
        jSONObject.put(f126243d0, m132959F());
        jSONObject.put(f126244e0, m132956C());
        jSONObject.put(f126246g0, m132982z());
        jSONObject.put(f126245f0, m132977u());
        jSONObject.put(f126250k0, m132968l());
        return jSONObject;
    }

    /* renamed from: f */
    public void m132963f(C37307a c37307a, Context context, boolean z11) {
        a aVar = new a(c37307a, context);
        if (z11) {
            if (C37855k.m155773s(600L, aVar, "AlipayDCPBlok")) {
                return;
            }
            C3086a.m4975i(c37307a, C3087b.f3582l, C3087b.f3595r0, "");
        } else {
            Thread thread = new Thread(aVar);
            thread.setName("AlipayDCP");
            thread.start();
        }
    }

    /* renamed from: g */
    public final void m132964g(JSONObject jSONObject) {
        this.f126258a = jSONObject.optInt("timeout", 10000);
        this.f126259b = jSONObject.optBoolean(f126231R, false);
        this.f126260c = jSONObject.optString(f126233T, f126255x).trim();
        this.f126261d = jSONObject.optInt(f126235V, 10);
        this.f126277t = b.m132984b(jSONObject.optJSONArray(f126234U));
        this.f126262e = jSONObject.optBoolean(f126248i0, true);
        this.f126263f = jSONObject.optBoolean(f126249j0, true);
        this.f126265h = jSONObject.optBoolean(f126236W, false);
        this.f126266i = jSONObject.optBoolean(f126237X, true);
        this.f126267j = jSONObject.optBoolean(f126238Y, true);
        this.f126268k = jSONObject.optString(f126239Z, "");
        this.f126269l = jSONObject.optBoolean(f126240a0, false);
        this.f126270m = jSONObject.optBoolean(f126241b0, false);
        this.f126271n = jSONObject.optBoolean(f126242c0, false);
        this.f126272o = jSONObject.optBoolean(f126243d0, false);
        this.f126273p = jSONObject.optBoolean(f126244e0, true);
        this.f126274q = jSONObject.optString(f126245f0, "");
        this.f126276s = jSONObject.optBoolean(f126246g0, false);
        this.f126275r = jSONObject.optString(f126250k0, "");
    }

    /* renamed from: h */
    public void m132965h(boolean z11) {
        this.f126264g = z11;
    }

    /* renamed from: i */
    public boolean m132966i() {
        return this.f126269l;
    }

    /* renamed from: j */
    public boolean m132967j(Context context, int i11) {
        if (this.f126278u == -1) {
            this.f126278u = m132960G();
            C37851g.m155719e(C37307a.m153485o(), context, f126247h0, String.valueOf(this.f126278u));
        }
        return this.f126278u < i11;
    }

    /* renamed from: l */
    public String m132968l() {
        return this.f126275r;
    }

    /* renamed from: m */
    public int m132969m() {
        return this.f126261d;
    }

    /* renamed from: p */
    public boolean m132972p() {
        return this.f126265h;
    }

    /* renamed from: q */
    public boolean m132973q() {
        return this.f126266i;
    }

    /* renamed from: r */
    public String m132974r() {
        return this.f126268k;
    }

    /* renamed from: s */
    public boolean m132975s() {
        return this.f126263f;
    }

    /* renamed from: t */
    public boolean m132976t() {
        return this.f126262e;
    }

    /* renamed from: u */
    public String m132977u() {
        return this.f126274q;
    }

    /* renamed from: v */
    public int m132978v() {
        int i11 = this.f126258a;
        if (i11 < 1000 || i11 > 20000) {
            C37848d.m155692g(f126253v, "time(def) = 10000");
            return 10000;
        }
        C37848d.m155692g(f126253v, "time = " + this.f126258a);
        return this.f126258a;
    }

    /* renamed from: w */
    public List<b> m132979w() {
        return this.f126277t;
    }

    /* renamed from: x */
    public boolean m132980x() {
        return this.f126267j;
    }

    /* renamed from: y */
    public boolean m132981y() {
        return this.f126270m;
    }

    /* renamed from: z */
    public boolean m132982z() {
        return this.f126276s;
    }

    /* renamed from: D */
    public void m132957D() {
        Context contextM153506c = C37308b.m153502e().m153506c();
        String strM155716b = C37851g.m155716b(C37307a.m153485o(), contextM153506c, f126229P, null);
        try {
            this.f126278u = Integer.parseInt(C37851g.m155716b(C37307a.m153485o(), contextM153506c, f126247h0, "-1"));
        } catch (Exception unused) {
        }
        m132970n(strM155716b);
    }

    /* renamed from: G */
    public final int m132960G() {
        String strM153507d = C37308b.m153502e().m153507d();
        if (TextUtils.isEmpty(strM153507d)) {
            return -1;
        }
        String strReplaceAll = strM153507d.replaceAll("=", "");
        if (strReplaceAll.length() >= 5) {
            strReplaceAll = strReplaceAll.substring(0, 5);
        }
        int iM132949a = (int) (m132949a(strReplaceAll) % 10000);
        if (iM132949a < 0) {
            return iM132949a * (-1);
        }
        return iM132949a;
    }

    /* renamed from: e */
    public final void m132962e(C37307a c37307a) {
        try {
            JSONObject jSONObjectM132961I = m132961I();
            C37851g.m155719e(c37307a, C37308b.m153502e().m153506c(), f126229P, jSONObjectM132961I.toString());
        } catch (Exception e11) {
            C37848d.m155690e(e11);
        }
    }

    /* renamed from: n */
    public final void m132970n(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            m132964g(new JSONObject(str));
        } catch (Throwable th2) {
            C37848d.m155690e(th2);
        }
    }

    /* renamed from: o */
    public final void m132971o(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject(f126232S);
            if (jSONObjectOptJSONObject != null) {
                m132964g(jSONObjectOptJSONObject);
            } else {
                C37848d.m155695j(f126253v, "empty config");
            }
        } catch (Throwable th2) {
            C37848d.m155690e(th2);
        }
    }
}
