package com.baidu.mshield.p169x0.p171d;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p155b.p156a.C5031d;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p160e.C5041a;
import com.baidu.mshield.p155b.p160e.C5042b;
import com.baidu.mshield.p155b.p160e.C5043c;
import com.baidu.mshield.p155b.p161f.C5044a;
import com.baidu.mshield.p155b.p161f.C5047d;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.mshield.p162rp.Report;
import com.baidu.mshield.p169x0.C5073a;
import com.baidu.mshield.p169x0.EngineImpl;
import com.baidu.mshield.p169x0.p171d.p172h.AbstractC5086b;
import com.baidu.mshield.p169x0.p171d.p172h.C5088d;
import com.baidu.mshield.p169x0.p173e.C5089a;
import com.baidu.mshield.p169x0.p173e.InterfaceC5090b;
import com.baidu.mshield.p169x0.p177i.C5097c;
import com.baidu.mshield.p169x0.p180l.C5100a;
import com.baidu.mshield.p169x0.p180l.C5101b;
import com.baidu.mshield.p169x0.p180l.C5102c;
import com.baidu.mshield.p181x6.p186f.C5124e;
import com.baidu.mshield.p181x6.p186f.C5130k;
import com.baidu.mshield.utility.C5066c;
import com.baidu.xclient.gdid.C5371a;
import com.bumptech.glide.manager.C5552f;
import com.chaoxing.mobile.chat.util.C10018h0;
import com.tencent.connect.common.Constants;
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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.d.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5081d {

    /* renamed from: a */
    public static String f14393a = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    /* renamed from: b */
    public static final String[] f14394b = {"L3N5c3RlbS94YmluL3N1", "L3N5c3RlbS9iaW4vc3U", "L3N5c3RlbS94YmluLy5zdQ==", "L3N5c3RlbS9iaW4vLnN1", "L3N5c3RlbS9iaW4vLnN1dg==", "L3N5c3RlbS94YmluLy5zdXY=", "L3N5c3RlbS94YmluL2Jkc3U=", "L3N5c3RlbS9iaW4vYmRzdQ==", "L3N5c3RlbS94YmluL2F1", "L3N5c3RlbS9iaW4vYXU=", "L3N5c3RlbS94YmluL2t1LnN1ZA==", "L3N5c3RlbS9iaW4va3Uuc3Vk", "L3N5c3RlbS9iaW4vLnJncw==", "L3N5c3RlbS94YmluLy5yZ3M=", "L3NiaW4vc3U="};

    /* renamed from: c */
    public static boolean f14395c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.d.d$a */
    public static class a extends AbstractC5086b {

        /* renamed from: b */
        public final /* synthetic */ Context f14396b;

        @Override // com.baidu.mshield.p169x0.p171d.p172h.AbstractC5086b
        /* renamed from: a */
        public void mo15562a() {
            boolean unused = C5081d.f14395c = true;
            C5081d.m15623p(this.f14396b);
            boolean unused2 = C5081d.f14395c = false;
        }

        public a(Context context) {
            this.f14396b = context;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.d.d$b */
    public static class b implements InterfaceC5090b {

        /* renamed from: a */
        public final /* synthetic */ Context f14397a;

        @Override // com.baidu.mshield.p169x0.p173e.InterfaceC5090b
        /* renamed from: a */
        public boolean mo15626a() {
            return true;
        }

        public b(Context context) {
            this.f14397a = context;
        }

        @Override // com.baidu.mshield.p169x0.p173e.InterfaceC5090b
        /* renamed from: a */
        public void mo15625a(String str) {
            try {
                if (str.contains("mshield")) {
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("0", "mshield");
                    jSONObject.put("1", str.replaceAll("\t", ";").replaceAll("\n", ";"));
                    jSONArray.put(jSONObject);
                    C5081d.m15588a(this.f14397a, new C5080c(), jSONArray, "1003138");
                }
            } catch (Throwable th2) {
                C5081d.m15594a(th2);
            }
        }
    }

    /* renamed from: b */
    public static void m15604b(Context context, JSONArray jSONArray, String str) {
        try {
            C5080c c5080c = new C5080c();
            String str2 = EngineImpl.sAppkey;
            c5080c.f14389c = 0;
            String str3 = C5073a.f14374d;
            String str4 = EngineImpl.sLoadVersion;
            if (jSONArray == null || jSONArray.length() == 0) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("0", Long.toString(System.currentTimeMillis()));
                jSONObject2.put("1", c5080c.f14387a);
                jSONObject2.put("2", c5080c.f14388b);
                jSONObject2.put("3", String.valueOf(m15606c(context)));
                jSONObject2.put("4", c5080c.f14389c);
                jSONObject2.put("5", c5080c.f14390d);
                jSONObject2.put("6", c5080c.f14391e);
                jSONObject2.put("7", c5080c.f14392f);
                jSONObject2.put("8", C5073a.f14374d);
                jSONObject2.put("9", EngineImpl.sLoadVersion);
                jSONObject2.put("10", str);
                jSONObject.put("Common_section", jSONObject2);
                jSONObject.put("Module_section", jSONArray);
                m15603b(context, jSONObject.toString());
            } catch (Throwable th2) {
                m15594a(th2);
            }
        } catch (Throwable th3) {
            m15594a(th3);
        }
    }

    /* renamed from: c */
    public static String m15606c(Context context) {
        try {
            String str = EngineImpl.sAppkey;
            return str != null ? str : "";
        } catch (Throwable th2) {
            m15594a(th2);
            return "";
        }
    }

    /* renamed from: d */
    public static byte[] m15609d() {
        char[] cArr = new char[16];
        try {
            char[] charArray = f14393a.toCharArray();
            for (int i11 = 0; i11 < 16; i11++) {
                int iNextInt = new Random().nextInt(62);
                if (iNextInt >= 0 && iNextInt < charArray.length) {
                    cArr[i11] = charArray[iNextInt];
                }
            }
        } catch (Throwable th2) {
            m15594a(th2);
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
    public static String m15610e() throws IOException {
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
                            } catch (Throwable th2) {
                                th = th2;
                                inputStreamReader = inputStreamReader2;
                                lineNumberReader = lineNumberReader2;
                                try {
                                    m15594a(th);
                                    if (inputStreamReader != null) {
                                        try {
                                            inputStreamReader.close();
                                        } catch (Throwable th3) {
                                            m15594a(th3);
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
                    } catch (Throwable th4) {
                        m15594a(th4);
                    }
                    lineNumberReader2.close();
                    break;
                } catch (Throwable th5) {
                    th = th5;
                    lineNumberReader = null;
                    inputStreamReader = inputStreamReader2;
                }
            } catch (Throwable th6) {
                th = th6;
                lineNumberReader = null;
            }
        } catch (IOException e11) {
            m15594a(e11);
        }
        return strTrim;
    }

    /* renamed from: f */
    public static int m15612f(Context context) {
        try {
            return C5043c.m15323a(context, context.getPackageName(), 0).versionCode;
        } catch (Throwable th2) {
            m15594a(th2);
            return 0;
        }
    }

    /* renamed from: n */
    public static boolean m15621n(Context context) {
        try {
            if (!C5130k.m15989a(context, new String[]{C5552f.f16373b})) {
                return true;
            }
            NetworkInfo networkInfoM15322a = C5042b.m15322a(context);
            if (networkInfoM15322a == null) {
                return false;
            }
            return networkInfoM15322a.isConnected();
        } catch (Throwable th2) {
            m15594a(th2);
            return false;
        }
    }

    /* renamed from: o */
    public static boolean m15622o(Context context) {
        try {
            return C5041a.m15315b(context, "adb_enabled") > 0;
        } catch (Throwable th2) {
            m15594a(th2);
            return false;
        }
    }

    /* renamed from: g */
    public static JSONObject m15614g(Context context) {
        int i11;
        int i12;
        File file;
        JSONObject jSONObject = new JSONObject();
        try {
            i12 = 0;
            for (String str : f14394b) {
                if (new File(new String(Base64.decode(str, 0))).exists()) {
                    jSONObject.put(Integer.toString(i12), "1");
                } else {
                    jSONObject.put(Integer.toString(i12), "0");
                }
                i12++;
            }
            try {
                file = new File(new String(Base64.decode("L3NiaW5fb3JpZw==", 0)));
            } catch (Throwable th2) {
                m15594a(th2);
            }
        } catch (Throwable th3) {
            m15594a(th3);
        }
        if (!file.exists() || !file.isDirectory()) {
            jSONObject.put(Integer.toString(i12), "0");
            return jSONObject;
        }
        jSONObject.put(Integer.toString(i12), "0");
        for (String str2 : file.list()) {
            C5036a.m15291b(str2 + " exits!!");
            if (str2.startsWith(C10018h0.f33502a)) {
                jSONObject.put(Integer.toString(i12), "1");
                return jSONObject;
            }
        }
        return jSONObject;
    }

    /* renamed from: h */
    public static String m15615h(Context context) {
        try {
            File file = new File(context.getFilesDir(), C5073a.f14371a);
            if (!file.exists()) {
                file.mkdirs();
            }
            return file.getAbsolutePath();
        } catch (Throwable th2) {
            m15594a(th2);
            return "";
        }
    }

    /* renamed from: k */
    public static String m15618k(Context context) {
        return "4.2.4";
    }

    /* renamed from: l */
    public static String m15619l(Context context) {
        try {
            return new String(C5047d.m15334a(Base64.decode(C5073a.f14372b, 0), C5044a.m15325a(16)));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: p */
    public static void m15623p(Context context) {
        try {
            C5100a c5100a = new C5100a(context);
            List<C5101b> listM15723e = c5100a.m15723e();
            if (listM15723e == null) {
                return;
            }
            C5036a.m15291b("re_con==" + listM15723e.size());
            for (C5101b c5101b : listM15723e) {
                if (m15595a(context, c5100a.m15703a(), c5101b.f14449b)) {
                    m15590a(context, c5101b);
                }
            }
        } catch (Throwable th2) {
            m15594a(th2);
        }
    }

    /* renamed from: q */
    public static void m15624q(Context context) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        String strM15339a = "";
        C5036a.m15291b("setAliveDate begin");
        try {
            PackageInfo packageInfoM15323a = C5043c.m15323a(context, context.getPackageName(), 16384);
            int i11 = packageInfoM15323a.applicationInfo.flags;
            i = ((i11 & 1) == 1 || (i11 & 128) == 128) ? 1 : 0;
            try {
                strM15339a = C5048e.m15339a(new File(packageInfoM15323a.applicationInfo.sourceDir));
            } catch (Throwable unused) {
            }
        } catch (Throwable th2) {
            m15594a(th2);
        }
        try {
            jSONObject2.put("0", "0");
            jSONObject2.put("15", Integer.toString(i));
            jSONObject2.put("14", m15617j(context));
            jSONObject2.put(Constants.VIA_REPORT_TYPE_START_WAP, m15610e());
            jSONObject2.put(Constants.VIA_REPORT_TYPE_START_GROUP, strM15339a);
            jSONObject2.put("18", m15611e(context));
            jSONObject2.put(Constants.VIA_ACT_TYPE_NINETEEN, m15612f(context));
            jSONObject2.put("990", C5371a.m16974d(context));
            jSONObject2.put("989", m15618k(context));
            jSONObject2.put("993", C5082e.m15627a(context));
            jSONObject2.put("995", C5084g.m15629b(context));
            if (m15596a(context, "plc31", true)) {
                jSONObject2.put("997", m15616i(context));
            }
            jSONObject2.put("998", C5082e.m15628b(context));
            jSONObject2.put("999", TextUtils.isEmpty(C5066c.m15544j(context)) ? C5066c.m15543i(context) : C5066c.m15544j(context));
            jSONObject2.put("981", new C5102c(context).m15744a());
            jSONObject.put("0", new JSONObject().put("1001003", jSONObject2));
            C5036a.m15291b("setAliveDate begin to report" + jSONObject.toString());
            m15607c(context, jSONObject.toString());
        } catch (Throwable th3) {
            m15594a(th3);
        }
    }

    /* renamed from: a */
    public static String m15580a(long j11, String str) {
        if (j11 >= 0) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return new SimpleDateFormat(str).format(new Date(j11));
                }
            } catch (Throwable th2) {
                m15594a(th2);
            }
        }
        return "";
    }

    /* renamed from: c */
    public static void m15607c(Context context, String str) {
        try {
            Report.getInstance(context).m15368w(str);
        } catch (Throwable th2) {
            m15594a(th2);
        }
    }

    /* renamed from: f */
    public static String m15613f() {
        try {
            return new String(C5047d.m15334a(Base64.decode(C5083f.f14399b, 2), C5044a.m15325a(16)));
        } catch (Throwable th2) {
            m15594a(th2);
            return "";
        }
    }

    /* renamed from: i */
    public static String m15616i(Context context) {
        try {
            return C5371a.m16972c(context);
        } catch (Throwable th2) {
            m15594a(th2);
            return "";
        }
    }

    /* renamed from: j */
    public static String m15617j(Context context) {
        try {
            return Long.toString(C5043c.m15323a(context, context.getPackageName(), 0).firstInstallTime);
        } catch (Throwable th2) {
            m15594a(th2);
            return "";
        }
    }

    /* renamed from: m */
    public static void m15620m(Context context) {
        C5089a.m15645a().m15647a(new b(context));
    }

    /* renamed from: c */
    public static String m15605c() {
        try {
            return UUID.randomUUID().toString();
        } catch (Throwable th2) {
            m15594a(th2);
            return "";
        }
    }

    /* renamed from: a */
    public static void m15594a(Throwable th2) {
        C5036a.m15290a(th2);
    }

    /* renamed from: d */
    public static String m15608d(Context context) {
        try {
            String str = EngineImpl.sSecKey;
            return str != null ? str : "";
        } catch (Throwable th2) {
            m15594a(th2);
            return "";
        }
    }

    /* renamed from: a */
    public static void m15592a(Context context, String str, String str2, String str3, String str4, String str5) {
        try {
            Report.getInstance(context).m15363i(str, str2, str3, str4, str5);
        } catch (Throwable th2) {
            m15594a(th2);
        }
    }

    /* renamed from: a */
    public static String m15583a(String str, String str2, long j11) {
        try {
            return C5048e.m15340a(str + j11 + str2);
        } catch (Throwable th2) {
            m15594a(th2);
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m15596a(Context context, String str, boolean z11) {
        try {
            String strM15715c = new C5100a(context).m15715c(str);
            return !TextUtils.isEmpty(strM15715c) ? new JSONObject(strM15715c).optInt("1") == 1 : z11;
        } catch (Throwable th2) {
            m15594a(th2);
            return z11;
        }
    }

    /* renamed from: e */
    public static String m15611e(Context context) {
        return C5031d.m15269a(context);
    }

    /* renamed from: a */
    public static boolean m15597a(Context context, String str, boolean z11, C5100a c5100a) {
        if (c5100a == null) {
            try {
                c5100a = new C5100a(context);
            } catch (Throwable th2) {
                m15594a(th2);
                return z11;
            }
        }
        String strM15715c = c5100a.m15715c(str);
        return !TextUtils.isEmpty(strM15715c) ? new JSONObject(strM15715c).optInt("1") == 1 : z11;
    }

    /* renamed from: b */
    public static void m15603b(Context context, String str) {
        try {
            Report.getInstance(context).m15367sr(str);
        } catch (Throwable th2) {
            m15594a(th2);
        }
    }

    /* renamed from: a */
    public static void m15591a(Context context, String str, C5080c c5080c, C5100a c5100a) {
        if (c5080c == null) {
            return;
        }
        if (c5100a == null) {
            try {
                c5100a = new C5100a(context);
            } catch (Throwable th2) {
                m15594a(th2);
                return;
            }
        }
        String strM15715c = c5100a.m15715c(str);
        if (TextUtils.isEmpty(strM15715c)) {
            return;
        }
        JSONObject jSONObject = new JSONObject(strM15715c);
        c5080c.f14391e = jSONObject.optInt("2");
        c5080c.f14390d = jSONObject.optInt("3");
        c5080c.f14392f = jSONObject.optInt("4");
    }

    /* renamed from: b */
    public static void m15602b(Context context) {
        try {
            synchronized (C5081d.class) {
                try {
                    if (f14395c) {
                        return;
                    }
                    C5088d.m15641b().m15643a(new a(context));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            m15594a(th3);
        }
    }

    /* renamed from: b */
    public static String m15599b() {
        try {
            Calendar calendar = Calendar.getInstance();
            return calendar.get(1) + "" + calendar.get(2) + "" + calendar.get(5);
        } catch (Throwable th2) {
            m15594a(th2);
            return "";
        }
    }

    /* renamed from: a */
    public static void m15593a(Context context, JSONArray jSONArray, String str) {
        try {
            C5080c c5080c = new C5080c();
            String str2 = EngineImpl.sAppkey;
            c5080c.f14389c = 0;
            String str3 = C5073a.f14374d;
            String str4 = EngineImpl.sLoadVersion;
            m15589a(context, c5080c, jSONArray, str, true);
        } catch (Throwable th2) {
            m15594a(th2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject m15601b(Context context, C5101b c5101b, String str) {
        JSONObject jSONObject;
        Throwable th2;
        String str2;
        int i11;
        String str3 = "";
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject = new JSONObject();
            try {
            } catch (Throwable th3) {
                th2 = th3;
                str2 = "";
            }
        } catch (Throwable th4) {
            m15594a(th4);
        }
        if ("1001003".endsWith(c5101b.f14451d)) {
            PackageInfo packageInfoM15323a = C5043c.m15323a(context, context.getPackageName(), 0);
            String strM15339a = C5048e.m15339a(new File(packageInfoM15323a.applicationInfo.sourceDir));
            try {
                str3 = packageInfoM15323a.versionName;
                int i12 = packageInfoM15323a.versionCode;
                str2 = str3;
                str3 = strM15339a;
                i11 = i12;
            } catch (Throwable th5) {
                str2 = str3;
                str3 = strM15339a;
                th2 = th5;
                m15594a(th2);
                i11 = 0;
                jSONObject.put("0", System.currentTimeMillis());
                jSONObject.put("1", "0");
                jSONObject.put("2", "0");
                jSONObject.put("3", m15606c(context));
                jSONObject.put("4", 0);
                jSONObject.put("5", 0);
                jSONObject.put("6", 1);
                jSONObject.put("7", 0);
                jSONObject.put("8", c5101b.f14448a);
                jSONObject.put("9", c5101b.f14450c);
                jSONObject.put("10", c5101b.f14451d);
                JSONObject jSONObject3 = new JSONObject();
                if (!TextUtils.isEmpty(str)) {
                }
                jSONObject2.put("Common_section", jSONObject);
                jSONObject2.put("Module_section", jSONObject3);
                m15578a(context, jSONObject2.toString());
                return jSONObject2;
            }
            jSONObject.put("0", System.currentTimeMillis());
            jSONObject.put("1", "0");
            jSONObject.put("2", "0");
            jSONObject.put("3", m15606c(context));
            jSONObject.put("4", 0);
            jSONObject.put("5", 0);
            jSONObject.put("6", 1);
            jSONObject.put("7", 0);
            jSONObject.put("8", c5101b.f14448a);
            jSONObject.put("9", c5101b.f14450c);
            jSONObject.put("10", c5101b.f14451d);
            JSONObject jSONObject32 = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject4 = new JSONObject(str);
                    if ("1001003".endsWith(c5101b.f14451d)) {
                        C5036a.m15291b("1001003 createInsertAlive");
                        jSONObject4.put("14", m15617j(context));
                        jSONObject4.put(Constants.VIA_REPORT_TYPE_START_WAP, m15610e());
                        jSONObject4.put(Constants.VIA_REPORT_TYPE_START_GROUP, str3);
                        jSONObject4.put("18", str2);
                        jSONObject4.put(Constants.VIA_ACT_TYPE_NINETEEN, i11);
                    }
                    if (m15596a(context, "plc31", false)) {
                        jSONObject4.put("997", m15616i(context));
                    }
                    jSONObject4.put("998", C5082e.m15628b(context));
                    jSONObject4.put("990", C5371a.m16974d(context));
                    jSONObject4.put("989", m15618k(context));
                    jSONObject4.put("999", TextUtils.isEmpty(C5066c.m15544j(context)) ? C5066c.m15543i(context) : C5066c.m15544j(context));
                    jSONObject32 = jSONObject4;
                } catch (Throwable th6) {
                    m15594a(th6);
                }
            }
            jSONObject2.put("Common_section", jSONObject);
            jSONObject2.put("Module_section", jSONObject32);
            m15578a(context, jSONObject2.toString());
            return jSONObject2;
        }
        str2 = "";
        i11 = 0;
        jSONObject.put("0", System.currentTimeMillis());
        jSONObject.put("1", "0");
        jSONObject.put("2", "0");
        jSONObject.put("3", m15606c(context));
        jSONObject.put("4", 0);
        jSONObject.put("5", 0);
        jSONObject.put("6", 1);
        jSONObject.put("7", 0);
        jSONObject.put("8", c5101b.f14448a);
        jSONObject.put("9", c5101b.f14450c);
        jSONObject.put("10", c5101b.f14451d);
        JSONObject jSONObject322 = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
        }
        jSONObject2.put("Common_section", jSONObject);
        jSONObject2.put("Module_section", jSONObject322);
        m15578a(context, jSONObject2.toString());
        return jSONObject2;
    }

    /* renamed from: a */
    public static void m15588a(Context context, C5080c c5080c, JSONArray jSONArray, String str) {
        m15589a(context, c5080c, jSONArray, str, true);
    }

    /* renamed from: a */
    public static void m15589a(Context context, C5080c c5080c, JSONArray jSONArray, String str, boolean z11) {
        if (jSONArray == null || jSONArray.length() == 0 || c5080c == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            int length = jSONArray.length();
            for (int i11 = 0; i11 < length; i11++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i11);
                jSONObject3.put("991", m15616i(context));
                jSONObject3.put("995", C5084g.m15629b(context));
                jSONObject3.put("998", C5082e.m15628b(context));
                jSONObject3.put("989", m15618k(context));
            }
            jSONObject2.put("0", Long.toString(System.currentTimeMillis()));
            jSONObject2.put("1", c5080c.f14387a);
            jSONObject2.put("2", c5080c.f14388b);
            jSONObject2.put("3", String.valueOf(m15606c(context)));
            jSONObject2.put("4", c5080c.f14389c);
            jSONObject2.put("5", c5080c.f14390d);
            jSONObject2.put("6", c5080c.f14391e);
            jSONObject2.put("7", c5080c.f14392f);
            jSONObject2.put("8", C5073a.f14374d);
            jSONObject2.put("9", EngineImpl.sLoadVersion);
            jSONObject2.put("10", str);
            jSONObject.put("Common_section", jSONObject2);
            jSONObject.put("Module_section", jSONArray);
            m15578a(context, jSONObject.toString());
        } catch (Throwable th2) {
            m15594a(th2);
        }
    }

    /* renamed from: a */
    public static int m15578a(Context context, String str) {
        try {
            Report.getInstance(context).m15366s(str);
            return 0;
        } catch (Throwable th2) {
            m15594a(th2);
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b1  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject m15586a(Context context, String str, JSONArray jSONArray) {
        String str2;
        String string = "";
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strM15606c = m15606c(context);
            String str3 = C5073a.f14374d;
            String str4 = EngineImpl.sLoadVersion;
            try {
                str2 = C5043c.m15323a(context, context.getPackageName(), 0).versionName;
                try {
                    string = context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
                } catch (Throwable th2) {
                    th = th2;
                    m15594a(th);
                    jSONObject.put("1", string);
                    jSONObject.put("2", EngineImpl.getInstance(context).getPropertyByType("p"));
                    jSONObject.put("3", str2);
                    jSONObject.put("4", C5066c.m15536b(context));
                    jSONObject.put("5", str);
                    jSONObject.put("6", jCurrentTimeMillis);
                    jSONObject.put("7", " ");
                    jSONObject.put("8", strM15606c);
                    jSONObject.put("9", str3);
                    jSONObject.put("10", str4);
                    jSONObject.put("11", " ");
                    jSONObject.put("12", " ");
                    jSONObject.put("13", " ");
                    jSONObject.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
                    if (m15596a(context, "plc31", false)) {
                    }
                    jSONObject.put("989", m15618k(context));
                    jSONObject.put("module_section", jSONArray);
                    return jSONObject;
                }
            } catch (Throwable th3) {
                th = th3;
                str2 = "";
            }
            jSONObject.put("1", string);
            jSONObject.put("2", EngineImpl.getInstance(context).getPropertyByType("p"));
            jSONObject.put("3", str2);
            jSONObject.put("4", C5066c.m15536b(context));
            jSONObject.put("5", str);
            jSONObject.put("6", jCurrentTimeMillis);
            jSONObject.put("7", " ");
            jSONObject.put("8", strM15606c);
            jSONObject.put("9", str3);
            jSONObject.put("10", str4);
            jSONObject.put("11", " ");
            jSONObject.put("12", " ");
            jSONObject.put("13", " ");
            jSONObject.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
            if (m15596a(context, "plc31", false)) {
                jSONObject.put("997", m15616i(context));
            }
            jSONObject.put("989", m15618k(context));
            jSONObject.put("module_section", jSONArray);
        } catch (Throwable th4) {
            m15594a(th4);
        }
        return jSONObject;
    }

    /* renamed from: b */
    public static String m15600b(String str) {
        try {
            return TextUtils.isEmpty(str) ? "" : Base64.encodeToString(C5047d.m15335b(str.getBytes(), C5044a.m15325a(16)), 0);
        } catch (Throwable th2) {
            m15594a(th2);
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
    public static JSONArray m15584a(Context context, C5101b c5101b, String str) {
        String str2;
        String string;
        int i11;
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM15339a = "";
        try {
            PackageInfo packageInfoM15323a = C5043c.m15323a(context, context.getPackageName(), 0);
            str2 = packageInfoM15323a.versionName;
            try {
                i11 = packageInfoM15323a.versionCode;
                try {
                    string = packageInfoM15323a.applicationInfo.loadLabel(context.getPackageManager()).toString();
                    try {
                        if ("1001003".endsWith(c5101b.f14451d)) {
                            strM15339a = C5048e.m15339a(new File(packageInfoM15323a.applicationInfo.sourceDir));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            m15594a(th);
                            jSONObject2.put("1", string);
                            jSONObject2.put("2", EngineImpl.getInstance(context).getPropertyByType("p"));
                            jSONObject2.put("3", str2);
                            jSONObject2.put("4", C5066c.m15536b(context));
                            jSONObject2.put("5", c5101b.f14451d);
                            jSONObject2.put("6", jCurrentTimeMillis);
                            jSONObject2.put("7", "0");
                            jSONObject2.put("8", m15606c(context));
                            jSONObject2.put("9", c5101b.f14448a);
                            jSONObject2.put("10", c5101b.f14450c);
                            C5100a c5100a = new C5100a(context);
                            jSONObject2.put("11", c5100a.m15714c());
                            jSONObject2.put("12", c5100a.m15737k());
                            jSONObject2.put("13", 1);
                            jSONObject2.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
                            jSONObject2.put("20", C5066c.m15544j(context));
                            jSONObject2.put("21", C5066c.m15543i(context));
                            jSONObject2.put("22", C5082e.m15628b(context));
                            jSONObject2.put("23", m15616i(context));
                            jSONObject2.put(Constants.VIA_REPORT_TYPE_CHAT_VIDEO, C5082e.m15627a(context));
                            jSONObject2.put(Constants.VIA_ACT_TYPE_TWENTY_EIGHT, C5084g.m15629b(context));
                            if ("1003003".endsWith(c5101b.f14451d)) {
                            }
                            jSONObject = new JSONObject();
                            if (!TextUtils.isEmpty(str)) {
                            }
                            if (jSONObject.length() == 0) {
                            }
                        } catch (Throwable th3) {
                            m15594a(th3);
                        }
                        return new JSONArray().put(jSONObject2);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    string = "";
                }
            } catch (Throwable th5) {
                th = th5;
                string = "";
                i11 = 0;
                m15594a(th);
                jSONObject2.put("1", string);
                jSONObject2.put("2", EngineImpl.getInstance(context).getPropertyByType("p"));
                jSONObject2.put("3", str2);
                jSONObject2.put("4", C5066c.m15536b(context));
                jSONObject2.put("5", c5101b.f14451d);
                jSONObject2.put("6", jCurrentTimeMillis);
                jSONObject2.put("7", "0");
                jSONObject2.put("8", m15606c(context));
                jSONObject2.put("9", c5101b.f14448a);
                jSONObject2.put("10", c5101b.f14450c);
                C5100a c5100a2 = new C5100a(context);
                jSONObject2.put("11", c5100a2.m15714c());
                jSONObject2.put("12", c5100a2.m15737k());
                jSONObject2.put("13", 1);
                jSONObject2.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
                jSONObject2.put("20", C5066c.m15544j(context));
                jSONObject2.put("21", C5066c.m15543i(context));
                jSONObject2.put("22", C5082e.m15628b(context));
                jSONObject2.put("23", m15616i(context));
                jSONObject2.put(Constants.VIA_REPORT_TYPE_CHAT_VIDEO, C5082e.m15627a(context));
                jSONObject2.put(Constants.VIA_ACT_TYPE_TWENTY_EIGHT, C5084g.m15629b(context));
                if ("1003003".endsWith(c5101b.f14451d)) {
                }
                jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(str)) {
                }
                if (jSONObject.length() == 0) {
                }
                return new JSONArray().put(jSONObject2);
            }
        } catch (Throwable th6) {
            th = th6;
            str2 = "";
            string = str2;
        }
        jSONObject2.put("1", string);
        jSONObject2.put("2", EngineImpl.getInstance(context).getPropertyByType("p"));
        jSONObject2.put("3", str2);
        jSONObject2.put("4", C5066c.m15536b(context));
        jSONObject2.put("5", c5101b.f14451d);
        jSONObject2.put("6", jCurrentTimeMillis);
        jSONObject2.put("7", "0");
        jSONObject2.put("8", m15606c(context));
        jSONObject2.put("9", c5101b.f14448a);
        jSONObject2.put("10", c5101b.f14450c);
        C5100a c5100a22 = new C5100a(context);
        jSONObject2.put("11", c5100a22.m15714c());
        jSONObject2.put("12", c5100a22.m15737k());
        jSONObject2.put("13", 1);
        jSONObject2.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
        jSONObject2.put("20", C5066c.m15544j(context));
        jSONObject2.put("21", C5066c.m15543i(context));
        jSONObject2.put("22", C5082e.m15628b(context));
        jSONObject2.put("23", m15616i(context));
        jSONObject2.put(Constants.VIA_REPORT_TYPE_CHAT_VIDEO, C5082e.m15627a(context));
        jSONObject2.put(Constants.VIA_ACT_TYPE_TWENTY_EIGHT, C5084g.m15629b(context));
        if ("1003003".endsWith(c5101b.f14451d)) {
            jSONObject2.put("29", "x0");
        }
        jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject3 = new JSONObject(str);
                if ("1001003".endsWith(c5101b.f14451d)) {
                    C5036a.m15291b("1001003 createAlive");
                    jSONObject3.put("14", m15617j(context));
                    jSONObject3.put(Constants.VIA_REPORT_TYPE_START_WAP, m15610e());
                    jSONObject3.put(Constants.VIA_REPORT_TYPE_START_GROUP, strM15339a);
                    jSONObject3.put("18", str2);
                    jSONObject3.put(Constants.VIA_ACT_TYPE_NINETEEN, i11);
                }
                if (m15596a(context, "plc31", false)) {
                    jSONObject3.put("997", m15616i(context));
                }
                jSONObject3.put("998", C5082e.m15628b(context));
                jSONObject3.put("999", TextUtils.isEmpty(C5066c.m15544j(context)) ? C5066c.m15543i(context) : C5066c.m15544j(context));
                jSONObject3.put("990", C5371a.m16974d(context));
                jSONObject3.put("989", m15618k(context));
                jSONObject3.put("985", C5124e.m15951a(context));
                jSONObject3.put("971", C5124e.m15952b(context));
                jSONObject = jSONObject3;
            } catch (Throwable th7) {
                m15594a(th7);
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
    public static boolean m15595a(Context context, String str, String str2) {
        try {
        } catch (Throwable th2) {
            m15594a(th2);
        }
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        if (str2.equals(context.getPackageName()) || str2.equals(C5073a.f14371a)) {
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    if (str2.equals(jSONArray.get(i11))) {
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* renamed from: a */
    public static void m15590a(Context context, C5101b c5101b) {
        try {
            C5100a c5100a = new C5100a(context);
            String strM15719d = c5100a.m15719d(c5101b.f14451d);
            String strM15599b = m15599b();
            if (strM15719d.equals(strM15599b)) {
                return;
            }
            String strM15704a = c5100a.m15704a(c5101b.f14451d);
            if (!new C5097c(context, null).m15687a(m15584a(context, c5101b, strM15704a).toString())) {
                m15601b(context, c5101b, strM15704a);
            }
            c5100a.m15718c(c5101b.f14451d, strM15599b);
        } catch (Throwable th2) {
            m15594a(th2);
        }
    }

    /* renamed from: a */
    public static String m15582a(String str) {
        try {
            return TextUtils.isEmpty(str) ? "" : new String(C5047d.m15334a(Base64.decode(str, 0), C5044a.m15325a(16)));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static String m15581a(Context context, C5100a c5100a, String str, String str2) {
        if (c5100a == null) {
            try {
                c5100a = new C5100a(context);
            } catch (Throwable th2) {
                m15594a(th2);
            }
        }
        String strM15715c = c5100a.m15715c(str);
        if (!TextUtils.isEmpty(strM15715c)) {
            JSONObject jSONObject = new JSONObject(strM15715c).getJSONObject("5");
            if (jSONObject.has(str2)) {
                return jSONObject.optString(str2, "");
            }
        }
        return "";
    }

    /* renamed from: a */
    public static String m15579a() {
        String property = System.getProperty("http.proxyHost");
        return TextUtils.isEmpty(property) ? "" : property;
    }

    /* renamed from: a */
    public static JSONArray m15585a(JSONArray jSONArray, int i11) {
        JSONArray jSONArray2 = new JSONArray();
        try {
            int length = jSONArray.length();
            for (int i12 = 0; i12 < length; i12++) {
                if (i12 != i11) {
                    jSONArray2.put(jSONArray.get(i12));
                }
            }
            return jSONArray2;
        } catch (Throwable th2) {
            m15594a(th2);
            return jSONArray2;
        }
    }
}
