package com.baidu.mshield.p169x0.p180l;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p169x0.p171d.C5081d;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.l.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5100a {

    /* renamed from: a */
    public SharedPreferences f14443a;

    /* renamed from: b */
    public SharedPreferences.Editor f14444b;

    /* renamed from: c */
    public SharedPreferences f14445c;

    /* renamed from: d */
    public SharedPreferences f14446d;

    /* renamed from: e */
    public SharedPreferences.Editor f14447e;

    /* renamed from: a */
    public void m15707a(String str, String str2) {
        this.f14444b.putString(str, str2);
        this.f14444b.commit();
    }

    /* renamed from: b */
    public void m15713b(String str, String str2) {
        this.f14444b.putString(str, str2);
        this.f14444b.commit();
    }

    /* renamed from: c */
    public String m15715c(String str) {
        return this.f14443a.getString(str, "");
    }

    /* renamed from: d */
    public void m15720d(int i11) {
        this.f14444b.putInt("pl_p_p_itl", i11);
        this.f14444b.commit();
    }

    /* renamed from: e */
    public void m15724e(int i11) {
        this.f14444b.putInt("rst", i11);
        this.f14444b.commit();
    }

    /* renamed from: f */
    public void m15729f(long j11) {
        this.f14447e.putLong("g_u_tk_ti", j11);
        this.f14447e.apply();
    }

    /* renamed from: g */
    public void m15733g(String str) {
        this.f14444b.putString("se-s-v", str);
        this.f14444b.commit();
    }

    /* renamed from: l */
    public int m15738l() {
        JSONObject jSONObjectOptJSONObject;
        try {
            String strM15715c = m15715c("plc62");
            if (!TextUtils.isEmpty(strM15715c) && (jSONObjectOptJSONObject = new JSONObject(strM15715c).optJSONObject("3")) != null) {
                return jSONObjectOptJSONObject.optInt("2", 1);
            }
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
        return 1;
    }

    /* renamed from: c */
    public void m15717c(long j11) {
        this.f14444b.putLong("pl_l_p_p_t", j11);
        this.f14444b.commit();
    }

    /* renamed from: h */
    public long m15734h() {
        return this.f14443a.getLong("l_apd_ti", 0L);
    }

    /* renamed from: i */
    public long m15735i() {
        return this.f14443a.getLong("la_ice_in_t", 0L);
    }

    /* renamed from: j */
    public long m15736j() {
        return this.f14443a.getLong("pl_l_p_p_t", 0L);
    }

    /* renamed from: k */
    public String m15737k() {
        return this.f14445c.getString("re_a_lc", "");
    }

    /* renamed from: m */
    public int m15739m() {
        return this.f14443a.getInt("pl_p_p_itl", 180);
    }

    /* renamed from: n */
    public long m15740n() {
        return this.f14443a.getLong("s_al_tri_t", 0L);
    }

    /* renamed from: o */
    public long m15741o() {
        return this.f14446d.getLong("g_u_tk_ti", 0L);
    }

    /* renamed from: p */
    public String m15742p() {
        return this.f14443a.getString("xgz_wl_sha1", "");
    }

    public C5100a(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("msgzpfc", 4);
            this.f14443a = sharedPreferences;
            this.f14444b = sharedPreferences.edit();
            this.f14445c = context.getSharedPreferences("msre_po_rt", 4);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("msfffppcfg", 4);
            this.f14446d = sharedPreferences2;
            this.f14447e = sharedPreferences2.edit();
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    /* renamed from: a */
    public void m15708a(boolean z11) {
        this.f14444b.putBoolean("s_ph_pl", z11);
        this.f14444b.putLong("s_p_p_t", System.currentTimeMillis());
        this.f14444b.commit();
    }

    /* renamed from: b */
    public String m15710b(String str) {
        return this.f14443a.getString(str, "");
    }

    /* renamed from: d */
    public String m15719d(String str) {
        return this.f14443a.getString("re_net_ali4_" + str, "");
    }

    /* renamed from: e */
    public List<C5101b> m15723e() {
        String string = this.f14445c.getString("re_con", "");
        C5036a.m15291b("re_con==" + string);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            for (String str : string.split("\\|\\|")) {
                if (!TextUtils.isEmpty(str)) {
                    C5101b c5101bM15743a = C5101b.m15743a(str);
                    if (c5101bM15743a == null) {
                        C5036a.m15291b("re_con==empty");
                    } else {
                        C5036a.m15291b("re_con==" + c5101bM15743a.toString());
                        arrayList.add(c5101bM15743a);
                    }
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return arrayList;
        }
    }

    /* renamed from: f */
    public void m15728f(int i11) {
        this.f14444b.putInt("wm_d_c_s", i11);
        this.f14444b.commit();
    }

    /* renamed from: g */
    public void m15732g(int i11) {
        this.f14444b.putInt("wm_in_ma_cco", i11);
        this.f14444b.commit();
    }

    /* renamed from: b */
    public void m15711b(int i11) {
        this.f14444b.putInt("cloud_sw", i11);
        this.f14444b.commit();
    }

    /* renamed from: c */
    public void m15718c(String str, String str2) {
        this.f14444b.putString("re_net_ali4_" + str, str2);
        this.f14444b.commit();
    }

    /* renamed from: d */
    public void m15721d(long j11) {
        this.f14444b.putLong("po_fe_su_la_tm", j11);
        this.f14444b.commit();
    }

    /* renamed from: f */
    public void m15730f(String str) {
        this.f14444b.putString("a_de_ti_in_tm", str);
        this.f14444b.commit();
    }

    /* renamed from: g */
    public int m15731g() {
        JSONObject jSONObjectOptJSONObject;
        try {
            String strM15715c = m15715c("plc03");
            if (!TextUtils.isEmpty(strM15715c) && (jSONObjectOptJSONObject = new JSONObject(strM15715c).optJSONObject("5")) != null) {
                return jSONObjectOptJSONObject.optInt("1", 1);
            }
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
        return 1;
    }

    /* renamed from: a */
    public String m15703a() {
        return this.f14445c.getString("li_pk_s", "");
    }

    /* renamed from: b */
    public int m15709b() {
        return this.f14443a.getInt("apd_inte", 24);
    }

    /* renamed from: c */
    public String m15714c() {
        return this.f14445c.getString("re_a_cv", "");
    }

    /* renamed from: d */
    public boolean m15722d() {
        return this.f14443a.getInt("cloud_sw", 0) == 1;
    }

    /* renamed from: a */
    public String m15704a(String str) {
        return this.f14445c.getString("al_da" + str, "");
    }

    /* renamed from: b */
    public void m15712b(long j11) {
        this.f14444b.putLong("la_ice_in_t", j11);
        this.f14444b.commit();
    }

    /* renamed from: c */
    public void m15716c(int i11) {
        this.f14444b.putInt("ice_inv_int", i11);
        this.f14444b.commit();
    }

    /* renamed from: f */
    public int m15727f() {
        return this.f14443a.getInt("ice_inv_int", 60);
    }

    /* renamed from: a */
    public void m15705a(int i11) {
        this.f14444b.putInt("apd_inte", i11);
        this.f14444b.commit();
    }

    /* renamed from: a */
    public void m15706a(long j11) {
        this.f14444b.putLong("l_apd_ti", j11);
        this.f14444b.commit();
    }

    /* renamed from: e */
    public void m15725e(long j11) {
        this.f14444b.putLong("s_al_tri_t", j11);
        this.f14444b.commit();
    }

    /* renamed from: e */
    public void m15726e(String str) {
        this.f14444b.putString("apd_taid", str);
        this.f14444b.commit();
    }
}
