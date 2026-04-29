package com.baidu.mshield.p136x0.p142g;

import android.content.Context;
import android.os.Debug;
import android.text.TextUtils;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.mshield.p136x0.p138d.C4555d;
import com.baidu.mshield.p136x0.p143h.C4567a;
import com.baidu.mshield.p136x0.p143h.C4568b;
import com.baidu.mshield.p136x0.p147l.C4574a;
import com.baidu.mshield.p148x6.EngineImpl;
import com.baidu.xclient.gdid.C4845a;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.g.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4566a {

    /* renamed from: a */
    public static int f12695a = -1;

    /* renamed from: b */
    public static int f12696b = -1;

    /* renamed from: c */
    public static String f12697c = "";

    /* renamed from: d */
    public static long f12698d = -1;

    /* renamed from: e */
    public static long f12699e;

    /* renamed from: f */
    public static Map<Integer, Boolean> f12700f = new HashMap(100);

    /* renamed from: a */
    public static String m12375a(Context context, String str, int i9, String str2) {
        C4574a c4574a;
        ArrayList arrayList;
        synchronized (C4566a.class) {
            try {
                C4510a.m12010b("accountId: " + str + " eventId: " + i9);
                c4574a = new C4574a(context);
                arrayList = new ArrayList();
                try {
                    String strM12300a = C4555d.m12300a(context, c4574a, "plc104", "7");
                    if (!TextUtils.isEmpty(strM12300a)) {
                        JSONArray jSONArray = new JSONArray(strM12300a);
                        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                            arrayList.add(jSONArray.getString(i10));
                        }
                    }
                } catch (Throwable th) {
                    C4555d.m12313a(th);
                }
                if (f12698d == -1) {
                    f12698d = c4574a.m12446f();
                }
                if (f12699e == 0) {
                    f12699e = c4574a.m12454i();
                }
            } catch (Throwable th2) {
                C4555d.m12313a(th2);
            }
            if (!arrayList.contains(String.valueOf(i9))) {
                return "";
            }
            if (f12700f.get(Integer.valueOf(i9)) == null && f12700f.size() <= 100) {
                f12700f.put(Integer.valueOf(i9), Boolean.TRUE);
            } else if (System.currentTimeMillis() - f12699e < f12698d * 1000) {
                return "";
            }
            new C4567a().m12389a(context, 2, 0, 0L);
            EngineImpl.getInstance(context).bdsd(4, false);
            c4574a.m12431b(System.currentTimeMillis());
            f12699e = System.currentTimeMillis();
            return "";
        }
    }

    /* renamed from: b */
    public static boolean m12378b(Context context, JSONObject jSONObject) {
        try {
            boolean zM12315a = C4555d.m12315a(context, "plc16", true);
            C4510a.m12010b("getSafetyFactor status key : KEY_POLICY_APP_DEBUG  status : " + zM12315a);
            if (!zM12315a) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = (String) C4845a.m13679a(18, C4555d.m12334h(context), (Object) null, (Object) null);
            C4510a.m12010b("jni debug result=" + str + ", time cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            StringBuilder sb = new StringBuilder();
            sb.append("Debug.isDebuggerConnected()=");
            sb.append(Debug.isDebuggerConnected());
            C4510a.m12010b(sb.toString());
            if (!TextUtils.isEmpty(str)) {
                str.startsWith("1");
            }
            String strM12059a = TextUtils.isEmpty(str) ? " " : C4522e.m12059a(str);
            C4574a c4574a = new C4574a(context);
            String strM12429b = c4574a.m12429b("n_l_c_n_k_i_d");
            c4574a.m12426a("n_l_c_n_k_i_d", strM12059a);
            C4510a.m12010b("report debug : 2 compare: " + strM12429b + " : " + strM12059a + ":-" + str);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            jSONObject.put("2", str);
            if (strM12059a != null) {
                return !strM12059a.equalsIgnoreCase(strM12429b);
            }
            return false;
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m12379c(Context context, JSONObject jSONObject) {
        try {
            boolean zM12315a = C4555d.m12315a(context, "plc20", true);
            C4510a.m12010b("getSafetyFactor status key : KEY_POLICY_USB_DEBUG  status : " + zM12315a);
            if (zM12315a) {
                f12696b = C4555d.m12341o(context) ? 1 : 0;
                C4574a c4574a = new C4574a(context);
                String strM12429b = c4574a.m12429b("n_l_c_n_k_d_m");
                String strValueOf = String.valueOf(f12696b);
                c4574a.m12426a("n_l_c_n_k_d_m", strValueOf);
                C4510a.m12010b("report debug : 7 compare: " + strM12429b + " : " + strValueOf);
                jSONObject.put("7", strValueOf);
                StringBuilder sb = new StringBuilder();
                sb.append("getSafetyFactor isDebugMode finish Time:");
                sb.append(f12696b);
                C4510a.m12010b(sb.toString());
                if (!strValueOf.equalsIgnoreCase(strM12429b)) {
                    return true;
                }
            } else {
                f12696b = -1;
            }
            return false;
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return false;
        }
    }

    /* renamed from: d */
    public static void m12380d(Context context, JSONObject jSONObject) {
        try {
            if (C4555d.m12315a(context, "plc36", true)) {
                jSONObject.put("30", String.valueOf(C4568b.m12397e(context)));
            }
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    /* renamed from: e */
    public static void m12381e(Context context, JSONObject jSONObject) {
        try {
            int i9 = 1;
            if (!C4555d.m12315a(context, "plc03", true)) {
                f12695a = -1;
                return;
            }
            C4510a.m12010b("injectStatus is true");
            C4574a c4574a = new C4574a(context);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = (String) C4845a.m13679a(19, context.getPackageName(), C4555d.m12334h(context), Integer.valueOf(c4574a.m12450g()));
            C4510a.m12010b("jni inject result=" + str + " , time cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (!TextUtils.isEmpty(str)) {
                if (!str.startsWith("1")) {
                    i9 = str.startsWith("-1") ? -1 : 0;
                }
                f12695a = i9;
                C4510a.m12010b("injectRet is not empty, isjnject: " + f12695a);
            }
            jSONObject.put("1", TextUtils.isEmpty(str) ? "" : str);
            C4510a.m12010b("getSafetyFactor isInject finish Time: " + str);
        } catch (Throwable th) {
            C4510a.m12010b("load jni lib fail: " + th);
            C4555d.m12313a(th);
        }
    }

    /* renamed from: f */
    public static void m12382f(Context context, JSONObject jSONObject) {
        String strM12394b;
        try {
            if (C4555d.m12315a(context, "plc84", true)) {
                try {
                    strM12394b = C4568b.m12394b(context);
                } catch (Throwable th) {
                    C4555d.m12313a(th);
                    strM12394b = "";
                }
                jSONObject.put("71", strM12394b);
            }
        } catch (Throwable th2) {
            C4555d.m12313a(th2);
        }
    }

    /* renamed from: g */
    public static void m12383g(Context context, JSONObject jSONObject) {
        try {
            if (C4555d.m12315a(context, "plc71", false)) {
                jSONObject.put("59", m12376a(C4568b.m12396d(context)));
            }
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    /* renamed from: h */
    public static boolean m12384h(Context context, JSONObject jSONObject) {
        try {
            boolean zM12315a = C4555d.m12315a(context, "plc18", true);
            C4510a.m12010b("getSafetyFactor status key : KEY_POLICY_PROXY  status : " + zM12315a);
            if (zM12315a) {
                f12697c = C4555d.m12298a();
                C4574a c4574a = new C4574a(context);
                String strM12429b = c4574a.m12429b("n_l_c_n_k_p_p");
                String strM12059a = TextUtils.isEmpty(f12697c) ? " " : C4522e.m12059a(f12697c);
                c4574a.m12426a("n_l_c_n_k_p_p", strM12059a);
                C4510a.m12010b("report debug : 10 compare: " + strM12429b + " : " + strM12059a);
                jSONObject.put("10", f12697c);
                if (strM12059a != null && !strM12059a.equalsIgnoreCase(strM12429b)) {
                    return true;
                }
            } else {
                f12697c = "";
            }
            C4510a.m12010b("getSafetyFactor proxyIp finish Time:" + f12697c);
            return false;
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return false;
        }
    }

    /* renamed from: i */
    public static boolean m12385i(Context context, JSONObject jSONObject) {
        String[] strArr;
        try {
            boolean zM12315a = C4555d.m12315a(context, "plc15", true);
            C4510a.m12010b("getSafetyFactor status key : KEY_POLICY_SAFE_SCAN_COMMON status : " + zM12315a);
            if (zM12315a) {
                JSONObject jSONObjectM12333g = C4555d.m12333g(context);
                C4574a c4574a = new C4574a(context);
                String strM12429b = c4574a.m12429b("n_l_c_n_k_i_r");
                StringBuilder sb = new StringBuilder();
                int i9 = 0;
                while (true) {
                    strArr = C4555d.f12667b;
                    if (i9 >= strArr.length) {
                        break;
                    }
                    sb.append(jSONObjectM12333g.opt(Integer.toString(i9)));
                    i9++;
                }
                sb.append(jSONObjectM12333g.opt(Integer.toString(strArr.length)));
                sb.toString().contains("1");
                String strM12059a = C4522e.m12059a(sb.toString());
                c4574a.m12426a("n_l_c_n_k_i_r", strM12059a);
                C4510a.m12010b("report debug : " + AiChannelData.channel_text_to_image + " compare: " + strM12429b + " : " + strM12059a);
                jSONObject.put(AiChannelData.channel_text_to_image, jSONObjectM12333g);
                if (strM12059a != null) {
                    if (!strM12059a.equalsIgnoreCase(strM12429b)) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
        return false;
    }

    /* renamed from: j */
    public static void m12386j(Context context, JSONObject jSONObject) {
        try {
            boolean zM12315a = C4555d.m12315a(context, "plc83", true);
            C4510a.m12010b("new roo=" + zM12315a);
            if (zM12315a) {
                jSONObject.put("69", "");
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = (String) C4845a.m13679a(20, (Object) null, (Object) null, (Object) null);
                C4510a.m12010b("jni root result=" + str + " , time cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                jSONObject.put("69", str);
            }
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    /* renamed from: a */
    public static void m12377a(Context context, JSONObject jSONObject) {
        m12381e(context, jSONObject);
        m12378b(context, jSONObject);
        m12379c(context, jSONObject);
        m12385i(context, jSONObject);
        m12380d(context, jSONObject);
        m12382f(context, jSONObject);
        m12383g(context, jSONObject);
        m12384h(context, jSONObject);
        m12386j(context, jSONObject);
    }

    /* renamed from: a */
    public static String m12376a(List<String> list) {
        if (list == null) {
            return "";
        }
        try {
            if (list.size() <= 0) {
                return "";
            }
            StringBuffer stringBuffer = new StringBuffer();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                stringBuffer.append(it.next());
                stringBuffer.append(C6273f.f19308b);
            }
            return stringBuffer.substring(0, stringBuffer.length() - 1);
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return "";
        }
    }
}
