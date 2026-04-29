package p1161zl;

import android.content.Context;
import com.chaoxing.mobile.settings.C22007t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zl.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41950c {

    /* renamed from: a */
    public static final String f152412a = "rss_shared_data";

    /* renamed from: b */
    public static final String f152413b = "subscription_version";

    /* renamed from: c */
    public static final String f152414c = "sub_refresh_version";

    /* renamed from: d */
    public static final String f152415d = "favorite_version";

    /* renamed from: e */
    public static final String f152416e = "helper_add";

    /* renamed from: f */
    public static final String f152417f = "helper_slide_change_page";

    /* renamed from: g */
    public static final String f152418g = "helper_edit_item";

    /* renamed from: h */
    public static final String f152419h = "helper_back_home";

    /* renamed from: i */
    public static final String f152420i = "heler_left_right_change_page";

    /* renamed from: j */
    public static final String f152421j = "ignore_version_code";

    /* renamed from: k */
    public static final String f152422k = "ignore_version_name";

    /* renamed from: l */
    public static final String f152423l = "my_style";

    /* renamed from: m */
    public static final String f152424m = "my_site_cover_moved";

    /* renamed from: n */
    public static final String f152425n = "opds_cover_moved";

    /* renamed from: o */
    public static final String f152426o = "is_first_open_np";

    /* renamed from: a */
    public static long m169847a(Context con) {
        return con.getSharedPreferences(f152412a, 0).getLong(f152415d, 0L);
    }

    /* renamed from: b */
    public static int m169848b(Context con) {
        return con.getSharedPreferences(f152412a, 0).getInt(f152421j, 0);
    }

    /* renamed from: c */
    public static String m169849c(Context con) {
        return con.getSharedPreferences(f152412a, 0).getString(f152422k, "");
    }

    /* renamed from: d */
    public static int m169850d(Context con) {
        return con.getSharedPreferences(f152412a, 0).getInt(f152423l, C22007t.f81274b);
    }

    /* renamed from: e */
    public static long m169851e(Context con) {
        return con.getSharedPreferences(f152412a, 0).getLong(f152414c, 0L);
    }

    /* renamed from: f */
    public static long m169852f(Context con) {
        return con.getSharedPreferences(f152412a, 0).getLong(f152413b, 0L);
    }

    /* renamed from: g */
    public static boolean m169853g(Context con) {
        return con.getSharedPreferences(f152412a, 0).getBoolean(f152426o, true);
    }

    /* renamed from: h */
    public static boolean m169854h(Context con) {
        return con.getSharedPreferences(f152412a, 0).getBoolean(f152425n, false);
    }

    /* renamed from: i */
    public static boolean m169855i(Context con) {
        return con.getSharedPreferences(f152412a, 0).getBoolean(f152424m, false);
    }

    /* renamed from: j */
    public static void m169856j(Context con, long version) {
        if (con != null) {
            con.getSharedPreferences(f152412a, 0).edit().putLong(f152415d, version).commit();
        }
    }

    /* renamed from: k */
    public static void m169857k(Context con, int version) {
        if (con != null) {
            con.getSharedPreferences(f152412a, 0).edit().putInt(f152421j, version).commit();
        }
    }

    /* renamed from: l */
    public static void m169858l(Context con, String versionName) {
        if (con != null) {
            con.getSharedPreferences(f152412a, 0).edit().putString(f152422k, versionName).commit();
        }
    }

    /* renamed from: m */
    public static void m169859m(Context con) {
        if (con != null) {
            con.getSharedPreferences(f152412a, 0).edit().putBoolean(f152426o, false).commit();
        }
    }

    /* renamed from: n */
    public static void m169860n(Context context, int style) {
        if (context != null) {
            context.getSharedPreferences(f152412a, 0).edit().putInt(f152423l, style).commit();
        }
    }

    /* renamed from: o */
    public static void m169861o(Context context) {
        if (context != null) {
            context.getSharedPreferences(f152412a, 0).edit().putBoolean(f152425n, true).commit();
        }
    }

    /* renamed from: p */
    public static void m169862p(Context context) {
        if (context != null) {
            context.getSharedPreferences(f152412a, 0).edit().putBoolean(f152424m, true).commit();
        }
    }

    /* renamed from: q */
    public static void m169863q(Context con, long version) {
        if (con != null) {
            con.getSharedPreferences(f152412a, 0).edit().putLong(f152414c, version).commit();
        }
    }

    /* renamed from: r */
    public static void m169864r(Context con, long version) {
        if (con != null) {
            con.getSharedPreferences(f152412a, 0).edit().putLong(f152413b, version).commit();
        }
    }
}
