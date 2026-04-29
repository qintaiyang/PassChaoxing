package com.umeng.socialize.p459a;

import android.text.TextUtils;
import android.util.Log;
import io.noties.markwon.html.jsoup.parser.C34293a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.socialize.a.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31348o {

    /* renamed from: a */
    private static boolean f120583a;

    /* renamed from: a */
    public static void m127034a(boolean z11) {
        f120583a = z11;
    }

    /* renamed from: b */
    public static void m127037b(String str, Object... objArr) {
        if (m127035a()) {
            m127032a(4, str, m127031a(objArr));
        }
    }

    /* renamed from: a */
    public static boolean m127035a() {
        return f120583a;
    }

    /* renamed from: a */
    public static void m127033a(String str, Object... objArr) {
        if (m127035a()) {
            m127032a(3, str, m127031a(objArr));
        }
    }

    /* renamed from: b */
    private static void m127036b(int i11, String str, String str2) {
        if (i11 == 3) {
            Log.d(m127029a(str), str2);
            return;
        }
        if (i11 == 4) {
            Log.i(m127029a(str), str2);
        } else if (i11 == 5) {
            Log.w(m127029a(str), str2);
        } else {
            if (i11 != 6) {
                return;
            }
            Log.e(m127029a(str), str2);
        }
    }

    /* renamed from: c */
    public static void m127038c(String str, Object... objArr) {
        if (m127035a()) {
            m127032a(5, str, m127031a(objArr));
        }
    }

    /* renamed from: d */
    public static void m127039d(String str, Object... objArr) {
        if (m127035a()) {
            m127032a(6, str, m127031a(objArr));
        }
    }

    /* renamed from: a */
    private static void m127032a(int i11, String str, String str2) {
        if (str2 == null) {
            return;
        }
        while (str2.length() > 3072) {
            m127036b(i11, str, str2.substring(0, C34293a.f129747l));
            str2 = str2.substring(C34293a.f129747l);
        }
        if (str2.length() > 0) {
            m127036b(i11, str, str2);
        }
    }

    /* renamed from: a */
    public static String m127030a(Throwable th2) {
        return Log.getStackTraceString(th2);
    }

    /* renamed from: a */
    private static String m127029a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "AZX";
        }
        return "AZX." + str;
    }

    /* renamed from: a */
    private static String m127031a(Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            if (objArr.length == 1) {
                return String.valueOf(objArr[0]);
            }
            StringBuilder sb2 = new StringBuilder();
            for (Object obj : objArr) {
                if (obj != null) {
                    sb2.append(obj);
                }
            }
            return sb2.toString();
        }
        return "";
    }
}
