package com.p457uc.crashsdk.export;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.webkit.ValueCallback;
import com.p457uc.crashsdk.C30702a;
import com.p457uc.crashsdk.C30711b;
import com.p457uc.crashsdk.C30713d;
import com.p457uc.crashsdk.C30714e;
import com.p457uc.crashsdk.C30716g;
import com.p457uc.crashsdk.JNIBridge;
import com.p457uc.crashsdk.p458a.C30703a;
import com.p457uc.crashsdk.p458a.C30706d;
import com.p457uc.crashsdk.p458a.C30709g;
import com.p457uc.crashsdk.p458a.C30710h;
import com.umeng.umcrash.UMCrash;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CrashApi {

    /* renamed from: a */
    private static CrashApi f117609a = null;

    /* renamed from: c */
    private static boolean f117610c = true;

    /* renamed from: d */
    private static boolean f117611d;

    /* renamed from: b */
    private boolean f117612b;

    /* renamed from: a */
    private static void m124895a() {
        if (C30711b.f117492a) {
            C30703a.m124547b("Has enabled java log!");
            return;
        }
        C30714e.m124881s();
        C30714e.m124872o();
        C30711b.f117492a = true;
    }

    /* renamed from: b */
    private static void m124899b() {
        synchronized (C30711b.f117507e) {
            try {
                if (C30711b.f117509g && C30711b.f117508f) {
                    if (C30711b.f117504b) {
                        C30703a.m124547b("Has enabled native log!");
                        return;
                    }
                    m124901c();
                    C30714e.m124761D();
                    C30711b.f117504b = true;
                    JNIBridge.cmd(6);
                    C30716g.m124976d();
                }
            } finally {
            }
        }
    }

    public static CrashApi createInstanceEx(Context context, String str, boolean z11) {
        return createInstanceEx(context, str, z11, null);
    }

    public int addDumpFile(DumpFileInfo dumpFileInfo) {
        String str;
        dumpFileInfo.getClass();
        String str2 = dumpFileInfo.mCategory;
        if (str2 == null || (str = dumpFileInfo.mFileTobeDump) == null) {
            throw null;
        }
        int i11 = dumpFileInfo.mLogType;
        if ((1048849 & i11) == 0) {
            return 0;
        }
        return C30702a.m124511a(str2, str, dumpFileInfo.mIsEncrypted, dumpFileInfo.mWriteCategory, i11, dumpFileInfo.mDeleteAfterDump);
    }

    public boolean generateCustomLog(CustomLogInfo customLogInfo) {
        String str;
        StringBuilder sb2;
        customLogInfo.getClass();
        if (customLogInfo.mData == null || (str = customLogInfo.mLogType) == null) {
            throw new NullPointerException("mData or mLogType is null!");
        }
        if (str.contains("_") || customLogInfo.mLogType.contains(" ")) {
            throw new IllegalArgumentException("mLogType can not contain char '_' and ' '");
        }
        ArrayList<Integer> arrayList = customLogInfo.mDumpTids;
        if (arrayList == null || arrayList.size() <= 0) {
            sb2 = null;
        } else {
            sb2 = new StringBuilder();
            Iterator<Integer> it = customLogInfo.mDumpTids.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().intValue());
                sb2.append(" ");
            }
        }
        long j11 = customLogInfo.mAddHeader ? 1L : 0L;
        if (customLogInfo.mAddFooter) {
            j11 |= 2;
        }
        if (customLogInfo.mAddLogcat) {
            j11 |= 4;
        }
        if (customLogInfo.mAddThreadsDump) {
            j11 |= 8;
        }
        if (customLogInfo.mAddBuildId) {
            j11 |= 16;
        }
        if (customLogInfo.mUploadNow) {
            j11 |= 32;
        }
        return C30714e.m124812a(customLogInfo.mData, customLogInfo.mLogType, j11, customLogInfo.mDumpFiles, customLogInfo.mCallbacks, customLogInfo.mCachedInfos, sb2 != null ? sb2.toString() : null);
    }

    public int registerInfoCallback(String str, int i11) {
        str.getClass();
        if ((1048849 & i11) == 0) {
            return 0;
        }
        return C30702a.m124510a(str, i11, null, 0L, 0);
    }

    public int updateCustomInfo(CustomInfo customInfo) {
        customInfo.getClass();
        return C30716g.m124972b(customInfo);
    }

    public void updateVersionInfo(VersionInfo versionInfo) {
        versionInfo.getClass();
        C30716g.m124964a(versionInfo);
    }

    /* renamed from: c */
    private static void m124901c() {
        if (C30711b.f117506d) {
            return;
        }
        C30716g.m124973b();
        JNIBridge.cmd(5);
        C30716g.m124974c();
        C30711b.f117506d = true;
    }

    public static synchronized CrashApi createInstance(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient, boolean z11, boolean z12, boolean z13) {
        try {
            if (f117609a == null) {
                f117609a = new CrashApi(context, customInfo, versionInfo, iCrashClient, z11, z12, z13);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f117609a;
    }

    public static CrashApi createInstanceEx(Context context, String str, boolean z11, Bundle bundle) {
        return createInstanceEx(context, str, z11, bundle, null);
    }

    public static CrashApi getInstance() {
        return f117609a;
    }

    public int addCachedInfo(String str, String str2) {
        if (str == null || str2 == null) {
            throw null;
        }
        return C30702a.m124524b(str, str2);
    }

    public boolean addStatInfo(String str, String str2) {
        if (m124898a("addStatInfo")) {
            return false;
        }
        if (C30709g.m124602a(str)) {
            throw null;
        }
        if (str.length() > 24) {
            throw new IllegalArgumentException("key is too long!");
        }
        if (str2 != null && str2.length() > 512) {
            str2 = str2.substring(0, 512);
        }
        return C30710h.m124638a(str, str2);
    }

    public void crashSoLoaded() {
        if (m124898a("crashSoLoaded")) {
            return;
        }
        C30711b.f117508f = true;
        m124899b();
        synchronized (C30711b.f117507e) {
            try {
                if (C30711b.f117510h && C30711b.f117508f && !C30711b.f117505c) {
                    if (!C30711b.f117506d) {
                        m124901c();
                        C30716g.m124976d();
                    }
                    C30714e.m124886x();
                    C30711b.f117505c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C30702a.m124541n();
        C30714e.m124869m();
    }

    public void disableLog(int i11) {
        synchronized (C30711b.f117507e) {
            try {
                C30711b.m124714b(i11);
                if (LogType.isForJava(i11) && C30711b.f117492a) {
                    C30714e.m124882t();
                    C30711b.f117492a = false;
                }
                if (LogType.isForNative(i11)) {
                    if (C30711b.f117504b) {
                        JNIBridge.cmd(9);
                        C30711b.f117504b = false;
                    } else {
                        C30711b.f117509g = false;
                    }
                }
                if (LogType.isForANR(i11)) {
                    C30711b.m124703a(false);
                }
                if (LogType.isForUnexp(i11)) {
                    if (!C30711b.f117505c) {
                        C30711b.f117510h = false;
                    } else if (C30714e.m124888z()) {
                        C30711b.f117505c = false;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean generateTraces(String str, long j11) {
        if (m124898a("generateTraces")) {
            return false;
        }
        if (C30711b.f117506d) {
            return JNIBridge.nativeCmd(12, j11, str, null) == 1;
        }
        C30703a.m124550d("crashsdk", "Crash so is not loaded!");
        return false;
    }

    public String getCrashLogUploadUrl() {
        if (m124898a("getCrashLogUploadUrl")) {
            return null;
        }
        return C30714e.m124864k();
    }

    public int getLastExitType() {
        if (m124898a("getLastExitType")) {
            return 1;
        }
        return C30711b.m124681I();
    }

    public int getLastExitTypeEx() {
        if (m124898a("getLastExitTypeEx")) {
            return 1;
        }
        return C30711b.m124682J();
    }

    public int getUnexpReason() {
        if (m124898a("getUnexpReason")) {
            return 100;
        }
        return C30714e.m124885w();
    }

    public int reportCrashStats(boolean z11) {
        if (m124898a("reportCrashStats")) {
            return 0;
        }
        if (C30716g.m124947P()) {
            C30703a.m124544a("CrashApi::reportCrashStats. currentProcessOnly: " + z11);
        }
        C30714e.m124839d(z11);
        return C30714e.m124843e(z11);
    }

    public int resetCrashStats(boolean z11) {
        if (m124898a("resetCrashStats")) {
            return 0;
        }
        if (C30716g.m124947P()) {
            C30703a.m124544a("CrashApi::resetCrashStats. currentProcessOnly: " + z11);
        }
        return C30714e.m124848f(z11);
    }

    public void setNewInstall() {
        if (m124898a("setNewInstall")) {
            return;
        }
        C30711b.m124741v();
    }

    private CrashApi(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient, boolean z11, boolean z12, boolean z13) {
        this.f117612b = false;
        Context contextM124894a = m124894a(context);
        m124900b(contextM124894a);
        C30711b.f117509g = z12;
        C30711b.f117510h = z13;
        if (C30711b.m124684L()) {
            m124900b(contextM124894a);
            m124896a(contextM124894a, customInfo, versionInfo, iCrashClient);
            if (z11) {
                m124895a();
            }
            if (C30711b.f117509g && C30714e.m124846e("libcrashsdk.so")) {
                C30711b.f117508f = true;
                m124899b();
                return;
            }
            return;
        }
        if (customInfo != null && versionInfo != null) {
            C30716g.m124962a(customInfo);
            try {
                m124896a(contextM124894a, customInfo, versionInfo, iCrashClient);
            } catch (Throwable th2) {
                m124897a(th2);
            }
            if (z11) {
                try {
                    m124895a();
                } catch (Throwable th3) {
                    m124897a(th3);
                }
            }
            try {
                C30711b.m124685M();
                C30710h.m124626a();
                C30706d.m124569a();
                C30709g.m124620j();
            } catch (Throwable th4) {
                C30709g.m124597a(th4);
            }
            try {
                if (!C30711b.m124705a(contextM124894a)) {
                    C30703a.m124550d("crashsdk", "registerLifecycleCallbacks failed!");
                }
            } catch (Throwable th5) {
                C30709g.m124597a(th5);
            }
            try {
                C30702a.m124541n();
                try {
                    C30714e.m124758A();
                } catch (Throwable th6) {
                    C30709g.m124606b(th6);
                }
                C30714e.m124759B();
            } catch (Throwable th7) {
                C30709g.m124597a(th7);
            }
            try {
                if (C30716g.m124991s() && C30711b.m124678F() && !this.f117612b) {
                    C30714e.m124764G();
                    this.f117612b = true;
                    return;
                }
                return;
            } catch (Throwable th8) {
                C30709g.m124606b(th8);
                return;
            }
        }
        C30703a.m124550d("crashsdk", "VersionInfo and CustomInfo can not be null!");
        throw null;
    }

    public static CrashApi createInstanceEx(Context context, String str, boolean z11, Bundle bundle, ICrashClient iCrashClient) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        CrashApi crashApi = f117609a;
        if (crashApi != null) {
            return crashApi;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        f117610c = bundle.getBoolean("useApplicationContext", true);
        Context contextM124894a = m124894a(context);
        m124900b(contextM124894a);
        CustomInfo customInfo = new CustomInfo(str);
        customInfo.mEnableStatReport = false;
        customInfo.mZipLog = true;
        customInfo.mPrintStackInfos = z11;
        bundle.putString("crver", "2.0");
        CustomInfo customInfoM124958a = C30716g.m124958a(customInfo, bundle);
        VersionInfo versionInfoM124959a = C30716g.m124959a(bundle);
        boolean z12 = bundle.getBoolean(UMCrash.KEY_ENABLE_CRASH_JAVA, true);
        boolean z13 = bundle.getBoolean(UMCrash.KEY_ENABLE_CRASH_NATIVE, true);
        boolean z14 = bundle.getBoolean(UMCrash.KEY_ENABLE_CRASH_UNEXP, C30711b.m124678F());
        boolean z15 = bundle.getBoolean(UMCrash.KEY_ENABLE_ANR, true);
        CrashApi crashApiCreateInstance = createInstance(contextM124894a, customInfoM124958a, versionInfoM124959a, iCrashClient, z12, z13, z14);
        crashApiCreateInstance.disableLog(805306368);
        C30711b.m124703a(z15);
        if (z13 || z14) {
            if (C30714e.m124846e("libcrashsdk.so")) {
                crashApiCreateInstance.crashSoLoaded();
            } else {
                C30703a.m124550d("crashsdk", "load libcrashsdk.so failed!");
            }
        }
        int i11 = bundle.getInt("uploadLogDelaySeconds", 15);
        if (i11 >= 0 && C30711b.m124678F()) {
            C30714e.m124819b(i11);
        }
        return crashApiCreateInstance;
    }

    public void addHeaderInfo(String str, String str2) {
        str.getClass();
        C30702a.m124520a(str, str2);
    }

    public int createCachedInfo(String str, int i11, int i12) {
        str.getClass();
        if (i11 > 0) {
            if ((1048849 & i12) == 0) {
                return 0;
            }
            return C30702a.m124509a(str, i11, i12);
        }
        throw new IllegalArgumentException("capacity must > 0!");
    }

    public ParcelFileDescriptor getHostFd() {
        return C30714e.m124762E();
    }

    public ParcelFileDescriptor getIsolatedHostFd() {
        return C30714e.m124762E();
    }

    public Throwable getUncaughtException() {
        return C30714e.m124884v();
    }

    public void onExit() {
        C30711b.m124742w();
    }

    public boolean registerCallback(int i11, ValueCallback<Bundle> valueCallback) {
        valueCallback.getClass();
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 == 4) {
                        return C30713d.m124755b(valueCallback);
                    }
                    throw new IllegalArgumentException("Unknown event type: " + i11);
                }
                return C30713d.m124757d(valueCallback);
            }
            return C30713d.m124756c(valueCallback);
        }
        return C30713d.m124754a(valueCallback);
    }

    public int registerInfoCallback(String str, int i11, Callable<String> callable) {
        if (str == null || callable == null) {
            throw null;
        }
        if ((1048849 & i11) == 0) {
            return 0;
        }
        return C30702a.m124510a(str, i11, callable, 0L, 0);
    }

    public int registerThread(int i11, String str) {
        return C30702a.m124508a(i11, str);
    }

    public void setForeground(boolean z11) {
        C30711b.m124716b(z11);
    }

    public boolean setHostFd(ParcelFileDescriptor parcelFileDescriptor) {
        return C30714e.m124807a(parcelFileDescriptor);
    }

    public boolean setIsolatedHostFd(ParcelFileDescriptor parcelFileDescriptor) {
        return C30714e.m124807a(parcelFileDescriptor);
    }

    public int updateCustomInfo(Bundle bundle) {
        bundle.getClass();
        return updateCustomInfo(C30716g.m124958a((CustomInfo) null, bundle));
    }

    public boolean updateUnexpInfo() {
        if (m124898a("updateUnexpInfo")) {
            return false;
        }
        return C30702a.m124523a(true);
    }

    public void updateVersionInfo(Bundle bundle) {
        bundle.getClass();
        updateVersionInfo(C30716g.m124959a(bundle));
    }

    public void uploadCrashLogs() {
        if (m124898a("uploadCrashLogs")) {
            return;
        }
        C30714e.m124813a(false, true);
    }

    /* renamed from: a */
    private static void m124896a(Context context, CustomInfo customInfo, VersionInfo versionInfo, ICrashClient iCrashClient) {
        C30713d.m124750a(iCrashClient);
        C30716g.m124963a(customInfo, versionInfo);
        if (C30711b.m124684L()) {
            return;
        }
        C30714e.m124874p();
        C30714e.m124795a(context);
        C30714e.m124820b(context);
    }

    public int addDumpFile(String str, String str2, int i11, Bundle bundle) {
        DumpFileInfo dumpFileInfo = new DumpFileInfo(str, str2, i11);
        if (bundle != null) {
            dumpFileInfo.mIsEncrypted = bundle.getBoolean("mIsEncrypted", dumpFileInfo.mIsEncrypted);
            dumpFileInfo.mWriteCategory = bundle.getBoolean("mWriteCategory", dumpFileInfo.mWriteCategory);
            dumpFileInfo.mDeleteAfterDump = bundle.getBoolean("mDeleteAfterDump", dumpFileInfo.mDeleteAfterDump);
        }
        return addDumpFile(dumpFileInfo);
    }

    /* renamed from: a */
    private static Context m124894a(Context context) {
        if (context == null) {
            C30703a.m124550d("crashsdk", "context can not be null!");
            throw null;
        }
        if (!f117610c || (context instanceof Application)) {
            return context;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null && (applicationContext instanceof Application)) {
            return applicationContext;
        }
        C30703a.m124550d("crashsdk", "Can not get Application context from given context!");
        throw new IllegalArgumentException("Can not get Application context from given context!");
    }

    /* renamed from: b */
    private static void m124900b(Context context) {
        try {
            if (f117611d) {
                return;
            }
            C30709g.m124594a(context);
            C30702a.f117386a = context.getPackageName();
            f117611d = true;
        } catch (Throwable th2) {
            m124897a(th2);
        }
    }

    /* renamed from: a */
    private static void m124897a(Throwable th2) {
        new C30714e().m124889a(Thread.currentThread(), th2, true);
    }

    public boolean generateCustomLog(StringBuffer stringBuffer, String str, Bundle bundle) {
        CustomLogInfo customLogInfo = new CustomLogInfo(stringBuffer, str);
        if (bundle != null) {
            customLogInfo.mAddHeader = bundle.getBoolean("mAddHeader", customLogInfo.mAddHeader);
            customLogInfo.mAddFooter = bundle.getBoolean("mAddFooter", customLogInfo.mAddFooter);
            customLogInfo.mAddLogcat = bundle.getBoolean("mAddLogcat", customLogInfo.mAddLogcat);
            customLogInfo.mUploadNow = bundle.getBoolean("mUploadNow", customLogInfo.mUploadNow);
            customLogInfo.mAddThreadsDump = bundle.getBoolean("mAddThreadsDump", customLogInfo.mAddThreadsDump);
            customLogInfo.mAddBuildId = bundle.getBoolean("mAddBuildId", customLogInfo.mAddBuildId);
            customLogInfo.mDumpFiles = bundle.getStringArrayList("mDumpFiles");
            customLogInfo.mCallbacks = bundle.getStringArrayList("mCallbacks");
            customLogInfo.mCachedInfos = bundle.getStringArrayList("mCachedInfos");
            customLogInfo.mDumpTids = bundle.getIntegerArrayList("mDumpTids");
        }
        return generateCustomLog(customLogInfo);
    }

    /* renamed from: a */
    private static boolean m124898a(String str) {
        if (!C30711b.m124684L()) {
            return false;
        }
        C30703a.m124550d("crashsdk", "Can not call '" + str + "' in isolated process!");
        return true;
    }
}
