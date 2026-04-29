package p583fs;

import android.content.Context;
import android.content.SharedPreferences;
import com.chaoxing.study.account.AccountManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fs.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33132a {

    /* renamed from: a */
    public static SharedPreferences f127375a = null;

    /* renamed from: b */
    public static final String f127376b = "sp_blacklist_person";

    /* renamed from: c */
    public static final String f127377c = "black_person_lastvalue";

    /* renamed from: d */
    public static final String f127378d = "black_person_lastauxvalue";

    /* renamed from: e */
    public static final String f127379e = "blacked_person_lastvalue";

    /* renamed from: f */
    public static final String f127380f = "blacked_person_lastauxvalue";

    /* renamed from: g */
    public static final String f127381g = "first_sync_blacked_person";

    /* renamed from: g */
    public static SharedPreferences m134535g(Context mContext) {
        if (f127375a == null) {
            f127375a = mContext.getApplicationContext().getSharedPreferences(f127376b, 0);
        }
        return f127375a;
    }

    /* renamed from: a */
    public static void m134529a(Context context) {
        m134535g(context).edit().clear().commit();
    }

    /* renamed from: b */
    public static void m134530b(Context context) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String str = puid + "_" + f127377c;
        String str2 = puid + "_" + f127378d;
        m134535g(context).edit().remove(str).commit();
        m134535g(context).edit().remove(str2).commit();
    }

    /* renamed from: c */
    public static void m134531c(Context context) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        String str = puid + "_" + f127379e;
        String str2 = puid + "_" + f127380f;
        m134535g(context).edit().remove(str).commit();
        m134535g(context).edit().remove(str2).commit();
    }

    /* renamed from: d */
    public static String m134532d(Context context, boolean isBlacked) {
        String str;
        String str2 = AccountManager.m97946E().m97969F().getPuid() + "_";
        if (isBlacked) {
            str = str2 + f127380f;
        } else {
            str = str2 + f127378d;
        }
        return m134535g(context).getString(str, "");
    }

    /* renamed from: e */
    public static String m134533e(Context context, boolean isBlacked) {
        String str;
        String str2 = AccountManager.m97946E().m97969F().getPuid() + "_";
        if (isBlacked) {
            str = str2 + f127379e;
        } else {
            str = str2 + f127377c;
        }
        return m134535g(context).getString(str, "");
    }

    /* renamed from: f */
    public static boolean m134534f(Context context) {
        boolean z11 = m134535g(context).getBoolean(AccountManager.m97946E().m97969F().getPuid() + "_" + f127381g, false);
        if (!z11) {
            m134531c(context);
        }
        return z11;
    }

    /* renamed from: h */
    public static void m134536h(Context context, boolean isBlacked, String lastauxvalue) {
        String str;
        String str2 = AccountManager.m97946E().m97969F().getPuid() + "_";
        if (isBlacked) {
            str = str2 + f127380f;
        } else {
            str = str2 + f127378d;
        }
        m134535g(context).edit().putString(str, lastauxvalue).commit();
    }

    /* renamed from: i */
    public static void m134537i(Context context, boolean isBlacked, String lastvalue) {
        String str;
        String str2 = AccountManager.m97946E().m97969F().getPuid() + "_";
        if (isBlacked) {
            str = str2 + f127379e;
        } else {
            str = str2 + f127377c;
        }
        m134535g(context).edit().putString(str, lastvalue).commit();
    }

    /* renamed from: j */
    public static void m134538j(Context context) {
        m134535g(context).edit().putBoolean(AccountManager.m97946E().m97969F().getPuid() + "_" + f127381g, true).commit();
    }
}
