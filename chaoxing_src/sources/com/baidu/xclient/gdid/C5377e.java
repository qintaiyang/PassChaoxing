package com.baidu.xclient.gdid;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.xclient.gdid.p203d.C5375a;
import com.baidu.xclient.gdid.p206j.C5386d;
import com.chaoxing.mobile.login.C16774n;
import com.fanzhou.document.SpeechInfo;
import com.meizu.cloud.pushsdk.notification.model.NotifyType;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.umeng.analytics.pro.C30777bt;
import org.json.JSONObject;
import p996uq.C40559g;

/* renamed from: com.baidu.xclient.gdid.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5377e {

    /* renamed from: a */
    public static String f15474a = "sec_gd_config_mshield";

    /* renamed from: b */
    public static volatile C5377e f15475b;

    /* renamed from: c */
    public SharedPreferences f15476c;

    /* renamed from: d */
    public SharedPreferences.Editor f15477d;

    /* renamed from: e */
    public static C5377e m17018e() {
        if (f15475b == null) {
            synchronized (C5377e.class) {
                try {
                    if (f15475b == null) {
                        f15475b = new C5377e();
                    }
                } finally {
                }
            }
        }
        return f15475b;
    }

    /* renamed from: a */
    public int m17020a() {
        return m17030b("k_f_p_idx", 0);
    }

    /* renamed from: b */
    public int m17029b() {
        return m17030b("k_b_f_p_idx", 0);
    }

    /* renamed from: c */
    public void m17038c(int i11) {
        if (i11 <= 0) {
            return;
        }
        m17024a("k_t_a_p", i11);
    }

    /* renamed from: d */
    public void m17043d() {
        m17027a("k_is_rp_mgc", !m17042c());
    }

    /* renamed from: f */
    public long m17052f() {
        return m17031b("k_last_pull_pl_t", 0L);
    }

    /* renamed from: g */
    public long m17057g() {
        return m17031b("k_pull_p_itl", C5375a.f15467b * 8);
    }

    /* renamed from: h */
    public long m17062h() {
        return m17031b("k_last_re_fing_t", 0L);
    }

    /* renamed from: i */
    public long m17066i() {
        return m17031b("k_re_fing_itl", C5375a.f15468c);
    }

    /* renamed from: j */
    public String m17069j() {
        return m17032b("k_cu_p_ver_n", "");
    }

    /* renamed from: k */
    public String m17072k() {
        String strM17032b = m17032b("k_ply_s_n", "");
        if (!TextUtils.isEmpty(strM17032b)) {
            return new String(Base64.decode(strM17032b, 1));
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("e", 1);
            jSONObject.put(NotifyType.LIGHTS, 1);
            jSONObject.put("p", ".zqobbx.pa");
            jSONObject.put("i", 1);
            jSONObject.put(NBSSpanMetricUnit.Minute, 0);
            jSONObject.put(SpeechInfo.WORD, 1);
            jSONObject.put("s", 1);
            jSONObject.put("c", 0);
            jSONObject.put("y", 20);
            jSONObject.put("z", 20);
            jSONObject.put("x", 0);
            jSONObject.put(C30777bt.f117964aN, 0);
            jSONObject.put(C40559g.f147957g, 20);
            jSONObject.put(C16774n.f59671j, 0);
            jSONObject.put("t", 0);
            jSONObject.put("q", 0);
            jSONObject.put("9", "");
            jSONObject.put("10", "");
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
        return jSONObject.toString();
    }

    /* renamed from: l */
    public long m17074l() {
        return m17031b("k_last_alm_t", 0L);
    }

    /* renamed from: A */
    public int m17019A() {
        return m17030b("k_b_app_l_idx", 0);
    }

    /* renamed from: a */
    public void m17021a(int i11) {
        m17024a("k_mdl_sw", i11);
    }

    /* renamed from: b */
    public final int m17030b(String str, int i11) {
        return this.f15476c.getInt(str, i11);
    }

    /* renamed from: c */
    public void m17039c(long j11) {
        m17025a("k_last_re_fing_t", j11);
    }

    /* renamed from: d */
    public void m17044d(int i11) {
        if (i11 < 0) {
            return;
        }
        m17024a("k_t_ca_p", i11);
    }

    /* renamed from: e */
    public void m17048e(int i11) {
        if (i11 < 0) {
            return;
        }
        m17027a("l_td_t_s", i11 != 0);
    }

    /* renamed from: f */
    public void m17053f(int i11) {
        if (i11 < 0) {
            return;
        }
        m17027a("k_t_m_s_s", i11 != 0);
    }

    /* renamed from: g */
    public void m17058g(int i11) {
        m17024a("k_app_l_idx", i11);
    }

    /* renamed from: h */
    public void m17063h(int i11) {
        m17024a("k_b_app_l_idx", i11);
    }

    /* renamed from: i */
    public void m17067i(int i11) {
        m17024a("k_f_p_idx", i11);
    }

    /* renamed from: j */
    public void m17070j(int i11) {
        m17024a("k_b_f_p_idx", i11);
    }

    /* renamed from: k */
    public void m17073k(boolean z11) {
        m17027a("k_is_rp_lp", z11);
    }

    /* renamed from: l */
    public void m17075l(boolean z11) {
        m17027a("k_is_rp_dnp", z11);
    }

    /* renamed from: m */
    public long m17076m() {
        return m17031b("k_alm_itl", C5375a.f15467b);
    }

    /* renamed from: n */
    public long m17077n() {
        return m17031b("k_last_pi_t", 0L);
    }

    /* renamed from: o */
    public long m17078o() {
        return m17031b("K_pi_itl", C5375a.f15467b * 12);
    }

    /* renamed from: p */
    public String m17079p() {
        return m17032b("k_ext_id4", "");
    }

    /* renamed from: q */
    public String m17080q() {
        return m17032b("k_gu_all", "");
    }

    /* renamed from: r */
    public String m17081r() {
        return m17032b("k_rep_al", "");
    }

    /* renamed from: s */
    public String m17082s() {
        return m17032b("k_rep_f_if", "");
    }

    /* renamed from: t */
    public String m17083t() {
        return m17032b("k_n_g_d", "");
    }

    /* renamed from: u */
    public String m17084u() {
        return m17032b("k_ext_j", "");
    }

    /* renamed from: y */
    public int m17088y() {
        return m17030b("k_mdl_sw", 3);
    }

    /* renamed from: z */
    public int m17089z() {
        return m17030b("k_app_l_idx", 0);
    }

    public C5377e() {
        SharedPreferences sharedPreferences = C5374d.f15457b.getSharedPreferences(f15474a, 0);
        this.f15476c = sharedPreferences;
        this.f15477d = sharedPreferences.edit();
    }

    /* renamed from: a */
    public void m17022a(long j11) {
        m17025a("k_last_pull_pl_t", j11);
    }

    /* renamed from: b */
    public final long m17031b(String str, long j11) {
        return this.f15476c.getLong(str, j11);
    }

    /* renamed from: c */
    public void m17040c(String str) {
        m17026a("k_gu_all", str);
    }

    /* renamed from: d */
    public void m17045d(long j11) {
        if (j11 <= 0) {
            return;
        }
        m17025a("k_re_fing_itl", j11);
    }

    /* renamed from: e */
    public void m17049e(long j11) {
        m17025a("k_last_alm_t", j11);
    }

    /* renamed from: f */
    public void m17054f(long j11) {
        if (j11 <= 0) {
            return;
        }
        m17025a("k_alm_itl", j11);
    }

    /* renamed from: g */
    public void m17059g(long j11) {
        m17025a("k_last_pi_t", j11);
    }

    /* renamed from: h */
    public void m17064h(long j11) {
        if (j11 <= 0) {
            return;
        }
        m17025a("K_pi_itl", j11);
    }

    /* renamed from: i */
    public void m17068i(boolean z11) {
        m17027a("k_is_rep_wf", z11);
    }

    /* renamed from: j */
    public void m17071j(boolean z11) {
        m17027a("k_ig_u_a", z11);
    }

    /* renamed from: v */
    public boolean m17085v() {
        if (m17088y() == 3) {
            return true;
        }
        return false;
    }

    /* renamed from: w */
    public boolean m17086w() {
        int iM17088y = m17088y();
        if (iM17088y == 3 || iM17088y == 1) {
            return true;
        }
        return false;
    }

    /* renamed from: x */
    public boolean m17087x() {
        int iM17088y = m17088y();
        if (iM17088y != 3 && iM17088y != 2) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public void m17023a(String str) {
        m17026a("k_cu_p_ver_n", str);
    }

    /* renamed from: b */
    public final String m17032b(String str, String str2) {
        return this.f15476c.getString(str, str2);
    }

    /* renamed from: c */
    public void m17041c(boolean z11) {
        m17027a("k_is_rep_im_e", z11);
    }

    /* renamed from: d */
    public void m17046d(String str) {
        m17026a("k_rep_al", str);
    }

    /* renamed from: e */
    public void m17050e(String str) {
        m17026a("k_rep_f_if", str);
    }

    /* renamed from: f */
    public void m17055f(String str) {
        m17026a("k_last_ds_d", str);
    }

    /* renamed from: g */
    public void m17060g(String str) {
        m17026a("k_gd_p", str);
    }

    /* renamed from: h */
    public void m17065h(boolean z11) {
        m17027a("k_is_rep_o_i", z11);
    }

    /* renamed from: a */
    public final void m17024a(String str, int i11) {
        this.f15477d.putInt(str, i11);
        this.f15477d.commit();
    }

    /* renamed from: b */
    public void m17033b(int i11) {
        if (i11 <= 0) {
            return;
        }
        m17024a("k_t_c_p", i11);
    }

    /* renamed from: c */
    public boolean m17042c() {
        return m17037b("k_is_rp_mgc", false);
    }

    /* renamed from: d */
    public void m17047d(boolean z11) {
        m17027a("k_is_rp_rg_crc", z11);
    }

    /* renamed from: e */
    public void m17051e(boolean z11) {
        m17027a("k_is_rep_lc_4_p", z11);
    }

    /* renamed from: f */
    public void m17056f(boolean z11) {
        m17027a("k_is_rep_ad", z11);
    }

    /* renamed from: g */
    public void m17061g(boolean z11) {
        m17027a("k_is_rep_im_c", z11);
    }

    /* renamed from: a */
    public final void m17025a(String str, long j11) {
        this.f15477d.putLong(str, j11);
        this.f15477d.commit();
    }

    /* renamed from: b */
    public void m17034b(long j11) {
        if (j11 <= 0) {
            return;
        }
        m17025a("k_pull_p_itl", j11);
    }

    /* renamed from: a */
    public final void m17026a(String str, String str2) {
        this.f15477d.putString(str, str2);
        this.f15477d.commit();
    }

    /* renamed from: b */
    public void m17035b(String str) {
        m17026a("k_ply_s_n", str);
    }

    /* renamed from: a */
    public final void m17027a(String str, boolean z11) {
        this.f15477d.putBoolean(str, z11);
        this.f15477d.commit();
    }

    /* renamed from: b */
    public void m17036b(boolean z11) {
        m17027a("k_is_rep_im_m", z11);
    }

    /* renamed from: a */
    public void m17028a(boolean z11) {
        m17027a("k_is_rep_m", z11);
    }

    /* renamed from: b */
    public final boolean m17037b(String str, boolean z11) {
        return this.f15476c.getBoolean(str, z11);
    }
}
