package cn.com.chinatelecom.account.api.p071d;

import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import anet.channel.util.HttpConstant;
import cn.com.chinatelecom.account.api.C3225a;
import cn.com.chinatelecom.account.api.C3230b;
import cn.com.chinatelecom.account.api.p068a.C3229d;
import cn.com.chinatelecom.account.api.p070c.C3238b;
import cn.com.chinatelecom.account.api.p070c.C3240d;
import cn.com.chinatelecom.account.api.p070c.C3243g;
import cn.com.chinatelecom.account.api.p070c.C3244h;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.com.chinatelecom.account.api.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class C3246a {

    /* renamed from: a */
    private static final String f4136a = "a";

    /* renamed from: b */
    private static HashMap<String, String> f4137b = new HashMap<>();

    /* renamed from: a */
    public static long m5768a(Context context) {
        return C3248c.m5784b(context, "key_difference_time", 0L);
    }

    /* renamed from: a */
    public static C3240d m5769a(Context context, HttpURLConnection httpURLConnection, boolean z11) {
        String str;
        if (!z11) {
            return null;
        }
        C3240d c3240d = new C3240d();
        try {
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            List<String> list = headerFields.get("p");
            if (list != null && list.size() > 0) {
                String str2 = list.get(0);
                C3225a.m5672a(f4136a, "request protocol : " + str2);
                c3240d.f4103b = false;
            }
            List<String> list2 = headerFields.get(HttpConstant.SET_COOKIE);
            if (list2 != null && list2.size() > 0) {
                int i11 = 0;
                while (true) {
                    if (i11 >= list2.size()) {
                        break;
                    }
                    String str3 = list2.get(0);
                    if (!TextUtils.isEmpty(str3) && str3.contains("gw_auth")) {
                        c3240d.f4102a = m5772a(str3, "gw_auth");
                        break;
                    }
                    i11++;
                }
            }
            List<String> list3 = headerFields.get("Log-Level");
            if (list3 != null && !list3.isEmpty()) {
                for (int i12 = 0; i12 < list3.size(); i12++) {
                    String str4 = list3.get(0);
                    if (!TextUtils.isEmpty(str4)) {
                        C3251f.m5823a(context, str4);
                    }
                }
            }
            List<String> list4 = headerFields.get("p-reset");
            if (list4 != null && !list4.isEmpty()) {
                String str5 = list4.get(0);
                if (!TextUtils.isEmpty(str5)) {
                    m5776a(context, str5);
                }
            }
            List<String> list5 = headerFields.get("p-ikgx");
            if (list5 != null && !list5.isEmpty()) {
                String str6 = list5.get(0);
                if (!TextUtils.isEmpty(str6)) {
                    c3240d.f4104c = str6;
                    C3252g.f4182d = str6;
                }
            }
            List<String> list6 = headerFields.get("dm");
            if (list6 != null && !list6.isEmpty() && (str = list6.get(0)) != null && (str.equals("1") || str.equals("2"))) {
                String strM5845j = C3252g.m5845j(context);
                if ((!TextUtils.isEmpty(strM5845j) && !strM5845j.equals(str)) || (TextUtils.isEmpty(strM5845j) && str.equals("1"))) {
                    c3240d.f4106e = true;
                }
                C3252g.m5834a(context, str);
            }
            return c3240d;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return c3240d;
        }
    }

    /* renamed from: b */
    public static String m5777b(Context context) {
        return C3248c.m5786b(context, "key_p_rset_v4.5.9", "0");
    }

    /* renamed from: a */
    public static C3240d m5770a(HttpURLConnection httpURLConnection) {
        C3240d c3240d = new C3240d();
        try {
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            List<String> list = headerFields.get("rdt_allow");
            if (list != null && list.size() > 0) {
                c3240d.f4105d = list.get(0);
                C3225a.m5672a(f4136a, "request method : " + c3240d.f4105d);
            }
            List<String> list2 = headerFields.get("p-ikgx");
            if (list2 != null && !list2.isEmpty()) {
                String str = list2.get(0);
                if (!TextUtils.isEmpty(str)) {
                    c3240d.f4104c = str;
                }
            }
            return c3240d;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return c3240d;
        }
    }

    /* renamed from: c */
    private static void m5778c(Context context) {
        String strM5787a = C3249d.m5787a();
        C3243g.a aVar = new C3243g.a();
        aVar.m5760a("reqTimestamp");
        aVar.m5765b(strM5787a);
        JSONObject jSONObject = new C3238b(context).mo5729a(C3252g.m5835b(), "", 1, aVar.m5763a(), false).f4132b;
        if (jSONObject != null) {
            m5775a(context, jSONObject.optLong("msg", -1L));
        }
    }

    /* renamed from: a */
    public static synchronized String m5771a(int i11) {
        return i11 == C3230b.f4042d ? "presdk" : "preauthIfaa";
    }

    /* renamed from: a */
    private static String m5772a(String str, String str2) {
        try {
            String[] strArrSplit = str.split(";");
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                if (strArrSplit[i11].contains(str2)) {
                    return strArrSplit[i11].split("=")[1];
                }
            }
            return "";
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static JSONObject m5773a(Context context, C3244h c3244h, String str, Network network, boolean z11, String str2) {
        JSONObject jSONObject;
        if (c3244h == null || (jSONObject = c3244h.f4132b) == null) {
            return C3255j.m5860b();
        }
        try {
            if (c3244h.f4131a != -1 && !TextUtils.isEmpty(str)) {
                int iOptInt = jSONObject.optInt("result");
                String strOptString = jSONObject.optString("data");
                if (!TextUtils.isEmpty(strOptString)) {
                    try {
                        String strM5851a = C3253h.m5851a(strOptString, str);
                        if (strM5851a.isEmpty()) {
                            jSONObject.put("result", 80107);
                            jSONObject.put("msg", C3229d.m5688a(C3255j.f4204r));
                        } else {
                            JSONObject jSONObject2 = new JSONObject(strM5851a);
                            if (iOptInt == 0) {
                                jSONObject2.put("gwAuth", c3244h.f4133c);
                            }
                            if (iOptInt == -10020) {
                                jSONObject.put("taskId", str);
                            }
                            jSONObject.put("data", jSONObject2);
                        }
                    } catch (Throwable th2) {
                        C3225a.m5673a(f4136a, "dct", th2);
                        jSONObject.put("result", 80107);
                        jSONObject.put("msg", C3229d.m5688a(C3255j.f4204r));
                        jSONObject.put("data", (Object) null);
                    }
                }
                if (iOptInt == 30002 && z11) {
                    JSONObject jSONObject3 = (JSONObject) jSONObject.opt("data");
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("urls");
                    if (jSONArrayOptJSONArray != null) {
                        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                            arrayList.add(jSONArrayOptJSONArray.getString(i11));
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return null;
                    }
                    return m5774a(context, arrayList, str, network, str2);
                }
                if (iOptInt == -10009 || iOptInt == -30001) {
                    long jOptLong = jSONObject.optLong("timeStamp", -1L);
                    if (jOptLong == -1) {
                        m5778c(context);
                    } else {
                        m5775a(context, jOptLong);
                    }
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: a */
    private static JSONObject m5774a(Context context, List<String> list, String str, Network network, String str2) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            try {
                String str3 = list.get(i11);
                if (!TextUtils.isEmpty(str3)) {
                    C3252g.m5838c(context);
                    C3243g.a aVar = new C3243g.a();
                    aVar.m5765b(str2);
                    aVar.m5759a(network);
                    JSONObject jSONObjectM5773a = m5773a(context, new C3238b(context).mo5729a(str3, "", 0, aVar.m5763a(), false), str, network, false, str2);
                    if (jSONObjectM5773a != null && jSONObjectM5773a.optInt("result") == 0) {
                        return jSONObjectM5773a;
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return C3255j.m5861b(80001, C3229d.m5688a(C3255j.f4188b) + "- redirect 30002 ");
    }

    /* renamed from: a */
    private static void m5775a(Context context, long j11) {
        if (j11 > 0) {
            C3248c.m5782a(context, "key_difference_time", j11 - System.currentTimeMillis());
        }
    }

    /* renamed from: a */
    private static void m5776a(Context context, String str) {
        C3248c.m5781a(context, "key_p_rset_v4.5.9", str);
    }
}
