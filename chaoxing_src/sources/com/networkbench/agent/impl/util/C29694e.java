package com.networkbench.agent.impl.util;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29694e {

    /* renamed from: a */
    public static boolean f112193a = false;

    /* renamed from: b */
    public static String f112194b = "appmonitor";

    /* renamed from: a */
    public static void m119756a(String str) {
        f112194b = str;
    }

    /* renamed from: b */
    public static int m119759b(String str) {
        if (!f112193a || str == null) {
            return -1;
        }
        return Log.i(f112194b, str);
    }

    /* renamed from: c */
    public static int m119764c(String str) {
        if (!f112193a || str == null) {
            return -1;
        }
        return Log.d(f112194b, str);
    }

    /* renamed from: d */
    public static int m119769d(String str) {
        if (!f112193a || str == null) {
            return -1;
        }
        return Log.v(f112194b, str);
    }

    /* renamed from: e */
    public static int m119774e(String str, String str2) {
        if (!f112193a || str2 == null) {
            return -1;
        }
        return Log.e(str, str2);
    }

    /* renamed from: a */
    public static int m119750a(Object obj) {
        if (!f112193a || obj == null) {
            return -1;
        }
        return Log.i(f112194b, obj.toString());
    }

    /* renamed from: b */
    public static int m119760b(String str, String str2) {
        if (!f112193a || str2 == null) {
            return -1;
        }
        return Log.d(str, str2);
    }

    /* renamed from: c */
    public static int m119765c(String str, String str2) {
        if (!f112193a || str2 == null) {
            return -1;
        }
        return Log.i(str, str2);
    }

    /* renamed from: d */
    public static int m119770d(String str, String str2) {
        if (!f112193a || str2 == null) {
            return -1;
        }
        return Log.w(str, str2);
    }

    /* renamed from: e */
    public static int m119776e(String str, Object... objArr) {
        if (f112193a) {
            return Log.e(str, m119755a(objArr));
        }
        return -1;
    }

    private C29694e() {
    }

    /* renamed from: a */
    public static int m119752a(String str, String str2) {
        if (!f112193a || str2 == null) {
            return -1;
        }
        return Log.v(str, str2);
    }

    /* renamed from: b */
    public static int m119762b(String str, Object... objArr) {
        if (f112193a) {
            return Log.d(str, m119755a(objArr));
        }
        return -1;
    }

    /* renamed from: c */
    public static int m119767c(String str, Object... objArr) {
        if (f112193a) {
            return Log.i(str, m119755a(objArr));
        }
        return -1;
    }

    /* renamed from: d */
    public static int m119772d(String str, Object... objArr) {
        if (f112193a) {
            return Log.w(str, m119755a(objArr));
        }
        return -1;
    }

    /* renamed from: e */
    public static int m119775e(String str, String str2, Throwable th2) {
        if (!f112193a || str2 == null) {
            return -1;
        }
        return Log.e(str, str2, th2);
    }

    /* renamed from: a */
    public static void m119757a(Throwable th2) {
        Log.d(f112194b, th2.getMessage(), th2);
    }

    /* renamed from: b */
    public static int m119761b(String str, String str2, Throwable th2) {
        if (!f112193a || str2 == null) {
            return -1;
        }
        return Log.d(str, str2, th2);
    }

    /* renamed from: c */
    public static int m119766c(String str, String str2, Throwable th2) {
        if (!f112193a || str2 == null) {
            return -1;
        }
        return Log.i(str, str2, th2);
    }

    /* renamed from: d */
    public static int m119771d(String str, String str2, Throwable th2) {
        if (!f112193a || str2 == null) {
            return -1;
        }
        return Log.w(str, str2, th2);
    }

    /* renamed from: e */
    public static int m119773e(Object obj, String str) {
        if (f112193a) {
            return Log.e(obj.getClass().getSimpleName(), str);
        }
        return -1;
    }

    /* renamed from: a */
    public static int m119754a(String str, Object... objArr) {
        if (f112193a) {
            return Log.v(str, m119755a(objArr));
        }
        return -1;
    }

    /* renamed from: b */
    public static int m119758b(Object obj, String str) {
        if (f112193a) {
            return Log.d(obj.getClass().getSimpleName(), str);
        }
        return -1;
    }

    /* renamed from: c */
    public static int m119763c(Object obj, String str) {
        if (f112193a) {
            return Log.i(obj.getClass().getSimpleName(), str);
        }
        return -1;
    }

    /* renamed from: d */
    public static int m119768d(Object obj, String str) {
        if (f112193a) {
            return Log.w(obj.getClass().getSimpleName(), str);
        }
        return -1;
    }

    /* renamed from: a */
    private static String m119755a(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            StringBuilder sb2 = new StringBuilder();
            for (Object obj : objArr) {
                if (obj != null) {
                    sb2.append(obj.toString());
                }
            }
            return sb2.toString();
        }
        return "";
    }

    /* renamed from: a */
    public static int m119753a(String str, String str2, Throwable th2) {
        if (!f112193a || str2 == null) {
            return -1;
        }
        return Log.v(str, str2, th2);
    }

    /* renamed from: a */
    public static int m119751a(Object obj, String str) {
        if (f112193a) {
            return Log.v(obj.getClass().getSimpleName(), str);
        }
        return -1;
    }
}
