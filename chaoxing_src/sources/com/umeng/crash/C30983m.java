package com.umeng.crash;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Debug;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.system.Os;
import android.text.TextUtils;
import com.fanzhou.document.SpeechInfo;
import com.umeng.analytics.pro.C30836f;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.umcrash.UMCrash;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import l30.C37316a;
import t70.C40222a;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.crash.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C30983m {

    /* renamed from: a */
    private static final String[] f119562a = {"/data/local/su", "/data/local/bin/su", "/data/local/xbin/su", "/system/xbin/su", "/system/bin/su", "/system/bin/.ext/su", "/system/bin/failsafe/su", "/system/sd/xbin/su", "/system/usr/we-need-root/su", "/sbin/su", "/su/bin/su"};

    /* renamed from: a */
    public static String m126560a(Context context) {
        return UMFrUtils.getCurrentProcessName(context);
    }

    /* renamed from: b */
    public static String m126567b(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            Field declaredField = ApplicationInfo.class.getDeclaredField("primaryCpuAbi");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(applicationInfo);
            return obj instanceof String ? (String) obj : "";
        } catch (Throwable th2) {
            UCrash.m126512a().mo126527a("UCrash.Utils", "get primary cpu abi failed", th2);
            return "";
        }
    }

    /* renamed from: c */
    public static String m126570c(Context context) {
        return UMUtils.getAppkey(context);
    }

    /* renamed from: d */
    public static String m126572d(Context context) {
        return DeviceConfig.getAppVersionName(context);
    }

    /* renamed from: e */
    public static String m126575e(Context context) {
        return DeviceConfig.getAppVersionCode(context);
    }

    /* renamed from: n */
    private static boolean m126584n() {
        try {
            for (String str : f119562a) {
                if (new File(str).exists()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m126586p() {
        String str;
        String str2;
        BufferedReader bufferedReader = null;
        String str3 = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/proc/cpuinfo"), 512);
            str2 = null;
            int i11 = 0;
            do {
                try {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        break;
                    }
                    String strTrim = line.substring(line.indexOf(Constants.COLON_SEPARATOR) + 1).trim();
                    if (line.startsWith("Hardware")) {
                        i11++;
                        str3 = strTrim;
                    } else if (line.startsWith("Processor")) {
                        i11++;
                        str2 = strTrim;
                    }
                } catch (Throwable unused) {
                    str = str3;
                    bufferedReader = bufferedReader2;
                    C30981k.m126543a(bufferedReader);
                    str3 = str;
                    if (TextUtils.isEmpty(str3)) {
                    }
                    if (TextUtils.isEmpty(str3)) {
                    }
                    if (TextUtils.isEmpty(str2)) {
                    }
                    return "processor: " + str2 + "/hardware: " + str3;
                }
            } while (i11 < 2);
            C30981k.m126543a(bufferedReader2);
        } catch (Throwable unused2) {
            str = null;
            str2 = null;
        }
        if (TextUtils.isEmpty(str3)) {
            try {
                str3 = Build.HARDWARE;
            } catch (Throwable unused3) {
            }
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        return "processor: " + str2 + "/hardware: " + str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061 A[Catch: all -> 0x0058, TRY_ENTER, TryCatch #1 {all -> 0x0058, blocks: (B:20:0x0054, B:27:0x0061, B:30:0x006b, B:32:0x0077, B:34:0x0081, B:37:0x0098, B:39:0x009d), top: B:47:0x0054 }] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m126587q() {
        FileInputStream fileInputStream;
        String strReplaceAll;
        String string;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            File file = new File(UMGlobalContext.getAppContext().getFilesDir().getParent(), "crashsdk/tags");
            if (file.exists() && !file.isDirectory()) {
                file.delete();
            }
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "unique");
            if (file2.exists()) {
                try {
                    fileInputStream = new FileInputStream(file2);
                } catch (Throwable unused) {
                    fileInputStream = null;
                }
                try {
                    byte[] bArr = new byte[48];
                    int i11 = fileInputStream.read(bArr);
                    if (i11 <= 0) {
                        C30981k.m126543a(fileInputStream);
                        return null;
                    }
                    ?? str = new String(bArr, 0, i11);
                    try {
                        C30981k.m126543a(fileInputStream);
                        strReplaceAll = str;
                    } catch (Throwable unused2) {
                        fileOutputStream2 = str;
                        return fileOutputStream2;
                    }
                } catch (Throwable unused3) {
                    C30981k.m126543a(fileInputStream);
                    strReplaceAll = null;
                    if (strReplaceAll != null) {
                    }
                    if (strReplaceAll == null) {
                    }
                    string = UUID.randomUUID().toString();
                    try {
                        fileOutputStream = new FileOutputStream(file2);
                        try {
                            fileOutputStream.write(string.getBytes());
                            fileOutputStream.flush();
                            C30981k.m126543a((Closeable) fileOutputStream);
                            return string;
                        } catch (Throwable unused4) {
                            fileOutputStream2 = fileOutputStream;
                            C30981k.m126543a((Closeable) fileOutputStream2);
                            return string;
                        }
                    } catch (Throwable unused5) {
                    }
                }
            } else {
                strReplaceAll = null;
            }
            if (strReplaceAll != null) {
                strReplaceAll = strReplaceAll.length() != 36 ? null : strReplaceAll.replaceAll("[^0-9a-zA-Z-]", Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            }
            if (strReplaceAll == null && !strReplaceAll.trim().isEmpty()) {
                return strReplaceAll;
            }
            string = UUID.randomUUID().toString();
            fileOutputStream = new FileOutputStream(file2);
            fileOutputStream.write(string.getBytes());
            fileOutputStream.flush();
            C30981k.m126543a((Closeable) fileOutputStream);
            return string;
        } catch (Throwable unused6) {
        }
    }

    /* renamed from: a */
    public static ActivityManager.ProcessErrorStateInfo m126559a() throws InterruptedException {
        ActivityManager activityManager = (ActivityManager) UMGlobalContext.getAppContext().getSystemService("activity");
        if (activityManager == null) {
            return null;
        }
        int iMyPid = Process.myPid();
        for (int i11 = 0; i11 < 50; i11++) {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState != null) {
                if (i11 % 2 == 0) {
                    UCrash.m126512a().mo126526a("UCrash.Utils", "state not null. times:" + (i11 / 2));
                }
                for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                    if (processErrorStateInfo.pid == iMyPid && processErrorStateInfo.condition == 2) {
                        UCrash.m126512a().mo126528b("UCrash.Utils", "anr info.pid:" + processErrorStateInfo.pid + ", info.condition:" + processErrorStateInfo.condition);
                        return processErrorStateInfo;
                    }
                }
            } else if (i11 % 2 == 0) {
                UCrash.m126512a().mo126526a("UCrash.Utils", "state empty. total:25, times:" + (i11 / 2));
            }
            try {
                Thread.sleep(500L);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: c */
    public static String m126569c() throws Throwable {
        int iMyPid = Process.myPid();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("logcat:\n");
        C30973c c30973cM126519a = C30973c.m126519a();
        int i11 = c30973cM126519a.f119519l;
        if (i11 > 0) {
            m126565a(iMyPid, sb2, "main", i11, 'D');
        }
        int i12 = c30973cM126519a.f119520m;
        if (i12 > 0) {
            m126565a(iMyPid, sb2, "system", i12, 'W');
        }
        int i13 = c30973cM126519a.f119521n;
        if (i13 > 0) {
            m126565a(iMyPid, sb2, C30836f.f118372ax, i13, 'I');
        }
        return sb2.toString();
    }

    /* renamed from: d */
    public static boolean m126573d() {
        return "1".equals(m126563a("debug.umeng.apm", "0"));
    }

    /* renamed from: e */
    public static String m126574e() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("memory info:\n");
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
                ActivityManager activityManager = (ActivityManager) UMGlobalContext.getAppContext().getSystemService("activity");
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
                }
            } catch (Throwable unused) {
            }
            sb2.append("\n");
            return sb2.toString();
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* renamed from: f */
    public static String m126576f() {
        BufferedReader bufferedReader;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("meminfo:\n");
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 1024);
            int i11 = 0;
            do {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb2.append(line.trim());
                    sb2.append("\n");
                    i11++;
                } catch (Throwable unused) {
                }
            } while (i11 < 500);
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        C30981k.m126543a(bufferedReader);
        sb2.append("\n");
        return sb2.toString();
    }

    /* renamed from: g */
    public static String m126577g() {
        BufferedReader bufferedReader;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("limits:\n");
        try {
            int i11 = 0;
            bufferedReader = new BufferedReader(new FileReader(String.format(Locale.US, "/proc/%d/limits", Integer.valueOf(Process.myPid()))), 1024);
            do {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb2.append(line.trim());
                    sb2.append("\n");
                    i11++;
                } catch (Throwable unused) {
                }
            } while (i11 < 100);
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        C30981k.m126543a(bufferedReader);
        sb2.append("\n");
        return sb2.toString();
    }

    /* renamed from: h */
    public static String m126578h() {
        BufferedReader bufferedReader;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("status:\n");
        try {
            int i11 = 0;
            bufferedReader = new BufferedReader(new FileReader(String.format(Locale.US, "/proc/%d/status", Integer.valueOf(Process.myPid()))), 1024);
            do {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb2.append(line.trim());
                    sb2.append("\n");
                    i11++;
                } catch (Throwable unused) {
                }
            } while (i11 < 200);
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        C30981k.m126543a(bufferedReader);
        sb2.append("\n");
        return sb2.toString();
    }

    /* renamed from: i */
    public static String m126579i() {
        StringBuilder sb2 = new StringBuilder();
        Map<String, String> mapM126521b = C30973c.m126519a().m126521b();
        String strRemove = mapM126521b.remove(UMCrash.KEY_HEADER_APPKEY);
        if (TextUtils.isEmpty(strRemove)) {
            strRemove = UMUtils.getAppkey(UMGlobalContext.getAppContext());
        }
        sb2.append("um_app_key: ");
        sb2.append(strRemove);
        sb2.append("\n");
        for (Map.Entry<String, String> entry : mapM126521b.entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                String value = entry.getValue();
                if (value == null) {
                    value = "";
                }
                sb2.append(key);
                sb2.append(": ");
                sb2.append(value);
                sb2.append("\n");
            }
        }
        return sb2.toString();
    }

    /* renamed from: j */
    public static String m126580j() {
        try {
            Intent intentRegisterReceiver = UMGlobalContext.getAppContext().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver == null) {
                return "null\n";
            }
            int intExtra = intentRegisterReceiver.getIntExtra("level", -1);
            int intExtra2 = intentRegisterReceiver.getIntExtra("voltage", -1);
            int intExtra3 = intentRegisterReceiver.getIntExtra("temperature", -1);
            int intExtra4 = intentRegisterReceiver.getIntExtra("status", -1);
            int i11 = 0;
            int i12 = intExtra4 == 1 ? -1 : intExtra4 == 2 ? 1 : intExtra4 == 5 ? 2 : 0;
            int intExtra5 = intentRegisterReceiver.getIntExtra("plugged", -1);
            if (intExtra5 == 1) {
                i11 = 1;
            } else if (intExtra5 == 2) {
                i11 = 2;
            }
            return "battery info:\nlevel: " + intExtra + "\nscale: " + intentRegisterReceiver.getIntExtra("scale", -1) + "\nhealth: " + intentRegisterReceiver.getIntExtra("health", -1) + "\npluged: " + i11 + "\nstatus: " + i12 + "\nvoltage: " + intExtra2 + "\ntemperature: " + intExtra3 + "\ntechnology: " + intentRegisterReceiver.getStringExtra("technology") + "\n";
        } catch (Throwable th2) {
            UCrash.m126512a().mo126527a("UCrash.Utils", "getBatteryInfo", th2);
            return "null\n";
        }
    }

    /* renamed from: m */
    public static String m126583m() {
        return String.format(Locale.US, "device status:\nhas root: %s\nbuild tags: %s\n", Boolean.valueOf(m126584n()), Build.TAGS);
    }

    /* renamed from: o */
    private static String m126585o() {
        String strM126563a;
        if (TextUtils.isEmpty(m126563a("ro.miui.ui.version.name", ""))) {
            strM126563a = null;
        } else {
            try {
                strM126563a = m126563a("ro.product.marketname", "");
                try {
                    if (TextUtils.isEmpty(strM126563a)) {
                        strM126563a = m126563a("ro.product.model", "");
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                strM126563a = "";
            }
        }
        if (TextUtils.isEmpty(strM126563a)) {
            strM126563a = Build.MODEL;
        }
        return strM126563a == null ? "" : strM126563a;
    }

    /* renamed from: k */
    public static String m126581k() {
        try {
            return m126571c(UMGlobalContext.getAppContext().getFilesDir().getParent());
        } catch (Throwable th2) {
            UCrash.m126512a().mo126527a("UCrash.Utils", "getDiskInfo", th2);
            return "\n";
        }
    }

    /* renamed from: l */
    public static String m126582l() {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return mainLooper.getThread().getName();
        }
        return null;
    }

    /* renamed from: b */
    public static String m126566b() {
        String canonicalPath;
        StringBuilder sb2 = new StringBuilder();
        try {
            File[] fileArrListFiles = new File("/proc/self/fd").listFiles(new FilenameFilter() { // from class: com.umeng.crash.m.1
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String str) {
                    return TextUtils.isDigitsOnly(str);
                }
            });
            if (fileArrListFiles != null) {
                sb2.append("opened file count: ");
                sb2.append(fileArrListFiles.length);
                sb2.append(", write limit: 0\n");
                sb2.append("opened files:\n");
                for (File file : fileArrListFiles) {
                    try {
                        canonicalPath = Os.readlink(file.getAbsolutePath());
                    } catch (Throwable unused) {
                        canonicalPath = null;
                    }
                    try {
                        if (TextUtils.isEmpty(canonicalPath)) {
                            canonicalPath = file.getCanonicalPath();
                        }
                    } catch (Exception unused2) {
                    }
                    sb2.append(file.getName());
                    sb2.append(" -> ");
                    sb2.append(TextUtils.isEmpty(canonicalPath) ? "" : canonicalPath.trim());
                    sb2.append('\n');
                }
            }
        } catch (Throwable unused3) {
        }
        sb2.append('\n');
        return sb2.toString();
    }

    /* renamed from: c */
    private static String m126571c(String str) {
        try {
            StatFs statFs = new StatFs(str);
            long blockSizeLong = statFs.getBlockSizeLong();
            return "disk info:\n" + str + ":\n  total:      " + ((statFs.getBlockCountLong() * blockSizeLong) / 1024) + " kB\n  available:  " + ((statFs.getAvailableBlocksLong() * blockSizeLong) / 1024) + " kB\n  free:       " + ((statFs.getFreeBlocksLong() * blockSizeLong) / 1024) + " kB\n  block size: " + blockSizeLong + " B\n";
        } catch (Throwable th2) {
            UCrash.m126512a().mo126527a("UCrash.Utils", "getDiskInfoImpl", th2);
            return "\n";
        }
    }

    /* renamed from: a */
    public static String m126562a(String str, long j11, String str2) {
        C30973c c30973cM126519a = C30973c.m126519a();
        C30975e c30975eM126523a = C30975e.m126523a();
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C37316a.f137891a, locale);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***\n");
        sb2.append(String.format(locale, "Basic Information: 'pid: %d/tid: %d/time: %s'\n", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()), simpleDateFormat.format(Long.valueOf(j11))));
        int i11 = Build.VERSION.SDK_INT;
        sb2.append(String.format(locale, "Cpu Information: 'abi: %s/%s'\n", TextUtils.join(",", Build.SUPPORTED_ABIS), m126586p()));
        sb2.append(String.format(locale, "Mobile Information: 'model: %s/version: %s/sdk: %d'\n", m126585o(), Build.VERSION.RELEASE, Integer.valueOf(i11)));
        sb2.append(String.format(locale, "Build fingerprint: '%s'\n", Build.FINGERPRINT));
        sb2.append(String.format(locale, "Runtime Information: 'start: %s/maxheap: %d/primaryabi: %s/ground: %s'\n", simpleDateFormat.format(Long.valueOf(c30973cM126519a.f119518k)), Long.valueOf(Runtime.getRuntime().maxMemory()), c30973cM126519a.f119516i, c30975eM126523a.f119531a ? "fg" : SpeechInfo.BEGIN));
        sb2.append(String.format(locale, "Application Information: 'version: %s/versioncode: %s'\n", c30973cM126519a.f119514g, c30973cM126519a.f119515h));
        sb2.append(String.format(locale, "CrashSDK Information: 'version: %s'\n", C40222a.f146518f));
        sb2.append(String.format(locale, "Report Name: %s\n", str2));
        sb2.append(String.format(locale, "UUID: %s\n", m126587q()));
        sb2.append(String.format(locale, "Log Type: %s\n", str));
        if ("anr".equals(str) || "jni".equals(str)) {
            sb2.append(String.format(locale, "Build time: %s\n", Long.valueOf(Build.TIME)));
            sb2.append(String.format(locale, "Build version incremental: %s\n", Build.VERSION.INCREMENTAL));
        }
        sb2.append(String.format(locale, "Activity: %s\n", TextUtils.isEmpty(c30975eM126523a.f119532b) ? "null" : c30975eM126523a.f119532b));
        return sb2.toString();
    }

    /* renamed from: b */
    public static String m126568b(String str) {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
            Thread key = entry.getKey();
            StackTraceElement[] value = entry.getValue();
            if (!TextUtils.equals(str, key.getName()) && value != null && value.length != 0) {
                sb2.append("--- --- --- ---\n");
                sb2.append("tid: ");
                sb2.append(key.getId());
                sb2.append(", name: ");
                sb2.append(key.getName());
                sb2.append("\n");
                sb2.append("java stacktrace:\n");
                for (StackTraceElement stackTraceElement : value) {
                    sb2.append("\tat ");
                    sb2.append(stackTraceElement.toString());
                    sb2.append("\n");
                }
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.io.Closeable] */
    /* renamed from: a */
    private static void m126565a(int i11, StringBuilder sb2, String str, int i12, char c11) throws Throwable {
        ?? r92;
        Throwable th2;
        BufferedReader bufferedReader;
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
        int i13 = i12;
        if (!z11) {
            i13 = (int) (i12 * 1.2d);
        }
        arrayList.add(Integer.toString(i13));
        if (z11) {
            arrayList.add("--pid");
            arrayList.add(string);
        }
        arrayList.add("*:".concat(String.valueOf(c11)));
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new ProcessBuilder(new String[0]).command(arrayList).start().getInputStream()));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            if (z11 || line.contains(str2)) {
                                sb2.append(line);
                                sb2.append("\n");
                            }
                        } else {
                            C30981k.m126543a(bufferedReader);
                            return;
                        }
                    } catch (Exception e12) {
                        e11 = e12;
                        UCrash.m126512a().mo126527a("UCrash.Utils", "get logcat failed", e11);
                        C30981k.m126543a(bufferedReader);
                        return;
                    }
                }
            } catch (Throwable th3) {
                th2 = th3;
                r92 = i13;
                C30981k.m126543a((Closeable) r92);
                throw th2;
            }
        } catch (Exception e13) {
            bufferedReader = null;
            e11 = e13;
        } catch (Throwable th4) {
            r92 = 0;
            th2 = th4;
            C30981k.m126543a((Closeable) r92);
            throw th2;
        }
    }

    /* renamed from: a */
    private static String m126563a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(C40592d.f148095f, String.class, String.class).invoke(cls, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    /* renamed from: a */
    public static String m126564a(boolean z11) {
        return String.format(Locale.US, "recent status:\nlast version: '%s'\ndumping all threads: %s\n", C30973c.m126519a().f119511d, Boolean.valueOf(z11));
    }

    /* renamed from: a */
    public static String m126561a(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("java stacktrace:\n");
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it = Thread.getAllStackTraces().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<Thread, StackTraceElement[]> next = it.next();
            if (TextUtils.equals(str, next.getKey().getName())) {
                StackTraceElement[] value = next.getValue();
                for (StackTraceElement stackTraceElement : value) {
                    sb2.append("\tat ");
                    sb2.append(stackTraceElement.toString());
                    sb2.append("\n");
                }
            }
        }
        return sb2.toString();
    }
}
