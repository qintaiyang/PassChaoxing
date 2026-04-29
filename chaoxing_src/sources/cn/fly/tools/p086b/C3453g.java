package cn.fly.tools.p086b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.location.Location;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p087c.C3464a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* renamed from: cn.fly.tools.b.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3453g implements InterfaceC3447a {

    /* renamed from: a */
    private Context f5683a;

    /* renamed from: a */
    private <T> T m7761a(Class<T> cls, Object obj) {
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
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
        return tCast == null ? cls == cls9 ? (T) Boolean.FALSE : cls == cls8 ? (T) (-1) : cls == cls7 ? (T) (byte) 0 : cls == cls6 ? (T) (char) 0 : cls == cls5 ? (T) (short) 0 : cls == cls4 ? (T) 0L : cls == cls3 ? (T) Float.valueOf(0.0f) : cls == cls2 ? (T) Double.valueOf(0.0d) : tCast : tCast;
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: b */
    public boolean mo7556b() {
        return ((Boolean) m7761a(Boolean.TYPE, C3464a.m7913a("cx", null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: c */
    public boolean mo7560c() {
        return ((Boolean) m7761a(Boolean.TYPE, C3464a.m7913a("ckpd", null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: d */
    public boolean mo7563d() {
        return ((Boolean) m7761a(Boolean.TYPE, C3464a.m7913a("degb", null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: e */
    public boolean mo7565e() {
        return ((Boolean) m7761a(Boolean.TYPE, C3464a.m7913a("vnmt", null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: f */
    public boolean mo7569f() {
        return ((Boolean) m7761a(Boolean.TYPE, C3464a.m7913a("ckua", null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: g */
    public boolean mo7571g() {
        return ((Boolean) m7761a(Boolean.TYPE, C3464a.m7913a("dvenbl", null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: h */
    public boolean mo7573h() {
        return ((Boolean) m7761a(Boolean.TYPE, C3464a.m7913a("ubenbl", null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: i */
    public boolean mo7575i() {
        return ((Boolean) m7761a(Boolean.TYPE, C3464a.m7913a("iwpxy", null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: j */
    public String mo7576j() {
        return (String) m7761a(String.class, C3464a.m7913a("gavti", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: k */
    public String mo7578k() {
        return (String) m7761a(String.class, C3464a.m7913a("gmivsn", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: l */
    public String mo7580l() {
        return (String) m7761a(String.class, C3464a.m7913a("gmivsnfly", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: v */
    public HashMap<String, Object> mo7591v() {
        return mo7570g(false);
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: A */
    public String mo7482A() {
        return (String) m7761a(String.class, C3464a.m7913a("golgu", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: B */
    public String mo7483B() {
        return (String) m7761a(String.class, C3464a.m7913a("gocnty", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: C */
    public HashMap<String, Object> mo7484C() {
        return (HashMap) m7761a(HashMap.class, C3464a.m7913a("gcuin", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: D */
    public String mo7485D() {
        return (String) m7761a(String.class, C3464a.m7913a("gabis", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: E */
    public ArrayList<ArrayList<String>> mo7486E() {
        return (ArrayList) m7761a(ArrayList.class, C3464a.m7913a("gtydvin", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: F */
    public String mo7487F() {
        return (String) m7761a(String.class, C3464a.m7913a("gqmkn", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: G */
    public HashMap<String, HashMap<String, Long>> mo7488G() {
        return (HashMap) m7761a(HashMap.class, C3464a.m7913a("gszin", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: H */
    public HashMap<String, Long> mo7489H() {
        return (HashMap) m7761a(HashMap.class, C3464a.m7913a("gmrin", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: I */
    public String mo7490I() {
        return (String) m7761a(String.class, C3464a.m7913a("galgu", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: J */
    public String mo7491J() {
        return (String) m7761a(String.class, C3464a.m7913a("gscsz", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: K */
    public String mo7492K() {
        return (String) m7761a(String.class, C3464a.m7913a("gnktpfs", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: L */
    public String mo7493L() {
        return (String) m7761a(String.class, C3464a.m7913a("gdtlnktpfs", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: M */
    public int mo7494M() {
        return ((Integer) m7761a(Integer.TYPE, C3464a.m7913a("gdntp", null))).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: N */
    public int mo7495N() {
        return ((Integer) m7761a(Integer.TYPE, C3464a.m7913a("gdntpstr", null))).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: O */
    public String mo7496O() {
        return (String) m7761a(String.class, C3464a.m7913a("gtmne", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: P */
    public String mo7497P() {
        return (String) m7761a(String.class, C3464a.m7913a("gflv", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: Q */
    public String mo7498Q() {
        return (String) m7761a(String.class, C3464a.m7913a("gbsbd", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: R */
    public String mo7499R() {
        return (String) m7761a(String.class, C3464a.m7913a("gbfspy", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: S */
    public String mo7500S() {
        return (String) m7761a(String.class, C3464a.m7913a("gbplfo", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: T */
    public String mo7501T() {
        return (String) m7761a(String.class, C3464a.m7913a("giads", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: U */
    public String mo7502U() {
        return (String) m7761a(String.class, C3464a.m7913a("giadsstr", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: V */
    public ArrayList<HashMap<String, String>> mo7503V() {
        return (ArrayList) m7761a(ArrayList.class, C3464a.m7913a("gal", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: W */
    public ArrayList<HashMap<String, String>> mo7504W() {
        return (ArrayList) m7761a(ArrayList.class, C3464a.m7913a("gsl", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: X */
    public String mo7505X() {
        return (String) m7761a(String.class, C3464a.m7913a("gdvk", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: Y */
    public String mo7506Y() {
        return (String) m7761a(String.class, C3464a.m7913a("gscpt", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: Z */
    public String mo7507Z() {
        return (String) m7761a(String.class, C3464a.m7913a("gsnmd", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aA */
    public int mo7518aA() {
        return ((Integer) m7761a(Integer.TYPE, C3464a.m7913a("gthmpmst", null))).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aB */
    public int mo7519aB() {
        return ((Integer) m7761a(Integer.TYPE, C3464a.m7913a("gthmepmst", null))).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aC */
    public String mo7520aC() {
        return (String) m7761a(String.class, C3464a.m7913a("gtinnerlangmt", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aD */
    public int mo7521aD() {
        return ((Integer) m7761a(Integer.TYPE, C3464a.m7913a("gtgramgendt", null))).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aE */
    public boolean mo7522aE() {
        return ((Boolean) m7761a(Boolean.TYPE, C3464a.m7913a("ctedebbing", null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aF */
    public ArrayList<HashMap<String, Object>> mo7523aF() {
        return (ArrayList) m7761a(ArrayList.class, C3464a.m7913a("gteacifo", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aG */
    public boolean mo7524aG() {
        return ((Boolean) m7761a(Boolean.TYPE, C3464a.m7913a("gpsavlb", null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aH */
    public boolean mo7525aH() {
        return ((Boolean) m7761a(Boolean.TYPE, C3464a.m7913a("isaut", null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aI */
    public String mo7526aI() {
        return (String) m7761a(String.class, C3464a.m7913a("gtscrpch", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aa */
    public String mo7527aa() {
        return (String) m7761a(String.class, C3464a.m7913a("gpgnm", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ab */
    public String mo7528ab() {
        return (String) m7761a(String.class, C3464a.m7913a("gpnmmt", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ac */
    public int mo7529ac() {
        return ((Integer) m7761a(Integer.TYPE, C3464a.m7913a("gpvsnm", null))).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ad */
    public String mo7530ad() {
        return (String) m7761a(String.class, C3464a.m7913a("gpvsme", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ae */
    public boolean mo7531ae() {
        return ((Boolean) m7761a(Boolean.TYPE, C3464a.m7913a("cinmnps", null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: af */
    public String mo7532af() {
        return (String) m7761a(String.class, C3464a.m7913a("gcrtpcnm", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ag */
    public boolean mo7533ag() {
        return ((Boolean) m7761a(Boolean.TYPE, C3464a.m7913a("ciafgd", null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ah */
    public Context mo7534ah() {
        return (Context) m7761a(Context.class, C3464a.m7913a("gaplcn", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ai */
    public String mo7535ai() {
        return (String) m7761a(String.class, C3464a.m7913a("gdvda", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aj */
    public String mo7536aj() {
        return (String) m7761a(String.class, C3464a.m7913a("gdvdtnas", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ak */
    public long mo7537ak() {
        return ((Long) m7761a(Long.TYPE, C3464a.m7913a("galtut", null))).longValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: al */
    public String mo7538al() {
        return (String) m7761a(String.class, C3464a.m7913a("gdvme", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: am */
    public String mo7539am() {
        return (String) m7761a(String.class, C3464a.m7913a("gcrup", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: an */
    public String mo7540an() {
        return (String) m7761a(String.class, C3464a.m7913a("gcifm", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ao */
    public String mo7541ao() {
        return (String) m7761a(String.class, C3464a.m7913a("godm", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ap */
    public String mo7542ap() {
        return (String) m7761a(String.class, C3464a.m7913a("godhm", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aq */
    public HashMap<String, Object> mo7543aq() {
        return (HashMap) m7761a(HashMap.class, C3464a.m7913a("galdm", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ar */
    public ApplicationInfo mo7544ar() {
        return (ApplicationInfo) m7761a(ApplicationInfo.class, C3464a.m7913a("gtaif", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: as */
    public ArrayList<HashMap<String, Object>> mo7545as() {
        return (ArrayList) m7761a(ArrayList.class, C3464a.m7913a("gtaifok", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: at */
    public String mo7546at() {
        return (String) m7761a(String.class, C3464a.m7913a("gtdrd", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: au */
    public long mo7547au() {
        return ((Long) m7761a(Long.TYPE, C3464a.m7913a("gtbdt", null))).longValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: av */
    public double mo7548av() {
        return ((Double) m7761a(Double.TYPE, C3464a.m7913a("gtscnin", null))).doubleValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: aw */
    public int mo7549aw() {
        return ((Integer) m7761a(Integer.TYPE, C3464a.m7913a("gtscnppi", null))).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ax */
    public boolean mo7550ax() {
        return ((Boolean) m7761a(Boolean.TYPE, C3464a.m7913a("ishmos", null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: ay */
    public String mo7551ay() {
        return (String) m7761a(String.class, C3464a.m7913a("gthmosv", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: az */
    public String mo7552az() {
        return (String) m7761a(String.class, C3464a.m7913a("gthmosdtlv", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: b */
    public String mo7555b(boolean z11) {
        return (String) m7761a(String.class, C3464a.m7913a("gbsifce", new ArrayList(Arrays.asList(Boolean.valueOf(z11)))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: c */
    public String mo7559c(boolean z11) {
        return (String) m7761a(String.class, C3464a.m7913a("gcriefce", new ArrayList(Arrays.asList(Boolean.valueOf(z11)))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: d */
    public String mo7562d(boolean z11) {
        return (String) m7761a(String.class, C3464a.m7913a("gcriefcestr", new ArrayList(Arrays.asList(Boolean.valueOf(z11)))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: e */
    public String mo7564e(boolean z11) {
        return (String) m7761a(String.class, C3464a.m7913a("gcrnmfce", new ArrayList(Arrays.asList(Boolean.valueOf(z11)))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: f */
    public String mo7568f(boolean z11) {
        return (String) m7761a(String.class, C3464a.m7913a("gcrnmfcestr", new ArrayList(Arrays.asList(Boolean.valueOf(z11)))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: g */
    public HashMap<String, Object> mo7570g(boolean z11) {
        return (HashMap) m7761a(HashMap.class, C3464a.m7913a("wmcwifce", new ArrayList(Arrays.asList(Boolean.valueOf(z11)))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: h */
    public String mo7572h(boolean z11) {
        return (String) m7761a(String.class, C3464a.m7913a("gneypfce", new ArrayList(Arrays.asList(Boolean.valueOf(z11)))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: i */
    public String mo7574i(boolean z11) {
        return (String) m7761a(String.class, C3464a.m7913a("gneypnw", new ArrayList(Arrays.asList(Boolean.valueOf(z11)))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: j */
    public boolean mo7577j(boolean z11) {
        return ((Boolean) m7761a(Boolean.TYPE, C3464a.m7913a("cknavblfc", new ArrayList(Arrays.asList(Boolean.valueOf(z11)))))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: k */
    public String mo7579k(boolean z11) {
        return (String) m7761a(String.class, C3464a.m7913a("gdvkfc", new ArrayList(Arrays.asList(Boolean.valueOf(z11)))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: l */
    public String mo7581l(boolean z11) {
        return (String) m7761a(String.class, C3464a.m7913a("gtdm", new ArrayList(Arrays.asList(Boolean.valueOf(z11)))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: m */
    public String mo7582m() {
        return (String) m7761a(String.class, C3464a.m7913a("bgmdl", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: n */
    public String mo7583n() {
        return (String) m7761a(String.class, C3464a.m7913a("bgmdlfly", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: o */
    public String mo7584o() {
        return (String) m7761a(String.class, C3464a.m7913a("gmnft", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: p */
    public String mo7585p() {
        return (String) m7761a(String.class, C3464a.m7913a("gmnftfly", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: q */
    public String mo7586q() {
        return (String) m7761a(String.class, C3464a.m7913a("gbrd", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: r */
    public String mo7587r() {
        return (String) m7761a(String.class, C3464a.m7913a("gbrdfly", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: s */
    public String mo7588s() {
        return (String) m7761a(String.class, C3464a.m7913a("gdvtp", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: t */
    public Object mo7589t() {
        return m7761a(Object.class, C3464a.m7913a("gtecloc", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: u */
    public ArrayList<HashMap<String, Object>> mo7590u() {
        return (ArrayList) m7761a(ArrayList.class, C3464a.m7913a("gnbclin", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: w */
    public int mo7592w() {
        return ((Integer) m7761a(Integer.TYPE, C3464a.m7913a("govsit", null))).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: x */
    public int mo7593x() {
        return ((Integer) m7761a(Integer.TYPE, C3464a.m7913a("govsitfly", null))).intValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: y */
    public String mo7594y() {
        return (String) m7761a(String.class, C3464a.m7913a("govsnm", null));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: z */
    public String mo7595z() {
        return (String) m7761a(String.class, C3464a.m7913a("govsnmfly", null));
    }

    public C3453g(Context context) {
        this.f5683a = context;
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: b */
    public boolean mo7557b(String str) {
        return ((Boolean) m7761a(Boolean.TYPE, C3464a.m7913a("ipgist", new ArrayList(Arrays.asList(str))))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: c */
    public String mo7558c(String str) {
        return (String) m7761a(String.class, C3464a.m7913a("gsnmdfp", new ArrayList(Arrays.asList(str))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: d */
    public String mo7561d(String str) {
        return (String) m7761a(String.class, C3464a.m7913a("gpnmfp", new ArrayList(Arrays.asList(str))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: e */
    public boolean mo7566e(String str) {
        return ((Boolean) m7761a(Boolean.TYPE, C3464a.m7913a("ckpmsi", new ArrayList(Arrays.asList(str))))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: f */
    public long mo7567f(String str) {
        return ((Long) m7761a(Long.TYPE, C3464a.m7913a("gtlstactme", new ArrayList(Arrays.asList(str))))).longValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: b */
    public ResolveInfo mo7553b(Intent intent, int i11) {
        return (ResolveInfo) m7761a(ResolveInfo.class, C3464a.m7913a("rsaciy", new ArrayList(Arrays.asList(intent, Integer.valueOf(i11)))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: b */
    public Object mo7554b(boolean z11, int i11, String str, int i12) {
        return m7761a(PackageInfo.class, C3464a.m7913a("gmpfis", new ArrayList(Arrays.asList(Boolean.valueOf(z11), Integer.valueOf(i11), str, Integer.valueOf(i12)))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public boolean mo7517a() {
        return ((Boolean) m7761a(Boolean.TYPE, C3464a.m7913a("cird", null))).booleanValue();
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public String mo7513a(boolean z11) {
        return (String) m7761a(String.class, C3464a.m7913a("gsimtfce", new ArrayList(Arrays.asList(Boolean.valueOf(z11)))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public ArrayList<HashMap<String, String>> mo7514a(boolean z11, boolean z12) {
        return (ArrayList) m7761a(ArrayList.class, C3464a.m7913a("giafce", new ArrayList(Arrays.asList(Boolean.valueOf(z11), Boolean.valueOf(z12)))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public Location mo7511a(int i11, int i12, boolean z11) {
        return (Location) m7761a(Location.class, C3464a.m7913a("glctn", new ArrayList(Arrays.asList(Integer.valueOf(i11), Integer.valueOf(i12), Boolean.valueOf(z11)))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public String mo7512a(String str) {
        return (String) m7761a(String.class, C3464a.m7913a("gstmpts", new ArrayList(Arrays.asList(str))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public List<ResolveInfo> mo7516a(Intent intent, int i11) {
        return (List) m7761a(List.class, C3464a.m7913a("qritsvc", new ArrayList(Arrays.asList(intent, Integer.valueOf(i11)))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public PackageInfo mo7510a(boolean z11, int i11, String str, int i12) {
        return (PackageInfo) m7761a(PackageInfo.class, C3464a.m7913a("gpgiffist", new ArrayList(Arrays.asList(Boolean.valueOf(z11), Integer.valueOf(i11), str, Integer.valueOf(i12)))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public ApplicationInfo mo7508a(String str, int i11) {
        return (ApplicationInfo) m7761a(ApplicationInfo.class, C3464a.m7913a("gtaifprm", new ArrayList(Arrays.asList(str, Integer.valueOf(i11)))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public ApplicationInfo mo7509a(boolean z11, String str, int i11) {
        return (ApplicationInfo) m7761a(ApplicationInfo.class, C3464a.m7913a("gtaifprmfce", new ArrayList(Arrays.asList(Boolean.valueOf(z11), str, Integer.valueOf(i11)))));
    }

    @Override // cn.fly.tools.p086b.InterfaceC3447a
    /* renamed from: a */
    public List mo7515a(int i11, int i12, boolean z11, boolean z12) {
        return (List) m7761a(List.class, C3464a.m7913a("gtelcmefce", new ArrayList(Arrays.asList(Integer.valueOf(i11), Integer.valueOf(i12), Boolean.valueOf(z11), Boolean.valueOf(z12)))));
    }
}
