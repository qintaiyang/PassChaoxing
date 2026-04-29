package com.unicom.online.account.kernel;

import android.content.Context;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: com.unicom.online.account.kernel.ak */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31535ak {

    /* renamed from: a */
    public static String f121012a = "123.125.99.31";

    /* renamed from: o */
    public static List<C31542d> f121026o;

    /* renamed from: q */
    public static int f121028q;

    /* renamed from: b */
    public static final String f121013b = new String(C31553o.m127484b("MTAwMTAuY29t"));

    /* renamed from: c */
    public static final String f121014c = new String(C31553o.m127484b("aWQ2Lm1l"));

    /* renamed from: d */
    public static final String f121015d = new String(C31553o.m127484b("Y21wYXNzcG9ydC5jb20="));

    /* renamed from: e */
    public static final String f121016e = new String(C31553o.m127484b("bXN2Ni53b3Ntcy5jbg=="));

    /* renamed from: f */
    public static final String f121017f = new String(C31553o.m127484b("YWxpLndvc21zLmNu"));

    /* renamed from: g */
    public static final String f121018g = new String(C31553o.m127484b("bS56enguY25rbG9nLmNvbQ=="));

    /* renamed from: h */
    public static final String f121019h = new String(C31553o.m127484b("dGVzdC53b3Ntcy5jbg=="));

    /* renamed from: i */
    public static final String f121020i = new String(C31553o.m127484b("YXV0aC53b3Ntcy5jbg=="));

    /* renamed from: j */
    public static final String f121021j = new String(C31553o.m127484b("c2RrbG9nLndvc21zLmNu"));

    /* renamed from: k */
    public static final String f121022k = new String(C31553o.m127484b("L2Ryby92MS9yZXBvcnQ="));

    /* renamed from: l */
    public static final String f121023l = new String(C31553o.m127484b("L3VuaWNvbUF1dGgvYW5kcm9pZC92My4wL3Fj"));

    /* renamed from: m */
    public static final String f121024m = new String(C31553o.m127484b("L3VuaWNvbUF1dGgvYW5kcm9pZC92My4wL3Fj"));

    /* renamed from: n */
    public static final String f121025n = new String(C31553o.m127484b("L3VuaWNvbVVhaWQvYW5kcm9pZC92MS4wL3Fj"));

    /* renamed from: p */
    public static Set<String> f121027p = new HashSet();

    /* renamed from: r */
    public static String f121029r = "0";

    /* renamed from: s */
    private static String f121030s = "";

    /* renamed from: t */
    private static String f121031t = "";

    /* renamed from: u */
    private static String f121032u = "";

    /* renamed from: v */
    private static int f121033v = 5;

    /* renamed from: w */
    private static int f121034w = -1;

    /* renamed from: x */
    private static String f121035x = "";

    /* renamed from: y */
    private static String f121036y = "";

    /* renamed from: z */
    private static String f121037z = "";

    /* renamed from: a */
    public static int m127362a() {
        int i11 = f121028q;
        if (i11 == 0) {
            return 1;
        }
        if (i11 != 1) {
            return i11 != 2 ? -1 : 0;
        }
        return 2;
    }

    /* renamed from: b */
    public static String m127367b() {
        return f121029r;
    }

    /* renamed from: c */
    public static String m127372c() {
        return f121030s;
    }

    /* renamed from: d */
    public static String m127375d() {
        if (f121031t.length() != 32) {
            m127378e();
        }
        return f121031t;
    }

    /* renamed from: e */
    public static String m127378e() {
        f121031t = C31552n.m127477a();
        return m127375d();
    }

    /* renamed from: f */
    public static String m127380f() {
        return f121032u;
    }

    /* renamed from: g */
    public static int m127382g() {
        return f121033v;
    }

    /* renamed from: h */
    public static int m127384h() {
        return f121034w;
    }

    /* renamed from: i */
    public static C31542d m127386i(String str) {
        for (int i11 = 0; i11 < f121026o.size(); i11++) {
            C31542d c31542d = f121026o.get(i11);
            if (c31542d.f121058a.equalsIgnoreCase(str)) {
                return c31542d;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static void m127363a(int i11) {
        f121028q = i11;
    }

    /* renamed from: b */
    public static String m127368b(int i11) {
        StringBuilder sb2;
        String str;
        if (C31527ac.m127320a(i11)) {
            sb2 = new StringBuilder("https://");
            sb2.append(C31547i.m127446d());
            str = f121023l;
        } else if (C31527ac.m127323b(i11)) {
            sb2 = new StringBuilder("https://");
            sb2.append(C31547i.m127446d());
            str = f121025n;
        } else {
            sb2 = new StringBuilder("https://");
            sb2.append(C31547i.m127446d());
            str = f121024m;
        }
        sb2.append(str);
        sb2.append("?");
        return sb2.toString();
    }

    /* renamed from: c */
    public static void m127373c(int i11) {
        f121033v = i11;
    }

    /* renamed from: d */
    public static void m127376d(int i11) {
        f121034w = i11;
    }

    /* renamed from: e */
    public static String m127379e(String str) {
        return ("cmnet".equals(str) || "cmwap".equals(str)) ? "1" : ("3gwap".equals(str) || "uniwap".equals(str) || "3gnet".equals(str) || "uninet".equals(str)) ? "3" : ("ctnet".equals(str) || "ctwap".equals(str)) ? "2" : "0";
    }

    /* renamed from: f */
    public static void m127381f(String str) {
        f121035x = str;
    }

    /* renamed from: g */
    public static void m127383g(String str) {
        f121036y = str;
    }

    /* renamed from: h */
    public static void m127385h(String str) {
        f121037z = str;
    }

    /* renamed from: a */
    public static void m127364a(Context context, String str) {
        C31542d c31542d = new C31542d();
        c31542d.f121058a = str;
        if (f121026o.isEmpty()) {
            f121026o.add(c31542d);
        } else {
            f121026o.add(1, c31542d);
            if (f121026o.size() > 4) {
                f121026o.remove(4);
            }
        }
        C31537am.m127416a(context, "DNSCache", new ArrayList(f121026o));
    }

    /* renamed from: b */
    public static void m127369b(Context context, String str) {
        C31542d c31542dM127386i = m127386i(str);
        if (c31542dM127386i != null) {
            c31542dM127386i.f121059b = "";
            c31542dM127386i.f121060c = 0L;
            C31537am.m127416a(context, "DNSCache", new ArrayList(f121026o));
        }
    }

    /* renamed from: c */
    public static void m127374c(String str) {
        f121030s = str;
    }

    /* renamed from: d */
    public static void m127377d(String str) {
        C31534aj.m127357a("APN:".concat(String.valueOf(str)));
        f121032u = str;
    }

    /* renamed from: a */
    public static boolean m127365a(String str) {
        return str.startsWith(f121020i) || str.startsWith(f121016e) || str.startsWith(f121018g);
    }

    /* renamed from: b */
    public static void m127370b(String str) {
        f121029r = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m127366a(String str, String str2) throws UnknownHostException {
        C31534aj.m127357a("\nhostname : " + str + "\nsubjectName : " + str2);
        if (C31527ac.m127322b() && str != null) {
            try {
                if (str.length() > 0) {
                    InetAddress byName = InetAddress.getByName(str.replaceFirst("^\\[", "").replaceAll("\\]$", ""));
                    Iterator<String> it = f121027p.iterator();
                    while (it.hasNext()) {
                        if (byName.equals(InetAddress.getByName(it.next()))) {
                            return true;
                        }
                    }
                }
            } catch (UnknownHostException e11) {
                C31534aj.m127356a(e11);
            }
        }
        if (!str.endsWith(".10010.com") || !m127371b(str2, "CN=10010.com")) {
            String str3 = f121020i;
            if (str.equals(str3)) {
                if (!m127371b(str2, "CN=" + str3)) {
                    String str4 = f121016e;
                    if (str.equals(str4)) {
                        if (!m127371b(str2, "CN=" + str4)) {
                            String str5 = f121017f;
                            if (str.equals(str5)) {
                                if (!m127371b(str2, "CN=" + str5)) {
                                    String str6 = f121019h;
                                    if (str.equals(str6)) {
                                        if (!m127371b(str2, "CN=" + str6)) {
                                            String str7 = f121018g;
                                            if (str.equals(str7)) {
                                                if (!m127371b(str2, "CN=" + str7)) {
                                                    if ((!str.equals("id6.me") || !m127371b(str2, "CN=*.id6.me")) && (!str.equals("cert.cmpassport.com") || !m127371b(str2, "CN=*.cmpassport.com"))) {
                                                        return false;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: b */
    private static boolean m127371b(String str, String str2) {
        return str.startsWith(str2) || str.endsWith(str2);
    }
}
