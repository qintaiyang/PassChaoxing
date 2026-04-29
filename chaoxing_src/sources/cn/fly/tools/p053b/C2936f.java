package cn.fly.tools.p053b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.location.Location;
import cn.fly.commons.p046cc.C2831a;
import cn.fly.tools.FlyLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* renamed from: cn.fly.tools.b.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2936f implements InterfaceC2931a {

    /* renamed from: a */
    private HashMap<String, Object> f3975a;

    /* renamed from: a */
    private Object m4469a(String str, Object... objArr) {
        LinkedList<Object> linkedListM3350a;
        try {
            HashMap<String, Object> map = this.f3975a;
            if (map == null || !map.containsKey(str) || (linkedListM3350a = C2831a.m3350a(this.f3975a.get(str), objArr)) == null || linkedListM3350a.isEmpty()) {
                return null;
            }
            return linkedListM3350a.get(0);
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return null;
        }
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: b */
    public boolean mo4265b() {
        return ((Boolean) m4468a(Boolean.TYPE, m4469a("cx", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: c */
    public boolean mo4269c() {
        return ((Boolean) m4468a(Boolean.TYPE, m4469a("ckpd", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: d */
    public boolean mo4272d() {
        return ((Boolean) m4468a(Boolean.TYPE, m4469a("degb", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: e */
    public boolean mo4274e() {
        return ((Boolean) m4468a(Boolean.TYPE, m4469a("vnmt", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: f */
    public boolean mo4278f() {
        return ((Boolean) m4468a(Boolean.TYPE, m4469a("ckua", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: g */
    public boolean mo4280g() {
        return ((Boolean) m4468a(Boolean.TYPE, m4469a("dvenbl", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: h */
    public boolean mo4282h() {
        return ((Boolean) m4468a(Boolean.TYPE, m4469a("ubenbl", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: i */
    public boolean mo4284i() {
        return ((Boolean) m4468a(Boolean.TYPE, m4469a("iwpxy", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: j */
    public String mo4285j() {
        return (String) m4468a(String.class, m4469a("gavti", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: k */
    public String mo4287k() {
        return (String) m4468a(String.class, m4469a("gmivsn", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: l */
    public String mo4289l() {
        return (String) m4468a(String.class, m4469a("gmivsn", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: v */
    public HashMap<String, Object> mo4300v() {
        return mo4279g(false);
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: A */
    public String mo4191A() {
        return (String) m4468a(String.class, m4469a("golgu", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: B */
    public String mo4192B() {
        return (String) m4468a(String.class, m4469a("gocnty", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: C */
    public HashMap<String, Object> mo4193C() {
        return (HashMap) m4468a(HashMap.class, m4469a("gcuin", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: D */
    public String mo4194D() {
        return (String) m4468a(String.class, m4469a("gabis", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: E */
    public ArrayList<ArrayList<String>> mo4195E() {
        return (ArrayList) m4468a(ArrayList.class, m4469a("gtydvin", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: F */
    public String mo4196F() {
        return (String) m4468a(String.class, m4469a("gqmkn", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: G */
    public HashMap<String, HashMap<String, Long>> mo4197G() {
        return (HashMap) m4468a(HashMap.class, m4469a("gszin", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: H */
    public HashMap<String, Long> mo4198H() {
        return (HashMap) m4468a(HashMap.class, m4469a("gmrin", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: I */
    public String mo4199I() {
        return (String) m4468a(String.class, m4469a("galgu", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: J */
    public String mo4200J() {
        return (String) m4468a(String.class, m4469a("gscsz", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: K */
    public String mo4201K() {
        return (String) m4468a(String.class, m4469a("gnktpfs", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: L */
    public String mo4202L() {
        return (String) m4468a(String.class, m4469a("gdtlnktpfs", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: M */
    public int mo4203M() {
        return ((Integer) m4468a(Integer.TYPE, m4469a("gdntp", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: N */
    public int mo4204N() {
        return ((Integer) m4468a(Integer.TYPE, m4469a("gdntpstr", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: O */
    public String mo4205O() {
        return (String) m4468a(String.class, m4469a("gtmne", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: P */
    public String mo4206P() {
        return (String) m4468a(String.class, m4469a("gflv", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: Q */
    public String mo4207Q() {
        return (String) m4468a(String.class, m4469a("gbsbd", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: R */
    public String mo4208R() {
        return (String) m4468a(String.class, m4469a("gbfspy", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: S */
    public String mo4209S() {
        return (String) m4468a(String.class, m4469a("gbplfo", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: T */
    public String mo4210T() {
        return (String) m4468a(String.class, m4469a("giads", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: U */
    public String mo4211U() {
        return (String) m4468a(String.class, m4469a("giadsstr", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: V */
    public ArrayList<HashMap<String, String>> mo4212V() {
        return (ArrayList) m4468a(ArrayList.class, m4469a("gal", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: W */
    public ArrayList<HashMap<String, String>> mo4213W() {
        return (ArrayList) m4468a(ArrayList.class, m4469a("gsl", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: X */
    public String mo4214X() {
        return (String) m4468a(String.class, m4469a("gdvk", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: Y */
    public String mo4215Y() {
        return (String) m4468a(String.class, m4469a("gscpt", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: Z */
    public String mo4216Z() {
        return (String) m4468a(String.class, m4469a("gsnmd", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aA */
    public int mo4227aA() {
        return ((Integer) m4468a(Integer.TYPE, m4469a("gthmpmst", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aB */
    public int mo4228aB() {
        return ((Integer) m4468a(Integer.TYPE, m4469a("gthmepmst", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aC */
    public String mo4229aC() {
        return (String) m4468a(String.class, m4469a("gtinnerlangmt", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aD */
    public int mo4230aD() {
        return ((Integer) m4468a(Integer.TYPE, m4469a("gtgramgendt", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aE */
    public boolean mo4231aE() {
        return ((Boolean) m4468a(Boolean.TYPE, m4469a("ctedebbing", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aF */
    public ArrayList<HashMap<String, Object>> mo4232aF() {
        return (ArrayList) m4468a(ArrayList.class, m4469a("gteacifo", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aG */
    public boolean mo4233aG() {
        return ((Boolean) m4468a(Boolean.TYPE, m4469a("gpsavlb", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aH */
    public boolean mo4234aH() {
        return ((Boolean) m4468a(Boolean.TYPE, m4469a("isaut", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aI */
    public String mo4235aI() {
        return (String) m4468a(String.class, m4469a("gtscrpch", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aa */
    public String mo4236aa() {
        return (String) m4468a(String.class, m4469a("gpgnm", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ab */
    public String mo4237ab() {
        return (String) m4468a(String.class, m4469a("gpnmmt", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ac */
    public int mo4238ac() {
        return ((Integer) m4468a(Integer.TYPE, m4469a("gpvsnm", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ad */
    public String mo4239ad() {
        return (String) m4468a(String.class, m4469a("gpvsme", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ae */
    public boolean mo4240ae() {
        return ((Boolean) m4468a(Boolean.TYPE, m4469a("cinmnps", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: af */
    public String mo4241af() {
        return (String) m4468a(String.class, m4469a("gcrtpcnm", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ag */
    public boolean mo4242ag() {
        return ((Boolean) m4468a(Boolean.TYPE, m4469a("ciafgd", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ah */
    public Context mo4243ah() {
        return (Context) m4468a(Context.class, m4469a("gaplcn", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ai */
    public String mo4244ai() {
        return (String) m4468a(String.class, m4469a("gdvda", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aj */
    public String mo4245aj() {
        return (String) m4468a(String.class, m4469a("gdvdtnas", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ak */
    public long mo4246ak() {
        return ((Long) m4468a(Long.TYPE, m4469a("galtut", (Object[]) null))).longValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: al */
    public String mo4247al() {
        return (String) m4468a(String.class, m4469a("gdvme", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: am */
    public String mo4248am() {
        return (String) m4468a(String.class, m4469a("gcrup", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: an */
    public String mo4249an() {
        return (String) m4468a(String.class, m4469a("gcifm", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ao */
    public String mo4250ao() {
        return (String) m4468a(String.class, m4469a("godm", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ap */
    public String mo4251ap() {
        return (String) m4468a(String.class, m4469a("godhm", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aq */
    public HashMap<String, Object> mo4252aq() {
        return (HashMap) m4468a(HashMap.class, m4469a("galdm", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ar */
    public ApplicationInfo mo4253ar() {
        return (ApplicationInfo) m4468a(ApplicationInfo.class, m4469a("gtaif", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: as */
    public ArrayList<HashMap<String, Object>> mo4254as() {
        return (ArrayList) m4468a(ArrayList.class, m4469a("gtaifok", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: at */
    public String mo4255at() {
        return (String) m4468a(String.class, m4469a("gtdrd", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: au */
    public long mo4256au() {
        return ((Long) m4468a(Long.TYPE, m4469a("gtbdt", (Object[]) null))).longValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: av */
    public double mo4257av() {
        return ((Double) m4468a(Double.TYPE, m4469a("gtscnin", (Object[]) null))).doubleValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: aw */
    public int mo4258aw() {
        return ((Integer) m4468a(Integer.TYPE, m4469a("gtscnppi", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ax */
    public boolean mo4259ax() {
        return ((Boolean) m4468a(Boolean.TYPE, m4469a("ishmos", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: ay */
    public String mo4260ay() {
        return (String) m4468a(String.class, m4469a("gthmosv", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: az */
    public String mo4261az() {
        return (String) m4468a(String.class, m4469a("gthmosdtlv", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: b */
    public String mo4264b(boolean z9) {
        return (String) m4468a(String.class, m4469a("gbsifce", Boolean.valueOf(z9)));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: c */
    public String mo4268c(boolean z9) {
        return (String) m4468a(String.class, m4469a("gcriefce", Boolean.valueOf(z9)));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: d */
    public String mo4271d(boolean z9) {
        return (String) m4468a(String.class, m4469a("gcriefcestr", Boolean.valueOf(z9)));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: e */
    public String mo4273e(boolean z9) {
        return (String) m4468a(String.class, m4469a("gcrnmfce", Boolean.valueOf(z9)));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: f */
    public String mo4277f(boolean z9) {
        return (String) m4468a(String.class, m4469a("gcrnmfcestr", Boolean.valueOf(z9)));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: g */
    public HashMap<String, Object> mo4279g(boolean z9) {
        return (HashMap) m4468a(HashMap.class, m4469a("wmcwifce", Boolean.valueOf(z9)));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: h */
    public String mo4281h(boolean z9) {
        return (String) m4468a(String.class, m4469a("gneypfce", Boolean.valueOf(z9)));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: i */
    public String mo4283i(boolean z9) {
        return (String) m4468a(String.class, m4469a("gneypnw", Boolean.valueOf(z9)));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: j */
    public boolean mo4286j(boolean z9) {
        return ((Boolean) m4468a(Boolean.TYPE, m4469a("cknavblfc", Boolean.valueOf(z9)))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: k */
    public String mo4288k(boolean z9) {
        return (String) m4468a(String.class, m4469a("gdvkfc", Boolean.valueOf(z9)));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: l */
    public String mo4290l(boolean z9) {
        return (String) m4468a(String.class, m4469a("gtdm", Boolean.valueOf(z9)));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: m */
    public String mo4291m() {
        return (String) m4468a(String.class, m4469a("bgmdl", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: n */
    public String mo4292n() {
        return (String) m4468a(String.class, m4469a("bgmdlfly", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: o */
    public String mo4293o() {
        return (String) m4468a(String.class, m4469a("gmnft", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: p */
    public String mo4294p() {
        return (String) m4468a(String.class, m4469a("gmnftfly", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: q */
    public String mo4295q() {
        return (String) m4468a(String.class, m4469a("gbrd", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: r */
    public String mo4296r() {
        return (String) m4468a(String.class, m4469a("gbrdfly", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: s */
    public String mo4297s() {
        return (String) m4468a(String.class, m4469a("gdvtp", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: t */
    public Object mo4298t() {
        return m4468a(Object.class, m4469a("gtecloc", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: u */
    public ArrayList<HashMap<String, Object>> mo4299u() {
        return (ArrayList) m4468a(ArrayList.class, m4469a("gnbclin", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: w */
    public int mo4301w() {
        return ((Integer) m4468a(Integer.TYPE, m4469a("govsit", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: x */
    public int mo4302x() {
        return ((Integer) m4468a(Integer.TYPE, m4469a("govsitfly", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: y */
    public String mo4303y() {
        return (String) m4468a(String.class, m4469a("govsnm", (Object[]) null));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: z */
    public String mo4304z() {
        return (String) m4468a(String.class, m4469a("govsnmfly", (Object[]) null));
    }

    public C2936f(HashMap<String, Object> map) {
        this.f3975a = map;
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: b */
    public boolean mo4266b(String str) {
        return ((Boolean) m4468a(Boolean.TYPE, m4469a("ipgist", str))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: c */
    public String mo4267c(String str) {
        return (String) m4468a(String.class, m4469a("gsnmdfp", str));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: d */
    public String mo4270d(String str) {
        return (String) m4468a(String.class, m4469a("gpnmfp", str));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: e */
    public boolean mo4275e(String str) {
        return ((Boolean) m4468a(Boolean.TYPE, m4469a("ckpmsi", str))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: f */
    public long mo4276f(String str) {
        return ((Long) m4468a(Long.TYPE, m4469a("gtlstactme", str))).longValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: b */
    public ResolveInfo mo4262b(Intent intent, int i9) {
        return (ResolveInfo) m4468a(ResolveInfo.class, m4469a("rsaciy", intent, Integer.valueOf(i9)));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: b */
    public Object mo4263b(boolean z9, int i9, String str, int i10) {
        return m4468a(Object.class, m4469a("gpgiffist", Boolean.valueOf(z9), Integer.valueOf(i9), str, Integer.valueOf(i10)));
    }

    /* renamed from: a */
    private <T> T m4468a(Class<T> cls, Object obj) {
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
                if (cls == cls9) {
                    tCast = (T) Boolean.class.cast(obj);
                } else if (cls == cls8) {
                    tCast = (T) Integer.class.cast(obj);
                } else if (cls == cls7) {
                    tCast = (T) Byte.class.cast(obj);
                } else if (cls == cls6) {
                    tCast = (T) Character.class.cast(obj);
                } else if (cls == cls5) {
                    tCast = (T) Short.class.cast(obj);
                } else if (cls == cls4) {
                    tCast = (T) Long.class.cast(obj);
                } else if (cls == cls3) {
                    tCast = (T) Float.class.cast(obj);
                } else if (cls == cls2) {
                    tCast = (T) Double.class.cast(obj);
                } else {
                    tCast = cls.cast(obj);
                }
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
            }
        }
        if (tCast != null) {
            return tCast;
        }
        if (cls == cls9) {
            return (T) Boolean.FALSE;
        }
        if (cls == cls8) {
            return (T) (-1);
        }
        if (cls == cls7) {
            return (T) (byte) 0;
        }
        if (cls == cls6) {
            return (T) (char) 0;
        }
        if (cls == cls5) {
            return (T) (short) 0;
        }
        if (cls == cls4) {
            return (T) 0L;
        }
        if (cls == cls3) {
            return (T) Float.valueOf(0.0f);
        }
        return cls == cls2 ? (T) Double.valueOf(0.0d) : tCast;
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public boolean mo4226a() {
        return ((Boolean) m4468a(Boolean.TYPE, m4469a("cird", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public String mo4222a(boolean z9) {
        return (String) m4468a(String.class, m4469a("gsimtfce", Boolean.valueOf(z9)));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public ArrayList<HashMap<String, String>> mo4223a(boolean z9, boolean z10) {
        return (ArrayList) m4468a(ArrayList.class, m4469a("giafce", Boolean.valueOf(z9), Boolean.valueOf(z10)));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public Location mo4220a(int i9, int i10, boolean z9) {
        return (Location) m4468a(Location.class, m4469a("glctn", Integer.valueOf(i9), Integer.valueOf(i10), Boolean.valueOf(z9)));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public String mo4221a(String str) {
        return (String) m4468a(String.class, m4469a("gstmpts", str));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public List<ResolveInfo> mo4225a(Intent intent, int i9) {
        return (List) m4468a(List.class, m4469a("qritsvc", intent, Integer.valueOf(i9)));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public PackageInfo mo4219a(boolean z9, int i9, String str, int i10) {
        return (PackageInfo) m4468a(PackageInfo.class, m4469a("gpgiffist", Boolean.valueOf(z9), Integer.valueOf(i9), str, Integer.valueOf(i10)));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public ApplicationInfo mo4217a(String str, int i9) {
        return (ApplicationInfo) m4468a(ApplicationInfo.class, m4469a("gtaifprm", str, Integer.valueOf(i9)));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public ApplicationInfo mo4218a(boolean z9, String str, int i9) {
        return (ApplicationInfo) m4468a(ApplicationInfo.class, m4469a("gtaifprmfce", Boolean.valueOf(z9), str, Integer.valueOf(i9)));
    }

    @Override // cn.fly.tools.p053b.InterfaceC2931a
    /* renamed from: a */
    public List mo4224a(int i9, int i10, boolean z9, boolean z10) {
        return (List) m4468a(List.class, m4469a("gtelcmefce", Integer.valueOf(i9), Integer.valueOf(i10), Boolean.valueOf(z9), Boolean.valueOf(z10)));
    }
}
