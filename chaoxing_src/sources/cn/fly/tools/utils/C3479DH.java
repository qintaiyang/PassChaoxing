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
import cn.fly.commons.C3320ac;
import cn.fly.commons.C3387n;
import cn.fly.commons.C3391r;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p086b.C3449c;
import cn.fly.tools.p087c.C3464a;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* renamed from: cn.fly.tools.utils.DH */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3479DH {
    public static final int GPI_STRATEGY_VALIDITY_3_MINUTE = 180000;
    public static final int GPI_STRATEGY_VALIDITY_ALL = 0;

    /* renamed from: cn.fly.tools.utils.DH$DHResponder */
    public interface DHResponder {
        void onResponse(DHResponse dHResponse) throws Throwable;
    }

    /* renamed from: cn.fly.tools.utils.DH$DHResponse */
    public static class DHResponse {

        /* renamed from: C */
        private ArrayList<HashMap<String, String>> f5855C;

        /* renamed from: D */
        private String f5856D;

        /* renamed from: F */
        private Object f5858F;

        /* renamed from: G */
        private ArrayList<HashMap<String, Object>> f5859G;

        /* renamed from: H */
        private String f5860H;

        /* renamed from: I */
        private HashMap<String, Object> f5861I;

        /* renamed from: K */
        private HashMap<String, Object> f5863K;

        /* renamed from: L */
        private String f5864L;

        /* renamed from: M */
        private ArrayList<ArrayList<String>> f5865M;

        /* renamed from: N */
        private String f5866N;

        /* renamed from: O */
        private HashMap<String, HashMap<String, Long>> f5867O;

        /* renamed from: P */
        private HashMap<String, Long> f5868P;

        /* renamed from: Q */
        private String f5869Q;

        /* renamed from: R */
        private String f5870R;

        /* renamed from: S */
        private boolean f5871S;

        /* renamed from: T */
        private boolean f5872T;

        /* renamed from: U */
        private boolean f5873U;

        /* renamed from: V */
        private boolean f5874V;

        /* renamed from: W */
        private boolean f5875W;

        /* renamed from: X */
        private boolean f5876X;

        /* renamed from: Y */
        private boolean f5877Y;

        /* renamed from: Z */
        private boolean f5878Z;

        /* renamed from: a */
        private boolean f5879a;

        /* renamed from: aA */
        private String f5880aA;

        /* renamed from: aB */
        private String f5881aB;

        /* renamed from: aC */
        private long f5882aC;

        /* renamed from: aD */
        private double f5883aD;

        /* renamed from: aE */
        private int f5884aE;

        /* renamed from: aF */
        private boolean f5885aF;

        /* renamed from: aG */
        private String f5886aG;

        /* renamed from: aH */
        private String f5887aH;

        /* renamed from: aI */
        private int f5888aI;

        /* renamed from: aJ */
        private int f5889aJ;

        /* renamed from: aK */
        private String f5890aK;

        /* renamed from: aL */
        private int f5891aL;

        /* renamed from: aN */
        private HashMap<String, Object> f5893aN;

        /* renamed from: aP */
        private ArrayList<HashMap<String, Object>> f5895aP;

        /* renamed from: aQ */
        private String f5896aQ;

        /* renamed from: aS */
        private String f5898aS;

        /* renamed from: aU */
        private boolean f5900aU;

        /* renamed from: aV */
        private ArrayList<HashMap<String, Object>> f5901aV;

        /* renamed from: aZ */
        private boolean f5905aZ;

        /* renamed from: aa */
        private String f5906aa;

        /* renamed from: ab */
        private String f5907ab;

        /* renamed from: ac */
        private String f5908ac;

        /* renamed from: ad */
        private String f5909ad;

        /* renamed from: ae */
        private int f5910ae;

        /* renamed from: af */
        private int f5911af;

        /* renamed from: al */
        private String f5917al;

        /* renamed from: am */
        private String f5918am;

        /* renamed from: an */
        private String f5919an;

        /* renamed from: ao */
        private String f5920ao;

        /* renamed from: ap */
        private long f5921ap;

        /* renamed from: aq */
        private String f5922aq;

        /* renamed from: ar */
        private String f5923ar;

        /* renamed from: as */
        private String f5924as;

        /* renamed from: at */
        private String f5925at;

        /* renamed from: au */
        private String f5926au;

        /* renamed from: av */
        private HashMap<String, Object> f5927av;

        /* renamed from: aw */
        private ApplicationInfo f5928aw;

        /* renamed from: az */
        private String f5931az;

        /* renamed from: b */
        private String f5932b;

        /* renamed from: ba */
        private ArrayList<HashMap<String, Object>> f5933ba;

        /* renamed from: bb */
        private String f5934bb;

        /* renamed from: bd */
        private String f5936bd;

        /* renamed from: d */
        private String f5938d;

        /* renamed from: g */
        private String f5941g;

        /* renamed from: h */
        private String f5942h;

        /* renamed from: k */
        private String f5945k;

        /* renamed from: n */
        private String f5948n;

        /* renamed from: p */
        private String f5950p;

        /* renamed from: q */
        private String f5951q;

        /* renamed from: s */
        private boolean f5953s;

        /* renamed from: u */
        private String f5955u;

        /* renamed from: v */
        private String f5956v;

        /* renamed from: w */
        private String f5957w;

        /* renamed from: y */
        private String f5959y;

        /* renamed from: c */
        private LinkedList<String> f5937c = new LinkedList<>();

        /* renamed from: e */
        private LinkedList<String> f5939e = new LinkedList<>();

        /* renamed from: f */
        private LinkedList<String> f5940f = new LinkedList<>();

        /* renamed from: i */
        private LinkedList<String> f5943i = new LinkedList<>();

        /* renamed from: j */
        private LinkedList<String> f5944j = new LinkedList<>();

        /* renamed from: l */
        private LinkedList<String> f5946l = new LinkedList<>();

        /* renamed from: m */
        private LinkedList<String> f5947m = new LinkedList<>();

        /* renamed from: o */
        private LinkedList<String> f5949o = new LinkedList<>();

        /* renamed from: r */
        private LinkedList<String> f5952r = new LinkedList<>();

        /* renamed from: t */
        private LinkedList<Boolean> f5954t = new LinkedList<>();

        /* renamed from: x */
        private LinkedList<String> f5958x = new LinkedList<>();

        /* renamed from: z */
        private LinkedList<String> f5960z = new LinkedList<>();

        /* renamed from: A */
        private LinkedList<ArrayList<HashMap<String, String>>> f5853A = new LinkedList<>();

        /* renamed from: B */
        private LinkedList<ArrayList<HashMap<String, String>>> f5854B = new LinkedList<>();

        /* renamed from: E */
        private LinkedList<Location> f5857E = new LinkedList<>();

        /* renamed from: J */
        private LinkedList<Boolean> f5862J = new LinkedList<>();

        /* renamed from: ag */
        private LinkedList<List<ResolveInfo>> f5912ag = new LinkedList<>();

        /* renamed from: ah */
        private LinkedList<ResolveInfo> f5913ah = new LinkedList<>();

        /* renamed from: ai */
        private LinkedList<PackageInfo> f5914ai = new LinkedList<>();

        /* renamed from: aj */
        private LinkedList<PackageInfo> f5915aj = new LinkedList<>();

        /* renamed from: ak */
        private LinkedList<PackageInfo> f5916ak = new LinkedList<>();

        /* renamed from: ax */
        private LinkedList<ApplicationInfo> f5929ax = new LinkedList<>();

        /* renamed from: ay */
        private LinkedList<ApplicationInfo> f5930ay = new LinkedList<>();

        /* renamed from: aM */
        private LinkedList<List> f5892aM = new LinkedList<>();

        /* renamed from: aO */
        private LinkedList<HashMap<String, Object>> f5894aO = new LinkedList<>();

        /* renamed from: aR */
        private LinkedList<String> f5897aR = new LinkedList<>();

        /* renamed from: aT */
        private LinkedList<String> f5899aT = new LinkedList<>();

        /* renamed from: aW */
        private LinkedList<Object> f5902aW = new LinkedList<>();

        /* renamed from: aX */
        private LinkedList<Object> f5903aX = new LinkedList<>();

        /* renamed from: aY */
        private LinkedList<Object> f5904aY = new LinkedList<>();

        /* renamed from: bc */
        private LinkedList<Long> f5935bc = new LinkedList<>();

        /* renamed from: a */
        public void m7967a(String str, Object obj) throws Throwable {
            m7968a(str, obj, false);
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
        public void m7968a(String str, Object obj, boolean z11) throws Throwable {
            if ("gmpfo".equals(str)) {
                LinkedList<Object> linkedList = this.f5902aW;
                if (z11) {
                    obj = null;
                }
                linkedList.add(obj);
                return;
            }
            if ("gmpfofce".equals(str)) {
                LinkedList<Object> linkedList2 = this.f5903aX;
                if (z11) {
                    obj = null;
                }
                linkedList2.add(obj);
                return;
            }
            if ("getMpfos".equals(str)) {
                LinkedList<Object> linkedList3 = this.f5904aY;
                if (z11) {
                    obj = null;
                }
                linkedList3.add(obj);
                return;
            }
            boolean z12 = false;
            z12 = false;
            if ("cird".equals(str)) {
                this.f5879a = z11 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("gsimt".equals(str)) {
                this.f5932b = z11 ? null : (String) obj;
                return;
            }
            if ("gsimtfce".equals(str)) {
                this.f5937c.add(z11 ? null : (String) obj);
                return;
            }
            if ("gbsi".equals(str)) {
                this.f5938d = z11 ? null : (String) obj;
                return;
            }
            if ("gbsifce".equals(str)) {
                this.f5939e.add(z11 ? null : (String) obj);
                return;
            }
            if ("gstmpts".equals(str)) {
                this.f5940f.add(z11 ? null : (String) obj);
                return;
            }
            if ("gscsz".equals(str)) {
                this.f5941g = z11 ? null : (String) obj;
                return;
            }
            if ("gcrie".equals(str)) {
                this.f5942h = z11 ? null : (String) obj;
                return;
            }
            if ("gcriefce".equals(str)) {
                this.f5943i.add(z11 ? null : (String) obj);
                return;
            }
            if ("gcriefcestr".equals(str)) {
                this.f5944j.add(z11 ? null : (String) obj);
                return;
            }
            if ("gcrnm".equals(str)) {
                this.f5945k = z11 ? null : (String) obj;
                return;
            }
            if ("gcrnmfce".equals(str)) {
                this.f5946l.add(z11 ? null : (String) obj);
                return;
            }
            if ("gcrnmfcestr".equals(str)) {
                this.f5947m.add(z11 ? null : (String) obj);
                return;
            }
            if ("gsnmd".equals(str)) {
                this.f5948n = z11 ? null : (String) obj;
                return;
            }
            if ("gsnmdfp".equals(str)) {
                this.f5949o.add(z11 ? null : (String) obj);
                return;
            }
            if ("gneyp".equals(str)) {
                this.f5950p = z11 ? null : (String) obj;
                return;
            }
            if ("gneypnw".equals(str)) {
                this.f5951q = z11 ? null : (String) obj;
                return;
            }
            if ("gneypfce".equals(str)) {
                this.f5952r.add(z11 ? null : (String) obj);
                return;
            }
            if ("cknavbl".equals(str)) {
                this.f5953s = z11 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("cknavblfc".equals(str)) {
                this.f5954t.add(Boolean.valueOf(z11 ? false : ((Boolean) obj).booleanValue()));
                return;
            }
            if ("gnktpfs".equals(str)) {
                this.f5955u = z11 ? null : (String) obj;
                return;
            }
            if ("gdtlnktpfs".equals(str)) {
                this.f5956v = z11 ? null : (String) obj;
                return;
            }
            if ("gdvk".equals(str)) {
                this.f5957w = z11 ? null : (String) obj;
                return;
            }
            if ("gdvkfc".equals(str)) {
                this.f5958x.add(z11 ? null : (String) obj);
                return;
            }
            if ("gpnmmt".equals(str)) {
                this.f5959y = z11 ? null : (String) obj;
                return;
            }
            if ("gpnmfp".equals(str)) {
                this.f5960z.add(z11 ? null : (String) obj);
                return;
            }
            if ("gia".equals(str)) {
                this.f5853A.add(z11 ? null : (ArrayList) obj);
                return;
            }
            if ("giafce".equals(str)) {
                this.f5854B.add(z11 ? null : (ArrayList) obj);
                return;
            }
            if ("gsl".equals(str)) {
                this.f5855C = z11 ? null : (ArrayList) obj;
                return;
            }
            if ("gavti".equals(str)) {
                this.f5856D = z11 ? null : (String) obj;
                return;
            }
            if ("glctn".equals(str)) {
                this.f5857E.add(z11 ? null : (Location) obj);
                return;
            }
            if ("gtecloc".equals(str)) {
                if (z11) {
                    obj = null;
                }
                this.f5858F = obj;
                return;
            }
            if ("gnbclin".equals(str)) {
                this.f5859G = z11 ? null : (ArrayList) obj;
                return;
            }
            if ("gdvtp".equals(str)) {
                this.f5860H = z11 ? null : (String) obj;
                return;
            }
            if ("wmcwi".equals(str)) {
                this.f5861I = z11 ? null : (HashMap) obj;
                return;
            }
            if ("ipgist".equals(str)) {
                this.f5862J.add(Boolean.valueOf(z11 ? false : ((Boolean) obj).booleanValue()));
                return;
            }
            if ("gcuin".equals(str)) {
                this.f5863K = z11 ? null : (HashMap) obj;
                return;
            }
            if ("gabis".equals(str)) {
                this.f5864L = z11 ? null : (String) obj;
                return;
            }
            if ("gtydvin".equals(str)) {
                this.f5865M = z11 ? null : (ArrayList) obj;
                return;
            }
            if ("gqmkn".equals(str)) {
                this.f5866N = z11 ? null : (String) obj;
                return;
            }
            if ("gszin".equals(str)) {
                this.f5867O = z11 ? null : (HashMap) obj;
                return;
            }
            if ("gmrin".equals(str)) {
                this.f5868P = z11 ? null : (HashMap) obj;
                return;
            }
            if ("gmivsn".equals(str)) {
                this.f5869Q = z11 ? null : (String) obj;
                return;
            }
            if ("gmivsnfly".equals(str)) {
                this.f5870R = z11 ? null : (String) obj;
                return;
            }
            if ("cx".equals(str)) {
                this.f5871S = z11 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("ckpd".equals(str)) {
                this.f5872T = z11 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("ubenbl".equals(str)) {
                this.f5873U = z11 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("dvenbl".equals(str)) {
                this.f5874V = z11 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("ckua".equals(str)) {
                this.f5875W = z11 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("vnmt".equals(str)) {
                this.f5876X = z11 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("degb".equals(str)) {
                this.f5877Y = z11 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("iwpxy".equals(str)) {
                this.f5878Z = z11 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("gflv".equals(str)) {
                this.f5906aa = z11 ? null : (String) obj;
                return;
            }
            if ("gbsbd".equals(str)) {
                this.f5907ab = z11 ? null : (String) obj;
                return;
            }
            if ("gbfspy".equals(str)) {
                this.f5908ac = z11 ? null : (String) obj;
                return;
            }
            if ("gbplfo".equals(str)) {
                this.f5909ad = z11 ? null : (String) obj;
                return;
            }
            if ("gdntp".equals(str)) {
                this.f5910ae = z11 ? 0 : ((Integer) obj).intValue();
                return;
            }
            if ("gdntpstr".equals(str)) {
                this.f5911af = z11 ? 0 : ((Integer) obj).intValue();
                return;
            }
            if ("qritsvc".equals(str)) {
                this.f5912ag.add(z11 ? null : (List) obj);
                return;
            }
            if ("rsaciy".equals(str)) {
                this.f5913ah.add(z11 ? null : (ResolveInfo) obj);
                return;
            }
            if ("gpgif".equals(str)) {
                this.f5914ai.add(z11 ? null : (PackageInfo) obj);
                return;
            }
            if ("gpgiffcin".equals(str)) {
                this.f5915aj.add(z11 ? null : (PackageInfo) obj);
                return;
            }
            if ("gpgifstrg".equals(str)) {
                this.f5916ak.add(z11 ? null : (PackageInfo) obj);
                return;
            }
            if ("giads".equals(str)) {
                this.f5917al = z11 ? null : (String) obj;
                return;
            }
            if ("giadsstr".equals(str)) {
                this.f5918am = z11 ? null : (String) obj;
                return;
            }
            if ("gdvda".equals(str)) {
                this.f5919an = z11 ? null : (String) obj;
                return;
            }
            if ("gdvdtnas".equals(str)) {
                this.f5920ao = z11 ? null : (String) obj;
                return;
            }
            if ("galtut".equals(str)) {
                this.f5921ap = z11 ? 0L : ((Long) obj).longValue();
                return;
            }
            if ("gdvme".equals(str)) {
                this.f5922aq = z11 ? null : (String) obj;
                return;
            }
            if ("gcrup".equals(str)) {
                this.f5923ar = z11 ? null : (String) obj;
                return;
            }
            if ("gcifm".equals(str)) {
                this.f5924as = z11 ? null : (String) obj;
                return;
            }
            if ("godm".equals(str)) {
                this.f5925at = z11 ? null : (String) obj;
                return;
            }
            if ("godhm".equals(str)) {
                this.f5926au = z11 ? null : (String) obj;
                return;
            }
            if ("galdm".equals(str)) {
                this.f5927av = z11 ? null : (HashMap) obj;
                return;
            }
            if ("gtaif".equals(str)) {
                this.f5928aw = z11 ? null : (ApplicationInfo) obj;
                return;
            }
            if ("gtaifprm".equals(str)) {
                this.f5929ax.add(z11 ? null : (ApplicationInfo) obj);
                return;
            }
            if ("gtaifprmfce".equals(str)) {
                this.f5930ay.add(z11 ? null : (ApplicationInfo) obj);
                return;
            }
            if ("gtdrd".equals(str)) {
                this.f5931az = z11 ? null : (String) obj;
                return;
            }
            if ("gtbdt".equals(str)) {
                this.f5882aC = z11 ? 0L : ((Long) obj).longValue();
                return;
            }
            if ("gtscnin".equals(str)) {
                this.f5883aD = z11 ? 0.0d : ((Double) obj).doubleValue();
                return;
            }
            if ("gtscnppi".equals(str)) {
                this.f5884aE = z11 ? 0 : ((Integer) obj).intValue();
                return;
            }
            if ("ishmos".equals(str)) {
                this.f5885aF = z11 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("gthmosv".equals(str)) {
                this.f5886aG = z11 ? null : (String) obj;
                return;
            }
            if ("gthmosdtlv".equals(str)) {
                this.f5887aH = z11 ? null : (String) obj;
                return;
            }
            if ("gthmpmst".equals(str)) {
                this.f5888aI = z11 ? -1 : ((Integer) obj).intValue();
                return;
            }
            if ("gthmepmst".equals(str)) {
                this.f5889aJ = z11 ? -1 : ((Integer) obj).intValue();
                return;
            }
            if ("gtinnerlangmt".equals(str)) {
                this.f5890aK = z11 ? null : (String) obj;
                return;
            }
            if ("gtgramgendt".equals(str)) {
                this.f5891aL = z11 ? 0 : ((Integer) obj).intValue();
                return;
            }
            if ("gtelcmefce".equals(str)) {
                this.f5892aM.add(z11 ? null : (List) obj);
                return;
            }
            if ("gtmwfo".equals(str)) {
                this.f5893aN = z11 ? null : (HashMap) obj;
                return;
            }
            if ("wmcwifce".equals(str)) {
                this.f5894aO.add(z11 ? null : (HashMap) obj);
                return;
            }
            if ("gtaifok".equals(str)) {
                this.f5895aP = z11 ? null : (ArrayList) obj;
                return;
            }
            if ("gtmcdi".equals(str)) {
                this.f5896aQ = z11 ? null : (String) obj;
                return;
            }
            if ("gtmcdifce".equals(str)) {
                this.f5897aR.add(z11 ? null : (String) obj);
                return;
            }
            if ("gtmbcdi".equals(str)) {
                this.f5898aS = z11 ? null : (String) obj;
                return;
            }
            if ("gtmbcdifce".equals(str)) {
                this.f5899aT.add(z11 ? null : (String) obj);
                return;
            }
            if ("miwpy".equals(str)) {
                this.f5900aU = z11 ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("gtmnbclfo".equals(str)) {
                this.f5901aV = z11 ? null : (ArrayList) obj;
                return;
            }
            if ("ctedebbing".equals(str)) {
                if (!z11 && ((Boolean) obj).booleanValue()) {
                    z12 = true;
                }
                this.f5905aZ = z12;
                return;
            }
            if ("gteacifo".equals(str)) {
                this.f5933ba = z11 ? null : (ArrayList) obj;
                return;
            }
            if ("gtdm".equals(str)) {
                this.f5934bb = z11 ? null : (String) obj;
                return;
            }
            if ("gtlstactme".equals(str)) {
                this.f5935bc.add(Long.valueOf(z11 ? -1L : ((Long) obj).longValue()));
                return;
            }
            if ("gtscrpch".equals(str)) {
                this.f5936bd = z11 ? null : (String) obj;
                return;
            }
            throw new Throwable("Unknown name to set: " + str + ", value: " + obj);
        }

        public boolean checkDebbing() {
            return this.f5905aZ;
        }

        public boolean checkNetworkAvailable() {
            return this.f5953s;
        }

        public boolean checkNetworkAvailableForce(int... iArr) {
            return ((Boolean) m7966a(this.f5954t, (Object) null, iArr)).booleanValue();
        }

        public boolean checkPad() {
            return this.f5872T;
        }

        public boolean checkUA() {
            return this.f5875W;
        }

        /* renamed from: cx */
        public boolean m7969cx() {
            return this.f5871S;
        }

        public boolean debugable() {
            return this.f5877Y;
        }

        public boolean devEnable() {
            return this.f5874V;
        }

        public ArrayList<HashMap<String, Object>> getACIfo() {
            return this.f5933ba;
        }

        public ApplicationInfo getAInfo() {
            return this.f5928aw;
        }

        public ApplicationInfo getAInfoForPkg(int... iArr) {
            return (ApplicationInfo) m7966a(this.f5929ax, (Object) null, iArr);
        }

        public ApplicationInfo getAInfoForPkgForce(int... iArr) {
            return (ApplicationInfo) m7966a(this.f5930ay, (Object) null, iArr);
        }

        public HashMap<String, Object> getALLD() {
            return this.f5927av;
        }

        public String getAbis() {
            return this.f5864L;
        }

        public String getAdvertisingID() {
            return this.f5856D;
        }

        public long getAppLastUpdateTime() {
            return this.f5921ap;
        }

        public String getAppName() {
            return this.f5959y;
        }

        public String getAppNameForPkg(int... iArr) {
            return (String) m7966a(this.f5960z, (Object) null, iArr);
        }

        public String getBaseband() {
            return this.f5907ab;
        }

        public long getBdT() {
            return this.f5882aC;
        }

        public String getBoardFromSysProperty() {
            return this.f5908ac;
        }

        public String getBoardPlatform() {
            return this.f5909ad;
        }

        public String getBssid() {
            return this.f5938d;
        }

        public String getBssidForce(int... iArr) {
            return (String) m7966a(this.f5939e, (Object) null, iArr);
        }

        public String getBtM() {
            return this.f5880aA;
        }

        public String getCInfo() {
            return this.f5924as;
        }

        public Object getCLoc() {
            return this.f5858F;
        }

        public HashMap<String, Object> getCPUInfo() {
            return this.f5863K;
        }

        public String getCarrier() {
            return this.f5942h;
        }

        public String getCarrierForce(int... iArr) {
            return (String) m7966a(this.f5943i, "-1", iArr);
        }

        public String getCarrierName() {
            return this.f5945k;
        }

        public String getCarrierNameForce(int... iArr) {
            return (String) m7966a(this.f5946l, (Object) null, iArr);
        }

        public String getCarrierNameStrict(int... iArr) {
            return (String) m7966a(this.f5947m, (Object) null, iArr);
        }

        public String getCarrierStrict(int... iArr) {
            return (String) m7966a(this.f5944j, "-1", iArr);
        }

        public String getCgroup() {
            return this.f5923ar;
        }

        public HashMap<String, Object> getCurrentWifiInfo() {
            return this.f5861I;
        }

        public String getDM() {
            return this.f5934bb;
        }

        public int getDataNtType() {
            return this.f5910ae;
        }

        public int getDataNtTypeStrict() {
            return this.f5911af;
        }

        public String getDetailNetworkTypeForStatic() {
            return this.f5956v;
        }

        public String getDeviceData() {
            return this.f5919an;
        }

        public String getDeviceDataNotAES() {
            return this.f5920ao;
        }

        public String getDeviceKey() {
            return this.f5957w;
        }

        public String getDeviceKeyFromCache(int... iArr) {
            return (String) m7966a(this.f5958x, (Object) null, iArr);
        }

        public String getDeviceName() {
            return this.f5922aq;
        }

        public String getDeviceType() {
            return this.f5860H;
        }

        public String getDrID() {
            return this.f5931az;
        }

        public String getFlavor() {
            return this.f5906aa;
        }

        public int getGrammaticalGender() {
            return this.f5891aL;
        }

        public int getHmEPMState() {
            return this.f5889aJ;
        }

        public String getHmOsDetailedVer() {
            return this.f5887aH;
        }

        public String getHmOsVer() {
            return this.f5886aG;
        }

        public int getHmPMState() {
            return this.f5888aI;
        }

        public ArrayList<HashMap<String, String>> getIA(int... iArr) {
            return (ArrayList) m7966a(this.f5853A, new ArrayList(), iArr);
        }

        public ArrayList<HashMap<String, String>> getIAForce(int... iArr) {
            return (ArrayList) m7966a(this.f5854B, new ArrayList(), iArr);
        }

        public String getIPAddress() {
            return this.f5917al;
        }

        public String getIPAddressStrict() {
            return this.f5918am;
        }

        public String getInnerAppLanguage() {
            return this.f5890aK;
        }

        public long getLATime(int... iArr) {
            return ((Long) m7966a((LinkedList<long>) this.f5935bc, -1L, iArr)).longValue();
        }

        public Location getLocation(int... iArr) {
            return (Location) m7966a(this.f5857E, (Object) null, iArr);
        }

        public String getMIUIVersion() {
            return this.f5869Q;
        }

        public String getMIUIVersionForFly() {
            return this.f5870R;
        }

        public String getMbcdi() {
            return this.f5898aS;
        }

        public String getMbcdiForce(int... iArr) {
            return (String) m7966a(this.f5899aT, (Object) null, iArr);
        }

        public String getMcdi() {
            return this.f5896aQ;
        }

        public String getMcdiForce(int... iArr) {
            return (String) m7966a(this.f5897aR, (Object) null, iArr);
        }

        public HashMap<String, Long> getMemoryInfo() {
            return this.f5868P;
        }

        public ArrayList<HashMap<String, Object>> getMnbclfo() {
            return this.f5901aV;
        }

        public Object getMpfo(int... iArr) {
            return m7966a(this.f5902aW, (Object) null, iArr);
        }

        public Object getMpfof(int... iArr) {
            return m7966a(this.f5903aX, (Object) null, iArr);
        }

        public Object getMpfos(int... iArr) {
            return m7966a(this.f5904aY, (Object) null, iArr);
        }

        public HashMap<String, Object> getMwfo() {
            return this.f5893aN;
        }

        public HashMap<String, Object> getMwfoForce(int... iArr) {
            return (HashMap) m7966a(this.f5894aO, (Object) null, iArr);
        }

        public ArrayList<HashMap<String, Object>> getMwlfo() {
            return this.f5895aP;
        }

        public ArrayList<HashMap<String, Object>> getNeighboringCellInfo() {
            return this.f5859G;
        }

        public String getNetworkType() {
            return this.f5950p;
        }

        public String getNetworkTypeForStatic() {
            return this.f5955u;
        }

        public String getNetworkTypeForce(int... iArr) {
            return (String) m7966a(this.f5952r, C3387n.m6897a("004cEbiRcd"), iArr);
        }

        public String getNetworkTypeNew() {
            return this.f5951q;
        }

        public String getOD() {
            return this.f5925at;
        }

        public String getODH() {
            return this.f5926au;
        }

        public PackageInfo getPInfo(int... iArr) {
            return (PackageInfo) m7966a(this.f5914ai, (Object) null, iArr);
        }

        public PackageInfo getPInfoForce(int... iArr) {
            return (PackageInfo) m7966a(this.f5915aj, (Object) null, iArr);
        }

        public PackageInfo getPInfoStrategy(int... iArr) {
            return (PackageInfo) m7966a(this.f5916ak, (Object) null, iArr);
        }

        public List getPosCommForce(int... iArr) {
            return (List) m7966a(this.f5892aM, (Object) null, iArr);
        }

        public String getQemuKernel() {
            return this.f5866N;
        }

        public ArrayList<HashMap<String, String>> getSA() {
            return this.f5855C;
        }

        public String getSSID() {
            return this.f5932b;
        }

        public String getSSIDForce(int... iArr) {
            return (String) m7966a(this.f5937c, (Object) null, iArr);
        }

        public double getScreenInch() {
            return this.f5883aD;
        }

        public int getScreenPpi() {
            return this.f5884aE;
        }

        public String getScreenSize() {
            return this.f5941g;
        }

        public String getSecurePch() {
            return this.f5936bd;
        }

        public String getSignMD5() {
            return this.f5948n;
        }

        public String getSignMD5ForPkg(int... iArr) {
            return (String) m7966a(this.f5949o, (Object) null, iArr);
        }

        public HashMap<String, HashMap<String, Long>> getSizeInfo() {
            return this.f5867O;
        }

        public String getSystemProperties(int... iArr) {
            return (String) m7966a(this.f5940f, (Object) null, iArr);
        }

        public ArrayList<ArrayList<String>> getTTYDriversInfo() {
            return this.f5865M;
        }

        public String getUpM() {
            return this.f5881aB;
        }

        public boolean isHmOs() {
            return this.f5885aF;
        }

        public boolean isMwpy() {
            return this.f5900aU;
        }

        public boolean isPackageInstalled(int... iArr) {
            return ((Boolean) m7966a(this.f5862J, Boolean.FALSE, iArr)).booleanValue();
        }

        public boolean isRooted() {
            return this.f5879a;
        }

        public boolean isWifiProxy() {
            return this.f5878Z;
        }

        public List<ResolveInfo> queryIntentServices(int... iArr) {
            return (List) m7966a(this.f5912ag, (Object) null, iArr);
        }

        public ResolveInfo resolveActivity(int... iArr) {
            return (ResolveInfo) m7966a(this.f5913ah, (Object) null, iArr);
        }

        public boolean usbEnable() {
            return this.f5873U;
        }

        public boolean vpn() {
            return this.f5876X;
        }

        /* renamed from: a */
        private static <T> T m7966a(LinkedList<T> linkedList, T t11, int... iArr) {
            if (linkedList != null) {
                try {
                    if (iArr.length == 0) {
                        return linkedList.get(0);
                    }
                    if (iArr[0] < linkedList.size()) {
                        return linkedList.get(iArr[0]);
                    }
                    FlyLog.getInstance().m7935w("WARNING: " + iArr[0] + " out of bound, size: " + linkedList.size());
                    return t11;
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7920d(th2);
                }
            }
            return t11;
        }
    }

    /* renamed from: cn.fly.tools.utils.DH$RequestBuilder */
    public static class RequestBuilder {

        /* renamed from: a */
        private final Context f5961a;

        /* renamed from: b */
        private final LinkedList<a> f5962b;

        /* renamed from: cn.fly.tools.utils.DH$RequestBuilder$a */
        public static class a {

            /* renamed from: a */
            public final String f5970a;

            /* renamed from: b */
            public final Object[] f5971b;

            private a(String str, Object... objArr) {
                this.f5970a = str;
                this.f5971b = objArr;
            }
        }

        private RequestBuilder(Context context) {
            this.f5962b = new LinkedList<>();
            this.f5961a = context;
        }

        public RequestBuilder checkDebbing() {
            this.f5962b.add(new a("ctedebbing", new Object[0]));
            return this;
        }

        public RequestBuilder checkNetworkAvailable() {
            this.f5962b.add(new a("cknavbl", new Object[0]));
            return this;
        }

        public RequestBuilder checkNetworkAvailableForce(boolean z11) {
            this.f5962b.add(new a("cknavblfc", new Object[]{Boolean.valueOf(z11)}));
            return this;
        }

        public RequestBuilder checkPad() {
            this.f5962b.add(new a("ckpd", new Object[0]));
            return this;
        }

        public RequestBuilder checkUA() {
            this.f5962b.add(new a("ckua", new Object[0]));
            return this;
        }

        /* renamed from: cx */
        public RequestBuilder m7975cx() {
            this.f5962b.add(new a("cx", new Object[0]));
            return this;
        }

        public RequestBuilder debugable() {
            this.f5962b.add(new a("degb", new Object[0]));
            return this;
        }

        public RequestBuilder devEnable() {
            this.f5962b.add(new a("dvenbl", new Object[0]));
            return this;
        }

        public RequestBuilder getACIfo() {
            this.f5962b.add(new a("gteacifo", new Object[0]));
            return this;
        }

        public RequestBuilder getAInfo() {
            this.f5962b.add(new a("gtaif", new Object[0]));
            return this;
        }

        public RequestBuilder getAInfoForPkg(String str, int i11) {
            this.f5962b.add(new a("gtaifprm", new Object[]{str, Integer.valueOf(i11)}));
            return this;
        }

        public RequestBuilder getAInfoForPkgForce(boolean z11, String str, int i11) {
            this.f5962b.add(new a("gtaifprmfce", new Object[]{Boolean.valueOf(z11), str, Integer.valueOf(i11)}));
            return this;
        }

        public RequestBuilder getALLD() {
            this.f5962b.add(new a("galdm", new Object[0]));
            return this;
        }

        public RequestBuilder getAbis() {
            this.f5962b.add(new a("gabis", new Object[0]));
            return this;
        }

        public RequestBuilder getAdvertisingID() {
            this.f5962b.add(new a("gavti", new Object[0]));
            return this;
        }

        public RequestBuilder getAppLastUpdateTime() {
            this.f5962b.add(new a("galtut", new Object[0]));
            return this;
        }

        public RequestBuilder getAppName() {
            this.f5962b.add(new a("gpnmmt", new Object[0]));
            return this;
        }

        public RequestBuilder getAppNameForPkg(String str) {
            this.f5962b.add(new a("gpnmfp", new Object[]{str}));
            return this;
        }

        public RequestBuilder getBaseband() {
            this.f5962b.add(new a("gbsbd", new Object[0]));
            return this;
        }

        public RequestBuilder getBdT() {
            this.f5962b.add(new a("gtbdt", new Object[0]));
            return this;
        }

        public RequestBuilder getBoardFromSysProperty() {
            this.f5962b.add(new a("gbfspy", new Object[0]));
            return this;
        }

        public RequestBuilder getBoardPlatform() {
            this.f5962b.add(new a("gbplfo", new Object[0]));
            return this;
        }

        public RequestBuilder getBssid() {
            this.f5962b.add(new a("gbsi", new Object[0]));
            return this;
        }

        public RequestBuilder getBssidForce(boolean z11) {
            this.f5962b.add(new a("gbsifce", new Object[]{Boolean.valueOf(z11)}));
            return this;
        }

        public RequestBuilder getCInfo() {
            this.f5962b.add(new a("gcifm", new Object[0]));
            return this;
        }

        public RequestBuilder getCLoc() {
            this.f5962b.add(new a("gtecloc", new Object[0]));
            return this;
        }

        public RequestBuilder getCPUInfo() {
            this.f5962b.add(new a("gcuin", new Object[0]));
            return this;
        }

        public RequestBuilder getCarrier() {
            this.f5962b.add(new a("gcrie", new Object[0]));
            return this;
        }

        public RequestBuilder getCarrierForce(boolean z11) {
            this.f5962b.add(new a("gcriefce", new Object[]{Boolean.valueOf(z11)}));
            return this;
        }

        public RequestBuilder getCarrierName() {
            this.f5962b.add(new a("gcrnm", new Object[0]));
            return this;
        }

        public RequestBuilder getCarrierNameForce(boolean z11) {
            this.f5962b.add(new a("gcrnmfce", new Object[]{Boolean.valueOf(z11)}));
            return this;
        }

        public RequestBuilder getCarrierNameStrict(boolean z11) {
            this.f5962b.add(new a("gcrnmfcestr", new Object[]{Boolean.valueOf(z11)}));
            return this;
        }

        public RequestBuilder getCarrierStrict(boolean z11) {
            this.f5962b.add(new a("gcriefcestr", new Object[]{Boolean.valueOf(z11)}));
            return this;
        }

        public RequestBuilder getCgroup() {
            this.f5962b.add(new a("gcrup", new Object[0]));
            return this;
        }

        public RequestBuilder getCurrentWifiInfo() {
            this.f5962b.add(new a("wmcwi", new Object[0]));
            return this;
        }

        public RequestBuilder getDM(boolean z11) {
            this.f5962b.add(new a("gtdm", new Object[]{Boolean.valueOf(z11)}));
            return this;
        }

        public RequestBuilder getDataNtType() {
            this.f5962b.add(new a("gdntp", new Object[0]));
            return this;
        }

        public RequestBuilder getDataNtTypeStrict() {
            this.f5962b.add(new a("gdntpstr", new Object[0]));
            return this;
        }

        public RequestBuilder getDetailNetworkTypeForStatic() {
            this.f5962b.add(new a("gdtlnktpfs", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceData() {
            this.f5962b.add(new a("gdvda", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceDataNotAES() {
            this.f5962b.add(new a("gdvdtnas", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceKey() {
            this.f5962b.add(new a("gdvk", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceKeyFromCache(boolean z11) {
            this.f5962b.add(new a("gdvkfc", new Object[]{Boolean.valueOf(z11)}));
            return this;
        }

        public RequestBuilder getDeviceName() {
            this.f5962b.add(new a("gdvme", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceType() {
            this.f5962b.add(new a("gdvtp", new Object[0]));
            return this;
        }

        public RequestBuilder getDrID() {
            this.f5962b.add(new a("gtdrd", new Object[0]));
            return this;
        }

        public RequestBuilder getFlavor() {
            this.f5962b.add(new a("gflv", new Object[0]));
            return this;
        }

        public RequestBuilder getGrammaticalGender() {
            this.f5962b.add(new a("gtgramgendt", new Object[0]));
            return this;
        }

        public RequestBuilder getHmEPMState() {
            this.f5962b.add(new a("gthmepmst", new Object[0]));
            return this;
        }

        public RequestBuilder getHmOsDetailedVer() {
            this.f5962b.add(new a("gthmosdtlv", new Object[0]));
            return this;
        }

        public RequestBuilder getHmOsVer() {
            this.f5962b.add(new a("gthmosv", new Object[0]));
            return this;
        }

        public RequestBuilder getHmPMState() {
            this.f5962b.add(new a("gthmpmst", new Object[0]));
            return this;
        }

        public RequestBuilder getIA(boolean z11) {
            this.f5962b.add(new a("gia", new Object[]{Boolean.valueOf(z11)}));
            return this;
        }

        public RequestBuilder getIAForce(boolean z11, boolean z12) {
            this.f5962b.add(new a("giafce", new Object[]{Boolean.valueOf(z11), Boolean.valueOf(z12)}));
            return this;
        }

        public RequestBuilder getIPAddress() {
            this.f5962b.add(new a("giads", new Object[0]));
            return this;
        }

        public RequestBuilder getIPAddressStrict() {
            this.f5962b.add(new a("giadsstr", new Object[0]));
            return this;
        }

        public RequestBuilder getInnerAppLanguage() {
            this.f5962b.add(new a("gtinnerlangmt", new Object[0]));
            return this;
        }

        public RequestBuilder getLATime(String str) {
            this.f5962b.add(new a("gtlstactme", new Object[]{str}));
            return this;
        }

        public RequestBuilder getLocation(int i11, int i12, boolean z11) {
            this.f5962b.add(new a("glctn", new Object[]{Integer.valueOf(i11), Integer.valueOf(i12), Boolean.valueOf(z11)}));
            return this;
        }

        public RequestBuilder getMIUIVersion() {
            this.f5962b.add(new a("gmivsn", new Object[0]));
            return this;
        }

        public RequestBuilder getMIUIVersionForFly() {
            this.f5962b.add(new a("gmivsnfly", new Object[0]));
            return this;
        }

        public RequestBuilder getMbcdi() {
            this.f5962b.add(new a("gtmbcdi", new Object[0]));
            return this;
        }

        public RequestBuilder getMbcdiForce(boolean z11) {
            this.f5962b.add(new a("gtmbcdifce", new Object[]{Boolean.valueOf(z11)}));
            return this;
        }

        public RequestBuilder getMcdi() {
            this.f5962b.add(new a("gtmcdi", new Object[0]));
            return this;
        }

        public RequestBuilder getMcdiForce(boolean z11) {
            this.f5962b.add(new a("gtmcdifce", new Object[]{Boolean.valueOf(z11)}));
            return this;
        }

        public RequestBuilder getMemoryInfo() {
            this.f5962b.add(new a("gmrin", new Object[0]));
            return this;
        }

        public RequestBuilder getMnbclfo() {
            this.f5962b.add(new a("gtmnbclfo", new Object[0]));
            return this;
        }

        public RequestBuilder getMpfo(String str, int i11) {
            this.f5962b.add(new a("gmpfo", new Object[]{str, Integer.valueOf(i11)}));
            return this;
        }

        public RequestBuilder getMpfof(boolean z11, String str, int i11) {
            this.f5962b.add(new a("gmpfofce", new Object[]{Boolean.valueOf(z11), str, Integer.valueOf(i11)}));
            return this;
        }

        public RequestBuilder getMpfos(int i11, String str, int i12) {
            this.f5962b.add(new a("getMpfos", new Object[]{Integer.valueOf(i11), str, Integer.valueOf(i12)}));
            return this;
        }

        public RequestBuilder getMwfo() {
            this.f5962b.add(new a("gtmwfo", new Object[0]));
            return this;
        }

        public RequestBuilder getMwfoForce(boolean z11) {
            this.f5962b.add(new a("wmcwifce", new Object[]{Boolean.valueOf(z11)}));
            return this;
        }

        public RequestBuilder getMwlfo() {
            this.f5962b.add(new a("gtaifok", new Object[0]));
            return this;
        }

        public RequestBuilder getNeighboringCellInfo() {
            this.f5962b.add(new a("gnbclin", new Object[0]));
            return this;
        }

        public RequestBuilder getNetworkType() {
            this.f5962b.add(new a("gneyp", new Object[0]));
            return this;
        }

        public RequestBuilder getNetworkTypeForStatic() {
            this.f5962b.add(new a("gnktpfs", new Object[0]));
            return this;
        }

        public RequestBuilder getNetworkTypeForce(boolean z11) {
            this.f5962b.add(new a("gneypfce", new Object[]{Boolean.valueOf(z11)}));
            return this;
        }

        public RequestBuilder getNetworkTypeNew() {
            this.f5962b.add(new a("gneypnw", new Object[0]));
            return this;
        }

        public RequestBuilder getOD() {
            this.f5962b.add(new a("godm", new Object[0]));
            return this;
        }

        public RequestBuilder getODH() {
            this.f5962b.add(new a("godhm", new Object[0]));
            return this;
        }

        public RequestBuilder getPInfo(String str, int i11) {
            this.f5962b.add(new a("gpgif", new Object[]{str, Integer.valueOf(i11)}));
            return this;
        }

        public RequestBuilder getPInfoForce(boolean z11, String str, int i11) {
            this.f5962b.add(new a("gpgiffcin", new Object[]{Boolean.valueOf(z11), str, Integer.valueOf(i11)}));
            return this;
        }

        public RequestBuilder getPInfoStrategy(int i11, String str, int i12) {
            this.f5962b.add(new a("gpgifstrg", new Object[]{Integer.valueOf(i11), str, Integer.valueOf(i12)}));
            return this;
        }

        public RequestBuilder getPosCommForce(int i11, int i12, boolean z11, boolean z12) {
            this.f5962b.add(new a("gtelcmefce", new Object[]{Integer.valueOf(i11), Integer.valueOf(i12), Boolean.valueOf(z11), Boolean.valueOf(z12)}));
            return this;
        }

        public RequestBuilder getQemuKernel() {
            this.f5962b.add(new a("gqmkn", new Object[0]));
            return this;
        }

        public RequestBuilder getSA() {
            this.f5962b.add(new a("gsl", new Object[0]));
            return this;
        }

        public RequestBuilder getSSID() {
            this.f5962b.add(new a("gsimt", new Object[0]));
            return this;
        }

        public RequestBuilder getSSIDForce(boolean z11) {
            this.f5962b.add(new a("gsimtfce", new Object[]{Boolean.valueOf(z11)}));
            return this;
        }

        public RequestBuilder getScreenInch() {
            this.f5962b.add(new a("gtscnin", new Object[0]));
            return this;
        }

        public RequestBuilder getScreenPpi() {
            this.f5962b.add(new a("gtscnppi", new Object[0]));
            return this;
        }

        public RequestBuilder getScreenSize() {
            this.f5962b.add(new a("gscsz", new Object[0]));
            return this;
        }

        public RequestBuilder getSecurePch() {
            this.f5962b.add(new a("gtscrpch", new Object[0]));
            return this;
        }

        public RequestBuilder getSignMD5() {
            this.f5962b.add(new a("gsnmd", new Object[0]));
            return this;
        }

        public RequestBuilder getSignMD5ForPkg(String str) {
            this.f5962b.add(new a("gsnmdfp", new Object[]{str}));
            return this;
        }

        public RequestBuilder getSizeInfo() {
            this.f5962b.add(new a("gszin", new Object[0]));
            return this;
        }

        public RequestBuilder getSystemProperties(String str) {
            this.f5962b.add(new a("gstmpts", new Object[]{str}));
            return this;
        }

        public RequestBuilder getTTYDriversInfo() {
            this.f5962b.add(new a("gtydvin", new Object[0]));
            return this;
        }

        public RequestBuilder isHmOs() {
            this.f5962b.add(new a("ishmos", new Object[0]));
            return this;
        }

        public RequestBuilder isMwpy() {
            this.f5962b.add(new a("miwpy", new Object[0]));
            return this;
        }

        public RequestBuilder isPackageInstalled(String str) {
            this.f5962b.add(new a("ipgist", new Object[]{str}));
            return this;
        }

        public RequestBuilder isRooted() {
            this.f5962b.add(new a("cird", new Object[0]));
            return this;
        }

        public RequestBuilder isWifiProxy() {
            this.f5962b.add(new a("iwpxy", new Object[0]));
            return this;
        }

        public RequestBuilder queryIntentServices(Intent intent, int i11) {
            this.f5962b.add(new a("qritsvc", new Object[]{intent, Integer.valueOf(i11)}));
            return this;
        }

        public RequestBuilder resolveActivity(Intent intent, int i11) {
            this.f5962b.add(new a("rsaciy", new Object[]{intent, Integer.valueOf(i11)}));
            return this;
        }

        public RequestBuilder usbEnable() {
            this.f5962b.add(new a("ubenbl", new Object[0]));
            return this;
        }

        public RequestBuilder vpn() {
            this.f5962b.add(new a("vnmt", new Object[0]));
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m7973a(DHResponder dHResponder) {
            if (dHResponder != null) {
                try {
                    dHResponder.onResponse(new DHResponse());
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7921d(th2, "Error from caller", new Object[0]);
                }
            }
        }

        public void request(DHResponder dHResponder) {
            final DHResponder dHResponder2;
            final boolean z11;
            try {
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                final Boolean bool = C3464a.f5792b.get();
                final Boolean bool2 = C3464a.f5793c.get();
                dHResponder2 = dHResponder;
                try {
                    Runnable runnable = new Runnable() { // from class: cn.fly.tools.utils.DH.RequestBuilder.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            try {
                                C3464a.f5791a.set(Boolean.TRUE);
                                C3464a.f5792b.set(bool);
                                C3464a.f5793c.set(bool2);
                                final DHResponse dHResponseM7970a = RequestBuilder.this.m7970a();
                                DHResponder dHResponder3 = dHResponder2;
                                if (dHResponder3 != null) {
                                    if (z11) {
                                        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.tools.utils.DH.RequestBuilder.1.1
                                            @Override // android.os.Handler.Callback
                                            public boolean handleMessage(Message message) {
                                                try {
                                                    dHResponder2.onResponse(dHResponseM7970a);
                                                } catch (Throwable th2) {
                                                    FlyLog.getInstance().m7921d(th2, "Error from caller", new Object[0]);
                                                }
                                                return false;
                                            }
                                        });
                                    } else {
                                        try {
                                            dHResponder3.onResponse(dHResponseM7970a);
                                        } catch (Throwable th2) {
                                            FlyLog.getInstance().m7921d(th2, "Error from caller", new Object[0]);
                                        }
                                    }
                                }
                                ThreadLocal<Boolean> threadLocal = C3464a.f5791a;
                                Boolean bool3 = Boolean.FALSE;
                                threadLocal.set(bool3);
                                C3464a.f5792b.set(bool3);
                                C3464a.f5793c.set(bool3);
                            } catch (Throwable th3) {
                                FlyLog.getInstance().m7920d(th3);
                                RequestBuilder.this.m7973a(dHResponder2);
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    };
                    if (z11) {
                        C3320ac.f4791e.execute(runnable);
                    } else {
                        runnable.run();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    FlyLog.getInstance().m7920d(th);
                    if (dHResponder2 != null) {
                        m7973a(dHResponder2);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                dHResponder2 = dHResponder;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public DHResponse m7970a() {
            DHResponse dHResponse = new DHResponse();
            for (int i11 = 0; i11 < this.f5962b.size(); i11++) {
                a aVar = this.f5962b.get(i11);
                try {
                    String str = aVar.f5970a;
                    dHResponse.m7967a(str, m7972a(str, aVar.f5971b));
                } catch (Throwable th2) {
                    try {
                        FlyLog.getInstance().m7920d(th2);
                        dHResponse.m7968a(aVar.f5970a, (Object) null, true);
                    } catch (Throwable th3) {
                        FlyLog.getInstance().m7920d(th3);
                    }
                }
            }
            return dHResponse;
        }

        /* renamed from: a */
        private Object m7972a(String str, Object[] objArr) throws Throwable {
            if ("gmpfo".equals(str)) {
                if (objArr != null && objArr.length == 2) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7554b(false, 0, (String) objArr[0], ((Integer) objArr[1]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gmpfofce".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7554b(((Boolean) objArr[0]).booleanValue(), 0, (String) objArr[1], ((Integer) objArr[2]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("getMpfos".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7554b(false, ((Integer) objArr[0]).intValue(), (String) objArr[1], ((Integer) objArr[2]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("cird".equals(str)) {
                return Boolean.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7517a());
            }
            if ("gsimt".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7513a(false);
            }
            if ("gsimtfce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7513a(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gbsi".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7555b(false);
            }
            if ("gbsifce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7555b(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gstmpts".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7512a((String) objArr[0]);
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gscsz".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7491J();
            }
            if ("gcrie".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7559c(false);
            }
            if ("gcriefce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7559c(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gcriefcestr".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7562d(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gcrnm".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7564e(false);
            }
            if ("gcrnmfce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7564e(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gcrnmfcestr".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7568f(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gsnmd".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7507Z();
            }
            if ("gsnmdfp".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7558c((String) objArr[0]);
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gneyp".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7572h(false);
            }
            if ("gneypnw".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7574i(false);
            }
            if ("gneypfce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7572h(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("cknavbl".equals(str)) {
                return Boolean.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7577j(false));
            }
            if ("cknavblfc".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return Boolean.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7577j(((Boolean) objArr[0]).booleanValue()));
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gnktpfs".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7492K();
            }
            if ("gdtlnktpfs".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7493L();
            }
            if ("gdvk".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7505X();
            }
            if ("gdvkfc".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7579k(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gpnmmt".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7528ab();
            }
            if ("gpnmfp".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7561d((String) objArr[0]);
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gia".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7514a(((Boolean) objArr[0]).booleanValue(), false);
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("giafce".equals(str)) {
                if (objArr != null && objArr.length == 2) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7514a(((Boolean) objArr[0]).booleanValue(), ((Boolean) objArr[1]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gsl".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7504W();
            }
            if ("gscpt".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7506Y();
            }
            if ("gavti".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7576j();
            }
            if ("glctn".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7511a(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Boolean) objArr[2]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gtecloc".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7589t();
            }
            if ("gnbclin".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7590u();
            }
            if ("gdvtp".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7588s();
            }
            if ("wmcwi".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7591v();
            }
            if ("ipgist".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return Boolean.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7557b((String) objArr[0]));
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gcuin".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7484C();
            }
            if ("gabis".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7485D();
            }
            if ("gtydvin".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7486E();
            }
            if ("gqmkn".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7487F();
            }
            if ("gszin".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7488G();
            }
            if ("gmrin".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7489H();
            }
            if ("gmivsn".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7578k();
            }
            if ("gmivsnfly".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7580l();
            }
            if ("cx".equals(str)) {
                return Boolean.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7556b());
            }
            if ("ckpd".equals(str)) {
                return Boolean.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7560c());
            }
            if ("ubenbl".equals(str)) {
                return Boolean.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7573h());
            }
            if ("dvenbl".equals(str)) {
                return Boolean.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7571g());
            }
            if ("ckua".equals(str)) {
                return Boolean.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7569f());
            }
            if ("vnmt".equals(str)) {
                return Boolean.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7565e());
            }
            if ("degb".equals(str)) {
                return Boolean.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7563d());
            }
            if ("iwpxy".equals(str)) {
                return Boolean.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7575i());
            }
            if ("gflv".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7497P();
            }
            if ("gbsbd".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7498Q();
            }
            if ("gbfspy".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7499R();
            }
            if ("gbplfo".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7500S();
            }
            if ("gdntp".equals(str)) {
                return Integer.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7494M());
            }
            if ("gdntpstr".equals(str)) {
                return Integer.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7495N());
            }
            if ("qritsvc".equals(str)) {
                if (objArr != null && objArr.length == 2) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7516a((Intent) objArr[0], ((Integer) objArr[1]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("rsaciy".equals(str)) {
                if (objArr != null && objArr.length == 2) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7553b((Intent) objArr[0], ((Integer) objArr[1]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gpgif".equals(str)) {
                if (objArr != null && objArr.length == 2) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7510a(false, 0, (String) objArr[0], ((Integer) objArr[1]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gpgiffcin".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7510a(((Boolean) objArr[0]).booleanValue(), 0, (String) objArr[1], ((Integer) objArr[2]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gpgifstrg".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7510a(false, ((Integer) objArr[0]).intValue(), (String) objArr[1], ((Integer) objArr[2]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("giads".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7501T();
            }
            if ("giadsstr".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7502U();
            }
            if ("gdvda".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7535ai();
            }
            if ("gdvdtnas".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7536aj();
            }
            if ("galtut".equals(str)) {
                return Long.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7537ak());
            }
            if ("gdvme".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7538al();
            }
            if ("gcrup".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7539am();
            }
            if ("gcifm".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7540an();
            }
            if ("godm".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7541ao();
            }
            if ("godhm".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7542ap();
            }
            if ("galdm".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7543aq();
            }
            if ("gtaif".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7544ar();
            }
            if ("gtaifprm".equals(str)) {
                if (objArr != null && objArr.length == 2) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7508a((String) objArr[0], ((Integer) objArr[1]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gtaifprmfce".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7509a(((Boolean) objArr[0]).booleanValue(), (String) objArr[1], ((Integer) objArr[2]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gtdrd".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7546at();
            }
            if ("gtbdt".equals(str)) {
                return Long.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7547au());
            }
            if ("gtscnin".equals(str)) {
                return Double.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7548av());
            }
            if ("gtscnppi".equals(str)) {
                return Integer.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7549aw());
            }
            if ("ishmos".equals(str)) {
                return Boolean.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7550ax());
            }
            if ("gthmosv".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7551ay();
            }
            if ("gthmosdtlv".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7552az();
            }
            if ("gthmpmst".equals(str)) {
                return Integer.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7518aA());
            }
            if ("gthmepmst".equals(str)) {
                return Integer.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7519aB());
            }
            if ("gtinnerlangmt".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7520aC();
            }
            if ("gtgramgendt".equals(str)) {
                return Integer.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7521aD());
            }
            if ("gtelcmefce".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7515a(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Boolean) objArr[2]).booleanValue(), ((Boolean) objArr[3]).booleanValue());
            }
            if ("gtmwfo".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7570g(false);
            }
            if ("wmcwifce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7570g(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gtaifok".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7545as();
            }
            if ("gtmcdi".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7513a(false);
            }
            if ("gtmcdifce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7513a(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gtmbcdi".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7555b(false);
            }
            if ("gtmbcdifce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7555b(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("miwpy".equals(str)) {
                return Boolean.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7575i());
            }
            if ("gtmnbclfo".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7590u();
            }
            if ("ctedebbing".equals(str)) {
                return Boolean.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7522aE());
            }
            if ("gteacifo".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7523aF();
            }
            if ("gtdm".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return C3449c.m7704a(this.f5961a).m7709d().mo7581l(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gtlstactme".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return Long.valueOf(C3449c.m7704a(this.f5961a).m7709d().mo7567f((String) objArr[0]));
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gtscrpch".equals(str)) {
                return C3449c.m7704a(this.f5961a).m7709d().mo7526aI();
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
            } catch (Throwable th2) {
                if (!(th2 instanceof InvocationTargetException)) {
                    if (!(th2 instanceof PackageManager.NameNotFoundException)) {
                        FlyLog.getInstance().m7920d(th2);
                        return null;
                    }
                    FlyLog.getInstance().m7919d("Exception: " + th2.getClass().getName() + ": " + th2.getMessage(), new Object[0]);
                    return null;
                }
                String name = th2.getClass().getName();
                String message = th2.getMessage();
                Throwable cause = th2.getCause();
                if (cause != null) {
                    name = cause.getClass().getName();
                    message = cause.getMessage();
                }
                FlyLog.getInstance().m7919d("Exception: " + name + ": " + message, new Object[0]);
                return null;
            }
        }

        public static String Base64AES(String str, String str2) {
            return Data.Base64AES(str, str2);
        }

        public static boolean checkPermission(String str) {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7566e(str);
        }

        public static Object currentActivityThread() {
            return C3391r.m6927b();
        }

        public static String getAppLanguage() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7490I();
        }

        public static int getAppVersion() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7529ac();
        }

        public static String getAppVersionName() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7530ad();
        }

        public static Context getApplication() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7534ah();
        }

        public static String getBrand() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7586q();
        }

        public static String getBrandForFly() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7587r();
        }

        public static String getCurrentProcessName() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7532af();
        }

        public static String getManufacturer() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7584o();
        }

        public static String getManufacturerForFly() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7585p();
        }

        public static String getModel() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7582m();
        }

        public static String getModelForFly() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7583n();
        }

        public static String getOSCountry() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7483B();
        }

        public static String getOSLanguage() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7482A();
        }

        public static int getOSVersionInt() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7592w();
        }

        public static int getOSVersionIntForFly() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7593x();
        }

        public static String getOSVersionName() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7594y();
        }

        public static String getOSVersionNameForFly() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7595z();
        }

        public static String getPackageName() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7527aa();
        }

        public static String getSandboxPath() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7506Y();
        }

        public static String getSystemProperties(String str) {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7512a(str);
        }

        public static Object getSystemServiceSafe(String str) {
            return C3391r.m6934d(str);
        }

        public static String getTimezone() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7496O();
        }

        public static void hideSoftInput(View view) {
            C3391r.m6920a(view);
        }

        public static boolean isAut() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7525aH();
        }

        public static boolean isInMainProcess() {
            return C3449c.m7704a(FlySDK.getContext()).m7709d().mo7531ae();
        }

        public static void showSoftInput(View view) {
            C3391r.m6930b(view);
        }
    }

    public static RequestBuilder requester(Context context) {
        return new RequestBuilder(context);
    }
}
