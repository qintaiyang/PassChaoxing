package p757m2;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.Random;
import org.json.JSONObject;
import p502d2.C32376a;
import p563f2.C32951e;
import p774n2.C37848d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m2.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37609c {

    /* renamed from: g */
    public static final String f138617g = "alipay_tid_storage";

    /* renamed from: h */
    public static final String f138618h = "tidinfo";

    /* renamed from: i */
    public static final String f138619i = "tid";

    /* renamed from: j */
    public static final String f138620j = "client_key";

    /* renamed from: k */
    public static final String f138621k = "timestamp";

    /* renamed from: l */
    public static final String f138622l = "vimei";

    /* renamed from: m */
    public static final String f138623m = "vimsi";

    /* renamed from: n */
    public static Context f138624n;

    /* renamed from: o */
    public static C37609c f138625o;

    /* renamed from: a */
    public String f138626a;

    /* renamed from: b */
    public String f138627b;

    /* renamed from: c */
    public long f138628c;

    /* renamed from: d */
    public String f138629d;

    /* renamed from: e */
    public String f138630e;

    /* renamed from: f */
    public boolean f138631f = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m2.c$a */
    public static class a {
        /* renamed from: c */
        public static void m154602c(String str, String str2, String str3) {
            m154603d(str, str2, str3, true);
        }

        /* renamed from: h */
        public static String m154607h(String str, String str2) {
            return m154601b(str, str2, true);
        }

        /* renamed from: a */
        public static String m154600a() {
            String packageName;
            try {
                packageName = C37609c.f138624n.getApplicationContext().getPackageName();
            } catch (Throwable th2) {
                C37848d.m155690e(th2);
                packageName = "";
            }
            return (packageName + "0000000000000000000000000000").substring(0, 24);
        }

        /* renamed from: b */
        public static String m154601b(String str, String str2, boolean z11) {
            if (C37609c.f138624n == null) {
                return null;
            }
            String string = C37609c.f138624n.getSharedPreferences(str, 0).getString(str2, null);
            if (!TextUtils.isEmpty(string) && z11) {
                string = C32951e.m133991a(m154600a(), string, string);
                if (TextUtils.isEmpty(string)) {
                    C37848d.m155692g(C32376a.f125344x, "tid_str: pref failed");
                }
            }
            C37848d.m155692g(C32376a.f125344x, "tid_str: from local");
            return string;
        }

        /* renamed from: d */
        public static void m154603d(String str, String str2, String str3, boolean z11) {
            if (C37609c.f138624n == null) {
                return;
            }
            SharedPreferences sharedPreferences = C37609c.f138624n.getSharedPreferences(str, 0);
            if (z11) {
                String strM154600a = m154600a();
                String strM133993c = C32951e.m133993c(strM154600a, str3, str3);
                if (TextUtils.isEmpty(strM133993c)) {
                    String.format("LocalPreference::putLocalPreferences failed %s，%s", str3, strM154600a);
                }
                str3 = strM133993c;
            }
            sharedPreferences.edit().putString(str2, str3).apply();
        }

        /* renamed from: e */
        public static boolean m154604e(String str, String str2) {
            if (C37609c.f138624n == null) {
                return false;
            }
            return C37609c.f138624n.getSharedPreferences(str, 0).contains(str2);
        }

        /* renamed from: f */
        public static void m154605f(String str, String str2) {
            if (C37609c.f138624n == null) {
                return;
            }
            C37609c.f138624n.getSharedPreferences(str, 0).edit().remove(str2).apply();
        }

        /* renamed from: g */
        public static boolean m154606g(String str, String str2) {
            if (C37609c.f138624n == null) {
                return false;
            }
            return C37609c.f138624n.getSharedPreferences(str, 0).contains(str2);
        }
    }

    /* renamed from: a */
    public static synchronized C37609c m154580a(Context context) {
        try {
            if (f138625o == null) {
                f138625o = new C37609c();
            }
            if (f138624n == null) {
                f138625o.m154587g(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f138625o;
    }

    /* renamed from: b */
    public void m154582b() {
        C37848d.m155692g(C32376a.f125344x, "tid_str: del");
        m154597r();
    }

    /* renamed from: c */
    public void m154583c(String str, String str2) {
        C37848d.m155692g(C32376a.f125344x, "tid_str: save");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f138626a = str;
        this.f138627b = str2;
        this.f138628c = System.currentTimeMillis();
        m154598s();
        m154599t();
    }

    /* renamed from: g */
    public final void m154587g(Context context) {
        if (context != null) {
            f138624n = context.getApplicationContext();
        }
        if (this.f138631f) {
            return;
        }
        this.f138631f = true;
        m154596q();
    }

    /* renamed from: h */
    public String m154588h() {
        return this.f138627b;
    }

    /* renamed from: i */
    public String m154589i() {
        return this.f138626a;
    }

    /* renamed from: j */
    public Long m154590j() {
        return Long.valueOf(this.f138628c);
    }

    /* renamed from: k */
    public String m154591k() {
        return this.f138629d;
    }

    /* renamed from: l */
    public String m154592l() {
        return this.f138630e;
    }

    /* renamed from: n */
    public boolean m154594n() {
        return TextUtils.isEmpty(this.f138626a) || TextUtils.isEmpty(this.f138627b) || TextUtils.isEmpty(this.f138629d) || TextUtils.isEmpty(this.f138630e);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m154596q() {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String str;
        String strM154601b;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        String strOptString4 = null;
        try {
            strM154601b = a.m154601b(f138617g, f138618h, true);
        } catch (Exception e11) {
            e = e11;
            strOptString = null;
            strOptString2 = null;
        }
        if (!TextUtils.isEmpty(strM154601b)) {
            JSONObject jSONObject = new JSONObject(strM154601b);
            strOptString = jSONObject.optString("tid", "");
            try {
                strOptString2 = jSONObject.optString(f138620j, "");
                try {
                    lValueOf = Long.valueOf(jSONObject.optLong("timestamp", System.currentTimeMillis()));
                    strOptString3 = jSONObject.optString(f138622l, "");
                    try {
                        strOptString4 = jSONObject.optString(f138623m, "");
                    } catch (Exception e12) {
                        e = e12;
                        C37848d.m155690e(e);
                        str = strOptString4;
                        strOptString4 = strOptString;
                        C37848d.m155692g(C32376a.f125344x, "tid_str: load");
                        if (!m154585e(strOptString4, strOptString2, strOptString3, str)) {
                        }
                    }
                } catch (Exception e13) {
                    e = e13;
                    strOptString3 = null;
                }
            } catch (Exception e14) {
                e = e14;
                strOptString2 = null;
                strOptString3 = strOptString2;
                C37848d.m155690e(e);
                str = strOptString4;
                strOptString4 = strOptString;
                C37848d.m155692g(C32376a.f125344x, "tid_str: load");
                if (!m154585e(strOptString4, strOptString2, strOptString3, str)) {
                }
            }
            str = strOptString4;
            strOptString4 = strOptString;
            C37848d.m155692g(C32376a.f125344x, "tid_str: load");
            if (!m154585e(strOptString4, strOptString2, strOptString3, str)) {
                m154597r();
                return;
            }
            this.f138626a = strOptString4;
            this.f138627b = strOptString2;
            this.f138628c = lValueOf.longValue();
            this.f138629d = strOptString3;
            this.f138630e = str;
            return;
        }
        str = null;
        strOptString2 = null;
        strOptString3 = null;
        C37848d.m155692g(C32376a.f125344x, "tid_str: load");
        if (!m154585e(strOptString4, strOptString2, strOptString3, str)) {
        }
    }

    /* renamed from: r */
    public final void m154597r() {
        this.f138626a = "";
        this.f138627b = m154586f();
        this.f138628c = System.currentTimeMillis();
        this.f138629d = m154595p();
        this.f138630e = m154595p();
        a.m154605f(f138617g, f138618h);
    }

    /* renamed from: s */
    public final void m154598s() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", this.f138626a);
            jSONObject.put(f138620j, this.f138627b);
            jSONObject.put("timestamp", this.f138628c);
            jSONObject.put(f138622l, this.f138629d);
            jSONObject.put(f138623m, this.f138630e);
            a.m154603d(f138617g, f138618h, jSONObject.toString(), true);
        } catch (Exception e11) {
            C37848d.m155690e(e11);
        }
    }

    /* renamed from: d */
    public final void m154584d(String str, String str2, String str3, String str4, Long l11) {
        if (m154585e(str, str2, str3, str4)) {
            return;
        }
        this.f138626a = str;
        this.f138627b = str2;
        this.f138629d = str3;
        this.f138630e = str4;
        if (l11 == null) {
            this.f138628c = System.currentTimeMillis();
        } else {
            this.f138628c = l11.longValue();
        }
        m154598s();
    }

    /* renamed from: e */
    public final boolean m154585e(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            return false;
        }
        return true;
    }

    /* renamed from: f */
    public String m154586f() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        if (hexString.length() > 10) {
            return hexString.substring(hexString.length() - 10);
        }
        return hexString;
    }

    /* renamed from: m */
    public boolean m154593m() {
        return m154594n();
    }

    /* renamed from: p */
    public final String m154595p() {
        return Long.toHexString(System.currentTimeMillis()) + (new Random().nextInt(9000) + 1000);
    }

    /* renamed from: t */
    public final void m154599t() {
    }
}
