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
import com.baidu.location.BDLocation;
import com.bumptech.glide.load.engine.GlideException;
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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xcrash.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7790k {

    /* renamed from: a */
    public static final String f24131a = "%21s %8s\n";

    /* renamed from: b */
    public static final String f24132b = "%21s %8s %21s %8s\n";

    /* renamed from: c */
    public static final String f24133c = "xcrash";

    /* renamed from: d */
    public static final String f24134d = "*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***";

    /* renamed from: e */
    public static final String f24135e = "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---";

    /* renamed from: f */
    public static final String f24136f = "+++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++";

    /* renamed from: g */
    public static final String f24137g = "yyyy-MM-dd'T'HH:mm:ss.SSSZ";

    /* renamed from: h */
    public static final String f24138h = "java";

    /* renamed from: i */
    public static final String f24139i = "native";

    /* renamed from: j */
    public static final String f24140j = "anr";

    /* renamed from: k */
    public static final String f24141k = "tombstone";

    /* renamed from: l */
    public static final String f24142l = ".java.xcrash";

    /* renamed from: m */
    public static final String f24143m = ".native.xcrash";

    /* renamed from: n */
    public static final String f24144n = ".anr.xcrash";

    /* renamed from: o */
    public static final String f24145o = ".trace.xcrash";

    /* renamed from: p */
    public static final String[] f24146p = {"/data/local/su", "/data/local/bin/su", "/data/local/xbin/su", "/system/xbin/su", "/system/bin/su", "/system/bin/.ext/su", "/system/bin/failsafe/su", "/system/sd/xbin/su", "/system/usr/we-need-root/su", "/sbin/su", "/su/bin/su"};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.k$b */
    public static class b {

        /* renamed from: a */
        public static final String f24147a = "Rom";

        /* renamed from: b */
        public static final String f24148b = "MIUI";

        /* renamed from: c */
        public static final String f24149c = "EMUI";

        /* renamed from: d */
        public static final String f24150d = "FLYME";

        /* renamed from: e */
        public static final String f24151e = "OPPO";

        /* renamed from: f */
        public static final String f24152f = "SMARTISAN";

        /* renamed from: g */
        public static final String f24153g = "VIVO";

        /* renamed from: h */
        public static final String f24154h = "QIKU";

        /* renamed from: i */
        public static final String f24155i = "ro.miui.ui.version.name";

        /* renamed from: j */
        public static final String f24156j = "ro.build.version.emui";

        /* renamed from: k */
        public static final String f24157k = "ro.build.version.opporom";

        /* renamed from: l */
        public static final String f24158l = "ro.smartisan.version";

        /* renamed from: m */
        public static final String f24159m = "ro.vivo.os.version";

        /* renamed from: n */
        public static String f24160n;

        /* renamed from: o */
        public static String f24161o;

        /* JADX WARN: Not initialized variable reg: 2, insn: 0x003c: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:60), block:B:11:0x003c */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static String m25678c(String str) throws Throwable {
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
                        } catch (IOException e10) {
                            e10.printStackTrace();
                            return line;
                        }
                    } catch (IOException e11) {
                        e = e11;
                        Log.e(f24147a, "Unable to read prop " + str, e);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedReader3 = bufferedReader2;
                    if (bufferedReader3 != null) {
                        try {
                            bufferedReader3.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e14) {
                e = e14;
                bufferedReader = null;
            } catch (Throwable th2) {
                th = th2;
                if (bufferedReader3 != null) {
                }
                throw th;
            }
        }

        /* renamed from: a */
        public static boolean m25676a(String str) throws Throwable {
            String str2 = f24160n;
            if (str2 != null) {
                return str2.equals(str);
            }
            String strM25678c = m25678c(f24155i);
            f24161o = strM25678c;
            if (TextUtils.isEmpty(strM25678c)) {
                String strM25678c2 = m25678c(f24156j);
                f24161o = strM25678c2;
                if (TextUtils.isEmpty(strM25678c2)) {
                    String strM25678c3 = m25678c(f24157k);
                    f24161o = strM25678c3;
                    if (TextUtils.isEmpty(strM25678c3)) {
                        String strM25678c4 = m25678c(f24159m);
                        f24161o = strM25678c4;
                        if (TextUtils.isEmpty(strM25678c4)) {
                            String strM25678c5 = m25678c(f24158l);
                            f24161o = strM25678c5;
                            if (TextUtils.isEmpty(strM25678c5)) {
                                String str3 = Build.DISPLAY;
                                f24161o = str3;
                                if (str3.toUpperCase().contains(f24150d)) {
                                    f24160n = f24150d;
                                } else {
                                    f24161o = "unknown";
                                    f24160n = Build.MANUFACTURER.toUpperCase();
                                }
                            } else {
                                f24160n = f24152f;
                            }
                        } else {
                            f24160n = f24153g;
                        }
                    } else {
                        f24160n = f24151e;
                    }
                } else {
                    f24160n = f24149c;
                }
            } else {
                f24160n = f24148b;
            }
            return f24160n.equals(str);
        }

        /* renamed from: b */
        public static String m25677b() throws Throwable {
            if (f24160n == null) {
                m25676a("");
            }
            return f24160n;
        }

        /* renamed from: d */
        public static String m25679d() throws Throwable {
            if (f24161o == null) {
                m25676a("");
            }
            return f24161o;
        }

        /* renamed from: e */
        public static boolean m25680e() {
            return m25676a(f24154h) || m25676a("360");
        }

        /* renamed from: f */
        public static boolean m25681f() {
            return m25676a(f24149c);
        }

        /* renamed from: g */
        public static boolean m25682g() {
            return m25676a(f24150d);
        }

        /* renamed from: h */
        public static boolean m25683h() {
            return m25676a(f24148b);
        }

        /* renamed from: i */
        public static boolean m25684i() {
            return m25676a(f24151e);
        }

        /* renamed from: j */
        public static boolean m25685j() {
            return m25676a(f24152f);
        }

        /* renamed from: k */
        public static boolean m25686k() {
            return m25676a(f24153g);
        }
    }

    /* renamed from: f */
    public static String m25663f(String str) {
        return m25664g(str, 0);
    }

    /* renamed from: p */
    public static String m25673p(Context context, int i9) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/" + i9 + "/cmdline"));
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
            } catch (Throwable th2) {
                th = th2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
        } catch (Exception unused4) {
            bufferedReader = null;
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
        }
        try {
            bufferedReader.close();
        } catch (Exception unused5) {
        }
        return null;
    }

    /* renamed from: r */
    public static boolean m25675r() {
        try {
            for (String str : f24146p) {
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
    public static boolean m25658a(String str) {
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
    public static boolean m25659b(Context context, long j9) throws InterruptedException {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return false;
        }
        int iMyPid = Process.myPid();
        long j10 = j9 / 500;
        for (int i9 = 0; i9 < j10; i9++) {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState != null) {
                C7792m.m25690d().mo25609e("xcrash", "processErrorList is NOT null !!!!, i = " + i9);
                for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                    C7792m.m25690d().mo25609e("xcrash", "errorStateInfo.pid = " + processErrorStateInfo.pid + ", my pid = " + iMyPid + ", errorStateInfo.condition = " + processErrorStateInfo.condition);
                    if (processErrorStateInfo.pid == iMyPid && processErrorStateInfo.condition == 2) {
                        return true;
                    }
                }
            } else {
                C7792m.m25690d().mo25609e("xcrash", "processErrorList is null !!!! poll = " + j10 + ", i = " + i9);
            }
            try {
                Thread.sleep(500L);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: c */
    public static String m25660c() {
        return TextUtils.join(",", Build.SUPPORTED_ABIS);
    }

    /* renamed from: e */
    public static String m25662e() throws ErrnoException {
        String str;
        StringBuilder sb = new StringBuilder("open files:\n");
        try {
            File[] fileArrListFiles = new File("/proc/self/fd").listFiles(new a());
            if (fileArrListFiles != null) {
                int i9 = 0;
                for (File file : fileArrListFiles) {
                    try {
                        str = Os.readlink(file.getAbsolutePath());
                    } catch (Exception unused) {
                        str = null;
                    }
                    sb.append("    fd ");
                    sb.append(file.getName());
                    sb.append(": ");
                    sb.append(TextUtils.isEmpty(str) ? "???" : str.trim());
                    sb.append('\n');
                    i9++;
                    if (i9 > 1024) {
                        break;
                    }
                }
                if (fileArrListFiles.length > 1024) {
                    sb.append("    ......\n");
                }
                sb.append("    (number of FDs: ");
                sb.append(fileArrListFiles.length);
                sb.append(")\n");
            }
        } catch (Exception unused2) {
        }
        sb.append('\n');
        return sb.toString();
    }

    /* renamed from: g */
    public static String m25664g(String str, int i9) throws Throwable {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(str));
                    int i10 = 0;
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            String strTrim = line.trim();
                            if (strTrim.length() > 0) {
                                i10++;
                                if (i9 == 0 || i10 <= i9) {
                                    sb.append(GlideException.C4914a.f14130d);
                                    sb.append(strTrim);
                                    sb.append("\n");
                                }
                            }
                        } catch (Exception e10) {
                            e = e10;
                            bufferedReader = bufferedReader2;
                            C7792m.m25690d().mo25606b("xcrash", "Util getInfo(" + str + ") failed", e);
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return sb.toString();
                        } catch (Throwable th) {
                            th = th;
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
                    if (i9 > 0 && i10 > i9) {
                        sb.append("  ......\n");
                        sb.append("  (number of records: ");
                        sb.append(i10);
                        sb.append(")\n");
                    }
                    bufferedReader2.close();
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused2) {
        }
        return sb.toString();
    }

    /* renamed from: i */
    public static String m25666i(Date date, Date date2, String str, String str2, String str3) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(f24137g, Locale.US);
        StringBuilder sb = new StringBuilder();
        sb.append("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***\nTombstone maker: 'xCrash 3.1.0'\nCrash type: '");
        sb.append(str);
        sb.append("'\nStart time: '");
        sb.append(simpleDateFormat.format(date));
        sb.append("'\nCrash time: '");
        sb.append(simpleDateFormat.format(date2));
        sb.append("'\nApp ID: '");
        sb.append(str2);
        sb.append("'\nApp version: '");
        sb.append(str3);
        sb.append("'\nRooted: '");
        sb.append(m25675r() ? "Yes" : "No");
        sb.append("'\nAPI level: '");
        sb.append(Build.VERSION.SDK_INT);
        sb.append("'\nOS version: '");
        sb.append(Build.VERSION.RELEASE);
        sb.append("'\nABI list: '");
        sb.append(m25660c());
        sb.append("'\nManufacturer: '");
        sb.append(Build.MANUFACTURER);
        sb.append("'\nBrand: '");
        sb.append(Build.BRAND);
        sb.append("'\nModel: '");
        sb.append(m25670m());
        sb.append("'\nBuild fingerprint: '");
        sb.append(Build.FINGERPRINT);
        sb.append("'\n");
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m25668k(int i9, StringBuilder sb, String str, int i10, char c10) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        Exception e10;
        boolean z9 = Build.VERSION.SDK_INT >= 24;
        String string = Integer.toString(i9);
        String str2 = " " + string + " ";
        ArrayList arrayList = new ArrayList();
        arrayList.add("/system/bin/logcat");
        arrayList.add("-b");
        arrayList.add(str);
        arrayList.add("-d");
        arrayList.add("-v");
        arrayList.add("threadtime");
        arrayList.add("-t");
        if (!z9) {
            i10 = (int) (i10 * 1.2d);
        }
        arrayList.add(Integer.toString(i10));
        if (z9) {
            arrayList.add("--pid");
            arrayList.add(string);
        }
        arrayList.add("*:" + c10);
        Object[] array = arrayList.toArray();
        sb.append("--------- tail end of log ");
        sb.append(str);
        sb.append(" (");
        sb.append(TextUtils.join(" ", array));
        sb.append(")\n");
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
                            } else if (z9 || line.contains(str2)) {
                                sb.append(line);
                                sb.append("\n");
                            }
                        } catch (Exception e11) {
                            e10 = e11;
                            C7792m.m25690d().mo25614w("xcrash", "Util run logcat command failed", e10);
                            if (bufferedReader != null) {
                                bufferedReader.close();
                                return;
                            }
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                }
            } catch (IOException unused2) {
            }
        } catch (Exception e12) {
            bufferedReader = null;
            e10 = e12;
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
            if (bufferedReader != null) {
            }
            throw th;
        }
    }

    /* renamed from: l */
    public static String m25669l() {
        return "memory info:\n System Summary (From: /proc/meminfo)\n" + m25663f("/proc/meminfo") + "-\n Process Status (From: /proc/PID/status)\n" + m25663f("/proc/self/status") + "-\n Process Limits (From: /proc/PID/limits)\n" + m25663f("/proc/self/limits") + "-\n" + m25672o() + "\n";
    }

    /* renamed from: n */
    public static String m25671n() {
        if (Build.VERSION.SDK_INT >= 29) {
            return "network info:\nNot supported on Android Q (API level 29) and later.\n\n";
        }
        return "network info:\n TCP over IPv4 (From: /proc/PID/net/tcp)\n" + m25664g("/proc/self/net/tcp", 1024) + "-\n TCP over IPv6 (From: /proc/PID/net/tcp6)\n" + m25664g("/proc/self/net/tcp6", 1024) + "-\n UDP over IPv4 (From: /proc/PID/net/udp)\n" + m25664g("/proc/self/net/udp", 1024) + "-\n UDP over IPv6 (From: /proc/PID/net/udp6)\n" + m25664g("/proc/self/net/udp6", 1024) + "-\n ICMP in IPv4 (From: /proc/PID/net/icmp)\n" + m25664g("/proc/self/net/icmp", 256) + "-\n ICMP in IPv6 (From: /proc/PID/net/icmp6)\n" + m25664g("/proc/self/net/icmp6", 256) + "-\n UNIX domain (From: /proc/PID/net/unix)\n" + m25664g("/proc/self/net/unix", 256) + "\n";
    }

    /* renamed from: o */
    public static String m25672o() {
        StringBuilder sb = new StringBuilder();
        sb.append(" Process Summary (From: android.os.Debug.MemoryInfo)\n");
        Locale locale = Locale.US;
        sb.append(String.format(locale, f24131a, "", "Pss(KB)"));
        sb.append(String.format(locale, f24131a, "", "------"));
        try {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            if (Build.VERSION.SDK_INT >= 23) {
                sb.append(String.format(locale, f24131a, "Java Heap:", com.efs.sdk.memoryinfo.g.a(memoryInfo, "summary.java-heap")));
                sb.append(String.format(locale, f24131a, "Native Heap:", com.efs.sdk.memoryinfo.g.a(memoryInfo, "summary.native-heap")));
                sb.append(String.format(locale, f24131a, "Code:", com.efs.sdk.memoryinfo.g.a(memoryInfo, "summary.code")));
                sb.append(String.format(locale, f24131a, "Stack:", com.efs.sdk.memoryinfo.g.a(memoryInfo, "summary.stack")));
                sb.append(String.format(locale, f24131a, "Graphics:", com.efs.sdk.memoryinfo.g.a(memoryInfo, "summary.graphics")));
                sb.append(String.format(locale, f24131a, "Private Other:", com.efs.sdk.memoryinfo.g.a(memoryInfo, "summary.private-other")));
                sb.append(String.format(locale, f24131a, "System:", com.efs.sdk.memoryinfo.g.a(memoryInfo, "summary.system")));
                sb.append(String.format(locale, f24132b, "TOTAL:", com.efs.sdk.memoryinfo.g.a(memoryInfo, "summary.total-pss"), "TOTAL SWAP:", com.efs.sdk.memoryinfo.g.a(memoryInfo, "summary.total-swap")));
            } else {
                sb.append(String.format(locale, f24131a, "Java Heap:", "~ " + memoryInfo.dalvikPrivateDirty));
                sb.append(String.format(locale, f24131a, "Native Heap:", String.valueOf(memoryInfo.nativePrivateDirty)));
                sb.append(String.format(locale, f24131a, "Private Other:", "~ " + memoryInfo.otherPrivateDirty));
                sb.append(String.format(locale, f24131a, "System:", String.valueOf((memoryInfo.getTotalPss() - memoryInfo.getTotalPrivateDirty()) - memoryInfo.getTotalPrivateClean())));
                sb.append(String.format(locale, f24131a, "TOTAL:", String.valueOf(memoryInfo.getTotalPss())));
            }
        } catch (Exception e10) {
            C7792m.m25690d().mo25606b("xcrash", "Util getProcessMemoryInfo failed", e10);
        }
        return sb.toString();
    }

    /* renamed from: q */
    public static String m25674q(String str, String str2) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (ClassNotFoundException e10) {
            e10.printStackTrace();
            return str2;
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
            return str2;
        } catch (NoSuchMethodException e12) {
            e12.printStackTrace();
            return str2;
        } catch (InvocationTargetException e13) {
            e13.printStackTrace();
            return str2;
        }
    }

    /* renamed from: d */
    public static String m25661d(Context context) {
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
    public static String m25665h(File file) {
        if (!file.exists()) {
            return null;
        }
        byte[] bArr = new byte[1024];
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                int i9 = fileInputStream.read(bArr, 0, 1024);
                if (i9 != -1) {
                    messageDigest.update(bArr, 0, i9);
                } else {
                    fileInputStream.close();
                    return String.format("%032x", new BigInteger(1, messageDigest.digest()));
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* renamed from: j */
    public static String m25667j(int i9, int i10, int i11) throws Throwable {
        int iMyPid = Process.myPid();
        StringBuilder sb = new StringBuilder();
        sb.append("logcat:\n");
        if (i9 > 0) {
            m25668k(iMyPid, sb, "main", i9, 'D');
        }
        if (i10 > 0) {
            m25668k(iMyPid, sb, BDLocation.BDLOCATION_GNSS_PROVIDER_FROM_SYSTEM, i10, 'W');
        }
        if (i11 > 0) {
            m25668k(iMyPid, sb, "events", i10, 'I');
        }
        sb.append("\n");
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m25670m() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        String str;
        Class<?> cls;
        Method declaredMethod;
        if (b.m25683h()) {
            try {
                cls = Class.forName("android.os.SystemProperties");
                declaredMethod = cls.getDeclaredMethod("get", String.class, String.class);
                str = (String) declaredMethod.invoke(cls, "ro.product.marketname", "");
            } catch (ClassNotFoundException e10) {
                e = e10;
                str = "";
            } catch (IllegalAccessException e11) {
                e = e11;
                str = "";
            } catch (NoSuchMethodException e12) {
                e = e12;
                str = "";
            } catch (InvocationTargetException e13) {
                e = e13;
                str = "";
            }
            try {
                if (TextUtils.isEmpty(str)) {
                    str = (String) declaredMethod.invoke(cls, "ro.product.model", "");
                }
            } catch (ClassNotFoundException e14) {
                e = e14;
                e.printStackTrace();
                if (str == null) {
                }
            } catch (IllegalAccessException e15) {
                e = e15;
                e.printStackTrace();
                if (str == null) {
                }
            } catch (NoSuchMethodException e16) {
                e = e16;
                e.printStackTrace();
                if (str == null) {
                }
            } catch (InvocationTargetException e17) {
                e = e17;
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
