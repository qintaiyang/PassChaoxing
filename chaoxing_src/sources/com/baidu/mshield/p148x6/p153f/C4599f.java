package com.baidu.mshield.p148x6.p153f;

import android.content.Context;
import android.nfc.NfcManager;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.geofence.GeoFence;
import com.baidu.mshield.C4498MH;
import com.baidu.mshield.p122b.p123a.AbstractC4504c;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p127e.C4517c;
import com.baidu.mshield.p122b.p128f.C4518a;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.mshield.p148x6.EngineImpl;
import com.baidu.mshield.p148x6.p149b.C4579a;
import com.baidu.mshield.p148x6.p149b.C4580b;
import com.baidu.mshield.p148x6.p149b.C4581c;
import com.baidu.mshield.p148x6.p150c.C4582a;
import com.baidu.mshield.p148x6.p152e.C4593h;
import com.baidu.mshield.utility.C4540c;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.net.UnknownHostException;
import java.util.Calendar;
import org.json.JSONArray;
import org.json.JSONObject;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4599f {
    /* renamed from: a */
    public static String m12672a() {
        String str = EngineImpl.sAppkey;
        return str != null ? str : "";
    }

    /* renamed from: b */
    public static String m12682b() {
        String str = EngineImpl.sSecKey;
        return str != null ? str : "";
    }

    /* renamed from: c */
    public static String m12687c() {
        try {
            Calendar calendar = Calendar.getInstance();
            return calendar.get(1) + "" + calendar.get(2) + "" + calendar.get(5);
        } catch (Throwable th) {
            m12685b(th);
            return "";
        }
    }

    /* renamed from: d */
    public static String m12690d(Context context) {
        try {
            return m12681a(context, false) ? new C4580b(context).m12527g() : C4605l.f12802e;
        } catch (Throwable th) {
            m12685b(th);
            return "";
        }
    }

    /* renamed from: e */
    public static String m12692e(Context context) {
        try {
            return C4498MH.getVersion(context);
        } catch (Throwable th) {
            m12685b(th);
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
    public static JSONObject m12677a(Context context, JSONObject jSONObject, String str, String str2, boolean z9) {
        String str3;
        String string;
        String str4;
        JSONObject jSONObject2 = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            str3 = C4517c.m12042a(context, context.getPackageName(), 0).versionName;
            try {
                string = context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
            } catch (Throwable th) {
                th = th;
                try {
                    m12685b(th);
                    string = "";
                    jSONObject2.put("1", string);
                    jSONObject2.put("2", EngineImpl.getInstance(context).getPropertyByType("p"));
                    jSONObject2.put("3", str3);
                    jSONObject2.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, C4540c.m12255b(context));
                    jSONObject2.put(GeoFence.BUNDLE_KEY_FENCE, str);
                    jSONObject2.put(AiChannelData.channel_writing, jCurrentTimeMillis);
                    jSONObject2.put("7", "");
                    jSONObject2.put("8", m12672a());
                    str4 = EngineImpl.sLoadVersion;
                    if (TextUtils.isEmpty(str4)) {
                    }
                    jSONObject2.put("11", "");
                    jSONObject2.put(AiChannelData.channel_text_to_image, "");
                    jSONObject2.put(AiChannelData.channel_ppt, 1);
                    jSONObject2.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
                    if (jSONObject != null) {
                    }
                } catch (Throwable th2) {
                    m12685b(th2);
                }
                return jSONObject2;
            }
        } catch (Throwable th3) {
            th = th3;
            str3 = "";
        }
        jSONObject2.put("1", string);
        jSONObject2.put("2", EngineImpl.getInstance(context).getPropertyByType("p"));
        jSONObject2.put("3", str3);
        jSONObject2.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, C4540c.m12255b(context));
        jSONObject2.put(GeoFence.BUNDLE_KEY_FENCE, str);
        jSONObject2.put(AiChannelData.channel_writing, jCurrentTimeMillis);
        jSONObject2.put("7", "");
        jSONObject2.put("8", m12672a());
        str4 = EngineImpl.sLoadVersion;
        if (TextUtils.isEmpty(str4)) {
            String[] strArrSplit = str4.split("/");
            if (strArrSplit.length == 2) {
                jSONObject2.put(AiChannelData.channel_translation, strArrSplit[0]);
                jSONObject2.put("10", strArrSplit[1]);
            } else if (strArrSplit.length == 1) {
                jSONObject2.put(AiChannelData.channel_translation, str2);
                jSONObject2.put("10", strArrSplit[0]);
            } else {
                jSONObject2.put(AiChannelData.channel_translation, str2);
                jSONObject2.put("10", "0");
            }
        } else {
            jSONObject2.put(AiChannelData.channel_translation, str2);
            jSONObject2.put("10", "0");
        }
        jSONObject2.put("11", "");
        jSONObject2.put(AiChannelData.channel_text_to_image, "");
        jSONObject2.put(AiChannelData.channel_ppt, 1);
        jSONObject2.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
        if (jSONObject != null) {
            jSONObject.put("989", m12692e(context));
            jSONObject2.put("module_section", new JSONArray().put(jSONObject));
        }
        return jSONObject2;
    }

    /* renamed from: b */
    public static void m12685b(Throwable th) {
        C4510a.m12009a(th);
    }

    /* renamed from: f */
    public static String m12693f(Context context) {
        try {
            return new String(C4601h.m12699a(Base64.decode(C4600g.f12794b, 0), C4518a.m12044a(16)));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: g */
    public static String m12694g(Context context) {
        String strM12576b = "";
        try {
            C4581c c4581c = new C4581c(context);
            strM12576b = c4581c.m12576b();
            if (TextUtils.isEmpty(strM12576b)) {
                C4510a.m12008a("cloud token is empty");
                strM12576b = c4581c.m12582e();
            }
            C4510a.m12008a("getUserHoldToken : " + strM12576b);
            return strM12576b;
        } catch (Throwable th) {
            m12685b(th);
            return strM12576b;
        }
    }

    /* renamed from: i */
    public static void m12696i(Context context) {
        try {
            String strM12711a = C4605l.m12711a(context);
            C4580b c4580b = new C4580b(context);
            if (TextUtils.isEmpty(strM12711a)) {
                c4580b.m12500a(System.currentTimeMillis(), false);
                return;
            }
            JSONObject jSONObject = new JSONObject(strM12711a);
            try {
                String strOptString = jSONObject.optString("sig");
                if (TextUtils.isEmpty(strOptString)) {
                    C4510a.m12008a("sig sdata is empty ");
                } else {
                    String strM12059a = C4522e.m12059a(strOptString);
                    C4605l.f12800c = strM12059a;
                    c4580b.m12533h(strM12059a);
                    String str = new String(AbstractC4504c.m11987b(Base64.decode(strOptString.getBytes(), 0)), "utf-8");
                    C4510a.m12008a("requestSigPolicy ungzSig : " + str);
                    C4605l.f12798a = str;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sgs");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("3", "");
                    C4605l.f12799b = strOptString2;
                    C4510a.m12008a("requestSgsPolicy : " + strOptString2);
                }
            } catch (Throwable th) {
                m12685b(th);
            }
            try {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("drf");
                if (jSONObjectOptJSONObject2 != null) {
                    C4605l.f12801d = jSONObjectOptJSONObject2.toString();
                    C4510a.m12008a("requestSigPolicy ungzDrf : " + new String(AbstractC4504c.m11987b(Base64.decode(jSONObjectOptJSONObject2.optString("1").getBytes(), 0)), "utf-8"));
                    c4580b.m12529g(jSONObjectOptJSONObject2.optString("2"));
                } else {
                    C4605l.f12801d = "";
                }
            } catch (Throwable th2) {
                m12685b(th2);
            }
            c4580b.m12500a(System.currentTimeMillis(), true);
            try {
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("rmf");
                if (jSONObjectOptJSONObject3 == null) {
                    C4605l.f12802e = "";
                    return;
                }
                if (m12681a(context, false)) {
                    c4580b.m12566v(jSONObjectOptJSONObject3.toString());
                    C4605l.f12802e = "";
                } else {
                    C4605l.f12802e = jSONObjectOptJSONObject3.toString();
                    c4580b.m12553p();
                }
                C4510a.m12008a("requestSigPolicy ungzRmf : " + new String(AbstractC4504c.m11987b(Base64.decode(jSONObjectOptJSONObject3.optString("1").getBytes(), 0)), "utf-8"));
            } catch (Throwable th3) {
                m12685b(th3);
            }
        } catch (Throwable th4) {
            m12685b(th4);
        }
    }

    /* renamed from: b */
    public static String m12683b(Context context) {
        if (!TextUtils.isEmpty(C4605l.f12801d)) {
            return C4605l.f12801d;
        }
        m12696i(context);
        return C4605l.f12801d;
    }

    /* renamed from: e */
    public static String m12691e() {
        return C4605l.f12799b;
    }

    /* renamed from: h */
    public static void m12695h(Context context) {
        try {
            C4595b.m12658c(context);
            C4580b c4580b = new C4580b(context);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jM12551o = c4580b.m12551o() * 60000;
            long jM12489K = c4580b.m12489K();
            if (!c4580b.m12550n() || jCurrentTimeMillis - jM12489K > jM12551o) {
                C4593h.m12640a(context).m12642a(3);
            }
            if (!c4580b.m12526f()) {
                m12697j(context);
                c4580b.m12518d(true);
            }
            C4593h.m12640a(context).m12644a(1, false);
            if (!c4580b.m12503a()) {
                C4593h.m12640a(context).m12641a();
            }
        } catch (Throwable th) {
            m12685b(th);
        }
    }

    /* renamed from: j */
    public static void m12697j(Context context) {
        try {
            String strM12585a = C4582a.m12585a(context);
            String strM12591b = C4582a.m12591b(context);
            C4580b c4580b = new C4580b(context);
            if (!TextUtils.isEmpty(strM12585a)) {
                c4580b.m12552o(C4522e.m12059a(strM12585a));
            }
            if (!TextUtils.isEmpty(strM12591b)) {
                c4580b.m12549n(C4522e.m12059a(strM12591b));
            }
        } catch (Throwable th) {
            m12685b(th);
        }
    }

    /* renamed from: d */
    public static String m12689d() {
        return C4605l.f12800c;
    }

    /* renamed from: b */
    public static String m12684b(String str) {
        try {
            return TextUtils.isEmpty(str) ? "" : Base64.encodeToString(C4518a.m12046b(str.getBytes(), C4518a.m12043a()), 0);
        } catch (Throwable th) {
            m12685b(th);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x005e A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:7:0x000a, B:8:0x0013, B:11:0x001a, B:41:0x0064, B:14:0x0024, B:33:0x0054, B:34:0x0056, B:35:0x0058, B:36:0x005a, B:37:0x005c, B:38:0x005e, B:39:0x0061, B:40:0x0063, B:42:0x0067), top: B:48:0x000a }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m12686c(String str) {
        int numericValue = -1;
        if (str != null && str != "") {
            try {
                char[] charArray = str.trim().toCharArray();
                int i9 = 0;
                while (i9 < charArray.length - 1) {
                    if (i9 == 0) {
                        numericValue = Character.getNumericValue(charArray[i9]);
                    } else {
                        char c10 = charArray[i9];
                        i9++;
                        int numericValue2 = Character.getNumericValue(charArray[i9]);
                        if (c10 == '%') {
                            numericValue %= numericValue2;
                        } else if (c10 == '&') {
                            numericValue &= numericValue2;
                        } else if (c10 == '*') {
                            numericValue *= numericValue2;
                        } else if (c10 == '+') {
                            numericValue += numericValue2;
                        } else if (c10 == '-') {
                            numericValue -= numericValue2;
                        } else if (c10 == '/') {
                            numericValue /= numericValue2;
                        } else if (c10 == '^') {
                            numericValue ^= numericValue2;
                        } else if (c10 != 'x') {
                            numericValue = c10 != '|' ? numericValue2 : numericValue | numericValue2;
                        }
                    }
                    i9++;
                }
                C4510a.m12008a("illegalArithmetic expr：" + str + "，res：" + numericValue);
                return numericValue;
            } catch (Throwable th) {
                m12685b(th);
                return numericValue;
            }
        }
        C4510a.m12008a("illegalArithmetic expr is empty : " + str);
        return -1;
    }

    /* renamed from: c */
    public static String m12688c(Context context) {
        try {
        } catch (Throwable th) {
            m12685b(th);
        }
        if (!TextUtils.isEmpty(C4605l.f12798a)) {
            return C4605l.f12798a;
        }
        m12696i(context);
        return C4605l.f12798a;
    }

    /* renamed from: a */
    public static JSONObject m12678a(Context context, JSONObject jSONObject, String str, boolean z9) {
        return m12677a(context, jSONObject, str, "mshield_x6", z9);
    }

    /* renamed from: a */
    public static String m12675a(String str, String str2, long j9) throws UnsupportedEncodingException {
        return C4522e.m12059a(str + j9 + str2);
    }

    /* renamed from: a */
    public static boolean m12680a(Context context, String str, boolean z9) {
        try {
            String strM12478a = new C4579a(context).m12478a(str);
            return !TextUtils.isEmpty(strM12478a) ? new JSONObject(strM12478a).optInt("1") == 1 : z9;
        } catch (Throwable th) {
            m12685b(th);
            return z9;
        }
    }

    /* renamed from: a */
    public static String m12676a(Throwable th) {
        if (th == null) {
            return "";
        }
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            try {
                if (cause instanceof UnknownHostException) {
                    return "";
                }
            } catch (Throwable th2) {
                m12685b(th2);
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        String string = stringWriter.toString();
        printWriter.close();
        return string.replaceAll("\t", C6273f.f19308b).replaceAll("\n", C6273f.f19308b);
    }

    /* renamed from: a */
    public static boolean m12679a(Context context) {
        try {
            return ((NfcManager) context.getSystemService("nfc")).getDefaultAdapter() != null;
        } catch (Throwable th) {
            m12685b(th);
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m12681a(Context context, boolean z9) {
        try {
            String strM12673a = m12673a(context, "plc104");
            if (!TextUtils.isEmpty(strM12673a)) {
                JSONObject jSONObject = new JSONObject(strM12673a).getJSONObject(GeoFence.BUNDLE_KEY_FENCE);
                if (jSONObject.has("34")) {
                    return jSONObject.optInt("34") == 1;
                }
            }
            return z9;
        } catch (Throwable th) {
            m12685b(th);
            return z9;
        }
    }

    /* renamed from: a */
    public static String m12673a(Context context, String str) {
        try {
            return new C4579a(context).m12478a(str);
        } catch (Throwable th) {
            m12685b(th);
            return "";
        }
    }

    /* renamed from: a */
    public static String m12674a(String str) {
        try {
            return TextUtils.isEmpty(str) ? "" : new String(C4518a.m12045a(Base64.decode(str, 0), C4518a.m12043a()));
        } catch (Throwable th) {
            m12685b(th);
            return "";
        }
    }
}
