package com.baidu.mshield.p169x0.p175g;

import android.content.Context;
import android.os.Debug;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.mshield.p169x0.p171d.C5081d;
import com.baidu.mshield.p169x0.p176h.C5093a;
import com.baidu.mshield.p169x0.p176h.C5094b;
import com.baidu.mshield.p169x0.p180l.C5100a;
import com.baidu.mshield.p181x6.EngineImpl;
import com.baidu.xclient.gdid.C5371a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.g.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5092a {

    /* renamed from: a */
    public static int f14422a = -1;

    /* renamed from: b */
    public static int f14423b = -1;

    /* renamed from: c */
    public static String f14424c = "";

    /* renamed from: d */
    public static long f14425d = -1;

    /* renamed from: e */
    public static long f14426e;

    /* renamed from: f */
    public static Map<Integer, Boolean> f14427f = new HashMap(100);

    /* renamed from: a */
    public static String m15656a(Context context, String str, int i11, String str2) {
        C5100a c5100a;
        ArrayList arrayList;
        synchronized (C5092a.class) {
            try {
                C5036a.m15291b("accountId: " + str + " eventId: " + i11);
                c5100a = new C5100a(context);
                arrayList = new ArrayList();
                try {
                    String strM15581a = C5081d.m15581a(context, c5100a, "plc104", "7");
                    if (!TextUtils.isEmpty(strM15581a)) {
                        JSONArray jSONArray = new JSONArray(strM15581a);
                        for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                            arrayList.add(jSONArray.getString(i12));
                        }
                    }
                } catch (Throwable th2) {
                    C5081d.m15594a(th2);
                }
                if (f14425d == -1) {
                    f14425d = c5100a.m15727f();
                }
                if (f14426e == 0) {
                    f14426e = c5100a.m15735i();
                }
            } catch (Throwable th3) {
                C5081d.m15594a(th3);
            }
            if (!arrayList.contains(String.valueOf(i11))) {
                return "";
            }
            if (f14427f.get(Integer.valueOf(i11)) == null && f14427f.size() <= 100) {
                f14427f.put(Integer.valueOf(i11), Boolean.TRUE);
            } else if (System.currentTimeMillis() - f14426e < f14425d * 1000) {
                return "";
            }
            new C5093a().m15670a(context, 2, 0, 0L);
            EngineImpl.getInstance(context).bdsd(4, false);
            c5100a.m15712b(System.currentTimeMillis());
            f14426e = System.currentTimeMillis();
            return "";
        }
    }

    /* renamed from: b */
    public static boolean m15659b(Context context, JSONObject jSONObject) {
        try {
            boolean zM15596a = C5081d.m15596a(context, "plc16", true);
            C5036a.m15291b("getSafetyFactor status key : KEY_POLICY_APP_DEBUG  status : " + zM15596a);
            if (!zM15596a) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = (String) C5371a.m16960a(18, C5081d.m15615h(context), (Object) null, (Object) null);
            C5036a.m15291b("jni debug result=" + str + ", time cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Debug.isDebuggerConnected()=");
            sb2.append(Debug.isDebuggerConnected());
            C5036a.m15291b(sb2.toString());
            if (!TextUtils.isEmpty(str)) {
                str.startsWith("1");
            }
            String strM15340a = TextUtils.isEmpty(str) ? " " : C5048e.m15340a(str);
            C5100a c5100a = new C5100a(context);
            String strM15710b = c5100a.m15710b("n_l_c_n_k_i_d");
            c5100a.m15707a("n_l_c_n_k_i_d", strM15340a);
            C5036a.m15291b("report debug : 2 compare: " + strM15710b + " : " + strM15340a + ":-" + str);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            jSONObject.put("2", str);
            if (strM15340a != null) {
                return !strM15340a.equalsIgnoreCase(strM15710b);
            }
            return false;
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m15660c(Context context, JSONObject jSONObject) {
        try {
            boolean zM15596a = C5081d.m15596a(context, "plc20", true);
            C5036a.m15291b("getSafetyFactor status key : KEY_POLICY_USB_DEBUG  status : " + zM15596a);
            if (zM15596a) {
                f14423b = C5081d.m15622o(context) ? 1 : 0;
                C5100a c5100a = new C5100a(context);
                String strM15710b = c5100a.m15710b("n_l_c_n_k_d_m");
                String strValueOf = String.valueOf(f14423b);
                c5100a.m15707a("n_l_c_n_k_d_m", strValueOf);
                C5036a.m15291b("report debug : 7 compare: " + strM15710b + " : " + strValueOf);
                jSONObject.put("7", strValueOf);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("getSafetyFactor isDebugMode finish Time:");
                sb2.append(f14423b);
                C5036a.m15291b(sb2.toString());
                if (!strValueOf.equalsIgnoreCase(strM15710b)) {
                    return true;
                }
            } else {
                f14423b = -1;
            }
            return false;
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return false;
        }
    }

    /* renamed from: d */
    public static void m15661d(Context context, JSONObject jSONObject) {
        try {
            if (C5081d.m15596a(context, "plc36", true)) {
                jSONObject.put("30", String.valueOf(C5094b.m15678e(context)));
            }
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    /* renamed from: e */
    public static void m15662e(Context context, JSONObject jSONObject) {
        try {
            int i11 = 1;
            if (!C5081d.m15596a(context, "plc03", true)) {
                f14422a = -1;
                return;
            }
            C5036a.m15291b("injectStatus is true");
            C5100a c5100a = new C5100a(context);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = (String) C5371a.m16960a(19, context.getPackageName(), C5081d.m15615h(context), Integer.valueOf(c5100a.m15731g()));
            C5036a.m15291b("jni inject result=" + str + " , time cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (!TextUtils.isEmpty(str)) {
                if (!str.startsWith("1")) {
                    i11 = str.startsWith("-1") ? -1 : 0;
                }
                f14422a = i11;
                C5036a.m15291b("injectRet is not empty, isjnject: " + f14422a);
            }
            jSONObject.put("1", TextUtils.isEmpty(str) ? "" : str);
            C5036a.m15291b("getSafetyFactor isInject finish Time: " + str);
        } catch (Throwable th2) {
            C5036a.m15291b("load jni lib fail: " + th2);
            C5081d.m15594a(th2);
        }
    }

    /* renamed from: f */
    public static void m15663f(Context context, JSONObject jSONObject) {
        String strM15675b;
        try {
            if (C5081d.m15596a(context, "plc84", true)) {
                try {
                    strM15675b = C5094b.m15675b(context);
                } catch (Throwable th2) {
                    C5081d.m15594a(th2);
                    strM15675b = "";
                }
                jSONObject.put("71", strM15675b);
            }
        } catch (Throwable th3) {
            C5081d.m15594a(th3);
        }
    }

    /* renamed from: g */
    public static void m15664g(Context context, JSONObject jSONObject) {
        try {
            if (C5081d.m15596a(context, "plc71", false)) {
                jSONObject.put("59", m15657a(C5094b.m15677d(context)));
            }
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    /* renamed from: h */
    public static boolean m15665h(Context context, JSONObject jSONObject) {
        try {
            boolean zM15596a = C5081d.m15596a(context, "plc18", true);
            C5036a.m15291b("getSafetyFactor status key : KEY_POLICY_PROXY  status : " + zM15596a);
            if (zM15596a) {
                f14424c = C5081d.m15579a();
                C5100a c5100a = new C5100a(context);
                String strM15710b = c5100a.m15710b("n_l_c_n_k_p_p");
                String strM15340a = TextUtils.isEmpty(f14424c) ? " " : C5048e.m15340a(f14424c);
                c5100a.m15707a("n_l_c_n_k_p_p", strM15340a);
                C5036a.m15291b("report debug : 10 compare: " + strM15710b + " : " + strM15340a);
                jSONObject.put("10", f14424c);
                if (strM15340a != null && !strM15340a.equalsIgnoreCase(strM15710b)) {
                    return true;
                }
            } else {
                f14424c = "";
            }
            C5036a.m15291b("getSafetyFactor proxyIp finish Time:" + f14424c);
            return false;
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return false;
        }
    }

    /* renamed from: i */
    public static boolean m15666i(Context context, JSONObject jSONObject) {
        String[] strArr;
        try {
            boolean zM15596a = C5081d.m15596a(context, "plc15", true);
            C5036a.m15291b("getSafetyFactor status key : KEY_POLICY_SAFE_SCAN_COMMON status : " + zM15596a);
            if (zM15596a) {
                JSONObject jSONObjectM15614g = C5081d.m15614g(context);
                C5100a c5100a = new C5100a(context);
                String strM15710b = c5100a.m15710b("n_l_c_n_k_i_r");
                StringBuilder sb2 = new StringBuilder();
                int i11 = 0;
                while (true) {
                    strArr = C5081d.f14394b;
                    if (i11 >= strArr.length) {
                        break;
                    }
                    sb2.append(jSONObjectM15614g.opt(Integer.toString(i11)));
                    i11++;
                }
                sb2.append(jSONObjectM15614g.opt(Integer.toString(strArr.length)));
                sb2.toString().contains("1");
                String strM15340a = C5048e.m15340a(sb2.toString());
                c5100a.m15707a("n_l_c_n_k_i_r", strM15340a);
                C5036a.m15291b("report debug : 12 compare: " + strM15710b + " : " + strM15340a);
                jSONObject.put("12", jSONObjectM15614g);
                if (strM15340a != null) {
                    if (!strM15340a.equalsIgnoreCase(strM15710b)) {
                        return true;
                    }
                }
            }
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
        return false;
    }

    /* renamed from: j */
    public static void m15667j(Context context, JSONObject jSONObject) {
        try {
            boolean zM15596a = C5081d.m15596a(context, "plc83", true);
            C5036a.m15291b("new roo=" + zM15596a);
            if (zM15596a) {
                jSONObject.put("69", "");
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = (String) C5371a.m16960a(20, (Object) null, (Object) null, (Object) null);
                C5036a.m15291b("jni root result=" + str + " , time cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                jSONObject.put("69", str);
            }
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    /* renamed from: a */
    public static void m15658a(Context context, JSONObject jSONObject) {
        m15662e(context, jSONObject);
        m15659b(context, jSONObject);
        m15660c(context, jSONObject);
        m15666i(context, jSONObject);
        m15661d(context, jSONObject);
        m15663f(context, jSONObject);
        m15664g(context, jSONObject);
        m15665h(context, jSONObject);
        m15667j(context, jSONObject);
    }

    /* renamed from: a */
    public static String m15657a(List<String> list) {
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
                stringBuffer.append(";");
            }
            return stringBuffer.substring(0, stringBuffer.length() - 1);
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return "";
        }
    }
}
