package cn.com.chinatelecom.account.api.p038d;

import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import anet.channel.util.HttpConstant;
import cn.com.chinatelecom.account.api.C2712a;
import cn.com.chinatelecom.account.api.C2717b;
import cn.com.chinatelecom.account.api.p035a.C2716d;
import cn.com.chinatelecom.account.api.p037c.C2725b;
import cn.com.chinatelecom.account.api.p037c.C2727d;
import cn.com.chinatelecom.account.api.p037c.C2730g;
import cn.com.chinatelecom.account.api.p037c.C2731h;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p234i2.AbstractC6021e;
import p284n2.C6273f;
import p284n2.C6276i;

/* renamed from: cn.com.chinatelecom.account.api.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C2733a {

    /* renamed from: a */
    private static final String f2435a = "a";

    /* renamed from: b */
    private static HashMap<String, String> f2436b = new HashMap<>();

    /* renamed from: a */
    public static long m2477a(Context context) {
        return C2735c.m2493b(context, "key_difference_time", 0L);
    }

    /* renamed from: a */
    public static C2727d m2478a(Context context, HttpURLConnection httpURLConnection, boolean z9) {
        String str;
        if (!z9) {
            return null;
        }
        C2727d c2727d = new C2727d();
        try {
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            List<String> list = headerFields.get("p");
            if (list != null && list.size() > 0) {
                String str2 = list.get(0);
                C2712a.m2381a(f2435a, "request protocol : " + str2);
                c2727d.f2402b = false;
            }
            List<String> list2 = headerFields.get(HttpConstant.SET_COOKIE);
            if (list2 != null && list2.size() > 0) {
                int i9 = 0;
                while (true) {
                    if (i9 >= list2.size()) {
                        break;
                    }
                    String str3 = list2.get(0);
                    if (!TextUtils.isEmpty(str3) && str3.contains("gw_auth")) {
                        c2727d.f2401a = m2481a(str3, "gw_auth");
                        break;
                    }
                    i9++;
                }
            }
            List<String> list3 = headerFields.get("Log-Level");
            if (list3 != null && !list3.isEmpty()) {
                for (int i10 = 0; i10 < list3.size(); i10++) {
                    String str4 = list3.get(0);
                    if (!TextUtils.isEmpty(str4)) {
                        C2738f.m2532a(context, str4);
                    }
                }
            }
            List<String> list4 = headerFields.get("p-reset");
            if (list4 != null && !list4.isEmpty()) {
                String str5 = list4.get(0);
                if (!TextUtils.isEmpty(str5)) {
                    m2485a(context, str5);
                }
            }
            List<String> list5 = headerFields.get("p-ikgx");
            if (list5 != null && !list5.isEmpty()) {
                String str6 = list5.get(0);
                if (!TextUtils.isEmpty(str6)) {
                    c2727d.f2403c = str6;
                    C2739g.f2481d = str6;
                }
            }
            List<String> list6 = headerFields.get("dm");
            if (list6 != null && !list6.isEmpty() && (str = list6.get(0)) != null && (str.equals("1") || str.equals("2"))) {
                String strM2554j = C2739g.m2554j(context);
                if ((!TextUtils.isEmpty(strM2554j) && !strM2554j.equals(str)) || (TextUtils.isEmpty(strM2554j) && str.equals("1"))) {
                    c2727d.f2405e = true;
                }
                C2739g.m2543a(context, str);
            }
            return c2727d;
        } catch (Throwable th) {
            th.printStackTrace();
            return c2727d;
        }
    }

    /* renamed from: b */
    public static String m2486b(Context context) {
        return C2735c.m2495b(context, "key_p_rset_v4.5.9", "0");
    }

    /* renamed from: a */
    public static C2727d m2479a(HttpURLConnection httpURLConnection) {
        C2727d c2727d = new C2727d();
        try {
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            List<String> list = headerFields.get("rdt_allow");
            if (list != null && list.size() > 0) {
                c2727d.f2404d = list.get(0);
                C2712a.m2381a(f2435a, "request method : " + c2727d.f2404d);
            }
            List<String> list2 = headerFields.get("p-ikgx");
            if (list2 != null && !list2.isEmpty()) {
                String str = list2.get(0);
                if (!TextUtils.isEmpty(str)) {
                    c2727d.f2403c = str;
                }
            }
            return c2727d;
        } catch (Throwable th) {
            th.printStackTrace();
            return c2727d;
        }
    }

    /* renamed from: c */
    private static void m2487c(Context context) {
        String strM2496a = C2736d.m2496a();
        C2730g.a aVar = new C2730g.a();
        aVar.m2469a("reqTimestamp");
        aVar.m2474b(strM2496a);
        JSONObject jSONObject = new C2725b(context).mo2438a(C2739g.m2544b(), "", 1, aVar.m2472a(), false).f2431b;
        if (jSONObject != null) {
            m2484a(context, jSONObject.optLong("msg", -1L));
        }
    }

    /* renamed from: a */
    public static synchronized String m2480a(int i9) {
        return i9 == C2717b.f2341d ? "presdk" : "preauthIfaa";
    }

    /* renamed from: a */
    private static String m2481a(String str, String str2) {
        try {
            String[] strArrSplit = str.split(C6273f.f19308b);
            for (int i9 = 0; i9 < strArrSplit.length; i9++) {
                if (strArrSplit[i9].contains(str2)) {
                    return strArrSplit[i9].split("=")[1];
                }
            }
            return "";
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static JSONObject m2482a(Context context, C2731h c2731h, String str, Network network, boolean z9, String str2) throws JSONException {
        JSONObject jSONObject;
        if (c2731h == null || (jSONObject = c2731h.f2431b) == null) {
            return C2742j.m2569b();
        }
        try {
            if (c2731h.f2430a != -1 && !TextUtils.isEmpty(str)) {
                int iOptInt = jSONObject.optInt(C6276i.f19320c);
                String strOptString = jSONObject.optString(AbstractC6021e.f18737m);
                if (!TextUtils.isEmpty(strOptString)) {
                    try {
                        String strM2560a = C2740h.m2560a(strOptString, str);
                        if (strM2560a.isEmpty()) {
                            jSONObject.put(C6276i.f19320c, 80107);
                            jSONObject.put("msg", C2716d.m2397a(C2742j.f2503r));
                        } else {
                            JSONObject jSONObject2 = new JSONObject(strM2560a);
                            if (iOptInt == 0) {
                                jSONObject2.put("gwAuth", c2731h.f2432c);
                            }
                            if (iOptInt == -10020) {
                                jSONObject.put("taskId", str);
                            }
                            jSONObject.put(AbstractC6021e.f18737m, jSONObject2);
                        }
                    } catch (Throwable th) {
                        C2712a.m2382a(f2435a, "dct", th);
                        jSONObject.put(C6276i.f19320c, 80107);
                        jSONObject.put("msg", C2716d.m2397a(C2742j.f2503r));
                        jSONObject.put(AbstractC6021e.f18737m, (Object) null);
                    }
                }
                if (iOptInt == 30002 && z9) {
                    JSONObject jSONObject3 = (JSONObject) jSONObject.opt(AbstractC6021e.f18737m);
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("urls");
                    if (jSONArrayOptJSONArray != null) {
                        for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
                            arrayList.add(jSONArrayOptJSONArray.getString(i9));
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return null;
                    }
                    return m2483a(context, arrayList, str, network, str2);
                }
                if (iOptInt == -10009 || iOptInt == -30001) {
                    long jOptLong = jSONObject.optLong("timeStamp", -1L);
                    if (jOptLong == -1) {
                        m2487c(context);
                    } else {
                        m2484a(context, jOptLong);
                    }
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: a */
    private static JSONObject m2483a(Context context, List<String> list, String str, Network network, String str2) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            try {
                String str3 = list.get(i9);
                if (!TextUtils.isEmpty(str3)) {
                    C2739g.m2547c(context);
                    C2730g.a aVar = new C2730g.a();
                    aVar.m2474b(str2);
                    aVar.m2468a(network);
                    JSONObject jSONObjectM2482a = m2482a(context, new C2725b(context).mo2438a(str3, "", 0, aVar.m2472a(), false), str, network, false, str2);
                    if (jSONObjectM2482a != null && jSONObjectM2482a.optInt(C6276i.f19320c) == 0) {
                        return jSONObjectM2482a;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return C2742j.m2570b(80001, C2716d.m2397a(C2742j.f2487b) + "- redirect 30002 ");
    }

    /* renamed from: a */
    private static void m2484a(Context context, long j9) {
        if (j9 > 0) {
            C2735c.m2491a(context, "key_difference_time", j9 - System.currentTimeMillis());
        }
    }

    /* renamed from: a */
    private static void m2485a(Context context, String str) {
        C2735c.m2490a(context, "key_p_rset_v4.5.9", str);
    }
}
