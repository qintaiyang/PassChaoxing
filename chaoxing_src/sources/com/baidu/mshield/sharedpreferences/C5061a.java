package com.baidu.mshield.sharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p162rp.p163b.C5055a;
import com.baidu.mshield.utility.C5064a;
import com.baidu.mshield.utility.C5070g;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.sharedpreferences.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5061a {

    /* renamed from: a */
    public static C5061a f14329a;

    /* renamed from: b */
    public SharedPreferences f14330b;

    /* renamed from: c */
    public SharedPreferences.Editor f14331c;

    /* renamed from: d */
    public SharedPreferences f14332d;

    /* renamed from: e */
    public SharedPreferences.Editor f14333e;

    /* renamed from: f */
    public SharedPreferences f14334f;

    /* renamed from: g */
    public SharedPreferences.Editor f14335g;

    /* renamed from: h */
    public Context f14336h;

    /* renamed from: i */
    public int f14337i;

    /* renamed from: j */
    public String f14338j = null;

    /* renamed from: k */
    public Map<String, SharedPreferences> f14339k = new HashMap();

    /* renamed from: a */
    public String m15427a() {
        return this.f14330b.getString("svi_wm", "");
    }

    /* renamed from: b */
    public long m15434b() {
        long j11 = this.f14330b.getLong("se_ae_fd", 0L);
        if (j11 != 0) {
            return j11;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        m15467k();
        return jCurrentTimeMillis;
    }

    /* renamed from: c */
    public long m15439c() {
        return this.f14334f.getLong("re_day_b_t", 0L);
    }

    /* renamed from: d */
    public long m15444d() {
        return this.f14334f.getLong("re_day_len", 0L);
    }

    /* renamed from: e */
    public String m15449e() {
        return this.f14332d.getString("xytk", "");
    }

    /* renamed from: f */
    public String m15452f() {
        return this.f14332d.getString("sgud", "");
    }

    /* renamed from: g */
    public int m15455g() {
        return this.f14334f.getInt("up_nu_co", 50);
    }

    /* renamed from: h */
    public int m15458h() {
        return this.f14334f.getInt("up_nu_li", 100);
    }

    /* renamed from: i */
    public void m15461i() {
        Bundle bundle = new Bundle();
        bundle.putString("operation", "querySharedHandler");
        Bundle bundleM15559a = C5070g.m15559a(this.f14336h, "CallPreferences", bundle, false, "3.5.8.0", true);
        if (bundleM15559a != null) {
            this.f14338j = bundleM15559a.getString("handle_platform");
            C5036a.m15291b("get can handle shared platform:" + this.f14338j);
        }
    }

    /* renamed from: j */
    public void m15464j() {
        this.f14331c.putLong("pu_cl_fd", System.currentTimeMillis());
        this.f14331c.commit();
    }

    /* renamed from: k */
    public void m15467k() {
        this.f14331c.putLong("se_ae_fd", System.currentTimeMillis());
        this.f14331c.commit();
    }

    /* renamed from: l */
    public void m15472l(String str) {
        this.f14333e.putString("rpmacadd", str);
        this.f14333e.commit();
    }

    /* renamed from: m */
    public void m15475m(String str) {
        this.f14333e.putString("xytk_m", str);
        this.f14333e.apply();
    }

    /* renamed from: n */
    public void m15477n(int i11) {
        this.f14335g.putInt("up_nu_co", i11);
        this.f14335g.commit();
    }

    /* renamed from: o */
    public void m15481o(String str) {
        this.f14333e.putString("sgud", str);
        this.f14333e.commit();
    }

    /* renamed from: a */
    public static synchronized C5061a m15413a(Context context) {
        if (context == null) {
            return f14329a;
        }
        if (f14329a == null) {
            f14329a = new C5061a(context);
        }
        return f14329a;
    }

    /* renamed from: A */
    public int m15414A() {
        return this.f14330b.getInt("wi_fa_pu_cl", 0);
    }

    /* renamed from: B */
    public long m15415B() {
        return this.f14334f.getLong("re_net_pu_de", 0L);
    }

    /* renamed from: C */
    public String m15416C() {
        return this.f14334f.getString("re_net_ali2_version", "");
    }

    /* renamed from: D */
    public int m15417D() {
        return this.f14334f.getInt("re_net_dy_lt", 50);
    }

    /* renamed from: E */
    public int m15418E() {
        return this.f14334f.getInt("g_r_d_d_n", 0);
    }

    /* renamed from: F */
    public int m15419F() {
        return this.f14334f.getInt("re_net_wt", 3);
    }

    /* renamed from: G */
    public long m15420G() {
        return this.f14334f.getLong("re_last_ofline_time", 0L);
    }

    /* renamed from: H */
    public int m15421H() {
        return this.f14334f.getInt("re_net_one_lt", 5);
    }

    /* renamed from: I */
    public int m15422I() {
        return this.f14334f.getInt("re_net_over", 7);
    }

    /* renamed from: J */
    public int m15423J() {
        if ("com.baidu.BaiduMap.meizu".equals(this.f14336h.getPackageName())) {
            return this.f14334f.getInt("re_net_hr", 24);
        }
        int i11 = this.f14334f.getInt("re_net_hr", 3);
        try {
            String[] strArrM15519i = C5064a.m15519i(this.f14336h);
            if (strArrM15519i.length == 2 && !TextUtils.isEmpty(strArrM15519i[0]) && !TextUtils.isEmpty(strArrM15519i[1]) && "200080".equals(strArrM15519i[0])) {
                if ("com.baidu.BaiduMap".equals(this.f14336h.getPackageName()) && i11 < 24) {
                    return 24;
                }
            }
        } catch (Throwable unused) {
        }
        return i11;
    }

    /* renamed from: K */
    public String m15424K() {
        return this.f14330b.getString("svi_n_wm", "");
    }

    /* renamed from: c */
    public SharedPreferences m15440c(String str) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            synchronized (this.f14339k) {
                try {
                    sharedPreferences = this.f14339k.get(str);
                    if (sharedPreferences == null) {
                        SharedPreferencesC5063c sharedPreferencesC5063c = new SharedPreferencesC5063c(this.f14336h, this.f14337i == 1 ? this.f14336h.getSharedPreferences(str, 0) : null, str, false, this.f14337i);
                        this.f14339k.put(str, sharedPreferencesC5063c);
                        sharedPreferences = sharedPreferencesC5063c;
                    }
                } finally {
                }
            }
            return sharedPreferences;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return null;
        }
    }

    /* renamed from: d */
    public void m15448d(String str, String str2) {
        this.f14331c.putString("svi_n_wm", str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str2);
        this.f14331c.commit();
    }

    /* renamed from: e */
    public void m15450e(int i11) {
        this.f14331c.putInt("wi_fa_pu_cl", i11);
        this.f14331c.commit();
    }

    /* renamed from: f */
    public void m15453f(int i11) {
        this.f14335g.putInt("re_net_dy_lt", i11);
        this.f14335g.commit();
    }

    /* renamed from: g */
    public void m15457g(String str) {
        this.f14333e.putString("rpandid", str);
        this.f14333e.commit();
    }

    /* renamed from: h */
    public void m15460h(String str) {
        this.f14333e.putString("xyus", str);
        this.f14333e.commit();
    }

    /* renamed from: p */
    public List<C5055a> m15482p() {
        C5055a c5055aM15372a;
        String string = this.f14334f.getString("re_con", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : string.split("\\|\\|")) {
            if (!TextUtils.isEmpty(str) && (c5055aM15372a = C5055a.m15372a(str)) != null) {
                arrayList.add(c5055aM15372a);
            }
        }
        return arrayList;
    }

    /* renamed from: q */
    public String m15483q() {
        return this.f14332d.getString("xyusec", "");
    }

    /* renamed from: r */
    public String m15484r() {
        return this.f14332d.getString("xygls", "");
    }

    /* renamed from: s */
    public String m15485s() {
        return this.f14332d.getString("rpiiem", "");
    }

    /* renamed from: t */
    public String m15486t() {
        return this.f14334f.getString("re_a_lc", "");
    }

    /* renamed from: u */
    public String m15487u() {
        return this.f14332d.getString("rpmacadd", "");
    }

    /* renamed from: v */
    public String m15488v() {
        return this.f14332d.getString("xytk_m", "");
    }

    /* renamed from: w */
    public SharedPreferences m15489w() {
        return this.f14330b;
    }

    /* renamed from: x */
    public SharedPreferences m15490x() {
        return this.f14332d;
    }

    /* renamed from: y */
    public long m15491y() {
        long j11 = this.f14330b.getLong("pu_cl_fd", 0L);
        if (j11 != 0) {
            return j11;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        m15464j();
        return jCurrentTimeMillis;
    }

    /* renamed from: z */
    public int m15492z() {
        return this.f14330b.getInt("mo_fa_pu_cl", 0);
    }

    public C5061a(Context context) {
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        this.f14336h = context;
        this.f14337i = C5064a.m15518h(context);
        C5036a.m15291b("checking platformName:mshield_SOFIRE");
        m15461i();
        if (this.f14337i == 1) {
            sharedPreferences = context.getSharedPreferences("leroadmshieldcfg", 0);
        } else {
            sharedPreferences = null;
        }
        SharedPreferencesC5063c sharedPreferencesC5063c = new SharedPreferencesC5063c(this.f14336h, sharedPreferences, "leroadmshieldcfg", false, this.f14337i);
        this.f14330b = sharedPreferencesC5063c;
        this.f14331c = sharedPreferencesC5063c.edit();
        if (this.f14337i == 1 && TextUtils.isEmpty(this.f14338j)) {
            sharedPreferences2 = context.getSharedPreferences("leroadcfg", 0);
        } else {
            sharedPreferences2 = null;
        }
        SharedPreferencesC5063c sharedPreferencesC5063c2 = new SharedPreferencesC5063c(this.f14336h, sharedPreferences2, "leroadcfg", true, this.f14337i, this.f14338j);
        this.f14332d = sharedPreferencesC5063c2;
        this.f14333e = sharedPreferencesC5063c2.edit();
        SharedPreferencesC5063c sharedPreferencesC5063c3 = new SharedPreferencesC5063c(this.f14336h, this.f14337i == 1 ? context.getSharedPreferences("msre_po_rt", 0) : null, "msre_po_rt", false, this.f14337i);
        this.f14334f = sharedPreferencesC5063c3;
        this.f14335g = sharedPreferencesC5063c3.edit();
    }

    /* renamed from: j */
    public void m15466j(String str) {
        this.f14333e.putString("xygls", str);
        this.f14333e.commit();
    }

    /* renamed from: k */
    public void m15469k(String str) {
        this.f14333e.putString("rpiiem", str);
        this.f14333e.commit();
    }

    /* renamed from: l */
    public void m15471l(int i11) {
        this.f14335g.putInt("re_net_hr_bc", i11);
        this.f14335g.commit();
    }

    /* renamed from: m */
    public String m15473m() {
        return this.f14332d.getString("rpandid", "");
    }

    /* renamed from: n */
    public void m15478n(String str) {
        this.f14335g.putString("re_net_ali2_version", str);
        this.f14335g.commit();
    }

    /* renamed from: o */
    public void m15480o(int i11) {
        this.f14335g.putInt("up_nu_li", i11);
        this.f14335g.commit();
    }

    /* renamed from: b */
    public void m15436b(int i11) {
        this.f14331c.putInt("mo_fa_pu_ap", i11);
        this.f14331c.commit();
    }

    /* renamed from: d */
    public void m15446d(int i11) {
        this.f14331c.putInt("mo_fa_pu_cl", i11);
        this.f14331c.commit();
    }

    /* renamed from: e */
    public boolean m15451e(String str) {
        return this.f14334f.getBoolean("re_net_ins_" + str, false);
    }

    /* renamed from: f */
    public void m15454f(String str) {
        this.f14335g.putString("li_pk_s", str);
        this.f14335g.commit();
    }

    /* renamed from: g */
    public void m15456g(int i11) {
        this.f14335g.putInt("g_r_d_d_n", i11);
        this.f14335g.commit();
    }

    /* renamed from: h */
    public void m15459h(int i11) {
        this.f14335g.putInt("re_net_wt", i11);
        this.f14335g.commit();
    }

    /* renamed from: m */
    public void m15474m(int i11) {
        this.f14335g.putInt("re_net_hr", i11);
        this.f14335g.commit();
    }

    /* renamed from: j */
    public void m15465j(int i11) {
        this.f14335g.putInt("re_net_one_lt", i11);
        this.f14335g.commit();
    }

    /* renamed from: k */
    public void m15468k(int i11) {
        this.f14335g.putInt("re_net_over", i11);
        this.f14335g.commit();
    }

    /* renamed from: l */
    public int m15470l() {
        return this.f14330b.getInt("mo_ae_fa_ct", 0);
    }

    /* renamed from: n */
    public String m15476n() {
        return this.f14332d.getString("xyus", "");
    }

    /* renamed from: o */
    public String m15479o() {
        return this.f14334f.getString("re_a_cv", "");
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
    public Bundle m15426a(Bundle bundle) {
        String string;
        try {
            string = bundle.getString("operation");
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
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
        C5036a.m15291b("handleRemoteCall:" + string + "_" + string2 + "_" + string3);
        SharedPreferences sharedPreferencesM15425a = m15425a(string2);
        if (string.startsWith(C40592d.f148095f)) {
            String string4 = bundle.getString("defult_value");
            if (!"getString".equals(string) && TextUtils.isEmpty(string4)) {
                return null;
            }
            C5036a.m15291b("handleRemoteCall get:" + string + "_defValue=" + string4);
            if (sharedPreferencesM15425a == null) {
                return null;
            }
            Bundle bundle3 = new Bundle();
            switch (string.hashCode()) {
                case -1249359687:
                    if (string.equals("getInt")) {
                        bundle3.putInt("result", sharedPreferencesM15425a.getInt(string3, Integer.parseInt(string4)));
                    }
                    return bundle3;
                case -75354382:
                    if (string.equals("getLong")) {
                        bundle3.putLong("result", sharedPreferencesM15425a.getLong(string3, Long.parseLong(string4)));
                        return bundle3;
                    }
                    return bundle3;
                case 804029191:
                    if (string.equals("getString")) {
                        bundle3.putString("result", sharedPreferencesM15425a.getString(string3, string4));
                        return bundle3;
                    }
                    return bundle3;
                case 1101572082:
                    if (string.equals("getBoolean")) {
                        bundle3.putBoolean("result", sharedPreferencesM15425a.getBoolean(string3, Boolean.parseBoolean(string4)));
                        return bundle3;
                    }
                    return bundle3;
                case 1953351846:
                    if (string.equals("getFloat")) {
                        bundle3.putFloat("result", sharedPreferencesM15425a.getFloat(string3, Float.parseFloat(string4)));
                        return bundle3;
                    }
                    return bundle3;
                default:
                    return bundle3;
            }
        }
        if (string.startsWith("put")) {
            SharedPreferences.Editor editorEdit = sharedPreferencesM15425a.edit();
            C5036a.m15291b("handleRemoteCall put:" + string);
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
    public void m15437b(long j11) {
        this.f14335g.putLong("re_last_ofline_time", j11);
        this.f14335g.commit();
    }

    /* renamed from: d */
    public String m15445d(String str) {
        return this.f14334f.getString("re_net_ali2_" + str, "");
    }

    /* renamed from: i */
    public void m15462i(int i11) {
        this.f14335g.putInt("re_net_ty", i11);
        this.f14335g.commit();
    }

    /* renamed from: d */
    public void m15447d(long j11) {
        this.f14335g.putLong("re_day_len", j11);
        this.f14335g.commit();
    }

    /* renamed from: b */
    public String m15435b(String str) {
        return this.f14334f.getString("al_da" + str, "");
    }

    /* renamed from: i */
    public void m15463i(String str) {
        this.f14333e.putString("xyusec", str);
        this.f14333e.commit();
    }

    /* renamed from: b */
    public void m15438b(String str, String str2) {
        this.f14335g.putString("in_da" + str, str2);
        this.f14335g.commit();
    }

    /* renamed from: c */
    public void m15441c(int i11) {
        this.f14331c.putInt("wi_fa_pu_ap", i11);
        this.f14331c.commit();
    }

    /* renamed from: c */
    public void m15443c(String str, String str2) {
        this.f14335g.putString("re_net_ali2_" + str, str2);
        this.f14335g.commit();
    }

    /* renamed from: c */
    public void m15442c(long j11) {
        this.f14335g.putLong("re_day_b_t", j11);
        this.f14335g.commit();
    }

    /* renamed from: a */
    public final SharedPreferences m15425a(String str) {
        if (str.equals("leroadmshieldcfg")) {
            return this.f14330b;
        }
        if (str.equals("leroadcfg")) {
            return this.f14332d;
        }
        if (str.equals("msre_po_rt")) {
            return this.f14334f;
        }
        return m15440c(str);
    }

    /* renamed from: a */
    public void m15428a(int i11) {
        this.f14331c.putInt("mo_ae_fa_ct", i11);
        this.f14331c.commit();
    }

    /* renamed from: a */
    public void m15430a(C5055a c5055a) {
        if (c5055a == null) {
            return;
        }
        String string = this.f14334f.getString("re_con", "");
        this.f14335g.putString("re_con", string + "||" + C5055a.m15373a(c5055a));
        this.f14335g.commit();
    }

    /* renamed from: a */
    public void m15433a(List<C5055a> list, C5055a c5055a) {
        int iIndexOf;
        C5055a c5055a2;
        if (c5055a == null || list == null || (iIndexOf = list.indexOf(c5055a)) == -1 || (c5055a2 = list.get(iIndexOf)) == null) {
            return;
        }
        this.f14335g.putString("re_con", this.f14334f.getString("re_con", "").replace(C5055a.m15373a(c5055a2), C5055a.m15373a(c5055a)));
        this.f14335g.commit();
    }

    /* renamed from: a */
    public void m15432a(String str, boolean z11) {
        this.f14335g.putBoolean("re_net_ins_" + str, z11);
        this.f14335g.commit();
    }

    /* renamed from: a */
    public void m15429a(long j11) {
        this.f14335g.putLong("re_net_pu_de", j11);
        this.f14335g.commit();
    }

    /* renamed from: a */
    public void m15431a(String str, String str2) {
        this.f14335g.putString("al_da" + str, str2);
        this.f14335g.commit();
    }
}
