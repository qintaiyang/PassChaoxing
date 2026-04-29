package tg;

import android.content.Context;
import android.preference.PreferenceManager;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26107m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tg.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C40282a {

    /* renamed from: a */
    public static final String f146750a = "first_launch_time";

    /* renamed from: b */
    public static final String f146751b = "first_launch_version";

    /* renamed from: c */
    public static final String f146752c = "first_loadGroup_time";

    /* renamed from: d */
    public static final String f146753d = "first_loadTopic_time";

    /* renamed from: b */
    public static String m163625b(Context context, String preStr) {
        return preStr + C26107m.m106669b(AccountManager.m97946E().m97969F().getFid()) + "_" + C26107m.m106669b(AccountManager.m97946E().m97969F().getUid());
    }

    /* renamed from: c */
    public static long m163626c(Context context, String key) {
        return m163627d(context, key, 0L);
    }

    /* renamed from: a */
    public static int m163624a(Context context, String key) {
        return PreferenceManager.getDefaultSharedPreferences(context).getInt(key, 0);
    }

    /* renamed from: d */
    public static long m163627d(Context context, String key, long defaultValue) {
        return PreferenceManager.getDefaultSharedPreferences(context).getLong(key, defaultValue);
    }

    /* renamed from: e */
    public static String m163628e(Context context, String key) {
        return PreferenceManager.getDefaultSharedPreferences(context).getString(key, null);
    }

    /* renamed from: f */
    public static String m163629f(Context context, String key, String defaultValue) {
        return PreferenceManager.getDefaultSharedPreferences(context).getString(key, defaultValue);
    }

    /* renamed from: g */
    public static void m163630g(Context context, String key, int value) {
        PreferenceManager.getDefaultSharedPreferences(context).edit().putInt(key, value).commit();
    }

    /* renamed from: h */
    public static void m163631h(Context context, String key, long value) {
        PreferenceManager.getDefaultSharedPreferences(context).edit().putLong(key, value).commit();
    }

    /* renamed from: i */
    public static void m163632i(Context context, String key, String value) {
        PreferenceManager.getDefaultSharedPreferences(context).edit().putString(key, value).commit();
    }
}
