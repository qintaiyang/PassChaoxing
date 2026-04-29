package cn.fly.tools.p086b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.location.Location;
import cn.fly.commons.p079cc.C3347a;
import cn.fly.tools.FlyLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* renamed from: cn.fly.tools.b.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3452f implements InterfaceC3447a {

    /* renamed from: a */
    private HashMap<String, Object> f5682a;

    /* renamed from: a */
    private Object m7760a(String str, Object... objArr) {
        LinkedList<Object> linkedListM6641a;
        try {
            HashMap<String, Object> map = this.f5682a;
            if (map == null || !map.containsKey(str) || (linkedListM6641a = C3347a.m6641a(this.f5682a.get(str), objArr)) == null || linkedListM6641a.isEmpty()) {
                return null;
            }
            return linkedListM6641a.get(0);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: b */
    public boolean mo7556b() {
        return ((Boolean) m7759a(Boolean.TYPE, m7760a("cx", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: c */
    public boolean mo7560c() {
        return ((Boolean) m7759a(Boolean.TYPE, m7760a("ckpd", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: d */
    public boolean mo7563d() {
        return ((Boolean) m7759a(Boolean.TYPE, m7760a("degb", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: e */
    public boolean mo7565e() {
        return ((Boolean) m7759a(Boolean.TYPE, m7760a("vnmt", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: f */
    public boolean mo7569f() {
        return ((Boolean) m7759a(Boolean.TYPE, m7760a("ckua", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: g */
    public boolean mo7571g() {
        return ((Boolean) m7759a(Boolean.TYPE, m7760a("dvenbl", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: h */
    public boolean mo7573h() {
        return ((Boolean) m7759a(Boolean.TYPE, m7760a("ubenbl", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: i */
    public boolean mo7575i() {
        return ((Boolean) m7759a(Boolean.TYPE, m7760a("iwpxy", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: j */
    public String mo7576j() {
        return (String) m7759a(String.class, m7760a("gavti", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: k */
    public String mo7578k() {
        return (String) m7759a(String.class, m7760a("gmivsn", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: l */
    public String mo7580l() {
        return (String) m7759a(String.class, m7760a("gmivsn", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: v */
    public HashMap<String, Object> mo7591v() {
        return mo7570g(false);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: A */
    public String mo7482A() {
        return (String) m7759a(String.class, m7760a("golgu", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: B */
    public String mo7483B() {
        return (String) m7759a(String.class, m7760a("gocnty", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: C */
    public HashMap<String, Object> mo7484C() {
        return (HashMap) m7759a(HashMap.class, m7760a("gcuin", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: D */
    public String mo7485D() {
        return (String) m7759a(String.class, m7760a("gabis", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: E */
    public ArrayList<ArrayList<String>> mo7486E() {
        return (ArrayList) m7759a(ArrayList.class, m7760a("gtydvin", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: F */
    public String mo7487F() {
        return (String) m7759a(String.class, m7760a("gqmkn", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: G */
    public HashMap<String, HashMap<String, Long>> mo7488G() {
        return (HashMap) m7759a(HashMap.class, m7760a("gszin", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: H */
    public HashMap<String, Long> mo7489H() {
        return (HashMap) m7759a(HashMap.class, m7760a("gmrin", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: I */
    public String mo7490I() {
        return (String) m7759a(String.class, m7760a("galgu", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: J */
    public String mo7491J() {
        return (String) m7759a(String.class, m7760a("gscsz", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: K */
    public String mo7492K() {
        return (String) m7759a(String.class, m7760a("gnktpfs", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: L */
    public String mo7493L() {
        return (String) m7759a(String.class, m7760a("gdtlnktpfs", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: M */
    public int mo7494M() {
        return ((Integer) m7759a(Integer.TYPE, m7760a("gdntp", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: N */
    public int mo7495N() {
        return ((Integer) m7759a(Integer.TYPE, m7760a("gdntpstr", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: O */
    public String mo7496O() {
        return (String) m7759a(String.class, m7760a("gtmne", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: P */
    public String mo7497P() {
        return (String) m7759a(String.class, m7760a("gflv", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: Q */
    public String mo7498Q() {
        return (String) m7759a(String.class, m7760a("gbsbd", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: R */
    public String mo7499R() {
        return (String) m7759a(String.class, m7760a("gbfspy", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: S */
    public String mo7500S() {
        return (String) m7759a(String.class, m7760a("gbplfo", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: T */
    public String mo7501T() {
        return (String) m7759a(String.class, m7760a("giads", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: U */
    public String mo7502U() {
        return (String) m7759a(String.class, m7760a("giadsstr", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: V */
    public ArrayList<HashMap<String, String>> mo7503V() {
        return (ArrayList) m7759a(ArrayList.class, m7760a("gal", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: W */
    public ArrayList<HashMap<String, String>> mo7504W() {
        return (ArrayList) m7759a(ArrayList.class, m7760a("gsl", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: X */
    public String mo7505X() {
        return (String) m7759a(String.class, m7760a("gdvk", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: Y */
    public String mo7506Y() {
        return (String) m7759a(String.class, m7760a("gscpt", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: Z */
    public String mo7507Z() {
        return (String) m7759a(String.class, m7760a("gsnmd", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aA */
    public int mo7518aA() {
        return ((Integer) m7759a(Integer.TYPE, m7760a("gthmpmst", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aB */
    public int mo7519aB() {
        return ((Integer) m7759a(Integer.TYPE, m7760a("gthmepmst", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aC */
    public String mo7520aC() {
        return (String) m7759a(String.class, m7760a("gtinnerlangmt", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aD */
    public int mo7521aD() {
        return ((Integer) m7759a(Integer.TYPE, m7760a("gtgramgendt", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aE */
    public boolean mo7522aE() {
        return ((Boolean) m7759a(Boolean.TYPE, m7760a("ctedebbing", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aF */
    public ArrayList<HashMap<String, Object>> mo7523aF() {
        return (ArrayList) m7759a(ArrayList.class, m7760a("gteacifo", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aG */
    public boolean mo7524aG() {
        return ((Boolean) m7759a(Boolean.TYPE, m7760a("gpsavlb", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aH */
    public boolean mo7525aH() {
        return ((Boolean) m7759a(Boolean.TYPE, m7760a("isaut", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aI */
    public String mo7526aI() {
        return (String) m7759a(String.class, m7760a("gtscrpch", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aa */
    public String mo7527aa() {
        return (String) m7759a(String.class, m7760a("gpgnm", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ab */
    public String mo7528ab() {
        return (String) m7759a(String.class, m7760a("gpnmmt", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ac */
    public int mo7529ac() {
        return ((Integer) m7759a(Integer.TYPE, m7760a("gpvsnm", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ad */
    public String mo7530ad() {
        return (String) m7759a(String.class, m7760a("gpvsme", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ae */
    public boolean mo7531ae() {
        return ((Boolean) m7759a(Boolean.TYPE, m7760a("cinmnps", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: af */
    public String mo7532af() {
        return (String) m7759a(String.class, m7760a("gcrtpcnm", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ag */
    public boolean mo7533ag() {
        return ((Boolean) m7759a(Boolean.TYPE, m7760a("ciafgd", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ah */
    public Context mo7534ah() {
        return (Context) m7759a(Context.class, m7760a("gaplcn", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ai */
    public String mo7535ai() {
        return (String) m7759a(String.class, m7760a("gdvda", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aj */
    public String mo7536aj() {
        return (String) m7759a(String.class, m7760a("gdvdtnas", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ak */
    public long mo7537ak() {
        return ((Long) m7759a(Long.TYPE, m7760a("galtut", (Object[]) null))).longValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: al */
    public String mo7538al() {
        return (String) m7759a(String.class, m7760a("gdvme", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: am */
    public String mo7539am() {
        return (String) m7759a(String.class, m7760a("gcrup", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: an */
    public String mo7540an() {
        return (String) m7759a(String.class, m7760a("gcifm", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ao */
    public String mo7541ao() {
        return (String) m7759a(String.class, m7760a("godm", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ap */
    public String mo7542ap() {
        return (String) m7759a(String.class, m7760a("godhm", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aq */
    public HashMap<String, Object> mo7543aq() {
        return (HashMap) m7759a(HashMap.class, m7760a("galdm", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ar */
    public ApplicationInfo mo7544ar() {
        return (ApplicationInfo) m7759a(ApplicationInfo.class, m7760a("gtaif", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: as */
    public ArrayList<HashMap<String, Object>> mo7545as() {
        return (ArrayList) m7759a(ArrayList.class, m7760a("gtaifok", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: at */
    public String mo7546at() {
        return (String) m7759a(String.class, m7760a("gtdrd", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: au */
    public long mo7547au() {
        return ((Long) m7759a(Long.TYPE, m7760a("gtbdt", (Object[]) null))).longValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: av */
    public double mo7548av() {
        return ((Double) m7759a(Double.TYPE, m7760a("gtscnin", (Object[]) null))).doubleValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aw */
    public int mo7549aw() {
        return ((Integer) m7759a(Integer.TYPE, m7760a("gtscnppi", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ax */
    public boolean mo7550ax() {
        return ((Boolean) m7759a(Boolean.TYPE, m7760a("ishmos", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ay */
    public String mo7551ay() {
        return (String) m7759a(String.class, m7760a("gthmosv", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: az */
    public String mo7552az() {
        return (String) m7759a(String.class, m7760a("gthmosdtlv", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: b */
    public String mo7555b(boolean z11) {
        return (String) m7759a(String.class, m7760a("gbsifce", Boolean.valueOf(z11)));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: c */
    public String mo7559c(boolean z11) {
        return (String) m7759a(String.class, m7760a("gcriefce", Boolean.valueOf(z11)));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: d */
    public String mo7562d(boolean z11) {
        return (String) m7759a(String.class, m7760a("gcriefcestr", Boolean.valueOf(z11)));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: e */
    public String mo7564e(boolean z11) {
        return (String) m7759a(String.class, m7760a("gcrnmfce", Boolean.valueOf(z11)));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: f */
    public String mo7568f(boolean z11) {
        return (String) m7759a(String.class, m7760a("gcrnmfcestr", Boolean.valueOf(z11)));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: g */
    public HashMap<String, Object> mo7570g(boolean z11) {
        return (HashMap) m7759a(HashMap.class, m7760a("wmcwifce", Boolean.valueOf(z11)));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: h */
    public String mo7572h(boolean z11) {
        return (String) m7759a(String.class, m7760a("gneypfce", Boolean.valueOf(z11)));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: i */
    public String mo7574i(boolean z11) {
        return (String) m7759a(String.class, m7760a("gneypnw", Boolean.valueOf(z11)));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: j */
    public boolean mo7577j(boolean z11) {
        return ((Boolean) m7759a(Boolean.TYPE, m7760a("cknavblfc", Boolean.valueOf(z11)))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: k */
    public String mo7579k(boolean z11) {
        return (String) m7759a(String.class, m7760a("gdvkfc", Boolean.valueOf(z11)));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: l */
    public String mo7581l(boolean z11) {
        return (String) m7759a(String.class, m7760a("gtdm", Boolean.valueOf(z11)));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: m */
    public String mo7582m() {
        return (String) m7759a(String.class, m7760a("bgmdl", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: n */
    public String mo7583n() {
        return (String) m7759a(String.class, m7760a("bgmdlfly", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: o */
    public String mo7584o() {
        return (String) m7759a(String.class, m7760a("gmnft", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: p */
    public String mo7585p() {
        return (String) m7759a(String.class, m7760a("gmnftfly", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: q */
    public String mo7586q() {
        return (String) m7759a(String.class, m7760a("gbrd", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: r */
    public String mo7587r() {
        return (String) m7759a(String.class, m7760a("gbrdfly", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: s */
    public String mo7588s() {
        return (String) m7759a(String.class, m7760a("gdvtp", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: t */
    public Object mo7589t() {
        return m7759a(Object.class, m7760a("gtecloc", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: u */
    public ArrayList<HashMap<String, Object>> mo7590u() {
        return (ArrayList) m7759a(ArrayList.class, m7760a("gnbclin", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: w */
    public int mo7592w() {
        return ((Integer) m7759a(Integer.TYPE, m7760a("govsit", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: x */
    public int mo7593x() {
        return ((Integer) m7759a(Integer.TYPE, m7760a("govsitfly", (Object[]) null))).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: y */
    public String mo7594y() {
        return (String) m7759a(String.class, m7760a("govsnm", (Object[]) null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: z */
    public String mo7595z() {
        return (String) m7759a(String.class, m7760a("govsnmfly", (Object[]) null));
    }

    public C3452f(HashMap<String, Object> map) {
        this.f5682a = map;
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: b */
    public boolean mo7557b(String str) {
        return ((Boolean) m7759a(Boolean.TYPE, m7760a("ipgist", str))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: c */
    public String mo7558c(String str) {
        return (String) m7759a(String.class, m7760a("gsnmdfp", str));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: d */
    public String mo7561d(String str) {
        return (String) m7759a(String.class, m7760a("gpnmfp", str));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: e */
    public boolean mo7566e(String str) {
        return ((Boolean) m7759a(Boolean.TYPE, m7760a("ckpmsi", str))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: f */
    public long mo7567f(String str) {
        return ((Long) m7759a(Long.TYPE, m7760a("gtlstactme", str))).longValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: b */
    public ResolveInfo mo7553b(Intent intent, int i11) {
        return (ResolveInfo) m7759a(ResolveInfo.class, m7760a("rsaciy", intent, Integer.valueOf(i11)));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: b */
    public Object mo7554b(boolean z11, int i11, String str, int i12) {
        return m7759a(Object.class, m7760a("gpgiffist", Boolean.valueOf(z11), Integer.valueOf(i11), str, Integer.valueOf(i12)));
    }

    /* renamed from: a */
    private <T> T m7759a(Class<T> cls, Object obj) {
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
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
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

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public boolean mo7517a() {
        return ((Boolean) m7759a(Boolean.TYPE, m7760a("cird", (Object[]) null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public String mo7513a(boolean z11) {
        return (String) m7759a(String.class, m7760a("gsimtfce", Boolean.valueOf(z11)));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public ArrayList<HashMap<String, String>> mo7514a(boolean z11, boolean z12) {
        return (ArrayList) m7759a(ArrayList.class, m7760a("giafce", Boolean.valueOf(z11), Boolean.valueOf(z12)));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public Location mo7511a(int i11, int i12, boolean z11) {
        return (Location) m7759a(Location.class, m7760a("glctn", Integer.valueOf(i11), Integer.valueOf(i12), Boolean.valueOf(z11)));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public String mo7512a(String str) {
        return (String) m7759a(String.class, m7760a("gstmpts", str));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public List<ResolveInfo> mo7516a(Intent intent, int i11) {
        return (List) m7759a(List.class, m7760a("qritsvc", intent, Integer.valueOf(i11)));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public PackageInfo mo7510a(boolean z11, int i11, String str, int i12) {
        return (PackageInfo) m7759a(PackageInfo.class, m7760a("gpgiffist", Boolean.valueOf(z11), Integer.valueOf(i11), str, Integer.valueOf(i12)));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public ApplicationInfo mo7508a(String str, int i11) {
        return (ApplicationInfo) m7759a(ApplicationInfo.class, m7760a("gtaifprm", str, Integer.valueOf(i11)));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public ApplicationInfo mo7509a(boolean z11, String str, int i11) {
        return (ApplicationInfo) m7759a(ApplicationInfo.class, m7760a("gtaifprmfce", Boolean.valueOf(z11), str, Integer.valueOf(i11)));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public List mo7515a(int i11, int i12, boolean z11, boolean z12) {
        return (List) m7759a(List.class, m7760a("gtelcmefce", Integer.valueOf(i11), Integer.valueOf(i12), Boolean.valueOf(z11), Boolean.valueOf(z12)));
    }
}
