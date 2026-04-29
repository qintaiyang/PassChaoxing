package cn.fly.verify;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.utils.SharePrefrenceHelper;
import cn.fly.verify.util.C3100e;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: cn.fly.verify.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3063e {

    /* renamed from: a */
    public static final AtomicReference<String> f4850a = new AtomicReference<>();

    /* renamed from: b */
    private static volatile C3050aj f4851b = null;

    /* renamed from: c */
    private static volatile long f4852c = 0;

    /* renamed from: d */
    private static volatile int f4853d = -1;

    /* renamed from: e */
    private static volatile int f4854e = -1;

    /* renamed from: f */
    private static volatile long f4855f;

    /* renamed from: g */
    @SuppressLint({"StaticFieldLeak"})
    private static SharePrefrenceHelper f4856g;

    /* renamed from: h */
    private static String f4857h;

    /* renamed from: i */
    private static String f4858i;

    /* renamed from: j */
    private static String f4859j;

    /* renamed from: k */
    private static Integer f4860k;

    /* renamed from: l */
    private static Integer f4861l;

    /* renamed from: m */
    private static Integer f4862m;

    /* renamed from: n */
    private static String f4863n;

    /* renamed from: a */
    public static C3050aj m5524a() {
        if (System.currentTimeMillis() > f4852c) {
            C3118v.m5856a("memory config expire");
            f4851b = null;
        }
        return f4851b;
    }

    /* renamed from: b */
    public static String m5532b() {
        C3050aj c3050aj = (C3050aj) f4856g.get("config_key");
        return c3050aj == null ? "LphSZLqaUeFdyaQq" : c3050aj.m5472a(1).f4800g;
    }

    /* renamed from: c */
    public static void m5535c(String str) {
        f4857h = str;
    }

    /* renamed from: d */
    public static C3050aj m5537d() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j9 = f4856g.getLong("config_expire_time_key");
        SharePrefrenceHelper sharePrefrenceHelper = f4856g;
        if (jCurrentTimeMillis <= j9) {
            return (C3050aj) sharePrefrenceHelper.get("config_key");
        }
        sharePrefrenceHelper.remove("config_key");
        C3118v.m5856a("file config expire");
        return null;
    }

    /* renamed from: e */
    public static int m5539e() {
        C3050aj c3050aj = (C3050aj) f4856g.get("config_key");
        if (c3050aj != null) {
            return c3050aj.m5472a(1).f4802i;
        }
        return 4000;
    }

    static {
        try {
            SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(FlySDK.getContext());
            f4856g = sharePrefrenceHelper;
            sharePrefrenceHelper.open("config_file");
        } catch (Throwable th) {
            C3118v.m5857a(th);
        }
    }

    /* renamed from: a */
    public static C3050aj m5525a(C3080u c3080u) {
        return m5526a(c3080u, true);
    }

    /* renamed from: b */
    public static void m5533b(int i9) {
        f4854e = i9;
    }

    /* renamed from: c */
    public static boolean m5536c() {
        return f4856g.getBoolean("unknownTry", false);
    }

    /* renamed from: d */
    public static void m5538d(String str) {
        f4858i = str;
    }

    /* renamed from: e */
    public static void m5540e(String str) {
        f4859j = str;
    }

    /* renamed from: f */
    public static int m5541f() {
        C3050aj c3050aj = (C3050aj) f4856g.get("config_key");
        if (c3050aj != null) {
            return c3050aj.m5472a(1).f4801h;
        }
        return 4000;
    }

    /* renamed from: i */
    public static ArrayList<String> m5544i() {
        C3050aj c3050aj = (C3050aj) f4856g.get("config_key");
        return c3050aj != null ? c3050aj.m5472a(1).f4806m : new ArrayList<>();
    }

    /* renamed from: j */
    public static String m5545j() {
        return f4856g.getString("log_key");
    }

    /* renamed from: k */
    public static int m5546k() {
        return f4853d;
    }

    /* renamed from: l */
    public static int m5547l() {
        int i9 = f4854e;
        f4854e = -1;
        return i9;
    }

    /* renamed from: m */
    public static long m5548m() {
        long j9 = f4855f;
        f4855f = 0L;
        return j9;
    }

    /* renamed from: n */
    public static String m5549n() {
        return f4857h;
    }

    /* renamed from: o */
    public static String m5550o() {
        return f4858i;
    }

    /* renamed from: p */
    public static String m5551p() {
        return f4859j;
    }

    /* renamed from: t */
    public static String[] m5555t() {
        String[] strArrSplit;
        if (TextUtils.isEmpty(f4863n)) {
            f4863n = f4856g.getString("factoryBlst", null);
        }
        String str = f4863n;
        if (str == null || (strArrSplit = str.split(",")) == null || strArrSplit.length <= 0) {
            return null;
        }
        return strArrSplit;
    }

    /* renamed from: a */
    public static synchronized C3050aj m5526a(C3080u c3080u, boolean z9) {
        C3050aj c3050ajM5524a;
        try {
            c3050ajM5524a = m5524a();
            if (c3050ajM5524a == null) {
                c3050ajM5524a = m5537d();
                if (c3050ajM5524a != null && z9) {
                    if (c3080u != null) {
                        c3080u.m5718a((String) null, (String) null, "use_ca");
                    }
                    m5527a(0);
                }
            } else if (z9) {
                if (c3080u != null) {
                    c3080u.m5718a((String) null, (String) null, "use_cdn");
                }
                m5527a(2);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c3050ajM5524a;
    }

    /* renamed from: b */
    public static void m5534b(String str) {
        f4856g.putString("log_key", str);
    }

    /* renamed from: g */
    public static int m5542g() {
        C3050aj c3050ajM5524a = m5524a();
        if (c3050ajM5524a == null) {
            c3050ajM5524a = m5537d();
        }
        if (c3050ajM5524a != null && c3050ajM5524a.m5472a(1) != null) {
            return c3050ajM5524a.m5472a(1).f4804k;
        }
        return 0;
    }

    /* renamed from: h */
    public static int m5543h() {
        C3050aj c3050ajM5524a = m5524a();
        if (c3050ajM5524a == null) {
            c3050ajM5524a = m5537d();
        }
        if (c3050ajM5524a != null && c3050ajM5524a.m5472a(1) != null) {
            return c3050ajM5524a.m5472a(1).f4805l;
        }
        return 0;
    }

    /* renamed from: q */
    public static int m5552q() {
        if (m5556u()) {
            return 0;
        }
        if (f4860k == null) {
            f4860k = Integer.valueOf(f4856g.getInt("subIdEnable", 1));
        }
        return f4860k.intValue();
    }

    /* renamed from: r */
    public static int m5553r() {
        if (m5556u()) {
            return 0;
        }
        if (f4861l == null) {
            f4861l = Integer.valueOf(f4856g.getInt("subIdsEnable", 0));
        }
        return f4861l.intValue();
    }

    /* renamed from: s */
    public static int m5554s() {
        if (m5556u()) {
            return 0;
        }
        if (f4862m == null) {
            f4862m = Integer.valueOf(f4856g.getInt("slotsEnable", 1));
        }
        return f4862m.intValue();
    }

    /* renamed from: u */
    private static boolean m5556u() {
        String[] strArrM5555t = m5555t();
        if (strArrM5555t != null) {
            String strM5755i = C3100e.m5755i();
            for (String str : strArrM5555t) {
                if (strM5755i != null && strM5755i.equalsIgnoreCase(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static void m5527a(int i9) {
        f4853d = i9;
    }

    /* renamed from: a */
    public static void m5528a(long j9) {
        f4855f = j9;
    }

    /* renamed from: a */
    public static void m5529a(C3050aj c3050aj) {
        f4851b = c3050aj;
        f4856g.put("config_key", c3050aj);
        long jCurrentTimeMillis = System.currentTimeMillis() + 600000;
        f4856g.putLong("config_expire_time_key", Long.valueOf(jCurrentTimeMillis));
        f4852c = jCurrentTimeMillis;
    }

    /* renamed from: a */
    public static void m5530a(boolean z9) {
        f4856g.putBoolean("unknownTry", Boolean.valueOf(z9));
    }

    /* renamed from: a */
    public static boolean m5531a(String str) {
        ArrayList<String> arrayList;
        C3050aj c3050aj = (C3050aj) f4856g.get("config_key");
        if (c3050aj == null || (arrayList = c3050aj.m5472a(1).f4806m) == null) {
            return false;
        }
        return arrayList.contains(str);
    }
}
