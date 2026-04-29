package cn.com.chinatelecom.account.api.p023d;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import cn.com.chinatelecom.account.api.p020a.C2633d;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.com.chinatelecom.account.api.d.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2659j {

    /* renamed from: a */
    public static final byte[] f2244a = {-30, -91, -67, -20, -69, -120, -30, -68, -113, -20, -99, -68};

    /* renamed from: b */
    public static final byte[] f2245b = {-30, -91, -67, -20, -69, -120, -19, -73, -101, -19, -79, -106, -17, -74, -120, -17, -78, -78};

    /* renamed from: c */
    public static final byte[] f2246c = {-17, -103, -121, -17, -80, -98, -19, -86, -117, -29, -98, -109, -30, -91, -91};

    /* renamed from: d */
    public static final byte[] f2247d = {-20, -99, -86, -19, -73, -101, -19, -79, -106, -30, -75, -108, -20, -124, -81};

    /* renamed from: e */
    public static final byte[] f2248e = {-19, -83, -79, -17, Byte.MIN_VALUE, -94, -19, -73, -101, -19, -79, -106, -20, -106, -96, -17, -74, -118, -17, -102, -91};

    /* renamed from: f */
    public static final byte[] f2249f = {89, 101, 105, 97, 111, 126, -30, -68, -113, -20, -99, -68, -17, -74, -120, -17, -78, -78};

    /* renamed from: g */
    public static final byte[] f2250g = {-17, -107, -107, -17, -102, -121, -30, -83, -87, -20, -108, -102, -17, -74, -120, -17, -78, -78};

    /* renamed from: h */
    public static final byte[] f2251h = {67, 69, -17, -74, -120, -17, -78, -78};

    /* renamed from: i */
    public static final byte[] f2252i = {-19, -109, -79, -17, -73, -97, -19, -79, -103, -20, -108, -106, -18, -78, -80, -19, -93, -80};

    /* renamed from: j */
    public static final byte[] f2253j = {-19, -109, -79, -17, -73, -97, -17, -74, -120, -17, -78, -78};

    /* renamed from: k */
    public static final byte[] f2254k = {-29, -88, -114, -19, -109, -79, -17, -73, -97, -17, -74, -120, -17, -78, -78};

    /* renamed from: l */
    public static final byte[] f2255l = {-30, -91, -67, -17, -113, -126, -17, -126, -105, -17, -83, -127, -17, -122, -100, 89, 78, 65};

    /* renamed from: m */
    public static final byte[] f2256m = {-19, -98, -94, -20, -126, -67, -17, -113, -71, -29, -99, -89, -19, -97, -122, -29, -105, -88};

    /* renamed from: n */
    public static final byte[] f2257n = {-17, -113, -68, -18, -79, -100, -19, -109, -79, -17, -73, -97, -20, -100, -77, -17, -74, -123};

    /* renamed from: o */
    public static final byte[] f2258o = {93, 67, 76, 67, -17, -126, -115, -20, -121, -88, -30, -68, -113, -20, -99, -68};

    /* renamed from: p */
    public static final byte[] f2259p = {93, 67, 76, 67, -17, -126, -115, -20, -121, -88, -17, -74, -120, -17, -78, -78};

    /* renamed from: q */
    public static final byte[] f2260q = {-17, -125, -121, -19, -73, -92, -17, -107, -107, -17, -102, -121, -30, -83, -87, -20, -108, -102, -17, -82, -69, -30, -66, -81};

    /* renamed from: r */
    public static final byte[] f2261r = {111, 100, 105, 120, 115, 122, 126, 42, 111, 114, 105, 111, 122, 126, 99, 101, 100};

    /* renamed from: a */
    public static String m2261a(int i2, String str) {
        return m2262a(i2, str, null);
    }

    /* renamed from: b */
    public static JSONObject m2264b() {
        return m2266b(80001, C2633d.m2092a(f2245b), null);
    }

    /* renamed from: a */
    public static String m2262a(int i2, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", i2);
            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("reqId", str2);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: b */
    public static JSONObject m2265b(int i2, String str) {
        return m2266b(i2, str, null);
    }

    /* renamed from: c */
    public static JSONObject m2267c() {
        return m2265b(80000, C2633d.m2092a(f2244a));
    }

    /* renamed from: d */
    public static JSONObject m2268d() {
        return m2265b(80004, C2633d.m2092a(f2248e));
    }

    /* renamed from: e */
    public static JSONObject m2269e() {
        return m2265b(80103, C2633d.m2092a(f2255l));
    }

    /* renamed from: f */
    public static String m2270f() {
        return m2261a(80200, C2633d.m2092a(f2256m));
    }

    /* renamed from: g */
    public static String m2271g() {
        return m2261a(80100, C2633d.m2092a(f2252i));
    }

    /* renamed from: h */
    public static String m2272h() {
        return m2261a(80101, C2633d.m2092a(f2253j));
    }

    /* renamed from: i */
    public static JSONObject m2273i() {
        return m2265b(80102, C2633d.m2092a(f2254k));
    }

    /* renamed from: j */
    public static String m2274j() {
        return m2261a(80201, C2633d.m2092a(f2257n));
    }

    /* renamed from: a */
    public static JSONObject m2263a() {
        return m2265b(80003, C2633d.m2092a(f2247d));
    }

    /* renamed from: b */
    public static JSONObject m2266b(int i2, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", i2);
            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str);
            if (TextUtils.isEmpty(str2)) {
                return jSONObject;
            }
            jSONObject.put("reqId", str2);
            return jSONObject;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return jSONObject;
        }
    }
}
