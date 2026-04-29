package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.umeng.umcrash.UMCrash;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.bd */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30761bd {

    /* renamed from: A */
    public static final String f117857A = "rtd";

    /* renamed from: B */
    public static final String f117858B = "lepd";

    /* renamed from: C */
    public static final String f117859C = "ccfg";

    /* renamed from: D */
    private static Map<String, String> f117860D = null;

    /* renamed from: E */
    private static String f117861E = null;

    /* renamed from: a */
    public static final String f117862a = "env";

    /* renamed from: b */
    public static final String f117863b = "exp";

    /* renamed from: c */
    public static final String f117864c = "imp";

    /* renamed from: d */
    public static final String f117865d = "ua";

    /* renamed from: e */
    public static final String f117866e = "zc";

    /* renamed from: f */
    public static final String f117867f = "id";

    /* renamed from: g */
    public static final String f117868g = "zf";

    /* renamed from: h */
    public static final String f117869h = "exid";

    /* renamed from: i */
    public static final String f117870i = "ucc";

    /* renamed from: j */
    public static final String f117871j = "ugc";

    /* renamed from: k */
    public static final String f117872k = "usi";

    /* renamed from: l */
    public static final String f117873l = "uso";

    /* renamed from: m */
    public static final String f117874m = "user";

    /* renamed from: n */
    public static final String f117875n = "uspi";

    /* renamed from: o */
    public static final String f117876o = "dtfn";

    /* renamed from: p */
    public static final String f117877p = "pr";

    /* renamed from: q */
    public static final String f117878q = "upg";

    /* renamed from: r */
    public static final String f117879r = "pri";

    /* renamed from: s */
    public static final String f117880s = "probe";

    /* renamed from: t */
    public static final String f117881t = "bl";

    /* renamed from: u */
    public static final String f117882u = "wl";

    /* renamed from: v */
    public static final String f117883v = "subp";

    /* renamed from: w */
    public static final String f117884w = "subua";

    /* renamed from: x */
    public static final String f117885x = "sta";

    /* renamed from: y */
    public static final String f117886y = "emi";

    /* renamed from: z */
    public static final String f117887z = "sli";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.bd$a */
    public static class a {

        /* renamed from: a */
        private static final C30761bd f117888a = new C30761bd();

        private a() {
        }
    }

    /* renamed from: a */
    public void m125246a(String str) {
        if (!TextUtils.isEmpty(str) && TextUtils.isEmpty(f117861E)) {
            if (str.length() > 3) {
                f117861E = str.substring(0, 3) + "_";
                return;
            }
            f117861E = str + "_";
        }
    }

    /* renamed from: b */
    public String m125247b(String str) {
        if (!f117860D.containsKey(str)) {
            return "";
        }
        String str2 = f117860D.get(str);
        if (!f117863b.equalsIgnoreCase(str) && !f117864c.equalsIgnoreCase(str) && !f117886y.equalsIgnoreCase(str)) {
            return f117861E + str2;
        }
        return C3734b.f7400h + f117861E + str2.substring(1);
    }

    static {
        HashMap map = new HashMap();
        f117860D = map;
        f117861E = "";
        map.put(f117862a, "envelope");
        f117860D.put(f117863b, ".umeng");
        f117860D.put(f117864c, ".imprint");
        f117860D.put(f117865d, "ua.db");
        f117860D.put(f117866e, "umeng_zero_cache.db");
        f117860D.put("id", "umeng_it.cache");
        f117860D.put(f117868g, "umeng_zcfg_flag");
        f117860D.put(f117869h, "exid.dat");
        f117860D.put(f117870i, "umeng_common_config");
        f117860D.put(f117871j, "umeng_general_config");
        f117860D.put(f117872k, UMCrash.KEY_CALLBACK_SESSION_ID);
        f117860D.put(f117873l, "umeng_sp_oaid");
        f117860D.put("user", "mobclick_agent_user_");
        f117860D.put(f117875n, "umeng_subprocess_info");
        f117860D.put(f117876o, "delayed_transmission_flag_new");
        f117860D.put("pr", "umeng_policy_result_flag");
        f117860D.put(f117878q, "um_policy_grant");
        f117860D.put(f117879r, "um_pri");
        f117860D.put(f117880s, "UM_PROBE_DATA");
        f117860D.put(f117881t, "ekv_bl");
        f117860D.put(f117882u, "ekv_wl");
        f117860D.put(f117883v, C30837g.f118400a);
        f117860D.put(f117884w, "ua_");
        f117860D.put(f117885x, "stateless");
        f117860D.put(f117886y, ".emitter");
        f117860D.put(f117887z, "um_slmode_sp");
        f117860D.put(f117857A, "um_rtd_conf");
        f117860D.put(f117858B, "");
        f117860D.put(f117859C, ".dmpvedpogjhejs.cfg");
    }

    private C30761bd() {
    }

    /* renamed from: a */
    public void m125245a() {
        f117861E = "";
    }

    /* renamed from: b */
    public static C30761bd m125244b() {
        return a.f117888a;
    }
}
