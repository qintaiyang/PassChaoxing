package com.networkbench.agent.impl.util;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.PrivacyDataType;
import com.networkbench.agent.impl.crash.C29220b;
import com.networkbench.agent.impl.data.p394c.C29269a;
import com.networkbench.agent.impl.data.type.C29293b;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.HarvestConfiguration;
import com.networkbench.agent.impl.harvest.p406a.C29412e;
import com.networkbench.agent.impl.harvest.p406a.C29420m;
import com.networkbench.agent.impl.harvest.p406a.p407a.C29406b;
import com.networkbench.agent.impl.harvest.p408b.C29430b;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.C29247j;
import com.networkbench.agent.impl.p391d.C29249l;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p400f.C29330b;
import com.networkbench.agent.impl.p410i.C29438a;
import com.networkbench.agent.impl.p410i.C29440c;
import com.networkbench.agent.impl.util.p427a.C29674h;
import com.networkbench.agent.impl.webview.JsPageUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.text.MessageFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29705p {

    /* renamed from: F */
    public static final int f112215F = 2000;

    /* renamed from: L */
    public static final int f112216L = 2;

    /* renamed from: l */
    public static long f112223l = 0;

    /* renamed from: m */
    public static long f112224m = 0;

    /* renamed from: p */
    public static boolean f112227p = false;

    /* renamed from: u */
    public static final String f112232u = "X-Tingyun-Tx-Data";

    /* renamed from: v */
    public static final String f112233v = "X-Tingyun-Id";

    /* renamed from: w */
    public static final String f112234w = "X-Tingyun";

    /* renamed from: x */
    public static final String f112235x = "X-Tingyun-Data";

    /* renamed from: y */
    public static final long f112236y = 20000;

    /* renamed from: z */
    public static final String f112237z = "<_TY_C_API>";

    /* renamed from: D */
    public String f112240D;

    /* renamed from: P */
    X509Certificate f112250P;

    /* renamed from: T */
    private JSONArray f112253T;

    /* renamed from: W */
    private String f112256W;

    /* renamed from: aE */
    private String f112264aE;

    /* renamed from: aG */
    private boolean f112266aG;

    /* renamed from: aM */
    private long f112272aM;

    /* renamed from: aN */
    private long f112273aN;

    /* renamed from: aP */
    private int f112275aP;

    /* renamed from: ab */
    private int f112280ab;

    /* renamed from: ac */
    private C29269a f112281ac;

    /* renamed from: ad */
    private C29696g f112282ad;

    /* renamed from: af */
    private Context f112284af;

    /* renamed from: ag */
    private String f112285ag;

    /* renamed from: ah */
    private String f112286ah;

    /* renamed from: ai */
    private String f112287ai;

    /* renamed from: au */
    private String f112298au;

    /* renamed from: av */
    private String f112299av;

    /* renamed from: ax */
    private String f112301ax;

    /* renamed from: ay */
    private boolean f112302ay;

    /* renamed from: az */
    private long f112303az;

    /* renamed from: g */
    boolean f112307g;

    /* renamed from: i */
    public int f112309i;

    /* renamed from: j */
    public String f112310j;

    /* renamed from: Q */
    private static final C29705p f112217Q = new C29705p();

    /* renamed from: a */
    public static int f112218a = 600000;

    /* renamed from: b */
    public static int f112220b = 300000;

    /* renamed from: c */
    public static int f112221c = 10;

    /* renamed from: k */
    public static int f112222k = 0;

    /* renamed from: o */
    public static String f112226o = "";

    /* renamed from: n */
    public static String f112225n = MessageFormat.format("NBS Newlens Agent/{0} ({1} {2})", NBSAgent.getVersion(), "Android", Build.VERSION.RELEASE);

    /* renamed from: q */
    public static int f112228q = 0;

    /* renamed from: r */
    public static boolean f112229r = false;

    /* renamed from: s */
    public static String f112230s = "";

    /* renamed from: t */
    public static int f112231t = 50;

    /* renamed from: B */
    public static final InterfaceC29242e f112214B = C29243f.m117462a();

    /* renamed from: am */
    private static int f112219am = 3;

    /* renamed from: d */
    public boolean f112304d = false;

    /* renamed from: e */
    public boolean f112305e = true;

    /* renamed from: f */
    public String f112306f = "mobile-symbol-upload.tingyun.com";

    /* renamed from: h */
    public String f112308h = "";

    /* renamed from: S */
    private boolean f112252S = false;

    /* renamed from: U */
    private boolean f112254U = false;

    /* renamed from: V */
    private Map<String, String> f112255V = new ConcurrentHashMap();

    /* renamed from: X */
    private long f112257X = 0;

    /* renamed from: Y */
    private boolean f112258Y = true;

    /* renamed from: Z */
    private C29708s f112259Z = new C29708s();

    /* renamed from: aa */
    private boolean f112279aa = false;

    /* renamed from: A */
    public boolean f112238A = true;

    /* renamed from: C */
    public boolean f112239C = false;

    /* renamed from: E */
    public boolean f112241E = false;

    /* renamed from: ae */
    private boolean f112283ae = false;

    /* renamed from: aj */
    private boolean f112288aj = false;

    /* renamed from: ak */
    private long f112289ak = -1;

    /* renamed from: al */
    private AtomicInteger f112290al = new AtomicInteger(0);

    /* renamed from: an */
    private String f112291an = "";

    /* renamed from: ao */
    private String f112292ao = "";

    /* renamed from: ap */
    private String f112293ap = "";

    /* renamed from: aq */
    private AtomicBoolean f112294aq = new AtomicBoolean(true);

    /* renamed from: ar */
    private AtomicInteger f112295ar = new AtomicInteger(1);

    /* renamed from: as */
    private Float f112296as = Float.valueOf(1.0f);

    /* renamed from: at */
    private Map<String, String> f112297at = new HashMap();

    /* renamed from: aw */
    private C29707r f112300aw = null;

    /* renamed from: aA */
    private int f112260aA = 4000;

    /* renamed from: aB */
    private boolean f112261aB = false;

    /* renamed from: aC */
    private boolean f112262aC = false;

    /* renamed from: aD */
    private int f112263aD = 20;

    /* renamed from: G */
    public int f112242G = 16;

    /* renamed from: aF */
    private boolean f112265aF = false;

    /* renamed from: H */
    public HashMap<String, String[]> f112243H = new HashMap<>();

    /* renamed from: I */
    boolean f112244I = false;

    /* renamed from: J */
    public String f112245J = "";

    /* renamed from: aH */
    private String f112267aH = "";

    /* renamed from: K */
    public int f112246K = 0;

    /* renamed from: aI */
    private int f112268aI = 32;

    /* renamed from: aJ */
    private String f112269aJ = "";

    /* renamed from: aK */
    private int f112270aK = 0;

    /* renamed from: aL */
    private String f112271aL = "";

    /* renamed from: aO */
    private boolean f112274aO = true;

    /* renamed from: M */
    int f112247M = 100;

    /* renamed from: aQ */
    private boolean f112276aQ = true;

    /* renamed from: N */
    boolean f112248N = false;

    /* renamed from: aR */
    private C29406b f112277aR = new C29406b();

    /* renamed from: aS */
    private AtomicLong f112278aS = new AtomicLong(0);

    /* renamed from: O */
    String f112249O = "";

    /* renamed from: R */
    private C29702m f112251R = new C29702m();

    /* renamed from: s */
    private void m119820s(boolean z11) {
        if (z11) {
            C29247j.m117504a(C29249l.m117526a().m117539a(true).m117536a(2).m117541b(1).m117538a("NBSAgent").m117540a());
        }
    }

    /* renamed from: a */
    public void m119862a(Date date, boolean z11) {
    }

    /* renamed from: aw */
    public synchronized String m119897aw() {
        return this.f112271aL;
    }

    /* renamed from: ax */
    public synchronized int m119898ax() {
        return this.f112270aK;
    }

    /* renamed from: b */
    public void m119903b(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            this.f112253T = jSONArray;
            if (jSONArray.length() > 0) {
                this.f112254U = true;
            }
            C29245h.m117489p("setApmsIssue : " + this.f112253T.toString());
        } catch (Throwable unused) {
            C29245h.m117489p("setApmsIssue  has an error!");
        }
    }

    /* renamed from: c */
    public int m119906c() {
        return this.f112309i;
    }

    /* renamed from: d */
    public String m119911d() {
        return this.f112256W;
    }

    /* renamed from: e */
    public String m119917e() {
        return this.f112255V.get(ConfigurationName.dataTagKey) == null ? "" : this.f112255V.get(ConfigurationName.dataTagKey);
    }

    /* renamed from: f */
    public Map m119922f() {
        return this.f112255V;
    }

    /* renamed from: g */
    public boolean m119930g() {
        f112214B.mo117454a("NBSGlobalSettings  isViolence_endbled : " + this.f112259Z.m120026t());
        return this.f112259Z.m120026t();
    }

    /* renamed from: h */
    public C29702m m119931h() {
        return this.f112251R;
    }

    /* renamed from: i */
    public C29269a m119936i() {
        return this.f112281ac;
    }

    /* renamed from: j */
    public C29696g m119941j() {
        if (this.f112282ad == null && !TextUtils.isEmpty(this.f112240D)) {
            try {
                return new C29696g(this.f112240D);
            } catch (Throwable th2) {
                f112214B.mo117455a("getEncryptContent has an error :   ", th2);
            }
        }
        return this.f112282ad;
    }

    /* renamed from: k */
    public boolean m119948k() {
        return this.f112252S;
    }

    /* renamed from: l */
    public boolean m119952l() {
        return this.f112259Z.m120000e();
    }

    /* renamed from: m */
    public boolean m119954m() {
        return this.f112259Z.m120024r() && this.f112307g;
    }

    /* renamed from: n */
    public boolean m119957n() {
        return this.f112259Z.m120025s();
    }

    /* renamed from: o */
    public boolean m119960o() {
        return this.f112283ae;
    }

    /* renamed from: p */
    public boolean m119963p() {
        return this.f112261aB;
    }

    /* renamed from: q */
    public String m119964q() {
        return this.f112301ax;
    }

    /* renamed from: r */
    public C29707r m119967r() {
        C29707r c29707r = this.f112300aw;
        return c29707r == null ? new C29707r(0.0d, 0.0d) : c29707r;
    }

    /* renamed from: t */
    public boolean m119973t() {
        return this.f112258Y;
    }

    /* renamed from: u */
    public String m119974u() {
        if (TextUtils.isEmpty(this.f112287ai)) {
            Context context = this.f112284af;
            if (context == null) {
                return "";
            }
            this.f112287ai = C29703n.m119810c(this.f112284af.getSharedPreferences(m119819m(context.getPackageName()), 0).getString(C29703n.m119809b("userId"), ""));
        }
        return this.f112287ai;
    }

    /* renamed from: as */
    public static int m119817as() {
        int iNextInt = new SecureRandom().nextInt();
        return iNextInt < 0 ? -iNextInt : iNextInt < 100 ? iNextInt + 100 : iNextInt;
    }

    /* renamed from: m */
    public static String m119819m(String str) {
        return "nbsagent_preference_" + str;
    }

    /* renamed from: v */
    public static C29705p m119822v() {
        return f112217Q;
    }

    /* renamed from: A */
    public String m119823A() {
        return this.f112286ah;
    }

    /* renamed from: B */
    public boolean m119824B() {
        return this.f112259Z.m120000e() && this.f112288aj;
    }

    /* renamed from: C */
    public int m119825C() {
        return this.f112280ab;
    }

    /* renamed from: D */
    public boolean m119826D() {
        return this.f112290al.get() == 2;
    }

    /* renamed from: E */
    public String m119827E() {
        return this.f112291an;
    }

    /* renamed from: F */
    public boolean m119828F() {
        return this.f112294aq.get();
    }

    /* renamed from: G */
    public int m119829G() {
        return this.f112295ar.get();
    }

    /* renamed from: H */
    public int m119830H() {
        return this.f112295ar.getAndDecrement();
    }

    /* renamed from: I */
    public Map<String, String> m119831I() {
        return this.f112297at;
    }

    /* renamed from: J */
    public String m119832J() {
        return this.f112298au;
    }

    /* renamed from: K */
    public Context m119833K() {
        return this.f112284af;
    }

    /* renamed from: L */
    public String m119834L() {
        return this.f112285ag;
    }

    /* renamed from: M */
    public String m119835M() {
        return this.f112299av;
    }

    /* renamed from: N */
    public int m119836N() {
        return f112219am;
    }

    /* renamed from: O */
    public int m119837O() {
        return this.f112290al.get();
    }

    /* renamed from: P */
    public String m119838P() {
        return this.f112292ao;
    }

    /* renamed from: Q */
    public Float m119839Q() {
        return this.f112296as;
    }

    /* renamed from: R */
    public boolean m119840R() {
        return this.f112302ay;
    }

    /* renamed from: S */
    public long m119841S() {
        return this.f112289ak;
    }

    /* renamed from: T */
    public long m119842T() {
        return this.f112303az;
    }

    /* renamed from: U */
    public String m119843U() {
        return this.f112264aE;
    }

    /* renamed from: V */
    public boolean m119844V() {
        return this.f112266aG;
    }

    /* renamed from: W */
    public void m119845W() {
        this.f112259Z.m119997d();
    }

    /* renamed from: X */
    public boolean m119846X() {
        return this.f112259Z.m120002f();
    }

    /* renamed from: Y */
    public boolean m119847Y() {
        return this.f112259Z.m120004g() && this.f112259Z.m120002f();
    }

    /* renamed from: Z */
    public boolean m119848Z() {
        return this.f112259Z.m120006h();
    }

    /* renamed from: a */
    public void m119858a(String str) {
        if (this.f112266aG) {
            JsPageUtil.setJSAgent(str);
        }
    }

    /* renamed from: aA */
    public boolean m119864aA() {
        return this.f112274aO;
    }

    /* renamed from: aB */
    public boolean m119865aB() {
        return this.f112275aP != 0;
    }

    /* renamed from: aC */
    public int m119866aC() {
        int i11 = this.f112275aP;
        if (i11 > 0 && i11 < 100) {
            this.f112275aP = 100;
        }
        if (this.f112275aP > 1000) {
            this.f112275aP = 1000;
        }
        return this.f112275aP;
    }

    /* renamed from: aD */
    public int m119867aD() {
        int i11 = this.f112247M;
        if (i11 == 0) {
            return 100;
        }
        return i11;
    }

    /* renamed from: aE */
    public C29708s m119868aE() {
        return this.f112259Z;
    }

    /* renamed from: aF */
    public boolean m119869aF() {
        return this.f112276aQ;
    }

    /* renamed from: aG */
    public boolean m119870aG() {
        return this.f112248N;
    }

    /* renamed from: aH */
    public C29406b m119871aH() {
        return this.f112277aR;
    }

    /* renamed from: aI */
    public long m119872aI() {
        return this.f112278aS.get();
    }

    /* renamed from: aJ */
    public void m119873aJ() {
        this.f112278aS.incrementAndGet();
    }

    /* renamed from: aK */
    public String m119874aK() {
        if (C29682ag.m119682r(this.f112249O)) {
            try {
                C29440c.m118514a();
            } catch (Exception unused) {
                return "";
            }
        }
        return this.f112249O;
    }

    /* renamed from: aL */
    public X509Certificate m119875aL() {
        if (this.f112250P == null) {
            this.f112250P = C29438a.m118502a().m118507b(C29420m.m118433a().f111133e);
        }
        return this.f112250P;
    }

    /* renamed from: aa */
    public boolean m119876aa() {
        return this.f112259Z.m120008i();
    }

    /* renamed from: ab */
    public boolean m119877ab() {
        return this.f112259Z.m120010j();
    }

    /* renamed from: ac */
    public int m119878ac() {
        return this.f112263aD;
    }

    /* renamed from: ad */
    public boolean m119879ad() {
        return this.f112259Z.m120012k();
    }

    /* renamed from: ae */
    public boolean m119880ae() {
        return this.f112259Z.m120014l();
    }

    /* renamed from: af */
    public boolean m119881af() {
        return this.f112259Z.m120018n();
    }

    /* renamed from: ag */
    public boolean m119882ag() {
        return this.f112259Z.m120020o();
    }

    /* renamed from: ah */
    public boolean m119883ah() {
        return this.f112259Z.m120022p();
    }

    /* renamed from: ai */
    public boolean m119884ai() {
        return this.f112259Z.m120028v();
    }

    /* renamed from: aj */
    public boolean m119885aj() {
        return this.f112259Z.m120029w();
    }

    /* renamed from: ak */
    public boolean m119886ak() {
        return this.f112259Z.m120016m();
    }

    /* renamed from: al */
    public boolean m119887al() {
        return this.f112259Z.m120023q();
    }

    /* renamed from: am */
    public boolean m119888am() {
        return this.f112259Z.m120027u();
    }

    /* renamed from: ao */
    public String m119890ao() {
        return this.f112245J;
    }

    /* renamed from: aq */
    public boolean m119892aq() {
        return this.f112246K == 1;
    }

    /* renamed from: ar */
    public boolean m119893ar() {
        return !TextUtils.isEmpty(this.f112267aH) && m119892aq() && m119887al();
    }

    /* renamed from: at */
    public int m119894at() {
        return this.f112260aA;
    }

    /* renamed from: av */
    public String m119896av() {
        return this.f112269aJ;
    }

    /* renamed from: ay */
    public void m119899ay() {
        try {
            if (this.f112284af == null || System.currentTimeMillis() - this.f112272aM <= 60000) {
                return;
            }
            int iM118059c = C29330b.m118059c(PrivacyDataType.PrivacyDataNetType);
            if (iM118059c == 0 || iM118059c == 1) {
                m119942j(iM118059c);
                m119965q(m119818m(iM118059c));
                m119968r("");
            } else {
                m119942j(C29709t.m120030a(this.f112284af, iM118059c));
                m119965q(C29709t.m120033a(iM118059c));
                if (this.f112274aO) {
                    m119968r(C29330b.m118055a(PrivacyDataType.PrivacyDataCarrierCode));
                }
            }
            this.f112272aM = System.currentTimeMillis();
        } catch (Throwable th2) {
            f112214B.mo117455a("Exception encountered while attempting to harvest   takePhoneNetworkState:   ", th2);
        }
    }

    /* renamed from: c */
    public void m119909c(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (str.length() > 128) {
                str = str.substring(0, 128);
            }
            this.f112256W = str;
            new C29677ab(m119822v().m119833K()).m119526p(str);
        } catch (Throwable unused) {
            C29245h.m117478e("设置oaid出现错误, context对象没有初始化.... ");
        }
    }

    /* renamed from: d */
    public void m119914d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.startsWith("null");
    }

    /* renamed from: e */
    public void m119919e(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("null")) {
            return;
        }
        this.f112240D = str;
    }

    /* renamed from: f */
    public void m119925f(boolean z11) {
        this.f112261aB = z11;
    }

    /* renamed from: h */
    public void m119935h(boolean z11) {
        this.f112262aC = z11;
    }

    /* renamed from: i */
    public void m119940i(boolean z11) {
        this.f112288aj = z11;
    }

    /* renamed from: k */
    public void m119946k(String str) {
        this.f112299av = str;
    }

    /* renamed from: l */
    public void m119950l(String str) {
        this.f112293ap = str;
    }

    /* renamed from: n */
    public void m119955n(String str) {
        this.f112264aE = str;
    }

    /* renamed from: o */
    public void m119959o(boolean z11) {
        this.f112244I = z11;
    }

    /* renamed from: p */
    public void m119961p(String str) {
        this.f112267aH = str;
    }

    /* renamed from: q */
    public void m119965q(String str) {
        this.f112269aJ = str;
    }

    /* renamed from: t */
    public void m119972t(String str) {
        this.f112249O = str;
    }

    /* renamed from: w */
    public boolean m119975w() {
        return this.f112262aC;
    }

    /* renamed from: x */
    public void m119976x() {
        this.f112290al.set(2);
        this.f112297at.put("status", "{o:c|b:" + this.f112293ap + C37850f.f139769d);
        this.f112298au = "";
    }

    /* renamed from: y */
    public boolean m119977y() {
        return this.f112290al.get() == 1;
    }

    /* renamed from: z */
    public boolean m119978z() {
        return this.f112290al.get() == 0;
    }

    private C29705p() {
        this.f112307g = true;
        this.f112307g = 50 < C29220b.m117301c();
    }

    /* renamed from: an */
    public boolean m119889an() {
        List<String> cellInfoConfig = HarvestConfiguration.getCellInfoConfig();
        if ((cellInfoConfig != null && cellInfoConfig.size() > 0) || this.f112244I) {
            return true;
        }
        return false;
    }

    /* renamed from: ap */
    public String m119891ap() {
        String strM119974u = m119974u();
        if (TextUtils.isEmpty(strM119974u)) {
            return "c=A|" + this.f112267aH + ";";
        }
        return "c=A|" + this.f112267aH + ";" + m119821u(strM119974u) + ";";
    }

    /* renamed from: au */
    public String m119895au() {
        String strReplace = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
        if (strReplace != null) {
            int length = strReplace.length();
            int i11 = this.f112268aI;
            if (length > i11) {
                return strReplace.substring(0, i11);
            }
            return strReplace;
        }
        return strReplace;
    }

    /* renamed from: az */
    public long m119900az() {
        return System.currentTimeMillis() - this.f112273aN;
    }

    /* renamed from: d */
    public void m119915d(boolean z11) {
        this.f112259Z.m119998d(z11);
    }

    /* renamed from: f */
    public void m119924f(String str) {
        this.f112301ax = str;
    }

    /* renamed from: g */
    public void m119929g(boolean z11) {
        this.f112258Y = z11;
    }

    /* renamed from: h */
    public void m119934h(String str) {
        this.f112286ah = str;
    }

    /* renamed from: i */
    public void m119939i(String str) {
        this.f112291an = str;
    }

    /* renamed from: k */
    public void m119947k(boolean z11) {
        this.f112302ay = z11;
    }

    /* renamed from: l */
    public void m119951l(boolean z11) {
        this.f112266aG = z11;
    }

    /* renamed from: m */
    public void m119953m(boolean z11) {
        this.f112259Z.m120019o(z11);
    }

    /* renamed from: n */
    public void m119956n(boolean z11) {
        this.f112259Z.m120013l(z11);
    }

    /* renamed from: o */
    public void m119958o(String str) {
        this.f112245J = str;
    }

    /* renamed from: p */
    public void m119962p(boolean z11) {
        this.f112274aO = z11;
    }

    /* renamed from: q */
    public void m119966q(boolean z11) {
        this.f112276aQ = z11;
    }

    /* renamed from: r */
    public synchronized void m119968r(String str) {
        try {
            if (str == null) {
                this.f112271aL = "";
            } else {
                this.f112271aL = str;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: m */
    private String m119818m(int i11) {
        if (i11 == 0) {
            return C29709t.m120033a(i11);
        }
        return C29709t.m120033a(-1);
    }

    /* renamed from: a */
    public void m119863a(boolean z11) {
        this.f112259Z.m120021p(z11);
    }

    /* renamed from: d */
    public void m119913d(int i11) {
        this.f112259Z.m119990a(i11, true);
    }

    /* renamed from: e */
    public void m119920e(boolean z11) {
        this.f112283ae = z11;
    }

    /* renamed from: f */
    public void m119923f(int i11) {
        this.f112263aD = i11;
    }

    /* renamed from: g */
    public void m119928g(String str) {
        this.f112287ai = str;
        Context context = this.f112284af;
        if (context == null) {
            return;
        }
        this.f112284af.getSharedPreferences(m119819m(context.getPackageName()), 0).edit().putString(C29703n.m119809b("userId"), C29703n.m119809b(str)).apply();
    }

    /* renamed from: h */
    public void m119932h(int i11) {
        this.f112260aA = i11;
    }

    /* renamed from: i */
    public void m119937i(int i11) {
        this.f112268aI = i11;
    }

    /* renamed from: k */
    public void m119945k(int i11) {
        Logger.debug("NBSStackService", "setStackInterval : " + i11);
        this.f112275aP = i11;
    }

    /* renamed from: l */
    public void m119949l(int i11) {
        if (i11 == 0) {
            i11 = 100;
        }
        this.f112247M = i11;
    }

    /* renamed from: a */
    public JSONArray m119849a() {
        return this.f112253T;
    }

    /* renamed from: d */
    public String m119912d(long j11) {
        return C29676aa.m119434a();
    }

    /* renamed from: e */
    public void m119918e(int i11) {
        this.f112259Z.m120017n(i11 == 1);
    }

    /* renamed from: f */
    public long m119921f(long j11) {
        return TimeUnit.SECONDS.convert((j11 * 1000) - this.f112273aN, TimeUnit.MILLISECONDS);
    }

    /* renamed from: h */
    public void m119933h(long j11) {
        this.f112273aN = j11;
        f112214B.mo117454a("setExcursion time : " + j11);
    }

    /* renamed from: i */
    public void m119938i(long j11) {
        this.f112278aS.addAndGet(j11);
    }

    /* renamed from: a */
    public void m119851a(int i11) {
        C29245h.m117490q("setOldFeature :  设置一下历史保存的feature值 : " + i11);
        this.f112309i = i11;
    }

    /* renamed from: b */
    public boolean m119905b() {
        return this.f112254U;
    }

    /* renamed from: e */
    public long m119916e(long j11) {
        return j11 - this.f112273aN;
    }

    /* renamed from: j */
    public void m119944j(boolean z11) {
        this.f112294aq.set(z11);
    }

    /* renamed from: r */
    public void m119969r(boolean z11) {
        this.f112248N = z11;
    }

    /* renamed from: u */
    private String m119821u(String str) {
        if (this.f112239C) {
            try {
                String strSubstring = "";
                if (!C29713x.m120074c(C29412e.f111117c) && !C29713x.m120074c(C29412e.f111116b)) {
                    strSubstring = C29412e.f111116b;
                    if (strSubstring.startsWith("04")) {
                        strSubstring = strSubstring.substring(2);
                    }
                    f112214B.mo117454a("sm4 encrypt keyString:" + strSubstring + ", raw value:" + C29412e.f111117c);
                }
                return "u=gm#" + strSubstring + "#" + C29682ag.m119619b(C29674h.m119421a(C29682ag.m119643d(C29412e.f111117c), str.getBytes("UTF-8")));
            } catch (Throwable unused) {
                return "u=";
            }
        }
        return "u=base64#" + C29703n.m119809b(str);
    }

    /* renamed from: b */
    public void m119904b(boolean z11) {
        this.f112279aa = z11;
    }

    /* renamed from: j */
    public void m119943j(String str) {
        this.f112285ag = str;
    }

    /* renamed from: s */
    public long m119970s() {
        return this.f112257X;
    }

    /* renamed from: a */
    public void m119859a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f112255V.put(str, str2);
    }

    /* renamed from: b */
    public void m119901b(int i11) {
        this.f112280ab = i11;
    }

    /* renamed from: j */
    public synchronized void m119942j(int i11) {
        this.f112270aK = i11;
    }

    /* renamed from: s */
    public void m119971s(String str) {
        this.f112277aR = new C29406b();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f112277aR.m118377a(jSONObject.getInt("gpsUseTimePer"));
            this.f112277aR.m118381c(jSONObject.getInt("gpsUseTime10m"));
            this.f112277aR.m118379b(jSONObject.getInt("gpsUseCount10m"));
            this.f112277aR.m118383d(jSONObject.getInt("wakeLockHeldTimePer"));
            this.f112277aR.m118385e(jSONObject.getInt("wakeLockHeldTime10m"));
            this.f112277aR.m118387f(jSONObject.getInt("wakeLockAcquiredCount10m"));
            this.f112277aR.m118389g(jSONObject.getInt("wakeupAlarmCount10m"));
            this.f112277aR.m118391h(jSONObject.getInt("alarmCount10m"));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public void m119902b(long j11) {
        this.f112289ak = j11;
    }

    /* renamed from: c */
    public void m119910c(boolean z11) {
        this.f112252S = z11;
        m119820s(z11);
    }

    /* renamed from: g */
    public void m119927g(int i11) {
        this.f112246K = i11;
    }

    /* renamed from: a */
    public void m119855a(C29269a c29269a) {
        this.f112281ac = c29269a;
    }

    /* renamed from: g */
    public long m119926g(long j11) {
        return TimeUnit.SECONDS.convert(j11 - this.f112273aN, TimeUnit.MILLISECONDS);
    }

    /* renamed from: a */
    public void m119856a(C29696g c29696g) {
        this.f112282ad = c29696g;
    }

    /* renamed from: c */
    public void m119908c(long j11) {
        this.f112303az = j11;
    }

    /* renamed from: a */
    public void m119850a(double d11, double d12) {
        this.f112300aw = new C29707r(d11, d12);
    }

    /* renamed from: c */
    public void m119907c(int i11) {
        this.f112259Z.m119989a(i11);
    }

    /* renamed from: a */
    public void m119853a(long j11) {
        if (this.f112257X > 0) {
            return;
        }
        this.f112257X = j11;
    }

    /* renamed from: a */
    public void m119854a(Context context) {
        this.f112284af = context;
    }

    /* renamed from: a */
    public void m119857a(Float f11) {
        this.f112296as = f11;
    }

    /* renamed from: a */
    public void m119852a(int i11, boolean z11) {
        if (C29293b.m117884a().m117899i()) {
            if (!this.f112265aF) {
                this.f112259Z.m119990a(i11, true);
                if (!z11) {
                    C29430b.m118455a().m118462d(i11);
                }
            }
            this.f112265aF = true;
        }
    }

    /* renamed from: a */
    public void m119860a(String str, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f112243H.put(str, strArr);
    }

    /* renamed from: a */
    public static String m119816a(String str, int i11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(";");
        sb2.append("c=2");
        sb2.append(";");
        sb2.append("r=");
        sb2.append(i11);
        sb2.append(";");
        String strM119974u = m119822v().m119974u();
        if (!TextUtils.isEmpty(strM119974u)) {
            try {
                String strM119619b = C29682ag.m119619b(C29704o.m119813a(strM119974u.getBytes("UTF-8")));
                sb2.append("u=");
                sb2.append(strM119619b);
                sb2.append("::");
                sb2.append(C29704o.m119811a());
            } catch (Throwable unused) {
            }
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public void m119861a(X509Certificate x509Certificate) {
        this.f112250P = x509Certificate;
    }
}
