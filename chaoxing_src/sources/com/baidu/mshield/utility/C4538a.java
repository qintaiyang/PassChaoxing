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
import com.alibaba.android.arouter.utils.C3209b;
import com.baidu.geofence.GeoFence;
import com.baidu.mshield.MyProvider;
import com.baidu.mshield.core.C4524a;
import com.baidu.mshield.p121ac.C4500F;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p127e.C4516b;
import com.baidu.mshield.p122b.p127e.C4517c;
import com.baidu.mshield.p122b.p128f.C4518a;
import com.baidu.mshield.p129rp.C4528a;
import com.baidu.mshield.p129rp.Report;
import com.baidu.mshield.p129rp.p130b.C4529a;
import com.baidu.mshield.p129rp.p132d.C4531a;
import com.baidu.mshield.p136x0.EngineImpl;
import com.baidu.mshield.sharedpreferences.C4535a;
import com.baidu.xclient.gdid.C4845a;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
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
public class C4538a {

    /* renamed from: a */
    public static String f12626a = null;

    /* renamed from: b */
    public static String f12627b = null;

    /* renamed from: c */
    public static String f12628c = "";

    /* renamed from: d */
    public static String f12629d = "";

    /* renamed from: e */
    public static int f12630e = -1;

    /* renamed from: a */
    public static void m12229a(Throwable th) {
        C4510a.m12009a(th);
    }

