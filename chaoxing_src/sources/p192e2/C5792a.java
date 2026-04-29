package p192e2;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p026c2.C2655a;
import p026c2.C2656b;
import p234i2.C6018b;
import p244j2.C6067b;
import p264l2.C6120a;
import p264l2.C6121b;
import p284n2.C6271d;
import p284n2.C6274g;
import p284n2.C6278k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5792a {

    /* renamed from: A */
    public static final boolean f18114A = true;

    /* renamed from: B */
    public static final boolean f18115B = false;

    /* renamed from: C */
    public static final boolean f18116C = true;

    /* renamed from: D */
    public static final boolean f18117D = true;

    /* renamed from: E */
    public static final String f18118E = "";

    /* renamed from: F */
    public static final boolean f18119F = false;

    /* renamed from: G */
    public static final boolean f18120G = false;

    /* renamed from: H */
    public static final boolean f18121H = false;

    /* renamed from: I */
    public static final boolean f18122I = false;

    /* renamed from: J */
    public static final boolean f18123J = true;

    /* renamed from: K */
    public static final String f18124K = "";

    /* renamed from: L */
    public static final boolean f18125L = false;

    /* renamed from: M */
    public static final String f18126M = "";

    /* renamed from: N */
    public static final int f18127N = 1000;

    /* renamed from: O */
    public static final int f18128O = 20000;

    /* renamed from: P */
    public static final String f18129P = "alipay_cashier_dynamic_config";

    /* renamed from: Q */
    public static final String f18130Q = "timeout";

    /* renamed from: R */
    public static final String f18131R = "h5_port_degrade";

    /* renamed from: S */
    public static final String f18132S = "st_sdk_config";

    /* renamed from: T */
    public static final String f18133T = "tbreturl";

    /* renamed from: U */
    public static final String f18134U = "launchAppSwitch";

    /* renamed from: V */
    public static final String f18135V = "configQueryInterval";

    /* renamed from: W */
    public static final String f18136W = "deg_log_mcgw";

    /* renamed from: X */
    public static final String f18137X = "deg_start_srv_first";

    /* renamed from: Y */
    public static final String f18138Y = "prev_jump_dual";

    /* renamed from: Z */
    public static final String f18139Z = "use_sc_only";

    /* renamed from: a0 */
    public static final String f18140a0 = "bind_use_imp";

    /* renamed from: b0 */
    public static final String f18141b0 = "retry_bnd_once";

    /* renamed from: c0 */
    public static final String f18142c0 = "skip_trans";

    /* renamed from: d0 */
    public static final String f18143d0 = "start_trans";

    /* renamed from: e0 */
    public static final String f18144e0 = "up_before_pay";

    /* renamed from: f0 */
    public static final String f18145f0 = "lck_k";

    /* renamed from: g0 */
    public static final String f18146g0 = "use_sc_lck_a";

    /* renamed from: h0 */
    public static final String f18147h0 = "utdid_factor";

    /* renamed from: i0 */
    public static final String f18148i0 = "scheme_pay_2";

    /* renamed from: j0 */
    public static final String f18149j0 = "intercept_batch";

    /* renamed from: k0 */
    public static final String f18150k0 = "bind_with_startActivity";

    /* renamed from: l0 */
    public static C5792a f18151l0 = null;

    /* renamed from: m0 */
    public static final char[] f18152m0 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '+', '/'};

    /* renamed from: v */
    public static final String f18153v = "DynCon";

    /* renamed from: w */
    public static final int f18154w = 10000;

    /* renamed from: x */
    public static final String f18155x = "https://h5.m.taobao.com/mlapp/olist.html";

    /* renamed from: y */
    public static final int f18156y = 10;

    /* renamed from: z */
    public static final boolean f18157z = true;

    /* renamed from: a */
    public int f18158a = 10000;

    /* renamed from: b */
    public boolean f18159b = false;

    /* renamed from: c */
    public String f18160c = f18155x;

    /* renamed from: d */
    public int f18161d = 10;

    /* renamed from: e */
    public boolean f18162e = true;

    /* renamed from: f */
    public boolean f18163f = true;

    /* renamed from: g */
    public boolean f18164g = false;

    /* renamed from: h */
    public boolean f18165h = false;

    /* renamed from: i */
    public boolean f18166i = true;

    /* renamed from: j */
    public boolean f18167j = true;

    /* renamed from: k */
    public String f18168k = "";

    /* renamed from: l */
    public boolean f18169l = false;

    /* renamed from: m */
    public boolean f18170m = false;

    /* renamed from: n */
    public boolean f18171n = false;

    /* renamed from: o */
    public boolean f18172o = false;

    /* renamed from: p */
    public boolean f18173p = true;

    /* renamed from: q */
    public String f18174q = "";

    /* renamed from: r */
    public String f18175r = "";

    /* renamed from: s */
    public boolean f18176s = false;

    /* renamed from: t */
    public List<b> f18177t = null;

    /* renamed from: u */
    public int f18178u = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: e2.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C6120a f18179a;

        /* renamed from: b */
        public final /* synthetic */ Context f18180b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(C6120a c6120a, Context context) {
            this.f18179a = c6120a;
            this.f18180b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C6018b c6018bM20301a = new C6067b().m20301a(this.f18179a, this.f18180b);
                if (c6018bM20301a != null) {
                    C5792a.this.m19425o(c6018bM20301a.m20284a());
                    C5792a.this.m19416e(C6120a.m20519o());
                }
            } catch (Throwable th) {
                C6271d.m20878e(th);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e2.a$b */
    public static final class b {

        /* renamed from: a */
        public final String f18182a;

        /* renamed from: b */
        public final int f18183b;

        /* renamed from: c */
        public final String f18184c;

        /* renamed from: d */
        public static JSONObject m19440d(b bVar) throws JSONException {
            if (bVar == null) {
                return null;
            }
            try {
                return new JSONObject().put("pn", bVar.f18182a).put(DispatchConstants.VERSION, bVar.f18183b).put("pk", bVar.f18184c);
            } catch (JSONException e10) {
                C6271d.m20878e(e10);
                return null;
            }
        }

        /* renamed from: a */
        public static b m19437a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new b(jSONObject.optString("pn"), jSONObject.optInt(DispatchConstants.VERSION, 0), jSONObject.optString("pk"));
        }

        /* renamed from: b */
        public static List<b> m19438b(JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i9 = 0; i9 < length; i9++) {
                b bVarM19437a = m19437a(jSONArray.optJSONObject(i9));
                if (bVarM19437a != null) {
                    arrayList.add(bVarM19437a);
                }
            }
            return arrayList;
        }

        /* renamed from: c */
        public static JSONArray m19439c(List<b> list) {
            if (list == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<b> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(m19440d(it.next()));
            }
            return jSONArray;
        }

        public b(String str, int i9, String str2) {
            this.f18182a = str;
            this.f18183b = i9;
            this.f18184c = str2;
        }

        public String toString() {
            return String.valueOf(m19440d(this));
        }
    }

    /* renamed from: a */
    public static long m19403a(String str) {
        return m19404b(str, 6);
    }

    /* renamed from: b */
    public static long m19404b(String str, int i9) {
        int iPow = (int) Math.pow(2.0d, i9);
        int length = str.length();
        long j9 = 0;
        int i10 = length;
        for (int i11 = 0; i11 < length; i11++) {
            j9 += Integer.parseInt(String.valueOf(m19407k(str.substring(i11, r5)))) * ((long) Math.pow(iPow, i10 - 1));
            i10--;
        }
        return j9;
    }

    /* renamed from: k */
    public static int m19407k(String str) {
        for (int i9 = 0; i9 < 64; i9++) {
            if (str.equals(String.valueOf(f18152m0[i9]))) {
                return i9;
            }
        }
        return 0;
    }

    /* renamed from: H */
    public static C5792a m19402H() {
        if (f18151l0 == null) {
            C5792a c5792a = new C5792a();
            f18151l0 = c5792a;
            c5792a.m19411D();
        }
        return f18151l0;
    }

    /* renamed from: A */
    public boolean m19408A() {
        return this.f18171n;
    }

    /* renamed from: B */
    public String m19409B() {
        return this.f18160c;
    }

    /* renamed from: C */
    public boolean m19410C() {
        return this.f18173p;
    }

    /* renamed from: E */
    public boolean m19412E() {
        return this.f18159b;
    }

    /* renamed from: F */
    public boolean m19413F() {
        return this.f18172o;
    }

    /* renamed from: I */
    public final JSONObject m19415I() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(f18130Q, m19432v());
        jSONObject.put(f18131R, m19412E());
        jSONObject.put(f18133T, m19409B());
        jSONObject.put(f18135V, m19423m());
        jSONObject.put(f18134U, b.m19439c(m19433w()));
        jSONObject.put(f18148i0, m19430t());
        jSONObject.put(f18149j0, m19429s());
        jSONObject.put(f18136W, m19426p());
        jSONObject.put(f18137X, m19427q());
        jSONObject.put(f18138Y, m19434x());
        jSONObject.put(f18139Z, m19428r());
        jSONObject.put(f18140a0, m19420i());
        jSONObject.put(f18141b0, m19435y());
        jSONObject.put(f18142c0, m19408A());
        jSONObject.put(f18143d0, m19413F());
        jSONObject.put(f18144e0, m19410C());
        jSONObject.put(f18146g0, m19436z());
        jSONObject.put(f18145f0, m19431u());
        jSONObject.put(f18150k0, m19422l());
        return jSONObject;
    }

    /* renamed from: f */
    public void m19417f(C6120a c6120a, Context context, boolean z9) {
        a aVar = new a(c6120a, context);
        if (z9) {
            if (C6278k.m20961s(600L, aVar, "AlipayDCPBlok")) {
                return;
            }
            C2655a.m2069i(c6120a, C2656b.f2125l, C2656b.f2138r0, "");
        } else {
            Thread thread = new Thread(aVar);
            thread.setName("AlipayDCP");
            thread.start();
        }
    }

    /* renamed from: g */
    public final void m19418g(JSONObject jSONObject) {
        this.f18158a = jSONObject.optInt(f18130Q, 10000);
        this.f18159b = jSONObject.optBoolean(f18131R, false);
        this.f18160c = jSONObject.optString(f18133T, f18155x).trim();
        this.f18161d = jSONObject.optInt(f18135V, 10);
        this.f18177t = b.m19438b(jSONObject.optJSONArray(f18134U));
        this.f18162e = jSONObject.optBoolean(f18148i0, true);
        this.f18163f = jSONObject.optBoolean(f18149j0, true);
        this.f18165h = jSONObject.optBoolean(f18136W, false);
        this.f18166i = jSONObject.optBoolean(f18137X, true);
        this.f18167j = jSONObject.optBoolean(f18138Y, true);
        this.f18168k = jSONObject.optString(f18139Z, "");
        this.f18169l = jSONObject.optBoolean(f18140a0, false);
        this.f18170m = jSONObject.optBoolean(f18141b0, false);
        this.f18171n = jSONObject.optBoolean(f18142c0, false);
        this.f18172o = jSONObject.optBoolean(f18143d0, false);
        this.f18173p = jSONObject.optBoolean(f18144e0, true);
        this.f18174q = jSONObject.optString(f18145f0, "");
        this.f18176s = jSONObject.optBoolean(f18146g0, false);
        this.f18175r = jSONObject.optString(f18150k0, "");
    }

    /* renamed from: h */
    public void m19419h(boolean z9) {
        this.f18164g = z9;
    }

    /* renamed from: i */
    public boolean m19420i() {
        return this.f18169l;
    }

    /* renamed from: j */
    public boolean m19421j(Context context, int i9) {
        if (this.f18178u == -1) {
            this.f18178u = m19414G();
            C6274g.m20907e(C6120a.m20519o(), context, f18147h0, String.valueOf(this.f18178u));
        }
        return this.f18178u < i9;
    }

    /* renamed from: l */
    public String m19422l() {
        return this.f18175r;
    }

    /* renamed from: m */
    public int m19423m() {
        return this.f18161d;
    }

    /* renamed from: p */
    public boolean m19426p() {
        return this.f18165h;
    }

    /* renamed from: q */
    public boolean m19427q() {
        return this.f18166i;
    }

    /* renamed from: r */
    public String m19428r() {
        return this.f18168k;
    }

    /* renamed from: s */
    public boolean m19429s() {
        return this.f18163f;
    }

    /* renamed from: t */
    public boolean m19430t() {
        return this.f18162e;
    }

    /* renamed from: u */
    public String m19431u() {
        return this.f18174q;
    }

    /* renamed from: v */
    public int m19432v() {
        int i9 = this.f18158a;
        if (i9 < 1000 || i9 > 20000) {
            C6271d.m20880g(f18153v, "time(def) = 10000");
            return 10000;
        }
        C6271d.m20880g(f18153v, "time = " + this.f18158a);
        return this.f18158a;
    }

    /* renamed from: w */
    public List<b> m19433w() {
        return this.f18177t;
    }

    /* renamed from: x */
    public boolean m19434x() {
        return this.f18167j;
    }

    /* renamed from: y */
    public boolean m19435y() {
        return this.f18170m;
    }

    /* renamed from: z */
    public boolean m19436z() {
        return this.f18176s;
    }

    /* renamed from: D */
    public void m19411D() {
        Context contextM20540c = C6121b.m20536e().m20540c();
        String strM20904b = C6274g.m20904b(C6120a.m20519o(), contextM20540c, f18129P, null);
        try {
            this.f18178u = Integer.parseInt(C6274g.m20904b(C6120a.m20519o(), contextM20540c, f18147h0, "-1"));
        } catch (Exception unused) {
        }
        m19424n(strM20904b);
    }

    /* renamed from: G */
    public final int m19414G() {
        String strM20541d = C6121b.m20536e().m20541d();
        if (TextUtils.isEmpty(strM20541d)) {
            return -1;
        }
        String strReplaceAll = strM20541d.replaceAll("=", "");
        if (strReplaceAll.length() >= 5) {
            strReplaceAll = strReplaceAll.substring(0, 5);
        }
        int iM19403a = (int) (m19403a(strReplaceAll) % 10000);
        if (iM19403a < 0) {
            return iM19403a * (-1);
        }
        return iM19403a;
    }

    /* renamed from: e */
    public final void m19416e(C6120a c6120a) {
        try {
            JSONObject jSONObjectM19415I = m19415I();
            C6274g.m20907e(c6120a, C6121b.m20536e().m20540c(), f18129P, jSONObjectM19415I.toString());
        } catch (Exception e10) {
            C6271d.m20878e(e10);
        }
    }

    /* renamed from: n */
    public final void m19424n(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            m19418g(new JSONObject(str));
        } catch (Throwable th) {
            C6271d.m20878e(th);
        }
    }

    /* renamed from: o */
    public final void m19425o(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject(f18132S);
            if (jSONObjectOptJSONObject != null) {
                m19418g(jSONObjectOptJSONObject);
            } else {
                C6271d.m20883j(f18153v, "empty config");
            }
        } catch (Throwable th) {
            C6271d.m20878e(th);
        }
    }
}
