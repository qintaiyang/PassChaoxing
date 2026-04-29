package com.cmic.gen.sdk.p279e;

import android.content.Context;
import android.text.TextUtils;
import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.p279e.C25253l;
import com.cmic.gen.sdk.p279e.C25256o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.e.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25250i {

    /* renamed from: a */
    private static String f95927a = null;

    /* renamed from: b */
    private static String f95928b = null;

    /* renamed from: c */
    private static String f95929c = null;

    /* renamed from: d */
    private static String f95930d = null;

    /* renamed from: e */
    private static long f95931e = 0;

    /* renamed from: f */
    private static int f95932f = -1;

    /* renamed from: a */
    public static void m103210a(boolean z11, boolean z12) {
        C25253l.a aVarM103232a = C25253l.m103232a();
        aVarM103232a.m103241a("phonescripstarttime");
        aVarM103232a.m103241a("phonescripcache");
        aVarM103232a.m103241a("securityphone");
        aVarM103232a.m103241a("securityphonecache");
        aVarM103232a.m103241a("pre_sim_key");
        aVarM103232a.m103241a("phonescripversion");
        if (z12) {
            aVarM103232a.m103240a();
        } else {
            aVarM103232a.m103245b();
        }
        if (z11) {
            f95927a = null;
            f95930d = null;
            f95931e = 0L;
            f95932f = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m103215b(Context context, String str, String str2, long j11, String str3) {
        String strM103177a = C25243b.m103177a(context, str);
        if (TextUtils.isEmpty(strM103177a)) {
            return;
        }
        C25253l.a aVarM103232a = C25253l.m103232a();
        aVarM103232a.m103244a("phonescripcache", strM103177a);
        aVarM103232a.m103243a("phonescripstarttime", j11);
        aVarM103232a.m103242a("phonescripversion", 1);
        aVarM103232a.m103244a("pre_sim_key", str3);
        aVarM103232a.m103245b();
    }

    /* renamed from: c */
    private static boolean m103216c() {
        if (TextUtils.isEmpty(f95927a)) {
            return !TextUtils.isEmpty(C25253l.m103239b("phonescripcache", "")) && m103211a(C25253l.m103230a("phonescripstarttime", 0L));
        }
        C25244c.m103188b("PhoneScripUtils", f95930d + " " + f95931e);
        return m103211a(f95931e);
    }

    /* renamed from: b */
    public static String m103214b(Context context) {
        if (!TextUtils.isEmpty(f95928b)) {
            return f95928b;
        }
        String strM103239b = C25253l.m103239b("securityphone", "");
        if (!TextUtils.isEmpty(strM103239b)) {
            return strM103239b;
        }
        String strM103239b2 = C25253l.m103239b("securityphonecache", "");
        C25244c.m103186a("PhoneScripUtils", "encryptData=" + strM103239b2);
        if (TextUtils.isEmpty(strM103239b2)) {
            C25244c.m103186a("PhoneScripUtils", "null");
            return null;
        }
        return C25243b.m103185c(context, strM103239b2);
    }

    /* renamed from: a */
    public static void m103209a(final Context context, final String str, final String str2, long j11, final String str3, String str4) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3) || j11 <= 0) {
            return;
        }
        C25244c.m103188b("PhoneScripUtils", "save phone scrip simKey = " + str3);
        f95927a = str;
        long j12 = j11 * 1000;
        f95931e = System.currentTimeMillis() + j12;
        C25244c.m103188b("sLifeTime", f95931e + "");
        f95930d = str3;
        f95932f = 1;
        if (!"operator".equals(str4)) {
            C25256o.m103256a(new C25256o.a() { // from class: com.cmic.gen.sdk.e.i.1
                @Override // com.cmic.gen.sdk.p279e.C25256o.a
                /* renamed from: a */
                public void mo102968a() {
                    C25244c.m103188b("PhoneScripUtils", "start save scrip to sp in sub thread");
                    C25250i.m103215b(context, str, str2, C25250i.f95931e, str3);
                }
            });
        } else if (j12 > 3600000) {
            f95931e = System.currentTimeMillis() + 3600000;
        } else {
            f95931e = System.currentTimeMillis() + j12;
        }
    }

    /* renamed from: a */
    public static String m103206a(Context context) {
        if (TextUtils.isEmpty(f95927a)) {
            String strM103239b = C25253l.m103239b("phonescripcache", "");
            if (TextUtils.isEmpty(strM103239b)) {
                C25244c.m103186a("PhoneScripUtils", "null");
                return null;
            }
            f95931e = C25253l.m103230a("phonescripstarttime", 0L);
            f95930d = C25253l.m103239b("pre_sim_key", "");
            f95932f = C25253l.m103228a("phonescripversion", -1);
            String strM103185c = C25243b.m103185c(context, strM103239b);
            f95927a = strM103185c;
            return strM103185c;
        }
        return f95927a;
    }

    /* renamed from: a */
    public static void m103207a(Context context, String str, String str2) {
        f95928b = str;
        f95929c = str2;
        C25244c.m103186a("PhoneScripUtils", "number=" + str);
        String strM103182b = C25243b.m103182b(context, str);
        C25244c.m103186a("PhoneScripUtils", "encryptStr=" + strM103182b);
        if (TextUtils.isEmpty(strM103182b)) {
            return;
        }
        C25253l.a aVarM103232a = C25253l.m103232a();
        aVarM103232a.m103244a("securityphonecache", strM103182b);
        aVarM103232a.m103244a("operatortypecache", f95929c);
        aVarM103232a.m103245b();
    }

    /* renamed from: a */
    private static boolean m103211a(long j11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C25244c.m103188b("PhoneScripUtils", j11 + "");
        C25244c.m103188b("PhoneScripUtils", jCurrentTimeMillis + "");
        return j11 - jCurrentTimeMillis > 10000;
    }

    /* renamed from: a */
    public static long m103205a() {
        long jM103230a;
        long j11;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(f95927a)) {
            C25244c.m103188b("PhoneScripUtils", f95930d + " " + f95931e);
            jM103230a = f95931e;
        } else {
            String strM103239b = C25253l.m103239b("phonescripcache", "");
            jM103230a = C25253l.m103230a("phonescripstarttime", 0L);
            if (TextUtils.isEmpty(strM103239b)) {
                j11 = 0;
            }
            return Math.max(j11 / 1000, 0L);
        }
        j11 = (jM103230a - jCurrentTimeMillis) - 10000;
        return Math.max(j11 / 1000, 0L);
    }

    /* renamed from: a */
    private static int m103204a(String str) {
        String strM103239b;
        if (!TextUtils.isEmpty(f95930d)) {
            strM103239b = f95930d;
        } else {
            strM103239b = C25253l.m103239b("pre_sim_key", "");
            f95930d = strM103239b;
        }
        if (TextUtils.isEmpty(strM103239b)) {
            return 0;
        }
        return strM103239b.equals(str) ? 1 : 2;
    }

    /* renamed from: a */
    public static boolean m103212a(C25198a c25198a) {
        int iM103204a = m103204a(c25198a.m102907b("scripKey"));
        c25198a.m102900a("imsiState", iM103204a + "");
        C25244c.m103188b("PhoneScripUtils", "simState = " + iM103204a);
        if (iM103204a == 0) {
            return false;
        }
        if (f95932f == -1) {
            f95932f = C25253l.m103228a("phonescripversion", -1);
        }
        if (f95932f != 1) {
            m103210a(true, false);
            C25243b.m103178a();
            C25244c.m103188b("PhoneScripUtils", "phoneScriptVersion change");
            return false;
        }
        if (iM103204a == 2) {
            m103210a(true, false);
            return false;
        }
        return m103216c();
    }
}
