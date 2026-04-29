package ie;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: ie.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33967m {
    /* renamed from: G */
    public static SharedPreferences.Editor m137193G(Context context, String spName) {
        return context.getSharedPreferences(spName, 0).edit();
    }

    /* renamed from: D */
    public static void m137190D(final Context context, final String spName, final String key, final Object value) {
        if (context != null) {
            try {
                if (C33960f.m137139o(spName) && C33960f.m137139o(key)) {
                    SharedPreferences.Editor editorEdit = context.getSharedPreferences(spName, 0).edit();
                    if (value == null) {
                        m137192F(context, spName, key);
                        return;
                    }
                    if (value instanceof String) {
                        editorEdit.putString(key, (String) value).apply();
                        return;
                    }
                    if (value instanceof Set) {
                        editorEdit.putStringSet(key, (Set) value).apply();
                        return;
                    }
                    if (value instanceof Boolean) {
                        editorEdit.putBoolean(key, ((Boolean) value).booleanValue()).apply();
                        return;
                    }
                    if (value instanceof Integer) {
                        editorEdit.putInt(key, ((Integer) value).intValue()).apply();
                    } else if (value instanceof Long) {
                        editorEdit.putLong(key, ((Long) value).longValue()).apply();
                    } else if (value instanceof Float) {
                        editorEdit.putFloat(key, ((Float) value).floatValue()).apply();
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* renamed from: F */
    public static void m137192F(Context context, String spName, String key) {
        if (context != null) {
            try {
                if (C33960f.m137139o(spName)) {
                    context.getSharedPreferences(spName, 0).edit().remove(key).apply();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public static void m137196c(Context context, String spName) {
        if (context != null) {
            try {
                if (C33960f.m137139o(spName)) {
                    context.getSharedPreferences(spName, 0).edit().clear().apply();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: e */
    public static Map<String, ?> m137198e(Context context, String spName) {
        return (context == null || !C33960f.m137139o(spName)) ? new HashMap() : context.getSharedPreferences(spName, 0).getAll();
    }

    /* renamed from: f */
    public static boolean m137199f(Context context, String spName, String key, boolean defaultValue) {
        if (context != null) {
            try {
                if (C33960f.m137139o(spName) && C33960f.m137139o(key)) {
                    return context.getSharedPreferences(spName, 0).getBoolean(key, defaultValue);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return defaultValue;
    }

    /* renamed from: i */
    public static float m137202i(Context context, String spName, String key, float defaultValue) {
        if (context != null) {
            try {
                if (C33960f.m137139o(spName) && C33960f.m137139o(key)) {
                    return context.getSharedPreferences(spName, 0).getFloat(key, defaultValue);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return defaultValue;
    }

    /* renamed from: k */
    public static int m137204k(Context context, String spName, String key, int defaultValue) {
        if (context != null) {
            try {
                if (C33960f.m137139o(spName) && C33960f.m137139o(key)) {
                    return context.getSharedPreferences(spName, 0).getInt(key, defaultValue);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return defaultValue;
    }

    /* renamed from: m */
    public static long m137206m(Context context, String spName, String key, long defaultValue) {
        if (context != null) {
            try {
                if (C33960f.m137139o(spName) && C33960f.m137139o(key)) {
                    return context.getSharedPreferences(spName, 0).getLong(key, defaultValue);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return defaultValue;
    }

    /* renamed from: o */
    public static String m137208o(Context context, String spName, String key, String defaultValue) {
        if (context != null) {
            try {
                if (C33960f.m137139o(spName) && C33960f.m137139o(key)) {
                    return context.getSharedPreferences(spName, 0).getString(key, defaultValue);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return defaultValue;
    }

    /* renamed from: p */
    public static Set<String> m137209p(Context context, String spName, String key, Set<String> defaultValue) {
        if (context != null) {
            try {
                if (C33960f.m137139o(spName) && C33960f.m137139o(key)) {
                    return context.getSharedPreferences(spName, 0).getStringSet(key, defaultValue);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return defaultValue;
    }

    /* renamed from: A */
    public static void m137187A(Context context, String spName, String key, String value) {
        m137190D(context, spName, key, value);
    }

    /* renamed from: B */
    public static void m137188B(Context context, String spName, String key, Set<String> value) {
        m137190D(context, spName, key, value);
    }

    /* renamed from: C */
    public static void m137189C(Context context, String key, Set<String> value) {
        m137188B(context, m137194a(context), key, value);
    }

    /* renamed from: E */
    public static void m137191E(Context context, String key) {
        m137192F(context, m137194a(context), key);
    }

    /* renamed from: a */
    public static String m137194a(Context context) {
        return context.getPackageName();
    }

    /* renamed from: b */
    public static void m137195b(Context context) {
        m137196c(context, m137194a(context));
    }

    /* renamed from: d */
    public static Map<String, ?> m137197d(Context context) {
        return m137198e(context, m137194a(context));
    }

    /* renamed from: g */
    public static boolean m137200g(Context context, String key, boolean defaultValue) {
        return m137199f(context, m137194a(context), key, defaultValue);
    }

    /* renamed from: h */
    public static float m137201h(Context context, String key, float defaultValue) {
        return m137202i(context, m137194a(context), key, defaultValue);
    }

    /* renamed from: j */
    public static int m137203j(Context context, String key, int defaultValue) {
        return m137204k(context, m137194a(context), key, defaultValue);
    }

    /* renamed from: l */
    public static long m137205l(Context context, String key, long defaultValue) {
        return m137206m(context, m137194a(context), key, defaultValue);
    }

    /* renamed from: n */
    public static String m137207n(Context context, String key, String defaultValue) {
        return m137208o(context, m137194a(context), key, defaultValue);
    }

    /* renamed from: q */
    public static Set<String> m137210q(Context context, String key, Set<String> defaultValue) {
        return m137209p(context, m137194a(context), key, defaultValue);
    }

    /* renamed from: r */
    public static void m137211r(Context context, String spName, String key, boolean value) {
        m137190D(context, spName, key, Boolean.valueOf(value));
    }

    /* renamed from: s */
    public static void m137212s(Context context, String key, boolean value) {
        m137211r(context, m137194a(context), key, value);
    }

    /* renamed from: t */
    public static void m137213t(Context context, String key, float value) {
        m137214u(context, m137194a(context), key, value);
    }

    /* renamed from: u */
    public static void m137214u(Context context, String spName, String key, float value) {
        m137190D(context, spName, key, Float.valueOf(value));
    }

    /* renamed from: v */
    public static void m137215v(Context context, String key, int value) {
        m137216w(context, m137194a(context), key, value);
    }

    /* renamed from: w */
    public static void m137216w(Context context, String spName, String key, int value) {
        m137190D(context, spName, key, Integer.valueOf(value));
    }

    /* renamed from: x */
    public static void m137217x(Context context, String key, long value) {
        m137218y(context, m137194a(context), key, value);
    }

    /* renamed from: y */
    public static void m137218y(Context context, String spName, String key, long value) {
        m137190D(context, spName, key, Long.valueOf(value));
    }

    /* renamed from: z */
    public static void m137219z(Context context, String key, String value) {
        m137187A(context, m137194a(context), key, value);
    }
}
