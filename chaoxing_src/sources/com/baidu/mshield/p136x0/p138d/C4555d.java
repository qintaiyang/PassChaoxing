package com.baidu.mshield.p136x0.p138d;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.geofence.GeoFence;
import com.baidu.mshield.p122b.p123a.C4505d;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p127e.C4515a;
import com.baidu.mshield.p122b.p127e.C4516b;
import com.baidu.mshield.p122b.p127e.C4517c;
import com.baidu.mshield.p122b.p128f.C4518a;
import com.baidu.mshield.p122b.p128f.C4521d;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.mshield.p129rp.Report;
import com.baidu.mshield.p136x0.C4547a;
import com.baidu.mshield.p136x0.EngineImpl;
import com.baidu.mshield.p136x0.p138d.p139h.AbstractC4560b;
import com.baidu.mshield.p136x0.p138d.p139h.C4562d;
import com.baidu.mshield.p136x0.p140e.C4563a;
import com.baidu.mshield.p136x0.p140e.InterfaceC4564b;
import com.baidu.mshield.p136x0.p144i.C4571c;
import com.baidu.mshield.p136x0.p147l.C4574a;
import com.baidu.mshield.p136x0.p147l.C4575b;
import com.baidu.mshield.p136x0.p147l.C4576c;
import com.baidu.mshield.p148x6.p153f.C4598e;
import com.baidu.mshield.p148x6.p153f.C4604k;
import com.baidu.mshield.utility.C4540c;
import com.baidu.xclient.gdid.C4845a;
import com.bumptech.glide.manager.C5026f;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.d.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4555d {

    /* renamed from: a */
    public static String f12666a = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    /* renamed from: b */
    public static final String[] f12667b = {"L3N5c3RlbS94YmluL3N1", "L3N5c3RlbS9iaW4vc3U", "L3N5c3RlbS94YmluLy5zdQ==", "L3N5c3RlbS9iaW4vLnN1", "L3N5c3RlbS9iaW4vLnN1dg==", "L3N5c3RlbS94YmluLy5zdXY=", "L3N5c3RlbS94YmluL2Jkc3U=", "L3N5c3RlbS9iaW4vYmRzdQ==", "L3N5c3RlbS94YmluL2F1", "L3N5c3RlbS9iaW4vYXU=", "L3N5c3RlbS94YmluL2t1LnN1ZA==", "L3N5c3RlbS9iaW4va3Uuc3Vk", "L3N5c3RlbS9iaW4vLnJncw==", "L3N5c3RlbS94YmluLy5yZ3M=", "L3NiaW4vc3U="};

    /* renamed from: c */
    public static boolean f12668c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.d.d$a */
    public static class a extends AbstractC4560b {

        /* renamed from: b */
        public final /* synthetic */ Context f12669b;

        @Override // com.baidu.mshield.p136x0.p138d.p139h.AbstractC4560b
        /* renamed from: a */
        public void mo12281a() {
            boolean unused = C4555d.f12668c = true;
            C4555d.m12342p(this.f12669b);
            boolean unused2 = C4555d.f12668c = false;
        }

        public a(Context context) {
            this.f12669b = context;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.d.d$b */
    public static class b implements InterfaceC4564b {

        /* renamed from: a */
        public final /* synthetic */ Context f12670a;

        @Override // com.baidu.mshield.p136x0.p140e.InterfaceC4564b
        /* renamed from: a */
        public boolean mo12345a() {
            return true;
        }

        public b(Context context) {
            this.f12670a = context;
        }

        @Override // com.baidu.mshield.p136x0.p140e.InterfaceC4564b
        /* renamed from: a */
        public void mo12344a(String str) {
            try {
                if (str.contains("mshield")) {
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("0", "mshield");
                    jSONObject.put("1", str.replaceAll("\t", C6273f.f19308b).replaceAll("\n", C6273f.f19308b));
                    jSONArray.put(jSONObject);
                    C4555d.m12307a(this.f12670a, new C4554c(), jSONArray, "1003138");
                }
            } catch (Throwable th) {
                C4555d.m12313a(th);
            }
        }
    }

    /* renamed from: b */
    public static void m12323b(Context context, JSONArray jSONArray, String str) {
        try {
            C4554c c4554c = new C4554c();
            String str2 = EngineImpl.sAppkey;
            c4554c.f12662c = 0;
            String str3 = C4547a.f12647d;
            String str4 = EngineImpl.sLoadVersion;
            if (jSONArray == null || jSONArray.length() == 0) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("0", Long.toString(System.currentTimeMillis()));
                jSONObject2.put("1", c4554c.f12660a);
                jSONObject2.put("2", c4554c.f12661b);
                jSONObject2.put("3", String.valueOf(m12325c(context)));
                jSONObject2.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, c4554c.f12662c);
                jSONObject2.put(GeoFence.BUNDLE_KEY_FENCE, c4554c.f12663d);
                jSONObject2.put(AiChannelData.channel_writing, c4554c.f12664e);
                jSONObject2.put("7", c4554c.f12665f);
                jSONObject2.put("8", C4547a.f12647d);
                jSONObject2.put(AiChannelData.channel_translation, EngineImpl.sLoadVersion);
                jSONObject2.put("10", str);
                jSONObject.put("Common_section", jSONObject2);
                jSONObject.put("Module_section", jSONArray);
                m12322b(context, jSONObject.toString());
            } catch (Throwable th) {
                m12313a(th);
            }
        } catch (Throwable th2) {
            m12313a(th2);
        }
    }

    /* renamed from: c */
    public static String m12325c(Context context) {
        try {
            String str = EngineImpl.sAppkey;
            return str != null ? str : "";
        } catch (Throwable th) {
            m12313a(th);
            return "";
        }
    }

    /* renamed from: d */
    public static byte[] m12328d() {
        char[] cArr = new char[16];
        try {
            char[] charArray = f12666a.toCharArray();
            for (int i9 = 0; i9 < 16; i9++) {
                int iNextInt = new Random().nextInt(62);
                if (iNextInt >= 0 && iNextInt < charArray.length) {
                    cArr[i9] = charArray[iNextInt];
                }
            }
        } catch (Throwable th) {
            m12313a(th);
        }
        return new String(cArr).getBytes();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        r0 = r1.trim();
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0059 -> B:56:0x005c). Please report as a decompilation issue!!! */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m12329e() throws IOException {
        LineNumberReader lineNumberReader;
        String strTrim = "";
        InputStreamReader inputStreamReader = null;
        try {
            try {
                InputStreamReader inputStreamReader2 = new InputStreamReader(Runtime.getRuntime().exec("getprop ro.build.version.security_patch").getInputStream());
                try {
                    LineNumberReader lineNumberReader2 = new LineNumberReader(inputStreamReader2);
                    String line = "";
                    while (true) {
                        if (line != null) {
                            try {
                                line = lineNumberReader2.readLine();
                                if (line != null) {
                                    break;
                                }
                            } catch (Throwable th) {
                                th = th;
                                inputStreamReader = inputStreamReader2;
                                lineNumberReader = lineNumberReader2;
                                try {
                                    m12313a(th);
                                    if (inputStreamReader != null) {
                                        try {
                                            inputStreamReader.close();
                                        } catch (Throwable th2) {
                                            m12313a(th2);
                                        }
                                    }
                                    if (lineNumberReader != null) {
                                        lineNumberReader.close();
                                    }
                                    return strTrim;
                                } finally {
                                }
                            }
                        }
                    }
                    try {
                        inputStreamReader2.close();
                    } catch (Throwable th3) {
                        m12313a(th3);
                    }
                    lineNumberReader2.close();
                    break;
                } catch (Throwable th4) {
                    th = th4;
                    lineNumberReader = null;
                    inputStreamReader = inputStreamReader2;
                }
            } catch (Throwable th5) {
                th = th5;
                lineNumberReader = null;
            }
        } catch (IOException e10) {
            m12313a(e10);
        }
        return strTrim;
    }

    /* renamed from: f */
    public static int m12331f(Context context) {
        try {
            return C4517c.m12042a(context, context.getPackageName(), 0).versionCode;
        } catch (Throwable th) {
            m12313a(th);
            return 0;
        }
    }

    /* renamed from: n */
    public static boolean m12340n(Context context) {
        try {
            if (!C4604k.m12708a(context, new String[]{C5026f.f14646b})) {
                return true;
            }
            NetworkInfo networkInfoM12041a = C4516b.m12041a(context);
            if (networkInfoM12041a == null) {
                return false;
            }
            return networkInfoM12041a.isConnected();
        } catch (Throwable th) {
            m12313a(th);
            return false;
        }
    }

    /* renamed from: o */
    public static boolean m12341o(Context context) {
        try {
            return C4515a.m12034b(context, "adb_enabled") > 0;
        } catch (Throwable th) {
            m12313a(th);
            return false;
        }
    }

    /* renamed from: g */
    public static JSONObject m12333g(Context context) {
        int i9;
        int i10;
        File file;
        JSONObject jSONObject = new JSONObject();
        try {
            i10 = 0;
            for (String str : f12667b) {
                if (new File(new String(Base64.decode(str, 0))).exists()) {
                    jSONObject.put(Integer.toString(i10), "1");
                } else {
                    jSONObject.put(Integer.toString(i10), "0");
                }
                i10++;
            }
            try {
                file = new File(new String(Base64.decode("L3NiaW5fb3JpZw==", 0)));
            } catch (Throwable th) {
                m12313a(th);
            }
        } catch (Throwable th2) {
            m12313a(th2);
        }
        if (!file.exists() || !file.isDirectory()) {
            jSONObject.put(Integer.toString(i10), "0");
            return jSONObject;
        }
        jSONObject.put(Integer.toString(i10), "0");
        for (String str2 : file.list()) {
            C4510a.m12010b(str2 + " exits!!");
            if (str2.startsWith("su")) {
                jSONObject.put(Integer.toString(i10), "1");
                return jSONObject;
            }
        }
        return jSONObject;
    }

    /* renamed from: h */
    public static String m12334h(Context context) {
        try {
            File file = new File(context.getFilesDir(), C4547a.f12644a);
            if (!file.exists()) {
                file.mkdirs();
            }
            return file.getAbsolutePath();
        } catch (Throwable th) {
            m12313a(th);
            return "";
        }
    }

    /* renamed from: k */
    public static String m12337k(Context context) {
        return "4.2.4";
    }

    /* renamed from: l */
    public static String m12338l(Context context) {
        try {
            return new String(C4521d.m12053a(Base64.decode(C4547a.f12645b, 0), C4518a.m12044a(16)));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: p */
    public static void m12342p(Context context) {
        try {
            C4574a c4574a = new C4574a(context);
            List<C4575b> listM12442e = c4574a.m12442e();
            if (listM12442e == null) {
                return;
            }
            C4510a.m12010b("re_con==" + listM12442e.size());
            for (C4575b c4575b : listM12442e) {
                if (m12314a(context, c4574a.m12422a(), c4575b.f12722b)) {
                    m12309a(context, c4575b);
                }
            }
        } catch (Throwable th) {
            m12313a(th);
        }
    }

    /* renamed from: q */
    public static void m12343q(Context context) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        String strM12058a = "";
        C4510a.m12010b("setAliveDate begin");
        try {
            PackageInfo packageInfoM12042a = C4517c.m12042a(context, context.getPackageName(), 16384);
            int i9 = packageInfoM12042a.applicationInfo.flags;
            i = ((i9 & 1) == 1 || (i9 & 128) == 128) ? 1 : 0;
            try {
                strM12058a = C4522e.m12058a(new File(packageInfoM12042a.applicationInfo.sourceDir));
            } catch (Throwable unused) {
            }
        } catch (Throwable th) {
            m12313a(th);
        }
        try {
            jSONObject2.put("0", "0");
            jSONObject2.put("15", Integer.toString(i));
            jSONObject2.put("14", m12336j(context));
            jSONObject2.put("16", m12329e());
            jSONObject2.put("17", strM12058a);
            jSONObject2.put("18", m12330e(context));
            jSONObject2.put("19", m12331f(context));
            jSONObject2.put("990", C4845a.m13693d(context));
            jSONObject2.put("989", m12337k(context));
            jSONObject2.put("993", C4556e.m12346a(context));
            jSONObject2.put("995", C4558g.m12348b(context));
            if (m12315a(context, "plc31", true)) {
                jSONObject2.put("997", m12335i(context));
            }
            jSONObject2.put("998", C4556e.m12347b(context));
            jSONObject2.put("999", TextUtils.isEmpty(C4540c.m12263j(context)) ? C4540c.m12262i(context) : C4540c.m12263j(context));
            jSONObject2.put("981", new C4576c(context).m12463a());
            jSONObject.put("0", new JSONObject().put("1001003", jSONObject2));
            C4510a.m12010b("setAliveDate begin to report" + jSONObject.toString());
            m12326c(context, jSONObject.toString());
        } catch (Throwable th2) {
            m12313a(th2);
        }
    }

    /* renamed from: a */
    public static String m12299a(long j9, String str) {
        if (j9 >= 0) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return new SimpleDateFormat(str).format(new Date(j9));
                }
            } catch (Throwable th) {
                m12313a(th);
            }
        }
        return "";
    }

    /* renamed from: c */
    public static void m12326c(Context context, String str) {
        try {
            Report.getInstance(context).m12087w(str);
        } catch (Throwable th) {
            m12313a(th);
        }
    }

    /* renamed from: f */
    public static String m12332f() {
        try {
            return new String(C4521d.m12053a(Base64.decode(C4557f.f12672b, 2), C4518a.m12044a(16)));
        } catch (Throwable th) {
            m12313a(th);
            return "";
        }
    }

    /* renamed from: i */
    public static String m12335i(Context context) {
        try {
            return C4845a.m13691c(context);
        } catch (Throwable th) {
            m12313a(th);
            return "";
        }
    }

    /* renamed from: j */
    public static String m12336j(Context context) {
        try {
            return Long.toString(C4517c.m12042a(context, context.getPackageName(), 0).firstInstallTime);
        } catch (Throwable th) {
            m12313a(th);
            return "";
        }
    }

    /* renamed from: m */
    public static void m12339m(Context context) {
        C4563a.m12364a().m12366a(new b(context));
    }

    /* renamed from: c */
    public static String m12324c() {
        try {
            return UUID.randomUUID().toString();
        } catch (Throwable th) {
            m12313a(th);
            return "";
        }
    }

    /* renamed from: a */
    public static void m12313a(Throwable th) {
        C4510a.m12009a(th);
    }

    /* renamed from: d */
    public static String m12327d(Context context) {
        try {
            String str = EngineImpl.sSecKey;
            return str != null ? str : "";
        } catch (Throwable th) {
            m12313a(th);
            return "";
        }
    }

    /* renamed from: a */
    public static void m12311a(Context context, String str, String str2, String str3, String str4, String str5) {
        try {
            Report.getInstance(context).m12082i(str, str2, str3, str4, str5);
        } catch (Throwable th) {
            m12313a(th);
        }
    }

    /* renamed from: a */
    public static String m12302a(String str, String str2, long j9) {
        try {
            return C4522e.m12059a(str + j9 + str2);
        } catch (Throwable th) {
            m12313a(th);
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m12315a(Context context, String str, boolean z9) {
        try {
            String strM12434c = new C4574a(context).m12434c(str);
            return !TextUtils.isEmpty(strM12434c) ? new JSONObject(strM12434c).optInt("1") == 1 : z9;
        } catch (Throwable th) {
            m12313a(th);
            return z9;
        }
    }

    /* renamed from: e */
    public static String m12330e(Context context) {
        return C4505d.m11988a(context);
    }

    /* renamed from: a */
    public static boolean m12316a(Context context, String str, boolean z9, C4574a c4574a) {
        if (c4574a == null) {
            try {
                c4574a = new C4574a(context);
            } catch (Throwable th) {
                m12313a(th);
                return z9;
            }
        }
        String strM12434c = c4574a.m12434c(str);
        return !TextUtils.isEmpty(strM12434c) ? new JSONObject(strM12434c).optInt("1") == 1 : z9;
    }

    /* renamed from: b */
    public static void m12322b(Context context, String str) {
        try {
            Report.getInstance(context).m12086sr(str);
        } catch (Throwable th) {
            m12313a(th);
        }
    }

    /* renamed from: a */
    public static void m12310a(Context context, String str, C4554c c4554c, C4574a c4574a) {
        if (c4554c == null) {
            return;
        }
        if (c4574a == null) {
            try {
                c4574a = new C4574a(context);
            } catch (Throwable th) {
                m12313a(th);
                return;
            }
        }
        String strM12434c = c4574a.m12434c(str);
        if (TextUtils.isEmpty(strM12434c)) {
            return;
        }
        JSONObject jSONObject = new JSONObject(strM12434c);
        c4554c.f12664e = jSONObject.optInt("2");
        c4554c.f12663d = jSONObject.optInt("3");
        c4554c.f12665f = jSONObject.optInt(GeoFence.BUNDLE_KEY_LOCERRORCODE);
    }

    /* renamed from: b */
    public static void m12321b(Context context) {
        try {
            synchronized (C4555d.class) {
                try {
                    if (f12668c) {
                        return;
                    }
                    C4562d.m12360b().m12362a(new a(context));
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            m12313a(th2);
        }
    }

    /* renamed from: b */
    public static String m12318b() {
        try {
            Calendar calendar = Calendar.getInstance();
            return calendar.get(1) + "" + calendar.get(2) + "" + calendar.get(5);
        } catch (Throwable th) {
            m12313a(th);
            return "";
        }
    }

    /* renamed from: a */
    public static void m12312a(Context context, JSONArray jSONArray, String str) {
        try {
            C4554c c4554c = new C4554c();
            String str2 = EngineImpl.sAppkey;
            c4554c.f12662c = 0;
            String str3 = C4547a.f12647d;
            String str4 = EngineImpl.sLoadVersion;
            m12308a(context, c4554c, jSONArray, str, true);
        } catch (Throwable th) {
            m12313a(th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject m12320b(Context context, C4575b c4575b, String str) {
        JSONObject jSONObject;
        Throwable th;
        String str2;
        int i9;
        String str3 = "";
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject = new JSONObject();
            try {
            } catch (Throwable th2) {
                th = th2;
                str2 = "";
            }
        } catch (Throwable th3) {
            m12313a(th3);
        }
        if ("1001003".endsWith(c4575b.f12724d)) {
            PackageInfo packageInfoM12042a = C4517c.m12042a(context, context.getPackageName(), 0);
            String strM12058a = C4522e.m12058a(new File(packageInfoM12042a.applicationInfo.sourceDir));
            try {
                str3 = packageInfoM12042a.versionName;
                int i10 = packageInfoM12042a.versionCode;
                str2 = str3;
                str3 = strM12058a;
                i9 = i10;
            } catch (Throwable th4) {
                str2 = str3;
                str3 = strM12058a;
                th = th4;
                m12313a(th);
                i9 = 0;
                jSONObject.put("0", System.currentTimeMillis());
                jSONObject.put("1", "0");
                jSONObject.put("2", "0");
                jSONObject.put("3", m12325c(context));
                jSONObject.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, 0);
                jSONObject.put(GeoFence.BUNDLE_KEY_FENCE, 0);
                jSONObject.put(AiChannelData.channel_writing, 1);
                jSONObject.put("7", 0);
                jSONObject.put("8", c4575b.f12721a);
                jSONObject.put(AiChannelData.channel_translation, c4575b.f12723c);
                jSONObject.put("10", c4575b.f12724d);
                JSONObject jSONObject3 = new JSONObject();
                if (!TextUtils.isEmpty(str)) {
                }
                jSONObject2.put("Common_section", jSONObject);
                jSONObject2.put("Module_section", jSONObject3);
                m12297a(context, jSONObject2.toString());
                return jSONObject2;
            }
            jSONObject.put("0", System.currentTimeMillis());
            jSONObject.put("1", "0");
            jSONObject.put("2", "0");
            jSONObject.put("3", m12325c(context));
            jSONObject.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, 0);
            jSONObject.put(GeoFence.BUNDLE_KEY_FENCE, 0);
            jSONObject.put(AiChannelData.channel_writing, 1);
            jSONObject.put("7", 0);
            jSONObject.put("8", c4575b.f12721a);
            jSONObject.put(AiChannelData.channel_translation, c4575b.f12723c);
            jSONObject.put("10", c4575b.f12724d);
            JSONObject jSONObject32 = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject4 = new JSONObject(str);
                    if ("1001003".endsWith(c4575b.f12724d)) {
                        C4510a.m12010b("1001003 createInsertAlive");
                        jSONObject4.put("14", m12336j(context));
                        jSONObject4.put("16", m12329e());
                        jSONObject4.put("17", str3);
                        jSONObject4.put("18", str2);
                        jSONObject4.put("19", i9);
                    }
                    if (m12315a(context, "plc31", false)) {
                        jSONObject4.put("997", m12335i(context));
                    }
                    jSONObject4.put("998", C4556e.m12347b(context));
                    jSONObject4.put("990", C4845a.m13693d(context));
                    jSONObject4.put("989", m12337k(context));
                    jSONObject4.put("999", TextUtils.isEmpty(C4540c.m12263j(context)) ? C4540c.m12262i(context) : C4540c.m12263j(context));
                    jSONObject32 = jSONObject4;
                } catch (Throwable th5) {
                    m12313a(th5);
                }
            }
            jSONObject2.put("Common_section", jSONObject);
            jSONObject2.put("Module_section", jSONObject32);
            m12297a(context, jSONObject2.toString());
            return jSONObject2;
        }
        str2 = "";
        i9 = 0;
        jSONObject.put("0", System.currentTimeMillis());
        jSONObject.put("1", "0");
        jSONObject.put("2", "0");
        jSONObject.put("3", m12325c(context));
        jSONObject.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, 0);
        jSONObject.put(GeoFence.BUNDLE_KEY_FENCE, 0);
        jSONObject.put(AiChannelData.channel_writing, 1);
        jSONObject.put("7", 0);
        jSONObject.put("8", c4575b.f12721a);
        jSONObject.put(AiChannelData.channel_translation, c4575b.f12723c);
        jSONObject.put("10", c4575b.f12724d);
        JSONObject jSONObject322 = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
        }
        jSONObject2.put("Common_section", jSONObject);
        jSONObject2.put("Module_section", jSONObject322);
        m12297a(context, jSONObject2.toString());
        return jSONObject2;
    }

    /* renamed from: a */
    public static void m12307a(Context context, C4554c c4554c, JSONArray jSONArray, String str) {
        m12308a(context, c4554c, jSONArray, str, true);
    }

    /* renamed from: a */
    public static void m12308a(Context context, C4554c c4554c, JSONArray jSONArray, String str, boolean z9) {
        if (jSONArray == null || jSONArray.length() == 0 || c4554c == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            int length = jSONArray.length();
            for (int i9 = 0; i9 < length; i9++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i9);
                jSONObject3.put("991", m12335i(context));
                jSONObject3.put("995", C4558g.m12348b(context));
                jSONObject3.put("998", C4556e.m12347b(context));
                jSONObject3.put("989", m12337k(context));
            }
            jSONObject2.put("0", Long.toString(System.currentTimeMillis()));
            jSONObject2.put("1", c4554c.f12660a);
            jSONObject2.put("2", c4554c.f12661b);
            jSONObject2.put("3", String.valueOf(m12325c(context)));
            jSONObject2.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, c4554c.f12662c);
            jSONObject2.put(GeoFence.BUNDLE_KEY_FENCE, c4554c.f12663d);
            jSONObject2.put(AiChannelData.channel_writing, c4554c.f12664e);
            jSONObject2.put("7", c4554c.f12665f);
            jSONObject2.put("8", C4547a.f12647d);
            jSONObject2.put(AiChannelData.channel_translation, EngineImpl.sLoadVersion);
            jSONObject2.put("10", str);
            jSONObject.put("Common_section", jSONObject2);
            jSONObject.put("Module_section", jSONArray);
            m12297a(context, jSONObject.toString());
        } catch (Throwable th) {
            m12313a(th);
        }
    }

    /* renamed from: a */
    public static int m12297a(Context context, String str) {
        try {
            Report.getInstance(context).m12085s(str);
            return 0;
        } catch (Throwable th) {
            m12313a(th);
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b1  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject m12305a(Context context, String str, JSONArray jSONArray) {
        String str2;
        String string = "";
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strM12325c = m12325c(context);
            String str3 = C4547a.f12647d;
            String str4 = EngineImpl.sLoadVersion;
            try {
                str2 = C4517c.m12042a(context, context.getPackageName(), 0).versionName;
                try {
                    string = context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
                } catch (Throwable th) {
                    th = th;
                    m12313a(th);
                    jSONObject.put("1", string);
                    jSONObject.put("2", EngineImpl.getInstance(context).getPropertyByType("p"));
                    jSONObject.put("3", str2);
                    jSONObject.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, C4540c.m12255b(context));
                    jSONObject.put(GeoFence.BUNDLE_KEY_FENCE, str);
                    jSONObject.put(AiChannelData.channel_writing, jCurrentTimeMillis);
                    jSONObject.put("7", " ");
                    jSONObject.put("8", strM12325c);
                    jSONObject.put(AiChannelData.channel_translation, str3);
                    jSONObject.put("10", str4);
                    jSONObject.put("11", " ");
                    jSONObject.put(AiChannelData.channel_text_to_image, " ");
                    jSONObject.put(AiChannelData.channel_ppt, " ");
                    jSONObject.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
                    if (m12315a(context, "plc31", false)) {
                    }
                    jSONObject.put("989", m12337k(context));
                    jSONObject.put("module_section", jSONArray);
                    return jSONObject;
                }
            } catch (Throwable th2) {
                th = th2;
                str2 = "";
            }
            jSONObject.put("1", string);
            jSONObject.put("2", EngineImpl.getInstance(context).getPropertyByType("p"));
            jSONObject.put("3", str2);
            jSONObject.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, C4540c.m12255b(context));
            jSONObject.put(GeoFence.BUNDLE_KEY_FENCE, str);
            jSONObject.put(AiChannelData.channel_writing, jCurrentTimeMillis);
            jSONObject.put("7", " ");
            jSONObject.put("8", strM12325c);
            jSONObject.put(AiChannelData.channel_translation, str3);
            jSONObject.put("10", str4);
            jSONObject.put("11", " ");
            jSONObject.put(AiChannelData.channel_text_to_image, " ");
            jSONObject.put(AiChannelData.channel_ppt, " ");
            jSONObject.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
            if (m12315a(context, "plc31", false)) {
                jSONObject.put("997", m12335i(context));
            }
            jSONObject.put("989", m12337k(context));
            jSONObject.put("module_section", jSONArray);
        } catch (Throwable th3) {
            m12313a(th3);
        }
        return jSONObject;
    }

    /* renamed from: b */
    public static String m12319b(String str) {
        try {
            return TextUtils.isEmpty(str) ? "" : Base64.encodeToString(C4521d.m12054b(str.getBytes(), C4518a.m12044a(16)), 0);
        } catch (Throwable th) {
            m12313a(th);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0120 A[Catch: all -> 0x012a, TryCatch #3 {all -> 0x012a, blocks: (B:20:0x0053, B:22:0x005c, B:24:0x0073, B:26:0x007d, B:28:0x0094, B:30:0x009e, B:32:0x00a6, B:34:0x00b3, B:36:0x00bd, B:38:0x00dc, B:40:0x00e6, B:42:0x00f0, B:44:0x00fa, B:46:0x0104, B:48:0x010e, B:50:0x0118, B:52:0x0120, B:55:0x012d, B:84:0x01d4, B:87:0x01dd, B:88:0x01e6, B:83:0x01d1, B:19:0x0050, B:57:0x0138, B:59:0x0145, B:61:0x0155, B:64:0x0171, B:67:0x017d, B:69:0x0187, B:71:0x0198, B:73:0x01a1, B:75:0x01aa, B:77:0x01b4, B:79:0x01be, B:81:0x01c8, B:72:0x019d), top: B:99:0x0050, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01dd A[Catch: all -> 0x012a, TRY_ENTER, TryCatch #3 {all -> 0x012a, blocks: (B:20:0x0053, B:22:0x005c, B:24:0x0073, B:26:0x007d, B:28:0x0094, B:30:0x009e, B:32:0x00a6, B:34:0x00b3, B:36:0x00bd, B:38:0x00dc, B:40:0x00e6, B:42:0x00f0, B:44:0x00fa, B:46:0x0104, B:48:0x010e, B:50:0x0118, B:52:0x0120, B:55:0x012d, B:84:0x01d4, B:87:0x01dd, B:88:0x01e6, B:83:0x01d1, B:19:0x0050, B:57:0x0138, B:59:0x0145, B:61:0x0155, B:64:0x0171, B:67:0x017d, B:69:0x0187, B:71:0x0198, B:73:0x01a1, B:75:0x01aa, B:77:0x01b4, B:79:0x01be, B:81:0x01c8, B:72:0x019d), top: B:99:0x0050, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e6 A[Catch: all -> 0x012a, TRY_LEAVE, TryCatch #3 {all -> 0x012a, blocks: (B:20:0x0053, B:22:0x005c, B:24:0x0073, B:26:0x007d, B:28:0x0094, B:30:0x009e, B:32:0x00a6, B:34:0x00b3, B:36:0x00bd, B:38:0x00dc, B:40:0x00e6, B:42:0x00f0, B:44:0x00fa, B:46:0x0104, B:48:0x010e, B:50:0x0118, B:52:0x0120, B:55:0x012d, B:84:0x01d4, B:87:0x01dd, B:88:0x01e6, B:83:0x01d1, B:19:0x0050, B:57:0x0138, B:59:0x0145, B:61:0x0155, B:64:0x0171, B:67:0x017d, B:69:0x0187, B:71:0x0198, B:73:0x01a1, B:75:0x01aa, B:77:0x01b4, B:79:0x01be, B:81:0x01c8, B:72:0x019d), top: B:99:0x0050, inners: #5 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONArray m12303a(Context context, C4575b c4575b, String str) {
        String str2;
        String string;
        int i9;
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM12058a = "";
        try {
            PackageInfo packageInfoM12042a = C4517c.m12042a(context, context.getPackageName(), 0);
            str2 = packageInfoM12042a.versionName;
            try {
                i9 = packageInfoM12042a.versionCode;
                try {
                    string = packageInfoM12042a.applicationInfo.loadLabel(context.getPackageManager()).toString();
                    try {
                        if ("1001003".endsWith(c4575b.f12724d)) {
                            strM12058a = C4522e.m12058a(new File(packageInfoM12042a.applicationInfo.sourceDir));
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            m12313a(th);
                            jSONObject2.put("1", string);
                            jSONObject2.put("2", EngineImpl.getInstance(context).getPropertyByType("p"));
                            jSONObject2.put("3", str2);
                            jSONObject2.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, C4540c.m12255b(context));
                            jSONObject2.put(GeoFence.BUNDLE_KEY_FENCE, c4575b.f12724d);
                            jSONObject2.put(AiChannelData.channel_writing, jCurrentTimeMillis);
                            jSONObject2.put("7", "0");
                            jSONObject2.put("8", m12325c(context));
                            jSONObject2.put(AiChannelData.channel_translation, c4575b.f12721a);
                            jSONObject2.put("10", c4575b.f12723c);
                            C4574a c4574a = new C4574a(context);
                            jSONObject2.put("11", c4574a.m12433c());
                            jSONObject2.put(AiChannelData.channel_text_to_image, c4574a.m12456k());
                            jSONObject2.put(AiChannelData.channel_ppt, 1);
                            jSONObject2.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
                            jSONObject2.put("20", C4540c.m12263j(context));
                            jSONObject2.put("21", C4540c.m12262i(context));
                            jSONObject2.put("22", C4556e.m12347b(context));
                            jSONObject2.put("23", m12335i(context));
                            jSONObject2.put("26", C4556e.m12346a(context));
                            jSONObject2.put("28", C4558g.m12348b(context));
                            if ("1003003".endsWith(c4575b.f12724d)) {
                            }
                            jSONObject = new JSONObject();
                            if (!TextUtils.isEmpty(str)) {
                            }
                            if (jSONObject.length() == 0) {
                            }
                        } catch (Throwable th2) {
                            m12313a(th2);
                        }
                        return new JSONArray().put(jSONObject2);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    string = "";
                }
            } catch (Throwable th4) {
                th = th4;
                string = "";
                i9 = 0;
                m12313a(th);
                jSONObject2.put("1", string);
                jSONObject2.put("2", EngineImpl.getInstance(context).getPropertyByType("p"));
                jSONObject2.put("3", str2);
                jSONObject2.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, C4540c.m12255b(context));
                jSONObject2.put(GeoFence.BUNDLE_KEY_FENCE, c4575b.f12724d);
                jSONObject2.put(AiChannelData.channel_writing, jCurrentTimeMillis);
                jSONObject2.put("7", "0");
                jSONObject2.put("8", m12325c(context));
                jSONObject2.put(AiChannelData.channel_translation, c4575b.f12721a);
                jSONObject2.put("10", c4575b.f12723c);
                C4574a c4574a2 = new C4574a(context);
                jSONObject2.put("11", c4574a2.m12433c());
                jSONObject2.put(AiChannelData.channel_text_to_image, c4574a2.m12456k());
                jSONObject2.put(AiChannelData.channel_ppt, 1);
                jSONObject2.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
                jSONObject2.put("20", C4540c.m12263j(context));
                jSONObject2.put("21", C4540c.m12262i(context));
                jSONObject2.put("22", C4556e.m12347b(context));
                jSONObject2.put("23", m12335i(context));
                jSONObject2.put("26", C4556e.m12346a(context));
                jSONObject2.put("28", C4558g.m12348b(context));
                if ("1003003".endsWith(c4575b.f12724d)) {
                }
                jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(str)) {
                }
                if (jSONObject.length() == 0) {
                }
                return new JSONArray().put(jSONObject2);
            }
        } catch (Throwable th5) {
            th = th5;
            str2 = "";
            string = str2;
        }
        jSONObject2.put("1", string);
        jSONObject2.put("2", EngineImpl.getInstance(context).getPropertyByType("p"));
        jSONObject2.put("3", str2);
        jSONObject2.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, C4540c.m12255b(context));
        jSONObject2.put(GeoFence.BUNDLE_KEY_FENCE, c4575b.f12724d);
        jSONObject2.put(AiChannelData.channel_writing, jCurrentTimeMillis);
        jSONObject2.put("7", "0");
        jSONObject2.put("8", m12325c(context));
        jSONObject2.put(AiChannelData.channel_translation, c4575b.f12721a);
        jSONObject2.put("10", c4575b.f12723c);
        C4574a c4574a22 = new C4574a(context);
        jSONObject2.put("11", c4574a22.m12433c());
        jSONObject2.put(AiChannelData.channel_text_to_image, c4574a22.m12456k());
        jSONObject2.put(AiChannelData.channel_ppt, 1);
        jSONObject2.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
        jSONObject2.put("20", C4540c.m12263j(context));
        jSONObject2.put("21", C4540c.m12262i(context));
        jSONObject2.put("22", C4556e.m12347b(context));
        jSONObject2.put("23", m12335i(context));
        jSONObject2.put("26", C4556e.m12346a(context));
        jSONObject2.put("28", C4558g.m12348b(context));
        if ("1003003".endsWith(c4575b.f12724d)) {
            jSONObject2.put("29", "x0");
        }
        jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject3 = new JSONObject(str);
                if ("1001003".endsWith(c4575b.f12724d)) {
                    C4510a.m12010b("1001003 createAlive");
                    jSONObject3.put("14", m12336j(context));
                    jSONObject3.put("16", m12329e());
                    jSONObject3.put("17", strM12058a);
                    jSONObject3.put("18", str2);
                    jSONObject3.put("19", i9);
                }
                if (m12315a(context, "plc31", false)) {
                    jSONObject3.put("997", m12335i(context));
                }
                jSONObject3.put("998", C4556e.m12347b(context));
                jSONObject3.put("999", TextUtils.isEmpty(C4540c.m12263j(context)) ? C4540c.m12262i(context) : C4540c.m12263j(context));
                jSONObject3.put("990", C4845a.m13693d(context));
                jSONObject3.put("989", m12337k(context));
                jSONObject3.put("985", C4598e.m12670a(context));
                jSONObject3.put("971", C4598e.m12671b(context));
                jSONObject = jSONObject3;
            } catch (Throwable th6) {
                m12313a(th6);
            }
        }
        if (jSONObject.length() == 0) {
            jSONObject2.put("module_section", new JSONArray());
        } else {
            jSONObject2.put("module_section", new JSONArray().put(jSONObject));
        }
        return new JSONArray().put(jSONObject2);
    }

    /* renamed from: a */
    public static boolean m12314a(Context context, String str, String str2) {
        try {
        } catch (Throwable th) {
            m12313a(th);
        }
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        if (str2.equals(context.getPackageName()) || str2.equals(C4547a.f12644a)) {
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                    if (str2.equals(jSONArray.get(i9))) {
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* renamed from: a */
    public static void m12309a(Context context, C4575b c4575b) {
        try {
            C4574a c4574a = new C4574a(context);
            String strM12438d = c4574a.m12438d(c4575b.f12724d);
            String strM12318b = m12318b();
            if (strM12438d.equals(strM12318b)) {
                return;
            }
            String strM12423a = c4574a.m12423a(c4575b.f12724d);
            if (!new C4571c(context, null).m12406a(m12303a(context, c4575b, strM12423a).toString())) {
                m12320b(context, c4575b, strM12423a);
            }
            c4574a.m12437c(c4575b.f12724d, strM12318b);
        } catch (Throwable th) {
            m12313a(th);
        }
    }

    /* renamed from: a */
    public static String m12301a(String str) {
        try {
            return TextUtils.isEmpty(str) ? "" : new String(C4521d.m12053a(Base64.decode(str, 0), C4518a.m12044a(16)));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static String m12300a(Context context, C4574a c4574a, String str, String str2) {
        if (c4574a == null) {
            try {
                c4574a = new C4574a(context);
            } catch (Throwable th) {
                m12313a(th);
            }
        }
        String strM12434c = c4574a.m12434c(str);
        if (!TextUtils.isEmpty(strM12434c)) {
            JSONObject jSONObject = new JSONObject(strM12434c).getJSONObject(GeoFence.BUNDLE_KEY_FENCE);
            if (jSONObject.has(str2)) {
                return jSONObject.optString(str2, "");
            }
        }
        return "";
    }

    /* renamed from: a */
    public static String m12298a() {
        String property = System.getProperty("http.proxyHost");
        return TextUtils.isEmpty(property) ? "" : property;
    }

    /* renamed from: a */
    public static JSONArray m12304a(JSONArray jSONArray, int i9) {
        JSONArray jSONArray2 = new JSONArray();
        try {
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                if (i10 != i9) {
                    jSONArray2.put(jSONArray.get(i10));
                }
            }
            return jSONArray2;
        } catch (Throwable th) {
            m12313a(th);
            return jSONArray2;
        }
    }
}
