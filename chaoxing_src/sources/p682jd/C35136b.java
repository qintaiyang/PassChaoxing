package p682jd;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jd.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C35136b {

    /* renamed from: a */
    public static final String f132689a = "cx_rime";

    /* renamed from: b */
    public static Context f132690b;

    /* renamed from: a */
    public static void m139314a() {
        Context context = f132690b;
        if (context == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(f132689a, 0).edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    /* renamed from: b */
    public static boolean m139315b(String str) {
        Context context = f132690b;
        if (context == null) {
            return false;
        }
        return context.getSharedPreferences(f132689a, 0).contains(str);
    }

    /* renamed from: c */
    public static int m139316c(String str, int i11) {
        Context context = f132690b;
        return context != null ? context.getSharedPreferences(f132689a, 0).getInt(str, i11) : i11;
    }

    /* renamed from: d */
    public static long m139317d(String str, long j11) {
        Context context = f132690b;
        return context != null ? context.getSharedPreferences(f132689a, 0).getLong(str, j11) : j11;
    }

    /* renamed from: e */
    public static Object m139318e(String str, Object obj) {
        SharedPreferences sharedPreferences;
        Context context = f132690b;
        if (context == null) {
            return null;
        }
        try {
            sharedPreferences = context.getSharedPreferences(f132689a, 0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (obj instanceof String) {
            return sharedPreferences.getString(str, (String) obj);
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(sharedPreferences.getInt(str, ((Integer) obj).intValue()));
        }
        if (obj instanceof Boolean) {
            return Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) obj).booleanValue()));
        }
        if (obj instanceof Float) {
            return Float.valueOf(sharedPreferences.getFloat(str, ((Float) obj).floatValue()));
        }
        if (obj instanceof Long) {
            return Long.valueOf(sharedPreferences.getLong(str, ((Long) obj).longValue()));
        }
        return null;
    }

    /* renamed from: f */
    public static String m139319f(String str, String str2) {
        Context context = f132690b;
        return context != null ? context.getSharedPreferences(f132689a, 0).getString(str, str2) : str2;
    }

    /* renamed from: g */
    public static Map<String, ?> m139320g(Context context) {
        if (f132690b == null) {
            return null;
        }
        return context.getSharedPreferences(f132689a, 0).getAll();
    }

    /* renamed from: h */
    public static void m139321h(String str, int i11) {
        Context context = f132690b;
        if (context != null) {
            context.getSharedPreferences(f132689a, 0).edit().putInt(str, i11).commit();
        }
    }

    /* renamed from: i */
    public static void m139322i(String str, Object obj) {
        Context context = f132690b;
        if (context == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(f132689a, 0).edit();
        if (obj == null) {
            editorEdit.remove(str);
        } else if (obj instanceof String) {
            editorEdit.putString(str, (String) obj);
        } else if (obj instanceof Integer) {
            editorEdit.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Boolean) {
            editorEdit.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Float) {
            editorEdit.putFloat(str, ((Float) obj).floatValue());
        } else if (obj instanceof Long) {
            editorEdit.putLong(str, ((Long) obj).longValue());
        } else {
            editorEdit.putString(str, obj.toString());
        }
        editorEdit.apply();
    }

    /* renamed from: j */
    public static void m139323j(String str, String str2) {
        Context context = f132690b;
        if (context != null) {
            context.getSharedPreferences(f132689a, 0).edit().putString(str, str2).commit();
        }
    }

    /* renamed from: k */
    public static void m139324k(String str) {
        Context context = f132690b;
        if (context == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(f132689a, 0).edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    /* renamed from: l */
    public static void m139325l(Context context) {
        f132690b = context.getApplicationContext();
    }
}
