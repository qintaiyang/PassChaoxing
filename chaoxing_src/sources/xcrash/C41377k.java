package xcrash;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import android.system.ErrnoException;
import android.system.Os;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.analytics.pro.C30836f;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xcrash.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41377k {

    /* renamed from: a */
    public static final String f150484a = "%21s %8s\n";

    /* renamed from: b */
    public static final String f150485b = "%21s %8s %21s %8s\n";

    /* renamed from: c */
    public static final String f150486c = "xcrash";

    /* renamed from: d */
    public static final String f150487d = "*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***";

    /* renamed from: e */
    public static final String f150488e = "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---";

    /* renamed from: f */
    public static final String f150489f = "+++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++";

    /* renamed from: g */
    public static final String f150490g = "yyyy-MM-dd'T'HH:mm:ss.SSSZ";

    /* renamed from: h */
    public static final String f150491h = "java";

    /* renamed from: i */
    public static final String f150492i = "native";

    /* renamed from: j */
    public static final String f150493j = "anr";

    /* renamed from: k */
    public static final String f150494k = "tombstone";

    /* renamed from: l */
    public static final String f150495l = ".java.xcrash";

    /* renamed from: m */
    public static final String f150496m = ".native.xcrash";

    /* renamed from: n */
    public static final String f150497n = ".anr.xcrash";

    /* renamed from: o */
    public static final String f150498o = ".trace.xcrash";

    /* renamed from: p */
    public static final String[] f150499p = {"/data/local/su", "/data/local/bin/su", "/data/local/xbin/su", "/system/xbin/su", "/system/bin/su", "/system/bin/.ext/su", "/system/bin/failsafe/su", "/system/sd/xbin/su", "/system/usr/we-need-root/su", "/sbin/su", "/su/bin/su"};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.k$b */
    public static class b {

        /* renamed from: a */
        public static final String f150500a = "Rom";

        /* renamed from: b */
        public static final String f150501b = "MIUI";

        /* renamed from: c */
        public static final String f150502c = "EMUI";

        /* renamed from: d */
        public static final String f150503d = "FLYME";

        /* renamed from: e */
        public static final String f150504e = "OPPO";

        /* renamed from: f */
        public static final String f150505f = "SMARTISAN";

        /* renamed from: g */
        public static final String f150506g = "VIVO";

        /* renamed from: h */
        public static final String f150507h = "QIKU";

        /* renamed from: i */
        public static final String f150508i = "ro.miui.ui.version.name";

        /* renamed from: j */
        public static final String f150509j = "ro.build.version.emui";

        /* renamed from: k */
        public static final String f150510k = "ro.build.version.opporom";

        /* renamed from: l */
        public static final String f150511l = "ro.smartisan.version";

        /* renamed from: m */
        public static final String f150512m = "ro.vivo.os.version";

        /* renamed from: n */
        public static String f150513n;

        /* renamed from: o */
        public static String f150514o;

        /* JADX WARN: Not initialized variable reg: 2, insn: 0x003c: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:60), block:B:11:0x003c */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static String m167565c(String str) throws Throwable {
            BufferedReader bufferedReader;
            BufferedReader bufferedReader2;
            BufferedReader bufferedReader3 = null;
            try {
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
                    try {
                        String line = bufferedReader.readLine();
                        bufferedReader.close();
                        try {
                            bufferedReader.close();
                            return line;
                        } catch (IOException e11) {
                            e11.printStackTrace();
                            return line;
                        }
                    } catch (IOException e12) {
                        e = e12;
                        Log.e(f150500a, "Unable to read prop " + str, e);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader3 = bufferedReader2;
                    if (bufferedReader3 != null) {
                        try {
                            bufferedReader3.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e15) {
                e = e15;
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                if (bufferedReader3 != null) {
                }
                throw th;
            }
        }

        /* renamed from: a */
        public static boolean m167563a(String str) throws Throwable {
            String str2 = f150513n;
            if (str2 != null) {
                return str2.equals(str);
            }
            String strM167565c = m167565c("ro.miui.ui.version.name");
            f150514o = strM167565c;
            if (TextUtils.isEmpty(strM167565c)) {
                String strM167565c2 = m167565c("ro.build.version.emui");
                f150514o = strM167565c2;
                if (TextUtils.isEmpty(strM167565c2)) {
                    String strM167565c3 = m167565c("ro.build.version.opporom");
                    f150514o = strM167565c3;
                    if (TextUtils.isEmpty(strM167565c3)) {
                        String strM167565c4 = m167565c("ro.vivo.os.version");
                        f150514o = strM167565c4;
                        if (TextUtils.isEmpty(strM167565c4)) {
                            String strM167565c5 = m167565c("ro.smartisan.version");
                            f150514o = strM167565c5;
                            if (TextUtils.isEmpty(strM167565c5)) {
                                String str3 = Build.DISPLAY;
                                f150514o = str3;
                                if (str3.toUpperCase().contains("FLYME")) {
                                    f150513n = "FLYME";
                                } else {
                                    f150514o = "unknown";
                                    f150513n = Build.MANUFACTURER.toUpperCase();
                                }
                            } else {
                                f150513n = "SMARTISAN";
                            }
                        } else {
                            f150513n = "VIVO";
                        }
                    } else {
                        f150513n = "OPPO";
                    }
                } else {
                    f150513n = "EMUI";
                }
            } else {
                f150513n = "MIUI";
            }
            return f150513n.equals(str);
        }

        /* renamed from: b */
        public static String m167564b() throws Throwable {
            if (f150513n == null) {
                m167563a("");
            }
            return f150513n;
        }

        /* renamed from: d */
        public static String m167566d() throws Throwable {
            if (f150514o == null) {
                m167563a("");
            }
            return f150514o;
        }

        /* renamed from: e */
        public static boolean m167567e() {
            return m167563a("QIKU") || m167563a("360");
        }

        /* renamed from: f */
        public static boolean m167568f() {
            return m167563a("EMUI");
        }

        /* renamed from: g */
        public static boolean m167569g() {
            return m167563a("FLYME");
        }

        /* renamed from: h */
        public static boolean m167570h() {
            return m167563a("MIUI");
        }

        /* renamed from: i */
        public static boolean m167571i() {
            return m167563a("OPPO");
        }

        /* renamed from: j */
        public static boolean m167572j() {
            return m167563a("SMARTISAN");
        }

        /* renamed from: k */
        public static boolean m167573k() {
            return m167563a("VIVO");
        }
    }

    /* renamed from: f */
    public static String m167550f(String str) {
        return m167551g(str, 0);
    }

    /* renamed from: p */
    public static String m167560p(Context context, int i11) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th2;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/" + i11 + "/cmdline"));
            try {
                String line = bufferedReader.readLine();
                if (!TextUtils.isEmpty(line)) {
                    String strTrim = line.trim();
                    if (!TextUtils.isEmpty(strTrim)) {
                        try {
                            bufferedReader.close();
                        } catch (Exception unused) {
                        }
                        return strTrim;
                    }
                }
            } catch (Exception unused2) {
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                return null;
            } catch (Throwable th3) {
                th2 = th3;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th2;
            }
        } catch (Exception unused4) {
            bufferedReader = null;
        } catch (Throwable th4) {
            bufferedReader = null;
            th2 = th4;
        }
        try {
            bufferedReader.close();
        } catch (Exception unused5) {
        }
        return null;
    }

    /* renamed from: r */
    public static boolean m167562r() {
        try {
            for (String str : f150499p) {
                if (new File(str).exists()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.k$a */
    public class a implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return TextUtils.isDigitsOnly(str);
        }
    }

    /* renamed from: a */
    public static boolean m167545a(String str) {
        File file = new File(str);
        try {
            if (file.exists()) {
                return file.isDirectory();
            }
            file.mkdirs();
            return file.exists() && file.isDirectory();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m167546b(Context context, long j11) throws InterruptedException {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return false;
        }
        int iMyPid = Process.myPid();
        long j12 = j11 / 500;
        for (int i11 = 0; i11 < j12; i11++) {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState != null) {
                C41379m.m167577d().mo167496e("xcrash", "processErrorList is NOT null !!!!, i = " + i11);
                for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                    C41379m.m167577d().mo167496e("xcrash", "errorStateInfo.pid = " + processErrorStateInfo.pid + ", my pid = " + iMyPid + ", errorStateInfo.condition = " + processErrorStateInfo.condition);
                    if (processErrorStateInfo.pid == iMyPid && processErrorStateInfo.condition == 2) {
                        return true;
                    }
                }
            } else {
                C41379m.m167577d().mo167496e("xcrash", "processErrorList is null !!!! poll = " + j12 + ", i = " + i11);
            }
            try {
                Thread.sleep(500L);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: c */
    public static String m167547c() {
        return TextUtils.join(",", Build.SUPPORTED_ABIS);
    }

    /* renamed from: e */
    public static String m167549e() throws ErrnoException {
        String str;
        StringBuilder sb2 = new StringBuilder("open files:\n");
        try {
            File[] fileArrListFiles = new File("/proc/self/fd").listFiles(new a());
            if (fileArrListFiles != null) {
                int i11 = 0;
                for (File file : fileArrListFiles) {
                    try {
                        str = Os.readlink(file.getAbsolutePath());
                    } catch (Exception unused) {
                        str = null;
                    }
                    sb2.append("    fd ");
                    sb2.append(file.getName());
                    sb2.append(": ");
                    sb2.append(TextUtils.isEmpty(str) ? "???" : str.trim());
                    sb2.append('\n');
                    i11++;
                    if (i11 > 1024) {
                        break;
                    }
                }
                if (fileArrListFiles.length > 1024) {
                    sb2.append("    ......\n");
                }
                sb2.append("    (number of FDs: ");
                sb2.append(fileArrListFiles.length);
                sb2.append(")\n");
            }
        } catch (Exception unused2) {
        }
        sb2.append('\n');
        return sb2.toString();
    }

    /* renamed from: g */
    public static String m167551g(String str, int i11) throws Throwable {
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(str));
                    int i12 = 0;
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            String strTrim = line.trim();
                            if (strTrim.length() > 0) {
                                i12++;
                                if (i11 == 0 || i12 <= i11) {
                                    sb2.append("  ");
                                    sb2.append(strTrim);
                                    sb2.append("\n");
                                }
                            }
                        } catch (Exception e11) {
                            e = e11;
                            bufferedReader = bufferedReader2;
                            C41379m.m167577d().mo167493b("xcrash", "Util getInfo(" + str + ") failed", e);
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return sb2.toString();
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused) {
                                }
                            }
                            throw th;
                        }
                    }
                    if (i11 > 0 && i12 > i11) {
                        sb2.append("  ......\n");
                        sb2.append("  (number of records: ");
                        sb2.append(i12);
                        sb2.append(")\n");
                    }
                    bufferedReader2.close();
                } catch (Exception e12) {
                    e = e12;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception unused2) {
        }
        return sb2.toString();
    }

    /* renamed from: i */
    public static String m167553i(Date date, Date date2, String str, String str2, String str3) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(f150490g, Locale.US);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***\nTombstone maker: 'xCrash 3.1.0'\nCrash type: '");
        sb2.append(str);
        sb2.append("'\nStart time: '");
        sb2.append(simpleDateFormat.format(date));
        sb2.append("'\nCrash time: '");
        sb2.append(simpleDateFormat.format(date2));
        sb2.append("'\nApp ID: '");
        sb2.append(str2);
        sb2.append("'\nApp version: '");
        sb2.append(str3);
        sb2.append("'\nRooted: '");
        sb2.append(m167562r() ? "Yes" : "No");
        sb2.append("'\nAPI level: '");
        sb2.append(Build.VERSION.SDK_INT);
        sb2.append("'\nOS version: '");
        sb2.append(Build.VERSION.RELEASE);
        sb2.append("'\nABI list: '");
        sb2.append(m167547c());
        sb2.append("'\nManufacturer: '");
        sb2.append(Build.MANUFACTURER);
        sb2.append("'\nBrand: '");
        sb2.append(Build.BRAND);
        sb2.append("'\nModel: '");
        sb2.append(m167557m());
        sb2.append("'\nBuild fingerprint: '");
        sb2.append(Build.FINGERPRINT);
        sb2.append("'\n");
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m167555k(int i11, StringBuilder sb2, String str, int i12, char c11) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th2;
        Exception e11;
        boolean z11 = Build.VERSION.SDK_INT >= 24;
        String string = Integer.toString(i11);
        String str2 = " " + string + " ";
        ArrayList arrayList = new ArrayList();
        arrayList.add("/system/bin/logcat");
        arrayList.add("-b");
        arrayList.add(str);
        arrayList.add("-d");
        arrayList.add("-v");
        arrayList.add("threadtime");
        arrayList.add("-t");
        if (!z11) {
            i12 = (int) (i12 * 1.2d);
        }
        arrayList.add(Integer.toString(i12));
        if (z11) {
            arrayList.add("--pid");
            arrayList.add(string);
        }
        arrayList.add("*:" + c11);
        Object[] array = arrayList.toArray();
        sb2.append("--------- tail end of log ");
        sb2.append(str);
        sb2.append(" (");
        sb2.append(TextUtils.join(" ", array));
        sb2.append(")\n");
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new ProcessBuilder(new String[0]).command(arrayList).start().getInputStream()));
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                bufferedReader.close();
                                return;
                            } else if (z11 || line.contains(str2)) {
                                sb2.append(line);
                                sb2.append("\n");
                            }
                        } catch (Exception e12) {
                            e11 = e12;
                            C41379m.m167577d().mo167501w("xcrash", "Util run logcat command failed", e11);
                            if (bufferedReader != null) {
                                bufferedReader.close();
                                return;
                            }
                            return;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th2;
                    }
                }
            } catch (IOException unused2) {
            }
        } catch (Exception e13) {
            bufferedReader = null;
            e11 = e13;
        } catch (Throwable th4) {
            bufferedReader = null;
            th2 = th4;
            if (bufferedReader != null) {
            }
            throw th2;
        }
    }

    /* renamed from: l */
    public static String m167556l() {
        return "memory info:\n System Summary (From: /proc/meminfo)\n" + m167550f("/proc/meminfo") + "-\n Process Status (From: /proc/PID/status)\n" + m167550f("/proc/self/status") + "-\n Process Limits (From: /proc/PID/limits)\n" + m167550f("/proc/self/limits") + "-\n" + m167559o() + "\n";
    }

    /* renamed from: n */
    public static String m167558n() {
        if (Build.VERSION.SDK_INT >= 29) {
            return "network info:\nNot supported on Android Q (API level 29) and later.\n\n";
        }
        return "network info:\n TCP over IPv4 (From: /proc/PID/net/tcp)\n" + m167551g("/proc/self/net/tcp", 1024) + "-\n TCP over IPv6 (From: /proc/PID/net/tcp6)\n" + m167551g("/proc/self/net/tcp6", 1024) + "-\n UDP over IPv4 (From: /proc/PID/net/udp)\n" + m167551g("/proc/self/net/udp", 1024) + "-\n UDP over IPv6 (From: /proc/PID/net/udp6)\n" + m167551g("/proc/self/net/udp6", 1024) + "-\n ICMP in IPv4 (From: /proc/PID/net/icmp)\n" + m167551g("/proc/self/net/icmp", 256) + "-\n ICMP in IPv6 (From: /proc/PID/net/icmp6)\n" + m167551g("/proc/self/net/icmp6", 256) + "-\n UNIX domain (From: /proc/PID/net/unix)\n" + m167551g("/proc/self/net/unix", 256) + "\n";
    }

    /* renamed from: o */
    public static String m167559o() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(" Process Summary (From: android.os.Debug.MemoryInfo)\n");
        Locale locale = Locale.US;
        sb2.append(String.format(locale, f150484a, "", "Pss(KB)"));
        sb2.append(String.format(locale, f150484a, "", "------"));
        try {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            if (Build.VERSION.SDK_INT >= 23) {
                sb2.append(String.format(locale, f150484a, "Java Heap:", memoryInfo.getMemoryStat("summary.java-heap")));
                sb2.append(String.format(locale, f150484a, "Native Heap:", memoryInfo.getMemoryStat("summary.native-heap")));
                sb2.append(String.format(locale, f150484a, "Code:", memoryInfo.getMemoryStat("summary.code")));
                sb2.append(String.format(locale, f150484a, "Stack:", memoryInfo.getMemoryStat("summary.stack")));
                sb2.append(String.format(locale, f150484a, "Graphics:", memoryInfo.getMemoryStat("summary.graphics")));
                sb2.append(String.format(locale, f150484a, "Private Other:", memoryInfo.getMemoryStat("summary.private-other")));
                sb2.append(String.format(locale, f150484a, "System:", memoryInfo.getMemoryStat("summary.system")));
                sb2.append(String.format(locale, f150485b, "TOTAL:", memoryInfo.getMemoryStat("summary.total-pss"), "TOTAL SWAP:", memoryInfo.getMemoryStat("summary.total-swap")));
            } else {
                sb2.append(String.format(locale, f150484a, "Java Heap:", "~ " + memoryInfo.dalvikPrivateDirty));
                sb2.append(String.format(locale, f150484a, "Native Heap:", String.valueOf(memoryInfo.nativePrivateDirty)));
                sb2.append(String.format(locale, f150484a, "Private Other:", "~ " + memoryInfo.otherPrivateDirty));
                sb2.append(String.format(locale, f150484a, "System:", String.valueOf((memoryInfo.getTotalPss() - memoryInfo.getTotalPrivateDirty()) - memoryInfo.getTotalPrivateClean())));
                sb2.append(String.format(locale, f150484a, "TOTAL:", String.valueOf(memoryInfo.getTotalPss())));
            }
        } catch (Exception e11) {
            C41379m.m167577d().mo167493b("xcrash", "Util getProcessMemoryInfo failed", e11);
        }
        return sb2.toString();
    }

    /* renamed from: q */
    public static String m167561q(String str, String str2) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(C40592d.f148095f, String.class, String.class).invoke(cls, str, str2);
        } catch (ClassNotFoundException e11) {
            e11.printStackTrace();
            return str2;
        } catch (IllegalAccessException e12) {
            e12.printStackTrace();
            return str2;
        } catch (NoSuchMethodException e13) {
            e13.printStackTrace();
            return str2;
        } catch (InvocationTargetException e14) {
            e14.printStackTrace();
            return str2;
        }
    }

    /* renamed from: d */
    public static String m167548d(Context context) {
        String str;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return "unknown";
        }
        return str;
    }

    /* renamed from: h */
    public static String m167552h(File file) {
        if (!file.exists()) {
            return null;
        }
        byte[] bArr = new byte[1024];
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                int i11 = fileInputStream.read(bArr, 0, 1024);
                if (i11 != -1) {
                    messageDigest.update(bArr, 0, i11);
                } else {
                    fileInputStream.close();
                    return String.format("%032x", new BigInteger(1, messageDigest.digest()));
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: j */
    public static String m167554j(int i11, int i12, int i13) throws Throwable {
        int iMyPid = Process.myPid();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("logcat:\n");
        if (i11 > 0) {
            m167555k(iMyPid, sb2, "main", i11, 'D');
        }
        if (i12 > 0) {
            m167555k(iMyPid, sb2, "system", i12, 'W');
        }
        if (i13 > 0) {
            m167555k(iMyPid, sb2, C30836f.f118372ax, i12, 'I');
        }
        sb2.append("\n");
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m167557m() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        String str;
        Class<?> cls;
        Method declaredMethod;
        if (b.m167570h()) {
            try {
                cls = Class.forName("android.os.SystemProperties");
                declaredMethod = cls.getDeclaredMethod(C40592d.f148095f, String.class, String.class);
                str = (String) declaredMethod.invoke(cls, "ro.product.marketname", "");
            } catch (ClassNotFoundException e11) {
                e = e11;
                str = "";
            } catch (IllegalAccessException e12) {
                e = e12;
                str = "";
            } catch (NoSuchMethodException e13) {
                e = e13;
                str = "";
            } catch (InvocationTargetException e14) {
                e = e14;
                str = "";
            }
            try {
                if (TextUtils.isEmpty(str)) {
                    str = (String) declaredMethod.invoke(cls, "ro.product.model", "");
                }
            } catch (ClassNotFoundException e15) {
                e = e15;
                e.printStackTrace();
                if (str == null) {
                }
            } catch (IllegalAccessException e16) {
                e = e16;
                e.printStackTrace();
                if (str == null) {
                }
            } catch (NoSuchMethodException e17) {
                e = e17;
                e.printStackTrace();
                if (str == null) {
                }
            } catch (InvocationTargetException e18) {
                e = e18;
                e.printStackTrace();
                if (str == null) {
                }
            }
        } else {
            str = Build.MODEL;
        }
        if (str == null) {
            return "";
        }
        return str;
    }
}
