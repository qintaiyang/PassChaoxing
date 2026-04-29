package com.huawei.hms.hatool;

import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.a1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27404a1 {
    /* renamed from: a */
    public static void m110107a(String str, String str2, long j11) {
        C27455s0 c27455s0M110115h = m110115h(str, str2);
        if (c27455s0M110115h != null) {
            c27455s0M110115h.m110422a(j11);
        }
    }

    /* renamed from: a */
    public static boolean m110108a(String str, String str2) {
        C27455s0 c27455s0M110115h = m110115h(str, str2);
        if (c27455s0M110115h != null) {
            return c27455s0M110115h.m110426a();
        }
        return true;
    }

    /* renamed from: b */
    public static int m110109b(String str, String str2) {
        C27455s0 c27455s0M110115h = m110115h(str, str2);
        if (c27455s0M110115h != null) {
            return c27455s0M110115h.m110434d();
        }
        return 7;
    }

    /* renamed from: c */
    public static boolean m110110c(String str, String str2) {
        C27455s0 c27455s0M110115h = m110115h(str, str2);
        if (c27455s0M110115h != null) {
            return c27455s0M110115h.m110443g();
        }
        return true;
    }

    /* renamed from: d */
    public static String m110111d(String str, String str2) {
        C27455s0 c27455s0M110115h = m110115h(str, str2);
        if (c27455s0M110115h != null) {
            return c27455s0M110115h.m110440f();
        }
        return "";
    }

    /* renamed from: e */
    public static boolean m110112e(String str, String str2) {
        C27455s0 c27455s0M110115h = m110115h(str, str2);
        if (c27455s0M110115h != null) {
            return c27455s0M110115h.m110445i();
        }
        return false;
    }

    /* renamed from: f */
    public static String m110113f(String str, String str2) {
        C27455s0 c27455s0M110115h = m110115h(str, str2);
        if (c27455s0M110115h != null) {
            return c27455s0M110115h.m110444h();
        }
        return "";
    }

    /* renamed from: g */
    public static String m110114g(String str, String str2) {
        C27455s0 c27455s0M110115h = m110115h(str, str2);
        if (c27455s0M110115h != null) {
            return c27455s0M110115h.m110450n();
        }
        return "";
    }

    /* renamed from: h */
    private static C27455s0 m110115h(String str, String str2) {
        C27437l1 c27437l1M110417a = C27454s.m110415c().m110417a(str);
        if (c27437l1M110417a != null) {
            if ("alltype".equals(str2)) {
                C27455s0 c27455s0M110309a = c27437l1M110417a.m110309a("oper");
                if (c27455s0M110309a == null) {
                    return c27437l1M110417a.m110309a("maint");
                }
                return c27455s0M110309a;
            }
            return c27437l1M110417a.m110309a(str2);
        }
        return null;
    }

    /* renamed from: i */
    public static Map<String, String> m110116i(String str, String str2) {
        C27455s0 c27455s0M110115h = m110115h(str, str2);
        if (c27455s0M110115h != null) {
            return c27455s0M110115h.m110447k();
        }
        return null;
    }

    /* renamed from: j */
    public static long m110117j(String str, String str2) {
        C27455s0 c27455s0M110115h = m110115h(str, str2);
        if (c27455s0M110115h != null) {
            return c27455s0M110115h.m110448l();
        }
        return 0L;
    }

    /* renamed from: k */
    public static int m110118k(String str, String str2) {
        C27455s0 c27455s0M110115h = m110115h(str, str2);
        if (c27455s0M110115h != null) {
            return c27455s0M110115h.m110427b();
        }
        return 10;
    }

    /* renamed from: l */
    public static String m110119l(String str, String str2) {
        C27455s0 c27455s0M110115h = m110115h(str, str2);
        if (c27455s0M110115h != null) {
            return c27455s0M110115h.m110451o();
        }
        return "";
    }

    /* renamed from: m */
    public static String m110120m(String str, String str2) {
        C27455s0 c27455s0M110115h = m110115h(str, str2);
        if (c27455s0M110115h != null) {
            return c27455s0M110115h.m110453q();
        }
        return "";
    }

    /* renamed from: n */
    public static String m110121n(String str, String str2) {
        C27455s0 c27455s0M110115h = m110115h(str, str2);
        if (c27455s0M110115h != null) {
            return c27455s0M110115h.m110449m();
        }
        return "";
    }

    /* renamed from: o */
    public static String m110122o(String str, String str2) {
        C27455s0 c27455s0M110115h = m110115h(str, str2);
        if (c27455s0M110115h != null) {
            return c27455s0M110115h.m110452p();
        }
        return "";
    }
}
