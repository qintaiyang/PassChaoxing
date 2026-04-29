package com.coralline.sea01;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.MediaDrm;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import cn.fly.tools.utils.C3529n;
import com.chaoxing.mobile.chat.util.C10021j;
import com.huawei.hms.android.SystemUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.NetworkInterface;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import p1096xr.C41468i;
import p774n2.C37855k;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import uz.C40592d;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25351s {

    /* renamed from: g */
    public static C25351s f96481g = null;

    /* renamed from: h */
    public static String f96482h = "";

    /* renamed from: i */
    public static String f96483i = "";

    /* renamed from: j */
    public static String f96484j = "";

    /* renamed from: k */
    public static String f96485k = "";

    /* renamed from: l */
    public static String f96486l = "NA";

    /* renamed from: m */
    public static String f96487m = "NA";

    /* renamed from: n */
    public static String f96488n = "";

    /* renamed from: o */
    public static String f96489o = "";

    /* renamed from: p */
    public static String f96490p = "";

    /* renamed from: q */
    public static String f96491q = "";

    /* renamed from: r */
    public static String f96492r = "";

    /* renamed from: s */
    public static final String[] f96493s = {"000000", "00000000", "000000000000000000", C41199a.f149533f, "111111111111111111", "123456", C10021j.f33516a, "0123456789ABCDEF", "NA", "NP"};

    /* renamed from: t */
    public static final String[] f96494t = {"00:11:22:33:", "11:22:33:44", "aa:bb:cc:dd", "00:00:00:00:00", "02:00:00:00:00:00", "6a:aa:6a:aa:6a:6a", "00:02:00:00:00:00", "00:00:00:80:00:00", "10:00:00:00:00:12", "f2:0f:f0:02:f0:22", "32:12:31:23:32:32", "66:00:44:40:06:66", "c0:00:00:00:00:d0", "04:00:00:50:54:04", "NA", "NP"};

    /* renamed from: u */
    public static final String[] f96495u = {"TAS-AL00", "LIO-AL00", "MI 9"};

    /* renamed from: d */
    public Context f96499d;

    /* renamed from: e */
    public JSONObject f96500e;

    /* renamed from: a */
    public int f96496a = 0;

    /* renamed from: b */
    public String f96497b = "";

    /* renamed from: c */
    public final CountDownLatch f96498c = new CountDownLatch(1);

    /* renamed from: f */
    public String f96501f = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.coralline.sea01.s$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ JSONObject f96502a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(JSONObject jSONObject) {
            this.f96502a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String strM103616c = C25351s.this.m103616c();
                C25351s.f96486l = strM103616c;
                if (strM103616c.isEmpty()) {
                    C25351s.f96486l = "NA";
                }
                this.f96502a.put("drmid", C25351s.f96486l);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.coralline.sea01.s$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.coralline.sea01.s$b$a */
        public class a implements InterfaceC25349r0 {
            /* renamed from: a */
            public void m103626a(String str) {
                C25351s.f96487m = str;
                C25351s.this.f96498c.countDown();
            }

            public a() {
            }

            /* renamed from: a */
            public void m103625a(Exception exc) {
                C25351s.f96487m = "NA";
                C25351s.this.f96498c.countDown();
            }
        }

        public b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:112:0x01d0  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x010d  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            InterfaceC25352s0 c25313f1;
            NBSRunnableInstrumentation.preRunMethod(this);
            Context applicationContext = C25351s.this.f96499d;
            a aVar = new a();
            if (applicationContext != null && !(applicationContext instanceof Application)) {
                applicationContext = applicationContext.getApplicationContext();
            }
            InterfaceC25352s0 interfaceC25352s0 = C25358u0.f96520a;
            if (interfaceC25352s0 == null) {
                String str = Build.MANUFACTURER;
                if (!str.equalsIgnoreCase("LENOVO")) {
                    String str2 = Build.BRAND;
                    if (!str2.equalsIgnoreCase("LENOVO") && !str2.equalsIgnoreCase("ZUK") && !str.equalsIgnoreCase("MOTOLORA") && !str2.equalsIgnoreCase("MOTOLORA")) {
                        if (!str.equalsIgnoreCase("MEIZU") && !str2.equalsIgnoreCase("MEIZU") && !Build.DISPLAY.toUpperCase().contains("FLYME")) {
                            if (!str.equalsIgnoreCase("NUBIA") && !str2.equalsIgnoreCase("NUBIA")) {
                                if (!str.equalsIgnoreCase("XIAOMI") && !str2.equalsIgnoreCase("XIAOMI") && !str2.equalsIgnoreCase("REDMI") && TextUtils.isEmpty(C25358u0.m103656a("ro.miui.ui.version.name", "")) && !str.equalsIgnoreCase("BLACKSHARK") && !str2.equalsIgnoreCase("BLACKSHARK")) {
                                    if (!str.equalsIgnoreCase("SAMSUNG") && !str2.equalsIgnoreCase("SAMSUNG")) {
                                        if (!str.equalsIgnoreCase("VIVO") && !str2.equalsIgnoreCase("VIVO") && TextUtils.isEmpty(C25358u0.m103656a("ro.vivo.os.version", ""))) {
                                            if (!str.equalsIgnoreCase("ASUS") && !str2.equalsIgnoreCase("ASUS")) {
                                                if (str2.equalsIgnoreCase(SystemUtils.PRODUCT_HONOR)) {
                                                    c25313f1 = new C25373z0(applicationContext);
                                                    if (!c25313f1.mo103490a()) {
                                                        if (!str.equalsIgnoreCase("HUAWEI") && !str2.equalsIgnoreCase("HUAWEI") && !str2.equalsIgnoreCase(SystemUtils.PRODUCT_HONOR) && TextUtils.isEmpty(C25358u0.m103656a("ro.build.version.emui", ""))) {
                                                            if (!str.equalsIgnoreCase("OPPO") && !str2.equalsIgnoreCase("OPPO") && !str2.equalsIgnoreCase("REALME") && TextUtils.isEmpty(C25358u0.m103656a("ro.build.version.opporom", "")) && !str.equalsIgnoreCase("ONEPLUS") && !str2.equalsIgnoreCase("ONEPLUS")) {
                                                                if (C25358u0.m103656a("ro.odm.manufacturer", "").equalsIgnoreCase("PRIZE")) {
                                                                    c25313f1 = new C25364w0(applicationContext);
                                                                } else if (!TextUtils.isEmpty(C25358u0.m103656a("ro.build.freeme.label", ""))) {
                                                                    c25313f1 = new C25370y0(applicationContext);
                                                                } else {
                                                                    c25313f1 = null;
                                                                }
                                                            } else {
                                                                c25313f1 = new C25329k1(applicationContext);
                                                                if (!c25313f1.mo103490a()) {
                                                                    c25313f1 = new C25326j1(applicationContext);
                                                                }
                                                            }
                                                        } else {
                                                            c25313f1 = new C25301c1(applicationContext);
                                                        }
                                                    }
                                                }
                                            } else {
                                                c25313f1 = new C25361v0(applicationContext);
                                            }
                                        } else {
                                            c25313f1 = new C25335m1(applicationContext);
                                        }
                                    } else {
                                        c25313f1 = new C25332l1(applicationContext);
                                    }
                                } else {
                                    c25313f1 = new C25338n1(applicationContext);
                                }
                            } else {
                                c25313f1 = new C25320h1(applicationContext);
                            }
                        } else {
                            c25313f1 = new C25317g1(applicationContext);
                        }
                    } else {
                        c25313f1 = new C25313f1(applicationContext);
                    }
                    C25358u0.f96520a = c25313f1;
                    if (c25313f1 != null && c25313f1.mo103490a()) {
                        C25291a.m103473a("Manufacturer interface has been found: ").append(C25358u0.f96520a.getClass().getName());
                        interfaceC25352s0 = C25358u0.f96520a;
                    } else {
                        C25358u0.f96520a = new C25367x0();
                        C25291a.m103473a("OAID/AAID was not supported: ").append(C25358u0.f96520a.getClass().getName());
                        interfaceC25352s0 = C25358u0.f96520a;
                        C25358u0.f96520a = interfaceC25352s0;
                    }
                }
            }
            C25291a.m103473a("OAID implements class: ").append(interfaceC25352s0.getClass().getName());
            interfaceC25352s0.mo103489a(aVar);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.s$c */
    public class c implements Comparator<ScanResult> {
        @Override // java.util.Comparator
        public int compare(ScanResult scanResult, ScanResult scanResult2) {
            return Integer.compare(scanResult2.level, scanResult.level);
        }

        public c(C25351s c25351s) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.coralline.sea01.s$d */
    public static class d implements Runnable {

        /* renamed from: a */
        public InputStream f96506a;

        /* renamed from: b */
        public Thread f96507b;

        /* renamed from: c */
        public List<String> f96508c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d(InputStream inputStream, List<String> list) {
            this.f96506a = inputStream;
            this.f96508c = list;
        }

        /* renamed from: a */
        public void m103627a() throws InterruptedException {
            try {
                this.f96507b.join();
            } catch (Exception unused) {
            }
        }

        /* renamed from: b */
        public void m103628b() {
            Thread thread = new Thread(this, "Risk-Thread-StreamConsumer");
            this.f96507b = thread;
            thread.start();
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f96506a));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    List<String> list = this.f96508c;
                    if (list != null) {
                        list.add(line);
                    }
                }
            } catch (Exception unused) {
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static synchronized C25351s m103609a(Context context) {
        try {
            if (f96481g == null) {
                f96481g = new C25351s(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f96481g;
    }

    /* renamed from: b */
    public final String m103614b(String str) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        if (!m103611a(this.f96499d, "android.permission.QUERY_ALL_PACKAGES")) {
            return "NP";
        }
        try {
            packageInfo = this.f96499d.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e11) {
            e11.printStackTrace();
            packageInfo = null;
        }
        return (packageInfo == null || !packageInfo.applicationInfo.sourceDir.contains("==")) ? "NA" : packageInfo.applicationInfo.sourceDir;
    }

    /* renamed from: c */
    public final String m103616c() {
        try {
            return C25354t.m103645b(new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L)).getPropertyByteArray("deviceUniqueId"));
        } catch (Exception unused) {
            return "";
        }
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: d */
    public final String m103618d() {
        String deviceId;
        try {
        } catch (Throwable th2) {
            if (!(th2 instanceof SecurityException)) {
                deviceId = null;
            }
        }
        deviceId = m103611a(this.f96499d, "android.permission.READ_PHONE_STATE") ? ((TelephonyManager) this.f96499d.getSystemService("phone")).getDeviceId() : "N/P";
        return deviceId == null ? "unknown" : deviceId;
    }

    /* renamed from: e */
    public final boolean m103621e(String str) {
        return !TextUtils.isEmpty(str) && str.matches("([A-Fa-f0-9]{2}[:]){5}[A-Fa-f0-9]{2}") && new HashSet(Arrays.asList(str.toLowerCase().split(Constants.COLON_SEPARATOR))).size() > 2;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: f */
    public final String m103622f() {
        String serial = null;
        try {
            if (Build.VERSION.SDK_INT < 26) {
                serial = Build.SERIAL;
            } else if (m103611a(this.f96499d, "android.permission.READ_PHONE_STATE")) {
                serial = Build.getSerial();
            }
            C25337n0.m103575a("getSerial", "getserial complete!", false);
        } catch (Exception unused) {
        }
        return serial == null ? "unknown" : serial;
    }

    /* renamed from: a */
    public final String m103612a() {
        try {
            return Settings.Secure.getString(this.f96499d.getContentResolver(), SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID);
        } catch (Exception unused) {
            return "unknown";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b5, code lost:
    
        r8.f96500e.put("drmid", r1.optString("drmid"));
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized JSONObject m103615b() {
        JSONObject jSONObject;
        String string;
        JSONObject jSONObject2;
        String str;
        String str2;
        String str3;
        JSONObject jSONObject3;
        String str4;
        String str5;
        try {
            JSONObject jSONObject4 = this.f96500e;
            if (jSONObject4 != null) {
                return jSONObject4;
            }
            new JSONObject();
            this.f96500e = new JSONObject();
            JSONObject jSONObject5 = new JSONObject();
            try {
                if (!C25348r.f96470g.f96474c.f96354c) {
                    f96484j = m103618d();
                    f96485k = m103622f();
                    this.f96500e.put("imei", f96484j);
                    this.f96500e.put("serial", f96485k);
                }
                f96482h = m103620e();
                String string2 = "unknown";
                try {
                    string2 = Settings.Secure.getString(this.f96499d.getContentResolver(), SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID);
                } catch (Exception unused) {
                }
                f96483i = string2;
                this.f96500e.put("mac", f96482h);
                this.f96500e.put("imei", f96484j);
                this.f96500e.put("serial", f96485k);
                this.f96500e.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, f96483i);
                f96486l = "NA";
                new Thread(new a(jSONObject5), "Risk-Thread-GetDrmid").start();
                new Thread(new b(), "Risk-Thread-GetOAID").start();
                this.f96498c.await(3000L, TimeUnit.MILLISECONDS);
                this.f96500e.put(C41468i.f150785a, f96487m);
                String strM103624g = m103624g();
                f96488n = strM103624g;
                if (strM103624g.equals("NA") || f96488n.equals("NP")) {
                    jSONObject = this.f96500e;
                    string = f96488n;
                } else {
                    jSONObject = this.f96500e;
                    string = UUID.nameUUIDFromBytes(f96488n.getBytes()).toString();
                }
                jSONObject.put("top3_ssids", string);
                String strM103614b = m103614b("com.tencent.mm");
                f96490p = strM103614b;
                this.f96500e.put("wx_dir", strM103614b);
                String strM103614b2 = m103614b(C37855k.f139782b);
                f96489o = strM103614b2;
                this.f96500e.put("ali_dir", strM103614b2);
                String strM103614b3 = m103614b("com.ss.android.ugc.aweme");
                f96491q = strM103614b3;
                this.f96500e.put("bd_dir", strM103614b3);
                String strM103613a = m103613a("/data/data");
                f96492r = strM103613a;
                if (strM103613a.isEmpty()) {
                    jSONObject2 = this.f96500e;
                    str = "file_id";
                    str2 = "NA";
                } else {
                    jSONObject2 = this.f96500e;
                    str = "file_id";
                    str2 = f96492r;
                }
                jSONObject2.put(str, str2);
                try {
                    Class<?> cls = Class.forName("android.os.SystemProperties");
                    str3 = (String) cls.getMethod(C40592d.f148095f, String.class, String.class).invoke(cls, "sys.bootprotector.firstboottime", "unknown");
                } catch (Exception unused2) {
                    str3 = null;
                }
                if (TextUtils.isEmpty(str3)) {
                    str3 = "";
                }
                this.f96501f = str3;
                if (str3.isEmpty()) {
                    jSONObject3 = this.f96500e;
                    str4 = "boot_time";
                    str5 = "NA";
                } else {
                    jSONObject3 = this.f96500e;
                    str4 = "boot_time";
                    str5 = this.f96501f;
                }
                jSONObject3.put(str4, str5);
                while (true) {
                    if (this.f96496a >= 30) {
                        break;
                    }
                    jSONObject5.toString();
                    if (jSONObject5.toString().contains("drmid")) {
                        break;
                    }
                    this.f96496a++;
                    try {
                        Thread.sleep(100L);
                    } catch (Exception unused3) {
                    }
                }
            } catch (Exception unused4) {
            }
            this.f96500e.toString();
            return this.f96500e;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    public final boolean m103617c(String str) {
        for (String str2 : f96494t) {
            if (str.startsWith(str2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public final boolean m103619d(String str) {
        if (str != null && str.length() > 0 && !str.equals("unknown") && !str.equalsIgnoreCase("N/P")) {
            for (String str2 : f96493s) {
                if (str2.equals(str)) {
                    return false;
                }
            }
            if (new HashSet(Arrays.asList(str.toLowerCase().split(""))).size() < 3) {
                return false;
            }
            StringBuilder sb2 = new StringBuilder(str);
            if (sb2.length() >= 3) {
                int iCharAt = sb2.charAt(1) - sb2.charAt(0);
                for (int i11 = 2; i11 < sb2.length(); i11++) {
                    if (iCharAt == sb2.charAt(i11) - sb2.charAt(i11 - 1)) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(28:0|2|(3:5|(2:157|7)(1:8)|3)|156|9|136|10|(3:144|11|(3:150|12|(2:154|13)))|(2:146|21)|(2:134|25)|(2:152|29)|30|140|31|(4:34|(2:36|(1:161)(4:38|(1:43)(1:42)|(1:45)|(1:163)(2:49|159)))(1:160)|50|32)|158|51|(4:54|(3:166|56|171)(3:165|57|(3:167|59|170)(1:169))|168|52)|164|(5:138|64|(4:67|(3:188|76|(10:184|81|(5:83|84|148|85|197)|196|86|(1:88)|89|(1:91)|92|191))|189|65)|180|63)(1:63)|142|93|(4:96|(3:174|98|179)(3:172|100|(3:175|102|178)(1:177))|176|94)|173|103|(2:(2:106|121)|125)(2:(1:119)(1:118)|(1:121)(1:(1:123)(1:125)))|126|(2:128|129)(1:198)) */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0111 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0085 A[Catch: Exception -> 0x00dc, TryCatch #3 {Exception -> 0x00dc, blocks: (B:31:0x0077, B:32:0x007f, B:34:0x0085, B:36:0x0095, B:38:0x00a5, B:40:0x00b4, B:42:0x00bf, B:45:0x00c7, B:47:0x00cd, B:49:0x00d3), top: B:140:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011b A[Catch: Exception -> 0x010d, TryCatch #2 {Exception -> 0x010d, blocks: (B:64:0x0111, B:65:0x0115, B:67:0x011b, B:71:0x012e, B:76:0x013c, B:78:0x0142, B:81:0x0146, B:83:0x014f, B:74:0x0136), top: B:138:0x0111 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0198 A[Catch: Exception -> 0x01ab, TryCatch #4 {Exception -> 0x01ab, blocks: (B:93:0x0188, B:94:0x0192, B:96:0x0198, B:98:0x01a4, B:100:0x01ad, B:102:0x01b3, B:103:0x01ba, B:110:0x01c8, B:113:0x01d3, B:115:0x01db, B:118:0x01e2, B:123:0x01f7), top: B:142:0x0188 }] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m103620e() throws InterruptedException, IOException {
        Process processStart;
        InputStream inputStream;
        InputStream errorStream;
        boolean z11;
        Enumeration<NetworkInterface> networkInterfaces;
        String strM103623f;
        int i11;
        int i12;
        int iIndexOf;
        for (String str : f96495u) {
            if (Build.MODEL.equals(str)) {
                return "unknown";
            }
        }
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            processStart = new ProcessBuilder(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, "link").start();
        } catch (Exception unused) {
            processStart = null;
            inputStream = null;
        }
        try {
            inputStream = processStart.getInputStream();
            try {
                errorStream = processStart.getErrorStream();
                try {
                    d dVar = new d(inputStream, arrayList);
                    d dVar2 = new d(errorStream, null);
                    dVar.m103628b();
                    dVar2.m103628b();
                    dVar.m103627a();
                    dVar2.m103627a();
                } catch (Exception unused2) {
                }
            } catch (Exception unused3) {
                errorStream = null;
            }
        } catch (Exception unused4) {
            inputStream = null;
            errorStream = inputStream;
            if (processStart != null) {
            }
            if (inputStream != null) {
            }
            if (errorStream != null) {
            }
            Pattern patternCompile = Pattern.compile("(\\d+):\\s+([\\w]+):.*");
            i11 = 0;
            while (i11 < arrayList.size()) {
            }
            z11 = true;
            boolean z12 = true;
            while (r2.hasNext()) {
            }
            if (!z11) {
                try {
                    networkInterfaces = NetworkInterface.getNetworkInterfaces();
                    while (networkInterfaces.hasMoreElements()) {
                    }
                } catch (Exception unused5) {
                }
            }
            String str2 = null;
            String str3 = null;
            while (r2.hasNext()) {
            }
            if (Build.VERSION.SDK_INT < 28) {
            }
            if (!m103621e(strM103623f)) {
            }
        }
        if (processStart != null) {
            try {
                processStart.waitFor();
            } catch (Exception unused6) {
            }
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception unused7) {
            }
        }
        if (errorStream != null) {
            try {
                errorStream.close();
            } catch (Exception unused8) {
            }
        }
        Pattern patternCompile2 = Pattern.compile("(\\d+):\\s+([\\w]+):.*");
        i11 = 0;
        while (i11 < arrayList.size()) {
            Matcher matcher = patternCompile2.matcher((String) arrayList.get(i11));
            if (matcher.find()) {
                matcher.group(1);
                String strGroup = matcher.group(2);
                i11++;
                if (i11 < arrayList.size()) {
                    String str4 = (String) arrayList.get(i11);
                    int iIndexOf2 = str4.indexOf("link/ether ");
                    String strSubstring = (iIndexOf2 < 0 || (iIndexOf = str4.indexOf(" ", (i12 = iIndexOf2 + 11))) <= 0) ? null : str4.substring(i12, iIndexOf);
                    if (strSubstring != null) {
                        strSubstring = strSubstring.trim();
                    }
                    if (strSubstring != null && m103621e(strSubstring)) {
                        map.put(strGroup, strSubstring.trim());
                    }
                }
            }
            i11++;
        }
        z11 = true;
        boolean z122 = true;
        for (String str5 : map.keySet()) {
            if (str5.startsWith("wlan")) {
                z11 = false;
            } else if (str5.startsWith("p2p")) {
                z122 = false;
            }
        }
        if (!z11 || z122) {
            networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                String name = networkInterfaceNextElement.getName();
                if (!TextUtils.isEmpty(name) && ((z11 && name.startsWith("wlan")) || (z122 && name.startsWith("p2p")))) {
                    byte[] hardwareAddress = networkInterfaceNextElement.getHardwareAddress();
                    if (hardwareAddress != null && hardwareAddress.length != 0) {
                        StringBuilder sb2 = new StringBuilder();
                        for (byte b11 : hardwareAddress) {
                            try {
                                sb2.append(String.format("%02X:", Byte.valueOf(b11)));
                            } catch (Exception unused9) {
                            }
                        }
                        if (sb2.length() > 0) {
                            sb2.deleteCharAt(sb2.length() - 1);
                        }
                        String string = sb2.toString();
                        if (m103621e(string)) {
                            map.put(name, string);
                        }
                    }
                }
            }
        }
        String str22 = null;
        String str32 = null;
        for (String str6 : map.keySet()) {
            if (str6.startsWith("wlan")) {
                str22 = (String) map.get(str6);
            } else if (str6.startsWith("p2p")) {
                str32 = (String) map.get(str6);
            }
        }
        if (Build.VERSION.SDK_INT < 28) {
            strM103623f = (str22 == null || str32 == null || str22.length() != str32.length() || str22.length() < 8 || str32.length() < 8) ? false : str22.substring(3).equals(str32.substring(3)) ? str22 : str32 != null ? m103623f(str32) : null;
        } else if (str22 != null) {
        }
        return !m103621e(strM103623f) ? strM103623f.toLowerCase() : "unknown";
    }

    /* renamed from: f */
    public final String m103623f(String str) throws NumberFormatException {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
            int i11 = Integer.parseInt(strArrSplit[0], 16);
            if (i11 < 2) {
                return null;
            }
            strArrSplit[0] = String.format("%02X", Integer.valueOf(i11 - 2));
            for (String str2 : strArrSplit) {
                stringBuffer.append(str2);
                stringBuffer.append(':');
            }
            if (stringBuffer.length() > 0) {
                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
            }
            return stringBuffer.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: g */
    public final String m103624g() {
        List<ScanResult> scanResults;
        StringBuilder sb2;
        if (!m103611a(this.f96499d, "android.permission.ACCESS_FINE_LOCATION")) {
            return "NP";
        }
        WifiManager wifiManager = (WifiManager) this.f96499d.getSystemService("wifi");
        if (!wifiManager.isWifiEnabled() || (scanResults = wifiManager.getScanResults()) == null || scanResults.isEmpty()) {
            return "NA";
        }
        Collections.sort(scanResults, new c(this));
        String string = "";
        for (int i11 = 0; i11 < 3 && i11 < scanResults.size(); i11++) {
            String str = scanResults.get(i11).SSID;
            if (str != null && !str.isEmpty()) {
                if (1 == str.compareTo(string)) {
                    sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append(string);
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(string);
                    sb2.append(str);
                }
                string = sb2.toString();
            }
        }
        return string.isEmpty() ? "NA" : string;
    }

    public C25351s(Context context) {
        this.f96499d = context;
    }

    /* renamed from: a */
    public final String m103613a(String str) throws IOException {
        if (Build.VERSION.SDK_INT <= 26) {
            return "";
        }
        try {
            BasicFileAttributes attributes = Files.readAttributes(Paths.get(str, new String[0]), (Class<BasicFileAttributes>) C3529n.m8336a(), new LinkOption[0]);
            return str + String.valueOf(attributes.creationTime().toMillis()) + String.valueOf(attributes.lastModifiedTime().toMillis()) + String.valueOf(attributes.lastAccessTime().toMillis());
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static boolean m103611a(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }
}
