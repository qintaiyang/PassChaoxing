package com.p457uc.crashsdk;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Debug;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StatFs;
import android.os.StrictMode;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.fanzhou.document.SpeechInfo;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.utils.FileUtil;
import com.p457uc.crashsdk.export.LogType;
import com.p457uc.crashsdk.p458a.C30703a;
import com.p457uc.crashsdk.p458a.C30704b;
import com.p457uc.crashsdk.p458a.C30705c;
import com.p457uc.crashsdk.p458a.C30706d;
import com.p457uc.crashsdk.p458a.C30708f;
import com.p457uc.crashsdk.p458a.C30709g;
import com.p457uc.crashsdk.p458a.C30710h;
import com.p457uc.crashsdk.p458a.RunnableC30707e;
import com.umeng.analytics.pro.C30836f;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import java.lang.Thread;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.uc.crashsdk.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30714e implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    static final /* synthetic */ boolean f117564a = true;

    /* renamed from: b */
    private static long f117572b;

    /* renamed from: i */
    private static String f117578i;

    /* renamed from: e */
    private final List<FileInputStream> f117596e = new ArrayList();

    /* renamed from: c */
    private static final AtomicBoolean f117573c = new AtomicBoolean(false);

    /* renamed from: d */
    private static boolean f117574d = false;

    /* renamed from: f */
    private static long f117575f = 0;

    /* renamed from: g */
    private static long f117576g = -1;

    /* renamed from: h */
    private static boolean f117577h = true;

    /* renamed from: j */
    private static String f117579j = "";

    /* renamed from: k */
    private static String f117580k = null;

    /* renamed from: l */
    private static String f117581l = null;

    /* renamed from: m */
    private static String f117582m = null;

    /* renamed from: n */
    private static final Object f117583n = new Object();

    /* renamed from: o */
    private static final ConditionVariable f117584o = new ConditionVariable();

    /* renamed from: p */
    private static final Object f117585p = new Object();

    /* renamed from: q */
    private static final Object f117586q = new Object();

    /* renamed from: r */
    private static final Object f117587r = new Object();

    /* renamed from: s */
    private static final ArrayList<String> f117588s = new ArrayList<>();

    /* renamed from: t */
    private static int f117589t = 0;

    /* renamed from: u */
    private static String f117590u = null;

    /* renamed from: v */
    private static boolean f117591v = false;

    /* renamed from: w */
    private static String f117592w = null;

    /* renamed from: x */
    private static String f117593x = null;

    /* renamed from: y */
    private static final Object f117594y = new Object();

    /* renamed from: z */
    private static final Object f117595z = new Object();

    /* renamed from: A */
    private static Map<String, Integer> f117538A = null;

    /* renamed from: B */
    private static String f117539B = null;

    /* renamed from: C */
    private static int f117540C = -1;

    /* renamed from: D */
    private static int f117541D = -1;

    /* renamed from: E */
    private static int f117542E = -1;

    /* renamed from: F */
    private static int f117543F = -1;

    /* renamed from: G */
    private static int f117544G = -1;

    /* renamed from: H */
    private static int f117545H = -1;

    /* renamed from: I */
    private static int f117546I = -1;

    /* renamed from: J */
    private static String f117547J = "?";

    /* renamed from: K */
    private static boolean f117548K = false;

    /* renamed from: L */
    private static boolean f117549L = false;

    /* renamed from: M */
    private static int f117550M = 0;

    /* renamed from: N */
    private static int f117551N = 0;

    /* renamed from: O */
    private static boolean f117552O = false;

    /* renamed from: P */
    private static RunnableC30707e f117553P = new RunnableC30707e(405);

    /* renamed from: Q */
    private static c f117554Q = new c(0);

    /* renamed from: R */
    private static boolean f117555R = false;

    /* renamed from: S */
    private static final RunnableC30707e f117556S = new RunnableC30707e(412);

    /* renamed from: T */
    private static Thread.UncaughtExceptionHandler f117557T = null;

    /* renamed from: U */
    private static Throwable f117558U = null;

    /* renamed from: V */
    private static boolean f117559V = false;

    /* renamed from: W */
    private static boolean f117560W = false;

    /* renamed from: X */
    private static Runnable f117561X = null;

    /* renamed from: Y */
    private static final Object f117562Y = new Object();

    /* renamed from: Z */
    private static int f117563Z = 101;

    /* renamed from: aa */
    private static Runnable f117565aa = new RunnableC30707e(407);

    /* renamed from: ab */
    private static final Object f117566ab = new Object();

    /* renamed from: ac */
    private static volatile boolean f117567ac = false;

    /* renamed from: ad */
    private static Object f117568ad = new Object();

    /* renamed from: ae */
    private static ParcelFileDescriptor f117569ae = null;

    /* renamed from: af */
    private static boolean f117570af = false;

    /* renamed from: ag */
    private static boolean f117571ag = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.uc.crashsdk.e$a */
    public static class a extends OutputStream {

        /* renamed from: a */
        private final long f117597a;

        /* renamed from: b */
        private final OutputStream f117598b;

        /* renamed from: c */
        private int f117599c = 0;

        /* renamed from: d */
        private int f117600d = 0;

        /* renamed from: e */
        private boolean f117601e = false;

        /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private int m124890a(byte[] bArr, int i11, int i12) throws IOException {
            int i13;
            this.f117600d += i12;
            if (this.f117601e) {
                return 0;
            }
            int iM124933B = C30716g.m124933B();
            if (iM124933B > 0) {
                int i14 = this.f117599c;
                i13 = i14 + i12 > iM124933B ? iM124933B - i14 : i12;
            }
            this.f117599c += i13;
            if (this.f117597a != 0) {
                m124891b(new String(bArr, i11, i13));
            } else {
                this.f117598b.write(bArr, i11, i13);
            }
            if (i13 < i12) {
                this.f117601e = true;
            }
            return i13;
        }

        @Override // java.io.OutputStream
        public final void write(int i11) throws IOException {
            if (C30714e.f117577h && C30714e.m124772O()) {
                C30703a.m124550d("DEBUG", String.format(Locale.US, "%c", Integer.valueOf(i11)));
            }
            if (this.f117597a != 0) {
                m124891b(String.format(Locale.US, "%c", Integer.valueOf(i11)));
            } else {
                this.f117598b.write(i11);
            }
            this.f117599c++;
            this.f117600d++;
        }

        /* renamed from: b */
        private void m124891b(String str) {
            if (C30711b.f117506d) {
                JNIBridge.nativeClientWriteData(this.f117597a, str);
            }
        }

        public a(long j11, OutputStream outputStream) {
            this.f117597a = j11;
            this.f117598b = outputStream;
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i11, int i12) throws IOException {
            if (C30714e.f117577h && C30714e.m124772O()) {
                byte[] bArr2 = new byte[i12];
                System.arraycopy(bArr, i11, bArr2, 0, i12);
                if (i12 != 1 || bArr2[0] != 10) {
                    try {
                        C30703a.m124550d("DEBUG", new String(bArr2));
                    } catch (Throwable unused) {
                    }
                }
            }
            m124890a(bArr, i11, i12);
        }

        /* renamed from: a */
        public final void m124892a() {
            try {
                if (this.f117600d - this.f117599c > 0) {
                    m124893a("\n");
                    m124893a("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
                }
                m124893a(String.format(Locale.US, "Full: %d bytes, write: %d bytes, limit: %d bytes, reject: %d bytes.\n", Integer.valueOf(this.f117600d), Integer.valueOf(this.f117599c), Integer.valueOf(C30716g.m124933B()), Integer.valueOf(this.f117600d - this.f117599c)));
            } catch (Throwable th2) {
                C30709g.m124597a(th2);
            }
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr) throws IOException {
            if (C30714e.f117577h && C30714e.m124772O() && (bArr.length != 1 || bArr[0] != 10)) {
                try {
                    C30703a.m124550d("DEBUG", new String(bArr));
                } catch (Throwable unused) {
                }
            }
            m124890a(bArr, 0, bArr.length);
        }

        /* renamed from: a */
        public final void m124893a(String str) throws IOException {
            if (C30714e.f117577h && C30714e.m124772O()) {
                C30703a.m124550d("DEBUG", str);
            }
            if (this.f117597a != 0) {
                m124891b(str);
            } else {
                this.f117598b.write(str.getBytes("UTF-8"));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.uc.crashsdk.e$b */
    public static class b implements Comparator<File> {
        private b() {
        }

        public /* synthetic */ b(byte b11) {
            this();
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(File file, File file2) {
            File file3 = file;
            File file4 = file2;
            if (file3.lastModified() > file4.lastModified()) {
                return 1;
            }
            return file3.lastModified() < file4.lastModified() ? -1 : 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.uc.crashsdk.e$c */
    public static class c extends BroadcastReceiver {
        private c() {
        }

        public /* synthetic */ c(byte b11) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.intent.action.BATTERY_CHANGED".equals(action)) {
                int unused = C30714e.f117540C = intent.getIntExtra("level", -1);
                int unused2 = C30714e.f117541D = intent.getIntExtra("scale", -1);
                int unused3 = C30714e.f117542E = intent.getIntExtra("voltage", -1);
                int unused4 = C30714e.f117543F = intent.getIntExtra("health", -1);
                int unused5 = C30714e.f117544G = intent.getIntExtra("plugged", -1);
                int unused6 = C30714e.f117545H = intent.getIntExtra("status", -1);
                int unused7 = C30714e.f117546I = intent.getIntExtra("temperature", -1);
                String unused8 = C30714e.f117547J = intent.getStringExtra("technology");
                if (C30714e.m124767J() >= 2) {
                    C30714e.m124768K();
                    C30714e.m124769L();
                    return;
                }
                return;
            }
            if ("android.intent.action.BATTERY_LOW".equals(action) || "android.intent.action.BATTERY_OKAY".equals(action)) {
                boolean unused9 = C30714e.f117548K = "android.intent.action.BATTERY_LOW".equals(action);
                C30714e.m124768K();
            } else if ("android.intent.action.ANR".equals(action)) {
                try {
                    C30714e.m124840d(context);
                } catch (Throwable th2) {
                    C30709g.m124597a(th2);
                }
            }
        }
    }

    /* renamed from: L */
    public static /* synthetic */ int m124769L() {
        f117550M = 0;
        return 0;
    }

    /* renamed from: R */
    private static byte[] m124775R() {
        byte[] bArr = null;
        int i11 = 1024;
        while (bArr == null && i11 > 0) {
            try {
                bArr = new byte[i11];
            } catch (Throwable unused) {
                i11 /= 2;
                if (i11 < 16) {
                    break;
                }
            }
        }
        return bArr;
    }

    /* renamed from: a */
    public static boolean m124806a() {
        if (f117575f == 0) {
            f117575f = 2L;
            if (m124857h(C30711b.m124713b("logs")) == 1) {
                f117575f = 1L;
            }
        }
        return f117575f == 1;
    }

    /* renamed from: b */
    public static long m124817b() {
        if (f117576g == -1) {
            f117576g = m124857h(C30711b.m124713b("local"));
        }
        return f117576g;
    }

    /* renamed from: j */
    private static String m124862j(String str) {
        if (str == null) {
            str = String.valueOf(System.currentTimeMillis()) + new Random().nextInt(65536);
        }
        return String.format(Locale.US, "%s%s_%s_%s_%s_%s_", m124773P(), C30716g.m124952U(), C30716g.m124954W(), m124860i(Build.MODEL), m124860i(Build.VERSION.RELEASE), str);
    }

    /* renamed from: k */
    private static String m124865k(String str) {
        return String.format(Locale.US, "%s%s_%s_%s.log", m124837d(), m124870n(), m124774Q(), str);
    }

    /* renamed from: l */
    private static String m124866l(String str) {
        if (!C30709g.m124607b(str)) {
            return "";
        }
        int iIndexOf = str.indexOf(0);
        if (iIndexOf >= 0) {
            str = str.substring(0, iIndexOf);
        }
        return str.trim();
    }

    /* renamed from: m */
    private static String m124868m(String str) {
        String strM124552a = C30704b.m124552a(str, C30716g.m124996x(), C30716g.m124995w());
        if (!str.equals(strM124552a)) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
        return strM124552a;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean[] m124871n(String str) {
        boolean zM124995w = C30716g.m124995w();
        boolean zM124997y = C30716g.m124997y();
        if (zM124995w || zM124997y) {
            if (str.endsWith(".tmp") || str.contains(".ec")) {
                zM124995w = false;
                zM124997y = false;
            } else {
                int iLastIndexOf = str.lastIndexOf(File.separatorChar);
                if (iLastIndexOf < 0) {
                    iLastIndexOf = 0;
                }
                int i11 = 0;
                do {
                    iLastIndexOf = str.indexOf(95, iLastIndexOf);
                    if (iLastIndexOf >= 0) {
                        i11++;
                        iLastIndexOf++;
                    }
                } while (iLastIndexOf >= 0);
                if (i11 == 8) {
                    String strM124996x = C30716g.m124996x();
                    if (str.endsWith(".log")) {
                        if (C30709g.m124602a(strM124996x) || str.indexOf(".log", str.lastIndexOf(95)) != str.lastIndexOf(".log")) {
                        }
                    } else if (C30709g.m124602a(strM124996x) || !str.endsWith(strM124996x)) {
                    }
                    zM124995w = false;
                }
            }
        }
        return new boolean[]{zM124995w, zM124997y};
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m124873o(String str) {
        char c11;
        boolean z11;
        boolean z12;
        FileWriter fileWriter;
        int i11;
        synchronized (f117587r) {
            try {
                File file = new File(C30716g.m124955X() + "customlog");
                String strM124589a = C30709g.m124589a(file, 1024, false);
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuffer stringBuffer = new StringBuffer();
                if (strM124589a != null) {
                    stringBuffer.append(strM124589a);
                    Matcher matcher = Pattern.compile("([^\\n\\r\\t\\s]+) (\\d+) (\\d+)").matcher(stringBuffer);
                    for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
                        if (str.equals(matcher.group(1))) {
                            long j11 = Long.parseLong(matcher.group(2));
                            c11 = 1;
                            if (jCurrentTimeMillis - j11 < 86400000) {
                                try {
                                    i11 = Integer.parseInt(matcher.group(3));
                                } catch (Exception e11) {
                                    C30709g.m124597a(e11);
                                }
                                int iM124938G = C30716g.m124938G();
                                z12 = iM124938G < 0 && i11 >= iM124938G;
                                stringBuffer.replace(matcher.start(), matcher.end(), String.format(Locale.US, "%s %d %d", str, Long.valueOf(j11), Integer.valueOf(i11 + 1)));
                                z11 = true;
                            } else {
                                j11 = jCurrentTimeMillis;
                            }
                            i11 = 0;
                            int iM124938G2 = C30716g.m124938G();
                            if (iM124938G2 < 0) {
                                stringBuffer.replace(matcher.start(), matcher.end(), String.format(Locale.US, "%s %d %d", str, Long.valueOf(j11), Integer.valueOf(i11 + 1)));
                                z11 = true;
                            }
                        }
                    }
                    c11 = 1;
                    z11 = false;
                    z12 = false;
                } else {
                    c11 = 1;
                    z11 = false;
                    z12 = false;
                }
                if (!z11) {
                    Locale locale = Locale.US;
                    Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                    Object[] objArr = new Object[2];
                    objArr[0] = str;
                    objArr[c11] = lValueOf;
                    stringBuffer.append(String.format(locale, "%s %d 1\n", objArr));
                }
                FileWriter fileWriter2 = null;
                try {
                    try {
                        fileWriter = new FileWriter(file);
                    } catch (Exception e12) {
                        e = e12;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    String string = stringBuffer.toString();
                    fileWriter.write(string, 0, string.length());
                    C30709g.m124595a(fileWriter);
                } catch (Exception e13) {
                    e = e13;
                    fileWriter2 = fileWriter;
                    C30709g.m124597a(e);
                    C30709g.m124595a(fileWriter2);
                    return z12;
                } catch (Throwable th3) {
                    th = th3;
                    fileWriter2 = fileWriter;
                    C30709g.m124595a(fileWriter2);
                    throw th;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return z12;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b8 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:4:0x0003, B:6:0x0008, B:9:0x001d, B:11:0x0029, B:16:0x0047, B:12:0x0033, B:41:0x00b8, B:53:0x00de, B:60:0x00f9, B:56:0x00e9, B:67:0x0106, B:70:0x0110, B:13:0x0039, B:15:0x0041, B:17:0x004a, B:19:0x0053, B:21:0x005c, B:23:0x0065, B:29:0x0074, B:31:0x007f, B:33:0x008b, B:35:0x0096, B:36:0x00a0, B:38:0x00ab), top: B:74:0x0003 }] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m124875p(String str) {
        boolean z11;
        int iIntValue;
        Integer num;
        synchronized (f117595z) {
            try {
                z11 = false;
                if (f117538A == null) {
                    f117538A = m124877q(C30709g.m124590a(C30711b.m124731l(), "all:1", false));
                }
                if (f117538A.containsKey("all")) {
                    num = f117538A.get("all");
                } else if (f117538A.containsKey(str)) {
                    num = f117538A.get(str);
                } else {
                    boolean z12 = "java".equals(str) || "jni".equals(str) || "anr".equals(str) || LogType.UNEXP_TYPE.equals(str);
                    if (z12 && f117538A.containsKey(CrashHianalyticsData.EVENT_ID_CRASH)) {
                        num = f117538A.get(CrashHianalyticsData.EVENT_ID_CRASH);
                    } else if (!z12 && f117538A.containsKey("nocrash")) {
                        num = f117538A.get("nocrash");
                    } else if (f117538A.containsKey("other")) {
                        num = f117538A.get("other");
                    } else {
                        iIntValue = 1;
                        if (iIntValue != 0) {
                            long j11 = iIntValue;
                            if (j11 < 0) {
                                long j12 = j11 == -2 ? 7L : j11 == -3 ? 15L : j11 == -4 ? 60L : 30L;
                                long jM124525b = C30702a.m124525b();
                                long jCurrentTimeMillis = jM124525b == 0 ? -1L : (System.currentTimeMillis() - jM124525b) / 86400000;
                                j11 = jCurrentTimeMillis <= j12 ? 1L : jCurrentTimeMillis - j12;
                            }
                            if (j11 == 1 || j11 <= 0 || System.currentTimeMillis() % j11 == 0) {
                                z11 = true;
                            }
                        }
                    }
                }
                iIntValue = num.intValue();
                if (iIntValue != 0) {
                }
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: q */
    private static Map<String, Integer> m124877q(String str) {
        HashMap map = new HashMap();
        for (String str2 : str.split("\\|", 30)) {
            String[] strArrSplit = str2.split(Constants.COLON_SEPARATOR, 3);
            if (strArrSplit.length == 2) {
                String strTrim = strArrSplit[0].trim();
                if (!C30709g.m124602a(strTrim)) {
                    int i11 = 1;
                    try {
                        i11 = Integer.parseInt(strArrSplit[1].trim(), 10);
                    } catch (Throwable th2) {
                        C30709g.m124597a(th2);
                    }
                    map.put(strTrim, Integer.valueOf(i11));
                }
            }
        }
        return map;
    }

    /* renamed from: r */
    private static void m124879r(String str) {
        if (C30716g.m124990r()) {
            try {
                m124815ab();
            } catch (Throwable th2) {
                C30709g.m124597a(th2);
            }
            if (str == null || "".equals(str)) {
                return;
            }
            try {
                File file = new File(C30716g.m124957Z());
                if (!file.exists()) {
                    file.mkdirs();
                }
                C30703a.m124545a("crashsdk", "copy log to: " + file);
                C30709g.m124596a(new File(str), file);
            } catch (Throwable th3) {
                C30709g.m124597a(th3);
            }
        }
    }

    /* renamed from: s */
    private static String m124880s(String str) {
        return String.format("$^%s^$", str);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        m124889a(thread, th2, false);
    }

    /* renamed from: B */
    public static void m124759B() {
        if (f117567ac || C30711b.m124684L()) {
            return;
        }
        C30708f.m124584a(1, new RunnableC30707e(408), 1000L);
    }

    /* renamed from: C */
    public static void m124760C() {
        C30708f.m124584a(1, new RunnableC30707e(409), 7000L);
    }

    /* renamed from: E */
    public static ParcelFileDescriptor m124762E() {
        if (!C30711b.f117506d) {
            C30703a.m124550d("crashsdk", "Crash so is not loaded!");
            return null;
        }
        synchronized (f117568ad) {
            try {
                ParcelFileDescriptor parcelFileDescriptor = f117569ae;
                if (parcelFileDescriptor != null) {
                    return parcelFileDescriptor;
                }
                int iCmd = (int) JNIBridge.cmd(14);
                if (iCmd == -1) {
                    return null;
                }
                ParcelFileDescriptor parcelFileDescriptorAdoptFd = ParcelFileDescriptor.adoptFd(iCmd);
                f117569ae = parcelFileDescriptorAdoptFd;
                f117570af = true;
                return parcelFileDescriptorAdoptFd;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: F */
    public static boolean m124763F() {
        return f117571ag;
    }

    /* renamed from: J */
    public static /* synthetic */ int m124767J() {
        int i11 = f117550M + 1;
        f117550M = i11;
        return i11;
    }

    /* renamed from: K */
    public static /* synthetic */ void m124768K() {
        StringBuilder sbM124782Y;
        if (C30711b.f117506d && (sbM124782Y = m124782Y()) != null) {
            JNIBridge.set(125, sbM124782Y.toString());
        }
        f117549L = true;
        m124783Z();
    }

    /* renamed from: N */
    private void m124771N() {
        Iterator<FileInputStream> it = this.f117596e.iterator();
        while (it.hasNext()) {
            C30709g.m124595a(it.next());
        }
        this.f117596e.clear();
    }

    /* renamed from: P */
    private static String m124773P() {
        return C30716g.m124977e() + "_";
    }

    /* renamed from: T */
    private static void m124777T() {
        String strTrim;
        BufferedReader bufferedReader;
        Throwable th2;
        FileReader fileReader;
        String strTrim2 = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        try {
            strTrim = Build.HARDWARE;
        } catch (Throwable th3) {
            C30709g.m124597a(th3);
            strTrim = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        try {
            fileReader = new FileReader(new File("/proc/cpuinfo"));
            try {
                bufferedReader = new BufferedReader(fileReader, 512);
                int i11 = 0;
                do {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (line.startsWith("Hardware")) {
                            strTrim = line.substring(line.indexOf(Constants.COLON_SEPARATOR) + 1).trim();
                        } else if (line.startsWith("Processor")) {
                            strTrim2 = line.substring(line.indexOf(Constants.COLON_SEPARATOR) + 1).trim();
                        }
                        i11++;
                    } catch (Throwable th4) {
                        th2 = th4;
                        try {
                            C30709g.m124597a(th2);
                            C30709g.m124595a(fileReader);
                            C30709g.m124595a(bufferedReader);
                            f117580k = strTrim;
                            f117581l = strTrim2;
                        } catch (Throwable th5) {
                            C30709g.m124595a(fileReader);
                            C30709g.m124595a(bufferedReader);
                            throw th5;
                        }
                    }
                } while (i11 < 2);
                C30709g.m124595a(fileReader);
            } catch (Throwable th6) {
                bufferedReader = null;
                th2 = th6;
            }
        } catch (Throwable th7) {
            bufferedReader = null;
            th2 = th7;
            fileReader = null;
        }
        C30709g.m124595a(bufferedReader);
        f117580k = strTrim;
        f117581l = strTrim2;
    }

    /* renamed from: U */
    private static String m124778U() {
        return C30716g.m124955X() + "bytes";
    }

    /* renamed from: V */
    private static boolean m124779V() {
        return Build.VERSION.SDK_INT < 29;
    }

    /* renamed from: W */
    private static void m124780W() {
        if (f117552O || C30711b.m124678F() || C30711b.m124684L()) {
            return;
        }
        JNIBridge.cmd(18);
    }

    /* renamed from: X */
    private static void m124781X() {
        C30708f.m124584a(3, new RunnableC30707e(414), 1000L);
    }

    /* renamed from: Y */
    private static StringBuilder m124782Y() {
        String str;
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("level: ");
            sb2.append(f117540C);
            sb2.append("\n");
            sb2.append("scale: ");
            sb2.append(f117541D);
            sb2.append("\n");
            switch (f117543F) {
                case 1:
                    str = " (Unknown)";
                    break;
                case 2:
                    str = " (Good)";
                    break;
                case 3:
                    str = " (Overheat)";
                    break;
                case 4:
                    str = " (Dead)";
                    break;
                case 5:
                    str = " (Over voltage)";
                    break;
                case 6:
                    str = " (Unspecified failure)";
                    break;
                case 7:
                    str = " (Cold)";
                    break;
                default:
                    str = " (?)";
                    break;
            }
            sb2.append("health: ");
            sb2.append(f117543F);
            sb2.append(str);
            sb2.append("\n");
            int i11 = f117544G;
            String str2 = i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 4 ? " (?)" : " (Wireless)" : " (USB port)" : " (AC charger)" : " (None)";
            sb2.append("pluged: ");
            sb2.append(f117544G);
            sb2.append(str2);
            sb2.append("\n");
            int i12 = f117545H;
            String str3 = i12 != 1 ? i12 != 2 ? i12 != 3 ? i12 != 4 ? i12 != 5 ? " (?)" : " (Full)" : " (Not charging)" : " (Discharging)" : " (Charging)" : " (Unknown)";
            sb2.append("status: ");
            sb2.append(f117545H);
            sb2.append(str3);
            sb2.append("\n");
            sb2.append("voltage: ");
            sb2.append(f117542E);
            sb2.append("\n");
            sb2.append("temperature: ");
            sb2.append(f117546I);
            sb2.append("\n");
            sb2.append("technology: ");
            sb2.append(f117547J);
            sb2.append("\n");
            sb2.append("battery low: ");
            sb2.append(f117548K);
            sb2.append("\n");
            return sb2;
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
            return null;
        }
    }

    /* renamed from: Z */
    private static void m124783Z() {
        if (C30711b.f117505c && f117549L && C30702a.f117388c) {
            f117549L = false;
            if (C30708f.m124586b(f117553P)) {
                return;
            }
            C30708f.m124584a(0, f117553P, C23470c.f86893b);
        }
    }

    /* renamed from: aa */
    private static boolean m124814aa() {
        return C30711b.f117506d && JNIBridge.nativeIsCrashing();
    }

    /* renamed from: d */
    public static String m124837d() {
        String str = f117578i;
        if (str != null) {
            return str;
        }
        String strM124862j = m124862j(null);
        f117578i = strM124862j;
        return strM124862j;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae A[Catch: all -> 0x00d2, TRY_LEAVE, TryCatch #1 {all -> 0x00d2, blocks: (B:35:0x0095, B:37:0x00ae), top: B:64:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e2 A[Catch: all -> 0x0145, TryCatch #2 {all -> 0x0145, blocks: (B:47:0x00dc, B:49:0x00e2, B:51:0x00ea, B:52:0x0110, B:54:0x0116, B:56:0x011e), top: B:66:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0116 A[Catch: all -> 0x0145, TryCatch #2 {all -> 0x0145, blocks: (B:47:0x00dc, B:49:0x00e2, B:51:0x00ea, B:52:0x0110, B:54:0x0116, B:56:0x011e), top: B:66:0x00dc }] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m124844e() {
        String str;
        String str2;
        boolean zM124602a;
        String str3;
        String str4;
        Method declaredMethod;
        if (!C30709g.m124602a(f117579j)) {
            return f117579j;
        }
        String str5 = null;
        try {
            Field declaredField = Build.class.getDeclaredField("SUPPORTED_ABIS");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            if (obj != null && (obj instanceof String[])) {
                String[] strArr = (String[]) obj;
                StringBuilder sb2 = new StringBuilder();
                int length = strArr.length;
                int i11 = 0;
                boolean z11 = true;
                while (i11 < length) {
                    String str6 = strArr[i11];
                    if (!z11) {
                        sb2.append(",");
                    }
                    sb2.append(str6);
                    i11++;
                    z11 = false;
                }
                f117579j = sb2.toString();
            }
        } catch (Throwable unused) {
        }
        if (C30709g.m124602a(f117579j)) {
            try {
                str = Build.CPU_ABI;
                try {
                    str2 = Build.CPU_ABI2;
                } catch (Throwable unused2) {
                    str2 = null;
                    zM124602a = C30709g.m124602a(str);
                    if (!zM124602a) {
                    }
                    if (!C30709g.m124602a(str2)) {
                    }
                    declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod(C40592d.f148095f, String.class, String.class);
                    if (declaredMethod != null) {
                    }
                }
            } catch (Throwable unused3) {
                str = null;
            }
            zM124602a = C30709g.m124602a(str);
            if (!zM124602a) {
                f117579j = str;
            }
            if (!C30709g.m124602a(str2)) {
                if (zM124602a) {
                    f117579j = str2;
                } else {
                    f117579j += ",";
                    f117579j += str2;
                }
            }
        }
        try {
            declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod(C40592d.f148095f, String.class, String.class);
        } catch (Throwable th2) {
            th = th2;
            str3 = null;
        }
        if (declaredMethod != null) {
            str4 = null;
            if (!C30709g.m124602a(str5)) {
                f117579j += ",";
                f117579j += str5;
            }
            if (!C30709g.m124602a(str4)) {
                f117579j += ",";
                f117579j += str4;
            }
            return f117579j;
        }
        declaredMethod.setAccessible(true);
        str3 = (String) declaredMethod.invoke(null, "ro.product.cpu.abi", null);
        try {
            str4 = (String) declaredMethod.invoke(null, "ro.product.cpu.abi2", null);
        } catch (Throwable th3) {
            th = th3;
            C30709g.m124597a(th);
            str4 = null;
            str5 = str3;
            if (!C30709g.m124602a(str5)) {
            }
            if (!C30709g.m124602a(str4)) {
            }
            return f117579j;
        }
        str5 = str3;
        try {
            if (!C30709g.m124602a(str5) && !f117579j.contains(str5)) {
                f117579j += ",";
                f117579j += str5;
            }
            if (!C30709g.m124602a(str4) && !f117579j.contains(str4)) {
                f117579j += ",";
                f117579j += str4;
            }
        } catch (Throwable th4) {
            C30709g.m124597a(th4);
        }
        return f117579j;
    }

    /* renamed from: f */
    public static String m124849f() {
        if (C30709g.m124602a(f117580k)) {
            m124777T();
        }
        return f117580k;
    }

    /* renamed from: h */
    private static long m124857h(String str) {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("getLong", String.class, Long.TYPE);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                return ((Long) declaredMethod.invoke(null, str, 0L)).longValue();
            }
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
        }
        return 0L;
    }

    /* renamed from: i */
    private static String m124860i(String str) {
        try {
            return str.replaceAll("[^0-9a-zA-Z-.]", Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* renamed from: s */
    public static void m124881s() {
        f117557T = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new C30714e());
    }

    /* renamed from: t */
    public static void m124882t() {
        Thread.setDefaultUncaughtExceptionHandler(f117557T);
    }

    /* renamed from: u */
    public static boolean m124883u() {
        return f117573c.get() || m124814aa();
    }

    /* renamed from: v */
    public static Throwable m124884v() {
        return f117558U;
    }

    /* renamed from: y */
    public static void m124887y() {
        if (C30711b.f117505c && C30702a.f117388c && !C30708f.m124586b(f117565aa)) {
            C30708f.m124584a(0, f117565aa, 1000L);
        }
    }

    /* renamed from: z */
    public static boolean m124888z() {
        synchronized (f117562Y) {
            try {
                Runnable runnable = f117561X;
                if (runnable == null || f117560W) {
                    return false;
                }
                C30708f.m124582a(runnable);
                f117561X = null;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C30714e() {
        try {
            m124770M();
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
        }
    }

    /* renamed from: A */
    public static void m124758A() {
        if (!C30716g.m124990r()) {
            return;
        }
        C30708f.m124584a(0, new RunnableC30707e(403), 10000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0011  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m124761D() {
        boolean z11;
        int iM124946O = C30716g.m124946O();
        boolean z12 = false;
        boolean z13 = true;
        if (iM124946O != 0 && iM124946O != 3 && iM124946O != 4) {
            if (iM124946O == 1) {
            }
        } else if (Build.VERSION.SDK_INT <= 25) {
            if (iM124946O == 0) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (iM124946O == 3) {
                if (System.currentTimeMillis() % 10 == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            if (iM124946O == 4) {
                if (System.currentTimeMillis() % 3 != 0) {
                    z13 = false;
                }
            } else {
                z13 = z11;
            }
        }
        if (!z13) {
            C30703a.m124545a("crashsdk", "SIG 3 is disabled by settings");
        }
        boolean zM124684L = C30711b.m124684L();
        if (Looper.getMainLooper() != Looper.myLooper() && z13) {
            C30708f.m124583a(2, new RunnableC30707e(413));
        } else {
            z12 = z13;
        }
        JNIBridge.nativeCmd(7, zM124684L ? 1L : 0L, null, null);
        if (z12) {
            JNIBridge.cmd(8);
        }
    }

    /* renamed from: G */
    public static void m124764G() {
        String strM124956Y = C30716g.m124956Y();
        File file = new File(strM124956Y);
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                C30703a.m124547b("Ucebu can not list folder: " + strM124956Y);
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isFile() && file2.getName().contains("ucebu")) {
                    m124813a(false, false);
                    return;
                }
            }
        }
    }

    /* renamed from: M */
    private void m124770M() {
        int iM124941J = C30716g.m124941J();
        for (int i11 = 0; i11 < iM124941J; i11++) {
            try {
                this.f117596e.add(new FileInputStream("/dev/null"));
            } catch (Exception e11) {
                C30709g.m124597a(e11);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public static boolean m124772O() {
        if (C30716g.m124948Q()) {
            return true;
        }
        return m124806a();
    }

    /* renamed from: Q */
    private static String m124774Q() {
        if (C30711b.m124674B()) {
            return "fg";
        }
        return SpeechInfo.BEGIN;
    }

    /* renamed from: S */
    private static String m124776S() {
        if (C30711b.m124678F() && !f117574d) {
            return "ucebujava";
        }
        return "java";
    }

    /* renamed from: ab */
    private static void m124815ab() {
        int i11;
        boolean z11;
        String strM124957Z = C30716g.m124957Z();
        File file = new File(strM124957Z);
        if (file.isDirectory()) {
            try {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length > 150) {
                    Arrays.sort(fileArrListFiles, new b((byte) 0));
                    int length = fileArrListFiles.length - 150;
                    if (length < 0) {
                        i11 = 0;
                    } else {
                        i11 = length;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int i12 = 0;
                    int i13 = 0;
                    for (int i14 = 0; i14 < fileArrListFiles.length; i14++) {
                        File file2 = fileArrListFiles[i14];
                        if (i14 < i11) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (!z11 && jCurrentTimeMillis - file2.lastModified() >= 432000000) {
                            z11 = true;
                        }
                        if (!z11) {
                            break;
                        }
                        try {
                            file2.delete();
                            i12++;
                            i13 = 0;
                        } catch (Throwable th2) {
                            i13++;
                            C30709g.m124597a(th2);
                        }
                        if (i13 >= 3) {
                            break;
                        }
                    }
                    C30703a.m124544a("Removed " + i12 + " logs in " + strM124957Z);
                }
            } catch (Throwable th3) {
                C30709g.m124597a(th3);
            }
        }
    }

    /* renamed from: c */
    public static void m124831c() {
        f117578i = null;
    }

    /* renamed from: w */
    public static int m124885w() {
        if (C30711b.m124681I() == 5) {
            return f117563Z;
        }
        return 100;
    }

    /* renamed from: x */
    public static void m124886x() {
        boolean z11;
        long jM124988p = C30716g.m124988p();
        if (jM124988p >= 0) {
            if (C30711b.m124681I() == 5) {
                z11 = true;
            } else {
                z11 = false;
            }
            C30708f.m124583a(0, new RunnableC30707e(401));
            if (!z11) {
                return;
            }
            RunnableC30707e runnableC30707e = new RunnableC30707e(402);
            f117561X = runnableC30707e;
            C30708f.m124584a(0, runnableC30707e, jM124988p);
        }
    }

    /* renamed from: b */
    public static boolean m124828b(int i11, Object[] objArr) {
        if (i11 == 451) {
            if (f117564a || objArr != null) {
                return m124810a((String) objArr[0], (d) objArr[1]);
            }
            throw new AssertionError();
        }
        if (i11 != 452) {
            if (f117564a) {
                return false;
            }
            throw new AssertionError();
        }
        if (!f117564a && objArr == null) {
            throw new AssertionError();
        }
        String str = (String) objArr[0];
        d dVar = (d) objArr[1];
        return C30709g.m124601a(new File(str), String.format(Locale.US, "%d %d %d %d", Long.valueOf(dVar.f117602a), Long.valueOf(dVar.f117603b), Integer.valueOf(dVar.f117604c), Integer.valueOf(dVar.f117605d)).getBytes());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m124832c(OutputStream outputStream) {
        int iM124942K;
        if (C30711b.f117506d) {
            String strM124734o = C30711b.m124734o();
            f117577h = false;
            if (1 == JNIBridge.cmd(17, strM124734o)) {
                File file = new File(strM124734o);
                try {
                    byte[] bArrM124615e = C30709g.m124615e(file);
                    if (bArrM124615e != null) {
                        outputStream.write(bArrM124615e);
                    }
                } catch (Throwable th2) {
                    m124803a(th2, outputStream);
                }
                try {
                    file.delete();
                } catch (Throwable th3) {
                    m124803a(th3, outputStream);
                }
                f117577h = true;
                m124798a(outputStream);
            }
            f117577h = true;
            return;
        }
        File[] fileArrListFiles = null;
        try {
            iM124942K = C30716g.m124942K();
            try {
                fileArrListFiles = new File("/proc/self/fd").listFiles();
                if (fileArrListFiles == null) {
                    outputStream.write("[DEBUG] listFiles failed!\n".getBytes("UTF-8"));
                } else {
                    outputStream.write(String.format(Locale.US, "opened file count: %d, write limit: %d.\n", Integer.valueOf(fileArrListFiles.length), Integer.valueOf(iM124942K)).getBytes("UTF-8"));
                }
            } catch (Throwable th4) {
                th = th4;
                m124803a(th, outputStream);
                if (fileArrListFiles != null) {
                }
                m124798a(outputStream);
            }
        } catch (Throwable th5) {
            th = th5;
            iM124942K = 900;
        }
        if (fileArrListFiles != null) {
            try {
                if (fileArrListFiles.length >= iM124942K) {
                    outputStream.write("opened files:\n".getBytes("UTF-8"));
                    StringBuilder sb2 = new StringBuilder();
                    try {
                        for (File file2 : fileArrListFiles) {
                            sb2.append(file2.getName());
                            sb2.append(" -> ");
                            sb2.append(file2.getCanonicalPath());
                            sb2.append("\n");
                        }
                    } catch (Throwable th6) {
                        m124803a(th6, outputStream);
                    }
                    outputStream.write(sb2.toString().getBytes("UTF-8"));
                }
            } catch (Throwable th7) {
                m124803a(th7, outputStream);
            }
        }
        m124798a(outputStream);
    }

    /* renamed from: g */
    public static String m124853g() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("JavaMax:    ");
            sb2.append(Runtime.getRuntime().maxMemory() / 1024);
            sb2.append(" kB\n");
            sb2.append("JavaTotal:  ");
            sb2.append(Runtime.getRuntime().totalMemory() / 1024);
            sb2.append(" kB\n");
            sb2.append("JavaFree:   ");
            sb2.append(Runtime.getRuntime().freeMemory() / 1024);
            sb2.append(" kB\n");
            sb2.append("NativeHeap: ");
            sb2.append(Debug.getNativeHeapSize() / 1024);
            sb2.append(" kB\n");
            sb2.append("NativeAllocated: ");
            sb2.append(Debug.getNativeHeapAllocatedSize() / 1024);
            sb2.append(" kB\n");
            sb2.append("NativeFree: ");
            sb2.append(Debug.getNativeHeapFreeSize() / 1024);
            sb2.append(" kB\n");
            try {
                ActivityManager activityManager = (ActivityManager) C30709g.m124588a().getSystemService("activity");
                if (activityManager != null) {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    sb2.append("availMem:   ");
                    sb2.append(memoryInfo.availMem / 1024);
                    sb2.append(" kB\n");
                    sb2.append("threshold:  ");
                    sb2.append(memoryInfo.threshold / 1024);
                    sb2.append(" kB\n");
                    sb2.append("lowMemory:  ");
                    sb2.append(memoryInfo.lowMemory);
                    sb2.append("\n");
                }
            } catch (Throwable th2) {
                C30709g.m124597a(th2);
            }
            return sb2.toString();
        } catch (Throwable th3) {
            C30709g.m124597a(th3);
            return "";
        }
    }

    /* renamed from: i */
    public static boolean m124861i() {
        return f117574d;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0028 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m124838d(OutputStream outputStream) {
        int iM124943L;
        int length;
        File[] fileArrListFiles = null;
        try {
            iM124943L = C30716g.m124943L();
            try {
                fileArrListFiles = new File("/proc/self/task").listFiles();
            } catch (Throwable th2) {
                th = th2;
                C30709g.m124597a(th);
                length = 0;
                if (fileArrListFiles != null) {
                }
            }
        } catch (Throwable th3) {
            th = th3;
            iM124943L = 300;
        }
        if (fileArrListFiles == null) {
            return;
        }
        length = fileArrListFiles.length;
        if (length < iM124943L) {
            return;
        }
        if (fileArrListFiles != null) {
            return;
        }
        try {
            outputStream.write("threads info:\n".getBytes("UTF-8"));
            outputStream.write(String.format(Locale.US, "threads count: %d, dump limit: %d.\n", Integer.valueOf(length), Integer.valueOf(iM124943L)).getBytes("UTF-8"));
            outputStream.write(" tid     name\n".getBytes("UTF-8"));
            for (File file : fileArrListFiles) {
                outputStream.write(String.format(Locale.US, "%5s %s\n", file.getName(), m124866l(C30709g.m124589a(new File(file.getPath(), "comm"), 128, false))).getBytes("UTF-8"));
            }
        } catch (Throwable th4) {
            m124803a(th4, outputStream);
        }
        m124798a(outputStream);
    }

    /* renamed from: f */
    private static void m124851f(OutputStream outputStream) {
        String strM124540m;
        try {
            outputStream.write("recent status:\n".getBytes("UTF-8"));
        } catch (Throwable th2) {
            m124803a(th2, outputStream);
        }
        try {
            if (f117571ag) {
                strM124540m = m124880s("LASTVER");
            } else {
                strM124540m = C30702a.m124540m();
            }
            outputStream.write(String.format(Locale.US, "last version: '%s'\n", strM124540m).getBytes("UTF-8"));
        } catch (Throwable th3) {
            m124803a(th3, outputStream);
        }
        try {
            ArrayList<String> arrayList = f117588s;
            synchronized (arrayList) {
                try {
                    if (f117590u != null) {
                        outputStream.write(String.format(Locale.US, "generating log: %s\n", f117590u).getBytes("UTF-8"));
                    }
                    if (f117589t > 0 || arrayList.size() > 0) {
                        outputStream.write(String.format(Locale.US, "generated %d logs, recent are:\n", Integer.valueOf(f117589t)).getBytes("UTF-8"));
                        Iterator<String> it = arrayList.iterator();
                        while (it.hasNext()) {
                            outputStream.write(String.format(Locale.US, "* %s\n", it.next()).getBytes("UTF-8"));
                        }
                    }
                } finally {
                }
            }
            Locale locale = Locale.US;
            outputStream.write(String.format(locale, "dumping all threads: %s\n", Boolean.valueOf(f117591v)).getBytes("UTF-8"));
            String str = f117592w;
            if (str != null) {
                outputStream.write(String.format(locale, "dumping threads: %s\n", str).getBytes("UTF-8"));
            }
        } catch (Throwable th4) {
            m124803a(th4, outputStream);
        }
        m124798a(outputStream);
    }

    /* renamed from: k */
    public static String m124864k() {
        String strM124590a;
        String str = f117593x;
        if (!C30709g.m124602a(str)) {
            return str;
        }
        synchronized (f117594y) {
            strM124590a = C30709g.m124590a(C30711b.m124728i(), C30716g.m124998z(), true);
            f117593x = strM124590a;
        }
        return strM124590a;
    }

    /* renamed from: a */
    public static void m124794a(int i11, Object[] objArr) {
        int i12;
        switch (i11) {
            case 401:
                JNIBridge.nativeCmd(10, C30711b.m124681I() == 5 ? 1L : 0L, null, null);
                C30702a.f117388c = true;
                C30702a.m124523a(false);
                f117549L = true;
                m124783Z();
                m124887y();
                return;
            case 402:
                Object obj = f117562Y;
                synchronized (obj) {
                    try {
                        if (f117561X == null) {
                            return;
                        }
                        f117560W = true;
                        if (C30711b.m124736q()) {
                            return;
                        }
                        if (!C30706d.m124575e()) {
                            C30703a.m124549c("DEBUG", C30706d.m124572b());
                            return;
                        }
                        if (!m124841d(LogType.UNEXP_TYPE)) {
                            C30703a.m124550d("DEBUG", "unexp sample miss");
                            return;
                        }
                        int iNativeGenerateUnexpLog = JNIBridge.nativeGenerateUnexpLog(C30716g.m124988p(), C30716g.m124989q());
                        if (iNativeGenerateUnexpLog != 0) {
                            C30715f.m124907a(11);
                            if ((iNativeGenerateUnexpLog & 4352) != 0) {
                                f117563Z = 105;
                                i12 = 30;
                            } else if ((iNativeGenerateUnexpLog & LogType.UNEXP_EXIT) != 0) {
                                f117563Z = 104;
                                i12 = 31;
                            } else if ((iNativeGenerateUnexpLog & LogType.UNEXP_RESTART) != 0) {
                                f117563Z = 106;
                                i12 = 32;
                            } else {
                                if ((iNativeGenerateUnexpLog & 1280) != 0) {
                                    f117563Z = 103;
                                    C30715f.m124907a(10);
                                } else if ((iNativeGenerateUnexpLog & LogType.UNEXP_LOW_MEMORY) != 0) {
                                    f117563Z = 107;
                                    C30715f.m124907a(29);
                                } else {
                                    f117563Z = 102;
                                }
                                m124805a(true);
                            }
                            C30715f.m124907a(i12);
                            m124805a(true);
                        }
                        synchronized (obj) {
                            f117561X = null;
                        }
                        return;
                    } finally {
                    }
                }
            case 403:
                m124815ab();
                return;
            case 404:
            default:
                if (!f117564a) {
                    throw new AssertionError();
                }
                return;
            case 405:
                f117549L = false;
                StringBuilder sbM124782Y = m124782Y();
                String strM124726g = C30711b.m124726g();
                if (sbM124782Y != null) {
                    C30709g.m124600a(new File(strM124726g), sbM124782Y.toString());
                    return;
                }
                return;
            case 406:
                if (!f117564a && objArr == null) {
                    throw new AssertionError();
                }
                m124801a((String) objArr[0], ((Boolean) objArr[1]).booleanValue(), ((Boolean) objArr[2]).booleanValue());
                return;
            case 407:
                try {
                    C30702a.m124531d();
                    return;
                } catch (Throwable th2) {
                    C30709g.m124597a(th2);
                    return;
                }
            case 408:
                synchronized (f117566ab) {
                    try {
                        if (!f117567ac && C30716g.m124949R() && C30711b.m124745z()) {
                            C30711b.m124738s();
                            C30710h.m124655f();
                            C30715f.m124923c();
                            if (C30711b.m124678F()) {
                                m124760C();
                            }
                            if (C30716g.m124949R()) {
                                m124804a(Calendar.getInstance());
                            }
                            f117567ac = true;
                        }
                    } finally {
                    }
                }
                return;
            case 409:
                m124839d(false);
                return;
            case 410:
                m124813a(false, true);
                return;
            case 411:
                if (C30711b.f117506d) {
                    JNIBridge.set(28, m124841d("jni"));
                    JNIBridge.set(29, m124841d("anr"));
                    return;
                }
                return;
            case 412:
                if (!f117555R && C30711b.m124674B() && C30716g.m124945N()) {
                    m124820b(C30709g.m124588a());
                    return;
                }
                if (f117555R) {
                    if (C30711b.m124674B() && C30716g.m124945N()) {
                        return;
                    }
                    try {
                        C30709g.m124588a().unregisterReceiver(f117554Q);
                        f117555R = false;
                        return;
                    } catch (Throwable th3) {
                        C30709g.m124597a(th3);
                        return;
                    }
                }
                return;
            case 413:
                JNIBridge.cmd(8);
                return;
            case 414:
                try {
                    if (m124840d(C30709g.m124588a())) {
                        return;
                    }
                    int i13 = f117551N + 1;
                    f117551N = i13;
                    if (i13 < 10) {
                        m124781X();
                        return;
                    } else {
                        if (C30711b.f117506d) {
                            JNIBridge.set(130, "(get failed)");
                            return;
                        }
                        return;
                    }
                } catch (Throwable th4) {
                    C30709g.m124597a(th4);
                    return;
                }
            case 415:
                if (!f117564a && objArr == null) {
                    throw new AssertionError();
                }
                long jLongValue = ((Long) objArr[0]).longValue();
                Calendar calendar = Calendar.getInstance();
                if (calendar.getTimeInMillis() >= jLongValue) {
                    C30710h.m124656g();
                    C30715f.m124907a(100);
                    m124839d(true);
                    C30715f.m124904a(true);
                    C30710h.m124641b();
                } else {
                    C30710h.m124657h();
                    C30710h.m124658i();
                    C30710h.m124650c();
                }
                m124804a(calendar);
                break;
            case 416:
                break;
        }
        m124780W();
    }

    /* renamed from: l */
    public static void m124867l() {
        synchronized (f117594y) {
            f117593x = null;
        }
    }

    /* renamed from: h */
    public static String m124858h() {
        String str = f117582m;
        if (str != null) {
            return str;
        }
        String strM124787a = m124787a(Process.myPid());
        f117582m = strM124787a;
        return strM124787a;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.uc.crashsdk.e$d */
    public static class d {

        /* renamed from: a */
        long f117602a;

        /* renamed from: b */
        long f117603b;

        /* renamed from: c */
        int f117604c;

        /* renamed from: d */
        int f117605d;

        /* renamed from: e */
        boolean f117606e;

        /* renamed from: f */
        boolean f117607f;

        /* renamed from: g */
        boolean f117608g;

        private d() {
            this.f117602a = 0L;
            this.f117603b = 0L;
            this.f117604c = 0;
            this.f117605d = 0;
            this.f117606e = false;
            this.f117607f = false;
            this.f117608g = false;
        }

        public /* synthetic */ d(byte b11) {
            this();
        }
    }

    /* renamed from: j */
    public static void m124863j() {
        try {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(StrictMode.getThreadPolicy()).permitNetwork().build());
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
        }
    }

    /* renamed from: m */
    public static void m124869m() {
        if (f117571ag) {
            return;
        }
        C30708f.m124584a(1, new RunnableC30707e(411), 1000L);
    }

    /* renamed from: p */
    public static void m124874p() {
        String strM124589a;
        Throwable th2;
        File file;
        if (C30709g.m124602a(f117539B)) {
            String string = null;
            try {
                file = new File(C30716g.m124955X() + "unique");
            } catch (Throwable th3) {
                strM124589a = string;
                th2 = th3;
            }
            if (file.exists()) {
                strM124589a = C30709g.m124589a(file, 48, false);
                if (strM124589a != null) {
                    try {
                        try {
                            if (strM124589a.length() == 36) {
                                string = strM124589a.replaceAll("[^0-9a-zA-Z-]", Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                            }
                        } catch (Exception e11) {
                            C30709g.m124597a(e11);
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        C30709g.m124597a(th2);
                        string = strM124589a;
                        f117539B = string;
                    }
                } else {
                    string = strM124589a;
                }
                f117539B = string;
            }
            if (C30709g.m124602a(string)) {
                C30711b.m124679G();
                string = UUID.randomUUID().toString();
                if (!C30709g.m124602a(string)) {
                    C30709g.m124601a(file, string.getBytes());
                }
            }
            f117539B = string;
        }
    }

    /* renamed from: q */
    public static String m124876q() {
        return f117539B;
    }

    /* renamed from: r */
    public static void m124878r() {
        f117552O = false;
        if (!C30711b.m124674B()) {
            C30708f.m124584a(3, new RunnableC30707e(416), 11000L);
        }
        if (m124779V()) {
            return;
        }
        f117551N = 0;
        m124781X();
    }

    /* renamed from: b */
    private static void m124823b(OutputStream outputStream, String str, String str2) {
        String strM124880s;
        String strNativeGet;
        try {
            outputStream.write("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***\n".getBytes("UTF-8"));
        } catch (Throwable th2) {
            m124803a(th2, outputStream);
        }
        try {
            Locale locale = Locale.US;
            outputStream.write(String.format(locale, "Basic Information: 'pid: %d/tid: %d/time: %s'\n", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()), m124870n()).getBytes("UTF-8"));
            String strM124844e = m124844e();
            if (C30709g.m124602a(f117581l)) {
                m124777T();
            }
            outputStream.write(String.format(locale, "Cpu Information: 'abi: %s/processor: %s/hardware: %s'\n", strM124844e, f117581l, m124849f()).getBytes("UTF-8"));
        } catch (Throwable th3) {
            m124803a(th3, outputStream);
        }
        try {
            Locale locale2 = Locale.US;
            outputStream.write(String.format(locale2, "Mobile Information: 'model: %s/version: %s/sdk: %d'\n", Build.MODEL, Build.VERSION.RELEASE, Integer.valueOf(Build.VERSION.SDK_INT)).getBytes("UTF-8"));
            outputStream.write(("Build fingerprint: '" + Build.FINGERPRINT + "'\n").getBytes("UTF-8"));
            outputStream.write(String.format(locale2, "Runtime Information: 'start: %s/maxheap: %s/primaryabi: %s/ground: %s'\n", m124792a(new Date(f117572b)), Long.valueOf(Runtime.getRuntime().maxMemory()), C30709g.m124611d(), C30711b.m124674B() ? "fg" : SpeechInfo.BEGIN).getBytes("UTF-8"));
        } catch (Throwable th4) {
            m124803a(th4, outputStream);
        }
        try {
            Locale locale3 = Locale.US;
            outputStream.write(String.format(locale3, "Application Information: 'version: %s/subversion: %s/buildseq: %s/versioncode: %d'\n", C30716g.m124952U(), C30716g.m124953V(), C30716g.m124954W(), Integer.valueOf(C30702a.m124529c())).getBytes("UTF-8"));
            String str3 = "0";
            String str4 = "";
            if (C30711b.f117506d) {
                String strNativeGet2 = JNIBridge.nativeGet(1, 0L, null);
                strNativeGet = JNIBridge.nativeGet(2, 0L, null);
                str3 = strNativeGet2;
            } else {
                strNativeGet = "";
            }
            outputStream.write(String.format(locale3, "CrashSDK Information: 'version: %s/nativeseq: %s/javaseq: %s/arch: %s/target: %s'\n", "3.3.2.2", str3, "240515102041", strNativeGet, "umeng").getBytes("UTF-8"));
            if (str != null) {
                str4 = str;
            }
            outputStream.write(("Report Name: " + str4.substring(str4.lastIndexOf(47) + 1) + "\n").getBytes("UTF-8"));
        } catch (Throwable th5) {
            m124803a(th5, outputStream);
        }
        try {
            if (f117571ag) {
                strM124880s = m124880s("UUID");
            } else {
                strM124880s = f117539B;
            }
            outputStream.write(String.format("UUID: %s\n", strM124880s).getBytes("UTF-8"));
            outputStream.write(("Log Type: " + str2 + "\n").getBytes("UTF-8"));
        } catch (Throwable th6) {
            m124803a(th6, outputStream);
        }
        try {
            String strM124677E = C30711b.m124677E();
            if (C30709g.m124602a(strM124677E)) {
                strM124677E = "(none)";
            }
            outputStream.write(("Activity: " + strM124677E + "\n").getBytes("UTF-8"));
        } catch (Throwable th7) {
            m124803a(th7, outputStream);
        }
        m124798a(outputStream);
        try {
            C30702a.m124516a(outputStream, "UTF-8");
            if (f117571ag) {
                f117577h = false;
                outputStream.write(m124880s("HEADER").getBytes("UTF-8"));
                f117577h = true;
            }
        } catch (Throwable th8) {
            m124803a(th8, outputStream);
        }
        m124798a(outputStream);
    }

    /* renamed from: n */
    public static String m124870n() {
        return m124792a(new Date());
    }

    /* renamed from: d */
    public static boolean m124841d(String str) {
        if (f117571ag) {
            return true;
        }
        try {
            return m124875p(str);
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m124805a(boolean z11) {
        File[] fileArrListFiles;
        try {
            if (C30711b.m124744y() && (fileArrListFiles = new File(C30716g.m124956Y()).listFiles()) != null) {
                int iM124985m = C30716g.m124985m();
                int iM124986n = C30716g.m124986n();
                if (fileArrListFiles.length < Math.min(iM124985m, iM124986n)) {
                    return;
                }
                Object[] objArr = 0;
                int i11 = 0;
                int i12 = 0;
                for (File file : fileArrListFiles) {
                    if (m124829b(file)) {
                        i11++;
                    } else {
                        i12++;
                    }
                }
                int i13 = (!z11 || i11 < iM124985m) ? 0 : (i11 - iM124985m) + 1;
                int i14 = (z11 || i12 < iM124986n) ? 0 : (i12 - iM124986n) + 1;
                if (i13 == 0 && i14 == 0) {
                    return;
                }
                Arrays.sort(fileArrListFiles, new b(objArr == true ? 1 : 0));
                int i15 = i13;
                int i16 = i14;
                for (File file2 : fileArrListFiles) {
                    boolean zM124829b = m124829b(file2);
                    if (zM124829b && i15 > 0) {
                        C30703a.m124545a("crashsdk", "Delete oldest crash log: " + file2.getPath());
                        file2.delete();
                        i15 += -1;
                    } else if (!zM124829b && i16 > 0) {
                        C30703a.m124545a("crashsdk", "Delete oldest custom log: " + file2.getPath());
                        file2.delete();
                        i16 += -1;
                    }
                    if (i15 == 0 && i16 == 0) {
                        break;
                    }
                }
                C30715f.m124908a(16, i13 + i14);
                if (i13 > 0) {
                    C30715f.m124908a(22, i13);
                }
                if (i14 > 0) {
                    C30715f.m124908a(23, i14);
                }
            }
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static boolean m124840d(Context context) {
        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (processesInErrorState = activityManager.getProcessesInErrorState()) == null) {
            return false;
        }
        int iMyPid = Process.myPid();
        Iterator<ActivityManager.ProcessErrorStateInfo> it = processesInErrorState.iterator();
        while (true) {
            if (it.hasNext()) {
                ActivityManager.ProcessErrorStateInfo next = it.next();
                if (next.pid == iMyPid) {
                    f117552O = true;
                    if (m124772O()) {
                        C30703a.m124550d("crashsdk", "ANR occurred in process: " + next.processName);
                    }
                    if (C30711b.f117506d) {
                        JNIBridge.set(130, next.longMsg);
                    }
                }
            } else if (C30711b.f117506d) {
                m124780W();
            }
        }
        return true;
    }

    /* renamed from: o */
    public static void m124872o() {
        f117572b = System.currentTimeMillis();
    }

    /* renamed from: e */
    private static void m124845e(OutputStream outputStream) {
        BufferedReader bufferedReader;
        int iIndexOf;
        if (C30711b.f117506d) {
            try {
                outputStream.write("solib build id:\n".getBytes("UTF-8"));
            } catch (Throwable th2) {
                m124803a(th2, outputStream);
            }
            FileReader fileReader = null;
            try {
                ArrayList arrayList = new ArrayList();
                FileReader fileReader2 = new FileReader(new File("/proc/self/maps"));
                try {
                    bufferedReader = new BufferedReader(fileReader2, 512);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            if (line.endsWith(".so") && (iIndexOf = line.indexOf(47)) != -1) {
                                String strSubstring = line.substring(iIndexOf);
                                if (strSubstring.contains("/data/") || strSubstring.contains(C30702a.f117386a)) {
                                    if (!arrayList.contains(strSubstring)) {
                                        arrayList.add(strSubstring);
                                        if (f117571ag) {
                                            try {
                                                outputStream.write((String.format("$^%s`%s^$", "SOBUILDID", strSubstring) + "\n").getBytes("UTF-8"));
                                            } catch (Throwable th3) {
                                                m124803a(th3, outputStream);
                                            }
                                        } else {
                                            outputStream.write(String.format(Locale.US, "%s: %s\n", strSubstring, JNIBridge.nativeGet(3, 0L, strSubstring)).getBytes("UTF-8"));
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            fileReader = fileReader2;
                            try {
                                m124803a(th, outputStream);
                                C30709g.m124595a(fileReader);
                                C30709g.m124595a(bufferedReader);
                                m124798a(outputStream);
                            } catch (Throwable th5) {
                                C30709g.m124595a(fileReader);
                                C30709g.m124595a(bufferedReader);
                                throw th5;
                            }
                        }
                    }
                    C30709g.m124595a(fileReader2);
                } catch (Throwable th6) {
                    th = th6;
                    bufferedReader = null;
                }
            } catch (Throwable th7) {
                th = th7;
                bufferedReader = null;
            }
            C30709g.m124595a(bufferedReader);
            m124798a(outputStream);
        }
    }

    /* renamed from: c */
    public static void m124833c(String str) {
        synchronized (f117595z) {
            C30704b.m124553a(C30711b.m124731l(), str + "\n");
        }
    }

    /* renamed from: f */
    public static int m124848f(boolean z11) {
        int iM124916b;
        if (z11) {
            iM124916b = C30715f.m124913a(C30711b.m124717c()) ? 1 : 0;
        } else {
            iM124916b = C30715f.m124916b();
        }
        int iM124917b = C30715f.m124917b(z11);
        return iM124917b > iM124916b ? iM124917b : iM124916b;
    }

    /* renamed from: c */
    public static void m124834c(boolean z11) {
        if (f117555R) {
            if (z11 && C30716g.m124945N()) {
                return;
            }
        } else if (!z11 || !C30716g.m124945N()) {
            return;
        }
        RunnableC30707e runnableC30707e = f117556S;
        if (C30708f.m124586b(runnableC30707e)) {
            C30708f.m124582a(runnableC30707e);
        }
        C30708f.m124584a(0, runnableC30707e, 3000L);
    }

    /* renamed from: d */
    public static void m124839d(boolean z11) {
        C30715f.m124926d(false);
        if (z11) {
            C30715f.m124915a(C30711b.m124717c(), false);
            C30710h.m124658i();
        } else {
            C30715f.m124902a();
            C30710h.m124658i();
        }
    }

    /* renamed from: f */
    public static StringBuilder m124850f(String str) {
        return m124793a(Thread.currentThread().getStackTrace(), str);
    }

    /* renamed from: a */
    public static String m124790a(String str, String str2) {
        String[] strArr;
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                strArr = new String[]{"ps", "-ef"};
            } else {
                strArr = new String[]{"ps"};
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(strArr).getInputStream()));
            boolean zM124607b = C30709g.m124607b(str);
            boolean zM124607b2 = C30709g.m124607b(str2);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    if ((zM124607b && line.contains(str)) || ((zM124607b2 && line.contains(str2)) || (line.indexOf(47) < 0 && line.indexOf(46) > 0))) {
                        byteArrayOutputStream.write(line.getBytes("UTF-8"));
                        byteArrayOutputStream.write("\n".getBytes("UTF-8"));
                    }
                } else {
                    return byteArrayOutputStream.toString("UTF-8");
                }
            }
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
            return "exception exists.";
        }
    }

    /* renamed from: e */
    public static boolean m124846e(String str) {
        try {
            if (!C30709g.m124607b(str) || !str.startsWith("lib") || !str.endsWith(".so")) {
                return false;
            }
            System.loadLibrary(str.substring(3, str.length() - 3));
            return true;
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
            return false;
        }
    }

    /* renamed from: a */
    private static BufferedReader m124786a(InputStreamReader inputStreamReader) {
        BufferedReader bufferedReader = null;
        int i11 = 8192;
        while (bufferedReader == null && i11 > 0) {
            try {
                bufferedReader = new BufferedReader(inputStreamReader, i11);
            } catch (Throwable unused) {
                i11 /= 2;
                if (i11 < 512) {
                    break;
                }
            }
        }
        return bufferedReader;
    }

    /* renamed from: a */
    private static void m124798a(OutputStream outputStream) {
        try {
            outputStream.write("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n".getBytes("UTF-8"));
        } catch (Throwable th2) {
            m124803a(th2, outputStream);
        }
    }

    /* renamed from: a */
    private static String m124788a(File file) {
        String canonicalPath;
        try {
            canonicalPath = file.getCanonicalPath();
        } catch (Throwable unused) {
            canonicalPath = null;
        }
        return C30709g.m124602a(canonicalPath) ? file.getPath() : canonicalPath;
    }

    /* renamed from: e */
    public static int m124843e(boolean z11) {
        return C30715f.m124904a(z11);
    }

    /* renamed from: a */
    private static long m124785a(StatFs statFs, String str, String str2) {
        try {
            Method declaredMethod = StatFs.class.getDeclaredMethod(str, null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(statFs, null);
            if (objInvoke != null && (objInvoke instanceof Long)) {
                return ((Long) objInvoke).longValue();
            }
        } catch (Throwable unused) {
        }
        try {
            Method declaredMethod2 = StatFs.class.getDeclaredMethod(str2, null);
            declaredMethod2.setAccessible(true);
            Object objInvoke2 = declaredMethod2.invoke(statFs, null);
            if (objInvoke2 == null || !(objInvoke2 instanceof Integer)) {
                return 0L;
            }
            return ((Integer) objInvoke2).intValue();
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
            return 0L;
        }
    }

    /* renamed from: b */
    private static void m124822b(OutputStream outputStream) {
        BufferedReader bufferedReaderM124786a = null;
        try {
            outputStream.write("logcat:\n".getBytes("UTF-8"));
        } finally {
        }
        try {
            if (C30716g.m124987o() <= 0) {
                try {
                    outputStream.write("[DEBUG] custom java logcat lines count is 0!\n".getBytes("UTF-8"));
                } catch (Throwable th2) {
                    m124803a(th2, outputStream);
                }
                m124798a(outputStream);
                return;
            }
            int iM124987o = C30716g.m124987o();
            bufferedReaderM124786a = m124786a(new InputStreamReader(Runtime.getRuntime().exec(new String[]{"logcat", "-d", "-b", C30836f.f118372ax, "-b", "main", "-v", "threadtime", "-t", String.valueOf(iM124987o)}).getInputStream()));
            if (bufferedReaderM124786a == null) {
                try {
                    outputStream.write("[DEBUG] alloc buffer failed!\n".getBytes("UTF-8"));
                } catch (Throwable th3) {
                    m124803a(th3, outputStream);
                }
                m124798a(outputStream);
                return;
            }
            f117577h = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                String line = bufferedReaderM124786a.readLine();
                if (line != null) {
                    i11++;
                    if (i12 < iM124987o && !line.contains(" I auditd ") && !line.contains(" I liblog ")) {
                        outputStream.write(line.getBytes("UTF-8"));
                        outputStream.write("\n".getBytes("UTF-8"));
                        i12++;
                    }
                } else {
                    try {
                        break;
                    } catch (Throwable th4) {
                        m124803a(th4, outputStream);
                    }
                }
            }
            outputStream.write(String.format(Locale.US, "[DEBUG] Read %d lines, wrote %d lines.\n", Integer.valueOf(i11), Integer.valueOf(i12)).getBytes("UTF-8"));
            f117577h = true;
            m124798a(outputStream);
            return;
            m124798a(outputStream);
            return;
        } finally {
        }
    }

    /* renamed from: a */
    private static void m124796a(a aVar) {
        try {
            aVar.m124893a(String.format(Locale.US, "log end: %s\n", m124870n()));
        } catch (Throwable th2) {
            m124803a(th2, aVar);
        }
    }

    /* renamed from: a */
    public static int m124784a(OutputStream outputStream, String str, int i11) {
        int i12 = 0;
        if (str == null) {
            m124798a(outputStream);
            return 0;
        }
        try {
            String strM124551a = C30704b.m124551a(str);
            if (strM124551a == null) {
                strM124551a = "file: '" + str + "' not found or decode failed!";
            }
            int length = strM124551a.length();
            if (length <= i11 + 32) {
                i11 = length;
            }
            if (i11 > 0) {
                try {
                    outputStream.write(strM124551a.getBytes("UTF-8"), 0, i11);
                    outputStream.write("\n".getBytes("UTF-8"));
                } catch (Throwable th2) {
                    th = th2;
                    i12 = i11;
                    m124803a(th, outputStream);
                    i11 = i12;
                    m124798a(outputStream);
                    return i11;
                }
            }
            if (i11 < strM124551a.length()) {
                outputStream.write(String.format(Locale.US, "(truncated %d bytes)\n", Integer.valueOf(strM124551a.length() - i11)).getBytes("UTF-8"));
            }
        } catch (Throwable th3) {
            th = th3;
        }
        m124798a(outputStream);
        return i11;
    }

    /* renamed from: a */
    public static String m124787a(int i11) {
        try {
            String strM124589a = C30709g.m124589a(new File(String.format(Locale.US, "/proc/%d/cmdline", Integer.valueOf(i11))), 128, false);
            if (C30709g.m124607b(strM124589a)) {
                return m124866l(strM124589a);
            }
            return "unknown";
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
            return "unknown";
        }
    }

    /* renamed from: b */
    private static void m124821b(a aVar) {
        f117577h = false;
        try {
            aVar.write((m124880s("LOG_END") + "\n").getBytes("UTF-8"));
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
        }
        f117577h = true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(40:0|2|(8:322|3|4|(2:282|6)|10|(2:12|13)(1:14)|314|15)|(56:330|16|(1:18)|22|(2:347|24)|290|33|34|284|35|332|42|354|43|(1:45)|49|(1:53)|343|57|280|61|65|300|66|308|70|(2:320|75)|82|358|83|328|87|88|324|89|298|96|100|312|101|105|(4:107|339|108|112)|356|113|117|288|118|306|122|338|126|(1:128)(2:131|(1:133))|136|304|137|141)|(4:143|336|144|148)(11:286|151|(0)(32:158|341|159|160|161|278|162|(6:164|351|165|166|345|167)(1:150)|182|316|183|187|353|(1:189)(6:196|(1:198)|199|(1:201)|202|(3:204|(1:206)(1:207)|208))|209|210|334|211|215|(5:217|294|218|219|222)|302|223|224|318|228|232|(5:234|349|235|236|239)|240|296|241|(1:246)|247)|248|258|(1:260)|292|261|(1:263)(1:266)|267|270)|149|150|182|316|183|187|353|(0)(0)|209|210|334|211|215|(0)|302|223|224|318|228|232|(0)|240|296|241|(0)|247|248|258|(0)|292|261|(0)(0)|267|270|(3:(0)|(1:360)|(1:362))) */
    /* JADX WARN: Can't wrap try/catch for region: R(47:0|2|322|3|4|(2:282|6)|10|(2:12|13)(1:14)|314|15|(56:330|16|(1:18)|22|(2:347|24)|290|33|34|284|35|332|42|354|43|(1:45)|49|(1:53)|343|57|280|61|65|300|66|308|70|(2:320|75)|82|358|83|328|87|88|324|89|298|96|100|312|101|105|(4:107|339|108|112)|356|113|117|288|118|306|122|338|126|(1:128)(2:131|(1:133))|136|304|137|141)|(4:143|336|144|148)(11:286|151|(0)(32:158|341|159|160|161|278|162|(6:164|351|165|166|345|167)(1:150)|182|316|183|187|353|(1:189)(6:196|(1:198)|199|(1:201)|202|(3:204|(1:206)(1:207)|208))|209|210|334|211|215|(5:217|294|218|219|222)|302|223|224|318|228|232|(5:234|349|235|236|239)|240|296|241|(1:246)|247)|248|258|(1:260)|292|261|(1:263)(1:266)|267|270)|149|150|182|316|183|187|353|(0)(0)|209|210|334|211|215|(0)|302|223|224|318|228|232|(0)|240|296|241|(0)|247|248|258|(0)|292|261|(0)(0)|267|270|(3:(0)|(1:360)|(1:362))) */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x037a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x037b, code lost:
    
        m124803a(r0, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0398, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0399, code lost:
    
        m124803a(r0, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x044c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x044d, code lost:
    
        m124803a(r0, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0473, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0474, code lost:
    
        com.p457uc.crashsdk.p458a.C30709g.m124597a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x047c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x047d, code lost:
    
        m124803a(r0, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x04a8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x04a9, code lost:
    
        com.p457uc.crashsdk.p458a.C30709g.m124597a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x04e7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x04f2, code lost:
    
        com.p457uc.crashsdk.p458a.C30709g.m124597a(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01bf A[Catch: all -> 0x0144, TRY_LEAVE, TryCatch #24 {all -> 0x0144, blocks: (B:65:0x0126, B:100:0x01ad, B:105:0x01bb, B:107:0x01bf, B:112:0x01d4, B:111:0x01d1, B:117:0x01de, B:136:0x0226, B:141:0x0238, B:143:0x023c, B:148:0x0251, B:147:0x024e, B:140:0x0235, B:135:0x0223, B:125:0x01f5, B:121:0x01e6, B:116:0x01db, B:104:0x01b8, B:99:0x01aa, B:95:0x0188, B:86:0x015b, B:78:0x0140, B:73:0x0136, B:69:0x012e, B:64:0x0123, B:60:0x0114, B:56:0x0107, B:41:0x00a9, B:61:0x0117, B:118:0x01e1, B:96:0x018b, B:66:0x0129, B:137:0x0229, B:122:0x01e9, B:70:0x0131, B:101:0x01b3, B:75:0x013b, B:42:0x00ac, B:49:0x00dc, B:51:0x00e2, B:53:0x00ec, B:48:0x00d9, B:144:0x023e, B:126:0x01f8, B:128:0x01fc, B:131:0x0211, B:133:0x0217, B:108:0x01c1, B:57:0x010a, B:113:0x01d6, B:83:0x0149), top: B:326:0x00a9, inners: #1, #5, #10, #11, #13, #14, #15, #17, #21, #27, #29, #30, #31, #33, #40, #41 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01fc A[Catch: all -> 0x020f, TryCatch #30 {all -> 0x020f, blocks: (B:126:0x01f8, B:128:0x01fc, B:131:0x0211, B:133:0x0217), top: B:338:0x01f8, outer: #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0211 A[Catch: all -> 0x020f, TryCatch #30 {all -> 0x020f, blocks: (B:126:0x01f8, B:128:0x01fc, B:131:0x0211, B:133:0x0217), top: B:338:0x01f8, outer: #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x023c A[Catch: all -> 0x0144, TRY_LEAVE, TryCatch #24 {all -> 0x0144, blocks: (B:65:0x0126, B:100:0x01ad, B:105:0x01bb, B:107:0x01bf, B:112:0x01d4, B:111:0x01d1, B:117:0x01de, B:136:0x0226, B:141:0x0238, B:143:0x023c, B:148:0x0251, B:147:0x024e, B:140:0x0235, B:135:0x0223, B:125:0x01f5, B:121:0x01e6, B:116:0x01db, B:104:0x01b8, B:99:0x01aa, B:95:0x0188, B:86:0x015b, B:78:0x0140, B:73:0x0136, B:69:0x012e, B:64:0x0123, B:60:0x0114, B:56:0x0107, B:41:0x00a9, B:61:0x0117, B:118:0x01e1, B:96:0x018b, B:66:0x0129, B:137:0x0229, B:122:0x01e9, B:70:0x0131, B:101:0x01b3, B:75:0x013b, B:42:0x00ac, B:49:0x00dc, B:51:0x00e2, B:53:0x00ec, B:48:0x00d9, B:144:0x023e, B:126:0x01f8, B:128:0x01fc, B:131:0x0211, B:133:0x0217, B:108:0x01c1, B:57:0x010a, B:113:0x01d6, B:83:0x0149), top: B:326:0x00a9, inners: #1, #5, #10, #11, #13, #14, #15, #17, #21, #27, #29, #30, #31, #33, #40, #41 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0382 A[Catch: all -> 0x0398, TRY_ENTER, TRY_LEAVE, TryCatch #38 {all -> 0x0398, blocks: (B:189:0x0382, B:196:0x03a1, B:199:0x03c6, B:201:0x03da, B:202:0x03e0, B:204:0x03f8, B:208:0x0423), top: B:353:0x0380, outer: #43 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03a1 A[Catch: all -> 0x0398, TRY_ENTER, TryCatch #38 {all -> 0x0398, blocks: (B:189:0x0382, B:196:0x03a1, B:199:0x03c6, B:201:0x03da, B:202:0x03e0, B:204:0x03f8, B:208:0x0423), top: B:353:0x0380, outer: #43 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0454 A[Catch: all -> 0x039e, TRY_LEAVE, TryCatch #43 {all -> 0x039e, blocks: (B:182:0x036c, B:187:0x037e, B:209:0x043e, B:215:0x0450, B:217:0x0454, B:222:0x046c, B:221:0x0468, B:232:0x0480, B:234:0x0484, B:239:0x049c, B:238:0x0498, B:240:0x049e, B:244:0x04a9, B:231:0x047d, B:226:0x0474, B:214:0x044d, B:192:0x0399, B:186:0x037b, B:181:0x0369, B:218:0x0456, B:241:0x04a4, B:223:0x046e, B:183:0x036f, B:228:0x0478, B:211:0x0448, B:235:0x0486, B:189:0x0382, B:196:0x03a1, B:199:0x03c6, B:201:0x03da, B:202:0x03e0, B:204:0x03f8, B:208:0x0423), top: B:361:0x0369, inners: #8, #9, #12, #19, #20, #28, #36, #38 }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0484 A[Catch: all -> 0x039e, TRY_LEAVE, TryCatch #43 {all -> 0x039e, blocks: (B:182:0x036c, B:187:0x037e, B:209:0x043e, B:215:0x0450, B:217:0x0454, B:222:0x046c, B:221:0x0468, B:232:0x0480, B:234:0x0484, B:239:0x049c, B:238:0x0498, B:240:0x049e, B:244:0x04a9, B:231:0x047d, B:226:0x0474, B:214:0x044d, B:192:0x0399, B:186:0x037b, B:181:0x0369, B:218:0x0456, B:241:0x04a4, B:223:0x046e, B:183:0x036f, B:228:0x0478, B:211:0x0448, B:235:0x0486, B:189:0x0382, B:196:0x03a1, B:199:0x03c6, B:201:0x03da, B:202:0x03e0, B:204:0x03f8, B:208:0x0423), top: B:361:0x0369, inners: #8, #9, #12, #19, #20, #28, #36, #38 }] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04de A[Catch: all -> 0x04e7, TryCatch #7 {all -> 0x04e7, blocks: (B:261:0x04da, B:263:0x04de, B:267:0x04eb), top: B:292:0x04da }] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0259 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x013b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c8 A[Catch: all -> 0x00d8, TRY_LEAVE, TryCatch #39 {all -> 0x00d8, blocks: (B:43:0x00b6, B:45:0x00c8), top: B:354:0x00b6, outer: #27 }] */
    /* JADX WARN: Type inference failed for: r29v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r29v5 */
    /* JADX WARN: Type inference failed for: r29v6 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m124791a(Throwable th2, String str, long j11, boolean z11) {
        long j12;
        FileOutputStream fileOutputStream;
        int i11;
        FileOutputStream fileOutputStream2;
        a aVar;
        boolean z12;
        ?? r29;
        int i12;
        HashSet hashSet;
        String strM124788a;
        StatFs statFs;
        long jM124785a;
        long jM124785a2;
        String message;
        Object obj;
        a aVar2 = null;
        try {
            if (!C30711b.m124684L()) {
                try {
                    C30716g.m124961a();
                    m124805a(true);
                } catch (Throwable th3) {
                    th = th3;
                    j12 = 0;
                    fileOutputStream = null;
                    try {
                        m124803a(th, aVar2);
                        if (j11 != j12) {
                            m124821b(aVar2);
                        }
                        C30709g.m124595a(aVar2);
                        C30709g.m124595a(fileOutputStream);
                        if (!f117571ag) {
                        }
                        m124825b(!f117571ag ? m124789a(m124868m(str)) : str, "java");
                        return str;
                    } catch (Throwable th4) {
                        if (j11 != j12) {
                            m124821b(aVar2);
                        }
                        C30709g.m124595a(aVar2);
                        C30709g.m124595a(fileOutputStream);
                        throw th4;
                    }
                }
            }
            i11 = (j11 > 0L ? 1 : (j11 == 0L ? 0 : -1));
            fileOutputStream2 = i11 == 0 ? new FileOutputStream(str) : null;
            try {
                aVar = new a(j11, fileOutputStream2);
            } catch (Throwable th5) {
                th = th5;
                j12 = 0;
                fileOutputStream = fileOutputStream2;
            }
        } catch (Throwable th6) {
            th = th6;
            j12 = 0;
        }
        try {
            try {
                if (C30711b.f117506d) {
                    JNIBridge.set(126, str);
                }
            } catch (Throwable th7) {
                C30709g.m124597a(th7);
            }
            m124823b(aVar, str, m124776S());
            if (z11) {
                try {
                    aVar.flush();
                } catch (Throwable th8) {
                    C30709g.m124597a(th8);
                }
            }
            try {
                j12 = 0;
                try {
                    aVar.write(("Process Name: '" + m124858h() + "'\n").getBytes("UTF-8"));
                    aVar.write(("Thread Name: '" + Thread.currentThread().getName() + "'\n").getBytes("UTF-8"));
                } catch (Throwable th9) {
                    th = th9;
                    try {
                        C30709g.m124597a(th);
                        aVar.write("Back traces starts.\n".getBytes("UTF-8"));
                        Field declaredField = Throwable.class.getDeclaredField("detailMessage");
                        declaredField.setAccessible(true);
                        obj = declaredField.get(th2);
                        if (obj != null) {
                        }
                        message = th2.getMessage();
                        if (message != null) {
                            aVar.write(("Message: " + message + "\n").getBytes("UTF-8"));
                        }
                        th2.printStackTrace(new PrintStream(aVar));
                        aVar.write("Back traces ends.\n".getBytes("UTF-8"));
                        m124798a((OutputStream) aVar);
                        aVar.flush();
                        C30702a.m124517a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
                        if (z11) {
                        }
                        aVar.write("meminfo:\n".getBytes("UTF-8"));
                        m124816b(aVar, "/proc/meminfo", BmLocated.HALF_RIGHT_BOTTOM);
                        z12 = false;
                        r29 = 0;
                        try {
                            String str2 = String.format(Locale.US, "/proc/%d/status", Integer.valueOf(Process.myPid()));
                            aVar.write("status:\n".getBytes("UTF-8"));
                            m124816b(aVar, str2, BmLocated.HALF_RIGHT_BOTTOM);
                        } catch (Throwable th10) {
                            th = th10;
                            m124803a(th, aVar);
                            r29 = z12;
                            aVar.write(("memory info:\n" + m124853g()).getBytes("UTF-8"));
                            m124798a((OutputStream) aVar);
                            m124851f(aVar);
                            C30702a.m124519a(aVar, "UTF-8", (ArrayList<String>) null);
                            if (f117571ag) {
                            }
                            aVar.flush();
                            m124822b((OutputStream) aVar);
                            aVar.flush();
                            aVar.write("battery info:\n".getBytes("UTF-8"));
                            if (f117571ag) {
                            }
                            m124798a((OutputStream) aVar);
                            aVar.write("disk info:\n".getBytes("UTF-8"));
                            if (!f117571ag) {
                            }
                            i12 = i11;
                            fileOutputStream = fileOutputStream2;
                            m124798a((OutputStream) aVar);
                            aVar.write("device status:\n".getBytes("UTF-8"));
                            if (f117571ag) {
                            }
                            m124798a((OutputStream) aVar);
                            m124832c(aVar);
                            m124838d(aVar);
                            C30702a.m124528b(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                            if (f117571ag) {
                            }
                            aVar.flush();
                            C30702a.m124518a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                            if (f117571ag) {
                            }
                            aVar.m124892a();
                            m124796a(aVar);
                            aVar.flush();
                            if (i12 != 0) {
                            }
                            C30709g.m124595a(aVar);
                            C30709g.m124595a(fileOutputStream);
                            if (!f117571ag) {
                            }
                            m124825b(!f117571ag ? m124789a(m124868m(str)) : str, "java");
                            return str;
                        }
                        aVar.write(("memory info:\n" + m124853g()).getBytes("UTF-8"));
                        m124798a((OutputStream) aVar);
                        m124851f(aVar);
                        C30702a.m124519a(aVar, "UTF-8", (ArrayList<String>) null);
                        if (f117571ag) {
                        }
                        aVar.flush();
                        m124822b((OutputStream) aVar);
                        aVar.flush();
                        aVar.write("battery info:\n".getBytes("UTF-8"));
                        if (f117571ag) {
                        }
                        m124798a((OutputStream) aVar);
                        aVar.write("disk info:\n".getBytes("UTF-8"));
                        if (!f117571ag) {
                        }
                        i12 = i11;
                        fileOutputStream = fileOutputStream2;
                        m124798a((OutputStream) aVar);
                        aVar.write("device status:\n".getBytes("UTF-8"));
                        if (f117571ag) {
                        }
                        m124798a((OutputStream) aVar);
                        m124832c(aVar);
                        m124838d(aVar);
                        C30702a.m124528b(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                        if (f117571ag) {
                        }
                        aVar.flush();
                        C30702a.m124518a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                        if (f117571ag) {
                        }
                        aVar.m124892a();
                        m124796a(aVar);
                        aVar.flush();
                        if (i12 != 0) {
                        }
                        C30709g.m124595a(aVar);
                    } catch (Throwable th11) {
                        th = th11;
                        fileOutputStream = fileOutputStream2;
                        aVar2 = aVar;
                        m124803a(th, aVar2);
                        if (j11 != j12) {
                        }
                        C30709g.m124595a(aVar2);
                        C30709g.m124595a(fileOutputStream);
                        if (!f117571ag) {
                        }
                        m124825b(!f117571ag ? m124789a(m124868m(str)) : str, "java");
                        return str;
                    }
                    C30709g.m124595a(fileOutputStream);
                    if (!f117571ag) {
                    }
                    m124825b(!f117571ag ? m124789a(m124868m(str)) : str, "java");
                    return str;
                }
            } catch (Throwable th12) {
                th = th12;
                j12 = 0;
            }
            try {
                aVar.write("Back traces starts.\n".getBytes("UTF-8"));
                try {
                    Field declaredField2 = Throwable.class.getDeclaredField("detailMessage");
                    declaredField2.setAccessible(true);
                    obj = declaredField2.get(th2);
                    if (obj != null) {
                        declaredField2.set(th2, ((String) obj).replaceAll("\n\t", "\n->  "));
                    }
                } catch (Throwable th13) {
                    C30709g.m124597a(th13);
                }
                message = th2.getMessage();
                if (message != null && !message.equals(th2.getLocalizedMessage())) {
                    aVar.write(("Message: " + message + "\n").getBytes("UTF-8"));
                }
            } catch (Throwable th14) {
                C30709g.m124597a(th14);
            }
            try {
                th2.printStackTrace(new PrintStream(aVar));
            } catch (Throwable th15) {
                C30709g.m124597a(th15);
            }
            try {
                aVar.write("Back traces ends.\n".getBytes("UTF-8"));
            } catch (Throwable th16) {
                C30709g.m124597a(th16);
            }
            m124798a((OutputStream) aVar);
            try {
                aVar.flush();
            } catch (Throwable th17) {
                C30709g.m124597a(th17);
            }
            try {
                C30702a.m124517a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
            } catch (Throwable th18) {
                C30709g.m124597a(th18);
            }
            if (z11) {
                try {
                    aVar.flush();
                } catch (Throwable th19) {
                    C30709g.m124597a(th19);
                }
            }
            try {
                aVar.write("meminfo:\n".getBytes("UTF-8"));
                m124816b(aVar, "/proc/meminfo", BmLocated.HALF_RIGHT_BOTTOM);
            } catch (Throwable th20) {
                m124803a(th20, aVar);
            }
            try {
                z12 = false;
                r29 = 0;
                String str22 = String.format(Locale.US, "/proc/%d/status", Integer.valueOf(Process.myPid()));
                aVar.write("status:\n".getBytes("UTF-8"));
                m124816b(aVar, str22, BmLocated.HALF_RIGHT_BOTTOM);
            } catch (Throwable th21) {
                th = th21;
                z12 = false;
            }
            try {
                aVar.write(("memory info:\n" + m124853g()).getBytes("UTF-8"));
            } catch (Throwable th22) {
                m124803a(th22, aVar);
            }
            m124798a((OutputStream) aVar);
            m124851f(aVar);
            try {
                C30702a.m124519a(aVar, "UTF-8", (ArrayList<String>) null);
            } catch (Throwable th23) {
                m124803a(th23, aVar);
            }
            if (f117571ag) {
                f117577h = r29;
                try {
                    aVar.write(m124880s("JAVADUMPFILES").getBytes("UTF-8"));
                } catch (Throwable th24) {
                    m124803a(th24, aVar);
                }
                f117577h = true;
            }
            try {
                aVar.flush();
            } catch (Throwable th25) {
                C30709g.m124597a(th25);
            }
            m124822b((OutputStream) aVar);
            try {
                aVar.flush();
            } catch (Throwable th26) {
                C30709g.m124597a(th26);
            }
            try {
                aVar.write("battery info:\n".getBytes("UTF-8"));
            } catch (Throwable th27) {
                m124803a(th27, aVar);
            }
            try {
                if (f117571ag) {
                    f117577h = r29;
                    aVar.write(m124880s("BATTERYINFO").getBytes("UTF-8"));
                    f117577h = true;
                } else {
                    StringBuilder sbM124782Y = m124782Y();
                    if (sbM124782Y != null) {
                        aVar.write(sbM124782Y.toString().getBytes("UTF-8"));
                    }
                }
            } catch (Throwable th28) {
                m124803a(th28, aVar);
            }
            m124798a((OutputStream) aVar);
            try {
                aVar.write("disk info:\n".getBytes("UTF-8"));
            } catch (Throwable th29) {
                m124803a(th29, aVar);
            }
        } catch (Throwable th30) {
            th = th30;
            j12 = 0;
            fileOutputStream = fileOutputStream2;
            aVar2 = aVar;
            m124803a(th, aVar2);
            if (j11 != j12) {
            }
            C30709g.m124595a(aVar2);
            C30709g.m124595a(fileOutputStream);
            if (!f117571ag) {
            }
            m124825b(!f117571ag ? m124789a(m124868m(str)) : str, "java");
            return str;
        }
        if (!f117571ag) {
            try {
                hashSet = new HashSet();
                strM124788a = m124788a(new File(C30709g.m124604b()));
            } catch (Throwable th31) {
                th = th31;
                i12 = i11;
            }
            if (!C30709g.m124602a(strM124788a) && !hashSet.contains(strM124788a) && !strM124788a.equals("/storage/emulated")) {
                hashSet.add(strM124788a);
                try {
                    statFs = new StatFs(strM124788a);
                    jM124785a = m124785a(statFs, "getBlockCountLong", "getBlockCount");
                    i12 = i11;
                    try {
                        jM124785a2 = m124785a(statFs, "getBlockSizeLong", "getBlockSize");
                    } catch (Throwable th32) {
                        th = th32;
                        fileOutputStream = fileOutputStream2;
                        try {
                            m124803a(th, aVar);
                            m124798a((OutputStream) aVar);
                            aVar.write("device status:\n".getBytes("UTF-8"));
                            if (f117571ag) {
                            }
                            m124798a((OutputStream) aVar);
                            m124832c(aVar);
                            m124838d(aVar);
                            C30702a.m124528b(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                            if (f117571ag) {
                            }
                            aVar.flush();
                            C30702a.m124518a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                            if (f117571ag) {
                            }
                            aVar.m124892a();
                            m124796a(aVar);
                            aVar.flush();
                            if (i12 != 0) {
                            }
                            C30709g.m124595a(aVar);
                        } catch (Throwable th33) {
                            th = th33;
                            aVar2 = aVar;
                            m124803a(th, aVar2);
                            if (j11 != j12) {
                            }
                            C30709g.m124595a(aVar2);
                            C30709g.m124595a(fileOutputStream);
                            if (!f117571ag) {
                            }
                            m124825b(!f117571ag ? m124789a(m124868m(str)) : str, "java");
                            return str;
                        }
                        C30709g.m124595a(fileOutputStream);
                        if (!f117571ag) {
                        }
                        m124825b(!f117571ag ? m124789a(m124868m(str)) : str, "java");
                        return str;
                    }
                } catch (Throwable unused) {
                }
                if ((jM124785a / 1024) * jM124785a2 >= FileUtil.LOCAL_REPORT_FILE_MAX_SIZE) {
                    long jM124785a3 = m124785a(statFs, "getAvailableBlocksLong", "getAvailableBlocks");
                    long jM124785a4 = m124785a(statFs, "getFreeBlocksLong", "getFreeBlocks");
                    try {
                        Locale locale = Locale.US;
                        fileOutputStream = fileOutputStream2;
                        try {
                            Object[] objArr = new Object[1];
                            objArr[r29] = strM124788a;
                            aVar.write(String.format(locale, "%s:\n", objArr).getBytes("UTF-8"));
                            double d11 = jM124785a * 1.0d;
                            double d12 = jM124785a2;
                            Object[] objArr2 = new Object[1];
                            objArr2[r29] = Long.valueOf((long) ((d11 * d12) / 1024.0d));
                            aVar.write(String.format(locale, "  total:      %d kB\n", objArr2).getBytes("UTF-8"));
                            Object[] objArr3 = new Object[1];
                            objArr3[r29] = Long.valueOf((long) (((jM124785a3 * 1.0d) * d12) / 1024.0d));
                            aVar.write(String.format(locale, "  available:  %d kB\n", objArr3).getBytes("UTF-8"));
                            Long lValueOf = Long.valueOf((long) (((jM124785a4 * 1.0d) * d12) / 1024.0d));
                            Object[] objArr4 = new Object[1];
                            objArr4[r29] = lValueOf;
                            aVar.write(String.format(locale, "  free:       %d kB\n", objArr4).getBytes("UTF-8"));
                            Object[] objArr5 = new Object[1];
                            objArr5[r29] = Long.valueOf(jM124785a2);
                            aVar.write(String.format(locale, "  block size: %d B\n\n", objArr5).getBytes("UTF-8"));
                        } catch (Throwable th34) {
                            th = th34;
                            try {
                                m124803a(th, aVar);
                            } catch (Throwable th35) {
                                th = th35;
                                m124803a(th, aVar);
                                m124798a((OutputStream) aVar);
                                aVar.write("device status:\n".getBytes("UTF-8"));
                                if (f117571ag) {
                                }
                                m124798a((OutputStream) aVar);
                                m124832c(aVar);
                                m124838d(aVar);
                                C30702a.m124528b(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                                if (f117571ag) {
                                }
                                aVar.flush();
                                C30702a.m124518a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                                if (f117571ag) {
                                }
                                aVar.m124892a();
                                m124796a(aVar);
                                aVar.flush();
                                if (i12 != 0) {
                                }
                                C30709g.m124595a(aVar);
                                C30709g.m124595a(fileOutputStream);
                                if (!f117571ag) {
                                }
                                m124825b(!f117571ag ? m124789a(m124868m(str)) : str, "java");
                                return str;
                            }
                            m124798a((OutputStream) aVar);
                            aVar.write("device status:\n".getBytes("UTF-8"));
                            if (f117571ag) {
                            }
                            m124798a((OutputStream) aVar);
                            m124832c(aVar);
                            m124838d(aVar);
                            C30702a.m124528b(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                            if (f117571ag) {
                            }
                            aVar.flush();
                            C30702a.m124518a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                            if (f117571ag) {
                            }
                            aVar.m124892a();
                            m124796a(aVar);
                            aVar.flush();
                            if (i12 != 0) {
                            }
                            C30709g.m124595a(aVar);
                            C30709g.m124595a(fileOutputStream);
                            if (!f117571ag) {
                            }
                            m124825b(!f117571ag ? m124789a(m124868m(str)) : str, "java");
                            return str;
                        }
                    } catch (Throwable th36) {
                        th = th36;
                        fileOutputStream = fileOutputStream2;
                    }
                } else {
                    fileOutputStream = fileOutputStream2;
                }
                m124798a((OutputStream) aVar);
                aVar.write("device status:\n".getBytes("UTF-8"));
                if (f117571ag) {
                    f117577h = r29;
                    aVar.write(m124880s("DEVICESTATUS").getBytes("UTF-8"));
                    f117577h = true;
                } else {
                    Locale locale2 = Locale.US;
                    Object[] objArr6 = new Object[1];
                    objArr6[r29] = Boolean.valueOf(C30709g.m124614e());
                    aVar.write(String.format(locale2, "has root: %s\n", objArr6).getBytes("UTF-8"));
                    String str3 = Build.TAGS;
                    String str4 = str3 != null ? str3 : "";
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("build tags: ");
                    sb2.append(str4);
                    if (C30709g.m124616f()) {
                        sb2.append(" (default root)");
                    }
                    sb2.append("\n");
                    aVar.write(sb2.toString().getBytes("UTF-8"));
                    String strM124618h = C30709g.m124618h();
                    if (C30709g.m124607b(strM124618h)) {
                        Object[] objArr7 = new Object[1];
                        objArr7[r29] = strM124618h;
                        aVar.write(String.format(locale2, "su binary: %s\n", objArr7).getBytes("UTF-8"));
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("su permission: ");
                        sb3.append(C30709g.m124617g() ? "valid (" : "invalid (");
                        sb3.append(C30709g.m124619i());
                        sb3.append(")\n");
                        aVar.write(sb3.toString().getBytes("UTF-8"));
                    }
                }
                m124798a((OutputStream) aVar);
                m124832c(aVar);
                m124838d(aVar);
                C30702a.m124528b(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                if (f117571ag) {
                    f117577h = r29;
                    try {
                        aVar.write(m124880s("JAVACACHEDINFOS").getBytes("UTF-8"));
                    } catch (Throwable th37) {
                        m124803a(th37, aVar);
                    }
                    f117577h = true;
                }
                aVar.flush();
                C30702a.m124518a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                if (f117571ag) {
                    f117577h = r29;
                    try {
                        aVar.write(m124880s("JAVACALLBACKINFOS").getBytes("UTF-8"));
                    } catch (Throwable th38) {
                        m124803a(th38, aVar);
                    }
                    f117577h = true;
                }
                aVar.m124892a();
                m124796a(aVar);
                aVar.flush();
                if (i12 != 0) {
                    m124821b(aVar);
                }
                C30709g.m124595a(aVar);
            }
            C30709g.m124595a(fileOutputStream);
            if (!f117571ag) {
                m124879r(str);
            }
            m124825b(!f117571ag ? m124789a(m124868m(str)) : str, "java");
            return str;
        }
        f117577h = r29;
        try {
            aVar.write(m124880s("FSSTAT").getBytes("UTF-8"));
        } catch (Throwable th39) {
            m124803a(th39, aVar);
        }
        f117577h = true;
        i12 = i11;
        fileOutputStream = fileOutputStream2;
        m124798a((OutputStream) aVar);
        aVar.write("device status:\n".getBytes("UTF-8"));
        if (f117571ag) {
        }
        m124798a((OutputStream) aVar);
        m124832c(aVar);
        m124838d(aVar);
        C30702a.m124528b(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
        if (f117571ag) {
        }
        aVar.flush();
        C30702a.m124518a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
        if (f117571ag) {
        }
        aVar.m124892a();
        m124796a(aVar);
        aVar.flush();
        if (i12 != 0) {
        }
        C30709g.m124595a(aVar);
        C30709g.m124595a(fileOutputStream);
        if (!f117571ag) {
        }
        m124825b(!f117571ag ? m124789a(m124868m(str)) : str, "java");
        return str;
    }

    /* renamed from: b */
    public static int m124816b(OutputStream outputStream, String str, int i11) {
        int i12;
        DataInputStream dataInputStream;
        int i13;
        DataInputStream dataInputStream2 = null;
        int i14 = 0;
        try {
            File file = new File(str);
            if (file.exists()) {
                byte[] bArrM124775R = m124775R();
                if (bArrM124775R == null) {
                    outputStream.write("(alloc buffer failed!)\n".getBytes("UTF-8"));
                    return 0;
                }
                dataInputStream = new DataInputStream(new FileInputStream(file));
                i13 = 0;
                i12 = 0;
                loop0: while (true) {
                    boolean z11 = false;
                    while (true) {
                        try {
                            int i15 = dataInputStream.read(bArrM124775R);
                            if (i15 == -1) {
                                break loop0;
                            }
                            i13 += i15;
                            int i16 = i11 - i12;
                            if (i15 <= i16 + 32) {
                                i16 = i15;
                            }
                            if (i16 > 0 && !z11) {
                                outputStream.write(bArrM124775R, 0, i16);
                                i12 += i16;
                            }
                            if (!z11) {
                                if (i16 < i15 || i12 >= i11) {
                                    z11 = true;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i14 = i12;
                            dataInputStream2 = dataInputStream;
                            try {
                                m124803a(th, outputStream);
                                C30709g.m124595a(dataInputStream2);
                                i12 = i14;
                                m124798a(outputStream);
                                return i12;
                            } finally {
                                C30709g.m124595a(dataInputStream2);
                            }
                        }
                    }
                }
            } else {
                outputStream.write(("file: '" + str + "' not exists!\n").getBytes("UTF-8"));
                dataInputStream = null;
                i13 = 0;
                i12 = 0;
            }
            if (i12 > 0) {
                outputStream.write("\n".getBytes("UTF-8"));
            }
            if (i12 < i13) {
                outputStream.write(String.format(Locale.US, "(truncated %d bytes)\n", Integer.valueOf(i13 - i12)).getBytes("UTF-8"));
            }
        } catch (Throwable th3) {
            th = th3;
        }
        m124798a(outputStream);
        return i12;
    }

    /* renamed from: b */
    public static void m124827b(boolean z11) {
        try {
            boolean zM124992t = C30716g.m124991s() && C30711b.m124678F() && !f117574d;
            if (!zM124992t) {
                zM124992t = C30716g.m124992t();
            }
            if (zM124992t) {
                if (z11) {
                    String strM124864k = m124864k();
                    if (C30709g.m124602a(strM124864k)) {
                        return;
                    }
                    m124863j();
                    m124801a(strM124864k, false, false);
                    return;
                }
                m124813a(true, false);
            }
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
        }
    }

    /* renamed from: b */
    private static boolean m124829b(File file) {
        int iIndexOf;
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(95);
        if (iLastIndexOf <= 0 || (iIndexOf = name.indexOf(46, iLastIndexOf)) <= 0) {
            return false;
        }
        String strSubstring = name.substring(iLastIndexOf + 1, iIndexOf);
        return "java".equals(strSubstring) || "ucebujava".equals(strSubstring) || "jni".equals(strSubstring) || "ucebujni".equals(strSubstring) || LogType.UNEXP_TYPE.equals(strSubstring) || "anr".equals(strSubstring);
    }

    /* renamed from: b */
    private static String m124818b(String str, boolean z11, boolean z12) {
        if (z11) {
            try {
                str = m124868m(str);
            } catch (Throwable th2) {
                C30709g.m124597a(th2);
            }
        }
        if (!z12) {
            return str;
        }
        try {
            return m124789a(str);
        } catch (Throwable th3) {
            C30709g.m124597a(th3);
            return str;
        }
    }

    /* renamed from: b */
    public static void m124826b(String str, String str2, boolean z11) {
        C30710h.m124639a(str, str2, false, z11);
    }

    /* renamed from: b */
    public static void m124824b(String str) {
        synchronized (f117594y) {
            f117593x = str;
            C30704b.m124553a(C30711b.m124728i(), str + "\n");
        }
    }

    /* renamed from: b */
    private static void m124825b(String str, String str2) {
        try {
            C30713d.m124752a(str, m124858h(), str2);
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
        }
    }

    /* renamed from: b */
    public static void m124820b(Context context) {
        if (C30716g.m124945N()) {
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
                intentFilter.addAction("android.intent.action.BATTERY_LOW");
                intentFilter.addAction("android.intent.action.BATTERY_OKAY");
                context.registerReceiver(f117554Q, intentFilter, null, C30708f.m124579a(1));
                f117555R = true;
            } catch (Throwable th2) {
                C30709g.m124597a(th2);
            }
        }
    }

    /* renamed from: b */
    public static void m124819b(int i11) {
        C30708f.m124584a(0, new RunnableC30707e(410), i11 * 1000);
    }

    /* renamed from: a */
    public static String m124789a(String str) {
        int iLastIndexOf;
        int iIndexOf;
        int i11;
        int iIndexOf2;
        File file;
        byte[] bArrM124615e;
        byte[] bArrM124567b;
        if (C30716g.m124997y() && (iLastIndexOf = str.lastIndexOf(47)) > 0 && (iIndexOf = str.indexOf(95, iLastIndexOf)) > iLastIndexOf && (iIndexOf2 = str.indexOf(95, (i11 = iIndexOf + 1))) > iIndexOf) {
            String strM124613d = C30709g.m124613d("CrashSDK" + str.substring(iLastIndexOf + 1, iIndexOf) + str.substring(i11, iIndexOf2));
            if (strM124613d != null && (bArrM124615e = C30709g.m124615e((file = new File(str)))) != null && bArrM124615e.length > 0) {
                try {
                    bArrM124567b = C30705c.m124567b(bArrM124615e, strM124613d.substring(0, 16).getBytes());
                } catch (Throwable th2) {
                    C30709g.m124597a(th2);
                    bArrM124567b = null;
                }
                if (bArrM124567b != null) {
                    String str2 = str + ".ec";
                    File file2 = new File(str2 + ".tmp");
                    if (C30709g.m124601a(file2, bArrM124567b)) {
                        if (!file2.renameTo(new File(str2))) {
                            file2.delete();
                            return str;
                        }
                        file.delete();
                        return str2;
                    }
                }
            }
        }
        return str;
    }

    /* renamed from: a */
    public static void m124803a(Throwable th2, OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.write("[DEBUG] CrashHandler occurred new exception:\n".getBytes("UTF-8"));
                th2.printStackTrace(new PrintStream(outputStream));
                outputStream.write("\n\n".getBytes("UTF-8"));
            } catch (Throwable th3) {
                C30709g.m124597a(th3);
            }
        }
        C30709g.m124597a(th2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:30|(3:32|(7:42|43|44|(1:46)|26|199|148)(7:34|(1:36)(3:37|(2:39|(1:41))(0)|43)|44|(0)(0)|26|199|148)|182)(1:47)|194|48|(12:50|(1:52)(1:56)|(1:58)|59|61|(5:63|(1:65)|66|(1:68)|69)|70|(1:72)(1:(1:78))|(1:80)(2:81|(11:86|(1:88)(1:89)|90|(8:92|(1:94)|95|110|(1:112)(2:114|(1:116)(2:117|(1:119)(2:120|(7:122|(1:124)(1:125)|(1:130)(1:129)|131|(5:133|(1:135)|136|(1:138)(1:139)|140)(2:142|(1:144))|141|(2:197|146)(3:147|198|148))(0))))|113|200|148)(1:96)|97|(2:99|(1:(3:104|105|95))(1:(3:109|105|95)))|110|(0)(0)|113|200|148)(1:85))|26|199|148)(0)|182) */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01ce, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01d7, code lost:
    
        com.p457uc.crashsdk.p458a.C30709g.m124597a(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0312 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:4:0x000c, B:6:0x0012, B:8:0x0021, B:11:0x003b, B:13:0x0041, B:14:0x0055, B:16:0x0065, B:18:0x006f, B:148:0x03f1, B:20:0x0077, B:22:0x0088, B:24:0x009a, B:27:0x00b9, B:29:0x00c7, B:32:0x00d3, B:44:0x0107, B:61:0x01da, B:63:0x01ee, B:65:0x01f2, B:66:0x01f4, B:68:0x01fa, B:69:0x01fc, B:70:0x0201, B:80:0x0224, B:81:0x023c, B:83:0x0242, B:85:0x024b, B:86:0x0252, B:88:0x0271, B:90:0x028b, B:92:0x029d, B:94:0x02ad, B:95:0x02bf, B:110:0x0301, B:114:0x0312, B:117:0x0320, B:120:0x032f, B:122:0x033d, B:124:0x034b, B:127:0x0353, B:131:0x0360, B:133:0x036c, B:135:0x0388, B:136:0x038d, B:138:0x039c, B:140:0x03ad, B:146:0x03da, B:139:0x03a5, B:142:0x03cc, B:144:0x03d2, B:97:0x02c7, B:99:0x02cd, B:102:0x02d5, B:104:0x02d9, B:105:0x02e7, B:107:0x02ee, B:109:0x02f2, B:74:0x020b, B:76:0x0219, B:78:0x021f, B:60:0x01d7, B:39:0x00f3, B:150:0x03fc, B:152:0x0403, B:154:0x040a, B:156:0x0411, B:158:0x0418, B:160:0x041f, B:166:0x0431, B:168:0x0438, B:170:0x043f, B:172:0x0446, B:164:0x042a, B:173:0x044c, B:48:0x0135, B:50:0x013b, B:52:0x0150), top: B:192:0x000c, outer: #2, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d0  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m124801a(String str, boolean z11, boolean z12) {
        File[] fileArr;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        StringBuilder sb2;
        String string;
        File file;
        char c11;
        boolean z13;
        boolean z14;
        C30703a.m124545a("crashsdk", "crashsdk uploading logs");
        synchronized (f117583n) {
            try {
            } catch (Throwable th2) {
                try {
                    C30709g.m124597a(th2);
                    if (z12) {
                    }
                } finally {
                    if (z12) {
                        f117584o.open();
                    }
                }
            }
            if (C30709g.m124607b(str)) {
                String strM124956Y = C30716g.m124956Y();
                File file2 = new File(strM124956Y);
                if (file2.exists()) {
                    File[] fileArrListFiles = file2.listFiles();
                    if (fileArrListFiles == null) {
                        C30703a.m124547b("List folder failed: " + strM124956Y);
                    } else {
                        int length = fileArrListFiles.length;
                        int i16 = 0;
                        int i17 = 0;
                        int i18 = 0;
                        int i19 = 0;
                        int i21 = 0;
                        int i22 = 0;
                        int i23 = 0;
                        int i24 = 0;
                        int i25 = 0;
                        boolean z15 = false;
                        boolean z16 = false;
                        boolean z17 = false;
                        while (true) {
                            if (i16 >= length) {
                                break;
                            }
                            File file3 = fileArrListFiles[i16];
                            if (file3.isFile()) {
                                String name = file3.getName();
                                fileArr = fileArrListFiles;
                                if (!name.endsWith(".tmp")) {
                                    i11 = length;
                                    if (file3.length() == 0) {
                                        i17++;
                                        C30709g.m124599a(file3);
                                    } else {
                                        if (z11) {
                                            long jCurrentTimeMillis = (System.currentTimeMillis() - file3.lastModified()) / 1000;
                                            if (jCurrentTimeMillis < 0) {
                                                c11 = 1;
                                                z13 = true;
                                                Locale locale = Locale.US;
                                                String name2 = file3.getName();
                                                Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                                                Boolean boolValueOf = Boolean.valueOf(z13);
                                                z14 = z13;
                                                i12 = i16;
                                                Object[] objArr = new Object[3];
                                                objArr[0] = name2;
                                                objArr[c11] = lValueOf;
                                                objArr[2] = boolValueOf;
                                                C30703a.m124544a(String.format(locale, "file: %s, modify interval: %d s, safe upload: %s", objArr));
                                                if (z14) {
                                                    i19++;
                                                }
                                                i16 = i12 + 1;
                                                fileArrListFiles = fileArr;
                                                length = i11;
                                            } else {
                                                if (jCurrentTimeMillis < 2) {
                                                    z13 = false;
                                                    c11 = 1;
                                                } else {
                                                    if (jCurrentTimeMillis < 5) {
                                                        c11 = 1;
                                                        if (file3.getName().endsWith(".log")) {
                                                            z13 = false;
                                                        }
                                                    }
                                                    z13 = true;
                                                }
                                                Locale locale2 = Locale.US;
                                                String name22 = file3.getName();
                                                Long lValueOf2 = Long.valueOf(jCurrentTimeMillis);
                                                Boolean boolValueOf2 = Boolean.valueOf(z13);
                                                z14 = z13;
                                                i12 = i16;
                                                Object[] objArr2 = new Object[3];
                                                objArr2[0] = name22;
                                                objArr2[c11] = lValueOf2;
                                                objArr2[2] = boolValueOf2;
                                                C30703a.m124544a(String.format(locale2, "file: %s, modify interval: %d s, safe upload: %s", objArr2));
                                                if (z14) {
                                                }
                                                i16 = i12 + 1;
                                                fileArrListFiles = fileArr;
                                                length = i11;
                                            }
                                        } else {
                                            i12 = i16;
                                        }
                                        if (C30716g.m124984l()) {
                                            Matcher matcher = Pattern.compile("([^_]+)_([^_]+)_([^_]+)\\.crashsdk").matcher(file3.getName());
                                            if (matcher.matches()) {
                                                file = new File(C30716g.m124956Y() + String.format(Locale.US, "%s%s_%s_%s.%s", m124862j(matcher.group(2)), m124870n(), m124774Q(), matcher.group(1), matcher.group(3)));
                                                C30703a.m124545a("crashsdk", "File " + file3.getPath() + " matches, rename to " + file.getPath());
                                                file3.renameTo(file);
                                            } else {
                                                file = file3;
                                            }
                                            if (file != file3) {
                                                i24++;
                                            }
                                            file3 = file;
                                            String path = file3.getPath();
                                            boolean[] zArrM124871n = m124871n(path);
                                            String strM124818b = m124818b(path, zArrM124871n[0], zArrM124871n[1]);
                                            if (path != strM124818b) {
                                                if (zArrM124871n[0]) {
                                                    i22++;
                                                }
                                                if (zArrM124871n[1]) {
                                                    i23++;
                                                }
                                                file3 = new File(strM124818b);
                                            }
                                            File fileM124748a = C30713d.m124748a(file3);
                                            if (fileM124748a == null) {
                                                fileM124748a = null;
                                            } else if (file3 != fileM124748a && !file3.getName().equals(fileM124748a.getName()) && file3.exists()) {
                                                file3.delete();
                                            }
                                            if (fileM124748a == null) {
                                                C30703a.m124547b("onBeforeUploadLog return null, skip upload: " + file3.getAbsolutePath());
                                            } else {
                                                int iM124934C = C30716g.m124934C();
                                                if (iM124934C <= 0 || fileM124748a.length() < iM124934C) {
                                                    d dVar = new d((byte) 0);
                                                    dVar.f117603b = 0L;
                                                    dVar.f117602a = System.currentTimeMillis();
                                                    String strM124778U = m124778U();
                                                    if (new File(strM124778U).exists()) {
                                                        i13 = i22;
                                                        m124809a(strM124778U, new RunnableC30707e(451, new Object[]{strM124778U, dVar}));
                                                    } else {
                                                        i13 = i22;
                                                    }
                                                    long jM124935D = C30716g.m124935D();
                                                    int iM124936E = C30716g.m124936E();
                                                    int iM124937F = C30716g.m124937F();
                                                    if (jM124935D >= 0) {
                                                        i14 = i23;
                                                        i15 = i24;
                                                        if (dVar.f117603b + fileM124748a.length() > jM124935D) {
                                                            dVar.f117606e = true;
                                                            string = "Reach max upload bytes: " + jM124935D;
                                                        }
                                                        C30703a.m124547b(string);
                                                        if (!dVar.f117606e) {
                                                            i24 = i15;
                                                            i23 = i14;
                                                            i22 = i13;
                                                            z15 = true;
                                                        } else if (dVar.f117608g) {
                                                            i24 = i15;
                                                            i23 = i14;
                                                            i22 = i13;
                                                            z16 = true;
                                                        } else if (dVar.f117607f) {
                                                            i24 = i15;
                                                            i23 = i14;
                                                            i22 = i13;
                                                            z17 = true;
                                                        } else {
                                                            String name3 = fileM124748a.getName();
                                                            if (name3.startsWith(m124773P())) {
                                                                String[] strArrSplit = name3.split("_", 10);
                                                                String str2 = strArrSplit.length == 9 ? strArrSplit[1] : null;
                                                                boolean z18 = str2 != null && str2.equals(C30716g.m124952U());
                                                                if (C30705c.m124557a(fileM124748a, fileM124748a.getName(), str)) {
                                                                    C30703a.m124546a("crashsdk", "Uploaded log: " + fileM124748a.getName(), null);
                                                                    if (z18) {
                                                                        C30715f.m124907a(13);
                                                                    }
                                                                    dVar.f117603b += fileM124748a.length();
                                                                    if (m124829b(fileM124748a)) {
                                                                        dVar.f117604c++;
                                                                    } else {
                                                                        dVar.f117605d++;
                                                                    }
                                                                    String strM124778U2 = m124778U();
                                                                    m124809a(strM124778U2, new RunnableC30707e(452, new Object[]{strM124778U2, dVar}));
                                                                    fileM124748a.delete();
                                                                    i25 = 0;
                                                                } else {
                                                                    i25++;
                                                                    if (z18) {
                                                                        C30715f.m124907a(14);
                                                                    }
                                                                }
                                                                if (i25 >= 3) {
                                                                    C30703a.m124546a("crashsdk", "Upload failed 3 times continuously, abort upload!", null);
                                                                    i24 = i15;
                                                                    i23 = i14;
                                                                    i22 = i13;
                                                                    break;
                                                                }
                                                                i24 = i15;
                                                                i23 = i14;
                                                                i22 = i13;
                                                                i16 = i12 + 1;
                                                                fileArrListFiles = fileArr;
                                                                length = i11;
                                                            }
                                                        }
                                                        i16 = i12 + 1;
                                                        fileArrListFiles = fileArr;
                                                        length = i11;
                                                    } else {
                                                        i14 = i23;
                                                        i15 = i24;
                                                    }
                                                    if (!C30716g.m124978f()) {
                                                        if (m124829b(fileM124748a)) {
                                                            if (iM124936E >= 0 && dVar.f117604c >= iM124936E) {
                                                                dVar.f117608g = true;
                                                                sb2 = new StringBuilder("Reach max upload builtin log count: ");
                                                                sb2.append(iM124936E);
                                                                string = sb2.toString();
                                                                C30703a.m124547b(string);
                                                            }
                                                        } else if (iM124937F >= 0 && dVar.f117605d >= iM124937F) {
                                                            dVar.f117607f = true;
                                                            sb2 = new StringBuilder("Reach max upload custom log count: ");
                                                            sb2.append(iM124937F);
                                                            string = sb2.toString();
                                                            C30703a.m124547b(string);
                                                        }
                                                    }
                                                    if (!dVar.f117606e) {
                                                    }
                                                    i16 = i12 + 1;
                                                    fileArrListFiles = fileArr;
                                                    length = i11;
                                                } else {
                                                    i21++;
                                                    C30709g.m124599a(fileM124748a);
                                                }
                                            }
                                            i16 = i12 + 1;
                                            fileArrListFiles = fileArr;
                                            length = i11;
                                        }
                                    }
                                } else if ((System.currentTimeMillis() - file3.lastModified()) / 1000 > 30) {
                                    i11 = length;
                                    C30703a.m124547b("delete legacy tmp file: " + name);
                                    i18++;
                                    C30709g.m124599a(file3);
                                }
                                i12 = i16;
                                i16 = i12 + 1;
                                fileArrListFiles = fileArr;
                                length = i11;
                            } else {
                                C30709g.m124599a(file3);
                                fileArr = fileArrListFiles;
                            }
                            i11 = length;
                            i12 = i16;
                            i16 = i12 + 1;
                            fileArrListFiles = fileArr;
                            length = i11;
                        }
                        if (i18 > 0) {
                            C30715f.m124908a(200, i18);
                        }
                        if (i17 > 0) {
                            C30715f.m124908a(15, i17);
                        }
                        if (i21 > 0) {
                            C30715f.m124908a(17, i21);
                        }
                        if (z15) {
                            C30715f.m124907a(19);
                        }
                        if (z16) {
                            C30715f.m124907a(20);
                        }
                        if (z17) {
                            C30715f.m124907a(21);
                        }
                        if (z15 || z16 || z17) {
                            C30715f.m124907a(18);
                        }
                        if (i22 > 0) {
                            C30715f.m124908a(24, i22);
                        }
                        if (i23 > 0) {
                            C30715f.m124908a(201, i23);
                        }
                        if (i24 > 0) {
                            C30715f.m124908a(25, i24);
                        }
                        if (i19 > 0) {
                            C30715f.m124908a(26, i19);
                        }
                    }
                } else {
                    C30703a.m124545a("crashsdk", "Folder not exist: " + strM124956Y);
                }
            } else {
                C30703a.m124545a("crashsdk", "upload url is empty!");
            }
        }
    }

    /* renamed from: a */
    public static boolean m124813a(boolean z11, boolean z12) {
        if (!f117574d) {
            if (C30711b.f117506d) {
                JNIBridge.set(1, true);
            }
            f117574d = true;
        }
        try {
            String strM124864k = m124864k();
            if (C30709g.m124602a(strM124864k)) {
                C30703a.m124545a("crashsdk", "CrashHandler url is empty!");
                return false;
            }
            if (C30708f.m124583a(z11 ? 1 : 0, new RunnableC30707e(406, new Object[]{strM124864k, Boolean.valueOf(z12), Boolean.valueOf(z11)})) && z11) {
                ConditionVariable conditionVariable = f117584o;
                conditionVariable.close();
                if (!conditionVariable.block(3000L)) {
                    C30703a.m124545a("crashsdk", "timeout to wait for uploading");
                    return false;
                }
            }
            return true;
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* renamed from: a */
    private static boolean m124809a(String str, RunnableC30707e runnableC30707e) {
        boolean zM124578a;
        FileChannel channel;
        Exception e11;
        synchronized (f117585p) {
            File file = new File(str);
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (Exception e12) {
                    C30709g.m124597a(e12);
                }
            }
            ?? r52 = 0;
            fileLockLock = null;
            FileLock fileLockLock = null;
            zM124578a = false;
            try {
                try {
                    try {
                        channel = new RandomAccessFile(file, "rw").getChannel();
                    } catch (Throwable th2) {
                        th = th2;
                        r52 = file;
                        C30709g.m124595a((Closeable) r52);
                        throw th;
                    }
                } catch (Exception e13) {
                    try {
                        C30709g.m124597a(e13);
                        channel = null;
                    } catch (Exception e14) {
                        channel = null;
                        e11 = e14;
                        C30709g.m124597a(e11);
                        C30709g.m124595a(channel);
                        return zM124578a;
                    }
                }
                if (channel != null) {
                    try {
                        fileLockLock = channel.lock();
                    } catch (Exception e15) {
                        try {
                            C30709g.m124597a(e15);
                        } catch (Exception e16) {
                            e11 = e16;
                            C30709g.m124597a(e11);
                            C30709g.m124595a(channel);
                            return zM124578a;
                        }
                    }
                }
                try {
                    zM124578a = runnableC30707e.m124578a();
                    C30709g.m124595a(channel);
                } finally {
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (Exception e17) {
                            C30709g.m124597a(e17);
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                C30709g.m124595a((Closeable) r52);
                throw th;
            }
        }
        return zM124578a;
    }

    /* renamed from: a */
    private static boolean m124810a(String str, d dVar) {
        String strM124589a = C30709g.m124589a(new File(str), 64, false);
        if (strM124589a == null) {
            return false;
        }
        try {
            Matcher matcher = Pattern.compile("(\\d+)\\s+(\\d+)\\s+(\\d+)\\s+(\\d+)").matcher(strM124589a);
            if (matcher.find()) {
                long j11 = Long.parseLong(matcher.group(1));
                if (System.currentTimeMillis() - j11 < 86400000) {
                    dVar.f117603b = Long.parseLong(matcher.group(2));
                    dVar.f117604c = Integer.parseInt(matcher.group(3));
                    dVar.f117605d = Integer.parseInt(matcher.group(4));
                    dVar.f117602a = j11;
                }
            }
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* renamed from: a */
    public static boolean m124812a(StringBuffer stringBuffer, String str, long j11, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3, String str2) {
        long jNativeClientCreateConnection;
        boolean z11;
        long j12;
        boolean zM124808a;
        if (f117573c.get()) {
            C30703a.m124547b("Processing java crash, skip generate custom log: " + str);
            return false;
        }
        boolean z12 = f117571ag || C30711b.m124684L();
        if (!z12 && !C30706d.m124575e()) {
            C30703a.m124549c("DEBUG", C30706d.m124572b());
            return false;
        }
        if (!m124841d(str)) {
            C30703a.m124550d("DEBUG", "custom log sample miss: " + str);
            return false;
        }
        if (m124814aa()) {
            C30703a.m124547b("Processing native crash, skip generate custom log: " + str);
            return false;
        }
        if (stringBuffer == null || str == null) {
            return false;
        }
        String strM124789a = C30716g.m124956Y() + m124865k(str);
        ?? r12 = (j11 & 32) != 0 ? 1 : 0;
        if (z12) {
            jNativeClientCreateConnection = C30711b.f117506d ? JNIBridge.nativeClientCreateConnection(strM124789a, "custom", str, r12) : 0L;
            if (jNativeClientCreateConnection == 0) {
                C30703a.m124550d("DEBUG", "skip custom log: " + str);
                return false;
            }
        } else {
            if (m124811a(m124858h(), str, (boolean) r12)) {
                return false;
            }
            C30716g.m124961a();
            m124805a(false);
            jNativeClientCreateConnection = 0;
        }
        synchronized (f117586q) {
            z11 = r12;
            j12 = jNativeClientCreateConnection;
            zM124808a = m124808a(strM124789a, j12, stringBuffer, str, j11, arrayList, arrayList2, arrayList3, str2);
        }
        if (zM124808a && !z12) {
            m124826b(m124858h(), str, z11);
        }
        if (j12 != 0) {
            JNIBridge.nativeClientCloseConnection(j12);
        }
        if (!zM124808a) {
            return false;
        }
        if (!z12) {
            m124879r(strM124789a);
        }
        if (!z12) {
            strM124789a = m124789a(m124868m(strM124789a));
        }
        m124825b(strM124789a, str);
        if (z11 && !z12) {
            try {
                m124813a(true, false);
            } catch (Throwable th2) {
                C30709g.m124597a(th2);
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m124811a(String str, String str2, boolean z11) {
        if (!m124873o(str2)) {
            return false;
        }
        C30710h.m124639a(str, str2, true, z11);
        C30703a.m124547b(String.format(Locale.US, "Custom log '%s' has reach max count!", str2));
        return true;
    }

    /* renamed from: a */
    private static void m124797a(a aVar, String str, long j11) {
        String strNativeDumpThreads;
        String str2 = null;
        if (C30711b.f117506d) {
            try {
                aVar.flush();
            } catch (Throwable th2) {
                C30709g.m124597a(th2);
            }
            strNativeDumpThreads = JNIBridge.nativeDumpThreads(str, j11);
            if (f117571ag || strNativeDumpThreads == null || strNativeDumpThreads.length() >= 512 || !strNativeDumpThreads.startsWith("/") || strNativeDumpThreads.indexOf(10) >= 0) {
                str2 = strNativeDumpThreads;
            } else {
                if (!new File(strNativeDumpThreads).exists()) {
                    str2 = "Can not found " + strNativeDumpThreads;
                }
                String str3 = str2;
                str2 = strNativeDumpThreads;
                strNativeDumpThreads = str3;
            }
        } else {
            strNativeDumpThreads = "Native not initialized, skip dump!";
        }
        if (strNativeDumpThreads != null) {
            try {
                aVar.write(strNativeDumpThreads.getBytes("UTF-8"));
                aVar.write("\n".getBytes("UTF-8"));
            } catch (Throwable th3) {
                C30709g.m124597a(th3);
            }
            m124798a((OutputStream) aVar);
        } else if (str2 != null && !f117571ag) {
            m124816b(aVar, str2, 1048576);
            File file = new File(str2);
            if (file.exists()) {
                file.delete();
            }
        }
        try {
            aVar.flush();
        } catch (Throwable th4) {
            C30709g.m124597a(th4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0150 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0045 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m124808a(String str, long j11, StringBuffer stringBuffer, String str2, long j12, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3, String str3) {
        FileOutputStream fileOutputStream;
        a aVar;
        ArrayList<String> arrayList4;
        if (j11 == 0) {
            try {
                fileOutputStream = new FileOutputStream(str);
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
                aVar = null;
                C30709g.m124597a(th);
                if (aVar == null) {
                }
            }
        } else {
            fileOutputStream = null;
        }
        try {
            aVar = new a(j11, fileOutputStream);
            try {
                synchronized (f117588s) {
                    try {
                        f117590u = str;
                        if (C30711b.f117506d) {
                            JNIBridge.set(126, f117590u);
                        }
                    } finally {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                C30709g.m124597a(th);
                if (aVar == null) {
                }
            }
        } catch (Throwable th4) {
            th = th4;
            aVar = null;
        }
        if (aVar == null) {
            return false;
        }
        if ((j12 & 1) != 0) {
            try {
                m124823b(aVar, str, str2);
            } finally {
                try {
                    arrayList4 = f117588s;
                    synchronized (arrayList4) {
                    }
                } finally {
                }
            }
        }
        try {
            aVar.write(stringBuffer.toString().getBytes());
            aVar.write("\n".getBytes("UTF-8"));
            aVar.flush();
        } catch (Throwable th5) {
            m124803a(th5, aVar);
        }
        m124798a((OutputStream) aVar);
        if ((j12 & 4) != 0) {
            m124822b((OutputStream) aVar);
            try {
                aVar.flush();
            } catch (Throwable th6) {
                C30709g.m124597a(th6);
            }
        }
        if (arrayList != null && arrayList.size() > 0) {
            C30702a.m124519a(aVar, "UTF-8", arrayList);
        }
        if (arrayList2 != null && arrayList2.size() > 0) {
            C30702a.m124518a(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", arrayList2);
        }
        if (arrayList3 != null && arrayList3.size() > 0) {
            C30702a.m124528b(aVar, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", arrayList3);
        }
        if (str3 != null) {
            try {
                aVar.flush();
            } catch (Throwable th7) {
                m124803a(th7, aVar);
            }
            try {
                aVar.write("threads dump:\n".getBytes("UTF-8"));
            } catch (Throwable th8) {
                m124803a(th8, aVar);
            }
            f117577h = false;
            f117592w = str3;
            try {
                m124797a(aVar, str3, j11);
            } catch (Throwable th9) {
                m124803a(th9, aVar);
            }
            f117592w = null;
            f117577h = true;
        }
        if ((j12 & 8) != 0 && j11 == 0) {
            try {
                aVar.flush();
            } catch (Throwable th10) {
                m124803a(th10, aVar);
            }
            try {
                aVar.write("all threads dump:\n".getBytes("UTF-8"));
            } catch (Throwable th11) {
                m124803a(th11, aVar);
            }
            f117591v = true;
            try {
                m124797a(aVar, "all", 0L);
            } catch (Throwable th12) {
                m124803a(th12, aVar);
            }
            f117591v = false;
        }
        if ((j12 & 16) != 0) {
            m124845e(aVar);
        }
        if ((j12 & 2) != 0) {
            aVar.m124892a();
            m124796a(aVar);
        }
        if (j11 != 0) {
            m124821b(aVar);
        }
        try {
            arrayList4 = f117588s;
            synchronized (arrayList4) {
                try {
                    f117589t++;
                    String str4 = f117590u;
                    if (str4 != null) {
                        arrayList4.add(str4);
                        if (arrayList4.size() > 3) {
                            arrayList4.remove(0);
                        }
                        if (C30711b.f117506d) {
                            JNIBridge.set(127, f117590u);
                        }
                        f117590u = null;
                    }
                    if (C30711b.f117506d) {
                        JNIBridge.set(25, f117589t);
                    }
                } finally {
                }
            }
        } catch (Throwable th13) {
            C30709g.m124597a(th13);
        }
        return true;
    }

    /* renamed from: a */
    private static String m124792a(Date date) {
        return String.format(Locale.US, "%d%02d%02d%02d%02d%02d", Integer.valueOf(date.getYear() + 1900), Integer.valueOf(date.getMonth() + 1), Integer.valueOf(date.getDate()), Integer.valueOf(date.getHours()), Integer.valueOf(date.getMinutes()), Integer.valueOf(date.getSeconds()));
    }

    /* renamed from: a */
    public static void m124800a(OutputStream outputStream, String str, String str2, int i11, boolean z11, boolean z12) {
        f117577h = false;
        try {
            outputStream.write(String.format(Locale.US, "$^%s`%s`%d`%d,%d^$", str, str2, Integer.valueOf(i11), Integer.valueOf(z11 ? 1 : 0), Integer.valueOf(z12 ? 1 : 0)).getBytes("UTF-8"));
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
        }
        f117577h = true;
        m124798a(outputStream);
    }

    /* renamed from: a */
    public static void m124799a(OutputStream outputStream, String str, String str2) {
        f117577h = false;
        try {
            outputStream.write(String.format(Locale.US, "$^%s`%s^$", str, str2).getBytes("UTF-8"));
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
        }
        f117577h = true;
    }

    /* renamed from: a */
    public static void m124795a(Context context) {
        try {
            if (m124779V()) {
                context.registerReceiver(new c((byte) 0), new IntentFilter("android.intent.action.ANR"), null, C30708f.m124579a(3));
            }
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:178:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0591 A[Catch: all -> 0x05a4, TRY_LEAVE, TryCatch #2 {all -> 0x05a4, blocks: (B:425:0x057a, B:427:0x0591), top: B:531:0x057a }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x064e A[DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0669 A[DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:523:0x06a3 A[DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0224 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:554:0x05b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:620:0x04fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:647:? A[DONT_GENERATE, FINALLY_INSNS, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e1 A[Catch: all -> 0x0576, TRY_ENTER, TRY_LEAVE, TryCatch #33 {all -> 0x0576, blocks: (B:10:0x0023, B:71:0x00e1, B:116:0x0163, B:119:0x0195, B:122:0x01a4, B:126:0x01af, B:123:0x01aa), top: B:590:0x0023, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0124  */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v8, types: [long] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m124889a(Thread thread, Throwable th2, boolean z11) {
        long j11;
        long j12;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean zM124981i;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        boolean z15;
        boolean zM124981i2;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2;
        boolean zM124993u;
        String string;
        boolean z16;
        boolean zM124981i3;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler3;
        boolean z17;
        boolean zM124981i4;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler4;
        boolean z18;
        boolean z19;
        boolean zM124981i5;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler5;
        boolean z21;
        boolean zM124981i6;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler6;
        boolean z22;
        boolean zM124981i7;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler7;
        String strM124979g;
        StringBuilder sb2;
        boolean z23;
        boolean zM124981i8;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler8;
        boolean z24 = (f117571ag && C30711b.f117506d) || C30711b.m124684L();
        try {
            if (f117573c.getAndSet(true)) {
                try {
                    if (Process.myPid() > 0) {
                        C30703a.m124550d("DEBUG", "another thread is generating java report!");
                        C30703a.m124550d("DEBUG", "current thread exception is:");
                        m124802a(th2);
                        if (C30716g.m124982j()) {
                            int i11 = 0;
                            while (!f117559V) {
                                try {
                                    Thread.sleep(1000L);
                                } catch (Throwable th3) {
                                    C30709g.m124597a(th3);
                                }
                                i11++;
                                if (i11 >= 4) {
                                    break;
                                }
                            }
                            Process.killProcess(Process.myPid());
                        }
                        if (z11) {
                            try {
                                if (!C30716g.m124991s() || z24) {
                                    z15 = false;
                                } else {
                                    try {
                                        m124813a(true, false);
                                        z15 = true;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        z15 = true;
                                        C30709g.m124597a(th);
                                        if (!z15) {
                                            m124827b(false);
                                        }
                                        C30715f.m124924c(false);
                                        zM124981i2 = C30716g.m124981i();
                                        if (!C30706d.m124575e()) {
                                        }
                                        C30703a.m124545a("crashsdk", "Call java default handler: " + zM124981i2);
                                        if (zM124981i2) {
                                            uncaughtExceptionHandler2.uncaughtException(thread, th2);
                                        }
                                        if (C30711b.m124674B()) {
                                            C30711b.m124715b(C30709g.m124588a());
                                        }
                                        f117559V = true;
                                        if (Process.myPid() > 0) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                z15 = false;
                            }
                            if (!z15 && !z24) {
                                m124827b(false);
                            }
                            try {
                                C30715f.m124924c(false);
                            } catch (Throwable th6) {
                                C30709g.m124597a(th6);
                            }
                            try {
                                zM124981i2 = C30716g.m124981i();
                                if (!C30706d.m124575e()) {
                                    zM124981i2 = true;
                                }
                                C30703a.m124545a("crashsdk", "Call java default handler: " + zM124981i2);
                                if (zM124981i2 && (uncaughtExceptionHandler2 = f117557T) != null) {
                                    uncaughtExceptionHandler2.uncaughtException(thread, th2);
                                }
                                if (C30711b.m124674B() && !z24) {
                                    C30711b.m124715b(C30709g.m124588a());
                                }
                            } catch (Throwable th7) {
                                C30709g.m124597a(th7);
                            }
                            f117559V = true;
                            if (Process.myPid() > 0 || !C30716g.m124982j()) {
                                return;
                            }
                        }
                    } else {
                        f117558U = th2;
                        if (!z24 && !C30706d.m124575e()) {
                            C30703a.m124549c("DEBUG", C30706d.m124572b());
                            if (z11) {
                                try {
                                    if (!C30716g.m124991s() || z24) {
                                        z23 = false;
                                    } else {
                                        try {
                                            m124813a(true, false);
                                            z23 = true;
                                        } catch (Throwable th8) {
                                            th = th8;
                                            z23 = true;
                                            C30709g.m124597a(th);
                                            if (!z23) {
                                                m124827b(false);
                                            }
                                            C30715f.m124924c(false);
                                            zM124981i8 = C30716g.m124981i();
                                            if (!C30706d.m124575e()) {
                                            }
                                            C30703a.m124545a("crashsdk", "Call java default handler: " + zM124981i8);
                                            if (zM124981i8) {
                                                uncaughtExceptionHandler8.uncaughtException(thread, th2);
                                            }
                                            if (C30711b.m124674B()) {
                                                C30711b.m124715b(C30709g.m124588a());
                                            }
                                            f117559V = true;
                                            if (Process.myPid() > 0) {
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    z23 = false;
                                }
                                if (!z23 && !z24) {
                                    m124827b(false);
                                }
                                try {
                                    C30715f.m124924c(false);
                                } catch (Throwable th10) {
                                    C30709g.m124597a(th10);
                                }
                                try {
                                    zM124981i8 = C30716g.m124981i();
                                    if (!C30706d.m124575e()) {
                                        zM124981i8 = true;
                                    }
                                    C30703a.m124545a("crashsdk", "Call java default handler: " + zM124981i8);
                                    if (zM124981i8 && (uncaughtExceptionHandler8 = f117557T) != null) {
                                        uncaughtExceptionHandler8.uncaughtException(thread, th2);
                                    }
                                    if (C30711b.m124674B() && !z24) {
                                        C30711b.m124715b(C30709g.m124588a());
                                    }
                                } catch (Throwable th11) {
                                    C30709g.m124597a(th11);
                                }
                                f117559V = true;
                                if (Process.myPid() > 0 || !C30716g.m124982j()) {
                                    return;
                                }
                            }
                        } else {
                            C30703a.m124550d("DEBUG", "encryptLog: " + C30716g.m124997y() + ", zipCrashLog: " + C30716g.m124997y());
                            if (C30716g.f117618a != null) {
                                C30703a.m124550d("DEBUG", "the set zip log to false stack is:");
                                C30716g.f117618a.printStackTrace();
                            }
                            if (C30716g.f117619b != null) {
                                C30703a.m124550d("DEBUG", "the set encrypt to true stack is:");
                                C30716g.f117619b.printStackTrace();
                            }
                            C30703a.m124550d("DEBUG", "begin to generate java report");
                            try {
                                m124771N();
                            } catch (Throwable th12) {
                                C30709g.m124597a(th12);
                            }
                            try {
                                zM124993u = C30716g.m124993u();
                                try {
                                    strM124979g = C30716g.m124979g();
                                    if (strM124979g == null || strM124979g.equals("")) {
                                        strM124979g = m124865k(m124776S());
                                    }
                                    sb2 = new StringBuilder();
                                    j11 = 0;
                                } catch (Throwable th13) {
                                    th = th13;
                                    j11 = 0;
                                }
                                try {
                                    sb2.append(C30716g.m124956Y());
                                    sb2.append(strM124979g);
                                    string = sb2.toString();
                                    z12 = false;
                                } catch (Throwable th14) {
                                    th = th14;
                                    try {
                                        C30703a.m124550d("DEBUG", "get java log name failed: " + th);
                                        m124802a(th);
                                        C30703a.m124550d("DEBUG", "original exception is: " + th2);
                                        m124802a(th2);
                                        string = null;
                                        z12 = true;
                                        j12 = "omit java crash";
                                        try {
                                            if (z24) {
                                            }
                                        } catch (Throwable th15) {
                                            th = th15;
                                            j12 = j11;
                                            try {
                                                C30703a.m124550d("DEBUG", "exception occurs while java log: " + th);
                                                m124802a(th);
                                                if (!z12) {
                                                    C30703a.m124550d("DEBUG", "original exception is: " + th2);
                                                    m124802a(th2);
                                                }
                                                if (j12 != j11 && C30711b.f117506d) {
                                                    JNIBridge.nativeClientCloseConnection(j12);
                                                }
                                                if (!z11) {
                                                    try {
                                                        if (!C30716g.m124991s() || z24) {
                                                            z14 = false;
                                                        } else {
                                                            try {
                                                                m124813a(true, false);
                                                                z14 = true;
                                                            } catch (Throwable th16) {
                                                                th = th16;
                                                                z13 = true;
                                                                C30709g.m124597a(th);
                                                                if (!z13 && !z24) {
                                                                    m124827b(false);
                                                                }
                                                                C30715f.m124924c(false);
                                                                zM124981i = C30716g.m124981i();
                                                                if (!C30706d.m124575e()) {
                                                                    zM124981i = true;
                                                                }
                                                                C30703a.m124545a("crashsdk", "Call java default handler: " + zM124981i);
                                                                if (zM124981i && (uncaughtExceptionHandler = f117557T) != null) {
                                                                    uncaughtExceptionHandler.uncaughtException(thread, th2);
                                                                }
                                                                if (C30711b.m124674B() && !z24) {
                                                                    C30711b.m124715b(C30709g.m124588a());
                                                                }
                                                                f117559V = true;
                                                                if (Process.myPid() > 0 || !C30716g.m124982j()) {
                                                                    return;
                                                                }
                                                                Process.killProcess(Process.myPid());
                                                            }
                                                        }
                                                        z13 = z14;
                                                    } catch (Throwable th17) {
                                                        th = th17;
                                                        z13 = false;
                                                    }
                                                    if (!z13) {
                                                        m124827b(false);
                                                    }
                                                    try {
                                                        C30715f.m124924c(false);
                                                    } catch (Throwable th18) {
                                                        C30709g.m124597a(th18);
                                                    }
                                                    try {
                                                        zM124981i = C30716g.m124981i();
                                                        if (!C30706d.m124575e()) {
                                                        }
                                                        C30703a.m124545a("crashsdk", "Call java default handler: " + zM124981i);
                                                        if (zM124981i) {
                                                            uncaughtExceptionHandler.uncaughtException(thread, th2);
                                                        }
                                                        if (C30711b.m124674B()) {
                                                            C30711b.m124715b(C30709g.m124588a());
                                                        }
                                                    } catch (Throwable th19) {
                                                        C30709g.m124597a(th19);
                                                    }
                                                    f117559V = true;
                                                    if (Process.myPid() > 0) {
                                                        return;
                                                    } else {
                                                        return;
                                                    }
                                                }
                                                Process.killProcess(Process.myPid());
                                            } finally {
                                            }
                                        }
                                    } catch (Throwable th20) {
                                        th = th20;
                                        j12 = j11;
                                        z12 = false;
                                        C30703a.m124550d("DEBUG", "exception occurs while java log: " + th);
                                        m124802a(th);
                                        if (!z12) {
                                        }
                                        if (j12 != j11) {
                                        }
                                        if (!z11) {
                                        }
                                        Process.killProcess(Process.myPid());
                                    }
                                    Process.killProcess(Process.myPid());
                                }
                            } catch (Throwable th21) {
                                th = th21;
                                j11 = 0;
                                zM124993u = false;
                            }
                            j12 = "omit java crash";
                            try {
                                if (z24) {
                                    try {
                                        C30716g.m124961a();
                                        try {
                                            if (C30711b.m124674B()) {
                                                C30715f.m124907a(3);
                                            } else {
                                                C30715f.m124907a(4);
                                            }
                                        } catch (Throwable th22) {
                                            C30709g.m124597a(th22);
                                        }
                                    } catch (Throwable th23) {
                                        C30709g.m124597a(th23);
                                    }
                                    try {
                                        new File(C30711b.m124712b()).createNewFile();
                                    } catch (Throwable th24) {
                                        C30709g.m124597a(th24);
                                    }
                                    if (zM124993u) {
                                        C30703a.m124550d("DEBUG", "omit java crash");
                                        if (z11) {
                                            try {
                                                if (!C30716g.m124991s() || z24) {
                                                    z17 = false;
                                                } else {
                                                    try {
                                                        m124813a(true, false);
                                                        z17 = true;
                                                    } catch (Throwable th25) {
                                                        th = th25;
                                                        z17 = true;
                                                        C30709g.m124597a(th);
                                                        if (!z17) {
                                                            m124827b(false);
                                                        }
                                                        C30715f.m124924c(false);
                                                        zM124981i4 = C30716g.m124981i();
                                                        if (!C30706d.m124575e()) {
                                                        }
                                                        C30703a.m124545a("crashsdk", "Call java default handler: " + zM124981i4);
                                                        if (zM124981i4) {
                                                            uncaughtExceptionHandler4.uncaughtException(thread, th2);
                                                        }
                                                        if (C30711b.m124674B()) {
                                                            C30711b.m124715b(C30709g.m124588a());
                                                        }
                                                        f117559V = true;
                                                        if (Process.myPid() > 0) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th26) {
                                                th = th26;
                                                z17 = false;
                                            }
                                            if (!z17 && !z24) {
                                                m124827b(false);
                                            }
                                            try {
                                                C30715f.m124924c(false);
                                            } catch (Throwable th27) {
                                                C30709g.m124597a(th27);
                                            }
                                            try {
                                                zM124981i4 = C30716g.m124981i();
                                                if (!C30706d.m124575e()) {
                                                    zM124981i4 = true;
                                                }
                                                C30703a.m124545a("crashsdk", "Call java default handler: " + zM124981i4);
                                                if (zM124981i4 && (uncaughtExceptionHandler4 = f117557T) != null) {
                                                    uncaughtExceptionHandler4.uncaughtException(thread, th2);
                                                }
                                                if (C30711b.m124674B() && !z24) {
                                                    C30711b.m124715b(C30709g.m124588a());
                                                }
                                            } catch (Throwable th28) {
                                                C30709g.m124597a(th28);
                                            }
                                            f117559V = true;
                                            if (Process.myPid() > 0 || !C30716g.m124982j()) {
                                                return;
                                            }
                                        }
                                    } else if (!m124841d("java")) {
                                        C30703a.m124550d("DEBUG", "java log sample miss");
                                        if (z11) {
                                            try {
                                                if (!C30716g.m124991s() || z24) {
                                                    z16 = false;
                                                } else {
                                                    try {
                                                        m124813a(true, false);
                                                        z16 = true;
                                                    } catch (Throwable th29) {
                                                        th = th29;
                                                        z16 = true;
                                                        C30709g.m124597a(th);
                                                        if (!z16) {
                                                            m124827b(false);
                                                        }
                                                        C30715f.m124924c(false);
                                                        zM124981i3 = C30716g.m124981i();
                                                        if (!C30706d.m124575e()) {
                                                        }
                                                        C30703a.m124545a("crashsdk", "Call java default handler: " + zM124981i3);
                                                        if (zM124981i3) {
                                                            uncaughtExceptionHandler3.uncaughtException(thread, th2);
                                                        }
                                                        if (C30711b.m124674B()) {
                                                            C30711b.m124715b(C30709g.m124588a());
                                                        }
                                                        f117559V = true;
                                                        if (Process.myPid() > 0) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th30) {
                                                th = th30;
                                                z16 = false;
                                            }
                                            if (!z16 && !z24) {
                                                m124827b(false);
                                            }
                                            try {
                                                C30715f.m124924c(false);
                                            } catch (Throwable th31) {
                                                C30709g.m124597a(th31);
                                            }
                                            try {
                                                zM124981i3 = C30716g.m124981i();
                                                if (!C30706d.m124575e()) {
                                                    zM124981i3 = true;
                                                }
                                                C30703a.m124545a("crashsdk", "Call java default handler: " + zM124981i3);
                                                if (zM124981i3 && (uncaughtExceptionHandler3 = f117557T) != null) {
                                                    uncaughtExceptionHandler3.uncaughtException(thread, th2);
                                                }
                                                if (C30711b.m124674B() && !z24) {
                                                    C30711b.m124715b(C30709g.m124588a());
                                                }
                                            } catch (Throwable th32) {
                                                C30709g.m124597a(th32);
                                            }
                                            f117559V = true;
                                            if (Process.myPid() > 0 || !C30716g.m124982j()) {
                                                return;
                                            }
                                        }
                                    } else {
                                        j12 = j11;
                                        boolean z25 = th2 instanceof OutOfMemoryError;
                                        m124791a(th2, string, j12, z25);
                                        C30703a.m124550d("DEBUG", "generate java report finished");
                                        if (C30711b.m124684L() && z25) {
                                            try {
                                                if (C30716g.m124983k()) {
                                                    String name = new File(string).getName();
                                                    String strM124957Z = C30716g.m124957Z();
                                                    File file = new File(strM124957Z);
                                                    if (!file.exists()) {
                                                        file.mkdirs();
                                                    }
                                                    String str = String.format(Locale.US, "%s%s.hprof", strM124957Z, name);
                                                    C30703a.m124550d("DEBUG", "begin dump hprof: " + str);
                                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                                    try {
                                                        Debug.dumpHprofData(str);
                                                    } catch (Throwable th33) {
                                                        C30709g.m124597a(th33);
                                                    }
                                                    C30703a.m124550d("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                                                }
                                                if (j12 != j11) {
                                                    JNIBridge.nativeClientCloseConnection(j12);
                                                }
                                                if (z11) {
                                                }
                                            } catch (Throwable th34) {
                                                th = th34;
                                                C30703a.m124550d("DEBUG", "exception occurs while java log: " + th);
                                                m124802a(th);
                                                if (!z12) {
                                                }
                                                if (j12 != j11) {
                                                }
                                                if (!z11) {
                                                }
                                                Process.killProcess(Process.myPid());
                                            }
                                        } else {
                                            if (j12 != j11 && C30711b.f117506d) {
                                                JNIBridge.nativeClientCloseConnection(j12);
                                            }
                                            if (z11) {
                                                try {
                                                    if (!C30716g.m124991s() || z24) {
                                                        z19 = false;
                                                    } else {
                                                        try {
                                                            m124813a(true, false);
                                                            z19 = true;
                                                        } catch (Throwable th35) {
                                                            th = th35;
                                                            z18 = true;
                                                            C30709g.m124597a(th);
                                                            if (!z18) {
                                                                m124827b(false);
                                                            }
                                                            C30715f.m124924c(false);
                                                            zM124981i5 = C30716g.m124981i();
                                                            if (!C30706d.m124575e()) {
                                                            }
                                                            C30703a.m124545a("crashsdk", "Call java default handler: " + zM124981i5);
                                                            if (zM124981i5) {
                                                                uncaughtExceptionHandler5.uncaughtException(thread, th2);
                                                            }
                                                            if (C30711b.m124674B()) {
                                                                C30711b.m124715b(C30709g.m124588a());
                                                            }
                                                            f117559V = true;
                                                            if (Process.myPid() > 0) {
                                                                return;
                                                            } else {
                                                                return;
                                                            }
                                                        }
                                                    }
                                                    z18 = z19;
                                                } catch (Throwable th36) {
                                                    th = th36;
                                                    z18 = false;
                                                }
                                                if (!z18 && !z24) {
                                                    m124827b(false);
                                                }
                                                try {
                                                    C30715f.m124924c(false);
                                                } catch (Throwable th37) {
                                                    C30709g.m124597a(th37);
                                                }
                                                try {
                                                    zM124981i5 = C30716g.m124981i();
                                                    if (!C30706d.m124575e()) {
                                                        zM124981i5 = true;
                                                    }
                                                    C30703a.m124545a("crashsdk", "Call java default handler: " + zM124981i5);
                                                    if (zM124981i5 && (uncaughtExceptionHandler5 = f117557T) != null) {
                                                        uncaughtExceptionHandler5.uncaughtException(thread, th2);
                                                    }
                                                    if (C30711b.m124674B() && !z24) {
                                                        C30711b.m124715b(C30709g.m124588a());
                                                    }
                                                } catch (Throwable th38) {
                                                    C30709g.m124597a(th38);
                                                }
                                                f117559V = true;
                                                if (Process.myPid() > 0 || !C30716g.m124982j()) {
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    if (zM124993u) {
                                        string = "omit";
                                        C30703a.m124550d("DEBUG", "omit java crash");
                                    }
                                    long jNativeClientCreateConnection = C30711b.f117506d ? JNIBridge.nativeClientCreateConnection(string, "java", null, 0) : j11;
                                    j12 = jNativeClientCreateConnection;
                                    if (jNativeClientCreateConnection == j11) {
                                        C30703a.m124550d("DEBUG", "skip java crash:");
                                        m124802a(th2);
                                        if (jNativeClientCreateConnection != j11 && C30711b.f117506d) {
                                            JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                                        }
                                        if (z11) {
                                            try {
                                                if (!C30716g.m124991s() || z24) {
                                                    z22 = false;
                                                } else {
                                                    try {
                                                        m124813a(true, false);
                                                        z22 = true;
                                                    } catch (Throwable th39) {
                                                        th = th39;
                                                        z22 = true;
                                                        C30709g.m124597a(th);
                                                        if (!z22) {
                                                            m124827b(false);
                                                        }
                                                        C30715f.m124924c(false);
                                                        zM124981i7 = C30716g.m124981i();
                                                        if (!C30706d.m124575e()) {
                                                        }
                                                        C30703a.m124545a("crashsdk", "Call java default handler: " + zM124981i7);
                                                        if (zM124981i7) {
                                                            uncaughtExceptionHandler7.uncaughtException(thread, th2);
                                                        }
                                                        if (C30711b.m124674B()) {
                                                            C30711b.m124715b(C30709g.m124588a());
                                                        }
                                                        f117559V = true;
                                                        if (Process.myPid() > 0) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th40) {
                                                th = th40;
                                                z22 = false;
                                            }
                                            if (!z22 && !z24) {
                                                m124827b(false);
                                            }
                                            try {
                                                C30715f.m124924c(false);
                                            } catch (Throwable th41) {
                                                C30709g.m124597a(th41);
                                            }
                                            try {
                                                zM124981i7 = C30716g.m124981i();
                                                if (!C30706d.m124575e()) {
                                                    zM124981i7 = true;
                                                }
                                                C30703a.m124545a("crashsdk", "Call java default handler: " + zM124981i7);
                                                if (zM124981i7 && (uncaughtExceptionHandler7 = f117557T) != null) {
                                                    uncaughtExceptionHandler7.uncaughtException(thread, th2);
                                                }
                                                if (C30711b.m124674B() && !z24) {
                                                    C30711b.m124715b(C30709g.m124588a());
                                                }
                                            } catch (Throwable th42) {
                                                C30709g.m124597a(th42);
                                            }
                                            f117559V = true;
                                            if (Process.myPid() > 0 || !C30716g.m124982j()) {
                                                return;
                                            }
                                        }
                                    } else if (zM124993u) {
                                        if (jNativeClientCreateConnection != j11 && C30711b.f117506d) {
                                            JNIBridge.nativeClientCloseConnection(jNativeClientCreateConnection);
                                        }
                                        if (z11) {
                                            try {
                                                if (!C30716g.m124991s() || z24) {
                                                    z21 = false;
                                                } else {
                                                    try {
                                                        m124813a(true, false);
                                                        z21 = true;
                                                    } catch (Throwable th43) {
                                                        th = th43;
                                                        z21 = true;
                                                        C30709g.m124597a(th);
                                                        if (!z21) {
                                                            m124827b(false);
                                                        }
                                                        C30715f.m124924c(false);
                                                        zM124981i6 = C30716g.m124981i();
                                                        if (!C30706d.m124575e()) {
                                                        }
                                                        C30703a.m124545a("crashsdk", "Call java default handler: " + zM124981i6);
                                                        if (zM124981i6) {
                                                            uncaughtExceptionHandler6.uncaughtException(thread, th2);
                                                        }
                                                        if (C30711b.m124674B()) {
                                                            C30711b.m124715b(C30709g.m124588a());
                                                        }
                                                        f117559V = true;
                                                        if (Process.myPid() > 0) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th44) {
                                                th = th44;
                                                z21 = false;
                                            }
                                            if (!z21 && !z24) {
                                                m124827b(false);
                                            }
                                            try {
                                                C30715f.m124924c(false);
                                            } catch (Throwable th45) {
                                                C30709g.m124597a(th45);
                                            }
                                            try {
                                                zM124981i6 = C30716g.m124981i();
                                                if (!C30706d.m124575e()) {
                                                    zM124981i6 = true;
                                                }
                                                C30703a.m124545a("crashsdk", "Call java default handler: " + zM124981i6);
                                                if (zM124981i6 && (uncaughtExceptionHandler6 = f117557T) != null) {
                                                    uncaughtExceptionHandler6.uncaughtException(thread, th2);
                                                }
                                                if (C30711b.m124674B() && !z24) {
                                                    C30711b.m124715b(C30709g.m124588a());
                                                }
                                            } catch (Throwable th46) {
                                                C30709g.m124597a(th46);
                                            }
                                            f117559V = true;
                                            if (Process.myPid() > 0 || !C30716g.m124982j()) {
                                                return;
                                            }
                                        }
                                    } else {
                                        boolean z252 = th2 instanceof OutOfMemoryError;
                                        m124791a(th2, string, j12, z252);
                                        C30703a.m124550d("DEBUG", "generate java report finished");
                                        if (C30711b.m124684L()) {
                                            if (j12 != j11) {
                                            }
                                            if (z11) {
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th47) {
                                th = th47;
                                C30703a.m124550d("DEBUG", "exception occurs while java log: " + th);
                                m124802a(th);
                                if (!z12) {
                                }
                                if (j12 != j11) {
                                }
                                if (!z11) {
                                }
                                Process.killProcess(Process.myPid());
                            }
                        }
                    }
                } catch (Throwable th48) {
                    th = th48;
                    z12 = false;
                    j12 = 0;
                    j11 = 0;
                    C30703a.m124550d("DEBUG", "exception occurs while java log: " + th);
                    m124802a(th);
                    if (!z12) {
                    }
                    if (j12 != j11) {
                        JNIBridge.nativeClientCloseConnection(j12);
                    }
                    if (!z11) {
                    }
                    Process.killProcess(Process.myPid());
                }
            }
        } catch (Throwable th49) {
            th = th49;
            j11 = 0;
            j12 = j11;
            z12 = false;
            C30703a.m124550d("DEBUG", "exception occurs while java log: " + th);
            m124802a(th);
            if (!z12) {
            }
            if (j12 != j11) {
            }
            if (!z11) {
            }
            Process.killProcess(Process.myPid());
        }
        Process.killProcess(Process.myPid());
    }

    /* renamed from: a */
    private static void m124802a(Throwable th2) {
        try {
            C30703a.m124550d("DEBUG", m124793a(th2.getStackTrace(), (String) null).toString());
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private static void m124804a(Calendar calendar) {
        if (C30716g.m124951T()) {
            long timeInMillis = calendar.getTimeInMillis();
            calendar.add(5, 1);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            long timeInMillis2 = calendar.getTimeInMillis();
            long j11 = timeInMillis2 - timeInMillis;
            C30708f.m124584a(0, new RunnableC30707e(415, new Object[]{Long.valueOf(timeInMillis2)}), j11 <= 3600000 ? 1000 + j11 : 3600000L);
        }
    }

    /* renamed from: a */
    public static StringBuilder m124793a(StackTraceElement[] stackTraceElementArr, String str) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        if (stackTraceElementArr != null && stackTraceElementArr.length > 0) {
            boolean z11 = str == null;
            int i12 = 0;
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                i12++;
                sb2.append("  at ");
                sb2.append(stackTraceElement.toString());
                sb2.append("\n");
                if (!z11 && stackTraceElement.getMethodName().contains(str)) {
                    sb2.delete(0, sb2.length());
                    z11 = true;
                    i12 = 0;
                }
            }
            i11 = i12;
        }
        if (i11 == 0) {
            sb2.append("  (no java stack)\n");
        }
        return sb2;
    }

    /* renamed from: a */
    public static boolean m124807a(ParcelFileDescriptor parcelFileDescriptor) {
        if (f117570af) {
            C30703a.m124550d("crashsdk", "Can not call setHostFd and getHostFd in the same process!");
            return false;
        }
        if (!C30711b.f117506d) {
            C30703a.m124550d("crashsdk", "Crash so is not loaded!");
            return false;
        }
        if (f117569ae != null) {
            C30703a.m124549c("crashsdk", "Has already set host fd!");
        }
        f117569ae = parcelFileDescriptor;
        int fd2 = parcelFileDescriptor.getFd();
        int iNativeCmd = (int) JNIBridge.nativeCmd(13, fd2, null, null);
        f117571ag = iNativeCmd != -1;
        return fd2 == -1 || iNativeCmd != -1;
    }
}
