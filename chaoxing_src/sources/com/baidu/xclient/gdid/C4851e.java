package com.baidu.xclient.gdid;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.xclient.gdid.p170d.C4849a;
import com.baidu.xclient.gdid.p173j.C4860d;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import org.json.JSONObject;

/* renamed from: com.baidu.xclient.gdid.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4851e {

    /* renamed from: a */
    public static String f13747a = "sec_gd_config_mshield";

    /* renamed from: b */
    public static volatile C4851e f13748b;

    /* renamed from: c */
    public SharedPreferences f13749c;

    /* renamed from: d */
    public SharedPreferences.Editor f13750d;

    /* renamed from: e */
    public static C4851e m13737e() {
        if (f13748b == null) {
            synchronized (C4851e.class) {
                try {
                    if (f13748b == null) {
                        f13748b = new C4851e();
                    }
                } finally {
                }
            }
        }
        return f13748b;
    }

    /* renamed from: a */
    public int m13739a() {
        return m13749b("k_f_p_idx", 0);
    }

    /* renamed from: b */
    public int m13748b() {
        return m13749b("k_b_f_p_idx", 0);
    }

    /* renamed from: c */
    public void m13757c(int i9) {
        if (i9 <= 0) {
            return;
        }
        m13743a("k_t_a_p", i9);
    }

    /* renamed from: d */
    public void m13762d() {
        m13746a("k_is_rp_mgc", !m13761c());
    }

    /* renamed from: f */
    public long m13771f() {
        return m13750b("k_last_pull_pl_t", 0L);
    }

    /* renamed from: g */
    public long m13776g() {
        return m13750b("k_pull_p_itl", C4849a.f13740b * 8);
    }

    /* renamed from: h */
    public long m13781h() {
        return m13750b("k_last_re_fing_t", 0L);
    }

    /* renamed from: i */
    public long m13785i() {
        return m13750b("k_re_fing_itl", C4849a.f13741c);
    }

    /* renamed from: j */
    public String m13788j() {
        return m13751b("k_cu_p_ver_n", "");
    }

    /* renamed from: k */
    public String m13791k() {
        String strM13751b = m13751b("k_ply_s_n", "");
        if (!TextUtils.isEmpty(strM13751b)) {
            return new String(Base64.decode(strM13751b, 1));
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("e", 1);
            jSONObject.put("l", 1);
            jSONObject.put("p", ".zqobbx.pa");
            jSONObject.put("i", 1);
            jSONObject.put("m", 0);
            jSONObject.put("w", 1);
            jSONObject.put("s", 1);
            jSONObject.put("c", 0);
            jSONObject.put("y", 20);
            jSONObject.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, 20);
            jSONObject.put("x", 0);
            jSONObject.put("u", 0);
            jSONObject.put("g", 20);
            jSONObject.put("n", 0);
            jSONObject.put(DispatchConstants.TIMESTAMP, 0);
            jSONObject.put("q", 0);
            jSONObject.put(AiChannelData.channel_translation, "");
            jSONObject.put("10", "");
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
        return jSONObject.toString();
    }

    /* renamed from: l */
    public long m13793l() {
        return m13750b("k_last_alm_t", 0L);
    }

    /* renamed from: A */
    public int m13738A() {
        return m13749b("k_b_app_l_idx", 0);
    }

    /* renamed from: a */
    public void m13740a(int i9) {
        m13743a("k_mdl_sw", i9);
    }

    /* renamed from: b */
    public final int m13749b(String str, int i9) {
        return this.f13749c.getInt(str, i9);
    }

    /* renamed from: c */
    public void m13758c(long j9) {
        m13744a("k_last_re_fing_t", j9);
    }

    /* renamed from: d */
    public void m13763d(int i9) {
        if (i9 < 0) {
            return;
        }
        m13743a("k_t_ca_p", i9);
    }

    /* renamed from: e */
    public void m13767e(int i9) {
        if (i9 < 0) {
            return;
        }
        m13746a("l_td_t_s", i9 != 0);
    }

    /* renamed from: f */
    public void m13772f(int i9) {
        if (i9 < 0) {
            return;
        }
        m13746a("k_t_m_s_s", i9 != 0);
    }

    /* renamed from: g */
    public void m13777g(int i9) {
        m13743a("k_app_l_idx", i9);
    }

    /* renamed from: h */
    public void m13782h(int i9) {
        m13743a("k_b_app_l_idx", i9);
    }

    /* renamed from: i */
    public void m13786i(int i9) {
        m13743a("k_f_p_idx", i9);
    }

    /* renamed from: j */
    public void m13789j(int i9) {
        m13743a("k_b_f_p_idx", i9);
    }

    /* renamed from: k */
    public void m13792k(boolean z9) {
        m13746a("k_is_rp_lp", z9);
    }

    /* renamed from: l */
    public void m13794l(boolean z9) {
        m13746a("k_is_rp_dnp", z9);
    }

    /* renamed from: m */
    public long m13795m() {
        return m13750b("k_alm_itl", C4849a.f13740b);
    }

    /* renamed from: n */
    public long m13796n() {
        return m13750b("k_last_pi_t", 0L);
    }

    /* renamed from: o */
    public long m13797o() {
        return m13750b("K_pi_itl", C4849a.f13740b * 12);
    }

    /* renamed from: p */
    public String m13798p() {
        return m13751b("k_ext_id4", "");
    }

    /* renamed from: q */
    public String m13799q() {
        return m13751b("k_gu_all", "");
    }

    /* renamed from: r */
    public String m13800r() {
        return m13751b("k_rep_al", "");
    }

    /* renamed from: s */
    public String m13801s() {
        return m13751b("k_rep_f_if", "");
    }

    /* renamed from: t */
    public String m13802t() {
        return m13751b("k_n_g_d", "");
    }

    /* renamed from: u */
    public String m13803u() {
        return m13751b("k_ext_j", "");
    }

    /* renamed from: y */
    public int m13807y() {
        return m13749b("k_mdl_sw", 3);
    }

    /* renamed from: z */
    public int m13808z() {
        return m13749b("k_app_l_idx", 0);
    }

    public C4851e() {
        SharedPreferences sharedPreferences = C4848d.f13730b.getSharedPreferences(f13747a, 0);
        this.f13749c = sharedPreferences;
        this.f13750d = sharedPreferences.edit();
    }

    /* renamed from: a */
    public void m13741a(long j9) {
        m13744a("k_last_pull_pl_t", j9);
    }

    /* renamed from: b */
    public final long m13750b(String str, long j9) {
        return this.f13749c.getLong(str, j9);
    }

    /* renamed from: c */
    public void m13759c(String str) {
        m13745a("k_gu_all", str);
    }

    /* renamed from: d */
    public void m13764d(long j9) {
        if (j9 <= 0) {
            return;
        }
        m13744a("k_re_fing_itl", j9);
    }

    /* renamed from: e */
    public void m13768e(long j9) {
        m13744a("k_last_alm_t", j9);
    }

    /* renamed from: f */
    public void m13773f(long j9) {
        if (j9 <= 0) {
            return;
        }
        m13744a("k_alm_itl", j9);
    }

    /* renamed from: g */
    public void m13778g(long j9) {
        m13744a("k_last_pi_t", j9);
    }

    /* renamed from: h */
    public void m13783h(long j9) {
        if (j9 <= 0) {
            return;
        }
        m13744a("K_pi_itl", j9);
    }

    /* renamed from: i */
    public void m13787i(boolean z9) {
        m13746a("k_is_rep_wf", z9);
    }

    /* renamed from: j */
    public void m13790j(boolean z9) {
        m13746a("k_ig_u_a", z9);
    }

    /* renamed from: v */
    public boolean m13804v() {
        if (m13807y() == 3) {
            return true;
        }
        return false;
    }

    /* renamed from: w */
    public boolean m13805w() {
        int iM13807y = m13807y();
        if (iM13807y == 3 || iM13807y == 1) {
            return true;
        }
        return false;
    }

    /* renamed from: x */
    public boolean m13806x() {
        int iM13807y = m13807y();
        if (iM13807y != 3 && iM13807y != 2) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public void m13742a(String str) {
        m13745a("k_cu_p_ver_n", str);
    }

    /* renamed from: b */
    public final String m13751b(String str, String str2) {
        return this.f13749c.getString(str, str2);
    }

    /* renamed from: c */
    public void m13760c(boolean z9) {
        m13746a("k_is_rep_im_e", z9);
    }

    /* renamed from: d */
    public void m13765d(String str) {
        m13745a("k_rep_al", str);
    }

    /* renamed from: e */
    public void m13769e(String str) {
        m13745a("k_rep_f_if", str);
    }

    /* renamed from: f */
    public void m13774f(String str) {
        m13745a("k_last_ds_d", str);
    }

    /* renamed from: g */
    public void m13779g(String str) {
        m13745a("k_gd_p", str);
    }

    /* renamed from: h */
    public void m13784h(boolean z9) {
        m13746a("k_is_rep_o_i", z9);
    }

    /* renamed from: a */
    public final void m13743a(String str, int i9) {
        this.f13750d.putInt(str, i9);
        this.f13750d.commit();
    }

    /* renamed from: b */
    public void m13752b(int i9) {
        if (i9 <= 0) {
            return;
        }
        m13743a("k_t_c_p", i9);
    }

    /* renamed from: c */
    public boolean m13761c() {
        return m13756b("k_is_rp_mgc", false);
    }

    /* renamed from: d */
    public void m13766d(boolean z9) {
        m13746a("k_is_rp_rg_crc", z9);
    }

    /* renamed from: e */
    public void m13770e(boolean z9) {
        m13746a("k_is_rep_lc_4_p", z9);
    }

    /* renamed from: f */
    public void m13775f(boolean z9) {
        m13746a("k_is_rep_ad", z9);
    }

    /* renamed from: g */
    public void m13780g(boolean z9) {
        m13746a("k_is_rep_im_c", z9);
    }

    /* renamed from: a */
    public final void m13744a(String str, long j9) {
        this.f13750d.putLong(str, j9);
        this.f13750d.commit();
    }

    /* renamed from: b */
    public void m13753b(long j9) {
        if (j9 <= 0) {
            return;
        }
        m13744a("k_pull_p_itl", j9);
    }

    /* renamed from: a */
    public final void m13745a(String str, String str2) {
        this.f13750d.putString(str, str2);
        this.f13750d.commit();
    }

    /* renamed from: b */
    public void m13754b(String str) {
        m13745a("k_ply_s_n", str);
    }

    /* renamed from: a */
    public final void m13746a(String str, boolean z9) {
        this.f13750d.putBoolean(str, z9);
        this.f13750d.commit();
    }

    /* renamed from: b */
    public void m13755b(boolean z9) {
        m13746a("k_is_rep_im_m", z9);
    }

    /* renamed from: a */
    public void m13747a(boolean z9) {
        m13746a("k_is_rep_m", z9);
    }

    /* renamed from: b */
    public final boolean m13756b(String str, boolean z9) {
        return this.f13749c.getBoolean(str, z9);
    }
}
