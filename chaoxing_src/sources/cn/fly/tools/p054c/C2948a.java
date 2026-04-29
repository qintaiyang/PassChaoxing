package cn.fly.tools.p054c;

import android.content.Intent;
import android.os.Looper;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2806ae;
import cn.fly.commons.C2811c;
import cn.fly.commons.C2870m;
import cn.fly.commons.CSCenter;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p053b.C2933c;
import cn.fly.tools.p053b.C2934d;
import cn.fly.tools.p053b.InterfaceC2931a;
import com.alibaba.android.arouter.utils.C3209b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.fly.tools.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2948a {

    /* renamed from: a */
    public static ThreadLocal<Boolean> f4084a = new ThreadLocal<>();

    /* renamed from: b */
    public static ThreadLocal<Boolean> f4085b = new ThreadLocal<>();

    /* renamed from: c */
    public static ThreadLocal<Boolean> f4086c = new ThreadLocal<>();

    /* renamed from: e */
    private static volatile String f4088e = null;

    /* renamed from: d */
    private static final List<String> f4087d = Arrays.asList("bgmdl", "bgmdlfly", "gmnft", "gmnftfly", "gbrd", "gbrdfly", "govsit", "govsitfly", "govsnm", "govsnmfly", "golgu", "gocnty", "galgu", "gtmne", "gsnmd", "gpgnm", "gpnmmt", "gpvsnm", "gpvsme", "cinmnps", "ckpmsi", "gaplcn", "gpgif", "gpgiffist", "gcrtpcnm", "gscpt", "cird", "cknavbl", "ipgist", "ckua", "ubenbl", "dvenbl", "vnmt", "iwpxy", "cx", "degb", "gdtlnktpfs", "gpgiffcin", "gpgifstrg", "gtaif", "gtaifprm", "rsaciy", "gsnmdfp", "gcrie", "gcriefce", "gcriefcestr", "gdvk", "gdvkfc", "godhm", "godm", "gmpfis");

    @InterfaceC2949b
    /* renamed from: a */
    public static Object m4622a(String str, ArrayList<Object> arrayList) {
        try {
            return m4623b(str, arrayList);
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return null;
        }
    }

    /* renamed from: b */
    private static Object m4623b(String str, ArrayList<Object> arrayList) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        InterfaceC2931a interfaceC2931aM4621a = m4621a(str);
        if ("gmpfis".equals(str)) {
            if (arrayList != null && arrayList.size() == 4) {
                return interfaceC2931aM4621a.mo4263b(((Boolean) arrayList.get(0)).booleanValue(), ((Integer) arrayList.get(1)).intValue(), (String) arrayList.get(2), ((Integer) arrayList.get(3)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("cird".equals(str)) {
            return Boolean.valueOf(interfaceC2931aM4621a.mo4226a());
        }
        if ("cx".equals(str)) {
            return Boolean.valueOf(interfaceC2931aM4621a.mo4265b());
        }
        if ("ckpd".equals(str)) {
            return Boolean.valueOf(interfaceC2931aM4621a.mo4269c());
        }
        if ("degb".equals(str)) {
            return Boolean.valueOf(interfaceC2931aM4621a.mo4272d());
        }
        if ("vnmt".equals(str)) {
            return Boolean.valueOf(interfaceC2931aM4621a.mo4274e());
        }
        if ("ckua".equals(str)) {
            return Boolean.valueOf(interfaceC2931aM4621a.mo4278f());
        }
        if ("dvenbl".equals(str)) {
            return Boolean.valueOf(interfaceC2931aM4621a.mo4280g());
        }
        if ("ubenbl".equals(str)) {
            return Boolean.valueOf(interfaceC2931aM4621a.mo4282h());
        }
        if ("iwpxy".equals(str)) {
            return Boolean.valueOf(interfaceC2931aM4621a.mo4284i());
        }
        if ("gavti".equals(str)) {
            return interfaceC2931aM4621a.mo4285j();
        }
        if ("gsimt".equals(str)) {
            return interfaceC2931aM4621a.mo4222a(false);
        }
        if ("gsimtfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC2931aM4621a.mo4222a(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gbsi".equals(str)) {
            return interfaceC2931aM4621a.mo4264b(false);
        }
        if ("gbsifce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC2931aM4621a.mo4264b(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcrie".equals(str)) {
            return interfaceC2931aM4621a.mo4268c(false);
        }
        if ("gcriefce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC2931aM4621a.mo4268c(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcriefcestr".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC2931aM4621a.mo4271d(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcrnmfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC2931aM4621a.mo4273e(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcrnmfcestr".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC2931aM4621a.mo4277f(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcrnm".equals(str)) {
            return interfaceC2931aM4621a.mo4273e(false);
        }
        if ("gmivsn".equals(str)) {
            return interfaceC2931aM4621a.mo4287k();
        }
        if ("gmivsnfly".equals(str)) {
            return interfaceC2931aM4621a.mo4289l();
        }
        if ("bgmdl".equals(str)) {
            return interfaceC2931aM4621a.mo4291m();
        }
        if ("bgmdlfly".equals(str)) {
            return interfaceC2931aM4621a.mo4292n();
        }
        if ("gmnft".equals(str)) {
            return interfaceC2931aM4621a.mo4293o();
        }
        if ("gmnftfly".equals(str)) {
            return interfaceC2931aM4621a.mo4294p();
        }
        if ("gbrd".equals(str)) {
            return interfaceC2931aM4621a.mo4295q();
        }
        if ("gbrdfly".equals(str)) {
            return interfaceC2931aM4621a.mo4296r();
        }
        if ("gdvtp".equals(str)) {
            return interfaceC2931aM4621a.mo4297s();
        }
        if ("gtecloc".equals(str)) {
            return interfaceC2931aM4621a.mo4298t();
        }
        if ("gnbclin".equals(str)) {
            return interfaceC2931aM4621a.mo4299u();
        }
        if ("wmcwi".equals(str)) {
            return interfaceC2931aM4621a.mo4279g(false);
        }
        if ("wmcwifce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC2931aM4621a.mo4279g(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("govsit".equals(str)) {
            return Integer.valueOf(interfaceC2931aM4621a.mo4301w());
        }
        if ("govsitfly".equals(str)) {
            return Integer.valueOf(interfaceC2931aM4621a.mo4302x());
        }
        if ("govsnm".equals(str)) {
            return interfaceC2931aM4621a.mo4303y();
        }
        if ("govsnmfly".equals(str)) {
            return interfaceC2931aM4621a.mo4304z();
        }
        if ("golgu".equals(str)) {
            return interfaceC2931aM4621a.mo4191A();
        }
        if ("gocnty".equals(str)) {
            return interfaceC2931aM4621a.mo4192B();
        }
        if ("gcuin".equals(str)) {
            return interfaceC2931aM4621a.mo4193C();
        }
        if ("gabis".equals(str)) {
            return interfaceC2931aM4621a.mo4194D();
        }
        if ("gtydvin".equals(str)) {
            return interfaceC2931aM4621a.mo4195E();
        }
        if ("gqmkn".equals(str)) {
            return interfaceC2931aM4621a.mo4196F();
        }
        if ("gszin".equals(str)) {
            return interfaceC2931aM4621a.mo4197G();
        }
        if ("gmrin".equals(str)) {
            return interfaceC2931aM4621a.mo4198H();
        }
        if ("galgu".equals(str)) {
            return interfaceC2931aM4621a.mo4199I();
        }
        if ("gscsz".equals(str)) {
            return interfaceC2931aM4621a.mo4200J();
        }
        if ("gneyp".equals(str)) {
            return interfaceC2931aM4621a.mo4281h(false);
        }
        if ("gneypnw".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC2931aM4621a.mo4283i(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gneypfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC2931aM4621a.mo4281h(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gnktpfs".equals(str)) {
            return interfaceC2931aM4621a.mo4201K();
        }
        if ("gdtlnktpfs".equals(str)) {
            return interfaceC2931aM4621a.mo4202L();
        }
        if ("cknavbl".equals(str)) {
            return Boolean.valueOf(interfaceC2931aM4621a.mo4286j(false));
        }
        if ("cknavblfc".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return Boolean.valueOf(interfaceC2931aM4621a.mo4286j(((Boolean) arrayList.get(0)).booleanValue()));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gdntp".equals(str)) {
            return Integer.valueOf(interfaceC2931aM4621a.mo4203M());
        }
        if ("gdntpstr".equals(str)) {
            return Integer.valueOf(interfaceC2931aM4621a.mo4204N());
        }
        if ("gtmne".equals(str)) {
            return interfaceC2931aM4621a.mo4205O();
        }
        if ("gflv".equals(str)) {
            return interfaceC2931aM4621a.mo4206P();
        }
        if ("gbsbd".equals(str)) {
            return interfaceC2931aM4621a.mo4207Q();
        }
        if ("gbfspy".equals(str)) {
            return interfaceC2931aM4621a.mo4208R();
        }
        if ("gbplfo".equals(str)) {
            return interfaceC2931aM4621a.mo4209S();
        }
        if ("giads".equals(str)) {
            return interfaceC2931aM4621a.mo4210T();
        }
        if ("giadsstr".equals(str)) {
            return interfaceC2931aM4621a.mo4211U();
        }
        if ("gia".equals(str)) {
            if (!C2811c.m3254a(C2870m.m3590a("003fii")) || C2806ae.m3141b().m3180i() == 42) {
                return new ArrayList();
            }
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC2931aM4621a.mo4223a(((Boolean) arrayList.get(0)).booleanValue(), false);
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("giafce".equals(str)) {
            if (!C2811c.m3254a(C2870m.m3590a("003fii")) || C2806ae.m3141b().m3180i() == 42) {
                return new ArrayList();
            }
            if (arrayList != null && arrayList.size() == 2) {
                return interfaceC2931aM4621a.mo4223a(((Boolean) arrayList.get(0)).booleanValue(), ((Boolean) arrayList.get(1)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gal".equals(str)) {
            return (!C2811c.m3254a(C2870m.m3590a("003fii")) || C2806ae.m3141b().m3180i() == 42) ? new ArrayList() : interfaceC2931aM4621a.mo4212V();
        }
        if ("gsl".equals(str)) {
            return (!C2811c.m3254a(C2870m.m3590a("003fii")) || C2806ae.m3141b().m3180i() == 42) ? new ArrayList() : interfaceC2931aM4621a.mo4213W();
        }
        if ("glctn".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return interfaceC2931aM4621a.mo4220a(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), ((Boolean) arrayList.get(2)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gstmpts".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC2931aM4621a.mo4221a((String) arrayList.get(0));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gdvk".equals(str)) {
            return interfaceC2931aM4621a.mo4214X();
        }
        if ("gdvkfc".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC2931aM4621a.mo4288k(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("ipgist".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return Boolean.valueOf(interfaceC2931aM4621a.mo4266b((String) arrayList.get(0)));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gscpt".equals(str)) {
            return interfaceC2931aM4621a.mo4215Y();
        }
        if ("gsnmd".equals(str)) {
            return interfaceC2931aM4621a.mo4216Z();
        }
        if ("gsnmdfp".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC2931aM4621a.mo4267c((String) arrayList.get(0));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgnm".equals(str)) {
            return interfaceC2931aM4621a.mo4236aa();
        }
        if ("gpnmmt".equals(str)) {
            return interfaceC2931aM4621a.mo4237ab();
        }
        if ("gpnmfp".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC2931aM4621a.mo4270d((String) arrayList.get(0));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpvsnm".equals(str)) {
            return Integer.valueOf(interfaceC2931aM4621a.mo4238ac());
        }
        if ("gpvsme".equals(str)) {
            return interfaceC2931aM4621a.mo4239ad();
        }
        if ("cinmnps".equals(str)) {
            return Boolean.valueOf(interfaceC2931aM4621a.mo4240ae());
        }
        if ("gcrtpcnm".equals(str)) {
            return interfaceC2931aM4621a.mo4241af();
        }
        if ("ciafgd".equals(str)) {
            return Boolean.valueOf(interfaceC2931aM4621a.mo4242ag());
        }
        if ("ckpmsi".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return Boolean.valueOf(interfaceC2931aM4621a.mo4275e((String) arrayList.get(0)));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gaplcn".equals(str)) {
            return interfaceC2931aM4621a.mo4243ah();
        }
        if ("qritsvc".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return interfaceC2931aM4621a.mo4225a((Intent) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("rsaciy".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return interfaceC2931aM4621a.mo4262b((Intent) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgif".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return interfaceC2931aM4621a.mo4219a(false, 0, (String) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgiffcin".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return interfaceC2931aM4621a.mo4219a(((Boolean) arrayList.get(0)).booleanValue(), 0, (String) arrayList.get(1), ((Integer) arrayList.get(2)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgifstrg".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return interfaceC2931aM4621a.mo4219a(false, ((Integer) arrayList.get(0)).intValue(), (String) arrayList.get(1), ((Integer) arrayList.get(2)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgiffist".equals(str)) {
            if (arrayList != null && arrayList.size() == 4) {
                return interfaceC2931aM4621a.mo4219a(((Boolean) arrayList.get(0)).booleanValue(), ((Integer) arrayList.get(1)).intValue(), (String) arrayList.get(2), ((Integer) arrayList.get(3)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gdvda".equals(str)) {
            return interfaceC2931aM4621a.mo4244ai();
        }
        if ("gdvdtnas".equals(str)) {
            return interfaceC2931aM4621a.mo4245aj();
        }
        if ("galtut".equals(str)) {
            return Long.valueOf(interfaceC2931aM4621a.mo4246ak());
        }
        if ("gcrup".equals(str)) {
            return interfaceC2931aM4621a.mo4248am();
        }
        if ("gcifm".equals(str)) {
            return interfaceC2931aM4621a.mo4249an();
        }
        if ("godm".equals(str)) {
            String strMo4250ao = interfaceC2931aM4621a.mo4250ao();
            if (TextUtils.isEmpty(f4088e)) {
                f4088e = C2806ae.m3141b().m3160b("key_ched_od", (String) null);
            }
            if (TextUtils.isEmpty(strMo4250ao) || CSCenter.getInstance().invocationRecord().m2918a()) {
                if (!TextUtils.isEmpty(f4088e)) {
                    return f4088e;
                }
            } else if (!TextUtils.equals(f4088e, strMo4250ao)) {
                f4088e = strMo4250ao;
                C2806ae.m3141b().m3153a("key_ched_od", strMo4250ao);
                return strMo4250ao;
            }
            return strMo4250ao;
        }
        if ("godhm".equals(str)) {
            return interfaceC2931aM4621a.mo4251ap();
        }
        if ("galdm".equals(str)) {
            return interfaceC2931aM4621a.mo4252aq();
        }
        if ("gtaif".equals(str)) {
            return interfaceC2931aM4621a.mo4253ar();
        }
        if ("gtaifok".equals(str)) {
            return interfaceC2931aM4621a.mo4254as();
        }
        if ("gtaifprm".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return interfaceC2931aM4621a.mo4217a((String) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gtaifprmfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return interfaceC2931aM4621a.mo4218a(((Boolean) arrayList.get(0)).booleanValue(), (String) arrayList.get(1), ((Integer) arrayList.get(2)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gtdrd".equals(str)) {
            return interfaceC2931aM4621a.mo4255at();
        }
        if ("gtbdt".equals(str)) {
            return Long.valueOf(interfaceC2931aM4621a.mo4256au());
        }
        if ("gtscnin".equals(str)) {
            return Double.valueOf(interfaceC2931aM4621a.mo4257av());
        }
        if ("gtscnppi".equals(str)) {
            return Integer.valueOf(interfaceC2931aM4621a.mo4258aw());
        }
        if ("ishmos".equals(str)) {
            return Boolean.valueOf(interfaceC2931aM4621a.mo4259ax());
        }
        if ("gthmosv".equals(str)) {
            return interfaceC2931aM4621a.mo4260ay();
        }
        if ("gthmosdtlv".equals(str)) {
            return interfaceC2931aM4621a.mo4261az();
        }
        if ("gthmpmst".equals(str)) {
            return Integer.valueOf(interfaceC2931aM4621a.mo4227aA());
        }
        if ("gthmepmst".equals(str)) {
            return Integer.valueOf(interfaceC2931aM4621a.mo4228aB());
        }
        if ("gtinnerlangmt".equals(str)) {
            return interfaceC2931aM4621a.mo4229aC();
        }
        if ("gtgramgendt".equals(str)) {
            return Integer.valueOf(interfaceC2931aM4621a.mo4230aD());
        }
        if ("ctedebbing".equals(str)) {
            return Boolean.valueOf(interfaceC2931aM4621a.mo4231aE());
        }
        if ("gtelcmefce".equals(str)) {
            if (arrayList != null && arrayList.size() == 4) {
                return interfaceC2931aM4621a.mo4224a(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), ((Boolean) arrayList.get(2)).booleanValue(), ((Boolean) arrayList.get(3)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gteacifo".equals(str)) {
            return interfaceC2931aM4621a.mo4232aF();
        }
        if ("gtdm".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return interfaceC2931aM4621a.mo4290l(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gtlstactme".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return Long.valueOf(interfaceC2931aM4621a.mo4276f((String) arrayList.get(0)));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpsavlb".equals(str)) {
            return Boolean.valueOf(interfaceC2931aM4621a.mo4233aG());
        }
        if ("isaut".equals(str)) {
            return Boolean.valueOf(interfaceC2931aM4621a.mo4234aH());
        }
        if ("gtscrpch".equals(str)) {
            return interfaceC2931aM4621a.mo4235aI();
        }
        FlyLog.getInstance().m4628d("Not found: " + str, new Object[0]);
        return null;
    }

    /* renamed from: a */
    private static InterfaceC2931a m4621a(String str) {
        CountDownLatch countDownLatchM4453d;
        CountDownLatch countDownLatchM4453d2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            FlyLog.getInstance().m4644w("WARNING: Call in main: key = " + str);
            m4624b();
        }
        if (!(f4084a.get() == null ? false : f4084a.get().booleanValue())) {
            if (!f4087d.contains(str) && !C2934d.m4439c() && (countDownLatchM4453d2 = C2934d.m4421a(FlySDK.getContext()).m4453d()) != null) {
                try {
                    FlyLog.getInstance().m4628d("dhs_ivkr k: " + str + ", cdl: " + countDownLatchM4453d2, new Object[0]);
                    countDownLatchM4453d2.await(3500L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    FlyLog.getInstance().m4629d(th);
                }
            }
        } else {
            boolean zBooleanValue = f4085b.get() == null ? false : f4085b.get().booleanValue();
            boolean zBooleanValue2 = f4086c.get() == null ? false : f4086c.get().booleanValue();
            if (zBooleanValue) {
                FlyLog.getInstance().m4628d("isGCFThread true", new Object[0]);
            }
            if (!zBooleanValue && !zBooleanValue2 && !C2934d.m4439c() && (countDownLatchM4453d = C2934d.m4421a(FlySDK.getContext()).m4453d()) != null) {
                try {
                    FlyLog.getInstance().m4628d("dhs_ivkr_new k: " + str + ", cdl: " + countDownLatchM4453d, new Object[0]);
                    countDownLatchM4453d.await(3500L, TimeUnit.MILLISECONDS);
                } catch (Throwable th2) {
                    FlyLog.getInstance().m4629d(th2);
                }
            }
        }
        return m4620a();
    }

    /* renamed from: a */
    private static InterfaceC2931a m4620a() {
        if (C2934d.m4439c()) {
            return C2933c.m4413a(FlySDK.getContext()).m4419e();
        }
        return C2933c.m4413a(FlySDK.getContext()).m4417c();
    }

    /* renamed from: b */
    private static void m4624b() {
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            if (stackTrace != null) {
                String str = "";
                for (StackTraceElement stackTraceElement : stackTrace) {
                    if (stackTraceElement != null) {
                        str = str + stackTraceElement.getClassName() + C3209b.f5673h + stackTraceElement.getMethodName() + "(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")\n";
                    }
                }
                FlyLog.getInstance().m4628d(str, new Object[0]);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
    }
}
