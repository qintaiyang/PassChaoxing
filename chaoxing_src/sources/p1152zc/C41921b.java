package p1152zc;

import android.content.res.Resources;
import android.graphics.Color;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zc.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41921b {
    /* renamed from: c */
    public static boolean m169587c(String str) {
        return m169588d(str, false);
    }

    /* renamed from: e */
    public static boolean m169589e(Map<String, ?> map, String str) {
        return m169590f(map, str, false);
    }

    /* renamed from: m */
    public static float m169597m(String str) {
        return m169598n(str, 0.0f);
    }

    /* renamed from: o */
    public static float m169599o(Map<String, ?> map, String str) {
        return m169600p(map, str, 0.0f);
    }

    /* renamed from: q */
    public static int m169601q(String str) {
        return m169602r(str, 0);
    }

    /* renamed from: s */
    public static int m169603s(Map<String, ?> map, String str) {
        return m169604t(map, str, 0);
    }

    /* renamed from: w */
    public static int m169607w(String str) {
        return m169608x(str, 0);
    }

    /* renamed from: x */
    public static int m169608x(String str, int i11) {
        return (int) ((m169598n(str, i11) * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: y */
    public static int m169609y(Map<String, ?> map, String str) {
        return m169610z(map, str, 0.0f);
    }

    /* renamed from: A */
    public static String m169581A(String str) {
        return m169582B(str, "");
    }

    /* renamed from: C */
    public static String m169583C(Map<String, ?> map, String str) {
        return m169584D(map, str, "");
    }

    /* renamed from: a */
    public static int m169585a(Object obj) {
        if (obj == null || (obj instanceof Integer)) {
            return 0;
        }
        if (obj instanceof Long) {
            return ((Long) obj).intValue();
        }
        try {
            String string = obj.toString();
            if (!string.matches(".*[.\\\\/].*")) {
                String lowerCase = string.toLowerCase(Locale.getDefault());
                if (lowerCase.startsWith("0x")) {
                    if (lowerCase.length() == 3 || lowerCase.length() == 4) {
                        lowerCase = String.format("#%02x000000", Long.decode(lowerCase.substring(2)));
                    } else if (lowerCase.length() < 8) {
                        lowerCase = String.format("#%06x", Long.decode(lowerCase.substring(2)));
                    } else if (lowerCase.length() == 9) {
                        lowerCase = "#0" + lowerCase.substring(2);
                    }
                }
                if (lowerCase.matches("(0x|#)?[a-f0-9]+")) {
                    return Color.parseColor(lowerCase.replace("0x", "#"));
                }
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    /* renamed from: i */
    public static double m169593i(String str) {
        return m169594j(str, 0.0d);
    }

    /* renamed from: k */
    public static double m169595k(Map<String, ?> map, String str) {
        return m169596l(map, str, 0.0d);
    }

    /* renamed from: B */
    public static String m169582B(String str, String str2) {
        Object obj;
        Map<String, ?> mapM169623h = C41924e.m169615b().m169623h();
        if (mapM169623h != null && mapM169623h.containsKey(str) && (obj = mapM169623h.get(str)) != null) {
            try {
                return String.valueOf(obj);
            } catch (Exception unused) {
            }
        }
        return str2;
    }

    /* renamed from: D */
    public static String m169584D(Map<String, ?> map, String str, String str2) {
        Map<String, ?> mapM169623h;
        Object obj = map.get(str);
        if (obj == null && (mapM169623h = C41924e.m169615b().m169623h()) != null && mapM169623h.containsKey(str)) {
            obj = mapM169623h.get(str);
        }
        if (obj != null) {
            return String.valueOf(obj);
        }
        return str2;
    }

    /* renamed from: b */
    public static Object m169586b(String str) {
        Map<String, ?> mapM169623h = C41924e.m169615b().m169623h();
        if (mapM169623h != null && mapM169623h.containsKey(str)) {
            return mapM169623h.get(str);
        }
        return null;
    }

    /* renamed from: d */
    public static boolean m169588d(String str, boolean z11) {
        Map<String, ?> mapM169623h = C41924e.m169615b().m169623h();
        if (mapM169623h != null && mapM169623h.containsKey(str) && mapM169623h.get(str) != null) {
            try {
                return Boolean.parseBoolean(str);
            } catch (Exception unused) {
            }
        }
        return z11;
    }

    /* renamed from: f */
    public static boolean m169590f(Map<String, ?> map, String str, boolean z11) {
        Map<String, ?> mapM169623h;
        Object obj = map.get(str);
        if (obj == null && (mapM169623h = C41924e.m169615b().m169623h()) != null && mapM169623h.containsKey(str)) {
            obj = mapM169623h.get(str);
        }
        if (obj != null) {
            try {
                return Boolean.parseBoolean(obj.toString());
            } catch (Exception unused) {
            }
        }
        return z11;
    }

    /* renamed from: g */
    public static int m169591g(String str) {
        Integer num = C41924e.m169615b().m169619d().get(str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* renamed from: h */
    public static int m169592h(Map<String, ?> map, String str) {
        Integer num;
        Object obj = map.get(str);
        Map<String, Integer> mapM169619d = C41924e.m169615b().m169619d();
        if (obj == null) {
            Integer num2 = mapM169619d.get(str);
            if (num2 != null) {
                return num2.intValue();
            }
        } else if ((obj instanceof String) && mapM169619d.containsKey(obj) && (num = mapM169619d.get(obj)) != null) {
            return num.intValue();
        }
        return m169585a(obj);
    }

    /* renamed from: j */
    public static double m169594j(String str, double d11) {
        Object obj;
        Map<String, ?> mapM169623h = C41924e.m169615b().m169623h();
        if (mapM169623h != null && mapM169623h.containsKey(str) && (obj = mapM169623h.get(str)) != null) {
            try {
                return Double.parseDouble(obj.toString());
            } catch (Exception unused) {
            }
        }
        return d11;
    }

    /* renamed from: l */
    public static double m169596l(Map<String, ?> map, String str, double d11) {
        Map<String, ?> mapM169623h;
        Object obj = map.get(str);
        if (obj == null && (mapM169623h = C41924e.m169615b().m169623h()) != null && mapM169623h.containsKey(str)) {
            obj = mapM169623h.get(str);
        }
        if (obj != null) {
            try {
                return Double.parseDouble(obj.toString());
            } catch (Exception unused) {
            }
        }
        return d11;
    }

    /* renamed from: n */
    public static float m169598n(String str, float f11) {
        Object obj;
        Map<String, ?> mapM169623h = C41924e.m169615b().m169623h();
        if (mapM169623h != null && mapM169623h.containsKey(str) && (obj = mapM169623h.get(str)) != null) {
            try {
                return Float.parseFloat(obj.toString());
            } catch (Exception unused) {
            }
        }
        return f11;
    }

    /* renamed from: p */
    public static float m169600p(Map<String, ?> map, String str, float f11) {
        Map<String, ?> mapM169623h;
        Object obj = map.get(str);
        if (obj == null && (mapM169623h = C41924e.m169615b().m169623h()) != null && mapM169623h.containsKey(str)) {
            obj = mapM169623h.get(str);
        }
        if (obj != null) {
            try {
                return Float.parseFloat(obj.toString());
            } catch (Exception unused) {
            }
        }
        return f11;
    }

    /* renamed from: r */
    public static int m169602r(String str, int i11) {
        Object obj;
        Map<String, ?> mapM169623h = C41924e.m169615b().m169623h();
        if (mapM169623h != null && mapM169623h.containsKey(str) && (obj = mapM169623h.get(str)) != null) {
            try {
                return Integer.parseInt(obj.toString());
            } catch (Exception unused) {
            }
        }
        return i11;
    }

    /* renamed from: t */
    public static int m169604t(Map<String, ?> map, String str, int i11) {
        Map<String, ?> mapM169623h;
        Object obj = map.get(str);
        if (obj == null && (mapM169623h = C41924e.m169615b().m169623h()) != null && mapM169623h.containsKey(str)) {
            obj = mapM169623h.get(str);
        }
        if (obj != null) {
            try {
                return Integer.parseInt(obj.toString());
            } catch (Exception unused) {
            }
        }
        return i11;
    }

    /* renamed from: u */
    public static List<?> m169605u(String str) {
        Map<String, ?> mapM169623h = C41924e.m169615b().m169623h();
        if (mapM169623h != null && mapM169623h.containsKey(str)) {
            Object obj = mapM169623h.get(str);
            if (obj instanceof List) {
                return (List) obj;
            }
            return null;
        }
        return null;
    }

    /* renamed from: v */
    public static List<?> m169606v(Map<String, ?> map, String str) {
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof List) {
                return (List) obj;
            }
            return null;
        }
        return null;
    }

    /* renamed from: z */
    public static int m169610z(Map<String, ?> map, String str, float f11) {
        return (int) ((m169600p(map, str, f11) * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }
}
