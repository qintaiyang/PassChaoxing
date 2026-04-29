package com.baidu.mshield.p181x6.p186f;

import android.content.Context;
import android.nfc.NfcManager;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.C5024MH;
import com.baidu.mshield.p155b.p156a.AbstractC5030c;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p160e.C5043c;
import com.baidu.mshield.p155b.p161f.C5044a;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.mshield.p181x6.EngineImpl;
import com.baidu.mshield.p181x6.p182b.C5105a;
import com.baidu.mshield.p181x6.p182b.C5106b;
import com.baidu.mshield.p181x6.p182b.C5107c;
import com.baidu.mshield.p181x6.p183c.C5108a;
import com.baidu.mshield.p181x6.p185e.C5119h;
import com.baidu.mshield.utility.C5066c;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.net.UnknownHostException;
import java.util.Calendar;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5125f {
    /* renamed from: a */
    public static String m15953a() {
        String str = EngineImpl.sAppkey;
        return str != null ? str : "";
    }

    /* renamed from: b */
    public static String m15963b() {
        String str = EngineImpl.sSecKey;
        return str != null ? str : "";
    }

    /* renamed from: c */
    public static String m15968c() {
        try {
            Calendar calendar = Calendar.getInstance();
            return calendar.get(1) + "" + calendar.get(2) + "" + calendar.get(5);
        } catch (Throwable th2) {
            m15966b(th2);
            return "";
        }
    }

    /* renamed from: d */
    public static String m15971d(Context context) {
        try {
            return m15962a(context, false) ? new C5106b(context).m15808g() : C5131l.f14529e;
        } catch (Throwable th2) {
            m15966b(th2);
            return "";
        }
    }

    /* renamed from: e */
    public static String m15973e(Context context) {
        try {
            return C5024MH.getVersion(context);
        } catch (Throwable th2) {
            m15966b(th2);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0085 A[Catch: all -> 0x008c, TRY_ENTER, TryCatch #2 {all -> 0x008c, blocks: (B:11:0x0030, B:13:0x0039, B:15:0x0050, B:17:0x006c, B:20:0x0085, B:30:0x00b6, B:32:0x00cb, B:35:0x00de, B:37:0x00e8, B:23:0x008e, B:25:0x0099, B:26:0x00a4, B:28:0x00a7, B:29:0x00b0, B:10:0x002c), top: B:45:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008e A[Catch: all -> 0x008c, TryCatch #2 {all -> 0x008c, blocks: (B:11:0x0030, B:13:0x0039, B:15:0x0050, B:17:0x006c, B:20:0x0085, B:30:0x00b6, B:32:0x00cb, B:35:0x00de, B:37:0x00e8, B:23:0x008e, B:25:0x0099, B:26:0x00a4, B:28:0x00a7, B:29:0x00b0, B:10:0x002c), top: B:45:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00db  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject m15958a(Context context, JSONObject jSONObject, String str, String str2, boolean z11) {
        String str3;
        String string;
        String str4;
        JSONObject jSONObject2 = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            str3 = C5043c.m15323a(context, context.getPackageName(), 0).versionName;
            try {
                string = context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
            } catch (Throwable th2) {
                th = th2;
                try {
                    m15966b(th);
                    string = "";
                    jSONObject2.put("1", string);
                    jSONObject2.put("2", EngineImpl.getInstance(context).getPropertyByType("p"));
                    jSONObject2.put("3", str3);
                    jSONObject2.put("4", C5066c.m15536b(context));
                    jSONObject2.put("5", str);
                    jSONObject2.put("6", jCurrentTimeMillis);
                    jSONObject2.put("7", "");
                    jSONObject2.put("8", m15953a());
                    str4 = EngineImpl.sLoadVersion;
                    if (TextUtils.isEmpty(str4)) {
                    }
                    jSONObject2.put("11", "");
                    jSONObject2.put("12", "");
                    jSONObject2.put("13", 1);
                    jSONObject2.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
                    if (jSONObject != null) {
                    }
                } catch (Throwable th3) {
                    m15966b(th3);
                }
                return jSONObject2;
            }
        } catch (Throwable th4) {
            th = th4;
            str3 = "";
        }
        jSONObject2.put("1", string);
        jSONObject2.put("2", EngineImpl.getInstance(context).getPropertyByType("p"));
        jSONObject2.put("3", str3);
        jSONObject2.put("4", C5066c.m15536b(context));
        jSONObject2.put("5", str);
        jSONObject2.put("6", jCurrentTimeMillis);
        jSONObject2.put("7", "");
        jSONObject2.put("8", m15953a());
        str4 = EngineImpl.sLoadVersion;
        if (TextUtils.isEmpty(str4)) {
            String[] strArrSplit = str4.split("/");
            if (strArrSplit.length == 2) {
                jSONObject2.put("9", strArrSplit[0]);
                jSONObject2.put("10", strArrSplit[1]);
            } else if (strArrSplit.length == 1) {
                jSONObject2.put("9", str2);
                jSONObject2.put("10", strArrSplit[0]);
            } else {
                jSONObject2.put("9", str2);
                jSONObject2.put("10", "0");
            }
        } else {
            jSONObject2.put("9", str2);
            jSONObject2.put("10", "0");
        }
        jSONObject2.put("11", "");
        jSONObject2.put("12", "");
        jSONObject2.put("13", 1);
        jSONObject2.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
        if (jSONObject != null) {
            jSONObject.put("989", m15973e(context));
            jSONObject2.put("module_section", new JSONArray().put(jSONObject));
        }
        return jSONObject2;
    }

    /* renamed from: b */
    public static void m15966b(Throwable th2) {
        C5036a.m15290a(th2);
    }

    /* renamed from: f */
    public static String m15974f(Context context) {
        try {
            return new String(C5127h.m15980a(Base64.decode(C5126g.f14521b, 0), C5044a.m15325a(16)));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: g */
    public static String m15975g(Context context) {
        String strM15857b = "";
        try {
            C5107c c5107c = new C5107c(context);
            strM15857b = c5107c.m15857b();
            if (TextUtils.isEmpty(strM15857b)) {
                C5036a.m15289a("cloud token is empty");
                strM15857b = c5107c.m15863e();
            }
            C5036a.m15289a("getUserHoldToken : " + strM15857b);
            return strM15857b;
        } catch (Throwable th2) {
            m15966b(th2);
            return strM15857b;
        }
    }

    /* renamed from: i */
    public static void m15977i(Context context) {
        try {
            String strM15992a = C5131l.m15992a(context);
            C5106b c5106b = new C5106b(context);
            if (TextUtils.isEmpty(strM15992a)) {
                c5106b.m15781a(System.currentTimeMillis(), false);
                return;
            }
            JSONObject jSONObject = new JSONObject(strM15992a);
            try {
                String strOptString = jSONObject.optString("sig");
                if (TextUtils.isEmpty(strOptString)) {
                    C5036a.m15289a("sig sdata is empty ");
                } else {
                    String strM15340a = C5048e.m15340a(strOptString);
                    C5131l.f14527c = strM15340a;
                    c5106b.m15814h(strM15340a);
                    String str = new String(AbstractC5030c.m15268b(Base64.decode(strOptString.getBytes(), 0)), "utf-8");
                    C5036a.m15289a("requestSigPolicy ungzSig : " + str);
                    C5131l.f14525a = str;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sgs");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("3", "");
                    C5131l.f14526b = strOptString2;
                    C5036a.m15289a("requestSgsPolicy : " + strOptString2);
                }
            } catch (Throwable th2) {
                m15966b(th2);
            }
            try {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("drf");
                if (jSONObjectOptJSONObject2 != null) {
                    C5131l.f14528d = jSONObjectOptJSONObject2.toString();
                    C5036a.m15289a("requestSigPolicy ungzDrf : " + new String(AbstractC5030c.m15268b(Base64.decode(jSONObjectOptJSONObject2.optString("1").getBytes(), 0)), "utf-8"));
                    c5106b.m15810g(jSONObjectOptJSONObject2.optString("2"));
                } else {
                    C5131l.f14528d = "";
                }
            } catch (Throwable th3) {
                m15966b(th3);
            }
            c5106b.m15781a(System.currentTimeMillis(), true);
            try {
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("rmf");
                if (jSONObjectOptJSONObject3 == null) {
                    C5131l.f14529e = "";
                    return;
                }
                if (m15962a(context, false)) {
                    c5106b.m15847v(jSONObjectOptJSONObject3.toString());
                    C5131l.f14529e = "";
                } else {
                    C5131l.f14529e = jSONObjectOptJSONObject3.toString();
                    c5106b.m15834p();
                }
                C5036a.m15289a("requestSigPolicy ungzRmf : " + new String(AbstractC5030c.m15268b(Base64.decode(jSONObjectOptJSONObject3.optString("1").getBytes(), 0)), "utf-8"));
            } catch (Throwable th4) {
                m15966b(th4);
            }
        } catch (Throwable th5) {
            m15966b(th5);
        }
    }

    /* renamed from: b */
    public static String m15964b(Context context) {
        if (!TextUtils.isEmpty(C5131l.f14528d)) {
            return C5131l.f14528d;
        }
        m15977i(context);
        return C5131l.f14528d;
    }

    /* renamed from: e */
    public static String m15972e() {
        return C5131l.f14526b;
    }

    /* renamed from: h */
    public static void m15976h(Context context) {
        try {
            C5121b.m15939c(context);
            C5106b c5106b = new C5106b(context);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jM15832o = c5106b.m15832o() * 60000;
            long jM15770K = c5106b.m15770K();
            if (!c5106b.m15831n() || jCurrentTimeMillis - jM15770K > jM15832o) {
                C5119h.m15921a(context).m15923a(3);
            }
            if (!c5106b.m15807f()) {
                m15978j(context);
                c5106b.m15799d(true);
            }
            C5119h.m15921a(context).m15925a(1, false);
            if (!c5106b.m15784a()) {
                C5119h.m15921a(context).m15922a();
            }
        } catch (Throwable th2) {
            m15966b(th2);
        }
    }

    /* renamed from: j */
    public static void m15978j(Context context) {
        try {
            String strM15866a = C5108a.m15866a(context);
            String strM15872b = C5108a.m15872b(context);
            C5106b c5106b = new C5106b(context);
            if (!TextUtils.isEmpty(strM15866a)) {
                c5106b.m15833o(C5048e.m15340a(strM15866a));
            }
            if (!TextUtils.isEmpty(strM15872b)) {
                c5106b.m15830n(C5048e.m15340a(strM15872b));
            }
        } catch (Throwable th2) {
            m15966b(th2);
        }
    }

    /* renamed from: d */
    public static String m15970d() {
        return C5131l.f14527c;
    }

    /* renamed from: b */
    public static String m15965b(String str) {
        try {
            return TextUtils.isEmpty(str) ? "" : Base64.encodeToString(C5044a.m15327b(str.getBytes(), C5044a.m15324a()), 0);
        } catch (Throwable th2) {
            m15966b(th2);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x005e A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:7:0x000a, B:8:0x0013, B:11:0x001a, B:41:0x0064, B:14:0x0024, B:33:0x0054, B:34:0x0056, B:35:0x0058, B:36:0x005a, B:37:0x005c, B:38:0x005e, B:39:0x0061, B:40:0x0063, B:42:0x0067), top: B:48:0x000a }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m15967c(String str) {
        int numericValue = -1;
        if (str != null && str != "") {
            try {
                char[] charArray = str.trim().toCharArray();
                int i11 = 0;
                while (i11 < charArray.length - 1) {
                    if (i11 == 0) {
                        numericValue = Character.getNumericValue(charArray[i11]);
                    } else {
                        char c11 = charArray[i11];
                        i11++;
                        int numericValue2 = Character.getNumericValue(charArray[i11]);
                        if (c11 == '%') {
                            numericValue %= numericValue2;
                        } else if (c11 == '&') {
                            numericValue &= numericValue2;
                        } else if (c11 == '*') {
                            numericValue *= numericValue2;
                        } else if (c11 == '+') {
                            numericValue += numericValue2;
                        } else if (c11 == '-') {
                            numericValue -= numericValue2;
                        } else if (c11 == '/') {
                            numericValue /= numericValue2;
                        } else if (c11 == '^') {
                            numericValue ^= numericValue2;
                        } else if (c11 != 'x') {
                            numericValue = c11 != '|' ? numericValue2 : numericValue | numericValue2;
                        }
                    }
                    i11++;
                }
                C5036a.m15289a("illegalArithmetic expr：" + str + "，res：" + numericValue);
                return numericValue;
            } catch (Throwable th2) {
                m15966b(th2);
                return numericValue;
            }
        }
        C5036a.m15289a("illegalArithmetic expr is empty : " + str);
        return -1;
    }

    /* renamed from: c */
    public static String m15969c(Context context) {
        try {
        } catch (Throwable th2) {
            m15966b(th2);
        }
        if (!TextUtils.isEmpty(C5131l.f14525a)) {
            return C5131l.f14525a;
        }
        m15977i(context);
        return C5131l.f14525a;
    }

    /* renamed from: a */
    public static JSONObject m15959a(Context context, JSONObject jSONObject, String str, boolean z11) {
        return m15958a(context, jSONObject, str, "mshield_x6", z11);
    }

    /* renamed from: a */
    public static String m15956a(String str, String str2, long j11) throws UnsupportedEncodingException {
        return C5048e.m15340a(str + j11 + str2);
    }

    /* renamed from: a */
    public static boolean m15961a(Context context, String str, boolean z11) {
        try {
            String strM15759a = new C5105a(context).m15759a(str);
            return !TextUtils.isEmpty(strM15759a) ? new JSONObject(strM15759a).optInt("1") == 1 : z11;
        } catch (Throwable th2) {
            m15966b(th2);
            return z11;
        }
    }

    /* renamed from: a */
    public static String m15957a(Throwable th2) {
        if (th2 == null) {
            return "";
        }
        for (Throwable cause = th2; cause != null; cause = cause.getCause()) {
            try {
                if (cause instanceof UnknownHostException) {
                    return "";
                }
            } catch (Throwable th3) {
                m15966b(th3);
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        String string = stringWriter.toString();
        printWriter.close();
        return string.replaceAll("\t", ";").replaceAll("\n", ";");
    }

    /* renamed from: a */
    public static boolean m15960a(Context context) {
        try {
            return ((NfcManager) context.getSystemService("nfc")).getDefaultAdapter() != null;
        } catch (Throwable th2) {
            m15966b(th2);
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m15962a(Context context, boolean z11) {
        try {
            String strM15954a = m15954a(context, "plc104");
            if (!TextUtils.isEmpty(strM15954a)) {
                JSONObject jSONObject = new JSONObject(strM15954a).getJSONObject("5");
                if (jSONObject.has("34")) {
                    return jSONObject.optInt("34") == 1;
                }
            }
            return z11;
        } catch (Throwable th2) {
            m15966b(th2);
            return z11;
        }
    }

    /* renamed from: a */
    public static String m15954a(Context context, String str) {
        try {
            return new C5105a(context).m15759a(str);
        } catch (Throwable th2) {
            m15966b(th2);
            return "";
        }
    }

    /* renamed from: a */
    public static String m15955a(String str) {
        try {
            return TextUtils.isEmpty(str) ? "" : new String(C5044a.m15326a(Base64.decode(str, 0), C5044a.m15324a()));
        } catch (Throwable th2) {
            m15966b(th2);
            return "";
        }
    }
}
