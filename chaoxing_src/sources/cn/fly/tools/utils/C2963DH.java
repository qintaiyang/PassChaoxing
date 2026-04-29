package cn.fly.tools.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.location.Location;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import cn.fly.FlySDK;
import cn.fly.commons.C2804ac;
import cn.fly.commons.C2871n;
import cn.fly.commons.C2875r;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p053b.C2933c;
import cn.fly.tools.p054c.C2948a;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* renamed from: cn.fly.tools.utils.DH */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2963DH {
    public static final int GPI_STRATEGY_VALIDITY_3_MINUTE = 180000;
    public static final int GPI_STRATEGY_VALIDITY_ALL = 0;

    /* renamed from: cn.fly.tools.utils.DH$DHResponder */
    public interface DHResponder {
        void onResponse(DHResponse dHResponse) throws Throwable;
    }

    /* renamed from: cn.fly.tools.utils.DH$DHResponse */
    public static class DHResponse {

        /* renamed from: C */
        private ArrayList<HashMap<String, String>> f4148C;

        /* renamed from: D */
        private String f4149D;

        /* renamed from: F */
        private Object f4151F;

        /* renamed from: G */
        private ArrayList<HashMap<String, Object>> f4152G;

        /* renamed from: H */
        private String f4153H;

        /* renamed from: I */
        private HashMap<String, Object> f4154I;

        /* renamed from: K */
        private HashMap<String, Object> f4156K;

        /* renamed from: L */
        private String f4157L;

        /* renamed from: M */
        private ArrayList<ArrayList<String>> f4158M;

        /* renamed from: N */
        private String f4159N;

        /* renamed from: O */
        private HashMap<String, HashMap<String, Long>> f4160O;

        /* renamed from: P */
        private HashMap<String, Long> f4161P;

        /* renamed from: Q */
        private String f4162Q;

        /* renamed from: R */
        private String f4163R;

        /* renamed from: S */
        private boolean f4164S;

        /* renamed from: T */
        private boolean f4165T;

        /* renamed from: U */
        private boolean f4166U;

        /* renamed from: V */
        private boolean f4167V;

        /* renamed from: W */
        private boolean f4168W;

        /* renamed from: X */
        private boolean f4169X;

        /* renamed from: Y */
        private boolean f4170Y;

        /* renamed from: Z */
        private boolean f4171Z;

        /* renamed from: a */
        private boolean f4172a;

        /* renamed from: aA */
        private String f4173aA;

        /* renamed from: aB */
        private String f4174aB;

        /* renamed from: aC */
        private long f4175aC;

        /* renamed from: aD */
        private double f4176aD;

        /* renamed from: aE */
        private int f4177aE;

        /* renamed from: aF */
        private boolean f4178aF;

        /* renamed from: aG */
        private String f4179aG;

        /* renamed from: aH */
        private String f4180aH;

        /* renamed from: aI */
        private int f4181aI;

        /* renamed from: aJ */
        private int f4182aJ;

        /* renamed from: aK */
        private String f4183aK;

        /* renamed from: aL */
        private int f4184aL;

        /* renamed from: aN */
        private HashMap<String, Object> f4186aN;

        /* renamed from: aP */
        private ArrayList<HashMap<String, Object>> f4188aP;

        /* renamed from: aQ */
        private String f4189aQ;

        /* renamed from: aS */
        private String f4191aS;

        /* renamed from: aU */
        private boolean f4193aU;

        /* renamed from: aV */
        private ArrayList<HashMap<String, Object>> f4194aV;

        /* renamed from: aZ */
        private boolean f4198aZ;

        /* renamed from: aa */
        private String f4199aa;

        /* renamed from: ab */
        private String f4200ab;

        /* renamed from: ac */
        private String f4201ac;

        /* renamed from: ad */
        private String f4202ad;

        /* renamed from: ae */
        private int f4203ae;

        /* renamed from: af */
        private int f4204af;

        /* renamed from: al */
        private String f4210al;

        /* renamed from: am */
        private String f4211am;

        /* renamed from: an */
        private String f4212an;

        /* renamed from: ao */
        private String f4213ao;

        /* renamed from: ap */
        private long f4214ap;

        /* renamed from: aq */
        private String f4215aq;

        /* renamed from: ar */
        private String f4216ar;

        /* renamed from: as */
        private String f4217as;

        /* renamed from: at */
        private String f4218at;

        /* renamed from: au */
        private String f4219au;

        /* renamed from: av */
        private HashMap<String, Object> f4220av;

        /* renamed from: aw */
        private ApplicationInfo f4221aw;

        /* renamed from: az */
        private String f4224az;

        /* renamed from: b */
        private String f4225b;

        /* renamed from: ba */
        private ArrayList<HashMap<String, Object>> f4226ba;

        /* renamed from: bb */
        private String f4227bb;

        /* renamed from: bd */
        private String f4229bd;

        /* renamed from: d */
        private String f4231d;

        /* renamed from: g */
        private String f4234g;

        /* renamed from: h */
        private String f4235h;

        /* renamed from: k */
        private String f4238k;

        /* renamed from: n */
        private String f4241n;

        /* renamed from: p */
        private String f4243p;

        /* renamed from: q */
        private String f4244q;

        /* renamed from: s */
        private boolean f4246s;

        /* renamed from: u */
        private String f4248u;

        /* renamed from: v */
        private String f4249v;

        /* renamed from: w */
        private String f4250w;

        /* renamed from: y */
        private String f4252y;

        /* renamed from: c */
        private LinkedList<String> f4230c = new LinkedList<>();

        /* renamed from: e */
        private LinkedList<String> f4232e = new LinkedList<>();

        /* renamed from: f */
        private LinkedList<String> f4233f = new LinkedList<>();

        /* renamed from: i */
        private LinkedList<String> f4236i = new LinkedList<>();

        /* renamed from: j */
        private LinkedList<String> f4237j = new LinkedList<>();

        /* renamed from: l */
        private LinkedList<String> f4239l = new LinkedList<>();

        /* renamed from: m */
        private LinkedList<String> f4240m = new LinkedList<>();

        /* renamed from: o */
        private LinkedList<String> f4242o = new LinkedList<>();

        /* renamed from: r */
        private LinkedList<String> f4245r = new LinkedList<>();

        /* renamed from: t */
        private LinkedList<Boolean> f4247t = new LinkedList<>();

        /* renamed from: x */
        private LinkedList<String> f4251x = new LinkedList<>();

        /* renamed from: z */
        private LinkedList<String> f4253z = new LinkedList<>();

        /* renamed from: A */
        private LinkedList<ArrayList<HashMap<String, String>>> f4146A = new LinkedList<>();

        /* renamed from: B */
        private LinkedList<ArrayList<HashMap<String, String>>> f4147B = new LinkedList<>();

        /* renamed from: E */
        private LinkedList<Location> f4150E = new LinkedList<>();

        /* renamed from: J */
        private LinkedList<Boolean> f4155J = new LinkedList<>();

        /* renamed from: ag */
        private LinkedList<List<ResolveInfo>> f4205ag = new LinkedList<>();

        /* renamed from: ah */
        private LinkedList<ResolveInfo> f4206ah = new LinkedList<>();

        /* renamed from: ai */
        private LinkedList<PackageInfo> f4207ai = new LinkedList<>();

        /* renamed from: aj */
        private LinkedList<PackageInfo> f4208aj = new LinkedList<>();

        /* renamed from: ak */
        private LinkedList<PackageInfo> f4209ak = new LinkedList<>();

        /* renamed from: ax */
        private LinkedList<ApplicationInfo> f4222ax = new LinkedList<>();

        /* renamed from: ay */
        private LinkedList<ApplicationInfo> f4223ay = new LinkedList<>();

        /* renamed from: aM */
        private LinkedList<List> f4185aM = new LinkedList<>();

        /* renamed from: aO */
        private LinkedList<HashMap<String, Object>> f4187aO = new LinkedList<>();

        /* renamed from: aR */
        private LinkedList<String> f4190aR = new LinkedList<>();

        /* renamed from: aT */
        private LinkedList<String> f4192aT = new LinkedList<>();

        /* renamed from: aW */
        private LinkedList<Object> f4195aW = new LinkedList<>();

        /* renamed from: aX */
        private LinkedList<Object> f4196aX = new LinkedList<>();

        /* renamed from: aY */
        private LinkedList<Object> f4197aY = new LinkedList<>();

        /* renamed from: bc */
        private LinkedList<Long> f4228bc = new LinkedList<>();

        /* renamed from: a */
        public void m4676a(String str, Object obj) throws Throwable {
            m4677a(str, obj, false);
        }

        public String getDeviceId() {
            return null;
        }

        public String getIMEI() {
            return null;
        }

        public String getIMSI() {
            return null;
        }

        public boolean getSdcardState() {
            return false;
        }

        public String getSerialno() {
            return null;
        }

        public String getSimSerialNumber() {
            return null;
        }

        public Activity getTopActivity() {
            return null;
        }

        public String[] queryIMEI() {
            return null;
        }

        public String[] queryIMSI() {
            return null;
        }

        /* renamed from: a */
        public void m4677a(String str, Object obj, boolean z9) throws Throwable {
            if ("gmpfo".equals(str)) {
                LinkedList<Object> linkedList = this.f4195aW;
                if (z9) {
                    obj = null;
                }
                linkedList.add(obj);
                return;
            }
            if ("gmpfofce".equals(str)) {
                LinkedList<Object> linkedList2 = this.f4196aX;
                if (z9) {
                    obj = null;
                }
                linkedList2.add(obj);
                return;
            }
            if ("getMpfos".equals(str)) {
                LinkedList<Object> linkedList3 = this.f4197aY;
                if (z9) {
                    obj = null;
                }
                linkedList3.add(obj);
                return;
            }
            boolean z10 = false;
            z10 = false;
            if ("cird".equals(str)) {
                this.f4172a = z9 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("gsimt".equals(str)) {
                this.f4225b = z9 ? null : (String) obj;
                return;
            }
            if ("gsimtfce".equals(str)) {
                this.f4230c.add(z9 ? null : (String) obj);
                return;
            }
            if ("gbsi".equals(str)) {
                this.f4231d = z9 ? null : (String) obj;
                return;
            }
            if ("gbsifce".equals(str)) {
                this.f4232e.add(z9 ? null : (String) obj);
                return;
            }
            if ("gstmpts".equals(str)) {
                this.f4233f.add(z9 ? null : (String) obj);
                return;
            }
            if ("gscsz".equals(str)) {
                this.f4234g = z9 ? null : (String) obj;
                return;
            }
            if ("gcrie".equals(str)) {
                this.f4235h = z9 ? null : (String) obj;
                return;
            }
            if ("gcriefce".equals(str)) {
                this.f4236i.add(z9 ? null : (String) obj);
                return;
            }
            if ("gcriefcestr".equals(str)) {
                this.f4237j.add(z9 ? null : (String) obj);
                return;
            }
            if ("gcrnm".equals(str)) {
                this.f4238k = z9 ? null : (String) obj;
                return;
            }
            if ("gcrnmfce".equals(str)) {
                this.f4239l.add(z9 ? null : (String) obj);
                return;
            }
            if ("gcrnmfcestr".equals(str)) {
                this.f4240m.add(z9 ? null : (String) obj);
                return;
            }
            if ("gsnmd".equals(str)) {
                this.f4241n = z9 ? null : (String) obj;
                return;
            }
            if ("gsnmdfp".equals(str)) {
                this.f4242o.add(z9 ? null : (String) obj);
                return;
            }
            if ("gneyp".equals(str)) {
                this.f4243p = z9 ? null : (String) obj;
                return;
            }
            if ("gneypnw".equals(str)) {
                this.f4244q = z9 ? null : (String) obj;
                return;
            }
            if ("gneypfce".equals(str)) {
                this.f4245r.add(z9 ? null : (String) obj);
                return;
            }
            if ("cknavbl".equals(str)) {
                this.f4246s = z9 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("cknavblfc".equals(str)) {
                this.f4247t.add(Boolean.valueOf(z9 ? false : ((Boolean) obj).booleanValue()));
                return;
            }
            if ("gnktpfs".equals(str)) {
                this.f4248u = z9 ? null : (String) obj;
                return;
            }
            if ("gdtlnktpfs".equals(str)) {
                this.f4249v = z9 ? null : (String) obj;
                return;
            }
            if ("gdvk".equals(str)) {
                this.f4250w = z9 ? null : (String) obj;
                return;
            }
            if ("gdvkfc".equals(str)) {
                this.f4251x.add(z9 ? null : (String) obj);
                return;
            }
            if ("gpnmmt".equals(str)) {
                this.f4252y = z9 ? null : (String) obj;
                return;
            }
            if ("gpnmfp".equals(str)) {
                this.f4253z.add(z9 ? null : (String) obj);
                return;
            }
            if ("gia".equals(str)) {
                this.f4146A.add(z9 ? null : (ArrayList) obj);
                return;
            }
            if ("giafce".equals(str)) {
                this.f4147B.add(z9 ? null : (ArrayList) obj);
                return;
            }
            if ("gsl".equals(str)) {
                this.f4148C = z9 ? null : (ArrayList) obj;
                return;
            }
            if ("gavti".equals(str)) {
                this.f4149D = z9 ? null : (String) obj;
                return;
            }
            if ("glctn".equals(str)) {
                this.f4150E.add(z9 ? null : (Location) obj);
                return;
            }
            if ("gtecloc".equals(str)) {
                if (z9) {
                    obj = null;
                }
                this.f4151F = obj;
                return;
            }
            if ("gnbclin".equals(str)) {
                this.f4152G = z9 ? null : (ArrayList) obj;
                return;
            }
            if ("gdvtp".equals(str)) {
                this.f4153H = z9 ? null : (String) obj;
                return;
            }
            if ("wmcwi".equals(str)) {
                this.f4154I = z9 ? null : (HashMap) obj;
                return;
            }
            if ("ipgist".equals(str)) {
                this.f4155J.add(Boolean.valueOf(z9 ? false : ((Boolean) obj).booleanValue()));
                return;
            }
            if ("gcuin".equals(str)) {
                this.f4156K = z9 ? null : (HashMap) obj;
                return;
            }
            if ("gabis".equals(str)) {
                this.f4157L = z9 ? null : (String) obj;
                return;
            }
            if ("gtydvin".equals(str)) {
                this.f4158M = z9 ? null : (ArrayList) obj;
                return;
            }
            if ("gqmkn".equals(str)) {
                this.f4159N = z9 ? null : (String) obj;
                return;
            }
            if ("gszin".equals(str)) {
                this.f4160O = z9 ? null : (HashMap) obj;
                return;
            }
            if ("gmrin".equals(str)) {
                this.f4161P = z9 ? null : (HashMap) obj;
                return;
            }
            if ("gmivsn".equals(str)) {
                this.f4162Q = z9 ? null : (String) obj;
                return;
            }
            if ("gmivsnfly".equals(str)) {
                this.f4163R = z9 ? null : (String) obj;
                return;
            }
            if ("cx".equals(str)) {
                this.f4164S = z9 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("ckpd".equals(str)) {
                this.f4165T = z9 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("ubenbl".equals(str)) {
                this.f4166U = z9 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("dvenbl".equals(str)) {
                this.f4167V = z9 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("ckua".equals(str)) {
                this.f4168W = z9 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("vnmt".equals(str)) {
                this.f4169X = z9 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("degb".equals(str)) {
                this.f4170Y = z9 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("iwpxy".equals(str)) {
                this.f4171Z = z9 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("gflv".equals(str)) {
                this.f4199aa = z9 ? null : (String) obj;
                return;
            }
            if ("gbsbd".equals(str)) {
                this.f4200ab = z9 ? null : (String) obj;
                return;
            }
            if ("gbfspy".equals(str)) {
                this.f4201ac = z9 ? null : (String) obj;
                return;
            }
            if ("gbplfo".equals(str)) {
                this.f4202ad = z9 ? null : (String) obj;
                return;
            }
            if ("gdntp".equals(str)) {
                this.f4203ae = z9 ? 0 : ((Integer) obj).intValue();
                return;
            }
            if ("gdntpstr".equals(str)) {
                this.f4204af = z9 ? 0 : ((Integer) obj).intValue();
                return;
            }
            if ("qritsvc".equals(str)) {
                this.f4205ag.add(z9 ? null : (List) obj);
                return;
            }
            if ("rsaciy".equals(str)) {
                this.f4206ah.add(z9 ? null : (ResolveInfo) obj);
                return;
            }
            if ("gpgif".equals(str)) {
                this.f4207ai.add(z9 ? null : (PackageInfo) obj);
                return;
            }
            if ("gpgiffcin".equals(str)) {
                this.f4208aj.add(z9 ? null : (PackageInfo) obj);
                return;
            }
            if ("gpgifstrg".equals(str)) {
                this.f4209ak.add(z9 ? null : (PackageInfo) obj);
                return;
            }
            if ("giads".equals(str)) {
                this.f4210al = z9 ? null : (String) obj;
                return;
            }
            if ("giadsstr".equals(str)) {
                this.f4211am = z9 ? null : (String) obj;
                return;
            }
            if ("gdvda".equals(str)) {
                this.f4212an = z9 ? null : (String) obj;
                return;
            }
            if ("gdvdtnas".equals(str)) {
                this.f4213ao = z9 ? null : (String) obj;
                return;
            }
            if ("galtut".equals(str)) {
                this.f4214ap = z9 ? 0L : ((Long) obj).longValue();
                return;
            }
            if ("gdvme".equals(str)) {
                this.f4215aq = z9 ? null : (String) obj;
                return;
            }
            if ("gcrup".equals(str)) {
                this.f4216ar = z9 ? null : (String) obj;
                return;
            }
            if ("gcifm".equals(str)) {
                this.f4217as = z9 ? null : (String) obj;
                return;
            }
            if ("godm".equals(str)) {
                this.f4218at = z9 ? null : (String) obj;
                return;
            }
            if ("godhm".equals(str)) {
                this.f4219au = z9 ? null : (String) obj;
                return;
            }
            if ("galdm".equals(str)) {
                this.f4220av = z9 ? null : (HashMap) obj;
                return;
            }
            if ("gtaif".equals(str)) {
                this.f4221aw = z9 ? null : (ApplicationInfo) obj;
                return;
            }
            if ("gtaifprm".equals(str)) {
                this.f4222ax.add(z9 ? null : (ApplicationInfo) obj);
                return;
            }
            if ("gtaifprmfce".equals(str)) {
                this.f4223ay.add(z9 ? null : (ApplicationInfo) obj);
                return;
            }
            if ("gtdrd".equals(str)) {
                this.f4224az = z9 ? null : (String) obj;
                return;
            }
            if ("gtbdt".equals(str)) {
                this.f4175aC = z9 ? 0L : ((Long) obj).longValue();
                return;
            }
            if ("gtscnin".equals(str)) {
                this.f4176aD = z9 ? 0.0d : ((Double) obj).doubleValue();
                return;
            }
            if ("gtscnppi".equals(str)) {
                this.f4177aE = z9 ? 0 : ((Integer) obj).intValue();
                return;
            }
            if ("ishmos".equals(str)) {
                this.f4178aF = z9 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("gthmosv".equals(str)) {
                this.f4179aG = z9 ? null : (String) obj;
                return;
            }
            if ("gthmosdtlv".equals(str)) {
                this.f4180aH = z9 ? null : (String) obj;
                return;
            }
            if ("gthmpmst".equals(str)) {
                this.f4181aI = z9 ? -1 : ((Integer) obj).intValue();
                return;
            }
            if ("gthmepmst".equals(str)) {
                this.f4182aJ = z9 ? -1 : ((Integer) obj).intValue();
                return;
            }
            if ("gtinnerlangmt".equals(str)) {
                this.f4183aK = z9 ? null : (String) obj;
                return;
            }
            if ("gtgramgendt".equals(str)) {
                this.f4184aL = z9 ? 0 : ((Integer) obj).intValue();
                return;
            }
            if ("gtelcmefce".equals(str)) {
                this.f4185aM.add(z9 ? null : (List) obj);
                return;
            }
            if ("gtmwfo".equals(str)) {
                this.f4186aN = z9 ? null : (HashMap) obj;
                return;
            }
            if ("wmcwifce".equals(str)) {
                this.f4187aO.add(z9 ? null : (HashMap) obj);
                return;
            }
            if ("gtaifok".equals(str)) {
                this.f4188aP = z9 ? null : (ArrayList) obj;
                return;
            }
            if ("gtmcdi".equals(str)) {
                this.f4189aQ = z9 ? null : (String) obj;
                return;
            }
            if ("gtmcdifce".equals(str)) {
                this.f4190aR.add(z9 ? null : (String) obj);
                return;
            }
            if ("gtmbcdi".equals(str)) {
                this.f4191aS = z9 ? null : (String) obj;
                return;
            }
            if ("gtmbcdifce".equals(str)) {
                this.f4192aT.add(z9 ? null : (String) obj);
                return;
            }
            if ("miwpy".equals(str)) {
                this.f4193aU = z9 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("gtmnbclfo".equals(str)) {
                this.f4194aV = z9 ? null : (ArrayList) obj;
                return;
            }
            if ("ctedebbing".equals(str)) {
                if (!z9 && ((Boolean) obj).booleanValue()) {
                    z10 = true;
                }
                this.f4198aZ = z10;
                return;
            }
            if ("gteacifo".equals(str)) {
                this.f4226ba = z9 ? null : (ArrayList) obj;
                return;
            }
            if ("gtdm".equals(str)) {
                this.f4227bb = z9 ? null : (String) obj;
                return;
            }
            if ("gtlstactme".equals(str)) {
                this.f4228bc.add(Long.valueOf(z9 ? -1L : ((Long) obj).longValue()));
                return;
            }
            if ("gtscrpch".equals(str)) {
                this.f4229bd = z9 ? null : (String) obj;
                return;
            }
            throw new Throwable("Unknown name to set: " + str + ", value: " + obj);
        }

        public boolean checkDebbing() {
            return this.f4198aZ;
        }

        public boolean checkNetworkAvailable() {
            return this.f4246s;
        }

        public boolean checkNetworkAvailableForce(int... iArr) {
            return ((Boolean) m4675a(this.f4247t, (Object) null, iArr)).booleanValue();
        }

        public boolean checkPad() {
            return this.f4165T;
        }

        public boolean checkUA() {
            return this.f4168W;
        }

        /* renamed from: cx */
        public boolean m4678cx() {
            return this.f4164S;
        }

        public boolean debugable() {
            return this.f4170Y;
        }

        public boolean devEnable() {
            return this.f4167V;
        }

        public ArrayList<HashMap<String, Object>> getACIfo() {
            return this.f4226ba;
        }

        public ApplicationInfo getAInfo() {
            return this.f4221aw;
        }

        public ApplicationInfo getAInfoForPkg(int... iArr) {
            return (ApplicationInfo) m4675a(this.f4222ax, (Object) null, iArr);
        }

        public ApplicationInfo getAInfoForPkgForce(int... iArr) {
            return (ApplicationInfo) m4675a(this.f4223ay, (Object) null, iArr);
        }

        public HashMap<String, Object> getALLD() {
            return this.f4220av;
        }

        public String getAbis() {
            return this.f4157L;
        }

        public String getAdvertisingID() {
            return this.f4149D;
        }

        public long getAppLastUpdateTime() {
            return this.f4214ap;
        }

        public String getAppName() {
            return this.f4252y;
        }

        public String getAppNameForPkg(int... iArr) {
            return (String) m4675a(this.f4253z, (Object) null, iArr);
        }

        public String getBaseband() {
            return this.f4200ab;
        }

        public long getBdT() {
            return this.f4175aC;
        }

        public String getBoardFromSysProperty() {
            return this.f4201ac;
        }

        public String getBoardPlatform() {
            return this.f4202ad;
        }

        public String getBssid() {
            return this.f4231d;
        }

        public String getBssidForce(int... iArr) {
            return (String) m4675a(this.f4232e, (Object) null, iArr);
        }

        public String getBtM() {
            return this.f4173aA;
        }

        public String getCInfo() {
            return this.f4217as;
        }

        public Object getCLoc() {
            return this.f4151F;
        }

        public HashMap<String, Object> getCPUInfo() {
            return this.f4156K;
        }

        public String getCarrier() {
            return this.f4235h;
        }

        public String getCarrierForce(int... iArr) {
            return (String) m4675a(this.f4236i, "-1", iArr);
        }

        public String getCarrierName() {
            return this.f4238k;
        }

        public String getCarrierNameForce(int... iArr) {
            return (String) m4675a(this.f4239l, (Object) null, iArr);
        }

        public String getCarrierNameStrict(int... iArr) {
            return (String) m4675a(this.f4240m, (Object) null, iArr);
        }

        public String getCarrierStrict(int... iArr) {
            return (String) m4675a(this.f4237j, "-1", iArr);
        }

        public String getCgroup() {
            return this.f4216ar;
        }

        public HashMap<String, Object> getCurrentWifiInfo() {
            return this.f4154I;
        }

        public String getDM() {
            return this.f4227bb;
        }

        public int getDataNtType() {
            return this.f4203ae;
        }

        public int getDataNtTypeStrict() {
            return this.f4204af;
        }

        public String getDetailNetworkTypeForStatic() {
            return this.f4249v;
        }

        public String getDeviceData() {
            return this.f4212an;
        }

        public String getDeviceDataNotAES() {
            return this.f4213ao;
        }

        public String getDeviceKey() {
            return this.f4250w;
        }

        public String getDeviceKeyFromCache(int... iArr) {
            return (String) m4675a(this.f4251x, (Object) null, iArr);
        }

        public String getDeviceName() {
            return this.f4215aq;
        }

        public String getDeviceType() {
            return this.f4153H;
        }

        public String getDrID() {
            return this.f4224az;
        }

        public String getFlavor() {
            return this.f4199aa;
        }

        public int getGrammaticalGender() {
            return this.f4184aL;
        }

        public int getHmEPMState() {
            return this.f4182aJ;
        }

        public String getHmOsDetailedVer() {
            return this.f4180aH;
        }

        public String getHmOsVer() {
            return this.f4179aG;
        }

        public int getHmPMState() {
            return this.f4181aI;
        }

        public ArrayList<HashMap<String, String>> getIA(int... iArr) {
            return (ArrayList) m4675a(this.f4146A, new ArrayList(), iArr);
        }

        public ArrayList<HashMap<String, String>> getIAForce(int... iArr) {
            return (ArrayList) m4675a(this.f4147B, new ArrayList(), iArr);
        }

        public String getIPAddress() {
            return this.f4210al;
        }

        public String getIPAddressStrict() {
            return this.f4211am;
        }

        public String getInnerAppLanguage() {
            return this.f4183aK;
        }

        public long getLATime(int... iArr) {
            return ((Long) m4675a((LinkedList<long>) this.f4228bc, -1L, iArr)).longValue();
        }

        public Location getLocation(int... iArr) {
            return (Location) m4675a(this.f4150E, (Object) null, iArr);
        }

        public String getMIUIVersion() {
            return this.f4162Q;
        }

        public String getMIUIVersionForFly() {
            return this.f4163R;
        }

        public String getMbcdi() {
            return this.f4191aS;
        }

        public String getMbcdiForce(int... iArr) {
            return (String) m4675a(this.f4192aT, (Object) null, iArr);
        }

        public String getMcdi() {
            return this.f4189aQ;
        }

        public String getMcdiForce(int... iArr) {
            return (String) m4675a(this.f4190aR, (Object) null, iArr);
        }

        public HashMap<String, Long> getMemoryInfo() {
            return this.f4161P;
        }

        public ArrayList<HashMap<String, Object>> getMnbclfo() {
            return this.f4194aV;
        }

        public Object getMpfo(int... iArr) {
            return m4675a(this.f4195aW, (Object) null, iArr);
        }

        public Object getMpfof(int... iArr) {
            return m4675a(this.f4196aX, (Object) null, iArr);
        }

        public Object getMpfos(int... iArr) {
            return m4675a(this.f4197aY, (Object) null, iArr);
        }

        public HashMap<String, Object> getMwfo() {
            return this.f4186aN;
        }

        public HashMap<String, Object> getMwfoForce(int... iArr) {
            return (HashMap) m4675a(this.f4187aO, (Object) null, iArr);
        }

        public ArrayList<HashMap<String, Object>> getMwlfo() {
            return this.f4188aP;
        }

        public ArrayList<HashMap<String, Object>> getNeighboringCellInfo() {
            return this.f4152G;
        }

        public String getNetworkType() {
            return this.f4243p;
        }

        public String getNetworkTypeForStatic() {
            return this.f4248u;
        }

        public String getNetworkTypeForce(int... iArr) {
            return (String) m4675a(this.f4245r, C2871n.m3606a("004cEbiRcd"), iArr);
        }

        public String getNetworkTypeNew() {
            return this.f4244q;
        }

        public String getOD() {
            return this.f4218at;
        }

        public String getODH() {
            return this.f4219au;
        }

        public PackageInfo getPInfo(int... iArr) {
            return (PackageInfo) m4675a(this.f4207ai, (Object) null, iArr);
        }

        public PackageInfo getPInfoForce(int... iArr) {
            return (PackageInfo) m4675a(this.f4208aj, (Object) null, iArr);
        }

        public PackageInfo getPInfoStrategy(int... iArr) {
            return (PackageInfo) m4675a(this.f4209ak, (Object) null, iArr);
        }

        public List getPosCommForce(int... iArr) {
            return (List) m4675a(this.f4185aM, (Object) null, iArr);
        }

        public String getQemuKernel() {
            return this.f4159N;
        }

        public ArrayList<HashMap<String, String>> getSA() {
            return this.f4148C;
        }

        public String getSSID() {
            return this.f4225b;
        }

        public String getSSIDForce(int... iArr) {
            return (String) m4675a(this.f4230c, (Object) null, iArr);
        }

        public double getScreenInch() {
            return this.f4176aD;
        }

        public int getScreenPpi() {
            return this.f4177aE;
        }

        public String getScreenSize() {
            return this.f4234g;
        }

        public String getSecurePch() {
            return this.f4229bd;
        }

        public String getSignMD5() {
            return this.f4241n;
        }

        public String getSignMD5ForPkg(int... iArr) {
            return (String) m4675a(this.f4242o, (Object) null, iArr);
        }

        public HashMap<String, HashMap<String, Long>> getSizeInfo() {
            return this.f4160O;
        }

        public String getSystemProperties(int... iArr) {
            return (String) m4675a(this.f4233f, (Object) null, iArr);
        }

        public ArrayList<ArrayList<String>> getTTYDriversInfo() {
            return this.f4158M;
        }

        public String getUpM() {
            return this.f4174aB;
        }

        public boolean isHmOs() {
            return this.f4178aF;
        }

        public boolean isMwpy() {
            return this.f4193aU;
        }

        public boolean isPackageInstalled(int... iArr) {
            return ((Boolean) m4675a(this.f4155J, Boolean.FALSE, iArr)).booleanValue();
        }

        public boolean isRooted() {
            return this.f4172a;
        }

        public boolean isWifiProxy() {
            return this.f4171Z;
        }

        public List<ResolveInfo> queryIntentServices(int... iArr) {
            return (List) m4675a(this.f4205ag, (Object) null, iArr);
        }

        public ResolveInfo resolveActivity(int... iArr) {
            return (ResolveInfo) m4675a(this.f4206ah, (Object) null, iArr);
        }

        public boolean usbEnable() {
            return this.f4166U;
        }

        public boolean vpn() {
            return this.f4169X;
        }

        /* renamed from: a */
        private static <T> T m4675a(LinkedList<T> linkedList, T t9, int... iArr) {
            if (linkedList != null) {
                try {
                    if (iArr.length == 0) {
                        return linkedList.get(0);
                    }
                    if (iArr[0] < linkedList.size()) {
                        return linkedList.get(iArr[0]);
                    }
                    FlyLog.getInstance().m4644w("WARNING: " + iArr[0] + " out of bound, size: " + linkedList.size());
                    return t9;
                } catch (Throwable th) {
                    FlyLog.getInstance().m4629d(th);
                }
            }
            return t9;
        }
    }

    /* renamed from: cn.fly.tools.utils.DH$RequestBuilder */
    public static class RequestBuilder {

        /* renamed from: a */
        private final Context f4254a;

        /* renamed from: b */
        private final LinkedList<a> f4255b;

        /* renamed from: cn.fly.tools.utils.DH$RequestBuilder$a */
        public static class a {

            /* renamed from: a */
            public final String f4263a;

            /* renamed from: b */
            public final Object[] f4264b;

            private a(String str, Object... objArr) {
                this.f4263a = str;
                this.f4264b = objArr;
            }
        }

        private RequestBuilder(Context context) {
            this.f4255b = new LinkedList<>();
            this.f4254a = context;
        }

        public RequestBuilder checkDebbing() {
            this.f4255b.add(new a("ctedebbing", new Object[0]));
            return this;
        }

        public RequestBuilder checkNetworkAvailable() {
            this.f4255b.add(new a("cknavbl", new Object[0]));
            return this;
        }

        public RequestBuilder checkNetworkAvailableForce(boolean z9) {
            this.f4255b.add(new a("cknavblfc", new Object[]{Boolean.valueOf(z9)}));
            return this;
        }

        public RequestBuilder checkPad() {
            this.f4255b.add(new a("ckpd", new Object[0]));
            return this;
        }

        public RequestBuilder checkUA() {
            this.f4255b.add(new a("ckua", new Object[0]));
            return this;
        }

        /* renamed from: cx */
        public RequestBuilder m4684cx() {
            this.f4255b.add(new a("cx", new Object[0]));
            return this;
        }

        public RequestBuilder debugable() {
            this.f4255b.add(new a("degb", new Object[0]));
            return this;
        }

        public RequestBuilder devEnable() {
            this.f4255b.add(new a("dvenbl", new Object[0]));
            return this;
        }

        public RequestBuilder getACIfo() {
            this.f4255b.add(new a("gteacifo", new Object[0]));
            return this;
        }

        public RequestBuilder getAInfo() {
            this.f4255b.add(new a("gtaif", new Object[0]));
            return this;
        }

        public RequestBuilder getAInfoForPkg(String str, int i9) {
            this.f4255b.add(new a("gtaifprm", new Object[]{str, Integer.valueOf(i9)}));
            return this;
        }

        public RequestBuilder getAInfoForPkgForce(boolean z9, String str, int i9) {
            this.f4255b.add(new a("gtaifprmfce", new Object[]{Boolean.valueOf(z9), str, Integer.valueOf(i9)}));
            return this;
        }

        public RequestBuilder getALLD() {
            this.f4255b.add(new a("galdm", new Object[0]));
            return this;
        }

        public RequestBuilder getAbis() {
            this.f4255b.add(new a("gabis", new Object[0]));
            return this;
        }

        public RequestBuilder getAdvertisingID() {
            this.f4255b.add(new a("gavti", new Object[0]));
            return this;
        }

        public RequestBuilder getAppLastUpdateTime() {
            this.f4255b.add(new a("galtut", new Object[0]));
            return this;
        }

        public RequestBuilder getAppName() {
            this.f4255b.add(new a("gpnmmt", new Object[0]));
            return this;
        }

        public RequestBuilder getAppNameForPkg(String str) {
            this.f4255b.add(new a("gpnmfp", new Object[]{str}));
            return this;
        }

        public RequestBuilder getBaseband() {
            this.f4255b.add(new a("gbsbd", new Object[0]));
            return this;
        }

        public RequestBuilder getBdT() {
            this.f4255b.add(new a("gtbdt", new Object[0]));
            return this;
        }

        public RequestBuilder getBoardFromSysProperty() {
            this.f4255b.add(new a("gbfspy", new Object[0]));
            return this;
        }

        public RequestBuilder getBoardPlatform() {
            this.f4255b.add(new a("gbplfo", new Object[0]));
            return this;
        }

        public RequestBuilder getBssid() {
            this.f4255b.add(new a("gbsi", new Object[0]));
            return this;
        }

        public RequestBuilder getBssidForce(boolean z9) {
            this.f4255b.add(new a("gbsifce", new Object[]{Boolean.valueOf(z9)}));
            return this;
        }

        public RequestBuilder getCInfo() {
            this.f4255b.add(new a("gcifm", new Object[0]));
            return this;
        }

        public RequestBuilder getCLoc() {
            this.f4255b.add(new a("gtecloc", new Object[0]));
            return this;
        }

        public RequestBuilder getCPUInfo() {
            this.f4255b.add(new a("gcuin", new Object[0]));
            return this;
        }

        public RequestBuilder getCarrier() {
            this.f4255b.add(new a("gcrie", new Object[0]));
            return this;
        }

        public RequestBuilder getCarrierForce(boolean z9) {
            this.f4255b.add(new a("gcriefce", new Object[]{Boolean.valueOf(z9)}));
            return this;
        }

        public RequestBuilder getCarrierName() {
            this.f4255b.add(new a("gcrnm", new Object[0]));
            return this;
        }

        public RequestBuilder getCarrierNameForce(boolean z9) {
            this.f4255b.add(new a("gcrnmfce", new Object[]{Boolean.valueOf(z9)}));
            return this;
        }

        public RequestBuilder getCarrierNameStrict(boolean z9) {
            this.f4255b.add(new a("gcrnmfcestr", new Object[]{Boolean.valueOf(z9)}));
            return this;
        }

        public RequestBuilder getCarrierStrict(boolean z9) {
            this.f4255b.add(new a("gcriefcestr", new Object[]{Boolean.valueOf(z9)}));
            return this;
        }

        public RequestBuilder getCgroup() {
            this.f4255b.add(new a("gcrup", new Object[0]));
            return this;
        }

        public RequestBuilder getCurrentWifiInfo() {
            this.f4255b.add(new a("wmcwi", new Object[0]));
            return this;
        }

        public RequestBuilder getDM(boolean z9) {
            this.f4255b.add(new a("gtdm", new Object[]{Boolean.valueOf(z9)}));
            return this;
        }

        public RequestBuilder getDataNtType() {
            this.f4255b.add(new a("gdntp", new Object[0]));
            return this;
        }

        public RequestBuilder getDataNtTypeStrict() {
            this.f4255b.add(new a("gdntpstr", new Object[0]));
            return this;
        }

        public RequestBuilder getDetailNetworkTypeForStatic() {
            this.f4255b.add(new a("gdtlnktpfs", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceData() {
            this.f4255b.add(new a("gdvda", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceDataNotAES() {
            this.f4255b.add(new a("gdvdtnas", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceKey() {
            this.f4255b.add(new a("gdvk", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceKeyFromCache(boolean z9) {
            this.f4255b.add(new a("gdvkfc", new Object[]{Boolean.valueOf(z9)}));
            return this;
        }

        public RequestBuilder getDeviceName() {
            this.f4255b.add(new a("gdvme", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceType() {
            this.f4255b.add(new a("gdvtp", new Object[0]));
            return this;
        }

        public RequestBuilder getDrID() {
            this.f4255b.add(new a("gtdrd", new Object[0]));
            return this;
        }

        public RequestBuilder getFlavor() {
            this.f4255b.add(new a("gflv", new Object[0]));
            return this;
        }

        public RequestBuilder getGrammaticalGender() {
            this.f4255b.add(new a("gtgramgendt", new Object[0]));
            return this;
        }

        public RequestBuilder getHmEPMState() {
            this.f4255b.add(new a("gthmepmst", new Object[0]));
            return this;
        }

        public RequestBuilder getHmOsDetailedVer() {
            this.f4255b.add(new a("gthmosdtlv", new Object[0]));
            return this;
        }

        public RequestBuilder getHmOsVer() {
            this.f4255b.add(new a("gthmosv", new Object[0]));
            return this;
        }

        public RequestBuilder getHmPMState() {
            this.f4255b.add(new a("gthmpmst", new Object[0]));
            return this;
        }

        public RequestBuilder getIA(boolean z9) {
            this.f4255b.add(new a("gia", new Object[]{Boolean.valueOf(z9)}));
            return this;
        }

        public RequestBuilder getIAForce(boolean z9, boolean z10) {
            this.f4255b.add(new a("giafce", new Object[]{Boolean.valueOf(z9), Boolean.valueOf(z10)}));
            return this;
        }

        public RequestBuilder getIPAddress() {
            this.f4255b.add(new a("giads", new Object[0]));
            return this;
        }

        public RequestBuilder getIPAddressStrict() {
            this.f4255b.add(new a("giadsstr", new Object[0]));
            return this;
        }

        public RequestBuilder getInnerAppLanguage() {
            this.f4255b.add(new a("gtinnerlangmt", new Object[0]));
            return this;
        }

        public RequestBuilder getLATime(String str) {
            this.f4255b.add(new a("gtlstactme", new Object[]{str}));
            return this;
        }

        public RequestBuilder getLocation(int i9, int i10, boolean z9) {
            this.f4255b.add(new a("glctn", new Object[]{Integer.valueOf(i9), Integer.valueOf(i10), Boolean.valueOf(z9)}));
            return this;
        }

        public RequestBuilder getMIUIVersion() {
            this.f4255b.add(new a("gmivsn", new Object[0]));
            return this;
        }

        public RequestBuilder getMIUIVersionForFly() {
            this.f4255b.add(new a("gmivsnfly", new Object[0]));
            return this;
        }

        public RequestBuilder getMbcdi() {
            this.f4255b.add(new a("gtmbcdi", new Object[0]));
            return this;
        }

        public RequestBuilder getMbcdiForce(boolean z9) {
            this.f4255b.add(new a("gtmbcdifce", new Object[]{Boolean.valueOf(z9)}));
            return this;
        }

        public RequestBuilder getMcdi() {
            this.f4255b.add(new a("gtmcdi", new Object[0]));
            return this;
        }

        public RequestBuilder getMcdiForce(boolean z9) {
            this.f4255b.add(new a("gtmcdifce", new Object[]{Boolean.valueOf(z9)}));
            return this;
        }

        public RequestBuilder getMemoryInfo() {
            this.f4255b.add(new a("gmrin", new Object[0]));
            return this;
        }

        public RequestBuilder getMnbclfo() {
            this.f4255b.add(new a("gtmnbclfo", new Object[0]));
            return this;
        }

        public RequestBuilder getMpfo(String str, int i9) {
            this.f4255b.add(new a("gmpfo", new Object[]{str, Integer.valueOf(i9)}));
            return this;
        }

        public RequestBuilder getMpfof(boolean z9, String str, int i9) {
            this.f4255b.add(new a("gmpfofce", new Object[]{Boolean.valueOf(z9), str, Integer.valueOf(i9)}));
            return this;
        }

        public RequestBuilder getMpfos(int i9, String str, int i10) {
            this.f4255b.add(new a("getMpfos", new Object[]{Integer.valueOf(i9), str, Integer.valueOf(i10)}));
            return this;
        }

        public RequestBuilder getMwfo() {
            this.f4255b.add(new a("gtmwfo", new Object[0]));
            return this;
        }

        public RequestBuilder getMwfoForce(boolean z9) {
            this.f4255b.add(new a("wmcwifce", new Object[]{Boolean.valueOf(z9)}));
            return this;
        }

        public RequestBuilder getMwlfo() {
            this.f4255b.add(new a("gtaifok", new Object[0]));
            return this;
        }

        public RequestBuilder getNeighboringCellInfo() {
            this.f4255b.add(new a("gnbclin", new Object[0]));
            return this;
        }

        public RequestBuilder getNetworkType() {
            this.f4255b.add(new a("gneyp", new Object[0]));
            return this;
        }

        public RequestBuilder getNetworkTypeForStatic() {
            this.f4255b.add(new a("gnktpfs", new Object[0]));
            return this;
        }

        public RequestBuilder getNetworkTypeForce(boolean z9) {
            this.f4255b.add(new a("gneypfce", new Object[]{Boolean.valueOf(z9)}));
            return this;
        }

        public RequestBuilder getNetworkTypeNew() {
            this.f4255b.add(new a("gneypnw", new Object[0]));
            return this;
        }

        public RequestBuilder getOD() {
            this.f4255b.add(new a("godm", new Object[0]));
            return this;
        }

        public RequestBuilder getODH() {
            this.f4255b.add(new a("godhm", new Object[0]));
            return this;
        }

        public RequestBuilder getPInfo(String str, int i9) {
            this.f4255b.add(new a("gpgif", new Object[]{str, Integer.valueOf(i9)}));
            return this;
        }

        public RequestBuilder getPInfoForce(boolean z9, String str, int i9) {
            this.f4255b.add(new a("gpgiffcin", new Object[]{Boolean.valueOf(z9), str, Integer.valueOf(i9)}));
            return this;
        }

        public RequestBuilder getPInfoStrategy(int i9, String str, int i10) {
            this.f4255b.add(new a("gpgifstrg", new Object[]{Integer.valueOf(i9), str, Integer.valueOf(i10)}));
            return this;
        }

        public RequestBuilder getPosCommForce(int i9, int i10, boolean z9, boolean z10) {
            this.f4255b.add(new a("gtelcmefce", new Object[]{Integer.valueOf(i9), Integer.valueOf(i10), Boolean.valueOf(z9), Boolean.valueOf(z10)}));
            return this;
        }

        public RequestBuilder getQemuKernel() {
            this.f4255b.add(new a("gqmkn", new Object[0]));
            return this;
        }

        public RequestBuilder getSA() {
            this.f4255b.add(new a("gsl", new Object[0]));
            return this;
        }

        public RequestBuilder getSSID() {
            this.f4255b.add(new a("gsimt", new Object[0]));
            return this;
        }

        public RequestBuilder getSSIDForce(boolean z9) {
            this.f4255b.add(new a("gsimtfce", new Object[]{Boolean.valueOf(z9)}));
            return this;
        }

        public RequestBuilder getScreenInch() {
            this.f4255b.add(new a("gtscnin", new Object[0]));
            return this;
        }

        public RequestBuilder getScreenPpi() {
            this.f4255b.add(new a("gtscnppi", new Object[0]));
            return this;
        }

        public RequestBuilder getScreenSize() {
            this.f4255b.add(new a("gscsz", new Object[0]));
            return this;
        }

        public RequestBuilder getSecurePch() {
            this.f4255b.add(new a("gtscrpch", new Object[0]));
            return this;
        }

        public RequestBuilder getSignMD5() {
            this.f4255b.add(new a("gsnmd", new Object[0]));
            return this;
        }

        public RequestBuilder getSignMD5ForPkg(String str) {
            this.f4255b.add(new a("gsnmdfp", new Object[]{str}));
            return this;
        }

        public RequestBuilder getSizeInfo() {
            this.f4255b.add(new a("gszin", new Object[0]));
            return this;
        }

        public RequestBuilder getSystemProperties(String str) {
            this.f4255b.add(new a("gstmpts", new Object[]{str}));
            return this;
        }

        public RequestBuilder getTTYDriversInfo() {
            this.f4255b.add(new a("gtydvin", new Object[0]));
            return this;
        }

        public RequestBuilder isHmOs() {
            this.f4255b.add(new a("ishmos", new Object[0]));
            return this;
        }

        public RequestBuilder isMwpy() {
            this.f4255b.add(new a("miwpy", new Object[0]));
            return this;
        }

        public RequestBuilder isPackageInstalled(String str) {
            this.f4255b.add(new a("ipgist", new Object[]{str}));
            return this;
        }

        public RequestBuilder isRooted() {
            this.f4255b.add(new a("cird", new Object[0]));
            return this;
        }

        public RequestBuilder isWifiProxy() {
            this.f4255b.add(new a("iwpxy", new Object[0]));
            return this;
        }

        public RequestBuilder queryIntentServices(Intent intent, int i9) {
            this.f4255b.add(new a("qritsvc", new Object[]{intent, Integer.valueOf(i9)}));
            return this;
        }

        public RequestBuilder resolveActivity(Intent intent, int i9) {
            this.f4255b.add(new a("rsaciy", new Object[]{intent, Integer.valueOf(i9)}));
            return this;
        }

        public RequestBuilder usbEnable() {
            this.f4255b.add(new a("ubenbl", new Object[0]));
            return this;
        }

        public RequestBuilder vpn() {
            this.f4255b.add(new a("vnmt", new Object[0]));
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m4682a(DHResponder dHResponder) {
            if (dHResponder != null) {
                try {
                    dHResponder.onResponse(new DHResponse());
                } catch (Throwable th) {
                    FlyLog.getInstance().m4630d(th, "Error from caller", new Object[0]);
                }
            }
        }

        public void request(DHResponder dHResponder) {
            final DHResponder dHResponder2;
            final boolean z9;
            try {
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                final Boolean bool = C2948a.f4085b.get();
                final Boolean bool2 = C2948a.f4086c.get();
                dHResponder2 = dHResponder;
                try {
                    Runnable runnable = new Runnable() { // from class: cn.fly.tools.utils.DH.RequestBuilder.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            try {
                                C2948a.f4084a.set(Boolean.TRUE);
                                C2948a.f4085b.set(bool);
                                C2948a.f4086c.set(bool2);
                                final DHResponse dHResponseM4679a = RequestBuilder.this.m4679a();
                                DHResponder dHResponder3 = dHResponder2;
                                if (dHResponder3 != null) {
                                    if (z9) {
                                        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.tools.utils.DH.RequestBuilder.1.1
                                            @Override // android.os.Handler.Callback
                                            public boolean handleMessage(Message message) {
                                                try {
                                                    dHResponder2.onResponse(dHResponseM4679a);
                                                } catch (Throwable th) {
                                                    FlyLog.getInstance().m4630d(th, "Error from caller", new Object[0]);
                                                }
                                                return false;
                                            }
                                        });
                                    } else {
                                        try {
                                            dHResponder3.onResponse(dHResponseM4679a);
                                        } catch (Throwable th) {
                                            FlyLog.getInstance().m4630d(th, "Error from caller", new Object[0]);
                                        }
                                    }
                                }
                                ThreadLocal<Boolean> threadLocal = C2948a.f4084a;
                                Boolean bool3 = Boolean.FALSE;
                                threadLocal.set(bool3);
                                C2948a.f4085b.set(bool3);
                                C2948a.f4086c.set(bool3);
                            } catch (Throwable th2) {
                                FlyLog.getInstance().m4629d(th2);
                                RequestBuilder.this.m4682a(dHResponder2);
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    };
                    if (z9) {
                        C2804ac.f3084e.execute(runnable);
                    } else {
                        runnable.run();
                    }
                } catch (Throwable th) {
                    th = th;
                    FlyLog.getInstance().m4629d(th);
                    if (dHResponder2 != null) {
                        m4682a(dHResponder2);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                dHResponder2 = dHResponder;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public DHResponse m4679a() {
            DHResponse dHResponse = new DHResponse();
            for (int i9 = 0; i9 < this.f4255b.size(); i9++) {
                a aVar = this.f4255b.get(i9);
                try {
                    String str = aVar.f4263a;
                    dHResponse.m4676a(str, m4681a(str, aVar.f4264b));
                } catch (Throwable th) {
                    try {
                        FlyLog.getInstance().m4629d(th);
                        dHResponse.m4677a(aVar.f4263a, (Object) null, true);
                    } catch (Throwable th2) {
                        FlyLog.getInstance().m4629d(th2);
                    }
                }
            }
            return dHResponse;
        }

        /* renamed from: a */
        private Object m4681a(String str, Object[] objArr) throws Throwable {
            if ("gmpfo".equals(str)) {
                if (objArr != null && objArr.length == 2) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4263b(false, 0, (String) objArr[0], ((Integer) objArr[1]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gmpfofce".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4263b(((Boolean) objArr[0]).booleanValue(), 0, (String) objArr[1], ((Integer) objArr[2]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("getMpfos".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4263b(false, ((Integer) objArr[0]).intValue(), (String) objArr[1], ((Integer) objArr[2]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("cird".equals(str)) {
                return Boolean.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4226a());
            }
            if ("gsimt".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4222a(false);
            }
            if ("gsimtfce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4222a(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gbsi".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4264b(false);
            }
            if ("gbsifce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4264b(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gstmpts".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4221a((String) objArr[0]);
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gscsz".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4200J();
            }
            if ("gcrie".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4268c(false);
            }
            if ("gcriefce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4268c(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gcriefcestr".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4271d(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gcrnm".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4273e(false);
            }
            if ("gcrnmfce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4273e(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gcrnmfcestr".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4277f(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gsnmd".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4216Z();
            }
            if ("gsnmdfp".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4267c((String) objArr[0]);
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gneyp".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4281h(false);
            }
            if ("gneypnw".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4283i(false);
            }
            if ("gneypfce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4281h(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("cknavbl".equals(str)) {
                return Boolean.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4286j(false));
            }
            if ("cknavblfc".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return Boolean.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4286j(((Boolean) objArr[0]).booleanValue()));
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gnktpfs".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4201K();
            }
            if ("gdtlnktpfs".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4202L();
            }
            if ("gdvk".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4214X();
            }
            if ("gdvkfc".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4288k(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gpnmmt".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4237ab();
            }
            if ("gpnmfp".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4270d((String) objArr[0]);
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gia".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4223a(((Boolean) objArr[0]).booleanValue(), false);
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("giafce".equals(str)) {
                if (objArr != null && objArr.length == 2) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4223a(((Boolean) objArr[0]).booleanValue(), ((Boolean) objArr[1]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gsl".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4213W();
            }
            if ("gscpt".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4215Y();
            }
            if ("gavti".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4285j();
            }
            if ("glctn".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4220a(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Boolean) objArr[2]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gtecloc".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4298t();
            }
            if ("gnbclin".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4299u();
            }
            if ("gdvtp".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4297s();
            }
            if ("wmcwi".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4300v();
            }
            if ("ipgist".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return Boolean.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4266b((String) objArr[0]));
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gcuin".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4193C();
            }
            if ("gabis".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4194D();
            }
            if ("gtydvin".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4195E();
            }
            if ("gqmkn".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4196F();
            }
            if ("gszin".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4197G();
            }
            if ("gmrin".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4198H();
            }
            if ("gmivsn".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4287k();
            }
            if ("gmivsnfly".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4289l();
            }
            if ("cx".equals(str)) {
                return Boolean.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4265b());
            }
            if ("ckpd".equals(str)) {
                return Boolean.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4269c());
            }
            if ("ubenbl".equals(str)) {
                return Boolean.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4282h());
            }
            if ("dvenbl".equals(str)) {
                return Boolean.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4280g());
            }
            if ("ckua".equals(str)) {
                return Boolean.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4278f());
            }
            if ("vnmt".equals(str)) {
                return Boolean.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4274e());
            }
            if ("degb".equals(str)) {
                return Boolean.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4272d());
            }
            if ("iwpxy".equals(str)) {
                return Boolean.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4284i());
            }
            if ("gflv".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4206P();
            }
            if ("gbsbd".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4207Q();
            }
            if ("gbfspy".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4208R();
            }
            if ("gbplfo".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4209S();
            }
            if ("gdntp".equals(str)) {
                return Integer.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4203M());
            }
            if ("gdntpstr".equals(str)) {
                return Integer.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4204N());
            }
            if ("qritsvc".equals(str)) {
                if (objArr != null && objArr.length == 2) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4225a((Intent) objArr[0], ((Integer) objArr[1]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("rsaciy".equals(str)) {
                if (objArr != null && objArr.length == 2) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4262b((Intent) objArr[0], ((Integer) objArr[1]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gpgif".equals(str)) {
                if (objArr != null && objArr.length == 2) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4219a(false, 0, (String) objArr[0], ((Integer) objArr[1]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gpgiffcin".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4219a(((Boolean) objArr[0]).booleanValue(), 0, (String) objArr[1], ((Integer) objArr[2]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gpgifstrg".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4219a(false, ((Integer) objArr[0]).intValue(), (String) objArr[1], ((Integer) objArr[2]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("giads".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4210T();
            }
            if ("giadsstr".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4211U();
            }
            if ("gdvda".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4244ai();
            }
            if ("gdvdtnas".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4245aj();
            }
            if ("galtut".equals(str)) {
                return Long.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4246ak());
            }
            if ("gdvme".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4247al();
            }
            if ("gcrup".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4248am();
            }
            if ("gcifm".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4249an();
            }
            if ("godm".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4250ao();
            }
            if ("godhm".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4251ap();
            }
            if ("galdm".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4252aq();
            }
            if ("gtaif".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4253ar();
            }
            if ("gtaifprm".equals(str)) {
                if (objArr != null && objArr.length == 2) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4217a((String) objArr[0], ((Integer) objArr[1]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gtaifprmfce".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4218a(((Boolean) objArr[0]).booleanValue(), (String) objArr[1], ((Integer) objArr[2]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gtdrd".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4255at();
            }
            if ("gtbdt".equals(str)) {
                return Long.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4256au());
            }
            if ("gtscnin".equals(str)) {
                return Double.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4257av());
            }
            if ("gtscnppi".equals(str)) {
                return Integer.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4258aw());
            }
            if ("ishmos".equals(str)) {
                return Boolean.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4259ax());
            }
            if ("gthmosv".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4260ay();
            }
            if ("gthmosdtlv".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4261az();
            }
            if ("gthmpmst".equals(str)) {
                return Integer.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4227aA());
            }
            if ("gthmepmst".equals(str)) {
                return Integer.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4228aB());
            }
            if ("gtinnerlangmt".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4229aC();
            }
            if ("gtgramgendt".equals(str)) {
                return Integer.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4230aD());
            }
            if ("gtelcmefce".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4224a(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Boolean) objArr[2]).booleanValue(), ((Boolean) objArr[3]).booleanValue());
            }
            if ("gtmwfo".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4279g(false);
            }
            if ("wmcwifce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4279g(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gtaifok".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4254as();
            }
            if ("gtmcdi".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4222a(false);
            }
            if ("gtmcdifce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4222a(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gtmbcdi".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4264b(false);
            }
            if ("gtmbcdifce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4264b(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("miwpy".equals(str)) {
                return Boolean.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4284i());
            }
            if ("gtmnbclfo".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4299u();
            }
            if ("ctedebbing".equals(str)) {
                return Boolean.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4231aE());
            }
            if ("gteacifo".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4232aF();
            }
            if ("gtdm".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C2933c.m4413a(this.f4254a).m4418d().mo4290l(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gtlstactme".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return Long.valueOf(C2933c.m4413a(this.f4254a).m4418d().mo4276f((String) objArr[0]));
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gtscrpch".equals(str)) {
                return C2933c.m4413a(this.f4254a).m4418d().mo4235aI();
            }
            return null;
        }

        public RequestBuilder getBtM() {
            return this;
        }

        public RequestBuilder getDeviceId() {
            return this;
        }

        public RequestBuilder getIMEI() {
            return this;
        }

        public RequestBuilder getIMSI() {
            return this;
        }

        public RequestBuilder getSdcardState() {
            return this;
        }

        public RequestBuilder getSerialno() {
            return this;
        }

        public RequestBuilder getSimSerialNumber() {
            return this;
        }

        public RequestBuilder getTopActivity() {
            return this;
        }

        public RequestBuilder getUpM() {
            return this;
        }

        public RequestBuilder queryIMEI() {
            return this;
        }

        public RequestBuilder queryIMSI() {
            return this;
        }
    }

    /* renamed from: cn.fly.tools.utils.DH$SyncMtd */
    public static final class SyncMtd {
        public static int getPlatformCode() {
            return 1;
        }

        public static <T> T invokeInstanceMethod(Object obj, String str, Object... objArr) {
            return (T) ReflectHelper.invokeInstanceMethodNoThrow(obj, str, null, objArr);
        }

        public static boolean isGooglePlayServicesAvailable() {
            return false;
        }

        public static <T> T invokeInstanceMethod(Object obj, String str, Object[] objArr, Class<?>[] clsArr) {
            try {
                return (T) ReflectHelper.invokeInstanceMethod(obj, str, objArr, clsArr);
            } catch (Throwable th) {
                if (!(th instanceof InvocationTargetException)) {
                    if (!(th instanceof PackageManager.NameNotFoundException)) {
                        FlyLog.getInstance().m4629d(th);
                        return null;
                    }
                    FlyLog.getInstance().m4628d("Exception: " + th.getClass().getName() + ": " + th.getMessage(), new Object[0]);
                    return null;
                }
                String name = th.getClass().getName();
                String message = th.getMessage();
                Throwable cause = th.getCause();
                if (cause != null) {
                    name = cause.getClass().getName();
                    message = cause.getMessage();
                }
                FlyLog.getInstance().m4628d("Exception: " + name + ": " + message, new Object[0]);
                return null;
            }
        }

        public static String Base64AES(String str, String str2) {
            return Data.Base64AES(str, str2);
        }

        public static boolean checkPermission(String str) {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4275e(str);
        }

        public static Object currentActivityThread() {
            return C2875r.m3636b();
        }

        public static String getAppLanguage() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4199I();
        }

        public static int getAppVersion() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4238ac();
        }

        public static String getAppVersionName() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4239ad();
        }

        public static Context getApplication() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4243ah();
        }

        public static String getBrand() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4295q();
        }

        public static String getBrandForFly() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4296r();
        }

        public static String getCurrentProcessName() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4241af();
        }

        public static String getManufacturer() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4293o();
        }

        public static String getManufacturerForFly() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4294p();
        }

        public static String getModel() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4291m();
        }

        public static String getModelForFly() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4292n();
        }

        public static String getOSCountry() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4192B();
        }

        public static String getOSLanguage() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4191A();
        }

        public static int getOSVersionInt() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4301w();
        }

        public static int getOSVersionIntForFly() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4302x();
        }

        public static String getOSVersionName() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4303y();
        }

        public static String getOSVersionNameForFly() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4304z();
        }

        public static String getPackageName() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4236aa();
        }

        public static String getSandboxPath() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4215Y();
        }

        public static String getSystemProperties(String str) {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4221a(str);
        }

        public static Object getSystemServiceSafe(String str) {
            return C2875r.m3643d(str);
        }

        public static String getTimezone() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4205O();
        }

        public static void hideSoftInput(View view) {
            C2875r.m3629a(view);
        }

        public static boolean isAut() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4234aH();
        }

        public static boolean isInMainProcess() {
            return C2933c.m4413a(FlySDK.getContext()).m4418d().mo4240ae();
        }

        public static void showSoftInput(View view) {
            C2875r.m3639b(view);
        }
    }

    public static RequestBuilder requester(Context context) {
        return new RequestBuilder(context);
    }
}
