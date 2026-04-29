package com.baidu.mshield.p181x6.p182b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.mshield.p181x6.p186f.C5125f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5106b {

    /* renamed from: a */
    public static String f14460a = "kship";

    /* renamed from: b */
    public static String f14461b = "kshinp";

    /* renamed from: c */
    public static String f14462c = "krti";

    /* renamed from: d */
    public static String f14463d = "ksdci";

    /* renamed from: e */
    public static String f14464e = "kwfi";

    /* renamed from: f */
    public static String f14465f = "kbti";

    /* renamed from: g */
    public static String f14466g = "kssi";

    /* renamed from: h */
    public static String f14467h = "ktpti";

    /* renamed from: i */
    public static String f14468i = "kusbi";

    /* renamed from: j */
    public static String f14469j = "kdkdi";

    /* renamed from: k */
    public static String f14470k = "kcpui";

    /* renamed from: l */
    public static String f14471l = "ksci";

    /* renamed from: m */
    public static String f14472m = "kfstl";

    /* renamed from: n */
    public static String f14473n = "kvti";

    /* renamed from: o */
    public static String f14474o = "kvtij";

    /* renamed from: p */
    public static String f14475p = "kopgl";

    /* renamed from: q */
    public static String f14476q = "kpalwp";

    /* renamed from: r */
    public static String f14477r = "kstafac";

    /* renamed from: s */
    public static String f14478s = "ksglcid";

    /* renamed from: t */
    public static String f14479t = "kshwoaid";

    /* renamed from: u */
    public static String f14480u = "kxceck";

    /* renamed from: v */
    public SharedPreferences f14481v;

    /* renamed from: w */
    public SharedPreferences.Editor f14482w;

    /* renamed from: a */
    public boolean m15784a() {
        return this.f14481v.getBoolean("s_ai_n_c_f", false);
    }

    /* renamed from: b */
    public int m15785b() {
        return this.f14481v.getInt("s_pc_al_i", 360);
    }

    /* renamed from: c */
    public String m15790c() {
        return this.f14481v.getString("re_stc_s_t", "");
    }

    /* renamed from: d */
    public String m15795d() {
        return this.f14481v.getString("g_rn_m", "");
    }

    /* renamed from: e */
    public String m15800e() {
        return this.f14481v.getString("g_rv_m", "");
    }

    /* renamed from: f */
    public boolean m15807f() {
        return this.f14481v.getBoolean("s_s_c_f", false);
    }

    /* renamed from: g */
    public String m15808g() {
        try {
            String string = this.f14481v.getString("tk_rm_py", "");
            return TextUtils.isEmpty(string) ? "" : C5125f.m15955a(string);
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return "";
        }
    }

    /* renamed from: h */
    public String m15812h() {
        return this.f14481v.getString("s_to_dy_d", "");
    }

    /* renamed from: i */
    public int m15815i() {
        return this.f14481v.getInt("s_to_dy_op", 0);
    }

    /* renamed from: j */
    public String m15818j() {
        return this.f14481v.getString("s_to_re_d", "");
    }

    /* renamed from: k */
    public int m15821k() {
        return this.f14481v.getInt("s_to_re_li", 10);
    }

    /* renamed from: l */
    public boolean m15826l() {
        return this.f14481v.getBoolean("is_x_r_f_2_1_0", false);
    }

    /* renamed from: m */
    public int m15827m() {
        return this.f14481v.getInt("s_zid_cf", 0);
    }

    /* renamed from: n */
    public boolean m15831n() {
        return this.f14481v.getBoolean("s_z_d_c_f", false);
    }

    /* renamed from: o */
    public int m15832o() {
        return this.f14481v.getInt("g_z_c_f_q", 60);
    }

    /* renamed from: p */
    public void m15834p() {
        m15788b("tk_rm_py");
    }

    /* renamed from: q */
    public final void m15836q() {
        try {
            this.f14482w.commit();
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: r */
    public void m15839r(String str) {
        this.f14482w.putString("pu_py_t", str);
        this.f14482w.commit();
    }

    /* renamed from: s */
    public String m15840s() {
        return this.f14481v.getString("g_bu_m", "");
    }

    /* renamed from: t */
    public void m15843t(String str) {
        this.f14482w.putString("g_rn_m", str);
        m15836q();
    }

    /* renamed from: u */
    public void m15845u(String str) {
        this.f14482w.putString("g_rv_m", str);
        m15836q();
    }

    /* renamed from: v */
    public void m15847v(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f14482w.putString("tk_rm_py", C5125f.m15965b(str));
            this.f14482w.commit();
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: w */
    public void m15849w(String str) {
        this.f14482w.putString("s_to_dy_d", str);
        m15836q();
    }

    /* renamed from: x */
    public void m15851x(String str) {
        this.f14482w.putString("s_to_re_d", str);
        m15836q();
    }

    /* renamed from: y */
    public void m15853y(String str) {
        this.f14482w.putString("g_l_b_x_v", str);
        m15836q();
    }

    /* renamed from: A */
    public String m15760A() {
        return this.f14481v.getString("global_xid", "");
    }

    /* renamed from: B */
    public String m15761B() {
        return this.f14481v.getString("h_ca_to_in", "");
    }

    /* renamed from: C */
    public boolean m15762C() {
        return this.f14481v.getBoolean("kicfr", false);
    }

    /* renamed from: D */
    public long m15763D() {
        return this.f14481v.getLong("l_bd_r_t", 0L);
    }

    /* renamed from: E */
    public String m15764E() {
        return this.f14481v.getString("g_l_p_tar", "");
    }

    /* renamed from: F */
    public int m15765F() {
        return this.f14481v.getInt("l_to_re_re", 0);
    }

    /* renamed from: G */
    public String m15766G() {
        return this.f14481v.getString("l_to_re_t_re", "");
    }

    /* renamed from: H */
    public int m15767H() {
        return this.f14481v.getInt("s_to_re_co", 0);
    }

    /* renamed from: I */
    public long m15768I() {
        return this.f14481v.getLong("s_to_re_ot", 0L);
    }

    /* renamed from: J */
    public int m15769J() {
        return this.f14481v.getInt("s_zid_lc_s", 1);
    }

    /* renamed from: K */
    public long m15770K() {
        return this.f14481v.getLong("s_zid_lc_t", 0L);
    }

    /* renamed from: L */
    public String m15771L() {
        return this.f14481v.getString("g_ma_m", "");
    }

    /* renamed from: M */
    public String m15772M() {
        return this.f14481v.getString("g_mo_m", "");
    }

    /* renamed from: N */
    public String m15773N() {
        return this.f14481v.getString("m_s_i_cc_id", "");
    }

    /* renamed from: O */
    public String m15774O() {
        return this.f14481v.getString("m_s_i_id", "");
    }

    /* renamed from: P */
    public String m15775P() {
        return this.f14481v.getString("g_b_o_b_s", "");
    }

    /* renamed from: Q */
    public String m15776Q() {
        return this.f14481v.getString("global_o_xid", "");
    }

    /* renamed from: a */
    public void m15782a(String str, String str2) {
        this.f14482w.putString(str, str2);
        m15836q();
    }

    /* renamed from: b */
    public void m15787b(long j11) {
        this.f14482w.putLong("s_to_re_ot", j11);
        m15836q();
    }

    /* renamed from: c */
    public void m15791c(int i11) {
        this.f14482w.putInt("k_em_t_a", i11);
        m15836q();
    }

    /* renamed from: d */
    public void m15799d(boolean z11) {
        this.f14482w.putBoolean("s_s_c_f", z11);
        m15836q();
    }

    /* renamed from: e */
    public void m15803e(boolean z11) {
        this.f14482w.putBoolean("is_sim_changed_today", z11);
        m15836q();
    }

    /* renamed from: f */
    public void m15806f(boolean z11) {
        this.f14482w.putBoolean("is_x_r_f_2_1_0", z11);
        m15836q();
    }

    /* renamed from: h */
    public void m15813h(int i11) {
        this.f14482w.putInt("s_sd_al_i", i11);
        m15836q();
    }

    /* renamed from: i */
    public void m15817i(String str) {
        this.f14482w.putString("global_xid", str);
        m15836q();
    }

    /* renamed from: j */
    public void m15820j(String str) {
        this.f14482w.putString("h_ca_to_in", str);
        m15836q();
    }

    /* renamed from: k */
    public void m15823k(String str) {
        this.f14482w.putString("g_b_z_o_c_t_d", str);
        m15836q();
    }

    /* renamed from: l */
    public void m15824l(int i11) {
        this.f14482w.putInt("g_z_c_f_q", i11);
        m15836q();
    }

    /* renamed from: m */
    public void m15828m(int i11) {
        this.f14482w.putInt("y_z_c_s", i11);
        m15836q();
    }

    /* renamed from: n */
    public void m15830n(String str) {
        this.f14482w.putString("m_s_i_cc_id", str);
        m15836q();
    }

    /* renamed from: o */
    public void m15833o(String str) {
        this.f14482w.putString("m_s_i_id", str);
        m15836q();
    }

    /* renamed from: p */
    public void m15835p(String str) {
        this.f14482w.putString("g_b_o_b_s", str);
        m15836q();
    }

    /* renamed from: s */
    public void m15841s(String str) {
        this.f14482w.putString("re_stc_s_t", str);
        this.f14482w.commit();
    }

    /* renamed from: z */
    public boolean m15854z() {
        return this.f14481v.getBoolean("i_ft_tm_z", true);
    }

    @SuppressLint({"InlinedApi"})
    public C5106b(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("msfffppcfg", 4);
            this.f14481v = sharedPreferences;
            this.f14482w = sharedPreferences.edit();
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: q */
    public void m15837q(String str) {
        this.f14482w.putString("global_o_xid", str);
        m15836q();
    }

    /* renamed from: r */
    public String m15838r() {
        return this.f14481v.getString("g_a_i_m", "");
    }

    /* renamed from: t */
    public String m15842t() {
        return this.f14481v.getString("g_bvr_m", "");
    }

    /* renamed from: u */
    public String m15844u() {
        return this.f14481v.getString("g_b_g_b_s", "");
    }

    /* renamed from: w */
    public int m15848w() {
        return this.f14481v.getInt("s_c_f_o_ttc", 10);
    }

    /* renamed from: x */
    public String m15850x() {
        return this.f14481v.getString("g_d_d_v", "");
    }

    /* renamed from: y */
    public String m15852y() {
        return this.f14481v.getString("g_e_s_m", "");
    }

    /* renamed from: a */
    public String m15777a(String str) {
        return this.f14481v.getString(str, "");
    }

    /* renamed from: b */
    public void m15786b(int i11) {
        this.f14482w.putInt("s_c_f_o_ttc", i11);
        m15836q();
    }

    /* renamed from: c */
    public void m15793c(String str) {
        this.f14482w.putString("g_a_i_m", str);
        m15836q();
    }

    /* renamed from: d */
    public void m15797d(long j11) {
        this.f14482w.putLong("g_u_tk_ti", j11);
        this.f14482w.commit();
    }

    /* renamed from: e */
    public void m15802e(String str) {
        this.f14482w.putString("g_bvr_m", str);
        m15836q();
    }

    /* renamed from: f */
    public void m15805f(String str) {
        this.f14482w.putString("g_b_g_b_s", str);
        m15836q();
    }

    /* renamed from: h */
    public void m15814h(String str) {
        this.f14482w.putString("g_e_s_m", str);
        this.f14482w.commit();
    }

    /* renamed from: i */
    public void m15816i(int i11) {
        this.f14482w.putInt("s_to_dy_op", i11);
        m15836q();
    }

    /* renamed from: j */
    public void m15819j(int i11) {
        this.f14482w.putInt("s_to_re_li", i11);
        m15836q();
    }

    /* renamed from: k */
    public void m15822k(int i11) {
        this.f14482w.putInt("s_zid_cf", i11);
        m15836q();
    }

    /* renamed from: l */
    public void m15825l(String str) {
        this.f14482w.putString("g_ma_m", str);
        m15836q();
    }

    /* renamed from: m */
    public void m15829m(String str) {
        this.f14482w.putString("g_mo_m", str);
        m15836q();
    }

    /* renamed from: a */
    public void m15783a(boolean z11) {
        this.f14482w.putBoolean("i_ft_tm_z", z11);
        m15836q();
    }

    /* renamed from: g */
    public void m15811g(boolean z11) {
        this.f14482w.putBoolean("s_z_d_c_f", z11);
        m15836q();
    }

    /* renamed from: b */
    public void m15788b(String str) {
        try {
            if (TextUtils.isEmpty(this.f14481v.getString(str, ""))) {
                return;
            }
            this.f14482w.remove(str);
            m15836q();
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: c */
    public void m15794c(boolean z11) {
        this.f14482w.putBoolean("s_ai_n_c_f", z11);
        m15836q();
    }

    /* renamed from: d */
    public void m15798d(String str) {
        this.f14482w.putString("g_bu_m", str);
        m15836q();
    }

    /* renamed from: e */
    public void m15801e(int i11) {
        this.f14482w.putInt("s_to_re_co", i11);
        m15836q();
    }

    /* renamed from: f */
    public void m15804f(int i11) {
        this.f14482w.putInt("s_nc_al_i", i11);
        m15836q();
    }

    /* renamed from: v */
    public int m15846v() {
        return this.f14481v.getInt("s_c_f_o_qec", 0);
    }

    /* renamed from: a */
    public void m15779a(long j11) {
        this.f14482w.putLong("l_bd_r_t", j11);
        m15836q();
    }

    /* renamed from: g */
    public void m15809g(int i11) {
        this.f14482w.putInt("s_pc_al_i", i11);
        m15836q();
    }

    /* renamed from: c */
    public void m15792c(long j11) {
        this.f14482w.putLong("s_zid_lc_t", j11);
        m15836q();
    }

    /* renamed from: d */
    public void m15796d(int i11) {
        this.f14482w.putInt("l_to_re_re", i11);
        m15836q();
        m15780a(System.currentTimeMillis(), i11 > 0 ? 1 : 0);
    }

    /* renamed from: a */
    public void m15781a(long j11, boolean z11) {
        String str = z11 ? "1" : "0";
        try {
            this.f14482w.putString("g_l_p_tar", j11 + "#" + str);
            m15836q();
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: g */
    public void m15810g(String str) {
        this.f14482w.putString("g_d_d_v", str);
        m15836q();
    }

    /* renamed from: b */
    public void m15789b(boolean z11) {
        this.f14482w.putBoolean("kicfr", z11);
        m15836q();
    }

    /* renamed from: a */
    public void m15778a(int i11) {
        this.f14482w.putInt("s_c_f_o_qec", i11);
        m15836q();
    }

    /* renamed from: a */
    public void m15780a(long j11, int i11) {
        try {
            this.f14482w.putString("l_to_re_t_re", j11 + "#" + i11);
            m15836q();
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }
}
