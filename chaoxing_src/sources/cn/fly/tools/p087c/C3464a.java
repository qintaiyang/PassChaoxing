package cn.fly.tools.p087c;

import android.content.Intent;
import android.os.Looper;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C3322ae;
import cn.fly.commons.C3327c;
import cn.fly.commons.C3386m;
import cn.fly.commons.CSCenter;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p086b.C3449c;
import cn.fly.tools.p086b.C3450d;
import cn.fly.tools.p086b.InterfaceC3447a;
import com.alibaba.android.arouter.utils.C3734b;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.fly.tools.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3464a {

    /* renamed from: a */
    public static ThreadLocal<Boolean> f5791a = new ThreadLocal<>();

    /* renamed from: b */
    public static ThreadLocal<Boolean> f5792b = new ThreadLocal<>();

    /* renamed from: c */
    public static ThreadLocal<Boolean> f5793c = new ThreadLocal<>();

    /* renamed from: e */
    private static volatile String f5795e = null;

    /* renamed from: d */
    private static final List<String> f5794d = Arrays.asList("bgmdl", "bgmdlfly", "gmnft", "gmnftfly", "gbrd", "gbrdfly", "govsit", "govsitfly", "govsnm", "govsnmfly", "golgu", "gocnty", "galgu", "gtmne", "gsnmd", "gpgnm", "gpnmmt", "gpvsnm", "gpvsme", "cinmnps", "ckpmsi", "gaplcn", "gpgif", "gpgiffist", "gcrtpcnm", "gscpt", "cird", "cknavbl", "ipgist", "ckua", "ubenbl", "dvenbl", "vnmt", "iwpxy", "cx", "degb", "gdtlnktpfs", "gpgiffcin", "gpgifstrg", "gtaif", "gtaifprm", "rsaciy", "gsnmdfp", "gcrie", "gcriefce", "gcriefcestr", "gdvk", "gdvkfc", "godhm", "godm", "gmpfis");

    @InterfaceC3465b
    /* renamed from: a */
    public static Object m7913a(String str, ArrayList<Object> arrayList) {
        try {
            return m7914b(str, arrayList);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    /* renamed from: b */
    private static Object m7914b(String str, ArrayList<Object> arrayList) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        InterfaceC3447a interfaceC3447aM7912a = m7912a(str);
        if ("gmpfis".equals(str)) {
            if (arrayList != null && arrayList.size() == 4) {
                return interfaceC3447aM7912a.mo7554b(((Boolean) arrayList.get(0)).booleanValue(), ((Integer) arrayList.get(1)).intValue(), (String) arrayList.get(2), ((Integer) arrayList.get(3)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("cird".equals(str)) {
            return Boolean.valueOf(interfaceC3447aM7912a.mo7517a());
        }
        if ("cx".equals(str)) {
            return Boolean.valueOf(interfaceC3447aM7912a.mo7556b());
        }
        if ("ckpd".equals(str)) {
            return Boolean.valueOf(interfaceC3447aM7912a.mo7560c());
        }
        if ("degb".equals(str)) {
            return Boolean.valueOf(interfaceC3447aM7912a.mo7563d());
        }
        if ("vnmt".equals(str)) {
            return Boolean.valueOf(interfaceC3447aM7912a.mo7565e());
        }
        if ("ckua".equals(str)) {
            return Boolean.valueOf(interfaceC3447aM7912a.mo7569f());
        }
        if ("dvenbl".equals(str)) {
            return Boolean.valueOf(interfaceC3447aM7912a.mo7571g());
        }
        if ("ubenbl".equals(str)) {
            return Boolean.valueOf(interfaceC3447aM7912a.mo7573h());
        }
        if ("iwpxy".equals(str)) {
            return Boolean.valueOf(interfaceC3447aM7912a.mo7575i());
        }
        if ("gavti".equals(str)) {
            return interfaceC3447aM7912a.mo7576j();
        }
        if ("gsimt".equals(str)) {
            return interfaceC3447aM7912a.mo7513a(false);
        }
        if ("gsimtfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC3447aM7912a.mo7513a(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gbsi".equals(str)) {
            return interfaceC3447aM7912a.mo7555b(false);
        }
        if ("gbsifce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC3447aM7912a.mo7555b(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcrie".equals(str)) {
            return interfaceC3447aM7912a.mo7559c(false);
        }
        if ("gcriefce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC3447aM7912a.mo7559c(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcriefcestr".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC3447aM7912a.mo7562d(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcrnmfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC3447aM7912a.mo7564e(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcrnmfcestr".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC3447aM7912a.mo7568f(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcrnm".equals(str)) {
            return interfaceC3447aM7912a.mo7564e(false);
        }
        if ("gmivsn".equals(str)) {
            return interfaceC3447aM7912a.mo7578k();
        }
        if ("gmivsnfly".equals(str)) {
            return interfaceC3447aM7912a.mo7580l();
        }
        if ("bgmdl".equals(str)) {
            return interfaceC3447aM7912a.mo7582m();
        }
        if ("bgmdlfly".equals(str)) {
            return interfaceC3447aM7912a.mo7583n();
        }
        if ("gmnft".equals(str)) {
            return interfaceC3447aM7912a.mo7584o();
        }
        if ("gmnftfly".equals(str)) {
            return interfaceC3447aM7912a.mo7585p();
        }
        if ("gbrd".equals(str)) {
            return interfaceC3447aM7912a.mo7586q();
        }
        if ("gbrdfly".equals(str)) {
            return interfaceC3447aM7912a.mo7587r();
        }
        if ("gdvtp".equals(str)) {
            return interfaceC3447aM7912a.mo7588s();
        }
        if ("gtecloc".equals(str)) {
            return interfaceC3447aM7912a.mo7589t();
        }
        if ("gnbclin".equals(str)) {
            return interfaceC3447aM7912a.mo7590u();
        }
        if ("wmcwi".equals(str)) {
            return interfaceC3447aM7912a.mo7570g(false);
        }
        if ("wmcwifce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC3447aM7912a.mo7570g(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("govsit".equals(str)) {
            return Integer.valueOf(interfaceC3447aM7912a.mo7592w());
        }
        if ("govsitfly".equals(str)) {
            return Integer.valueOf(interfaceC3447aM7912a.mo7593x());
        }
        if ("govsnm".equals(str)) {
            return interfaceC3447aM7912a.mo7594y();
        }
        if ("govsnmfly".equals(str)) {
            return interfaceC3447aM7912a.mo7595z();
        }
        if ("golgu".equals(str)) {
            return interfaceC3447aM7912a.mo7482A();
        }
        if ("gocnty".equals(str)) {
            return interfaceC3447aM7912a.mo7483B();
        }
        if ("gcuin".equals(str)) {
            return interfaceC3447aM7912a.mo7484C();
        }
        if ("gabis".equals(str)) {
            return interfaceC3447aM7912a.mo7485D();
        }
        if ("gtydvin".equals(str)) {
            return interfaceC3447aM7912a.mo7486E();
        }
        if ("gqmkn".equals(str)) {
            return interfaceC3447aM7912a.mo7487F();
        }
        if ("gszin".equals(str)) {
            return interfaceC3447aM7912a.mo7488G();
        }
        if ("gmrin".equals(str)) {
            return interfaceC3447aM7912a.mo7489H();
        }
        if ("galgu".equals(str)) {
            return interfaceC3447aM7912a.mo7490I();
        }
        if ("gscsz".equals(str)) {
            return interfaceC3447aM7912a.mo7491J();
        }
        if ("gneyp".equals(str)) {
            return interfaceC3447aM7912a.mo7572h(false);
        }
        if ("gneypnw".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC3447aM7912a.mo7574i(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gneypfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC3447aM7912a.mo7572h(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gnktpfs".equals(str)) {
            return interfaceC3447aM7912a.mo7492K();
        }
        if ("gdtlnktpfs".equals(str)) {
            return interfaceC3447aM7912a.mo7493L();
        }
        if ("cknavbl".equals(str)) {
            return Boolean.valueOf(interfaceC3447aM7912a.mo7577j(false));
        }
        if ("cknavblfc".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return Boolean.valueOf(interfaceC3447aM7912a.mo7577j(((Boolean) arrayList.get(0)).booleanValue()));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gdntp".equals(str)) {
            return Integer.valueOf(interfaceC3447aM7912a.mo7494M());
        }
        if ("gdntpstr".equals(str)) {
            return Integer.valueOf(interfaceC3447aM7912a.mo7495N());
        }
        if ("gtmne".equals(str)) {
            return interfaceC3447aM7912a.mo7496O();
        }
        if ("gflv".equals(str)) {
            return interfaceC3447aM7912a.mo7497P();
        }
        if ("gbsbd".equals(str)) {
            return interfaceC3447aM7912a.mo7498Q();
        }
        if ("gbfspy".equals(str)) {
            return interfaceC3447aM7912a.mo7499R();
        }
        if ("gbplfo".equals(str)) {
            return interfaceC3447aM7912a.mo7500S();
        }
        if ("giads".equals(str)) {
            return interfaceC3447aM7912a.mo7501T();
        }
        if ("giadsstr".equals(str)) {
            return interfaceC3447aM7912a.mo7502U();
        }
        if ("gia".equals(str)) {
            if (!C3327c.m6545a(C3386m.m6881a("003fii")) || C3322ae.m6432b().m6471i() == 42) {
                return new ArrayList();
            }
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC3447aM7912a.mo7514a(((Boolean) arrayList.get(0)).booleanValue(), false);
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("giafce".equals(str)) {
            if (!C3327c.m6545a(C3386m.m6881a("003fii")) || C3322ae.m6432b().m6471i() == 42) {
                return new ArrayList();
            }
            if (arrayList != null && arrayList.size() == 2) {
                return interfaceC3447aM7912a.mo7514a(((Boolean) arrayList.get(0)).booleanValue(), ((Boolean) arrayList.get(1)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gal".equals(str)) {
            return (!C3327c.m6545a(C3386m.m6881a("003fii")) || C3322ae.m6432b().m6471i() == 42) ? new ArrayList() : interfaceC3447aM7912a.mo7503V();
        }
        if ("gsl".equals(str)) {
            return (!C3327c.m6545a(C3386m.m6881a("003fii")) || C3322ae.m6432b().m6471i() == 42) ? new ArrayList() : interfaceC3447aM7912a.mo7504W();
        }
        if ("glctn".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return interfaceC3447aM7912a.mo7511a(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), ((Boolean) arrayList.get(2)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gstmpts".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC3447aM7912a.mo7512a((String) arrayList.get(0));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gdvk".equals(str)) {
            return interfaceC3447aM7912a.mo7505X();
        }
        if ("gdvkfc".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC3447aM7912a.mo7579k(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("ipgist".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return Boolean.valueOf(interfaceC3447aM7912a.mo7557b((String) arrayList.get(0)));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gscpt".equals(str)) {
            return interfaceC3447aM7912a.mo7506Y();
        }
        if ("gsnmd".equals(str)) {
            return interfaceC3447aM7912a.mo7507Z();
        }
        if ("gsnmdfp".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC3447aM7912a.mo7558c((String) arrayList.get(0));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgnm".equals(str)) {
            return interfaceC3447aM7912a.mo7527aa();
        }
        if ("gpnmmt".equals(str)) {
            return interfaceC3447aM7912a.mo7528ab();
        }
        if ("gpnmfp".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC3447aM7912a.mo7561d((String) arrayList.get(0));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpvsnm".equals(str)) {
            return Integer.valueOf(interfaceC3447aM7912a.mo7529ac());
        }
        if ("gpvsme".equals(str)) {
            return interfaceC3447aM7912a.mo7530ad();
        }
        if ("cinmnps".equals(str)) {
            return Boolean.valueOf(interfaceC3447aM7912a.mo7531ae());
        }
        if ("gcrtpcnm".equals(str)) {
            return interfaceC3447aM7912a.mo7532af();
        }
        if ("ciafgd".equals(str)) {
            return Boolean.valueOf(interfaceC3447aM7912a.mo7533ag());
        }
        if ("ckpmsi".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return Boolean.valueOf(interfaceC3447aM7912a.mo7566e((String) arrayList.get(0)));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gaplcn".equals(str)) {
            return interfaceC3447aM7912a.mo7534ah();
        }
        if ("qritsvc".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return interfaceC3447aM7912a.mo7516a((Intent) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("rsaciy".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return interfaceC3447aM7912a.mo7553b((Intent) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgif".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return interfaceC3447aM7912a.mo7510a(false, 0, (String) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgiffcin".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return interfaceC3447aM7912a.mo7510a(((Boolean) arrayList.get(0)).booleanValue(), 0, (String) arrayList.get(1), ((Integer) arrayList.get(2)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgifstrg".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return interfaceC3447aM7912a.mo7510a(false, ((Integer) arrayList.get(0)).intValue(), (String) arrayList.get(1), ((Integer) arrayList.get(2)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgiffist".equals(str)) {
            if (arrayList != null && arrayList.size() == 4) {
                return interfaceC3447aM7912a.mo7510a(((Boolean) arrayList.get(0)).booleanValue(), ((Integer) arrayList.get(1)).intValue(), (String) arrayList.get(2), ((Integer) arrayList.get(3)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gdvda".equals(str)) {
            return interfaceC3447aM7912a.mo7535ai();
        }
        if ("gdvdtnas".equals(str)) {
            return interfaceC3447aM7912a.mo7536aj();
        }
        if ("galtut".equals(str)) {
            return Long.valueOf(interfaceC3447aM7912a.mo7537ak());
        }
        if ("gcrup".equals(str)) {
            return interfaceC3447aM7912a.mo7539am();
        }
        if ("gcifm".equals(str)) {
            return interfaceC3447aM7912a.mo7540an();
        }
        if ("godm".equals(str)) {
            String strMo7541ao = interfaceC3447aM7912a.mo7541ao();
            if (TextUtils.isEmpty(f5795e)) {
                f5795e = C3322ae.m6432b().m6451b("key_ched_od", (String) null);
            }
            if (TextUtils.isEmpty(strMo7541ao) || CSCenter.getInstance().invocationRecord().m6209a()) {
                if (!TextUtils.isEmpty(f5795e)) {
                    return f5795e;
                }
            } else if (!TextUtils.equals(f5795e, strMo7541ao)) {
                f5795e = strMo7541ao;
                C3322ae.m6432b().m6444a("key_ched_od", strMo7541ao);
                return strMo7541ao;
            }
            return strMo7541ao;
        }
        if ("godhm".equals(str)) {
            return interfaceC3447aM7912a.mo7542ap();
        }
        if ("galdm".equals(str)) {
            return interfaceC3447aM7912a.mo7543aq();
        }
        if ("gtaif".equals(str)) {
            return interfaceC3447aM7912a.mo7544ar();
        }
        if ("gtaifok".equals(str)) {
            return interfaceC3447aM7912a.mo7545as();
        }
        if ("gtaifprm".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return interfaceC3447aM7912a.mo7508a((String) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gtaifprmfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return interfaceC3447aM7912a.mo7509a(((Boolean) arrayList.get(0)).booleanValue(), (String) arrayList.get(1), ((Integer) arrayList.get(2)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gtdrd".equals(str)) {
            return interfaceC3447aM7912a.mo7546at();
        }
        if ("gtbdt".equals(str)) {
            return Long.valueOf(interfaceC3447aM7912a.mo7547au());
        }
        if ("gtscnin".equals(str)) {
            return Double.valueOf(interfaceC3447aM7912a.mo7548av());
        }
        if ("gtscnppi".equals(str)) {
            return Integer.valueOf(interfaceC3447aM7912a.mo7549aw());
        }
        if ("ishmos".equals(str)) {
            return Boolean.valueOf(interfaceC3447aM7912a.mo7550ax());
        }
        if ("gthmosv".equals(str)) {
            return interfaceC3447aM7912a.mo7551ay();
        }
        if ("gthmosdtlv".equals(str)) {
            return interfaceC3447aM7912a.mo7552az();
        }
        if ("gthmpmst".equals(str)) {
            return Integer.valueOf(interfaceC3447aM7912a.mo7518aA());
        }
        if ("gthmepmst".equals(str)) {
            return Integer.valueOf(interfaceC3447aM7912a.mo7519aB());
        }
        if ("gtinnerlangmt".equals(str)) {
            return interfaceC3447aM7912a.mo7520aC();
        }
        if ("gtgramgendt".equals(str)) {
            return Integer.valueOf(interfaceC3447aM7912a.mo7521aD());
        }
        if ("ctedebbing".equals(str)) {
            return Boolean.valueOf(interfaceC3447aM7912a.mo7522aE());
        }
        if ("gtelcmefce".equals(str)) {
            if (arrayList != null && arrayList.size() == 4) {
                return interfaceC3447aM7912a.mo7515a(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), ((Boolean) arrayList.get(2)).booleanValue(), ((Boolean) arrayList.get(3)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gteacifo".equals(str)) {
            return interfaceC3447aM7912a.mo7523aF();
        }
        if ("gtdm".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC3447aM7912a.mo7581l(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gtlstactme".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return Long.valueOf(interfaceC3447aM7912a.mo7567f((String) arrayList.get(0)));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpsavlb".equals(str)) {
            return Boolean.valueOf(interfaceC3447aM7912a.mo7524aG());
        }
        if ("isaut".equals(str)) {
            return Boolean.valueOf(interfaceC3447aM7912a.mo7525aH());
        }
        if ("gtscrpch".equals(str)) {
            return interfaceC3447aM7912a.mo7526aI();
        }
        FlyLog.getInstance().m7919d("Not found: " + str, new Object[0]);
        return null;
    }

    /* renamed from: a */
    private static InterfaceC3447a m7912a(String str) {
        CountDownLatch countDownLatchM7744d;
        CountDownLatch countDownLatchM7744d2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            FlyLog.getInstance().m7935w("WARNING: Call in main: key = " + str);
            m7915b();
        }
        if (!(f5791a.get() == null ? false : f5791a.get().booleanValue())) {
            if (!f5794d.contains(str) && !C3450d.m7730c() && (countDownLatchM7744d2 = C3450d.m7712a(FlySDK.getContext()).m7744d()) != null) {
                try {
                    FlyLog.getInstance().m7919d("dhs_ivkr k: " + str + ", cdl: " + countDownLatchM7744d2, new Object[0]);
                    countDownLatchM7744d2.await(3500L, TimeUnit.MILLISECONDS);
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7920d(th2);
                }
            }
        } else {
            boolean zBooleanValue = f5792b.get() == null ? false : f5792b.get().booleanValue();
            boolean zBooleanValue2 = f5793c.get() == null ? false : f5793c.get().booleanValue();
            if (zBooleanValue) {
                FlyLog.getInstance().m7919d("isGCFThread true", new Object[0]);
            }
            if (!zBooleanValue && !zBooleanValue2 && !C3450d.m7730c() && (countDownLatchM7744d = C3450d.m7712a(FlySDK.getContext()).m7744d()) != null) {
                try {
                    FlyLog.getInstance().m7919d("dhs_ivkr_new k: " + str + ", cdl: " + countDownLatchM7744d, new Object[0]);
                    countDownLatchM7744d.await(3500L, TimeUnit.MILLISECONDS);
                } catch (Throwable th3) {
                    FlyLog.getInstance().m7920d(th3);
                }
            }
        }
        return m7911a();
    }

    /* renamed from: a */
    private static InterfaceC3447a m7911a() {
        if (C3450d.m7730c()) {
            return C3449c.m7704a(FlySDK.getContext()).m7710e();
        }
        return C3449c.m7704a(FlySDK.getContext()).m7708c();
    }

    /* renamed from: b */
    private static void m7915b() {
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            if (stackTrace != null) {
                String str = "";
                for (StackTraceElement stackTraceElement : stackTrace) {
                    if (stackTraceElement != null) {
                        str = str + stackTraceElement.getClassName() + C3734b.f7400h + stackTraceElement.getMethodName() + "(" + stackTraceElement.getFileName() + Constants.COLON_SEPARATOR + stackTraceElement.getLineNumber() + ")\n";
                    }
                }
                FlyLog.getInstance().m7919d(str, new Object[0]);
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }
}
