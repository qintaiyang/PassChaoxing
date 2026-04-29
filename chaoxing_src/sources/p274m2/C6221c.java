package p274m2;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alipay.sdk.app.OpenAuthTask;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;
import p180d2.C5692a;
import p203f2.C5837e;
import p284n2.C6271d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m2.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6221c {

    /* renamed from: g */
    public static final String f19123g = "alipay_tid_storage";

    /* renamed from: h */
    public static final String f19124h = "tidinfo";

    /* renamed from: i */
    public static final String f19125i = "tid";

    /* renamed from: j */
    public static final String f19126j = "client_key";

    /* renamed from: k */
    public static final String f19127k = "timestamp";

    /* renamed from: l */
    public static final String f19128l = "vimei";

    /* renamed from: m */
    public static final String f19129m = "vimsi";

    /* renamed from: n */
    public static Context f19130n;

    /* renamed from: o */
    public static C6221c f19131o;

    /* renamed from: a */
    public String f19132a;

    /* renamed from: b */
    public String f19133b;

    /* renamed from: c */
    public long f19134c;

    /* renamed from: d */
    public String f19135d;

    /* renamed from: e */
    public String f19136e;

    /* renamed from: f */
    public boolean f19137f = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m2.c$a */
    public static class a {
        /* renamed from: c */
        public static void m20693c(String str, String str2, String str3) {
            m20694d(str, str2, str3, true);
        }

        /* renamed from: h */
        public static String m20698h(String str, String str2) {
            return m20692b(str, str2, true);
        }

        /* renamed from: a */
        public static String m20691a() {
            String packageName;
            try {
                packageName = C6221c.f19130n.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                C6271d.m20878e(th);
                packageName = "";
            }
            return (packageName + "0000000000000000000000000000").substring(0, 24);
        }

        /* renamed from: b */
        public static String m20692b(String str, String str2, boolean z9) {
            if (C6221c.f19130n == null) {
                return null;
            }
            String string = C6221c.f19130n.getSharedPreferences(str, 0).getString(str2, null);
            if (!TextUtils.isEmpty(string) && z9) {
                string = C5837e.m19674a(m20691a(), string, string);
                if (TextUtils.isEmpty(string)) {
                    C6271d.m20880g(C5692a.f17686x, "tid_str: pref failed");
                }
            }
            C6271d.m20880g(C5692a.f17686x, "tid_str: from local");
            return string;
        }

        /* renamed from: d */
        public static void m20694d(String str, String str2, String str3, boolean z9) {
            if (C6221c.f19130n == null) {
                return;
            }
            SharedPreferences sharedPreferences = C6221c.f19130n.getSharedPreferences(str, 0);
            if (z9) {
                String strM20691a = m20691a();
                String strM19676c = C5837e.m19676c(strM20691a, str3, str3);
                if (TextUtils.isEmpty(strM19676c)) {
                    String.format("LocalPreference::putLocalPreferences failed %s，%s", str3, strM20691a);
                }
                str3 = strM19676c;
            }
            sharedPreferences.edit().putString(str2, str3).apply();
        }

        /* renamed from: e */
        public static boolean m20695e(String str, String str2) {
            if (C6221c.f19130n == null) {
                return false;
            }
            return C6221c.f19130n.getSharedPreferences(str, 0).contains(str2);
        }

        /* renamed from: f */
        public static void m20696f(String str, String str2) {
            if (C6221c.f19130n == null) {
                return;
            }
            C6221c.f19130n.getSharedPreferences(str, 0).edit().remove(str2).apply();
        }

        /* renamed from: g */
        public static boolean m20697g(String str, String str2) {
            if (C6221c.f19130n == null) {
                return false;
            }
            return C6221c.f19130n.getSharedPreferences(str, 0).contains(str2);
        }
    }

    /* renamed from: a */
    public static synchronized C6221c m20671a(Context context) {
        try {
            if (f19131o == null) {
                f19131o = new C6221c();
            }
            if (f19130n == null) {
                f19131o.m20678g(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f19131o;
    }

    /* renamed from: b */
    public void m20673b() {
        C6271d.m20880g(C5692a.f17686x, "tid_str: del");
        m20688r();
    }

    /* renamed from: c */
    public void m20674c(String str, String str2) throws JSONException {
        C6271d.m20880g(C5692a.f17686x, "tid_str: save");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f19132a = str;
        this.f19133b = str2;
        this.f19134c = System.currentTimeMillis();
        m20689s();
        m20690t();
    }

    /* renamed from: g */
    public final void m20678g(Context context) {
        if (context != null) {
            f19130n = context.getApplicationContext();
        }
        if (this.f19137f) {
            return;
        }
        this.f19137f = true;
        m20687q();
    }

    /* renamed from: h */
    public String m20679h() {
        return this.f19133b;
    }

    /* renamed from: i */
    public String m20680i() {
        return this.f19132a;
    }

    /* renamed from: j */
    public Long m20681j() {
        return Long.valueOf(this.f19134c);
    }

    /* renamed from: k */
    public String m20682k() {
        return this.f19135d;
    }

    /* renamed from: l */
    public String m20683l() {
        return this.f19136e;
    }

    /* renamed from: n */
    public boolean m20685n() {
        return TextUtils.isEmpty(this.f19132a) || TextUtils.isEmpty(this.f19133b) || TextUtils.isEmpty(this.f19135d) || TextUtils.isEmpty(this.f19136e);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m20687q() {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String str;
        String strM20692b;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        String strOptString4 = null;
        try {
            strM20692b = a.m20692b(f19123g, f19124h, true);
        } catch (Exception e10) {
            e = e10;
            strOptString = null;
            strOptString2 = null;
        }
        if (!TextUtils.isEmpty(strM20692b)) {
            JSONObject jSONObject = new JSONObject(strM20692b);
            strOptString = jSONObject.optString("tid", "");
            try {
                strOptString2 = jSONObject.optString(f19126j, "");
                try {
                    lValueOf = Long.valueOf(jSONObject.optLong("timestamp", System.currentTimeMillis()));
                    strOptString3 = jSONObject.optString(f19128l, "");
                    try {
                        strOptString4 = jSONObject.optString(f19129m, "");
                    } catch (Exception e11) {
                        e = e11;
                        C6271d.m20878e(e);
                        str = strOptString4;
                        strOptString4 = strOptString;
                        C6271d.m20880g(C5692a.f17686x, "tid_str: load");
                        if (!m20676e(strOptString4, strOptString2, strOptString3, str)) {
                        }
                    }
                } catch (Exception e12) {
                    e = e12;
                    strOptString3 = null;
                }
            } catch (Exception e13) {
                e = e13;
                strOptString2 = null;
                strOptString3 = strOptString2;
                C6271d.m20878e(e);
                str = strOptString4;
                strOptString4 = strOptString;
                C6271d.m20880g(C5692a.f17686x, "tid_str: load");
                if (!m20676e(strOptString4, strOptString2, strOptString3, str)) {
                }
            }
            str = strOptString4;
            strOptString4 = strOptString;
            C6271d.m20880g(C5692a.f17686x, "tid_str: load");
            if (!m20676e(strOptString4, strOptString2, strOptString3, str)) {
                m20688r();
                return;
            }
            this.f19132a = strOptString4;
            this.f19133b = strOptString2;
            this.f19134c = lValueOf.longValue();
            this.f19135d = strOptString3;
            this.f19136e = str;
            return;
        }
        str = null;
        strOptString2 = null;
        strOptString3 = null;
        C6271d.m20880g(C5692a.f17686x, "tid_str: load");
        if (!m20676e(strOptString4, strOptString2, strOptString3, str)) {
        }
    }

    /* renamed from: r */
    public final void m20688r() {
        this.f19132a = "";
        this.f19133b = m20677f();
        this.f19134c = System.currentTimeMillis();
        this.f19135d = m20686p();
        this.f19136e = m20686p();
        a.m20696f(f19123g, f19124h);
    }

    /* renamed from: s */
    public final void m20689s() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", this.f19132a);
            jSONObject.put(f19126j, this.f19133b);
            jSONObject.put("timestamp", this.f19134c);
            jSONObject.put(f19128l, this.f19135d);
            jSONObject.put(f19129m, this.f19136e);
            a.m20694d(f19123g, f19124h, jSONObject.toString(), true);
        } catch (Exception e10) {
            C6271d.m20878e(e10);
        }
    }

    /* renamed from: d */
    public final void m20675d(String str, String str2, String str3, String str4, Long l9) throws JSONException {
        if (m20676e(str, str2, str3, str4)) {
            return;
        }
        this.f19132a = str;
        this.f19133b = str2;
        this.f19135d = str3;
        this.f19136e = str4;
        if (l9 == null) {
            this.f19134c = System.currentTimeMillis();
        } else {
            this.f19134c = l9.longValue();
        }
        m20689s();
    }

    /* renamed from: e */
    public final boolean m20676e(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            return false;
        }
        return true;
    }

    /* renamed from: f */
    public String m20677f() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        if (hexString.length() > 10) {
            return hexString.substring(hexString.length() - 10);
        }
        return hexString;
    }

    /* renamed from: m */
    public boolean m20684m() {
        return m20685n();
    }

    /* renamed from: p */
    public final String m20686p() {
        return Long.toHexString(System.currentTimeMillis()) + (new Random().nextInt(OpenAuthTask.f7936g) + 1000);
    }

    /* renamed from: t */
    public final void m20690t() {
    }
}
