package com.baidu.mshield.p136x0.p147l;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.geofence.GeoFence;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p136x0.p138d.C4555d;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import p179d1.InterfaceC5687r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.l.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4574a {

    /* renamed from: a */
    public SharedPreferences f12716a;

    /* renamed from: b */
    public SharedPreferences.Editor f12717b;

    /* renamed from: c */
    public SharedPreferences f12718c;

    /* renamed from: d */
    public SharedPreferences f12719d;

    /* renamed from: e */
    public SharedPreferences.Editor f12720e;

    /* renamed from: a */
    public void m12426a(String str, String str2) {
        this.f12717b.putString(str, str2);
        this.f12717b.commit();
    }

    /* renamed from: b */
    public void m12432b(String str, String str2) {
        this.f12717b.putString(str, str2);
        this.f12717b.commit();
    }

    /* renamed from: c */
    public String m12434c(String str) {
        return this.f12716a.getString(str, "");
    }

    /* renamed from: d */
    public void m12439d(int i9) {
        this.f12717b.putInt("pl_p_p_itl", i9);
        this.f12717b.commit();
    }

    /* renamed from: e */
    public void m12443e(int i9) {
        this.f12717b.putInt("rst", i9);
        this.f12717b.commit();
    }

    /* renamed from: f */
    public void m12448f(long j9) {
        this.f12720e.putLong("g_u_tk_ti", j9);
        this.f12720e.apply();
    }

    /* renamed from: g */
    public void m12452g(String str) {
        this.f12717b.putString("se-s-v", str);
        this.f12717b.commit();
    }

    /* renamed from: l */
    public int m12457l() {
        JSONObject jSONObjectOptJSONObject;
        try {
            String strM12434c = m12434c("plc62");
            if (!TextUtils.isEmpty(strM12434c) && (jSONObjectOptJSONObject = new JSONObject(strM12434c).optJSONObject("3")) != null) {
                return jSONObjectOptJSONObject.optInt("2", 1);
            }
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
        return 1;
    }

    /* renamed from: c */
    public void m12436c(long j9) {
        this.f12717b.putLong("pl_l_p_p_t", j9);
        this.f12717b.commit();
    }

    /* renamed from: h */
    public long m12453h() {
        return this.f12716a.getLong("l_apd_ti", 0L);
    }

    /* renamed from: i */
    public long m12454i() {
        return this.f12716a.getLong("la_ice_in_t", 0L);
    }

    /* renamed from: j */
    public long m12455j() {
        return this.f12716a.getLong("pl_l_p_p_t", 0L);
    }

    /* renamed from: k */
    public String m12456k() {
        return this.f12718c.getString("re_a_lc", "");
    }

    /* renamed from: m */
    public int m12458m() {
        return this.f12716a.getInt("pl_p_p_itl", InterfaceC5687r.f17547g1);
    }

    /* renamed from: n */
    public long m12459n() {
        return this.f12716a.getLong("s_al_tri_t", 0L);
    }

    /* renamed from: o */
    public long m12460o() {
        return this.f12719d.getLong("g_u_tk_ti", 0L);
    }

    /* renamed from: p */
    public String m12461p() {
        return this.f12716a.getString("xgz_wl_sha1", "");
    }

    public C4574a(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("msgzpfc", 4);
            this.f12716a = sharedPreferences;
            this.f12717b = sharedPreferences.edit();
            this.f12718c = context.getSharedPreferences("msre_po_rt", 4);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("msfffppcfg", 4);
            this.f12719d = sharedPreferences2;
            this.f12720e = sharedPreferences2.edit();
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    /* renamed from: a */
    public void m12427a(boolean z9) {
        this.f12717b.putBoolean("s_ph_pl", z9);
        this.f12717b.putLong("s_p_p_t", System.currentTimeMillis());
        this.f12717b.commit();
    }

    /* renamed from: b */
    public String m12429b(String str) {
        return this.f12716a.getString(str, "");
    }

    /* renamed from: d */
    public String m12438d(String str) {
        return this.f12716a.getString("re_net_ali4_" + str, "");
    }

    /* renamed from: e */
    public List<C4575b> m12442e() {
        String string = this.f12718c.getString("re_con", "");
        C4510a.m12010b("re_con==" + string);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            for (String str : string.split("\\|\\|")) {
                if (!TextUtils.isEmpty(str)) {
                    C4575b c4575bM12462a = C4575b.m12462a(str);
                    if (c4575bM12462a == null) {
                        C4510a.m12010b("re_con==empty");
                    } else {
                        C4510a.m12010b("re_con==" + c4575bM12462a.toString());
                        arrayList.add(c4575bM12462a);
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return arrayList;
        }
    }

    /* renamed from: f */
    public void m12447f(int i9) {
        this.f12717b.putInt("wm_d_c_s", i9);
        this.f12717b.commit();
    }

    /* renamed from: g */
    public void m12451g(int i9) {
        this.f12717b.putInt("wm_in_ma_cco", i9);
        this.f12717b.commit();
    }

    /* renamed from: b */
    public void m12430b(int i9) {
        this.f12717b.putInt("cloud_sw", i9);
        this.f12717b.commit();
    }

    /* renamed from: c */
    public void m12437c(String str, String str2) {
        this.f12717b.putString("re_net_ali4_" + str, str2);
        this.f12717b.commit();
    }

    /* renamed from: d */
    public void m12440d(long j9) {
        this.f12717b.putLong("po_fe_su_la_tm", j9);
        this.f12717b.commit();
    }

    /* renamed from: f */
    public void m12449f(String str) {
        this.f12717b.putString("a_de_ti_in_tm", str);
        this.f12717b.commit();
    }

    /* renamed from: g */
    public int m12450g() {
        JSONObject jSONObjectOptJSONObject;
        try {
            String strM12434c = m12434c("plc03");
            if (!TextUtils.isEmpty(strM12434c) && (jSONObjectOptJSONObject = new JSONObject(strM12434c).optJSONObject(GeoFence.BUNDLE_KEY_FENCE)) != null) {
                return jSONObjectOptJSONObject.optInt("1", 1);
            }
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
        return 1;
    }

    /* renamed from: a */
    public String m12422a() {
        return this.f12718c.getString("li_pk_s", "");
    }

    /* renamed from: b */
    public int m12428b() {
        return this.f12716a.getInt("apd_inte", 24);
    }

    /* renamed from: c */
    public String m12433c() {
        return this.f12718c.getString("re_a_cv", "");
    }

    /* renamed from: d */
    public boolean m12441d() {
        return this.f12716a.getInt("cloud_sw", 0) == 1;
    }

    /* renamed from: a */
    public String m12423a(String str) {
        return this.f12718c.getString("al_da" + str, "");
    }

    /* renamed from: b */
    public void m12431b(long j9) {
        this.f12717b.putLong("la_ice_in_t", j9);
        this.f12717b.commit();
    }

    /* renamed from: c */
    public void m12435c(int i9) {
        this.f12717b.putInt("ice_inv_int", i9);
        this.f12717b.commit();
    }

    /* renamed from: f */
    public int m12446f() {
        return this.f12716a.getInt("ice_inv_int", 60);
    }

    /* renamed from: a */
    public void m12424a(int i9) {
        this.f12717b.putInt("apd_inte", i9);
        this.f12717b.commit();
    }

    /* renamed from: a */
    public void m12425a(long j9) {
        this.f12717b.putLong("l_apd_ti", j9);
        this.f12717b.commit();
    }

    /* renamed from: e */
    public void m12444e(long j9) {
        this.f12717b.putLong("s_al_tri_t", j9);
        this.f12717b.commit();
    }

    /* renamed from: e */
    public void m12445e(String str) {
        this.f12717b.putString("apd_taid", str);
        this.f12717b.commit();
    }
}
