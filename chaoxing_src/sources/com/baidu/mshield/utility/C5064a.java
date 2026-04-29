package com.baidu.mshield.utility;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.alibaba.android.arouter.utils.C3734b;
import com.baidu.mshield.MyProvider;
import com.baidu.mshield.core.C5050a;
import com.baidu.mshield.p154ac.C5026F;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p160e.C5042b;
import com.baidu.mshield.p155b.p160e.C5043c;
import com.baidu.mshield.p155b.p161f.C5044a;
import com.baidu.mshield.p162rp.C5054a;
import com.baidu.mshield.p162rp.Report;
import com.baidu.mshield.p162rp.p163b.C5055a;
import com.baidu.mshield.p162rp.p165d.C5057a;
import com.baidu.mshield.p169x0.EngineImpl;
import com.baidu.mshield.sharedpreferences.C5061a;
import com.baidu.xclient.gdid.C5371a;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.utility.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5064a {

    /* renamed from: a */
    public static String f14353a = null;

    /* renamed from: b */
    public static String f14354b = null;

    /* renamed from: c */
    public static String f14355c = "";

    /* renamed from: d */
    public static String f14356d = "";

    /* renamed from: e */
    public static int f14357e = -1;

    /* renamed from: a */
    public static void m15510a(Throwable th2) {
        C5036a.m15290a(th2);
    }

    /* renamed from: b */
    public static JSONObject m15511b(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            String strM16961a = C5371a.m16961a(context);
            if (strM16961a == null) {
                strM16961a = "";
            }
            jSONObject.put("0", strM16961a);
            String strM16969b = C5371a.m16969b(context);
            if (strM16969b == null) {
                strM16969b = "";
            }
            jSONObject.put("1", strM16969b);
            String strM16975e = C5371a.m16975e(context);
            if (strM16975e == null) {
                strM16975e = "";
            }
            jSONObject.put("2", strM16975e);
            String str = Build.HOST;
            if (str == null) {
                str = "";
            }
            jSONObject.put("3", str);
            String strM15530a = C5066c.m15530a();
            if (strM15530a == null) {
                strM15530a = "";
            }
            jSONObject.put("4", strM15530a);
            String strM16978h = C5371a.m16978h(context);
            if (strM16978h == null) {
                strM16978h = "";
            }
            jSONObject.put("5", strM16978h);
            String str2 = Build.VERSION.CODENAME;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("6", str2);
            String str3 = Build.VERSION.INCREMENTAL;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("7", str3);
            jSONObject.put("8", C5066c.m15536b(context));
            String strM16977g = C5371a.m16977g(context);
            if (strM16977g == null) {
                strM16977g = "";
            }
            jSONObject.put("9", strM16977g);
            String strM15349a = C5050a.m15349a("mod");
            if (strM15349a == null) {
                strM15349a = "";
            }
            jSONObject.put("10", strM15349a);
            jSONObject.put("11", C5066c.m15541g(context));
            String strM15349a2 = C5050a.m15349a("arv");
            jSONObject.put("12", strM15349a2 != null ? strM15349a2 : "");
            jSONObject.put("13", C5066c.m15542h(context));
            jSONObject.put("20", C5050a.m15349a("arl"));
            return jSONObject;
        } catch (Throwable th2) {
            m15510a(th2);
            return jSONObject;
        }
    }

    /* renamed from: e */
    public static String m15515e(Context context) {
        try {
        } catch (Throwable th2) {
            m15510a(th2);
        }
        if (TextUtils.isEmpty(f14356d) && f14357e != 1) {
            try {
                ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(context.getPackageName() + C3734b.f7400h + "mshield.ac.provider", 0);
                if (providerInfoResolveContentProvider != null && !providerInfoResolveContentProvider.multiprocess) {
                    f14356d = providerInfoResolveContentProvider.processName;
                }
            } catch (Throwable th3) {
                m15510a(th3);
            }
            f14357e = 1;
            return f14356d;
        }
        return f14356d;
    }

    /* renamed from: a */
    public static void m15509a(String str, String str2) {
        f14353a = str;
        f14354b = str2;
    }

    /* renamed from: c */
    public static String[] m15513c(Context context) {
        if (!TextUtils.isEmpty(f14353a) && !TextUtils.isEmpty(f14354b)) {
            return new String[]{f14353a, f14354b};
        }
        String strM15424K = C5061a.m15413a(context).m15424K();
        if (TextUtils.isEmpty(strM15424K)) {
            return new String[0];
        }
        String[] strArrSplit = strM15424K.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        if (strArrSplit == null || strArrSplit.length != 2) {
            return new String[2];
        }
        f14353a = strArrSplit[0];
        f14354b = strArrSplit[1];
        return strArrSplit;
    }

    /* renamed from: f */
    public static String m15516f(Context context) {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("host=");
            String str = C5069f.f14365a;
            sb2.append(str);
            C5036a.m15291b(sb2.toString());
            return new String(C5026F.getInstance().mo15250ad(Base64.decode(str, 0), C5044a.m15325a(16)));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: i */
    public static String[] m15519i(Context context) {
        String str = f14353a;
        String str2 = f14354b;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            C5036a.m15291b("get key key select by in memory!");
            return new String[]{str, str2};
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            String strM15424K = C5061a.m15413a(context).m15424K();
            if (!TextUtils.isEmpty(strM15424K)) {
                String[] strArrSplit = strM15424K.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                if (strArrSplit.length == 2) {
                    C5036a.m15291b("get key key select by  from Info");
                    return strArrSplit;
                }
            }
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            String strM15427a = C5061a.m15413a(context).m15427a();
            if (!TextUtils.isEmpty(strM15427a)) {
                String[] strArrSplit2 = strM15427a.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                if (strArrSplit2.length == 2) {
                    C5036a.m15291b("get key key select by  in mark");
                    return strArrSplit2;
                }
            }
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C5036a.m15291b("get key key select by by default");
            str = "985050001";
            str2 = "83162820e470e3b72501f0683504560e";
        }
        return new String[]{str, str2};
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: d */
    public static int m15514d(Context context) {
        NetworkInfo networkInfoM15322a;
        try {
            networkInfoM15322a = C5042b.m15322a(context);
        } catch (Throwable th2) {
            m15510a(th2);
            networkInfoM15322a = null;
        }
        if (networkInfoM15322a == null) {
            return 0;
        }
        if (1 == networkInfoM15322a.getType()) {
            return 2;
        }
        networkInfoM15322a.getType();
        return 1;
    }

    /* renamed from: g */
    public static void m15517g(Context context) {
        C5061a c5061aM15413a = C5061a.m15413a(context);
        if (System.currentTimeMillis() - c5061aM15413a.m15434b() > 86400000) {
            HashMap map = new HashMap();
            map.put("0", Integer.valueOf(c5061aM15413a.m15470l() + 1));
            c5061aM15413a.m15428a(0);
            c5061aM15413a.m15467k();
            m15507a(context, "1067119", map);
            return;
        }
        c5061aM15413a.m15428a(c5061aM15413a.m15470l() + 1);
    }

    /* renamed from: h */
    public static int m15518h(Context context) {
        int iM15495a;
        try {
            if (MyProvider.m15244a() || TextUtils.isEmpty(m15515e(context)) || (iM15495a = m15495a(context)) == 1) {
                return 1;
            }
            if (iM15495a == 2) {
                return 0;
            }
            return MyProvider.m15244a() ? 1 : 0;
        } catch (Throwable th2) {
            m15510a(th2);
            return -1;
        }
    }

    /* renamed from: a */
    public static void m15507a(Context context, String str, Map<String, Object> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("0", System.currentTimeMillis());
            jSONObject2.put("1", "");
            jSONObject2.put("2", "");
            String[] strArrM15519i = m15519i(context);
            jSONObject2.put("3", (strArrM15519i == null || strArrM15519i.length != 2 || TextUtils.isEmpty(strArrM15519i[0]) || TextUtils.isEmpty(strArrM15519i[1])) ? "985050001" : strArrM15519i[0]);
            jSONObject2.put("4", 0);
            jSONObject2.put("5", 0);
            jSONObject2.put("6", 1);
            jSONObject2.put("7", 0);
            jSONObject2.put("8", "mshield");
            jSONObject2.put("9", "4.2.4");
            jSONObject2.put("10", str);
            jSONObject.put("Common_section", jSONObject2);
            if (map != null && map.size() > 0) {
                jSONObject.put("Module_section", new JSONObject((Map) map));
            } else {
                jSONObject.put("Module_section", new JSONObject());
            }
            Report report = Report.getInstance(context);
            String string = jSONObject.toString();
            C5036a.m15291b("sendEventUDC:" + string);
            report.m15366s(string);
        } catch (Throwable th2) {
            m15510a(th2);
        }
    }

    /* renamed from: b */
    public static void m15512b(Context context, String str) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("Common_section");
            long jOptLong = jSONObjectOptJSONObject.optLong("0");
            String strOptString = jSONObjectOptJSONObject.optString("10");
            int iOptInt = jSONObjectOptJSONObject.optInt("5");
            int iOptInt2 = jSONObjectOptJSONObject.optInt("6");
            int iOptInt3 = jSONObjectOptJSONObject.optInt("7");
            int iOptInt4 = jSONObjectOptJSONObject.optInt("11");
            String strOptString2 = jSONObjectOptJSONObject.optString("12", "");
            if (iOptInt2 == 0) {
                iOptInt2 = 1;
            }
            C5057a c5057a = new C5057a();
            c5057a.f14312d = str;
            c5057a.f14310b = strOptString;
            c5057a.f14315g = iOptInt;
            c5057a.f14311c = 3;
            c5057a.f14313e = jOptLong;
            c5057a.f14314f = iOptInt2;
            c5057a.f14316h = iOptInt3;
            c5057a.f14317i = iOptInt4;
            c5057a.f14318j = strOptString2;
            C5065b.m15520a(context).m15523a(c5057a);
        } catch (Throwable th2) {
            m15510a(th2);
        }
    }

    /* renamed from: a */
    public static void m15508a(Context context, byte[] bArr) {
        try {
            String[] strArrM15519i = m15519i(context);
            if (strArrM15519i.length == 2) {
                if (TextUtils.isEmpty(strArrM15519i[0]) || TextUtils.isEmpty(strArrM15519i[1]) || !"200080".equals(strArrM15519i[0]) || !context.getPackageName().equals("com.baidu.BaiduMap") || bArr == null) {
                    return;
                }
                for (int i11 = 0; i11 < bArr.length; i11++) {
                    bArr[i11] = (byte) (bArr[i11] ^ 246);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static JSONObject m15501a(Context context, C5055a c5055a, String str, boolean z11) {
        return m15502a(context, c5055a.f14300a, c5055a.f14302c, z11 ? c5055a.f14303d : c5055a.f14304e, str);
    }

    /* renamed from: a */
    public static void m15506a(Context context, String str, String str2, String str3, String str4, String str5) {
        C5065b.m15520a(context).m15525a(false);
        C5065b.m15520a(context).m15529e();
        C5055a c5055a = new C5055a();
        c5055a.f14300a = str;
        c5055a.f14301b = str2;
        c5055a.f14302c = str3;
        c5055a.f14303d = str4;
        c5055a.f14304e = str5;
        if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5)) {
            return;
        }
        C5061a c5061aM15413a = C5061a.m15413a(context);
        List<C5055a> listM15482p = c5061aM15413a.m15482p();
        if (listM15482p == null || !listM15482p.contains(c5055a)) {
            c5061aM15413a.m15430a(c5055a);
            if (!c5061aM15413a.m15451e(c5055a.f14304e)) {
                C5065b.m15520a(context).m15522a(c5055a);
            }
            C5065b.m15520a(context).m15526b();
            C5065b.m15520a(context).m15528d();
            return;
        }
        c5061aM15413a.m15433a(listM15482p, c5055a);
        C5065b.m15520a(context).m15526b();
    }

    /* renamed from: a */
    public static void m15505a(Context context, String str) {
        String strValueOf = "";
        C5061a c5061aM15413a = C5061a.m15413a(context);
        try {
            JSONObject jSONObject = new JSONObject(str);
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("0");
                if (jSONObjectOptJSONObject != null) {
                    String strValueOf2 = "";
                    while (jSONObjectOptJSONObject.keys().hasNext()) {
                        strValueOf2 = String.valueOf(jSONObjectOptJSONObject.keys().next());
                        if (!TextUtils.isEmpty(strValueOf2)) {
                            break;
                        }
                    }
                    if (!TextUtils.isEmpty(strValueOf2)) {
                        c5061aM15413a.m15431a(strValueOf2, jSONObjectOptJSONObject.optString(strValueOf2));
                    }
                }
            } catch (Throwable th2) {
                m15510a(th2);
            }
            try {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("1");
                if (jSONObjectOptJSONObject2 != null) {
                    while (jSONObjectOptJSONObject2.keys().hasNext()) {
                        strValueOf = String.valueOf(jSONObjectOptJSONObject2.keys().next());
                        if (!TextUtils.isEmpty(strValueOf)) {
                            break;
                        }
                    }
                    if (!TextUtils.isEmpty(strValueOf)) {
                        c5061aM15413a.m15438b(strValueOf, jSONObjectOptJSONObject2.optString(strValueOf));
                    }
                }
            } catch (Throwable th3) {
                m15510a(th3);
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("2");
                if (jSONArrayOptJSONArray != null) {
                    C5036a.m15291b("setAliveData rp= " + jSONArrayOptJSONArray.toString());
                    c5061aM15413a.m15454f(jSONArrayOptJSONArray.toString());
                }
            } catch (Throwable th4) {
                m15510a(th4);
            }
        } catch (Throwable th5) {
            m15510a(th5);
        }
    }

    /* renamed from: a */
    public static String m15496a() {
        Calendar calendar = Calendar.getInstance();
        return calendar.get(1) + "" + calendar.get(2) + "" + calendar.get(5);
    }

    /* renamed from: a */
    public static JSONObject m15502a(Context context, String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("0", System.currentTimeMillis());
            jSONObject2.put("1", "0");
            jSONObject2.put("2", "0");
            String[] strArrM15519i = m15519i(context);
            if (strArrM15519i.length == 2) {
                jSONObject2.put("3", strArrM15519i[0]);
            } else {
                jSONObject2.put("3", "985050001");
            }
            jSONObject2.put("4", 0);
            jSONObject2.put("5", 0);
            jSONObject2.put("6", 1);
            jSONObject2.put("7", 0);
            jSONObject2.put("8", str);
            jSONObject2.put("9", str2);
            jSONObject2.put("10", str3);
            JSONObject jSONObject3 = new JSONObject();
            if (!TextUtils.isEmpty(str4)) {
                try {
                    jSONObject3 = new JSONObject(str4);
                } catch (Throwable th2) {
                    m15510a(th2);
                }
            }
            jSONObject.put("Common_section", jSONObject2);
            jSONObject.put("Module_section", jSONObject3);
        } catch (Throwable th3) {
            m15510a(th3);
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static void m15504a(Context context, long j11) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            int i11 = Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728;
            new Intent("com.b.r.p").setPackage(context.getPackageName());
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 101, new Intent("com.b.r.p"), i11);
            try {
                alarmManager.cancel(broadcast);
            } catch (Throwable th2) {
                m15510a(th2);
            }
            try {
                alarmManager.set(0, System.currentTimeMillis() + j11, broadcast);
            } catch (Throwable th3) {
                m15510a(th3);
            }
        } catch (Throwable th4) {
            m15510a(th4);
        }
    }

    /* renamed from: a */
    public static String m15500a(byte[] bArr) {
        String str = "";
        for (byte b11 : bArr) {
            String hexString = Integer.toHexString(b11 & 255);
            if (hexString.length() == 1) {
                hexString = '0' + hexString;
            }
            str = str + hexString.toUpperCase();
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0173 A[Catch: all -> 0x0177, TRY_ENTER, TryCatch #2 {all -> 0x0177, blocks: (B:23:0x008e, B:25:0x0094, B:27:0x00a4, B:29:0x00cd, B:31:0x00d7, B:33:0x00e8, B:35:0x00f5, B:37:0x00ff, B:39:0x0109, B:45:0x0129, B:47:0x0132, B:49:0x013c, B:51:0x0146, B:53:0x0150, B:56:0x0173, B:59:0x0179, B:22:0x0088), top: B:69:0x0088 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0179 A[Catch: all -> 0x0177, TRY_LEAVE, TryCatch #2 {all -> 0x0177, blocks: (B:23:0x008e, B:25:0x0094, B:27:0x00a4, B:29:0x00cd, B:31:0x00d7, B:33:0x00e8, B:35:0x00f5, B:37:0x00ff, B:39:0x0109, B:45:0x0129, B:47:0x0132, B:49:0x013c, B:51:0x0146, B:53:0x0150, B:56:0x0173, B:59:0x0179, B:22:0x0088), top: B:69:0x0088 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject m15503a(Context context, JSONObject jSONObject) {
        JSONObject jSONObject2;
        long jOptLong;
        String strOptString;
        String str;
        String str2;
        String str3;
        String strOptString2;
        Context context2;
        String str4;
        String str5;
        String str6;
        String strM15484r;
        Object obj;
        JSONObject jSONObject3 = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            jSONObject2 = jSONObject.getJSONObject("Common_section");
        } catch (Throwable th2) {
            m15510a(th2);
            jSONObject2 = null;
        }
        if (jSONObject2 != null) {
            String strOptString3 = jSONObject2.optString("10");
            jOptLong = jSONObject2.optLong("0");
            String strOptString4 = jSONObject2.optString("1");
            String strOptString5 = jSONObject2.optString("3");
            strOptString2 = jSONObject2.optString("8");
            str3 = strOptString5;
            str2 = strOptString4;
            str = strOptString3;
            strOptString = jSONObject2.optString("9");
        } else {
            jOptLong = jCurrentTimeMillis;
            strOptString = "";
            str = strOptString;
            str2 = str;
            str3 = str2;
            strOptString2 = str3;
        }
        try {
            String string = context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
            try {
                str5 = string;
                str4 = "";
                context2 = context;
                try {
                    str6 = C5043c.m15323a(context2, context.getPackageName(), 0).versionName;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        m15510a(th);
                        str6 = str4;
                        jSONObject3.put("1", str5);
                        jSONObject3.put("2", C5050a.m15349a("p"));
                        jSONObject3.put("3", str6);
                        jSONObject3.put("4", C5066c.m15536b(context2));
                        jSONObject3.put("5", str);
                        jSONObject3.put("6", jOptLong);
                        jSONObject3.put("7", str2);
                        jSONObject3.put("8", str3);
                        jSONObject3.put("9", strOptString2);
                        jSONObject3.put("10", strOptString);
                        C5061a c5061aM15413a = C5061a.m15413a(context2);
                        jSONObject3.put("11", c5061aM15413a.m15479o());
                        jSONObject3.put("12", c5061aM15413a.m15486t());
                        jSONObject3.put("13", 0);
                        jSONObject3.put("14", C5050a.m15349a("ws"));
                        jSONObject3.put("20", C5066c.m15544j(context2));
                        jSONObject3.put("21", C5066c.m15538d(context2));
                        jSONObject3.put("22", C5066c.m15542h(context2));
                        strM15484r = c5061aM15413a.m15484r();
                        if (TextUtils.isEmpty(strM15484r)) {
                        }
                        jSONObject3.put("23", strM15484r);
                        jSONObject3.put(com.tencent.connect.common.Constants.VIA_REPORT_TYPE_CHAT_AUDIO, C5054a.m15370b(context2));
                        jSONObject3.put(com.tencent.connect.common.Constants.VIA_REPORT_TYPE_CHAT_VIDEO, C5054a.m15369a(context2));
                        jSONObject3.put("27", C5054a.m15371c(context2));
                        jSONObject3.put(com.tencent.connect.common.Constants.VIA_ACT_TYPE_TWENTY_EIGHT, EngineImpl.getInstance(context2).getNui());
                        jSONObject3.put("30", str4);
                        obj = jSONObject.get("Module_section");
                        if (!(obj instanceof JSONArray)) {
                        }
                    } catch (Throwable th4) {
                        m15510a(th4);
                    }
                    return jSONObject3;
                }
            } catch (Throwable th5) {
                th = th5;
                str5 = string;
                str4 = "";
                context2 = context;
            }
        } catch (Throwable th6) {
            th = th6;
            context2 = context;
            str4 = "";
            str5 = str4;
        }
        jSONObject3.put("1", str5);
        jSONObject3.put("2", C5050a.m15349a("p"));
        jSONObject3.put("3", str6);
        jSONObject3.put("4", C5066c.m15536b(context2));
        jSONObject3.put("5", str);
        jSONObject3.put("6", jOptLong);
        jSONObject3.put("7", str2);
        jSONObject3.put("8", str3);
        jSONObject3.put("9", strOptString2);
        jSONObject3.put("10", strOptString);
        C5061a c5061aM15413a2 = C5061a.m15413a(context2);
        jSONObject3.put("11", c5061aM15413a2.m15479o());
        jSONObject3.put("12", c5061aM15413a2.m15486t());
        jSONObject3.put("13", 0);
        jSONObject3.put("14", C5050a.m15349a("ws"));
        jSONObject3.put("20", C5066c.m15544j(context2));
        jSONObject3.put("21", C5066c.m15538d(context2));
        jSONObject3.put("22", C5066c.m15542h(context2));
        strM15484r = c5061aM15413a2.m15484r();
        if (TextUtils.isEmpty(strM15484r)) {
            try {
                strM15484r = C5371a.m16972c(context2);
                if (TextUtils.isEmpty(strM15484r)) {
                    strM15484r = str4;
                }
                c5061aM15413a2.m15466j(strM15484r);
            } catch (Throwable unused) {
            }
        }
        jSONObject3.put("23", strM15484r);
        jSONObject3.put(com.tencent.connect.common.Constants.VIA_REPORT_TYPE_CHAT_AUDIO, C5054a.m15370b(context2));
        jSONObject3.put(com.tencent.connect.common.Constants.VIA_REPORT_TYPE_CHAT_VIDEO, C5054a.m15369a(context2));
        jSONObject3.put("27", C5054a.m15371c(context2));
        jSONObject3.put(com.tencent.connect.common.Constants.VIA_ACT_TYPE_TWENTY_EIGHT, EngineImpl.getInstance(context2).getNui());
        jSONObject3.put("30", str4);
        obj = jSONObject.get("Module_section");
        if (!(obj instanceof JSONArray)) {
            jSONObject3.put("module_section", obj);
        } else {
            jSONObject3.put("module_section", new JSONArray().put(obj));
        }
        return jSONObject3;
    }

    /* renamed from: a */
    public static int m15495a(Context context) {
        try {
            String strM15515e = m15515e(context);
            if (TextUtils.isEmpty(f14355c)) {
                f14355c = m15497a(Process.myPid());
            }
            if (TextUtils.isEmpty(f14355c)) {
                return 0;
            }
            return !TextUtils.isEmpty(strM15515e) ? strM15515e.equals(f14355c) ? 1 : 2 : context.getPackageName().equals(f14355c) ? 3 : 4;
        } catch (Throwable th2) {
            m15510a(th2);
            return 0;
        }
    }

    /* renamed from: a */
    public static String m15497a(int i11) {
        String processName;
        String strM15499a = null;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                processName = Application.getProcessName();
                try {
                    if (!TextUtils.isEmpty(processName)) {
                        C5036a.m15291b("getProcessName return by P+:" + processName);
                        return processName.trim();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    strM15499a = processName;
                    m15510a(th);
                    return strM15499a;
                }
            } else {
                processName = null;
            }
            try {
                Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, null);
                if (objInvoke instanceof String) {
                    processName = (String) objInvoke;
                }
                if (!TextUtils.isEmpty(processName)) {
                    C5036a.m15291b("getProcessName return by reflect:" + processName);
                    return processName.trim();
                }
            } catch (Throwable th3) {
                m15510a(th3);
            }
            strM15499a = m15499a(String.format("/proc/%d/cmdline", Integer.valueOf(i11)));
            if (!TextUtils.isEmpty(strM15499a)) {
                C5036a.m15291b("getProcessName return by cmdline:" + strM15499a);
                return strM15499a.trim();
            }
        } catch (Throwable th4) {
            th = th4;
        }
        return strM15499a;
    }

    /* renamed from: a */
    public static String m15499a(String str) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                String strM15498a = m15498a(fileInputStream);
                try {
                    fileInputStream.close();
                    return strM15498a;
                } catch (Throwable th2) {
                    m15510a(th2);
                    return strM15498a;
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    m15510a(th);
                    return null;
                } finally {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th4) {
                            m15510a(th4);
                        }
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            fileInputStream = null;
        }
    }

    /* renamed from: a */
    public static String m15498a(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb2 = new StringBuilder();
        boolean z11 = true;
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                if (z11) {
                    z11 = false;
                } else {
                    sb2.append('\n');
                }
                sb2.append(line);
            } else {
                return sb2.toString();
            }
        }
    }
}
