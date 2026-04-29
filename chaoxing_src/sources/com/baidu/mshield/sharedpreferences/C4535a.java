package com.baidu.mshield.sharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p129rp.p130b.C4529a;
import com.baidu.mshield.utility.C4538a;
import com.baidu.mshield.utility.C4544g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p284n2.C6276i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.sharedpreferences.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4535a {

    /* renamed from: a */
    public static C4535a f12602a;

    /* renamed from: b */
    public SharedPreferences f12603b;

    /* renamed from: c */
    public SharedPreferences.Editor f12604c;

    /* renamed from: d */
    public SharedPreferences f12605d;

    /* renamed from: e */
    public SharedPreferences.Editor f12606e;

    /* renamed from: f */
    public SharedPreferences f12607f;

    /* renamed from: g */
    public SharedPreferences.Editor f12608g;

    /* renamed from: h */
    public Context f12609h;

    /* renamed from: i */
    public int f12610i;

    /* renamed from: j */
    public String f12611j = null;

    /* renamed from: k */
    public Map<String, SharedPreferences> f12612k = new HashMap();

    /* renamed from: a */
    public String m12146a() {
        return this.f12603b.getString("svi_wm", "");
    }

    /* renamed from: b */
    public long m12153b() {
        long j9 = this.f12603b.getLong("se_ae_fd", 0L);
        if (j9 != 0) {
            return j9;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        m12186k();
        return jCurrentTimeMillis;
    }

    /* renamed from: c */
    public long m12158c() {
        return this.f12607f.getLong("re_day_b_t", 0L);
    }

    /* renamed from: d */
    public long m12163d() {
        return this.f12607f.getLong("re_day_len", 0L);
    }

    /* renamed from: e */
    public String m12168e() {
        return this.f12605d.getString("xytk", "");
    }

    /* renamed from: f */
    public String m12171f() {
        return this.f12605d.getString("sgud", "");
    }

    /* renamed from: g */
    public int m12174g() {
        return this.f12607f.getInt("up_nu_co", 50);
    }

    /* renamed from: h */
    public int m12177h() {
        return this.f12607f.getInt("up_nu_li", 100);
    }

    /* renamed from: i */
    public void m12180i() {
        Bundle bundle = new Bundle();
        bundle.putString("operation", "querySharedHandler");
        Bundle bundleM12278a = C4544g.m12278a(this.f12609h, "CallPreferences", bundle, false, "3.5.8.0", true);
        if (bundleM12278a != null) {
            this.f12611j = bundleM12278a.getString("handle_platform");
            C4510a.m12010b("get can handle shared platform:" + this.f12611j);
        }
    }

    /* renamed from: j */
    public void m12183j() {
        this.f12604c.putLong("pu_cl_fd", System.currentTimeMillis());
        this.f12604c.commit();
    }

    /* renamed from: k */
    public void m12186k() {
        this.f12604c.putLong("se_ae_fd", System.currentTimeMillis());
        this.f12604c.commit();
    }

    /* renamed from: l */
    public void m12191l(String str) {
        this.f12606e.putString("rpmacadd", str);
        this.f12606e.commit();
    }

    /* renamed from: m */
    public void m12194m(String str) {
        this.f12606e.putString("xytk_m", str);
        this.f12606e.apply();
    }

    /* renamed from: n */
    public void m12196n(int i9) {
        this.f12608g.putInt("up_nu_co", i9);
        this.f12608g.commit();
    }

    /* renamed from: o */
    public void m12200o(String str) {
        this.f12606e.putString("sgud", str);
        this.f12606e.commit();
    }

    /* renamed from: a */
    public static synchronized C4535a m12132a(Context context) {
        if (context == null) {
            return f12602a;
        }
        if (f12602a == null) {
            f12602a = new C4535a(context);
        }
        return f12602a;
    }

    /* renamed from: A */
    public int m12133A() {
        return this.f12603b.getInt("wi_fa_pu_cl", 0);
    }

    /* renamed from: B */
    public long m12134B() {
        return this.f12607f.getLong("re_net_pu_de", 0L);
    }

    /* renamed from: C */
    public String m12135C() {
        return this.f12607f.getString("re_net_ali2_version", "");
    }

    /* renamed from: D */
    public int m12136D() {
        return this.f12607f.getInt("re_net_dy_lt", 50);
    }

    /* renamed from: E */
    public int m12137E() {
        return this.f12607f.getInt("g_r_d_d_n", 0);
    }

    /* renamed from: F */
    public int m12138F() {
        return this.f12607f.getInt("re_net_wt", 3);
    }

    /* renamed from: G */
    public long m12139G() {
        return this.f12607f.getLong("re_last_ofline_time", 0L);
    }

    /* renamed from: H */
    public int m12140H() {
        return this.f12607f.getInt("re_net_one_lt", 5);
    }

    /* renamed from: I */
    public int m12141I() {
        return this.f12607f.getInt("re_net_over", 7);
    }

    /* renamed from: J */
    public int m12142J() {
        if ("com.baidu.BaiduMap.meizu".equals(this.f12609h.getPackageName())) {
            return this.f12607f.getInt("re_net_hr", 24);
        }
        int i9 = this.f12607f.getInt("re_net_hr", 3);
        try {
            String[] strArrM12238i = C4538a.m12238i(this.f12609h);
            if (strArrM12238i.length == 2 && !TextUtils.isEmpty(strArrM12238i[0]) && !TextUtils.isEmpty(strArrM12238i[1]) && "200080".equals(strArrM12238i[0])) {
                if ("com.baidu.BaiduMap".equals(this.f12609h.getPackageName()) && i9 < 24) {
                    return 24;
                }
            }
        } catch (Throwable unused) {
        }
        return i9;
    }

    /* renamed from: K */
    public String m12143K() {
        return this.f12603b.getString("svi_n_wm", "");
    }

    /* renamed from: c */
    public SharedPreferences m12159c(String str) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            synchronized (this.f12612k) {
                try {
                    sharedPreferences = this.f12612k.get(str);
                    if (sharedPreferences == null) {
                        SharedPreferencesC4537c sharedPreferencesC4537c = new SharedPreferencesC4537c(this.f12609h, this.f12610i == 1 ? this.f12609h.getSharedPreferences(str, 0) : null, str, false, this.f12610i);
                        this.f12612k.put(str, sharedPreferencesC4537c);
                        sharedPreferences = sharedPreferencesC4537c;
                    }
                } finally {
                }
            }
            return sharedPreferences;
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return null;
        }
    }

    /* renamed from: d */
    public void m12167d(String str, String str2) {
        this.f12604c.putString("svi_n_wm", str + "-" + str2);
        this.f12604c.commit();
    }

    /* renamed from: e */
    public void m12169e(int i9) {
        this.f12604c.putInt("wi_fa_pu_cl", i9);
        this.f12604c.commit();
    }

    /* renamed from: f */
    public void m12172f(int i9) {
        this.f12608g.putInt("re_net_dy_lt", i9);
        this.f12608g.commit();
    }

    /* renamed from: g */
    public void m12176g(String str) {
        this.f12606e.putString("rpandid", str);
        this.f12606e.commit();
    }

    /* renamed from: h */
    public void m12179h(String str) {
        this.f12606e.putString("xyus", str);
        this.f12606e.commit();
    }

    /* renamed from: p */
    public List<C4529a> m12201p() {
        C4529a c4529aM12091a;
        String string = this.f12607f.getString("re_con", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : string.split("\\|\\|")) {
            if (!TextUtils.isEmpty(str) && (c4529aM12091a = C4529a.m12091a(str)) != null) {
                arrayList.add(c4529aM12091a);
            }
        }
        return arrayList;
    }

    /* renamed from: q */
    public String m12202q() {
        return this.f12605d.getString("xyusec", "");
    }

    /* renamed from: r */
    public String m12203r() {
        return this.f12605d.getString("xygls", "");
    }

    /* renamed from: s */
    public String m12204s() {
        return this.f12605d.getString("rpiiem", "");
    }

    /* renamed from: t */
    public String m12205t() {
        return this.f12607f.getString("re_a_lc", "");
    }

    /* renamed from: u */
    public String m12206u() {
        return this.f12605d.getString("rpmacadd", "");
    }

    /* renamed from: v */
    public String m12207v() {
        return this.f12605d.getString("xytk_m", "");
    }

    /* renamed from: w */
    public SharedPreferences m12208w() {
        return this.f12603b;
    }

    /* renamed from: x */
    public SharedPreferences m12209x() {
        return this.f12605d;
    }

    /* renamed from: y */
    public long m12210y() {
        long j9 = this.f12603b.getLong("pu_cl_fd", 0L);
        if (j9 != 0) {
            return j9;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        m12183j();
        return jCurrentTimeMillis;
    }

    /* renamed from: z */
    public int m12211z() {
        return this.f12603b.getInt("mo_fa_pu_cl", 0);
    }

    public C4535a(Context context) {
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        this.f12609h = context;
        this.f12610i = C4538a.m12237h(context);
        C4510a.m12010b("checking platformName:mshield_SOFIRE");
        m12180i();
        if (this.f12610i == 1) {
            sharedPreferences = context.getSharedPreferences("leroadmshieldcfg", 0);
        } else {
            sharedPreferences = null;
        }
        SharedPreferencesC4537c sharedPreferencesC4537c = new SharedPreferencesC4537c(this.f12609h, sharedPreferences, "leroadmshieldcfg", false, this.f12610i);
        this.f12603b = sharedPreferencesC4537c;
        this.f12604c = sharedPreferencesC4537c.edit();
        if (this.f12610i == 1 && TextUtils.isEmpty(this.f12611j)) {
            sharedPreferences2 = context.getSharedPreferences("leroadcfg", 0);
        } else {
            sharedPreferences2 = null;
        }
        SharedPreferencesC4537c sharedPreferencesC4537c2 = new SharedPreferencesC4537c(this.f12609h, sharedPreferences2, "leroadcfg", true, this.f12610i, this.f12611j);
        this.f12605d = sharedPreferencesC4537c2;
        this.f12606e = sharedPreferencesC4537c2.edit();
        SharedPreferencesC4537c sharedPreferencesC4537c3 = new SharedPreferencesC4537c(this.f12609h, this.f12610i == 1 ? context.getSharedPreferences("msre_po_rt", 0) : null, "msre_po_rt", false, this.f12610i);
        this.f12607f = sharedPreferencesC4537c3;
        this.f12608g = sharedPreferencesC4537c3.edit();
    }

    /* renamed from: j */
    public void m12185j(String str) {
        this.f12606e.putString("xygls", str);
        this.f12606e.commit();
    }

    /* renamed from: k */
    public void m12188k(String str) {
        this.f12606e.putString("rpiiem", str);
        this.f12606e.commit();
    }

    /* renamed from: l */
    public void m12190l(int i9) {
        this.f12608g.putInt("re_net_hr_bc", i9);
        this.f12608g.commit();
    }

    /* renamed from: m */
    public String m12192m() {
        return this.f12605d.getString("rpandid", "");
    }

    /* renamed from: n */
    public void m12197n(String str) {
        this.f12608g.putString("re_net_ali2_version", str);
        this.f12608g.commit();
    }

    /* renamed from: o */
    public void m12199o(int i9) {
        this.f12608g.putInt("up_nu_li", i9);
        this.f12608g.commit();
    }

    /* renamed from: b */
    public void m12155b(int i9) {
        this.f12604c.putInt("mo_fa_pu_ap", i9);
        this.f12604c.commit();
    }

    /* renamed from: d */
    public void m12165d(int i9) {
        this.f12604c.putInt("mo_fa_pu_cl", i9);
        this.f12604c.commit();
    }

    /* renamed from: e */
    public boolean m12170e(String str) {
        return this.f12607f.getBoolean("re_net_ins_" + str, false);
    }

    /* renamed from: f */
    public void m12173f(String str) {
        this.f12608g.putString("li_pk_s", str);
        this.f12608g.commit();
    }

    /* renamed from: g */
    public void m12175g(int i9) {
        this.f12608g.putInt("g_r_d_d_n", i9);
        this.f12608g.commit();
    }

    /* renamed from: h */
    public void m12178h(int i9) {
        this.f12608g.putInt("re_net_wt", i9);
        this.f12608g.commit();
    }

    /* renamed from: m */
    public void m12193m(int i9) {
        this.f12608g.putInt("re_net_hr", i9);
        this.f12608g.commit();
    }

    /* renamed from: j */
    public void m12184j(int i9) {
        this.f12608g.putInt("re_net_one_lt", i9);
        this.f12608g.commit();
    }

    /* renamed from: k */
    public void m12187k(int i9) {
        this.f12608g.putInt("re_net_over", i9);
        this.f12608g.commit();
    }

    /* renamed from: l */
    public int m12189l() {
        return this.f12603b.getInt("mo_ae_fa_ct", 0);
    }

    /* renamed from: n */
    public String m12195n() {
        return this.f12605d.getString("xyus", "");
    }

    /* renamed from: o */
    public String m12198o() {
        return this.f12607f.getString("re_a_cv", "");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: a */
    public Bundle m12145a(Bundle bundle) {
        String string;
        try {
            string = bundle.getString("operation");
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        if ("querySharedHandler".equals(string)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("handle_platform", "mshield");
            return bundle2;
        }
        String string2 = bundle.getString("pref_name");
        if (TextUtils.isEmpty(string2)) {
            return null;
        }
        String string3 = bundle.getString("key");
        if (TextUtils.isEmpty(string3)) {
            return null;
        }
        C4510a.m12010b("handleRemoteCall:" + string + "_" + string2 + "_" + string3);
        SharedPreferences sharedPreferencesM12144a = m12144a(string2);
        if (string.startsWith("get")) {
            String string4 = bundle.getString("defult_value");
            if (!"getString".equals(string) && TextUtils.isEmpty(string4)) {
                return null;
            }
            C4510a.m12010b("handleRemoteCall get:" + string + "_defValue=" + string4);
            if (sharedPreferencesM12144a == null) {
                return null;
            }
            Bundle bundle3 = new Bundle();
            switch (string.hashCode()) {
                case -1249359687:
                    if (string.equals("getInt")) {
                        bundle3.putInt(C6276i.f19320c, sharedPreferencesM12144a.getInt(string3, Integer.parseInt(string4)));
                    }
                    return bundle3;
                case -75354382:
                    if (string.equals("getLong")) {
                        bundle3.putLong(C6276i.f19320c, sharedPreferencesM12144a.getLong(string3, Long.parseLong(string4)));
                        return bundle3;
                    }
                    return bundle3;
                case 804029191:
                    if (string.equals("getString")) {
                        bundle3.putString(C6276i.f19320c, sharedPreferencesM12144a.getString(string3, string4));
                        return bundle3;
                    }
                    return bundle3;
                case 1101572082:
                    if (string.equals("getBoolean")) {
                        bundle3.putBoolean(C6276i.f19320c, sharedPreferencesM12144a.getBoolean(string3, Boolean.parseBoolean(string4)));
                        return bundle3;
                    }
                    return bundle3;
                case 1953351846:
                    if (string.equals("getFloat")) {
                        bundle3.putFloat(C6276i.f19320c, sharedPreferencesM12144a.getFloat(string3, Float.parseFloat(string4)));
                        return bundle3;
                    }
                    return bundle3;
                default:
                    return bundle3;
            }
        }
        if (string.startsWith("put")) {
            SharedPreferences.Editor editorEdit = sharedPreferencesM12144a.edit();
            C4510a.m12010b("handleRemoteCall put:" + string);
            switch (string.hashCode()) {
                case -976920992:
                    if (string.equals("putInt")) {
                        editorEdit.putInt(string3, bundle.getInt("value"));
                        break;
                    }
                    break;
                case -462997504:
                    if (string.equals("putString")) {
                        editorEdit.putString(string3, bundle.getString("value"));
                        break;
                    }
                    break;
                case -219689429:
                    if (string.equals("putLong")) {
                        editorEdit.putLong(string3, bundle.getLong("value"));
                        break;
                    }
                    break;
                case 478450201:
                    if (string.equals("putBoolean")) {
                        editorEdit.putBoolean(string3, bundle.getBoolean("value"));
                        break;
                    }
                    break;
                case 1773932685:
                    if (string.equals("putFloat")) {
                        editorEdit.putFloat(string3, bundle.getFloat("value"));
                        break;
                    }
                    break;
            }
            editorEdit.apply();
        }
        return null;
    }

    /* renamed from: b */
    public void m12156b(long j9) {
        this.f12608g.putLong("re_last_ofline_time", j9);
        this.f12608g.commit();
    }

    /* renamed from: d */
    public String m12164d(String str) {
        return this.f12607f.getString("re_net_ali2_" + str, "");
    }

    /* renamed from: i */
    public void m12181i(int i9) {
        this.f12608g.putInt("re_net_ty", i9);
        this.f12608g.commit();
    }

    /* renamed from: d */
    public void m12166d(long j9) {
        this.f12608g.putLong("re_day_len", j9);
        this.f12608g.commit();
    }

    /* renamed from: b */
    public String m12154b(String str) {
        return this.f12607f.getString("al_da" + str, "");
    }

    /* renamed from: i */
    public void m12182i(String str) {
        this.f12606e.putString("xyusec", str);
        this.f12606e.commit();
    }

    /* renamed from: b */
    public void m12157b(String str, String str2) {
        this.f12608g.putString("in_da" + str, str2);
        this.f12608g.commit();
    }

    /* renamed from: c */
    public void m12160c(int i9) {
        this.f12604c.putInt("wi_fa_pu_ap", i9);
        this.f12604c.commit();
    }

    /* renamed from: c */
    public void m12162c(String str, String str2) {
        this.f12608g.putString("re_net_ali2_" + str, str2);
        this.f12608g.commit();
    }

    /* renamed from: c */
    public void m12161c(long j9) {
        this.f12608g.putLong("re_day_b_t", j9);
        this.f12608g.commit();
    }

    /* renamed from: a */
    public final SharedPreferences m12144a(String str) {
        if (str.equals("leroadmshieldcfg")) {
            return this.f12603b;
        }
        if (str.equals("leroadcfg")) {
            return this.f12605d;
        }
        if (str.equals("msre_po_rt")) {
            return this.f12607f;
        }
        return m12159c(str);
    }

    /* renamed from: a */
    public void m12147a(int i9) {
        this.f12604c.putInt("mo_ae_fa_ct", i9);
        this.f12604c.commit();
    }

    /* renamed from: a */
    public void m12149a(C4529a c4529a) {
        if (c4529a == null) {
            return;
        }
        String string = this.f12607f.getString("re_con", "");
        this.f12608g.putString("re_con", string + "||" + C4529a.m12092a(c4529a));
        this.f12608g.commit();
    }

    /* renamed from: a */
    public void m12152a(List<C4529a> list, C4529a c4529a) {
        int iIndexOf;
        C4529a c4529a2;
        if (c4529a == null || list == null || (iIndexOf = list.indexOf(c4529a)) == -1 || (c4529a2 = list.get(iIndexOf)) == null) {
            return;
        }
        this.f12608g.putString("re_con", this.f12607f.getString("re_con", "").replace(C4529a.m12092a(c4529a2), C4529a.m12092a(c4529a)));
        this.f12608g.commit();
    }

    /* renamed from: a */
    public void m12151a(String str, boolean z9) {
        this.f12608g.putBoolean("re_net_ins_" + str, z9);
        this.f12608g.commit();
    }

    /* renamed from: a */
    public void m12148a(long j9) {
        this.f12608g.putLong("re_net_pu_de", j9);
        this.f12608g.commit();
    }

    /* renamed from: a */
    public void m12150a(String str, String str2) {
        this.f12608g.putString("al_da" + str, str2);
        this.f12608g.commit();
    }
}
