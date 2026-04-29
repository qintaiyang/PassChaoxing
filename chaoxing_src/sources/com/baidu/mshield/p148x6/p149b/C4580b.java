package com.baidu.mshield.p148x6.p149b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.mshield.p148x6.p153f.C4599f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4580b {

    /* renamed from: a */
    public static String f12733a = "kship";

    /* renamed from: b */
    public static String f12734b = "kshinp";

    /* renamed from: c */
    public static String f12735c = "krti";

    /* renamed from: d */
    public static String f12736d = "ksdci";

    /* renamed from: e */
    public static String f12737e = "kwfi";

    /* renamed from: f */
    public static String f12738f = "kbti";

    /* renamed from: g */
    public static String f12739g = "kssi";

    /* renamed from: h */
    public static String f12740h = "ktpti";

    /* renamed from: i */
    public static String f12741i = "kusbi";

    /* renamed from: j */
    public static String f12742j = "kdkdi";

    /* renamed from: k */
    public static String f12743k = "kcpui";

    /* renamed from: l */
    public static String f12744l = "ksci";

    /* renamed from: m */
    public static String f12745m = "kfstl";

    /* renamed from: n */
    public static String f12746n = "kvti";

    /* renamed from: o */
    public static String f12747o = "kvtij";

    /* renamed from: p */
    public static String f12748p = "kopgl";

    /* renamed from: q */
    public static String f12749q = "kpalwp";

    /* renamed from: r */
    public static String f12750r = "kstafac";

    /* renamed from: s */
    public static String f12751s = "ksglcid";

    /* renamed from: t */
    public static String f12752t = "kshwoaid";

    /* renamed from: u */
    public static String f12753u = "kxceck";

    /* renamed from: v */
    public SharedPreferences f12754v;

    /* renamed from: w */
    public SharedPreferences.Editor f12755w;

    /* renamed from: a */
    public boolean m12503a() {
        return this.f12754v.getBoolean("s_ai_n_c_f", false);
    }

    /* renamed from: b */
    public int m12504b() {
        return this.f12754v.getInt("s_pc_al_i", 360);
    }

    /* renamed from: c */
    public String m12509c() {
        return this.f12754v.getString("re_stc_s_t", "");
    }

    /* renamed from: d */
    public String m12514d() {
        return this.f12754v.getString("g_rn_m", "");
    }

    /* renamed from: e */
    public String m12519e() {
        return this.f12754v.getString("g_rv_m", "");
    }

    /* renamed from: f */
    public boolean m12526f() {
        return this.f12754v.getBoolean("s_s_c_f", false);
    }

    /* renamed from: g */
    public String m12527g() {
        try {
            String string = this.f12754v.getString("tk_rm_py", "");
            return TextUtils.isEmpty(string) ? "" : C4599f.m12674a(string);
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return "";
        }
    }

    /* renamed from: h */
    public String m12531h() {
        return this.f12754v.getString("s_to_dy_d", "");
    }

    /* renamed from: i */
    public int m12534i() {
        return this.f12754v.getInt("s_to_dy_op", 0);
    }

    /* renamed from: j */
    public String m12537j() {
        return this.f12754v.getString("s_to_re_d", "");
    }

    /* renamed from: k */
    public int m12540k() {
        return this.f12754v.getInt("s_to_re_li", 10);
    }

    /* renamed from: l */
    public boolean m12545l() {
        return this.f12754v.getBoolean("is_x_r_f_2_1_0", false);
    }

    /* renamed from: m */
    public int m12546m() {
        return this.f12754v.getInt("s_zid_cf", 0);
    }

    /* renamed from: n */
    public boolean m12550n() {
        return this.f12754v.getBoolean("s_z_d_c_f", false);
    }

    /* renamed from: o */
    public int m12551o() {
        return this.f12754v.getInt("g_z_c_f_q", 60);
    }

    /* renamed from: p */
    public void m12553p() {
        m12507b("tk_rm_py");
    }

    /* renamed from: q */
    public final void m12555q() {
        try {
            this.f12755w.commit();
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: r */
    public void m12558r(String str) {
        this.f12755w.putString("pu_py_t", str);
        this.f12755w.commit();
    }

    /* renamed from: s */
    public String m12559s() {
        return this.f12754v.getString("g_bu_m", "");
    }

    /* renamed from: t */
    public void m12562t(String str) {
        this.f12755w.putString("g_rn_m", str);
        m12555q();
    }

    /* renamed from: u */
    public void m12564u(String str) {
        this.f12755w.putString("g_rv_m", str);
        m12555q();
    }

    /* renamed from: v */
    public void m12566v(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f12755w.putString("tk_rm_py", C4599f.m12684b(str));
            this.f12755w.commit();
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: w */
    public void m12568w(String str) {
        this.f12755w.putString("s_to_dy_d", str);
        m12555q();
    }

    /* renamed from: x */
    public void m12570x(String str) {
        this.f12755w.putString("s_to_re_d", str);
        m12555q();
    }

    /* renamed from: y */
    public void m12572y(String str) {
        this.f12755w.putString("g_l_b_x_v", str);
        m12555q();
    }

    /* renamed from: A */
    public String m12479A() {
        return this.f12754v.getString("global_xid", "");
    }

    /* renamed from: B */
    public String m12480B() {
        return this.f12754v.getString("h_ca_to_in", "");
    }

    /* renamed from: C */
    public boolean m12481C() {
        return this.f12754v.getBoolean("kicfr", false);
    }

    /* renamed from: D */
    public long m12482D() {
        return this.f12754v.getLong("l_bd_r_t", 0L);
    }

    /* renamed from: E */
    public String m12483E() {
        return this.f12754v.getString("g_l_p_tar", "");
    }

    /* renamed from: F */
    public int m12484F() {
        return this.f12754v.getInt("l_to_re_re", 0);
    }

    /* renamed from: G */
    public String m12485G() {
        return this.f12754v.getString("l_to_re_t_re", "");
    }

    /* renamed from: H */
    public int m12486H() {
        return this.f12754v.getInt("s_to_re_co", 0);
    }

    /* renamed from: I */
    public long m12487I() {
        return this.f12754v.getLong("s_to_re_ot", 0L);
    }

    /* renamed from: J */
    public int m12488J() {
        return this.f12754v.getInt("s_zid_lc_s", 1);
    }

    /* renamed from: K */
    public long m12489K() {
        return this.f12754v.getLong("s_zid_lc_t", 0L);
    }

    /* renamed from: L */
    public String m12490L() {
        return this.f12754v.getString("g_ma_m", "");
    }

    /* renamed from: M */
    public String m12491M() {
        return this.f12754v.getString("g_mo_m", "");
    }

    /* renamed from: N */
    public String m12492N() {
        return this.f12754v.getString("m_s_i_cc_id", "");
    }

    /* renamed from: O */
    public String m12493O() {
        return this.f12754v.getString("m_s_i_id", "");
    }

    /* renamed from: P */
    public String m12494P() {
        return this.f12754v.getString("g_b_o_b_s", "");
    }

    /* renamed from: Q */
    public String m12495Q() {
        return this.f12754v.getString("global_o_xid", "");
    }

    /* renamed from: a */
    public void m12501a(String str, String str2) {
        this.f12755w.putString(str, str2);
        m12555q();
    }

    /* renamed from: b */
    public void m12506b(long j9) {
        this.f12755w.putLong("s_to_re_ot", j9);
        m12555q();
    }

    /* renamed from: c */
    public void m12510c(int i9) {
        this.f12755w.putInt("k_em_t_a", i9);
        m12555q();
    }

    /* renamed from: d */
    public void m12518d(boolean z9) {
        this.f12755w.putBoolean("s_s_c_f", z9);
        m12555q();
    }

    /* renamed from: e */
    public void m12522e(boolean z9) {
        this.f12755w.putBoolean("is_sim_changed_today", z9);
        m12555q();
    }

    /* renamed from: f */
    public void m12525f(boolean z9) {
        this.f12755w.putBoolean("is_x_r_f_2_1_0", z9);
        m12555q();
    }

    /* renamed from: h */
    public void m12532h(int i9) {
        this.f12755w.putInt("s_sd_al_i", i9);
        m12555q();
    }

    /* renamed from: i */
    public void m12536i(String str) {
        this.f12755w.putString("global_xid", str);
        m12555q();
    }

    /* renamed from: j */
    public void m12539j(String str) {
        this.f12755w.putString("h_ca_to_in", str);
        m12555q();
    }

    /* renamed from: k */
    public void m12542k(String str) {
        this.f12755w.putString("g_b_z_o_c_t_d", str);
        m12555q();
    }

    /* renamed from: l */
    public void m12543l(int i9) {
        this.f12755w.putInt("g_z_c_f_q", i9);
        m12555q();
    }

    /* renamed from: m */
    public void m12547m(int i9) {
        this.f12755w.putInt("y_z_c_s", i9);
        m12555q();
    }

    /* renamed from: n */
    public void m12549n(String str) {
        this.f12755w.putString("m_s_i_cc_id", str);
        m12555q();
    }

    /* renamed from: o */
    public void m12552o(String str) {
        this.f12755w.putString("m_s_i_id", str);
        m12555q();
    }

    /* renamed from: p */
    public void m12554p(String str) {
        this.f12755w.putString("g_b_o_b_s", str);
        m12555q();
    }

    /* renamed from: s */
    public void m12560s(String str) {
        this.f12755w.putString("re_stc_s_t", str);
        this.f12755w.commit();
    }

    /* renamed from: z */
    public boolean m12573z() {
        return this.f12754v.getBoolean("i_ft_tm_z", true);
    }

    @SuppressLint({"InlinedApi"})
    public C4580b(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("msfffppcfg", 4);
            this.f12754v = sharedPreferences;
            this.f12755w = sharedPreferences.edit();
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: q */
    public void m12556q(String str) {
        this.f12755w.putString("global_o_xid", str);
        m12555q();
    }

    /* renamed from: r */
    public String m12557r() {
        return this.f12754v.getString("g_a_i_m", "");
    }

    /* renamed from: t */
    public String m12561t() {
        return this.f12754v.getString("g_bvr_m", "");
    }

    /* renamed from: u */
    public String m12563u() {
        return this.f12754v.getString("g_b_g_b_s", "");
    }

    /* renamed from: w */
    public int m12567w() {
        return this.f12754v.getInt("s_c_f_o_ttc", 10);
    }

    /* renamed from: x */
    public String m12569x() {
        return this.f12754v.getString("g_d_d_v", "");
    }

    /* renamed from: y */
    public String m12571y() {
        return this.f12754v.getString("g_e_s_m", "");
    }

    /* renamed from: a */
    public String m12496a(String str) {
        return this.f12754v.getString(str, "");
    }

    /* renamed from: b */
    public void m12505b(int i9) {
        this.f12755w.putInt("s_c_f_o_ttc", i9);
        m12555q();
    }

    /* renamed from: c */
    public void m12512c(String str) {
        this.f12755w.putString("g_a_i_m", str);
        m12555q();
    }

    /* renamed from: d */
    public void m12516d(long j9) {
        this.f12755w.putLong("g_u_tk_ti", j9);
        this.f12755w.commit();
    }

    /* renamed from: e */
    public void m12521e(String str) {
        this.f12755w.putString("g_bvr_m", str);
        m12555q();
    }

    /* renamed from: f */
    public void m12524f(String str) {
        this.f12755w.putString("g_b_g_b_s", str);
        m12555q();
    }

    /* renamed from: h */
    public void m12533h(String str) {
        this.f12755w.putString("g_e_s_m", str);
        this.f12755w.commit();
    }

    /* renamed from: i */
    public void m12535i(int i9) {
        this.f12755w.putInt("s_to_dy_op", i9);
        m12555q();
    }

    /* renamed from: j */
    public void m12538j(int i9) {
        this.f12755w.putInt("s_to_re_li", i9);
        m12555q();
    }

    /* renamed from: k */
    public void m12541k(int i9) {
        this.f12755w.putInt("s_zid_cf", i9);
        m12555q();
    }

    /* renamed from: l */
    public void m12544l(String str) {
        this.f12755w.putString("g_ma_m", str);
        m12555q();
    }

    /* renamed from: m */
    public void m12548m(String str) {
        this.f12755w.putString("g_mo_m", str);
        m12555q();
    }

    /* renamed from: a */
    public void m12502a(boolean z9) {
        this.f12755w.putBoolean("i_ft_tm_z", z9);
        m12555q();
    }

    /* renamed from: g */
    public void m12530g(boolean z9) {
        this.f12755w.putBoolean("s_z_d_c_f", z9);
        m12555q();
    }

    /* renamed from: b */
    public void m12507b(String str) {
        try {
            if (TextUtils.isEmpty(this.f12754v.getString(str, ""))) {
                return;
            }
            this.f12755w.remove(str);
            m12555q();
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: c */
    public void m12513c(boolean z9) {
        this.f12755w.putBoolean("s_ai_n_c_f", z9);
        m12555q();
    }

    /* renamed from: d */
    public void m12517d(String str) {
        this.f12755w.putString("g_bu_m", str);
        m12555q();
    }

    /* renamed from: e */
    public void m12520e(int i9) {
        this.f12755w.putInt("s_to_re_co", i9);
        m12555q();
    }

    /* renamed from: f */
    public void m12523f(int i9) {
        this.f12755w.putInt("s_nc_al_i", i9);
        m12555q();
    }

    /* renamed from: v */
    public int m12565v() {
        return this.f12754v.getInt("s_c_f_o_qec", 0);
    }

    /* renamed from: a */
    public void m12498a(long j9) {
        this.f12755w.putLong("l_bd_r_t", j9);
        m12555q();
    }

    /* renamed from: g */
    public void m12528g(int i9) {
        this.f12755w.putInt("s_pc_al_i", i9);
        m12555q();
    }

    /* renamed from: c */
    public void m12511c(long j9) {
        this.f12755w.putLong("s_zid_lc_t", j9);
        m12555q();
    }

    /* renamed from: d */
    public void m12515d(int i9) {
        this.f12755w.putInt("l_to_re_re", i9);
        m12555q();
        m12499a(System.currentTimeMillis(), i9 > 0 ? 1 : 0);
    }

    /* renamed from: a */
    public void m12500a(long j9, boolean z9) {
        String str = z9 ? "1" : "0";
        try {
            this.f12755w.putString("g_l_p_tar", j9 + "#" + str);
            m12555q();
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: g */
    public void m12529g(String str) {
        this.f12755w.putString("g_d_d_v", str);
        m12555q();
    }

    /* renamed from: b */
    public void m12508b(boolean z9) {
        this.f12755w.putBoolean("kicfr", z9);
        m12555q();
    }

    /* renamed from: a */
    public void m12497a(int i9) {
        this.f12755w.putInt("s_c_f_o_qec", i9);
        m12555q();
    }

    /* renamed from: a */
    public void m12499a(long j9, int i9) {
        try {
            this.f12755w.putString("l_to_re_t_re", j9 + "#" + i9);
            m12555q();
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }
}
