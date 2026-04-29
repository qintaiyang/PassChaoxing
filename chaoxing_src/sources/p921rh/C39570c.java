package p921rh;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import tg.C40282a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rh.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C39570c extends C40282a {

    /* renamed from: e */
    public static final String f143602e = "feedback_last_load_id_";

    /* renamed from: f */
    public static final String f143603f = "message_center_un_read_msg_count_";

    /* renamed from: g */
    public static final String f143604g = "feedback_un_read_msg_count_";

    /* renamed from: h */
    public static final String f143605h = "read_mark_failed_id_";

    /* renamed from: i */
    public static final String f143606i = "user_avatar_";

    /* renamed from: j */
    public static final String f143607j = "user_mini_avatar_";

    /* renamed from: k */
    public static int m160533k(Context context) {
        if (context == null) {
            return 0;
        }
        return PreferenceManager.getDefaultSharedPreferences(context).getInt(C40282a.m163625b(context, f143605h), 0);
    }

    /* renamed from: l */
    public static int m160534l(Context context) {
        if (context == null) {
            return 0;
        }
        return PreferenceManager.getDefaultSharedPreferences(context).getInt(C40282a.m163625b(context, f143604g), 0);
    }

    /* renamed from: j */
    public static String m160532j(Context context) {
        return context == null ? "" : PreferenceManager.getDefaultSharedPreferences(context).getString(C40282a.m163625b(context, f143602e), "");
    }

    /* renamed from: m */
    public static void m160535m(Context context, String lastLoadId) {
        if (context == null) {
            return;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        defaultSharedPreferences.edit().putString(C40282a.m163625b(context, f143602e), lastLoadId).commit();
    }

    /* renamed from: n */
    public static void m160536n(Context context, int id2) {
        if (context == null) {
            return;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        defaultSharedPreferences.edit().putInt(C40282a.m163625b(context, f143605h), id2).commit();
    }

    /* renamed from: o */
    public static void m160537o(Context context, int count) {
        if (context == null) {
            return;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        defaultSharedPreferences.edit().putInt(C40282a.m163625b(context, f143604g), count).commit();
    }
}
