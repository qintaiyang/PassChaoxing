package com.unicom.online.account.kernel;

import android.content.Context;

/* renamed from: com.unicom.online.account.kernel.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31550l {

    /* renamed from: a */
    private static final String f121085a = "l";

    /* renamed from: b */
    private static int f121086b;

    /* renamed from: c */
    private static int f121087c;

    /* renamed from: a */
    public static String m127465a(Context context) {
        if (f121087c <= 0) {
            return null;
        }
        String strM127470b = m127470b();
        try {
            return C31551m.m127471a(context, m127466a(strM127470b, strM127470b));
        } catch (Exception unused) {
            f121087c = 0;
            return null;
        }
    }

    /* renamed from: a */
    private static String m127466a(String str, String str2) {
        return "OAlog" + str + str2;
    }

    /* renamed from: b */
    private static String m127470b() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f121085a);
        sb2.append((f121086b + f121087c) - 1);
        return sb2.toString();
    }

    /* renamed from: a */
    private static void m127467a() {
        int i11 = f121087c;
        f121087c = i11 > 0 ? i11 - 1 : 0;
    }

    /* renamed from: a */
    public static void m127468a(Context context, int i11) {
        String strM127470b = m127470b();
        if (i11 == 0) {
            strM127470b = f121085a + f121086b;
        }
        C31551m.m127475c(context, m127466a(strM127470b, strM127470b));
        m127467a();
    }

    /* renamed from: a */
    public static boolean m127469a(Context context, String str) {
        if (f121087c >= 20) {
            if (f121086b > 2147483627) {
                C31551m.m127476d(context, "OAlog");
                f121086b = 0;
                f121087c = 0;
            } else {
                m127468a(context, 0);
                f121086b++;
            }
        }
        int i11 = f121087c;
        if (i11 >= 0) {
            f121087c = i11 + 1;
        } else {
            f121087c = 0;
        }
        String strM127470b = m127470b();
        if (C31538an.m127419b(str).booleanValue()) {
            String strM127466a = m127466a(strM127470b, strM127470b);
            if (C31538an.m127419b(strM127466a).booleanValue()) {
                boolean zM127473a = C31551m.m127473a(context, strM127466a, str);
                if (!zM127473a) {
                    m127467a();
                }
                return zM127473a;
            }
        }
        return false;
    }
}