    /* renamed from: b */
    public static JSONObject m12230b(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            String strM13680a = C4845a.m13680a(context);
            if (strM13680a == null) {
                strM13680a = "";
            }
            jSONObject.put("0", strM13680a);
            String strM13688b = C4845a.m13688b(context);
            if (strM13688b == null) {
                strM13688b = "";
            }
            jSONObject.put("1", strM13688b);
            String strM13694e = C4845a.m13694e(context);
            if (strM13694e == null) {
                strM13694e = "";
            }
            jSONObject.put("2", strM13694e);
            String str = Build.HOST;
            if (str == null) {
                str = "";
            }
            jSONObject.put("3", str);
            String strM12249a = C4540c.m12249a();
            if (strM12249a == null) {
                strM12249a = "";
            }
            jSONObject.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, strM12249a);
            String strM13697h = C4845a.m13697h(context);
            if (strM13697h == null) {
                strM13697h = "";
            }
            jSONObject.put(GeoFence.BUNDLE_KEY_FENCE, strM13697h);
            String str2 = Build.VERSION.CODENAME;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put(AiChannelData.channel_writing, str2);
            String str3 = Build.VERSION.INCREMENTAL;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("7", str3);
            jSONObject.put("8", C4540c.m12255b(context));
            String strM13696g = C4845a.m13696g(context);
            if (strM13696g == null) {
                strM13696g = "";
            }
            jSONObject.put(AiChannelData.channel_translation, strM13696g);
            String strM12068a = C4524a.m12068a("mod");
            if (strM12068a == null) {
                strM12068a = "";
            }
            jSONObject.put("10", strM12068a);
            jSONObject.put("11", C4540c.m12260g(context));
            String strM12068a2 = C4524a.m12068a("arv");
            jSONObject.put(AiChannelData.channel_text_to_image, strM12068a2 != null ? strM12068a2 : "");
            jSONObject.put(AiChannelData.channel_ppt, C4540c.m12261h(context));
            jSONObject.put("20", C4524a.m12068a("arl"));
            return jSONObject;
        } catch (Throwable th) {
            m12229a(th);
            return jSONObject;
        }
    }

    /* renamed from: e */
    public static String m12234e(Context context) {
        try {
        } catch (Throwable th) {
            m12229a(th);
        }
        if (TextUtils.isEmpty(f12629d) && f12630e != 1) {
            try {
                ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(context.getPackageName() + C3209b.f5673h + "mshield.ac.provider", 0);
                if (providerInfoResolveContentProvider != null && !providerInfoResolveContentProvider.multiprocess) {
                    f12629d = providerInfoResolveContentProvider.processName;
                }
            } catch (Throwable th2) {
                m12229a(th2);
            }
            f12630e = 1;
            return f12629d;
        }
        return f12629d;
    }

    /* renamed from: a */
    public static void m12228a(String str, String str2) {
        f12626a = str;
        f12627b = str2;
    }

    /* renamed from: c */
    public static String[] m12232c(Context context) {
        if (!TextUtils.isEmpty(f12626a) && !TextUtils.isEmpty(f12627b)) {
            return new String[]{f12626a, f12627b};
        }
        String strM12143K = C4535a.m12132a(context).m12143K();
        if (TextUtils.isEmpty(strM12143K)) {
            return new String[0];
        }
        String[] strArrSplit = strM12143K.split("-");
        if (strArrSplit == null || strArrSplit.length != 2) {
            return new String[2];
        }
        f12626a = strArrSplit[0];
        f12627b = strArrSplit[1];
        return strArrSplit;
    }

    /* renamed from: f */
    public static String m12235f(Context context) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("host=");
            String str = C4543f.f12638a;
            sb.append(str);
            C4510a.m12010b(sb.toString());
            return new String(C4500F.getInstance().mo11969ad(Base64.decode(str, 0), C4518a.m12044a(16)));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: i */
    public static String[] m12238i(Context context) {
        String str = f12626a;
        String str2 = f12627b;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            C4510a.m12010b("get key key select by in memory!");
            return new String[]{str, str2};
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            String strM12143K = C4535a.m12132a(context).m12143K();
            if (!TextUtils.isEmpty(strM12143K)) {
                String[] strArrSplit = strM12143K.split("-");
                if (strArrSplit.length == 2) {
                    C4510a.m12010b("get key key select by  from Info");
                    return strArrSplit;
                }
            }
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            String strM12146a = C4535a.m12132a(context).m12146a();
            if (!TextUtils.isEmpty(strM12146a)) {
                String[] strArrSplit2 = strM12146a.split("-");
                if (strArrSplit2.length == 2) {
                    C4510a.m12010b("get key key select by  in mark");
                    return strArrSplit2;
                }
            }
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C4510a.m12010b("get key key select by by default");
            str = "985050001";
            str2 = "83162820e470e3b72501f0683504560e";
        }
        return new String[]{str, str2};
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: d */
    public static int m12233d(Context context) {
        NetworkInfo networkInfoM12041a;
        try {
            networkInfoM12041a = C4516b.m12041a(context);
        } catch (Throwable th) {
            m12229a(th);
            networkInfoM12041a = null;
        }
        if (networkInfoM12041a == null) {
            return 0;
        }
        if (1 == networkInfoM12041a.getType()) {
            return 2;
        }
        networkInfoM12041a.getType();
        return 1;
    }

    /* renamed from: g */
    public static void m12236g(Context context) {
        C4535a c4535aM12132a = C4535a.m12132a(context);
        if (System.currentTimeMillis() - c4535aM12132a.m12153b() > 86400000) {
            HashMap map = new HashMap();
            map.put("0", Integer.valueOf(c4535aM12132a.m12189l() + 1));
            c4535aM12132a.m12147a(0);
            c4535aM12132a.m12186k();
            m12226a(context, "1067119", map);
            return;
        }
        c4535aM12132a.m12147a(c4535aM12132a.m12189l() + 1);
    }

    /* renamed from: h */
    public static int m12237h(Context context) {
        int iM12214a;
        try {
            if (MyProvider.m11963a() || TextUtils.isEmpty(m12234e(context)) || (iM12214a = m12214a(context)) == 1) {
                return 1;
            }
            if (iM12214a == 2) {
                return 0;
            }
            return MyProvider.m11963a() ? 1 : 0;
        } catch (Throwable th) {
            m12229a(th);
            return -1;
        }
    }

    /* renamed from: a */
    public static void m12226a(Context context, String str, Map<String, Object> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("0", System.currentTimeMillis());
            jSONObject2.put("1", "");
            jSONObject2.put("2", "");
            String[] strArrM12238i = m12238i(context);
            jSONObject2.put("3", (strArrM12238i == null || strArrM12238i.length != 2 || TextUtils.isEmpty(strArrM12238i[0]) || TextUtils.isEmpty(strArrM12238i[1])) ? "985050001" : strArrM12238i[0]);
            jSONObject2.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, 0);
            jSONObject2.put(GeoFence.BUNDLE_KEY_FENCE, 0);
            jSONObject2.put(AiChannelData.channel_writing, 1);
            jSONObject2.put("7", 0);
            jSONObject2.put("8", "mshield");
            jSONObject2.put(AiChannelData.channel_translation, "4.2.4");
            jSONObject2.put("10", str);
            jSONObject.put("Common_section", jSONObject2);
            if (map != null && map.size() > 0) {
                jSONObject.put("Module_section", new JSONObject(map));
            } else {
                jSONObject.put("Module_section", new JSONObject());
            }
            Report report = Report.getInstance(context);
            String string = jSONObject.toString();
            C4510a.m12010b("sendEventUDC:" + string);
            report.m12085s(string);
        } catch (Throwable th) {
            m12229a(th);
        }
    }

    /* renamed from: b */
    public static void m12231b(Context context, String str) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("Common_section");
            long jOptLong = jSONObjectOptJSONObject.optLong("0");
            String strOptString = jSONObjectOptJSONObject.optString("10");
            int iOptInt = jSONObjectOptJSONObject.optInt(GeoFence.BUNDLE_KEY_FENCE);
            int iOptInt2 = jSONObjectOptJSONObject.optInt(AiChannelData.channel_writing);
            int iOptInt3 = jSONObjectOptJSONObject.optInt("7");
            int iOptInt4 = jSONObjectOptJSONObject.optInt("11");
            String strOptString2 = jSONObjectOptJSONObject.optString(AiChannelData.channel_text_to_image, "");
            if (iOptInt2 == 0) {
                iOptInt2 = 1;
            }
            C4531a c4531a = new C4531a();
            c4531a.f12585d = str;
            c4531a.f12583b = strOptString;
            c4531a.f12588g = iOptInt;
            c4531a.f12584c = 3;
            c4531a.f12586e = jOptLong;
            c4531a.f12587f = iOptInt2;
            c4531a.f12589h = iOptInt3;
            c4531a.f12590i = iOptInt4;
            c4531a.f12591j = strOptString2;
            C4539b.m12239a(context).m12242a(c4531a);
        } catch (Throwable th) {
            m12229a(th);
        }
    }

    /* renamed from: a */
    public static void m12227a(Context context, byte[] bArr) {
        try {
            String[] strArrM12238i = m12238i(context);
            if (strArrM12238i.length == 2) {
                if (TextUtils.isEmpty(strArrM12238i[0]) || TextUtils.isEmpty(strArrM12238i[1]) || !"200080".equals(strArrM12238i[0]) || !context.getPackageName().equals("com.baidu.BaiduMap") || bArr == null) {
                    return;
                }
                for (int i9 = 0; i9 < bArr.length; i9++) {
                    bArr[i9] = (byte) (bArr[i9] ^ 246);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static JSONObject m12220a(Context context, C4529a c4529a, String str, boolean z9) {
        return m12221a(context, c4529a.f12573a, c4529a.f12575c, z9 ? c4529a.f12576d : c4529a.f12577e, str);
    }

    /* renamed from: a */
    public static void m12225a(Context context, String str, String str2, String str3, String str4, String str5) {
        C4539b.m12239a(context).m12244a(false);
        C4539b.m12239a(context).m12248e();
        C4529a c4529a = new C4529a();
        c4529a.f12573a = str;
        c4529a.f12574b = str2;
        c4529a.f12575c = str3;
        c4529a.f12576d = str4;
        c4529a.f12577e = str5;
        if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5)) {
            return;
        }
        C4535a c4535aM12132a = C4535a.m12132a(context);
        List<C4529a> listM12201p = c4535aM12132a.m12201p();
        if (listM12201p == null || !listM12201p.contains(c4529a)) {
            c4535aM12132a.m12149a(c4529a);
            if (!c4535aM12132a.m12170e(c4529a.f12577e)) {
                C4539b.m12239a(context).m12241a(c4529a);
            }
            C4539b.m12239a(context).m12245b();
            C4539b.m12239a(context).m12247d();
            return;
        }
        c4535aM12132a.m12152a(listM12201p, c4529a);
        C4539b.m12239a(context).m12245b();
    }

    /* renamed from: a */
    public static void m12224a(Context context, String str) {
        String strValueOf = "";
        C4535a c4535aM12132a = C4535a.m12132a(context);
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
                        c4535aM12132a.m12150a(strValueOf2, jSONObjectOptJSONObject.optString(strValueOf2));
                    }
                }
            } catch (Throwable th) {
                m12229a(th);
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
                        c4535aM12132a.m12157b(strValueOf, jSONObjectOptJSONObject2.optString(strValueOf));
                    }
                }
            } catch (Throwable th2) {
                m12229a(th2);
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("2");
                if (jSONArrayOptJSONArray != null) {
                    C4510a.m12010b("setAliveData rp= " + jSONArrayOptJSONArray.toString());
                    c4535aM12132a.m12173f(jSONArrayOptJSONArray.toString());
                }
            } catch (Throwable th3) {
                m12229a(th3);
            }
        } catch (Throwable th4) {
            m12229a(th4);
        }
    }

    /* renamed from: a */
    public static String m12215a() {
        Calendar calendar = Calendar.getInstance();
        return calendar.get(1) + "" + calendar.get(2) + "" + calendar.get(5);
    }

    /* renamed from: a */
    public static JSONObject m12221a(Context context, String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("0", System.currentTimeMillis());
            jSONObject2.put("1", "0");
            jSONObject2.put("2", "0");
            String[] strArrM12238i = m12238i(context);
            if (strArrM12238i.length == 2) {
                jSONObject2.put("3", strArrM12238i[0]);
            } else {
                jSONObject2.put("3", "985050001");
            }
            jSONObject2.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, 0);
            jSONObject2.put(GeoFence.BUNDLE_KEY_FENCE, 0);
            jSONObject2.put(AiChannelData.channel_writing, 1);
            jSONObject2.put("7", 0);
            jSONObject2.put("8", str);
            jSONObject2.put(AiChannelData.channel_translation, str2);
            jSONObject2.put("10", str3);
            JSONObject jSONObject3 = new JSONObject();
            if (!TextUtils.isEmpty(str4)) {
                try {
                    jSONObject3 = new JSONObject(str4);
                } catch (Throwable th) {
                    m12229a(th);
                }
            }
            jSONObject.put("Common_section", jSONObject2);
            jSONObject.put("Module_section", jSONObject3);
        } catch (Throwable th2) {
            m12229a(th2);
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static void m12223a(Context context, long j9) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            int i9 = Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728;
            new Intent("com.b.r.p").setPackage(context.getPackageName());
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 101, new Intent("com.b.r.p"), i9);
            try {
                alarmManager.cancel(broadcast);
            } catch (Throwable th) {
                m12229a(th);
            }
            try {
                alarmManager.set(0, System.currentTimeMillis() + j9, broadcast);
            } catch (Throwable th2) {
                m12229a(th2);
            }
        } catch (Throwable th3) {
            m12229a(th3);
        }
    }

    /* renamed from: a */
    public static String m12219a(byte[] bArr) {
        String str = "";
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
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
    public static JSONObject m12222a(Context context, JSONObject jSONObject) {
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
        String strM12203r;
        Object obj;
        JSONObject jSONObject3 = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            jSONObject2 = jSONObject.getJSONObject("Common_section");
        } catch (Throwable th) {
            m12229a(th);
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
            strOptString = jSONObject2.optString(AiChannelData.channel_translation);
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
                    str6 = C4517c.m12042a(context2, context.getPackageName(), 0).versionName;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        m12229a(th);
                        str6 = str4;
                        jSONObject3.put("1", str5);
                        jSONObject3.put("2", C4524a.m12068a("p"));
                        jSONObject3.put("3", str6);
                        jSONObject3.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, C4540c.m12255b(context2));
                        jSONObject3.put(GeoFence.BUNDLE_KEY_FENCE, str);
                        jSONObject3.put(AiChannelData.channel_writing, jOptLong);
                        jSONObject3.put("7", str2);
                        jSONObject3.put("8", str3);
                        jSONObject3.put(AiChannelData.channel_translation, strOptString2);
                        jSONObject3.put("10", strOptString);
                        C4535a c4535aM12132a = C4535a.m12132a(context2);
                        jSONObject3.put("11", c4535aM12132a.m12198o());
                        jSONObject3.put(AiChannelData.channel_text_to_image, c4535aM12132a.m12205t());
                        jSONObject3.put(AiChannelData.channel_ppt, 0);
                        jSONObject3.put("14", C4524a.m12068a("ws"));
                        jSONObject3.put("20", C4540c.m12263j(context2));
                        jSONObject3.put("21", C4540c.m12257d(context2));
                        jSONObject3.put("22", C4540c.m12261h(context2));
                        strM12203r = c4535aM12132a.m12203r();
                        if (TextUtils.isEmpty(strM12203r)) {
                        }
                        jSONObject3.put("23", strM12203r);
                        jSONObject3.put("25", C4528a.m12089b(context2));
                        jSONObject3.put("26", C4528a.m12088a(context2));
                        jSONObject3.put("27", C4528a.m12090c(context2));
                        jSONObject3.put("28", EngineImpl.getInstance(context2).getNui());
                        jSONObject3.put("30", str4);
                        obj = jSONObject.get("Module_section");
                        if (!(obj instanceof JSONArray)) {
                        }
                    } catch (Throwable th3) {
                        m12229a(th3);
                    }
                    return jSONObject3;
                }
            } catch (Throwable th4) {
                th = th4;
                str5 = string;
                str4 = "";
                context2 = context;
            }
        } catch (Throwable th5) {
            th = th5;
            context2 = context;
            str4 = "";
            str5 = str4;
        }
        jSONObject3.put("1", str5);
        jSONObject3.put("2", C4524a.m12068a("p"));
        jSONObject3.put("3", str6);
        jSONObject3.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, C4540c.m12255b(context2));
        jSONObject3.put(GeoFence.BUNDLE_KEY_FENCE, str);
        jSONObject3.put(AiChannelData.channel_writing, jOptLong);
        jSONObject3.put("7", str2);
        jSONObject3.put("8", str3);
        jSONObject3.put(AiChannelData.channel_translation, strOptString2);
        jSONObject3.put("10", strOptString);
        C4535a c4535aM12132a2 = C4535a.m12132a(context2);
        jSONObject3.put("11", c4535aM12132a2.m12198o());
        jSONObject3.put(AiChannelData.channel_text_to_image, c4535aM12132a2.m12205t());
        jSONObject3.put(AiChannelData.channel_ppt, 0);
        jSONObject3.put("14", C4524a.m12068a("ws"));
        jSONObject3.put("20", C4540c.m12263j(context2));
        jSONObject3.put("21", C4540c.m12257d(context2));
        jSONObject3.put("22", C4540c.m12261h(context2));
        strM12203r = c4535aM12132a2.m12203r();
        if (TextUtils.isEmpty(strM12203r)) {
            try {
                strM12203r = C4845a.m13691c(context2);
                if (TextUtils.isEmpty(strM12203r)) {
                    strM12203r = str4;
                }
                c4535aM12132a2.m12185j(strM12203r);
            } catch (Throwable unused) {
            }
        }
        jSONObject3.put("23", strM12203r);
        jSONObject3.put("25", C4528a.m12089b(context2));
        jSONObject3.put("26", C4528a.m12088a(context2));
        jSONObject3.put("27", C4528a.m12090c(context2));
        jSONObject3.put("28", EngineImpl.getInstance(context2).getNui());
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
    public static int m12214a(Context context) {
        try {
            String strM12234e = m12234e(context);
            if (TextUtils.isEmpty(f12628c)) {
                f12628c = m12216a(Process.myPid());
            }
            if (TextUtils.isEmpty(f12628c)) {
                return 0;
            }
            return !TextUtils.isEmpty(strM12234e) ? strM12234e.equals(f12628c) ? 1 : 2 : context.getPackageName().equals(f12628c) ? 3 : 4;
        } catch (Throwable th) {
            m12229a(th);
            return 0;
        }
    }

    /* renamed from: a */
    public static String m12216a(int i9) {
        String processName;
        String strM12218a = null;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                processName = Application.getProcessName();
                try {
                    if (!TextUtils.isEmpty(processName)) {
                        C4510a.m12010b("getProcessName return by P+:" + processName);
                        return processName.trim();
                    }
                } catch (Throwable th) {
                    th = th;
                    strM12218a = processName;
                    m12229a(th);
                    return strM12218a;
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
                    C4510a.m12010b("getProcessName return by reflect:" + processName);
                    return processName.trim();
                }
            } catch (Throwable th2) {
                m12229a(th2);
            }
            strM12218a = m12218a(String.format("/proc/%d/cmdline", Integer.valueOf(i9)));
            if (!TextUtils.isEmpty(strM12218a)) {
                C4510a.m12010b("getProcessName return by cmdline:" + strM12218a);
                return strM12218a.trim();
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return strM12218a;
    }

    /* renamed from: a */
    public static String m12218a(String str) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                String strM12217a = m12217a(fileInputStream);
                try {
                    fileInputStream.close();
                    return strM12217a;
                } catch (Throwable th) {
                    m12229a(th);
                    return strM12217a;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    m12229a(th);
                    return null;
                } finally {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th3) {
                            m12229a(th3);
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    /* renamed from: a */
    public static String m12217a(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        boolean z9 = true;
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                if (z9) {
                    z9 = false;
                } else {
                    sb.append('\n');
                }
                sb.append(line);
            } else {
                return sb.toString();
            }
        }
    }
}
