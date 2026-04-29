package p1000uv;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uv.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40582j {

    /* renamed from: a */
    public static String f148061a = "书仓";

    /* renamed from: b */
    public static String f148062b = "opds_shucang_login_info";

    /* renamed from: c */
    public static String f148063c = "username";

    /* renamed from: d */
    public static String f148064d = "passwd";

    /* renamed from: a */
    public static String[] m165149a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(f148062b, 0);
        if (sharedPreferences == null || sharedPreferences.getString(f148063c, "").equals("")) {
            return null;
        }
        return new String[]{sharedPreferences.getString(f148063c, ""), sharedPreferences.getString(f148064d, "")};
    }

    /* renamed from: b */
    public static void m165150b(Context context, String username, String password) {
        context.getSharedPreferences(f148062b, 0).edit().putString(f148063c, username).putString(f148064d, password).commit();
    }
}
