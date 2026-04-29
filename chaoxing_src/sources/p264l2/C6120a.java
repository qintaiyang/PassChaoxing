package p264l2;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import p026c2.C2655a;
import p026c2.C2656b;
import p180d2.C5692a;
import p192e2.C5792a;
import p284n2.C6271d;
import p284n2.C6278k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6120a {

    /* renamed from: j */
    public static final String f18901j = "\"&";

    /* renamed from: k */
    public static final String f18902k = "&";

    /* renamed from: l */
    public static final String f18903l = "bizcontext=\"";

    /* renamed from: m */
    public static final String f18904m = "bizcontext=";

    /* renamed from: n */
    public static final String f18905n = "\"";

    /* renamed from: o */
    public static final String f18906o = "appkey";

    /* renamed from: p */
    public static final String f18907p = "ty";

    /* renamed from: q */
    public static final String f18908q = "sv";

    /* renamed from: r */
    public static final String f18909r = "an";

    /* renamed from: s */
    public static final String f18910s = "setting";

    /* renamed from: t */
    public static final String f18911t = "av";

    /* renamed from: u */
    public static final String f18912u = "sdk_start_time";

    /* renamed from: v */
    public static final String f18913v = "extInfo";

    /* renamed from: w */
    public static final String f18914w = "ap_link_token";

    /* renamed from: x */
    public static final String f18915x = "act_info";

    /* renamed from: y */
    public static final String f18916y = "UTF-8";

    /* renamed from: a */
    public String f18917a;

    /* renamed from: b */
    public String f18918b;

    /* renamed from: c */
    public Context f18919c;

    /* renamed from: d */
    public final String f18920d;

    /* renamed from: e */
    public final long f18921e;

    /* renamed from: f */
    public final int f18922f;

    /* renamed from: g */
    public final String f18923g;

    /* renamed from: h */
    public final ActivityInfo f18924h;

    /* renamed from: i */
    public final C2656b f18925i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l2.a$a */
    public static final class a {

        /* renamed from: a */
        public static final HashMap<UUID, C6120a> f18926a = new HashMap<>();

        /* renamed from: b */
        public static final HashMap<String, C6120a> f18927b = new HashMap<>();

        /* renamed from: c */
        public static final String f18928c = "i_uuid_b_c";

        /* renamed from: a */
        public static C6120a m20532a(Intent intent) {
            if (intent == null) {
                return null;
            }
            Serializable serializableExtra = intent.getSerializableExtra(f18928c);
            if (serializableExtra instanceof UUID) {
                return f18926a.remove((UUID) serializableExtra);
            }
            return null;
        }

        /* renamed from: c */
        public static void m20534c(C6120a c6120a, Intent intent) {
            if (c6120a == null || intent == null) {
                return;
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            f18926a.put(uuidRandomUUID, c6120a);
            intent.putExtra(f18928c, uuidRandomUUID);
        }

        /* renamed from: d */
        public static void m20535d(C6120a c6120a, String str) {
            if (c6120a == null || TextUtils.isEmpty(str)) {
                return;
            }
            f18927b.put(str, c6120a);
        }

        /* renamed from: b */
        public static C6120a m20533b(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return f18927b.remove(str);
        }
    }

    /* renamed from: o */
    public static C6120a m20519o() {
        return null;
    }

    /* renamed from: f */
    public static HashMap<String, String> m20517f(C6120a c6120a) {
        HashMap<String, String> map = new HashMap<>();
        if (c6120a != null) {
            map.put("sdk_ver", C5692a.f17671i);
            map.put("app_name", c6120a.f18918b);
            map.put("token", c6120a.f18920d);
            map.put("call_type", c6120a.f18923g);
            map.put("ts_api_invoke", String.valueOf(c6120a.f18921e));
        }
        return map;
    }

    /* renamed from: a */
    public Context m20520a() {
        return this.f18919c;
    }

    /* renamed from: c */
    public String m20522c(String str, String str2) {
        String str3;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appkey", C5692a.f17668f);
            jSONObject.put("ty", "and_lite");
            jSONObject.put(f18908q, C5692a.f17670h);
            if (!this.f18918b.contains(f18910s) || !C6278k.m20941X(this.f18919c)) {
                jSONObject.put(f18909r, this.f18918b);
            }
            jSONObject.put(f18911t, this.f18917a);
            jSONObject.put(f18912u, System.currentTimeMillis());
            jSONObject.put(f18913v, m20530m());
            if (this.f18924h != null) {
                str3 = this.f18924h.name + "|" + this.f18924h.launchMode;
            } else {
                str3 = "null";
            }
            jSONObject.put(f18915x, str3);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(str, str2);
            }
            return jSONObject.toString();
        } catch (Throwable th) {
            C6271d.m20878e(th);
            return "";
        }
    }

    /* renamed from: g */
    public String m20525g() {
        return this.f18918b;
    }

    /* renamed from: h */
    public final String m20526h(String str) {
        try {
            String strM20523d = m20523d(str, "&", f18904m);
            if (TextUtils.isEmpty(strM20523d)) {
                return str + "&" + m20527i(f18904m, "");
            }
            int iIndexOf = str.indexOf(strM20523d);
            return str.substring(0, iIndexOf) + m20524e(strM20523d, f18904m, "", true) + str.substring(iIndexOf + strM20523d.length());
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: i */
    public final String m20527i(String str, String str2) throws JSONException, UnsupportedEncodingException {
        return str + m20522c("", "") + str2;
    }

    /* renamed from: j */
    public String m20528j() {
        return this.f18917a;
    }

    /* renamed from: k */
    public final String m20529k(String str) {
        try {
            String strM20523d = m20523d(str, f18901j, f18903l);
            if (TextUtils.isEmpty(strM20523d)) {
                return str + "&" + m20527i(f18903l, "\"");
            }
            if (!strM20523d.endsWith("\"")) {
                strM20523d = strM20523d + "\"";
            }
            int iIndexOf = str.indexOf(strM20523d);
            return str.substring(0, iIndexOf) + m20524e(strM20523d, f18903l, "\"", false) + str.substring(iIndexOf + strM20523d.length());
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: m */
    public final JSONObject m20530m() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(f18914w, this.f18920d);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: n */
    public final boolean m20531n(String str) {
        return !str.contains(f18901j);
    }

    public C6120a(Context context, String str, String str2) throws PackageManager.NameNotFoundException {
        String str3;
        this.f18917a = "";
        this.f18918b = "";
        this.f18919c = null;
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        this.f18925i = new C2656b(context, zIsEmpty);
        String strM20518l = m20518l(str, this.f18918b);
        this.f18920d = strM20518l;
        this.f18921e = SystemClock.elapsedRealtime();
        this.f18922f = C6278k.m20935R();
        ActivityInfo activityInfoM20943a = C6278k.m20943a(context);
        this.f18924h = activityInfoM20943a;
        this.f18923g = str2;
        if (!zIsEmpty) {
            C2655a.m2064d(this, C2656b.f2125l, "eptyp", str2 + "|" + strM20518l);
            if (activityInfoM20943a != null) {
                str3 = activityInfoM20943a.name + "|" + activityInfoM20943a.launchMode;
            } else {
                str3 = "null";
            }
            C2655a.m2064d(this, C2656b.f2125l, "actInfo", str3);
            C2655a.m2064d(this, C2656b.f2125l, NotificationCompat.CATEGORY_SYSTEM, C6278k.m20951i(this));
        }
        try {
            this.f18919c = context.getApplicationContext();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            this.f18917a = packageInfo.versionName;
            this.f18918b = packageInfo.packageName;
        } catch (Exception e10) {
            C6271d.m20878e(e10);
        }
        if (!zIsEmpty) {
            C2655a.m2063c(this, C2656b.f2125l, "u" + C6278k.m20935R());
            C2655a.m2064d(this, C2656b.f2125l, C2656b.f2107U, "" + SystemClock.elapsedRealtime());
            C2655a.m2062b(context, this, str, this.f18920d);
        }
        if (!zIsEmpty && C5792a.m19402H().m19410C()) {
            C5792a.m19402H().m19417f(this, this.f18919c, true);
        }
    }

    /* renamed from: l */
    public static String m20518l(String str, String str2) {
        try {
            Locale locale = Locale.getDefault();
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            return String.format("EP%s%s_%s", "1", C6278k.m20933P(String.format(locale, "%s%s%d%s", str, str2, Long.valueOf(System.currentTimeMillis()), UUID.randomUUID().toString())), Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable unused) {
            return "-";
        }
    }

    /* renamed from: b */
    public String m20521b(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("new_external_info==")) {
            return str;
        }
        if (m20531n(str)) {
            return m20526h(str);
        }
        return m20529k(str);
    }

    /* renamed from: d */
    public final String m20523d(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(str2);
        for (int i9 = 0; i9 < strArrSplit.length; i9++) {
            if (!TextUtils.isEmpty(strArrSplit[i9]) && strArrSplit[i9].startsWith(str3)) {
                return strArrSplit[i9];
            }
        }
        return null;
    }

    /* renamed from: e */
    public final String m20524e(String str, String str2, String str3, boolean z9) throws JSONException, UnsupportedEncodingException {
        JSONObject jSONObject;
        String strSubstring = str.substring(str2.length());
        boolean z10 = false;
        String strSubstring2 = strSubstring.substring(0, strSubstring.length() - str3.length());
        if (strSubstring2.length() >= 2 && strSubstring2.startsWith("\"") && strSubstring2.endsWith("\"")) {
            jSONObject = new JSONObject(strSubstring2.substring(1, strSubstring2.length() - 1));
            z10 = true;
        } else {
            jSONObject = new JSONObject(strSubstring2);
        }
        if (!jSONObject.has("appkey")) {
            jSONObject.put("appkey", C5692a.f17668f);
        }
        if (!jSONObject.has("ty")) {
            jSONObject.put("ty", "and_lite");
        }
        if (!jSONObject.has(f18908q)) {
            jSONObject.put(f18908q, C5692a.f17670h);
        }
        if (!jSONObject.has(f18909r) && (!this.f18918b.contains(f18910s) || !C6278k.m20941X(this.f18919c))) {
            jSONObject.put(f18909r, this.f18918b);
        }
        if (!jSONObject.has(f18911t)) {
            jSONObject.put(f18911t, this.f18917a);
        }
        if (!jSONObject.has(f18912u)) {
            jSONObject.put(f18912u, System.currentTimeMillis());
        }
        if (!jSONObject.has(f18913v)) {
            jSONObject.put(f18913v, m20530m());
        }
        String string = jSONObject.toString();
        if (z10) {
            string = "\"" + string + "\"";
        }
        return str2 + string + str3;
    }
}
