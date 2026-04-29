package cn.fly.verify;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.utils.SharePrefrenceHelper;
import cn.fly.verify.util.C3616e;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: cn.fly.verify.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3579e {

    /* renamed from: a */
    public static final AtomicReference<String> f6557a = new AtomicReference<>();

    /* renamed from: b */
    private static volatile C3566aj f6558b = null;

    /* renamed from: c */
    private static volatile long f6559c = 0;

    /* renamed from: d */
    private static volatile int f6560d = -1;

    /* renamed from: e */
    private static volatile int f6561e = -1;

    /* renamed from: f */
    private static volatile long f6562f;

    /* renamed from: g */
    @SuppressLint({"StaticFieldLeak"})
    private static SharePrefrenceHelper f6563g;

    /* renamed from: h */
    private static String f6564h;

    /* renamed from: i */
    private static String f6565i;

    /* renamed from: j */
    private static String f6566j;

    /* renamed from: k */
    private static Integer f6567k;

    /* renamed from: l */
    private static Integer f6568l;

    /* renamed from: m */
    private static Integer f6569m;

    /* renamed from: n */
    private static String f6570n;

    /* renamed from: a */
    public static C3566aj m8815a() {
        if (System.currentTimeMillis() > f6559c) {
            C3634v.m9147a("memory config expire");
            f6558b = null;
        }
        return f6558b;
    }

    /* renamed from: b */
    public static String m8823b() {
        C3566aj c3566aj = (C3566aj) f6563g.get("config_key");
        return c3566aj == null ? "LphSZLqaUeFdyaQq" : c3566aj.m8763a(1).f6507g;
    }

    /* renamed from: c */
    public static void m8826c(String str) {
        f6564h = str;
    }

    /* renamed from: d */
    public static C3566aj m8828d() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = f6563g.getLong("config_expire_time_key");
        SharePrefrenceHelper sharePrefrenceHelper = f6563g;
        if (jCurrentTimeMillis <= j11) {
            return (C3566aj) sharePrefrenceHelper.get("config_key");
        }
        sharePrefrenceHelper.remove("config_key");
        C3634v.m9147a("file config expire");
        return null;
    }

    /* renamed from: e */
    public static int m8830e() {
        C3566aj c3566aj = (C3566aj) f6563g.get("config_key");
        if (c3566aj != null) {
            return c3566aj.m8763a(1).f6509i;
        }
        return 4000;
    }

    static {
        try {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(FlySDK.getContext());
            f6563g = sharePrefrenceHelper;
            sharePrefrenceHelper.open("config_file");
        } catch (Throwable th2) {
            C3634v.m9148a(th2);
        }
    }

    /* renamed from: a */
    public static C3566aj m8816a(C3596u c3596u) {
        return m8817a(c3596u, true);
    }

    /* renamed from: b */
    public static void m8824b(int i11) {
        f6561e = i11;
    }

    /* renamed from: c */
    public static boolean m8827c() {
        return f6563g.getBoolean("unknownTry", false);
    }

    /* renamed from: d */
    public static void m8829d(String str) {
        f6565i = str;
    }

    /* renamed from: e */
    public static void m8831e(String str) {
        f6566j = str;
    }

    /* renamed from: f */
    public static int m8832f() {
        C3566aj c3566aj = (C3566aj) f6563g.get("config_key");
        if (c3566aj != null) {
            return c3566aj.m8763a(1).f6508h;
        }
        return 4000;
    }

    /* renamed from: i */
    public static ArrayList<String> m8835i() {
        C3566aj c3566aj = (C3566aj) f6563g.get("config_key");
        return c3566aj != null ? c3566aj.m8763a(1).f6513m : new ArrayList<>();
    }

    /* renamed from: j */
    public static String m8836j() {
        return f6563g.getString("log_key");
    }

    /* renamed from: k */
    public static int m8837k() {
        return f6560d;
    }

    /* renamed from: l */
    public static int m8838l() {
        int i11 = f6561e;
        f6561e = -1;
        return i11;
    }

    /* renamed from: m */
    public static long m8839m() {
        long j11 = f6562f;
        f6562f = 0L;
        return j11;
    }

    /* renamed from: n */
    public static String m8840n() {
        return f6564h;
    }

    /* renamed from: o */
    public static String m8841o() {
        return f6565i;
    }

    /* renamed from: p */
    public static String m8842p() {
        return f6566j;
    }

    /* renamed from: t */
    public static String[] m8846t() {
        String[] strArrSplit;
        if (TextUtils.isEmpty(f6570n)) {
            f6570n = f6563g.getString("factoryBlst", null);
        }
        String str = f6570n;
        if (str == null || (strArrSplit = str.split(",")) == null || strArrSplit.length <= 0) {
            return null;
        }
        return strArrSplit;
    }

    /* renamed from: a */
    public static synchronized C3566aj m8817a(C3596u c3596u, boolean z11) {
        C3566aj c3566ajM8815a;
        try {
            c3566ajM8815a = m8815a();
            if (c3566ajM8815a == null) {
                c3566ajM8815a = m8828d();
                if (c3566ajM8815a != null && z11) {
                    if (c3596u != null) {
                        c3596u.m9009a((String) null, (String) null, "use_ca");
                    }
                    m8818a(0);
                }
            } else if (z11) {
                if (c3596u != null) {
                    c3596u.m9009a((String) null, (String) null, "use_cdn");
                }
                m8818a(2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return c3566ajM8815a;
    }

    /* renamed from: b */
    public static void m8825b(String str) {
        f6563g.putString("log_key", str);
    }

    /* renamed from: g */
    public static int m8833g() {
        C3566aj c3566ajM8815a = m8815a();
        if (c3566ajM8815a == null) {
            c3566ajM8815a = m8828d();
        }
        if (c3566ajM8815a != null && c3566ajM8815a.m8763a(1) != null) {
            return c3566ajM8815a.m8763a(1).f6511k;
        }
        return 0;
    }

    /* renamed from: h */
    public static int m8834h() {
        C3566aj c3566ajM8815a = m8815a();
        if (c3566ajM8815a == null) {
            c3566ajM8815a = m8828d();
        }
        if (c3566ajM8815a != null && c3566ajM8815a.m8763a(1) != null) {
            return c3566ajM8815a.m8763a(1).f6512l;
        }
        return 0;
    }

    /* renamed from: q */
    public static int m8843q() {
        if (m8847u()) {
            return 0;
        }
        if (f6567k == null) {
            f6567k = Integer.valueOf(f6563g.getInt("subIdEnable", 1));
        }
        return f6567k.intValue();
    }

    /* renamed from: r */
    public static int m8844r() {
        if (m8847u()) {
            return 0;
        }
        if (f6568l == null) {
            f6568l = Integer.valueOf(f6563g.getInt("subIdsEnable", 0));
        }
        return f6568l.intValue();
    }

    /* renamed from: s */
    public static int m8845s() {
        if (m8847u()) {
            return 0;
        }
        if (f6569m == null) {
            f6569m = Integer.valueOf(f6563g.getInt("slotsEnable", 1));
        }
        return f6569m.intValue();
    }

    /* renamed from: u */
    private static boolean m8847u() {
        String[] strArrM8846t = m8846t();
        if (strArrM8846t != null) {
            String strM9046i = C3616e.m9046i();
            for (String str : strArrM8846t) {
                if (strM9046i != null && strM9046i.equalsIgnoreCase(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static void m8818a(int i11) {
        f6560d = i11;
    }

    /* renamed from: a */
    public static void m8819a(long j11) {
        f6562f = j11;
    }

    /* renamed from: a */
    public static void m8820a(C3566aj c3566aj) {
        f6558b = c3566aj;
        f6563g.put("config_key", c3566aj);
        long jCurrentTimeMillis = System.currentTimeMillis() + 600000;
        f6563g.putLong("config_expire_time_key", Long.valueOf(jCurrentTimeMillis));
        f6559c = jCurrentTimeMillis;
    }

    /* renamed from: a */
    public static void m8821a(boolean z11) {
        f6563g.putBoolean("unknownTry", Boolean.valueOf(z11));
    }

    /* renamed from: a */
    public static boolean m8822a(String str) {
        ArrayList<String> arrayList;
        C3566aj c3566aj = (C3566aj) f6563g.get("config_key");
        if (c3566aj == null || (arrayList = c3566aj.m8763a(1).f6513m) == null) {
            return false;
        }
        return arrayList.contains(str);
    }
}
