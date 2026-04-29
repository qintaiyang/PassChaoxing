package p731l2;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.rongkecloud.p435av.p436db.table.AVCallLogColumns;
import com.umeng.analytics.pro.C30777bt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import p056c2.C3086a;
import p056c2.C3087b;
import p502d2.C32376a;
import p533e2.C32695a;
import p774n2.C37848d;
import p774n2.C37855k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37307a {

    /* renamed from: j */
    public static final String f137765j = "\"&";

    /* renamed from: k */
    public static final String f137766k = "&";

    /* renamed from: l */
    public static final String f137767l = "bizcontext=\"";

    /* renamed from: m */
    public static final String f137768m = "bizcontext=";

    /* renamed from: n */
    public static final String f137769n = "\"";

    /* renamed from: o */
    public static final String f137770o = "appkey";

    /* renamed from: p */
    public static final String f137771p = "ty";

    /* renamed from: q */
    public static final String f137772q = "sv";

    /* renamed from: r */
    public static final String f137773r = "an";

    /* renamed from: s */
    public static final String f137774s = "setting";

    /* renamed from: t */
    public static final String f137775t = "av";

    /* renamed from: u */
    public static final String f137776u = "sdk_start_time";

    /* renamed from: v */
    public static final String f137777v = "extInfo";

    /* renamed from: w */
    public static final String f137778w = "ap_link_token";

    /* renamed from: x */
    public static final String f137779x = "act_info";

    /* renamed from: y */
    public static final String f137780y = "UTF-8";

    /* renamed from: a */
    public String f137781a;

    /* renamed from: b */
    public String f137782b;

    /* renamed from: c */
    public Context f137783c;

    /* renamed from: d */
    public final String f137784d;

    /* renamed from: e */
    public final long f137785e;

    /* renamed from: f */
    public final int f137786f;

    /* renamed from: g */
    public final String f137787g;

    /* renamed from: h */
    public final ActivityInfo f137788h;

    /* renamed from: i */
    public final C3087b f137789i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l2.a$a */
    public static final class a {

        /* renamed from: a */
        public static final HashMap<UUID, C37307a> f137790a = new HashMap<>();

        /* renamed from: b */
        public static final HashMap<String, C37307a> f137791b = new HashMap<>();

        /* renamed from: c */
        public static final String f137792c = "i_uuid_b_c";

        /* renamed from: a */
        public static C37307a m153498a(Intent intent) {
            if (intent == null) {
                return null;
            }
            Serializable serializableExtra = intent.getSerializableExtra(f137792c);
            if (serializableExtra instanceof UUID) {
                return f137790a.remove((UUID) serializableExtra);
            }
            return null;
        }

        /* renamed from: c */
        public static void m153500c(C37307a c37307a, Intent intent) {
            if (c37307a == null || intent == null) {
                return;
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            f137790a.put(uuidRandomUUID, c37307a);
            intent.putExtra(f137792c, uuidRandomUUID);
        }

        /* renamed from: d */
        public static void m153501d(C37307a c37307a, String str) {
            if (c37307a == null || TextUtils.isEmpty(str)) {
                return;
            }
            f137791b.put(str, c37307a);
        }

        /* renamed from: b */
        public static C37307a m153499b(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return f137791b.remove(str);
        }
    }

    /* renamed from: o */
    public static C37307a m153485o() {
        return null;
    }

    /* renamed from: f */
    public static HashMap<String, String> m153483f(C37307a c37307a) {
        HashMap<String, String> map = new HashMap<>();
        if (c37307a != null) {
            map.put("sdk_ver", "15.8.02");
            map.put("app_name", c37307a.f137782b);
            map.put("token", c37307a.f137784d);
            map.put(AVCallLogColumns.CALL_TYPE, c37307a.f137787g);
            map.put("ts_api_invoke", String.valueOf(c37307a.f137785e));
        }
        return map;
    }

    /* renamed from: a */
    public Context m153486a() {
        return this.f137783c;
    }

    /* renamed from: c */
    public String m153488c(String str, String str2) {
        String str3;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appkey", C32376a.f125326f);
            jSONObject.put("ty", "and_lite");
            jSONObject.put(f137772q, "h.a.3.8.02");
            if (!this.f137782b.contains(f137774s) || !C37855k.m155753X(this.f137783c)) {
                jSONObject.put(f137773r, this.f137782b);
            }
            jSONObject.put(f137775t, this.f137781a);
            jSONObject.put(f137776u, System.currentTimeMillis());
            jSONObject.put("extInfo", m153496m());
            if (this.f137788h != null) {
                str3 = this.f137788h.name + "|" + this.f137788h.launchMode;
            } else {
                str3 = "null";
            }
            jSONObject.put(f137779x, str3);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(str, str2);
            }
            return jSONObject.toString();
        } catch (Throwable th2) {
            C37848d.m155690e(th2);
            return "";
        }
    }

    /* renamed from: g */
    public String m153491g() {
        return this.f137782b;
    }

    /* renamed from: h */
    public final String m153492h(String str) {
        try {
            String strM153489d = m153489d(str, "&", f137768m);
            if (TextUtils.isEmpty(strM153489d)) {
                return str + "&" + m153493i(f137768m, "");
            }
            int iIndexOf = str.indexOf(strM153489d);
            return str.substring(0, iIndexOf) + m153490e(strM153489d, f137768m, "", true) + str.substring(iIndexOf + strM153489d.length());
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: i */
    public final String m153493i(String str, String str2) throws JSONException, UnsupportedEncodingException {
        return str + m153488c("", "") + str2;
    }

    /* renamed from: j */
    public String m153494j() {
        return this.f137781a;
    }

    /* renamed from: k */
    public final String m153495k(String str) {
        try {
            String strM153489d = m153489d(str, f137765j, f137767l);
            if (TextUtils.isEmpty(strM153489d)) {
                return str + "&" + m153493i(f137767l, "\"");
            }
            if (!strM153489d.endsWith("\"")) {
                strM153489d = strM153489d + "\"";
            }
            int iIndexOf = str.indexOf(strM153489d);
            return str.substring(0, iIndexOf) + m153490e(strM153489d, f137767l, "\"", false) + str.substring(iIndexOf + strM153489d.length());
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: m */
    public final JSONObject m153496m() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(f137778w, this.f137784d);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: n */
    public final boolean m153497n(String str) {
        return !str.contains(f137765j);
    }

    public C37307a(Context context, String str, String str2) throws PackageManager.NameNotFoundException {
        String str3;
        this.f137781a = "";
        this.f137782b = "";
        this.f137783c = null;
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        this.f137789i = new C3087b(context, zIsEmpty);
        String strM153484l = m153484l(str, this.f137782b);
        this.f137784d = strM153484l;
        this.f137785e = SystemClock.elapsedRealtime();
        this.f137786f = C37855k.m155747R();
        ActivityInfo activityInfoM155755a = C37855k.m155755a(context);
        this.f137788h = activityInfoM155755a;
        this.f137787g = str2;
        if (!zIsEmpty) {
            C3086a.m4970d(this, C3087b.f3582l, "eptyp", str2 + "|" + strM153484l);
            if (activityInfoM155755a != null) {
                str3 = activityInfoM155755a.name + "|" + activityInfoM155755a.launchMode;
            } else {
                str3 = "null";
            }
            C3086a.m4970d(this, C3087b.f3582l, "actInfo", str3);
            C3086a.m4970d(this, C3087b.f3582l, NotificationCompat.CATEGORY_SYSTEM, C37855k.m155763i(this));
        }
        try {
            this.f137783c = context.getApplicationContext();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            this.f137781a = packageInfo.versionName;
            this.f137782b = packageInfo.packageName;
        } catch (Exception e11) {
            C37848d.m155690e(e11);
        }
        if (!zIsEmpty) {
            C3086a.m4969c(this, C3087b.f3582l, C30777bt.f117964aN + C37855k.m155747R());
            C3086a.m4970d(this, C3087b.f3582l, C3087b.f3564U, "" + SystemClock.elapsedRealtime());
            C3086a.m4968b(context, this, str, this.f137784d);
        }
        if (!zIsEmpty && C32695a.m132948H().m132956C()) {
            C32695a.m132948H().m132963f(this, this.f137783c, true);
        }
    }

    /* renamed from: l */
    public static String m153484l(String str, String str2) {
        try {
            Locale locale = Locale.getDefault();
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            return String.format("EP%s%s_%s", "1", C37855k.m155745P(String.format(locale, "%s%s%d%s", str, str2, Long.valueOf(System.currentTimeMillis()), UUID.randomUUID().toString())), Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable unused) {
            return Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
    }

    /* renamed from: b */
    public String m153487b(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("new_external_info==")) {
            return str;
        }
        if (m153497n(str)) {
            return m153492h(str);
        }
        return m153495k(str);
    }

    /* renamed from: d */
    public final String m153489d(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(str2);
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            if (!TextUtils.isEmpty(strArrSplit[i11]) && strArrSplit[i11].startsWith(str3)) {
                return strArrSplit[i11];
            }
        }
        return null;
    }

    /* renamed from: e */
    public final String m153490e(String str, String str2, String str3, boolean z11) throws JSONException, UnsupportedEncodingException {
        JSONObject jSONObject;
        String strSubstring = str.substring(str2.length());
        boolean z12 = false;
        String strSubstring2 = strSubstring.substring(0, strSubstring.length() - str3.length());
        if (strSubstring2.length() >= 2 && strSubstring2.startsWith("\"") && strSubstring2.endsWith("\"")) {
            jSONObject = new JSONObject(strSubstring2.substring(1, strSubstring2.length() - 1));
            z12 = true;
        } else {
            jSONObject = new JSONObject(strSubstring2);
        }
        if (!jSONObject.has("appkey")) {
            jSONObject.put("appkey", C32376a.f125326f);
        }
        if (!jSONObject.has("ty")) {
            jSONObject.put("ty", "and_lite");
        }
        if (!jSONObject.has(f137772q)) {
            jSONObject.put(f137772q, "h.a.3.8.02");
        }
        if (!jSONObject.has(f137773r) && (!this.f137782b.contains(f137774s) || !C37855k.m155753X(this.f137783c))) {
            jSONObject.put(f137773r, this.f137782b);
        }
        if (!jSONObject.has(f137775t)) {
            jSONObject.put(f137775t, this.f137781a);
        }
        if (!jSONObject.has(f137776u)) {
            jSONObject.put(f137776u, System.currentTimeMillis());
        }
        if (!jSONObject.has("extInfo")) {
            jSONObject.put("extInfo", m153496m());
        }
        String string = jSONObject.toString();
        if (z12) {
            string = "\"" + string + "\"";
        }
        return str2 + string + str3;
    }
}
