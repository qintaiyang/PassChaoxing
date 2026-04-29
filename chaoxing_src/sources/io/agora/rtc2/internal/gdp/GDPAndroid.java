package io.agora.rtc2.internal.gdp;

import android.app.ActivityManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.opengl.GLES20;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.bumptech.glide.load.engine.executor.C5464b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.panoramagl.enumerations.PLCameraParameterType;
import com.umeng.analytics.pro.C30777bt;
import io.agora.base.internal.CalledByNative;
import io.agora.base.internal.ContextUtils;
import io.agora.base.internal.Logging;
import io.agora.base.internal.ThreadUtils;
import io.agora.rtc2.internal.CommonUtility;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class GDPAndroid {
    private static final FileFilter CPU_FILTER = new FileFilter() { // from class: io.agora.rtc2.internal.gdp.GDPAndroid.2
        @Override // java.io.FileFilter
        public boolean accept(File pathname) {
            String name = pathname.getName();
            if (!name.startsWith(C30777bt.f118049w)) {
                return false;
            }
            for (int i11 = 3; i11 < name.length(); i11++) {
                if (!Character.isDigit(name.charAt(i11))) {
                    return false;
                }
            }
            return true;
        }
    };
    private static final List<String> CPU_TEMP_FILE_PATHS = Arrays.asList("/sys/devices/system/cpu/cpu0/cpufreq/cpu_temp", "/sys/devices/system/cpu/cpu0/cpufreq/FakeShmoo_cpu_temp", "/sys/class/thermal/thermal_zone0/temp", "/sys/class/i2c-adapter/i2c-4/4-004c/temperature", "/sys/devices/platform/tegra-i2c.3/i2c-4/4-004c/temperature", "/sys/devices/platform/omap/omap_temp_sensor.0/temperature", "/sys/devices/platform/tegra_tmon/temp1_input", "/sys/kernel/debug/tegra_thermal/temp_tj", "/sys/devices/platform/s5p-tmu/temperature", "/sys/class/thermal/thermal_zone1/temp", "/sys/class/hwmon/hwmon0/device/temp1_input", "/sys/devices/virtual/thermal/thermal_zone1/temp", "/sys/devices/virtual/thermal/thermal_zone0/temp", "/sys/class/thermal/thermal_zone3/temp", "/sys/class/thermal/thermal_zone4/temp", "/sys/class/hwmon/hwmonX/temp1_input", "/sys/devices/platform/s5p-tmu/curr_temp");
    private static final int DEVICEINFO_UNKNOWN = -1;
    private static final int OP_TIMEOUT_MS = 100;
    private static final String TAG = "GDPAndroid";
    private static boolean mockGDPAndroid;
    private String mGpuVendor = "unkown";
    private String mGpuRenderer = "unkown";

    @NBSInstrumented
    public static class BackGround implements Runnable {

        /* renamed from: bg */
        static boolean f129547bg;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final CountDownLatch runDone = new CountDownLatch(1);

        public boolean checkBackgroundSafe() {
            new Thread(this).start();
            if (!ThreadUtils.awaitUninterruptibly(this.runDone, 100L)) {
                Logging.m137317e(GDPAndroid.TAG, "checkBackgroundSafe timeout");
            }
            return f129547bg;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            int i11 = runningAppProcessInfo.importance;
            if (i11 != 100 && i11 != 200) {
                z11 = true;
            } else {
                z11 = false;
            }
            f129547bg = z11;
            this.runDone.countDown();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @NBSInstrumented
    public static class BatteryLevel implements Runnable {
        static int batt;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final CountDownLatch runDone = new CountDownLatch(1);

        public int getBatteryLevelSafe() {
            new Thread(this).start();
            if (!ThreadUtils.awaitUninterruptibly(this.runDone, 100L)) {
                Logging.m137317e(GDPAndroid.TAG, "getBatteryLevelSafe timeout");
            }
            return batt;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            batt = GDPAndroid.getBatteryLevel();
            this.runDone.countDown();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @NBSInstrumented
    public static class CPUMaxFreqKHz implements Runnable {
        static int freq = -1;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final CountDownLatch runDone = new CountDownLatch(1);

        public int getCPUMaxFreqKHzSafe() {
            new Thread(this).start();
            if (!ThreadUtils.awaitUninterruptibly(this.runDone, 100L)) {
                Logging.m137317e(GDPAndroid.TAG, "getCPUMaxFreqKHzSafe timeout");
            }
            return freq;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            freq = GDPAndroid.getCPUMaxFreqKHz();
            this.runDone.countDown();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @NBSInstrumented
    public static class CPUTemperature implements Runnable {
        static double currentTemp;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final CountDownLatch runDone = new CountDownLatch(1);

        public int getCpuTemperatureSafe() {
            new Thread(this).start();
            if (!ThreadUtils.awaitUninterruptibly(this.runDone, 100L)) {
                Logging.m137317e(GDPAndroid.TAG, "getCpuTemperatureSafe timeout");
            }
            return (int) (currentTemp * 1000.0d);
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            StringBuilder sb2;
            NBSRunnableInstrumentation.preRunMethod(this);
            for (int i11 = 0; i11 < GDPAndroid.CPU_TEMP_FILE_PATHS.size(); i11++) {
                String str = (String) GDPAndroid.CPU_TEMP_FILE_PATHS.get(i11);
                double oneLine = GDPAndroid.readOneLine(new File(str));
                if (!GDPAndroid.isTemperatureValid(oneLine) && !GDPAndroid.mockGDPAndroid) {
                    double d11 = oneLine / 1000.0d;
                    if (GDPAndroid.isTemperatureValid(d11)) {
                        currentTemp = d11;
                        sb2 = new StringBuilder();
                        sb2.append("getCpuTemperature valid path:");
                        sb2.append(str);
                        Logging.m137316d(GDPAndroid.TAG, sb2.toString());
                        break;
                    }
                } else {
                    currentTemp = oneLine;
                    sb2 = new StringBuilder();
                    sb2.append("getCpuTemperature valid path:");
                    sb2.append(str);
                    Logging.m137316d(GDPAndroid.TAG, sb2.toString());
                    break;
                }
            }
            this.runDone.countDown();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @NBSInstrumented
    public static class NumberOfCpuCores implements Runnable {
        static int cores = -1;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final CountDownLatch runDone = new CountDownLatch(1);

        public int getNumberOfCpuCoresSafe() {
            new Thread(this).start();
            if (!ThreadUtils.awaitUninterruptibly(this.runDone, 100L)) {
                Logging.m137317e(GDPAndroid.TAG, "getNumberOfCpuCoresSafe timeout");
            }
            return cores;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            cores = GDPAndroid.getNumberOfCPUCores();
            this.runDone.countDown();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @NBSInstrumented
    public static class TotalMemory implements Runnable {
        static int mem;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final CountDownLatch runDone = new CountDownLatch(1);

        public int getTotalMemorySafe() {
            new Thread(this).start();
            if (!ThreadUtils.awaitUninterruptibly(this.runDone, 100L)) {
                Logging.m137317e(GDPAndroid.TAG, "getTotalMemorySafe timeout");
            }
            return mem;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            mem = (int) (GDPAndroid.getTotalMemory(ContextUtils.getApplicationContext()) / 1024);
            this.runDone.countDown();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    private static int extractValue(byte[] buffer, int index) {
        byte b11;
        while (index < buffer.length && (b11 = buffer[index]) != 10) {
            if (Character.isDigit(b11)) {
                int i11 = index + 1;
                while (i11 < buffer.length && Character.isDigit(buffer[i11])) {
                    i11++;
                }
                return Integer.parseInt(new String(buffer, 0, index, i11 - index));
            }
            index++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getCPUMaxFreqKHz() {
        int unknowCPUMax = -1;
        int maxFreq = -1;
        for (int i11 = 0; i11 < getNumberOfCPUCores(); i11++) {
            try {
                maxFreq = getMaxFreq(i11, maxFreq);
            } catch (IOException unused) {
            }
        }
        unknowCPUMax = (maxFreq == -1 || mockGDPAndroid) ? getUnknowCPUMax(maxFreq) : maxFreq;
        Logging.m137316d(TAG, "max freq:" + unknowCPUMax);
        return unknowCPUMax;
    }

    private static int getCoresFromFileInfo(String fileLocation) throws Throwable {
        FileInputStream fileInputStream;
        Throwable th2;
        BufferedReader bufferedReader;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(fileLocation);
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                try {
                    int coresFromFileString = getCoresFromFileString(bufferedReader.readLine());
                    try {
                        fileInputStream.close();
                        bufferedReader.close();
                        return coresFromFileString;
                    } catch (IOException e11) {
                        e11.printStackTrace();
                        return coresFromFileString;
                    }
                } catch (IOException unused) {
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                            return -1;
                        }
                    }
                    if (bufferedReader == null) {
                        return -1;
                    }
                    bufferedReader.close();
                    return -1;
                } catch (Throwable th3) {
                    th2 = th3;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                            throw th2;
                        }
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th2;
                }
            } catch (IOException unused2) {
                bufferedReader = null;
            } catch (Throwable th4) {
                th2 = th4;
                bufferedReader = null;
            }
        } catch (IOException unused3) {
            bufferedReader = null;
        } catch (Throwable th5) {
            fileInputStream = null;
            th2 = th5;
            bufferedReader = null;
        }
    }

    private boolean isEGL14SupportedHere() {
        return true;
    }

    private static int match(int i11, String textToMatch, int length, byte[] buffer) {
        for (int i12 = i11; i12 < length; i12++) {
            int i13 = i12 - i11;
            if (buffer[i12] != textToMatch.charAt(i13)) {
                return -1;
            }
            if (i13 == textToMatch.length() - 1) {
                return extractValue(buffer, i12);
            }
        }
        return -1;
    }

    private void gatherGlInfo() {
        try {
            HandlerThread handlerThread = new HandlerThread("Get_GL_info_thread");
            handlerThread.start();
            ThreadUtils.invokeAtFrontUninterruptibly(new Handler(handlerThread.getLooper()), new Runnable() { // from class: io.agora.rtc2.internal.gdp.GDPAndroid.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    EglCore eglCore = new EglCore(null, 2);
                    OffscreenSurface offscreenSurface = new OffscreenSurface(eglCore, 1, 1);
                    offscreenSurface.makeCurrent();
                    GDPAndroid.this.mGpuVendor = GLES20.glGetString(PLCameraParameterType.PLCameraParameterTypeAllZoom);
                    GDPAndroid.this.mGpuRenderer = GLES20.glGetString(7937);
                    offscreenSurface.release();
                    eglCore.release();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            handlerThread.quit();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private static int getCoresFromCPUFileList() {
        return new File(C5464b.f15975c).listFiles(CPU_FILTER).length;
    }

    private static int getCoresFromFileString(String str) {
        if (str == null || !str.matches("0-[\\d]+$")) {
            return -1;
        }
        return Integer.valueOf(str.substring(2)).intValue() + 1;
    }

    private static int getMaxFreq(int i11, int maxFreq) throws IOException {
        File file = new File("/sys/devices/system/cpu/cpu" + i11 + "/cpufreq/cpuinfo_max_freq");
        if (file.exists() && file.canRead()) {
            byte[] bArr = new byte[128];
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    int i12 = fileInputStream.read(bArr);
                    int i13 = 0;
                    while (Character.isDigit(bArr[i13]) && i13 < i12) {
                        i13++;
                    }
                    int i14 = Integer.parseInt(new String(bArr, 0, i13));
                    if (i14 > maxFreq) {
                        maxFreq = i14;
                    }
                    return maxFreq;
                } finally {
                    fileInputStream.close();
                }
            } catch (FileNotFoundException | NumberFormatException | SecurityException unused) {
            }
        }
        return maxFreq;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getNumberOfCPUCores() {
        AtomicInteger atomicInteger = new AtomicInteger();
        try {
            atomicInteger.set(getCoresFromFileInfo("/sys/devices/system/cpu/possible"));
            if (atomicInteger.get() == -1 || mockGDPAndroid) {
                atomicInteger.set(getCoresFromFileInfo("/sys/devices/system/cpu/present"));
            }
            if (atomicInteger.get() == -1 || mockGDPAndroid) {
                atomicInteger.set(getCoresFromCPUFileList());
            }
        } catch (NullPointerException | SecurityException unused) {
            atomicInteger.set(-1);
        }
        Logging.m137316d(TAG, "cores:" + atomicInteger);
        return atomicInteger.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long getTotalMemory(Context c11) {
        if (c11 == null) {
            return 0L;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) c11.getSystemService("activity");
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
        }
        Logging.m137316d(TAG, "total mem:" + memoryInfo.totalMem);
        return memoryInfo.totalMem;
    }

    public static int getUnknowCPUMax(int maxFreq) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream("/proc/cpuinfo");
            int fileForValue = parseFileForValue("cpu MHz", fileInputStream);
            try {
                fileInputStream.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            int i11 = fileForValue * 1000;
            if (i11 > maxFreq) {
                return i11;
            }
            return -1;
        } catch (IOException | SecurityException unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isTemperatureValid(double temp) {
        return temp >= -30.0d && temp <= 250.0d;
    }

    private static int parseFileForValue(String textToMatch, FileInputStream stream) throws IOException {
        byte[] bArr = new byte[1024];
        try {
            int i11 = stream.read(bArr);
            int i12 = 0;
            while (i12 < i11) {
                byte b11 = bArr[i12];
                if (b11 == 10 || i12 == 0) {
                    if (b11 == 10) {
                        i12++;
                    }
                    int iMatch = match(i12, textToMatch, i11, bArr);
                    if (iMatch > 0) {
                        return iMatch;
                    }
                }
                i12++;
            }
            return -1;
        } catch (IOException | NumberFormatException e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    public static void setMockGDPAndroid(boolean mock) {
        mockGDPAndroid = mock;
    }

    @CalledByNative
    public boolean checkBackground() {
        return new BackGround().checkBackgroundSafe();
    }

    @CalledByNative
    public int getBattery() {
        return new BatteryLevel().getBatteryLevelSafe();
    }

    @CalledByNative
    public int getCpuClock() {
        return new CPUMaxFreqKHz().getCPUMaxFreqKHzSafe();
    }

    @CalledByNative
    public int getCpuCores() {
        return new NumberOfCpuCores().getNumberOfCpuCoresSafe();
    }

    public int getCpuTemperature() {
        return new CPUTemperature().getCpuTemperatureSafe();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x005b A[EXC_TOP_SPLITTER, PHI: r2 r3
  0x005b: PHI (r2v4 java.io.FileReader) = (r2v3 java.io.FileReader), (r2v7 java.io.FileReader) binds: [B:28:0x0059, B:35:0x006b] A[DONT_GENERATE, DONT_INLINE]
  0x005b: PHI (r3v7 java.lang.String) = (r3v6 java.lang.String), (r3v9 java.lang.String) binds: [B:28:0x0059, B:35:0x006b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @CalledByNative
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getCpuVendor() throws Throwable {
        String str;
        FileReader fileReader;
        Throwable th2;
        FileReader fileReader2 = null;
        str = null;
        str = null;
        String str2 = null;
        fileReader2 = null;
        try {
            try {
                fileReader = new FileReader("/proc/cpuinfo");
            } catch (Throwable th3) {
                fileReader = null;
                th2 = th3;
            }
        } catch (FileNotFoundException e11) {
            e = e11;
            str = null;
        } catch (IOException e12) {
            e = e12;
            str = null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.contains("Hardware")) {
                    str2 = line.split(":\\s+", 2)[1];
                    break;
                }
            }
            fileReader.close();
            try {
                fileReader.close();
            } catch (IOException e13) {
                Logging.m137318e(TAG, "failed to close proc file", e13);
            }
        } catch (FileNotFoundException e14) {
            e = e14;
            str = str2;
            fileReader2 = fileReader;
            Logging.m137318e(TAG, "getCpuName failed, no /proc/cpuinfo found in system", e);
            if (fileReader2 != null) {
                try {
                    fileReader2.close();
                } catch (IOException e15) {
                    Logging.m137318e(TAG, "failed to close proc file", e15);
                }
            }
            str2 = str;
            if (TextUtils.isEmpty(str2)) {
            }
        } catch (IOException e16) {
            e = e16;
            str = str2;
            fileReader2 = fileReader;
            Logging.m137318e(TAG, "getCpuName failed,", e);
            if (fileReader2 != null) {
            }
            str2 = str;
            if (TextUtils.isEmpty(str2)) {
            }
        } catch (Throwable th4) {
            th2 = th4;
            if (fileReader != null) {
                try {
                    fileReader.close();
                } catch (IOException e17) {
                    Logging.m137318e(TAG, "failed to close proc file", e17);
                }
            }
            throw th2;
        }
        if (TextUtils.isEmpty(str2)) {
            return Build.HARDWARE;
        }
        return str2 + ", " + Build.HARDWARE;
    }

    @CalledByNative
    public String getGpuRenderer() {
        return this.mGpuRenderer;
    }

    @CalledByNative
    public String getGpuVendor() {
        return this.mGpuVendor;
    }

    @CalledByNative
    public int getOsVersion() {
        return Build.VERSION.SDK_INT;
    }

    @CalledByNative
    public int getRam() {
        return new TotalMemory().getTotalMemorySafe();
    }

    @CalledByNative
    public GDPAndroid() {
        if (isEGL14SupportedHere() && !CommonUtility.isSimulator()) {
            gatherGlInfo();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getBatteryLevel() {
        if (ContextUtils.getApplicationContext() != null) {
            if (!mockGDPAndroid) {
                BatteryManager batteryManager = (BatteryManager) ContextUtils.getApplicationContext().getSystemService("batterymanager");
                if (batteryManager != null) {
                    return batteryManager.getIntProperty(4);
                }
                return 0;
            }
            Intent intentRegisterReceiver = new ContextWrapper(ContextUtils.getApplicationContext()).registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                return (intentRegisterReceiver.getIntExtra("level", -1) * 100) / intentRegisterReceiver.getIntExtra("scale", -1);
            }
            return 0;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x008a, code lost:
    
        if (r4 != null) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031 A[Catch: IOException -> 0x0036, PHI: r1 r3 r4 r6
  0x0031: PHI (r1v7 double) = (r1v0 double), (r1v0 double), (r1v0 double), (r1v13 double) binds: [B:53:0x008a, B:60:0x009a, B:67:0x00aa, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]
  0x0031: PHI (r3v14 java.io.FileInputStream) = 
  (r3v15 java.io.FileInputStream)
  (r3v11 java.io.FileInputStream)
  (r3v12 java.io.FileInputStream)
  (r3v15 java.io.FileInputStream)
 binds: [B:53:0x008a, B:60:0x009a, B:67:0x00aa, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]
  0x0031: PHI (r4v14 java.io.BufferedReader) = 
  (r4v10 java.io.BufferedReader)
  (r4v11 java.io.BufferedReader)
  (r4v12 java.io.BufferedReader)
  (r4v26 java.io.BufferedReader)
 binds: [B:53:0x008a, B:60:0x009a, B:67:0x00aa, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]
  0x0031: PHI (r6v19 'e' ??) = (r6v15 'e' ??), (r6v16 'e' ??), (r6v17 'e' ??), (r6v25 'e' ??) binds: [B:53:0x008a, B:60:0x009a, B:67:0x00aa, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {IOException -> 0x0036, blocks: (B:12:0x002b, B:13:0x0031, B:50:0x0082, B:52:0x0087, B:57:0x0092, B:59:0x0097, B:64:0x00a2, B:66:0x00a7), top: B:82:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0092 A[Catch: IOException -> 0x0036, TRY_ENTER, TryCatch #2 {IOException -> 0x0036, blocks: (B:12:0x002b, B:13:0x0031, B:50:0x0082, B:52:0x0087, B:57:0x0092, B:59:0x0097, B:64:0x00a2, B:66:0x00a7), top: B:82:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0097 A[Catch: IOException -> 0x0036, TRY_LEAVE, TryCatch #2 {IOException -> 0x0036, blocks: (B:12:0x002b, B:13:0x0031, B:50:0x0082, B:52:0x0087, B:57:0x0092, B:59:0x0097, B:64:0x00a2, B:66:0x00a7), top: B:82:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a2 A[Catch: IOException -> 0x0036, TRY_ENTER, TryCatch #2 {IOException -> 0x0036, blocks: (B:12:0x002b, B:13:0x0031, B:50:0x0082, B:52:0x0087, B:57:0x0092, B:59:0x0097, B:64:0x00a2, B:66:0x00a7), top: B:82:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a7 A[Catch: IOException -> 0x0036, TRY_LEAVE, TryCatch #2 {IOException -> 0x0036, blocks: (B:12:0x002b, B:13:0x0031, B:50:0x0082, B:52:0x0087, B:57:0x0092, B:59:0x0097, B:64:0x00a2, B:66:0x00a7), top: B:82:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00b8 A[Catch: IOException -> 0x00b4, TryCatch #3 {IOException -> 0x00b4, blocks: (B:71:0x00b0, B:75:0x00b8, B:77:0x00bd), top: B:84:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00bd A[Catch: IOException -> 0x00b4, TRY_LEAVE, TryCatch #3 {IOException -> 0x00b4, blocks: (B:71:0x00b0, B:75:0x00b8, B:77:0x00bd), top: B:84:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r6v25, types: [java.io.InputStreamReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.IOException, java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double readOneLine(File e11) throws Throwable {
        BufferedReader bufferedReader;
        FileInputStream fileInputStream;
        IOException e12;
        FileNotFoundException e13;
        Object obj;
        double d11 = -100000.0d;
        if (!e11.exists() || !e11.canRead()) {
            return -100000.0d;
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream((File) e11);
                } catch (IOException e14) {
                    e11 = e14;
                    e11.printStackTrace();
                }
                try {
                    e11 = new InputStreamReader(fileInputStream);
                } catch (FileNotFoundException e15) {
                    e = e15;
                    bufferedReader = null;
                    e13 = e;
                    e11 = bufferedReader;
                    e13.printStackTrace();
                    if (fileInputStream != null) {
                    }
                    if (e11 != 0) {
                    }
                    if (bufferedReader != null) {
                    }
                    return d11;
                } catch (IOException e16) {
                    e = e16;
                    bufferedReader = null;
                    e12 = e;
                    e11 = bufferedReader;
                    e12.printStackTrace();
                    if (fileInputStream != null) {
                    }
                    if (e11 != 0) {
                    }
                    if (bufferedReader != null) {
                    }
                    return d11;
                } catch (SecurityException unused) {
                    obj = null;
                    bufferedReader = null;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = null;
                    th = th;
                    e11 = bufferedReader;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e17) {
                            e17.printStackTrace();
                            throw th;
                        }
                    }
                    if (e11 != 0) {
                        e11.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
            } catch (FileNotFoundException e18) {
                e = e18;
                fileInputStream = null;
                bufferedReader = null;
            } catch (IOException e19) {
                e = e19;
                fileInputStream = null;
                bufferedReader = null;
            } catch (SecurityException unused2) {
                e11 = 0;
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            bufferedReader = new BufferedReader(e11);
            try {
                d11 = Double.parseDouble(bufferedReader.readLine());
                fileInputStream.close();
                e11.close();
            } catch (FileNotFoundException e21) {
                e13 = e21;
                e13.printStackTrace();
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                if (e11 != 0) {
                    e11.close();
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                return d11;
            } catch (IOException e22) {
                e12 = e22;
                e12.printStackTrace();
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                if (e11 != 0) {
                    e11.close();
                }
                if (bufferedReader != null) {
                }
                return d11;
            } catch (SecurityException unused3) {
                obj = e11;
                fileInputStream2 = fileInputStream;
                e11 = obj;
                if (fileInputStream2 != null) {
                    fileInputStream2.close();
                }
                if (e11 != 0) {
                    e11.close();
                }
            }
        } catch (FileNotFoundException e23) {
            bufferedReader = null;
            e13 = e23;
        } catch (IOException e24) {
            bufferedReader = null;
            e12 = e24;
        } catch (SecurityException unused4) {
            bufferedReader = null;
            obj = e11;
        } catch (Throwable th5) {
            bufferedReader = null;
            th = th5;
            if (fileInputStream != null) {
            }
            if (e11 != 0) {
            }
            if (bufferedReader != null) {
            }
            throw th;
        }
        bufferedReader.close();
        return d11;
    }
}
