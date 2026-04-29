package cn.fly.tools.p053b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.location.Location;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p054c.C2948a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* renamed from: cn.fly.tools.b.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2937g implements InterfaceC2931a {

    /* renamed from: a */
    private Context f3976a;

    /* renamed from: a */
    private <T> T m4470a(Class<T> cls, Object obj) {
        Class<T> cls2 = Double.TYPE;
        Class<T> cls3 = Float.TYPE;
        Class<T> cls4 = Long.TYPE;
        Class<T> cls5 = Short.TYPE;
        Class<T> cls6 = Character.TYPE;
        Class<T> cls7 = Byte.TYPE;
        Class<T> cls8 = Integer.TYPE;
        Class<T> cls9 = Boolean.TYPE;
        T tCast = (T) null;
        if (cls != null && obj != null && cls != Void.class) {
            try {
                tCast = cls == cls9 ? (T) Boolean.class.cast(obj) : cls == cls8 ? (T) Integer.class.cast(obj) : cls == cls7 ? (T) Byte.class.cast(obj) : cls == cls6 ? (T) Character.class.cast(obj) : cls == cls5 ? (T) Short.class.cast(obj) : cls == cls4 ? (T) Long.class.cast(obj) : cls == cls3 ? (T) Float.class.cast(obj) : cls == cls2 ? (T) Double.class.cast(obj) : cls.cast(obj);
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
            }
        }
        return tCast == null ? cls == cls9 ? (T) Boolean.FALSE : cls == cls8 ? (T) (-1) : cls == cls7 ? (T) (byte) 0 : cls == cls6 ? (T) (char) 0 : cls == cls5 ? (T) (short) 0 : cls == cls4 ? (T) 0L : cls == cls3 ? (T) Float.valueOf(0.0f) : cls == cls2 ? (T) Double.valueOf(0.0d) : tCast : tCast;
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: b */
    public boolean mo4265b() {
        return ((Boolean) m4470a(Boolean.TYPE, C2948a.m4622a("cx", null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: c */
    public boolean mo4269c() {
        return ((Boolean) m4470a(Boolean.TYPE, C2948a.m4622a("ckpd", null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: d */
    public boolean mo4272d() {
        return ((Boolean) m4470a(Boolean.TYPE, C2948a.m4622a("degb", null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: e */
    public boolean mo4274e() {
        return ((Boolean) m4470a(Boolean.TYPE, C2948a.m4622a("vnmt", null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: f */
    public boolean mo4278f() {
        return ((Boolean) m4470a(Boolean.TYPE, C2948a.m4622a("ckua", null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: g */
    public boolean mo4280g() {
        return ((Boolean) m4470a(Boolean.TYPE, C2948a.m4622a("dvenbl", null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: h */
    public boolean mo4282h() {
        return ((Boolean) m4470a(Boolean.TYPE, C2948a.m4622a("ubenbl", null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: i */
    public boolean mo4284i() {
        return ((Boolean) m4470a(Boolean.TYPE, C2948a.m4622a("iwpxy", null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: j */
    public String mo4285j() {
        return (String) m4470a(String.class, C2948a.m4622a("gavti", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: k */
    public String mo4287k() {
        return (String) m4470a(String.class, C2948a.m4622a("gmivsn", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: l */
    public String mo4289l() {
        return (String) m4470a(String.class, C2948a.m4622a("gmivsnfly", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: v */
    public HashMap<String, Object> mo4300v() {
        return mo4279g(false);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: A */
    public String mo4191A() {
        return (String) m4470a(String.class, C2948a.m4622a("golgu", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: B */
    public String mo4192B() {
        return (String) m4470a(String.class, C2948a.m4622a("gocnty", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: C */
    public HashMap<String, Object> mo4193C() {
        return (HashMap) m4470a(HashMap.class, C2948a.m4622a("gcuin", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: D */
    public String mo4194D() {
        return (String) m4470a(String.class, C2948a.m4622a("gabis", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: E */
    public ArrayList<ArrayList<String>> mo4195E() {
        return (ArrayList) m4470a(ArrayList.class, C2948a.m4622a("gtydvin", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: F */
    public String mo4196F() {
        return (String) m4470a(String.class, C2948a.m4622a("gqmkn", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: G */
    public HashMap<String, HashMap<String, Long>> mo4197G() {
        return (HashMap) m4470a(HashMap.class, C2948a.m4622a("gszin", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: H */
    public HashMap<String, Long> mo4198H() {
        return (HashMap) m4470a(HashMap.class, C2948a.m4622a("gmrin", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: I */
    public String mo4199I() {
        return (String) m4470a(String.class, C2948a.m4622a("galgu", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: J */
    public String mo4200J() {
        return (String) m4470a(String.class, C2948a.m4622a("gscsz", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: K */
    public String mo4201K() {
        return (String) m4470a(String.class, C2948a.m4622a("gnktpfs", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: L */
    public String mo4202L() {
        return (String) m4470a(String.class, C2948a.m4622a("gdtlnktpfs", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: M */
    public int mo4203M() {
        return ((Integer) m4470a(Integer.TYPE, C2948a.m4622a("gdntp", null))).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: N */
    public int mo4204N() {
        return ((Integer) m4470a(Integer.TYPE, C2948a.m4622a("gdntpstr", null))).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: O */
    public String mo4205O() {
        return (String) m4470a(String.class, C2948a.m4622a("gtmne", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: P */
    public String mo4206P() {
        return (String) m4470a(String.class, C2948a.m4622a("gflv", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: Q */
    public String mo4207Q() {
        return (String) m4470a(String.class, C2948a.m4622a("gbsbd", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: R */
    public String mo4208R() {
        return (String) m4470a(String.class, C2948a.m4622a("gbfspy", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: S */
    public String mo4209S() {
        return (String) m4470a(String.class, C2948a.m4622a("gbplfo", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: T */
    public String mo4210T() {
        return (String) m4470a(String.class, C2948a.m4622a("giads", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: U */
    public String mo4211U() {
        return (String) m4470a(String.class, C2948a.m4622a("giadsstr", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: V */
    public ArrayList<HashMap<String, String>> mo4212V() {
        return (ArrayList) m4470a(ArrayList.class, C2948a.m4622a("gal", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: W */
    public ArrayList<HashMap<String, String>> mo4213W() {
        return (ArrayList) m4470a(ArrayList.class, C2948a.m4622a("gsl", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: X */
    public String mo4214X() {
        return (String) m4470a(String.class, C2948a.m4622a("gdvk", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: Y */
    public String mo4215Y() {
        return (String) m4470a(String.class, C2948a.m4622a("gscpt", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: Z */
    public String mo4216Z() {
        return (String) m4470a(String.class, C2948a.m4622a("gsnmd", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aA */
    public int mo4227aA() {
        return ((Integer) m4470a(Integer.TYPE, C2948a.m4622a("gthmpmst", null))).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aB */
    public int mo4228aB() {
        return ((Integer) m4470a(Integer.TYPE, C2948a.m4622a("gthmepmst", null))).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aC */
    public String mo4229aC() {
        return (String) m4470a(String.class, C2948a.m4622a("gtinnerlangmt", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aD */
    public int mo4230aD() {
        return ((Integer) m4470a(Integer.TYPE, C2948a.m4622a("gtgramgendt", null))).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aE */
    public boolean mo4231aE() {
        return ((Boolean) m4470a(Boolean.TYPE, C2948a.m4622a("ctedebbing", null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aF */
    public ArrayList<HashMap<String, Object>> mo4232aF() {
        return (ArrayList) m4470a(ArrayList.class, C2948a.m4622a("gteacifo", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aG */
    public boolean mo4233aG() {
        return ((Boolean) m4470a(Boolean.TYPE, C2948a.m4622a("gpsavlb", null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aH */
    public boolean mo4234aH() {
        return ((Boolean) m4470a(Boolean.TYPE, C2948a.m4622a("isaut", null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aI */
    public String mo4235aI() {
        return (String) m4470a(String.class, C2948a.m4622a("gtscrpch", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aa */
    public String mo4236aa() {
        return (String) m4470a(String.class, C2948a.m4622a("gpgnm", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ab */
    public String mo4237ab() {
        return (String) m4470a(String.class, C2948a.m4622a("gpnmmt", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ac */
    public int mo4238ac() {
        return ((Integer) m4470a(Integer.TYPE, C2948a.m4622a("gpvsnm", null))).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ad */
    public String mo4239ad() {
        return (String) m4470a(String.class, C2948a.m4622a("gpvsme", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ae */
    public boolean mo4240ae() {
        return ((Boolean) m4470a(Boolean.TYPE, C2948a.m4622a("cinmnps", null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: af */
    public String mo4241af() {
        return (String) m4470a(String.class, C2948a.m4622a("gcrtpcnm", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ag */
    public boolean mo4242ag() {
        return ((Boolean) m4470a(Boolean.TYPE, C2948a.m4622a("ciafgd", null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ah */
    public Context mo4243ah() {
        return (Context) m4470a(Context.class, C2948a.m4622a("gaplcn", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ai */
    public String mo4244ai() {
        return (String) m4470a(String.class, C2948a.m4622a("gdvda", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aj */
    public String mo4245aj() {
        return (String) m4470a(String.class, C2948a.m4622a("gdvdtnas", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ak */
    public long mo4246ak() {
        return ((Long) m4470a(Long.TYPE, C2948a.m4622a("galtut", null))).longValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: al */
    public String mo4247al() {
        return (String) m4470a(String.class, C2948a.m4622a("gdvme", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: am */
    public String mo4248am() {
        return (String) m4470a(String.class, C2948a.m4622a("gcrup", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: an */
    public String mo4249an() {
        return (String) m4470a(String.class, C2948a.m4622a("gcifm", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ao */
    public String mo4250ao() {
        return (String) m4470a(String.class, C2948a.m4622a("godm", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ap */
    public String mo4251ap() {
        return (String) m4470a(String.class, C2948a.m4622a("godhm", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aq */
    public HashMap<String, Object> mo4252aq() {
        return (HashMap) m4470a(HashMap.class, C2948a.m4622a("galdm", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ar */
    public ApplicationInfo mo4253ar() {
        return (ApplicationInfo) m4470a(ApplicationInfo.class, C2948a.m4622a("gtaif", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: as */
    public ArrayList<HashMap<String, Object>> mo4254as() {
        return (ArrayList) m4470a(ArrayList.class, C2948a.m4622a("gtaifok", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: at */
    public String mo4255at() {
        return (String) m4470a(String.class, C2948a.m4622a("gtdrd", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: au */
    public long mo4256au() {
        return ((Long) m4470a(Long.TYPE, C2948a.m4622a("gtbdt", null))).longValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: av */
    public double mo4257av() {
        return ((Double) m4470a(Double.TYPE, C2948a.m4622a("gtscnin", null))).doubleValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aw */
    public int mo4258aw() {
        return ((Integer) m4470a(Integer.TYPE, C2948a.m4622a("gtscnppi", null))).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ax */
    public boolean mo4259ax() {
        return ((Boolean) m4470a(Boolean.TYPE, C2948a.m4622a("ishmos", null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ay */
    public String mo4260ay() {
        return (String) m4470a(String.class, C2948a.m4622a("gthmosv", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: az */
    public String mo4261az() {
        return (String) m4470a(String.class, C2948a.m4622a("gthmosdtlv", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: b */
    public String mo4264b(boolean z9) {
        return (String) m4470a(String.class, C2948a.m4622a("gbsifce", new ArrayList(Arrays.asList(Boolean.valueOf(z9)))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: c */
    public String mo4268c(boolean z9) {
        return (String) m4470a(String.class, C2948a.m4622a("gcriefce", new ArrayList(Arrays.asList(Boolean.valueOf(z9)))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: d */
    public String mo4271d(boolean z9) {
        return (String) m4470a(String.class, C2948a.m4622a("gcriefcestr", new ArrayList(Arrays.asList(Boolean.valueOf(z9)))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: e */
    public String mo4273e(boolean z9) {
        return (String) m4470a(String.class, C2948a.m4622a("gcrnmfce", new ArrayList(Arrays.asList(Boolean.valueOf(z9)))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: f */
    public String mo4277f(boolean z9) {
        return (String) m4470a(String.class, C2948a.m4622a("gcrnmfcestr", new ArrayList(Arrays.asList(Boolean.valueOf(z9)))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: g */
    public HashMap<String, Object> mo4279g(boolean z9) {
        return (HashMap) m4470a(HashMap.class, C2948a.m4622a("wmcwifce", new ArrayList(Arrays.asList(Boolean.valueOf(z9)))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: h */
    public String mo4281h(boolean z9) {
        return (String) m4470a(String.class, C2948a.m4622a("gneypfce", new ArrayList(Arrays.asList(Boolean.valueOf(z9)))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: i */
    public String mo4283i(boolean z9) {
        return (String) m4470a(String.class, C2948a.m4622a("gneypnw", new ArrayList(Arrays.asList(Boolean.valueOf(z9)))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: j */
    public boolean mo4286j(boolean z9) {
        return ((Boolean) m4470a(Boolean.TYPE, C2948a.m4622a("cknavblfc", new ArrayList(Arrays.asList(Boolean.valueOf(z9)))))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: k */
    public String mo4288k(boolean z9) {
        return (String) m4470a(String.class, C2948a.m4622a("gdvkfc", new ArrayList(Arrays.asList(Boolean.valueOf(z9)))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: l */
    public String mo4290l(boolean z9) {
        return (String) m4470a(String.class, C2948a.m4622a("gtdm", new ArrayList(Arrays.asList(Boolean.valueOf(z9)))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: m */
    public String mo4291m() {
        return (String) m4470a(String.class, C2948a.m4622a("bgmdl", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: n */
    public String mo4292n() {
        return (String) m4470a(String.class, C2948a.m4622a("bgmdlfly", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: o */
    public String mo4293o() {
        return (String) m4470a(String.class, C2948a.m4622a("gmnft", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: p */
    public String mo4294p() {
        return (String) m4470a(String.class, C2948a.m4622a("gmnftfly", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: q */
    public String mo4295q() {
        return (String) m4470a(String.class, C2948a.m4622a("gbrd", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: r */
    public String mo4296r() {
        return (String) m4470a(String.class, C2948a.m4622a("gbrdfly", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: s */
    public String mo4297s() {
        return (String) m4470a(String.class, C2948a.m4622a("gdvtp", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: t */
    public Object mo4298t() {
        return m4470a(Object.class, C2948a.m4622a("gtecloc", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: u */
    public ArrayList<HashMap<String, Object>> mo4299u() {
        return (ArrayList) m4470a(ArrayList.class, C2948a.m4622a("gnbclin", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: w */
    public int mo4301w() {
        return ((Integer) m4470a(Integer.TYPE, C2948a.m4622a("govsit", null))).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: x */
    public int mo4302x() {
        return ((Integer) m4470a(Integer.TYPE, C2948a.m4622a("govsitfly", null))).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: y */
    public String mo4303y() {
        return (String) m4470a(String.class, C2948a.m4622a("govsnm", null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: z */
    public String mo4304z() {
        return (String) m4470a(String.class, C2948a.m4622a("govsnmfly", null));
    }

    public C2937g(Context context) {
        this.f3976a = context;
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: b */
    public boolean mo4266b(String str) {
        return ((Boolean) m4470a(Boolean.TYPE, C2948a.m4622a("ipgist", new ArrayList(Arrays.asList(str))))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: c */
    public String mo4267c(String str) {
        return (String) m4470a(String.class, C2948a.m4622a("gsnmdfp", new ArrayList(Arrays.asList(str))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: d */
    public String mo4270d(String str) {
        return (String) m4470a(String.class, C2948a.m4622a("gpnmfp", new ArrayList(Arrays.asList(str))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: e */
    public boolean mo4275e(String str) {
        return ((Boolean) m4470a(Boolean.TYPE, C2948a.m4622a("ckpmsi", new ArrayList(Arrays.asList(str))))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: f */
    public long mo4276f(String str) {
        return ((Long) m4470a(Long.TYPE, C2948a.m4622a("gtlstactme", new ArrayList(Arrays.asList(str))))).longValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: b */
    public ResolveInfo mo4262b(Intent intent, int i9) {
        return (ResolveInfo) m4470a(ResolveInfo.class, C2948a.m4622a("rsaciy", new ArrayList(Arrays.asList(intent, Integer.valueOf(i9)))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: b */
    public Object mo4263b(boolean z9, int i9, String str, int i10) {
        return m4470a(PackageInfo.class, C2948a.m4622a("gmpfis", new ArrayList(Arrays.asList(Boolean.valueOf(z9), Integer.valueOf(i9), str, Integer.valueOf(i10)))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public boolean mo4226a() {
        return ((Boolean) m4470a(Boolean.TYPE, C2948a.m4622a("cird", null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public String mo4222a(boolean z9) {
        return (String) m4470a(String.class, C2948a.m4622a("gsimtfce", new ArrayList(Arrays.asList(Boolean.valueOf(z9)))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public ArrayList<HashMap<String, String>> mo4223a(boolean z9, boolean z10) {
        return (ArrayList) m4470a(ArrayList.class, C2948a.m4622a("giafce", new ArrayList(Arrays.asList(Boolean.valueOf(z9), Boolean.valueOf(z10)))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public Location mo4220a(int i9, int i10, boolean z9) {
        return (Location) m4470a(Location.class, C2948a.m4622a("glctn", new ArrayList(Arrays.asList(Integer.valueOf(i9), Integer.valueOf(i10), Boolean.valueOf(z9)))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public String mo4221a(String str) {
        return (String) m4470a(String.class, C2948a.m4622a("gstmpts", new ArrayList(Arrays.asList(str))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public List<ResolveInfo> mo4225a(Intent intent, int i9) {
        return (List) m4470a(List.class, C2948a.m4622a("qritsvc", new ArrayList(Arrays.asList(intent, Integer.valueOf(i9)))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public PackageInfo mo4219a(boolean z9, int i9, String str, int i10) {
        return (PackageInfo) m4470a(PackageInfo.class, C2948a.m4622a("gpgiffist", new ArrayList(Arrays.asList(Boolean.valueOf(z9), Integer.valueOf(i9), str, Integer.valueOf(i10)))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public ApplicationInfo mo4217a(String str, int i9) {
        return (ApplicationInfo) m4470a(ApplicationInfo.class, C2948a.m4622a("gtaifprm", new ArrayList(Arrays.asList(str, Integer.valueOf(i9)))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public ApplicationInfo mo4218a(boolean z9, String str, int i9) {
        return (ApplicationInfo) m4470a(ApplicationInfo.class, C2948a.m4622a("gtaifprmfce", new ArrayList(Arrays.asList(Boolean.valueOf(z9), str, Integer.valueOf(i9)))));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public List mo4224a(int i9, int i10, boolean z9, boolean z10) {
        return (List) m4470a(List.class, C2948a.m4622a("gtelcmefce", new ArrayList(Arrays.asList(Integer.valueOf(i9), Integer.valueOf(i10), Boolean.valueOf(z9), Boolean.valueOf(z10)))));
    }
}
