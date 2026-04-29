package cn.com.chinatelecom.account.api.p023d;

import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import anet.channel.util.HttpConstant;
import cn.com.chinatelecom.account.api.C2629a;
import cn.com.chinatelecom.account.api.C2634b;
import cn.com.chinatelecom.account.api.p020a.C2633d;
import cn.com.chinatelecom.account.api.p022c.C2642b;
import cn.com.chinatelecom.account.api.p022c.C2644d;
import cn.com.chinatelecom.account.api.p022c.C2647g;
import cn.com.chinatelecom.account.api.p022c.C2648h;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.com.chinatelecom.account.api.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C2650a {

    /* renamed from: a */
    private static final String f2193a = "a";

    /* renamed from: b */
    private static HashMap<String, String> f2194b = new HashMap<>();

    /* renamed from: a */
    public static long m2172a(Context context) {
        return C2652c.m2188b(context, "key_difference_time", 0L);
    }

    /* renamed from: a */
    public static C2644d m2173a(Context context, HttpURLConnection httpURLConnection, boolean z) {
        String str;
        if (!z) {
            return null;
        }
        C2644d c2644d = new C2644d();
        try {
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            List<String> list = headerFields.get("p");
            if (list != null && list.size() > 0) {
                String str2 = list.get(0);
                C2629a.m2076a(f2193a, "request protocol : " + str2);
                c2644d.f2160b = false;
            }
            List<String> list2 = headerFields.get(HttpConstant.SET_COOKIE);
            if (list2 != null && list2.size() > 0) {
                int i2 = 0;
                while (true) {
                    if (i2 >= list2.size()) {
                        break;
                    }
                    String str3 = list2.get(0);
                    if (!TextUtils.isEmpty(str3) && str3.contains("gw_auth")) {
                        c2644d.f2159a = m2176a(str3, "gw_auth");
                        break;
                    }
                    i2++;
                }
            }
            List<String> list3 = headerFields.get("Log-Level");
            if (list3 != null && !list3.isEmpty()) {
                for (int i3 = 0; i3 < list3.size(); i3++) {
                    String str4 = list3.get(0);
                    if (!TextUtils.isEmpty(str4)) {
                        C2655f.m2227a(context, str4);
                    }
                }
            }
            List<String> list4 = headerFields.get("p-reset");
            if (list4 != null && !list4.isEmpty()) {
                String str5 = list4.get(0);
                if (!TextUtils.isEmpty(str5)) {
                    m2180a(context, str5);
                }
            }
            List<String> list5 = headerFields.get("p-ikgx");
            if (list5 != null && !list5.isEmpty()) {
                String str6 = list5.get(0);
                if (!TextUtils.isEmpty(str6)) {
                    c2644d.f2161c = str6;
                    C2656g.f2239d = str6;
                }
            }
            List<String> list6 = headerFields.get("dm");
            if (list6 != null && !list6.isEmpty() && (str = list6.get(0)) != null && (str.equals("1") || str.equals(ExifInterface.GPS_MEASUREMENT_2D))) {
                String strM2249j = C2656g.m2249j(context);
                if ((!TextUtils.isEmpty(strM2249j) && !strM2249j.equals(str)) || (TextUtils.isEmpty(strM2249j) && str.equals("1"))) {
                    c2644d.f2163e = true;
                }
                C2656g.m2238a(context, str);
            }
            return c2644d;
        } catch (Throwable th) {
            th.printStackTrace();
            return c2644d;
        }
    }

    /* renamed from: b */
    public static String m2181b(Context context) {
        return C2652c.m2190b(context, "key_p_rset_v4.5.9", "0");
    }

    /* renamed from: a */
    public static C2644d m2174a(HttpURLConnection httpURLConnection) {
        C2644d c2644d = new C2644d();
        try {
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            List<String> list = headerFields.get("rdt_allow");
            if (list != null && list.size() > 0) {
                c2644d.f2162d = list.get(0);
                C2629a.m2076a(f2193a, "request method : " + c2644d.f2162d);
            }
            List<String> list2 = headerFields.get("p-ikgx");
            if (list2 != null && !list2.isEmpty()) {
                String str = list2.get(0);
                if (!TextUtils.isEmpty(str)) {
                    c2644d.f2161c = str;
                }
            }
            return c2644d;
        } catch (Throwable th) {
            th.printStackTrace();
            return c2644d;
        }
    }

    /* renamed from: c */
    private static void m2182c(Context context) {
        String strM2191a = C2653d.m2191a();
        C2647g.a aVar = new C2647g.a();
        aVar.m2164a("reqTimestamp");
        aVar.m2169b(strM2191a);
        JSONObject jSONObject = new C2642b(context).mo2133a(C2656g.m2239b(), "", 1, aVar.m2167a(), false).f2189b;
        if (jSONObject != null) {
            m2179a(context, jSONObject.optLong(NotificationCompat.CATEGORY_MESSAGE, -1L));
        }
    }

    /* renamed from: a */
    public static synchronized String m2175a(int i2) {
        return i2 == C2634b.f2099d ? "presdk" : "preauthIfaa";
    }

    /* renamed from: a */
    private static String m2176a(String str, String str2) {
        try {
            String[] strArrSplit = str.split(";");
            for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                if (strArrSplit[i2].contains(str2)) {
                    return strArrSplit[i2].split("=")[1];
                }
            }
            return "";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static JSONObject m2177a(Context context, C2648h c2648h, String str, Network network, boolean z, String str2) throws JSONException {
        JSONObject jSONObject;
        if (c2648h == null || (jSONObject = c2648h.f2189b) == null) {
            return C2659j.m2264b();
        }
        try {
            if (c2648h.f2188a != -1 && !TextUtils.isEmpty(str)) {
                int iOptInt = jSONObject.optInt("result");
                String strOptString = jSONObject.optString("data");
                if (!TextUtils.isEmpty(strOptString)) {
                    try {
                        String strM2255a = C2657h.m2255a(strOptString, str);
                        if (strM2255a.isEmpty()) {
                            jSONObject.put("result", 80107);
                            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, C2633d.m2092a(C2659j.f2261r));
                        } else {
                            JSONObject jSONObject2 = new JSONObject(strM2255a);
                            if (iOptInt == 0) {
                                jSONObject2.put("gwAuth", c2648h.f2190c);
                            }
                            if (iOptInt == -10020) {
                                jSONObject.put("taskId", str);
                            }
                            jSONObject.put("data", jSONObject2);
                        }
                    } catch (Throwable th) {
                        C2629a.m2077a(f2193a, "dct", th);
                        jSONObject.put("result", 80107);
                        jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, C2633d.m2092a(C2659j.f2261r));
                        jSONObject.put("data", (Object) null);
                    }
                }
                if (iOptInt == 30002 && z) {
                    JSONObject jSONObject3 = (JSONObject) jSONObject.opt("data");
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("urls");
                    if (jSONArrayOptJSONArray != null) {
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                            arrayList.add(jSONArrayOptJSONArray.getString(i2));
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return null;
                    }
                    return m2178a(context, arrayList, str, network, str2);
                }
                if (iOptInt == -10009 || iOptInt == -30001) {
                    long jOptLong = jSONObject.optLong("timeStamp", -1L);
                    if (jOptLong == -1) {
                        m2182c(context);
                    } else {
                        m2179a(context, jOptLong);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: a */
    private static JSONObject m2178a(Context context, List<String> list, String str, Network network, String str2) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            try {
                String str3 = list.get(i2);
                if (!TextUtils.isEmpty(str3)) {
                    C2656g.m2242c(context);
                    C2647g.a aVar = new C2647g.a();
                    aVar.m2169b(str2);
                    aVar.m2163a(network);
                    JSONObject jSONObjectM2177a = m2177a(context, new C2642b(context).mo2133a(str3, "", 0, aVar.m2167a(), false), str, network, false, str2);
                    if (jSONObjectM2177a != null && jSONObjectM2177a.optInt("result") == 0) {
                        return jSONObjectM2177a;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return C2659j.m2265b(80001, C2633d.m2092a(C2659j.f2245b) + "- redirect 30002 ");
    }

    /* renamed from: a */
    private static void m2179a(Context context, long j2) {
        if (j2 > 0) {
            C2652c.m2186a(context, "key_difference_time", j2 - System.currentTimeMillis());
        }
    }

    /* renamed from: a */
    private static void m2180a(Context context, String str) {
        C2652c.m2185a(context, "key_p_rset_v4.5.9", str);
    }
}
