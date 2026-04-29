package com.p457uc.crashsdk.p458a;

import android.os.Process;
import com.fanzhou.scholarship.p293ui.C26024o;
import com.heytap.mcssdk.constant.C27107a;
import com.landicorp.robert.comm.link.CommPackage;
import com.p457uc.crashsdk.C30702a;
import com.p457uc.crashsdk.C30711b;
import com.p457uc.crashsdk.C30714e;
import com.p457uc.crashsdk.C30716g;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.Locale;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.uc.crashsdk.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30706d {

    /* renamed from: a */
    static final /* synthetic */ boolean f117417a = true;

    /* renamed from: b */
    private static boolean f117418b = true;

    /* renamed from: d */
    private static boolean f117420d = false;

    /* renamed from: e */
    private static String f117421e = "hsdk";

    /* renamed from: f */
    private static String f117422f = "alid ";

    /* renamed from: g */
    private static String f117423g;

    /* renamed from: i */
    private static String f117425i;

    /* renamed from: c */
    private static final Object f117419c = new Object();

    /* renamed from: h */
    private static final Object f117424h = new Object();

    /* renamed from: a */
    public static void m124569a() {
        C30708f.m124584a(0, new RunnableC30707e(500), C30711b.m124680H() ? C27107a.f102060h : 90000L);
    }

    /* renamed from: d */
    public static byte[] m124574d() {
        return new byte[]{6, 0, CommPackage.ETB, 8};
    }

    /* renamed from: b */
    public static String m124572b() {
        try {
            return "inv" + f117422f + "cras" + f117421e;
        } catch (Throwable th2) {
            C30709g.m124606b(th2);
            return "";
        }
    }

    /* renamed from: c */
    public static void m124573c() {
        synchronized (f117424h) {
            f117425i = null;
        }
    }

    /* renamed from: f */
    private static String m124576f() {
        String strM124590a;
        String str = f117425i;
        if (!C30709g.m124602a(str)) {
            return str;
        }
        synchronized (f117424h) {
            try {
                strM124590a = C30709g.m124590a(C30711b.m124729j(), (C30716g.m124950S() ? "https://errlogos.umeng.com" : "https://errlog.umeng.com") + "/api/crashsdk/validate", true);
                f117425i = strM124590a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strM124590a;
    }

    /* renamed from: g */
    private static String m124577g() {
        byte[] bArrM124564a;
        String strM124576f;
        byte[] bArrM124561a;
        byte[] bArrM124564a2;
        StringBuilder sb2 = new StringBuilder();
        m124568a(sb2, "platform", C30716g.m124977e());
        m124568a(sb2, "pkgname", C30702a.f117386a);
        m124568a(sb2, UMModuleRegister.PROCESS, C30714e.m124858h());
        m124568a(sb2, "version", C30702a.m124512a());
        m124568a(sb2, "cver", "3.3.2.2");
        m124568a(sb2, "ctag", "umeng");
        m124568a(sb2, "inter", C30716g.m124950S() ? C40111a.f146200j : "false");
        m124568a(sb2, "os", "android");
        String string = sb2.toString();
        byte[] bArr = new byte[16];
        C30705c.m124556a(bArr, 0, C30710h.m124659j());
        C30705c.m124556a(bArr, 4, C30705c.m124559a());
        C30705c.m124556a(bArr, 8, m124574d());
        C30705c.m124556a(bArr, 12, C30702a.m124533f());
        try {
            bArrM124564a = C30705c.m124564a(string.getBytes(), bArr, true);
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
            bArrM124564a = null;
        }
        if (bArrM124564a == null || (strM124576f = m124576f()) == null || (bArrM124561a = C30705c.m124561a(strM124576f, bArrM124564a)) == null) {
            return null;
        }
        try {
            bArrM124564a2 = C30705c.m124564a(bArrM124561a, bArr, false);
        } catch (Throwable th3) {
            C30709g.m124597a(th3);
            bArrM124564a2 = null;
        }
        if (bArrM124564a2 != null) {
            return new String(bArrM124564a2);
        }
        return null;
    }

    /* renamed from: a */
    public static void m124570a(int i11) {
        if (i11 != 500) {
            if (!f117417a) {
                throw new AssertionError();
            }
            return;
        }
        synchronized (f117419c) {
            try {
                f117423g = null;
                m124571a(!C30711b.m124678F());
                if (C30709g.m124607b(f117423g)) {
                    C30710h.m124632a(f117423g);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public static boolean m124575e() {
        if (!C30714e.m124763F() && !C30711b.m124684L()) {
            m124571a(true);
            return f117418b;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0087  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m124571a(boolean z11) throws Throwable {
        String str;
        long jM124608c;
        int iM124608c;
        String str2;
        if (f117420d) {
            return false;
        }
        f117420d = !z11;
        if ((C30702a.f117387b.equals("2.0") && C30711b.m124719c(536870912)) || !C30711b.m124673A()) {
            return false;
        }
        String strM124733n = C30711b.m124733n();
        String strM124551a = C30704b.m124551a(strM124733n);
        if (C30709g.m124607b(strM124551a)) {
            String[] strArrSplit = strM124551a.split(" ", 4);
            if (strArrSplit.length == 3) {
                str = strArrSplit[0];
                jM124608c = C30709g.m124608c(strArrSplit[1]);
                iM124608c = (int) C30709g.m124608c(strArrSplit[2]);
            } else {
                str = null;
                jM124608c = 0;
                iM124608c = 0;
            }
        }
        f117418b = true;
        if (System.currentTimeMillis() - jM124608c >= 259200000) {
            if (!z11) {
                if (iM124608c == Process.myPid()) {
                    return false;
                }
                f117423g = "per";
                String strM124577g = m124577g();
                if (strM124577g == null || !strM124577g.contains("retcode=")) {
                    if (strM124577g == null) {
                        f117423g = "ner";
                    } else {
                        f117423g = "ser";
                    }
                    return false;
                }
                if (strM124577g.contains("retcode=0")) {
                    f117418b = true;
                    str2 = C26024o.f99856g;
                    f117423g = "aus";
                } else {
                    f117418b = false;
                    if ("1".equals(str)) {
                        str2 = "2";
                        f117423g = "auf2";
                    } else {
                        str2 = "1";
                        f117423g = "auf1";
                    }
                }
                C30704b.m124553a(strM124733n, String.format(Locale.US, "%s %d %d", str2, Long.valueOf(System.currentTimeMillis()), Integer.valueOf(Process.myPid())));
                if (C30709g.m124607b(strM124577g)) {
                    for (String str3 : strM124577g.split("`", 30)) {
                        String[] strArrSplit2 = str3.split("=", 2);
                        if (strArrSplit2.length == 2) {
                            String strTrim = strArrSplit2[0].trim();
                            String strTrim2 = strArrSplit2[1].trim();
                            boolean z12 = C30709g.m124607b(strTrim2) && strTrim2.startsWith("http");
                            if ("logurl".equals(strTrim)) {
                                if (z12) {
                                    C30714e.m124824b(strTrim2);
                                }
                            } else if ("staturl".equals(strTrim)) {
                                if (z12) {
                                    C30710h.m124643b(strTrim2);
                                }
                            } else if ("policyurl".equals(strTrim)) {
                                if (z12) {
                                    synchronized (f117424h) {
                                        f117425i = strTrim2;
                                        C30704b.m124553a(C30711b.m124729j(), strTrim2 + "\n");
                                    }
                                } else {
                                    continue;
                                }
                            } else if ("logpolicy".equals(strTrim)) {
                                C30714e.m124833c(strTrim2);
                            }
                        }
                    }
                }
                return true;
            }
        } else if (!C26024o.f99856g.equals(str)) {
            if ("2".equals(str)) {
                f117418b = false;
            } else {
                if ("1".equals(str)) {
                    f117418b = false;
                }
                if (!z11) {
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    private static StringBuilder m124568a(StringBuilder sb2, String str, String str2) {
        if (sb2.length() > 0) {
            sb2.append("`");
        }
        sb2.append(str);
        sb2.append("=");
        sb2.append(str2);
        return sb2;
    }
}
