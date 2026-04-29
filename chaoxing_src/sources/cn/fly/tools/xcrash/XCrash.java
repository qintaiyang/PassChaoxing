package cn.fly.tools.xcrash;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C3388o;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.ResHelper;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class XCrash {
    private static String appId;
    private static String appVersion;
    private static boolean initialized;
    private static String logDir;
    private static final DefaultLogger LOGGER = new DefaultLogger();
    public static String nativeLibDir = null;

    public static class InitParameters {
        String appVersion = null;
        String logDir = null;
        int logFileMaintainDelayMs = 5000;
        int placeholderCountMax = 0;
        int placeholderSizeKb = 128;
        boolean enableJavaCrashHandler = true;
        boolean javaRethrow = true;
        int javaLogCountMax = 10;
        int javaLogcatSystemLines = 10;
        int javaLogcatEventsLines = 10;
        int javaLogcatMainLines = 30;
        boolean javaDumpFds = false;
        boolean javaDumpNetworkInfo = false;
        boolean javaDumpAllThreads = true;
        int javaDumpAllThreadsCountMax = 0;
        String[] javaDumpAllThreadsWhiteList = null;
        ICrashCallback javaCallback = null;
        boolean enableNativeCrashHandler = true;
        boolean nativeRethrow = true;
        int nativeLogCountMax = 10;
        int nativeLogcatSystemLines = 10;
        int nativeLogcatEventsLines = 10;
        int nativeLogcatMainLines = 20;
        boolean nativeDumpElfHash = false;
        boolean nativeDumpMap = false;
        boolean nativeDumpFds = false;
        boolean nativeDumpNetworkInfo = false;
        boolean nativeDumpAllThreads = true;
        int nativeDumpAllThreadsCountMax = 0;
        String[] nativeDumpAllThreadsWhiteList = null;
        ICrashCallback nativeCallback = null;
        boolean enableAnrHandler = false;
        boolean anrRethrow = false;
        boolean anrCheckProcessState = false;
        int anrLogCountMax = 10;
        int anrLogcatSystemLines = 10;
        int anrLogcatEventsLines = 10;
        int anrLogcatMainLines = 20;
        boolean anrDumpFds = false;
        boolean anrDumpNetworkInfo = false;
        ICrashCallback anrCallback = null;
        ICrashCallback anrFastCallback = null;

        public InitParameters disableJavaCrashHandler() {
            this.enableJavaCrashHandler = false;
            return this;
        }

        public InitParameters disableNativeCrashHandler() {
            this.enableNativeCrashHandler = false;
            return this;
        }

        public InitParameters enableJavaCrashHandler() {
            this.enableJavaCrashHandler = true;
            return this;
        }

        public InitParameters enableNativeCrashHandler() {
            this.enableNativeCrashHandler = true;
            return this;
        }

        public InitParameters setJavaLogCountMax(int i11) {
            if (i11 < 1) {
                i11 = 1;
            }
            this.javaLogCountMax = i11;
            return this;
        }

        public InitParameters setNativeLogCountMax(int i11) {
            if (i11 < 1) {
                i11 = 1;
            }
            this.nativeLogCountMax = i11;
            return this;
        }

        public InitParameters setAppVersion(String str) {
            this.appVersion = str;
            return this;
        }

        public InitParameters setJavaCallback(ICrashCallback iCrashCallback) {
            this.javaCallback = iCrashCallback;
            return this;
        }

        public InitParameters setJavaDumpAllThreads(boolean z11) {
            this.javaDumpAllThreads = z11;
            return this;
        }

        public InitParameters setJavaDumpAllThreadsCountMax(int i11) {
            if (i11 < 0) {
                i11 = 0;
            }
            this.javaDumpAllThreadsCountMax = i11;
            return this;
        }

        public InitParameters setJavaDumpAllThreadsWhiteList(String[] strArr) {
            this.javaDumpAllThreadsWhiteList = strArr;
            return this;
        }

        public InitParameters setJavaDumpFds(boolean z11) {
            this.javaDumpFds = z11;
            return this;
        }

        public InitParameters setJavaDumpNetworkInfo(boolean z11) {
            this.javaDumpNetworkInfo = z11;
            return this;
        }

        public InitParameters setJavaLogcatEventsLines(int i11) {
            this.javaLogcatEventsLines = i11;
            return this;
        }

        public InitParameters setJavaLogcatMainLines(int i11) {
            this.javaLogcatMainLines = i11;
            return this;
        }

        public InitParameters setJavaLogcatSystemLines(int i11) {
            this.javaLogcatSystemLines = i11;
            return this;
        }

        public InitParameters setJavaRethrow(boolean z11) {
            this.javaRethrow = z11;
            return this;
        }

        public InitParameters setLogDir(String str) {
            this.logDir = str;
            return this;
        }

        public InitParameters setLogFileMaintainDelayMs(int i11) {
            if (i11 < 0) {
                i11 = 0;
            }
            this.logFileMaintainDelayMs = i11;
            return this;
        }

        public InitParameters setNativeCallback(ICrashCallback iCrashCallback) {
            this.nativeCallback = iCrashCallback;
            return this;
        }

        public InitParameters setNativeDumpAllThreads(boolean z11) {
            this.nativeDumpAllThreads = z11;
            return this;
        }

        public InitParameters setNativeDumpAllThreadsCountMax(int i11) {
            if (i11 < 0) {
                i11 = 0;
            }
            this.nativeDumpAllThreadsCountMax = i11;
            return this;
        }

        public InitParameters setNativeDumpAllThreadsWhiteList(String[] strArr) {
            this.nativeDumpAllThreadsWhiteList = strArr;
            return this;
        }

        public InitParameters setNativeDumpElfHash(boolean z11) {
            this.nativeDumpElfHash = z11;
            return this;
        }

        public InitParameters setNativeDumpFds(boolean z11) {
            this.nativeDumpFds = z11;
            return this;
        }

        public InitParameters setNativeDumpMap(boolean z11) {
            this.nativeDumpMap = z11;
            return this;
        }

        public InitParameters setNativeLogcatEventsLines(int i11) {
            this.nativeLogcatEventsLines = i11;
            return this;
        }

        public InitParameters setNativeLogcatMainLines(int i11) {
            this.nativeLogcatMainLines = i11;
            return this;
        }

        public InitParameters setNativeLogcatSystemLines(int i11) {
            this.nativeLogcatSystemLines = i11;
            return this;
        }

        public InitParameters setNativeRethrow(boolean z11) {
            this.nativeRethrow = z11;
            return this;
        }

        public InitParameters setPlaceholderCountMax(int i11) {
            if (i11 < 0) {
                i11 = 0;
            }
            this.placeholderCountMax = i11;
            return this;
        }

        public InitParameters setPlaceholderSizeKb(int i11) {
            if (i11 < 0) {
                i11 = 0;
            }
            this.placeholderSizeKb = i11;
            return this;
        }
    }

    public static int init(Context context) {
        return init(context, null);
    }

    public static String getAppId() {
        return appId;
    }

    public static String getAppVersion() {
        return appVersion;
    }

    public static String getLogDir() {
        return logDir;
    }

    public static DefaultLogger getLogger() {
        return LOGGER;
    }

    public static synchronized int init(Context context, InitParameters initParameters) {
        try {
            if (initialized) {
                return 0;
            }
            initialized = true;
            if (context == null) {
                return -1;
            }
            Context applicationContext = context.getApplicationContext();
            Context context2 = applicationContext != null ? applicationContext : context;
            InitParameters initParameters2 = initParameters == null ? new InitParameters() : initParameters;
            String packageName = context2.getPackageName();
            appId = packageName;
            if (TextUtils.isEmpty(packageName)) {
                appId = C3388o.m6899a("007Hdg=eZeh.eZdkfg]e");
            }
            if (TextUtils.isEmpty(initParameters2.appVersion)) {
                initParameters2.appVersion = FlySDK.SDK_VERSION_NAME;
            }
            appVersion = initParameters2.appVersion;
            nativeLibDir = context2.getApplicationInfo().nativeLibraryDir;
            if (TextUtils.isEmpty(initParameters2.logDir)) {
                String str = context2.getFilesDir() + C3388o.m6899a("001l") + "fvv/fly_tombstones";
                ResHelper.checkAndCreateDir(str);
                initParameters2.logDir = str;
            }
            logDir = initParameters2.logDir;
            Process.myPid();
            C3479DH.SyncMtd.getCurrentProcessName();
            FileManager.getInstance().initialize(initParameters2.logDir, initParameters2.javaLogCountMax, initParameters2.nativeLogCountMax, initParameters2.placeholderCountMax, initParameters2.placeholderSizeKb, initParameters2.logFileMaintainDelayMs);
            int iInitialize = initParameters2.enableNativeCrashHandler ? NativeHandler.getInstance().initialize(context2, appId, initParameters2.appVersion, initParameters2.logDir, initParameters2.enableNativeCrashHandler, initParameters2.nativeRethrow, initParameters2.nativeLogcatSystemLines, initParameters2.nativeLogcatEventsLines, initParameters2.nativeLogcatMainLines, initParameters2.nativeDumpElfHash, initParameters2.nativeDumpMap, initParameters2.nativeDumpFds, initParameters2.nativeDumpNetworkInfo, initParameters2.nativeDumpAllThreads, initParameters2.nativeDumpAllThreadsCountMax, initParameters2.nativeDumpAllThreadsWhiteList, initParameters2.nativeCallback, false, initParameters2.anrRethrow, initParameters2.anrCheckProcessState, initParameters2.anrLogcatSystemLines, initParameters2.anrLogcatEventsLines, initParameters2.anrLogcatMainLines, initParameters2.anrDumpFds, initParameters2.anrDumpNetworkInfo, initParameters2.anrCallback, initParameters2.anrFastCallback) : 0;
            FileManager.getInstance().maintain();
            return iInitialize;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private XCrash() {
    }

    /* renamed from: fC */
    public static Class<?> m8352fC(String str) throws Throwable {
        if (NativeHandler.nrInited()) {
            return NativeHandler.m8351fC(str);
        }
        return null;
    }

    public static Object get0(Object obj, String str, boolean z11, String str2) throws Throwable {
        if (NativeHandler.nrInited()) {
            return NativeHandler.get0(obj, str, z11, str2);
        }
        return null;
    }

    public static Object inv0(Object obj, String str, boolean z11, String str2, String[] strArr, Object... objArr) throws Throwable {
        if (NativeHandler.nrInited()) {
            return NativeHandler.inv0(obj, str, z11, str2, strArr, objArr);
        }
        return null;
    }

    public static boolean nrInited() {
        return NativeHandler.nrInited();
    }

    public static void set0(Object obj, String str, boolean z11, String str2, Object obj2) throws Throwable {
        if (NativeHandler.nrInited()) {
            NativeHandler.set0(obj, str, z11, str2, obj2);
        }
    }
}
