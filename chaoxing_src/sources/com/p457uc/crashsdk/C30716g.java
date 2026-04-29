package com.p457uc.crashsdk;

import android.os.Build;
import android.os.Bundle;
import com.p457uc.crashsdk.export.CustomInfo;
import com.p457uc.crashsdk.export.VersionInfo;
import com.p457uc.crashsdk.p458a.C30703a;
import com.p457uc.crashsdk.p458a.C30706d;
import com.p457uc.crashsdk.p458a.C30709g;
import com.p457uc.crashsdk.p458a.C30710h;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.lang.reflect.Field;
import java.util.zip.ZipFile;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.uc.crashsdk.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30716g {

    /* renamed from: a */
    public static RuntimeException f117618a = null;

    /* renamed from: b */
    public static RuntimeException f117619b = null;

    /* renamed from: c */
    static final /* synthetic */ boolean f117620c = true;

    /* renamed from: d */
    private static CustomInfo f117621d;

    /* renamed from: e */
    private static VersionInfo f117622e;

    /* renamed from: g */
    private static String f117624g;

    /* renamed from: h */
    private static String f117625h;

    /* renamed from: i */
    private static String f117626i;

    /* renamed from: j */
    private static String f117627j;

    /* renamed from: f */
    private static final Object f117623f = new Object();

    /* renamed from: k */
    private static final Object f117628k = new Object();

    /* renamed from: a */
    public static void m124963a(CustomInfo customInfo, VersionInfo versionInfo) {
        CustomInfo customInfo2 = new CustomInfo(customInfo);
        f117621d = customInfo2;
        m124975c(customInfo2);
        if (!f117621d.mZipLog) {
            f117618a = new RuntimeException("initialize set mZipLog to false, info.mZipLog: " + customInfo.mZipLog);
        }
        if (f117621d.mEncryptLog) {
            f117619b = new RuntimeException("initialize set mEncryptLog to true, info.mEncryptLog: " + customInfo.mEncryptLog);
        }
        f117622e = new VersionInfo(versionInfo);
        if (C30711b.m124684L()) {
            return;
        }
        try {
            m124961a();
        } catch (Throwable th2) {
            C30709g.m124597a(th2);
        }
    }

    /* renamed from: b */
    public static void m124973b() {
        JNIBridge.set(103, C30709g.m124604b());
        JNIBridge.set(104, f117621d.mTagFilesFolderName);
        JNIBridge.set(105, f117621d.mCrashLogsFolderName);
        JNIBridge.set(106, m124957Z());
        JNIBridge.set(107, C30714e.m124858h());
        JNIBridge.set(108, C30711b.m124700a());
        JNIBridge.set(109, m124952U());
        JNIBridge.set(110, m124953V());
        JNIBridge.set(111, m124954W());
        JNIBridge.set(112, "240515102041");
        JNIBridge.set(116, Build.MODEL);
        JNIBridge.set(117, Build.VERSION.RELEASE);
        JNIBridge.set(118, C30714e.m124876q());
        JNIBridge.set(5, f117621d.mCallNativeDefaultHandler);
        JNIBridge.set(6, f117621d.mDumpUserSolibBuildId);
        JNIBridge.set(7, f117621d.mReservedNativeMemoryBytes);
        JNIBridge.set(100, f117621d.mNativeCrashLogFileName);
        JNIBridge.set(101, f117621d.mUnexpCrashLogFileName);
        JNIBridge.set(35, f117621d.mEnableMemoryGroup);
        JNIBridge.set(36, f117621d.mEnableLibcMallocDetail);
        JNIBridge.set(131, f117621d.mLibcMallocDetailConfig);
        JNIBridge.set(102, f117621d.mAppId);
        JNIBridge.set(38, f117621d.mCrashRateUploadUrl);
        JNIBridge.set(39, f117621d.mCrashSDKAuthUrl);
    }

    /* renamed from: c */
    private static void m124975c(CustomInfo customInfo) {
        if (customInfo.mZippedLogExtension == null) {
            customInfo.mZippedLogExtension = "";
        }
        if (customInfo.mZippedLogExtension.equals(".tmp")) {
            throw new IllegalArgumentException("mZippedLogExtension can not be '.tmp'!");
        }
        if (customInfo.mOmitJavaCrash) {
            customInfo.mCallJavaDefaultHandler = false;
        }
        if (customInfo.mOmitNativeCrash) {
            customInfo.mCallNativeDefaultHandler = false;
        }
        long jM124817b = C30714e.m124817b();
        if (jM124817b >= 1) {
            customInfo.mMaxBuiltinLogFilesCount = 200;
            customInfo.mMaxCustomLogFilesCount = 100;
            customInfo.mMaxUploadBytesPerDay = 268435456L;
            customInfo.mMaxUploadBuiltinLogCountPerDay = 2000;
            customInfo.mMaxUploadCustomLogCountPerDay = 2000;
            customInfo.mMaxCustomLogCountPerTypePerDay = 100;
            customInfo.mMaxAnrLogCountPerProcess = 100;
            customInfo.mAnrTraceStrategy = 2;
            if (jM124817b >= 2) {
                customInfo.mSyncUploadSetupCrashLogs = true;
                customInfo.mSyncUploadLogs = true;
                if (jM124817b >= 3) {
                    customInfo.mBackupLogs = true;
                    customInfo.mPrintStackInfos = true;
                    customInfo.mDebug = true;
                }
            }
        }
    }

    /* renamed from: A */
    public static String m124932A() {
        return f117621d.mCrashRateUploadUrl;
    }

    /* renamed from: B */
    public static int m124933B() {
        return f117621d.mLogMaxBytesLimit;
    }

    /* renamed from: C */
    public static int m124934C() {
        return f117621d.mLogMaxUploadBytesLimit;
    }

    /* renamed from: D */
    public static long m124935D() {
        return f117621d.mMaxUploadBytesPerDay;
    }

    /* renamed from: E */
    public static int m124936E() {
        return f117621d.mMaxUploadBuiltinLogCountPerDay;
    }

    /* renamed from: F */
    public static int m124937F() {
        return f117621d.mMaxUploadCustomLogCountPerDay;
    }

    /* renamed from: G */
    public static int m124938G() {
        return f117621d.mMaxCustomLogCountPerTypePerDay;
    }

    /* renamed from: H */
    public static int m124939H() {
        return f117621d.mInfoUpdateInterval;
    }

    /* renamed from: I */
    public static int m124940I() {
        return f117621d.mInfoSaveFrequency;
    }

    /* renamed from: J */
    public static int m124941J() {
        return f117621d.mReservedJavaFileHandleCount;
    }

    /* renamed from: K */
    public static int m124942K() {
        return f117621d.mFdDumpMinLimit;
    }

    /* renamed from: L */
    public static int m124943L() {
        return f117621d.mThreadsDumpMinLimit;
    }

    /* renamed from: M */
    public static boolean m124944M() {
        return f117621d.mAutoDetectLifeCycle;
    }

    /* renamed from: N */
    public static boolean m124945N() {
        return f117621d.mMonitorBattery;
    }

    /* renamed from: O */
    public static int m124946O() {
        return f117621d.mAnrTraceStrategy;
    }

    /* renamed from: P */
    public static boolean m124947P() {
        CustomInfo customInfo = f117621d;
        return customInfo == null || customInfo.mDebug;
    }

    /* renamed from: Q */
    public static boolean m124948Q() {
        CustomInfo customInfo = f117621d;
        return customInfo == null || customInfo.mPrintStackInfos;
    }

    /* renamed from: R */
    public static boolean m124949R() {
        return f117621d.mEnableStatReport;
    }

    /* renamed from: S */
    public static boolean m124950S() {
        return f117621d.mIsInternational;
    }

    /* renamed from: T */
    public static boolean m124951T() {
        return f117621d.mAddPvForNewDay;
    }

    /* renamed from: U */
    public static String m124952U() {
        return C30709g.m124602a(f117622e.mVersion) ? C30702a.m124512a() : m124960a(f117622e.mVersion);
    }

    /* renamed from: V */
    public static String m124953V() {
        return C30709g.m124602a(f117622e.mSubVersion) ? "release" : f117622e.mSubVersion;
    }

    /* renamed from: W */
    public static String m124954W() {
        return C30709g.m124602a(f117622e.mBuildId) ? m124970ae() : m124960a(f117622e.mBuildId);
    }

    /* renamed from: X */
    public static String m124955X() {
        if (f117625h == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C30709g.m124604b());
            char c11 = File.separatorChar;
            sb2.append(c11);
            sb2.append(f117621d.mTagFilesFolderName);
            sb2.append(c11);
            f117625h = sb2.toString();
        }
        return f117625h;
    }

    /* renamed from: Y */
    public static String m124956Y() {
        if (f117626i == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C30709g.m124604b());
            char c11 = File.separatorChar;
            sb2.append(c11);
            sb2.append(f117621d.mCrashLogsFolderName);
            sb2.append(c11);
            f117626i = sb2.toString();
        }
        return f117626i;
    }

    /* renamed from: Z */
    public static String m124957Z() {
        if (f117627j == null) {
            if (C30709g.m124602a(f117621d.mLogsBackupPathName)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(C30709g.m124604b());
                char c11 = File.separatorChar;
                sb2.append(c11);
                sb2.append("msdb");
                sb2.append(c11);
                f117627j = sb2.toString() + c11 + f117621d.mCrashLogsFolderName + c11;
            } else {
                String strTrim = f117621d.mLogsBackupPathName.trim();
                String str = File.separator;
                if (!strTrim.endsWith(str)) {
                    strTrim = strTrim + str;
                }
                f117627j = strTrim;
            }
        }
        return f117627j;
    }

    /* renamed from: aa */
    public static boolean m124966aa() {
        return f117621d.mEnableCrpStat;
    }

    /* renamed from: ab */
    public static boolean m124967ab() {
        return f117621d.mEnableStatToWPKDirect;
    }

    /* renamed from: ac */
    public static String m124968ac() {
        return f117621d.mUserId;
    }

    /* renamed from: ad */
    public static String m124969ad() {
        return f117621d.mChannel;
    }

    /* renamed from: ae */
    private static String m124970ae() {
        ZipFile zipFile;
        Throwable th2;
        String str = f117624g;
        if (str != null) {
            return str;
        }
        try {
            zipFile = new ZipFile(C30709g.m124609c());
            try {
                f117624g = Long.toHexString(zipFile.getEntry("classes.dex").getCrc());
                C30703a.m124545a("crashsdk", "version unique build id: " + f117624g);
            } catch (Throwable th3) {
                th2 = th3;
                try {
                    f117624g = "";
                    C30709g.m124597a(th2);
                    if (zipFile != null) {
                        zipFile.close();
                    }
                    return f117624g;
                } catch (Throwable th4) {
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (Throwable unused) {
                        }
                    }
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            zipFile = null;
            th2 = th5;
        }
        try {
            zipFile.close();
        } catch (Throwable unused2) {
        }
        return f117624g;
    }

    /* renamed from: af */
    private static void m124971af() {
        if (C30711b.f117506d) {
            JNIBridge.nativeSet(24, 1L, C30702a.f117387b, null);
        }
    }

    /* renamed from: d */
    public static void m124976d() {
        JNIBridge.set(23, f117621d.mIsInternational);
        if (C30711b.m124680H()) {
            JNIBridge.set(34, true);
        }
        if (C30714e.m124861i()) {
            JNIBridge.set(1, true);
        }
        JNIBridge.set(10, f117621d.mFdDumpMinLimit);
        JNIBridge.nativeCmd(3, f117621d.mReservedNativeFileHandleCount, null, null);
        JNIBridge.nativeSetForeground(C30711b.m124674B());
        JNIBridge.set(2, C30711b.m124678F());
        C30702a.m124532e();
        C30702a.m124534g();
        C30702a.m124536i();
        C30702a.m124538k();
        JNIBridge.set(113, C30702a.f117386a);
        JNIBridge.cmd(1);
        JNIBridge.set(22, f117621d.mThreadsDumpMinLimit);
        JNIBridge.set(122, C30702a.m124512a());
        JNIBridge.set(33, C30702a.m124529c());
        m124971af();
        C30711b.m124683K();
        C30711b.m124676D();
        C30709g.m124621k();
    }

    /* renamed from: e */
    public static String m124977e() {
        return f117621d.mAppId;
    }

    /* renamed from: f */
    public static boolean m124978f() {
        if (C30709g.m124607b(f117621d.mJavaCrashLogFileName) || C30709g.m124607b(f117621d.mNativeCrashLogFileName)) {
            return true;
        }
        return C30709g.m124607b(f117621d.mUnexpCrashLogFileName);
    }

    /* renamed from: g */
    public static String m124979g() {
        return f117621d.mJavaCrashLogFileName;
    }

    /* renamed from: h */
    public static int m124980h() {
        return f117621d.mCrashRestartInterval;
    }

    /* renamed from: i */
    public static boolean m124981i() {
        return f117621d.mCallJavaDefaultHandler;
    }

    /* renamed from: j */
    public static boolean m124982j() {
        return f117621d.mEnableKillProcessAfterCrash;
    }

    /* renamed from: k */
    public static boolean m124983k() {
        return f117621d.mDumpHprofDataForJavaOOM;
    }

    /* renamed from: l */
    public static boolean m124984l() {
        return f117621d.mRenameFileToDefaultName;
    }

    /* renamed from: m */
    public static int m124985m() {
        return f117621d.mMaxBuiltinLogFilesCount;
    }

    /* renamed from: n */
    public static int m124986n() {
        return f117621d.mMaxCustomLogFilesCount;
    }

    /* renamed from: o */
    public static int m124987o() {
        return f117621d.mMaxJavaLogcatLineCount;
    }

    /* renamed from: p */
    public static int m124988p() {
        return f117621d.mUnexpDelayMillSeconds;
    }

    /* renamed from: q */
    public static int m124989q() {
        return f117621d.mUnexpSubTypes;
    }

    /* renamed from: r */
    public static boolean m124990r() {
        return f117621d.mBackupLogs;
    }

    /* renamed from: s */
    public static boolean m124991s() {
        return f117621d.mSyncUploadSetupCrashLogs;
    }

    /* renamed from: t */
    public static boolean m124992t() {
        return f117621d.mSyncUploadLogs;
    }

    /* renamed from: u */
    public static boolean m124993u() {
        return f117621d.mOmitJavaCrash;
    }

    /* renamed from: v */
    public static boolean m124994v() {
        return f117621d.mAutoDeleteOldVersionStats;
    }

    /* renamed from: w */
    public static boolean m124995w() {
        return f117621d.mZipLog;
    }

    /* renamed from: x */
    public static String m124996x() {
        return f117621d.mZippedLogExtension;
    }

    /* renamed from: y */
    public static boolean m124997y() {
        return f117621d.mEncryptLog;
    }

    /* renamed from: z */
    public static String m124998z() {
        return f117621d.mCrashLogUploadUrl;
    }

    /* renamed from: a */
    public static void m124962a(CustomInfo customInfo) {
        boolean z11 = f117620c;
        if (!z11 && customInfo.mTagFilesFolderName == null) {
            throw new AssertionError();
        }
        if (!z11 && customInfo.mCrashLogsFolderName == null) {
            throw new AssertionError();
        }
        if (customInfo.mTagFilesFolderName.equals(customInfo.mCrashLogsFolderName)) {
            throw new IllegalArgumentException("mTagFilesFolderName and mCrashLogsFolderName can not be set to the same!");
        }
    }

    /* renamed from: a */
    public static void m124964a(VersionInfo versionInfo) {
        synchronized (f117623f) {
            try {
                f117622e = new VersionInfo(versionInfo);
                C30714e.m124831c();
                if (C30711b.f117506d) {
                    JNIBridge.set(109, m124952U());
                    JNIBridge.set(110, m124953V());
                    JNIBridge.set(111, m124954W());
                    JNIBridge.set(112, "240515102041");
                    JNIBridge.cmd(2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static void m124961a() {
        C30711b.m124744y();
        C30711b.m124743x();
        if (f117621d.mBackupLogs) {
            File file = new File(m124957Z());
            if (file.exists()) {
                return;
            }
            file.mkdirs();
        }
    }

    /* renamed from: c */
    public static void m124974c() {
        JNIBridge.set(11, m124948Q());
        JNIBridge.set(12, f117621d.mBackupLogs);
        JNIBridge.set(13, f117621d.mCrashRestartInterval);
        JNIBridge.set(14, f117621d.mMaxBuiltinLogFilesCount);
        JNIBridge.set(15, f117621d.mMaxNativeLogcatLineCount);
        JNIBridge.set(16, f117621d.mMaxUnexpLogcatLineCount);
        JNIBridge.set(31, f117621d.mMaxAnrLogcatLineCount);
        JNIBridge.set(18, m124947P());
        JNIBridge.set(20, Build.VERSION.SDK_INT);
        JNIBridge.set(21, f117621d.mOmitNativeCrash);
        JNIBridge.set(32, f117621d.mMaxAnrLogCountPerProcess);
        JNIBridge.set(8, f117621d.mDisableSignals);
        JNIBridge.set(9, f117621d.mDisableBackgroundSignals);
        CustomInfo customInfo = f117621d;
        JNIBridge.nativeSet(3, customInfo.mZipLog ? 1L : 0L, customInfo.mZippedLogExtension, null);
        JNIBridge.set(4, f117621d.mLogMaxBytesLimit);
        JNIBridge.set(119, Build.FINGERPRINT);
    }

    /* renamed from: a */
    private static String m124960a(String str) {
        return (str == null || !str.contains("_")) ? str : str.replaceAll("_", Constants.ACCEPT_TIME_SEPARATOR_SERVER);
    }

    /* renamed from: b */
    public static int m124972b(CustomInfo customInfo) {
        int i11;
        int i12;
        boolean z11;
        boolean z12;
        synchronized (f117628k) {
            i11 = 0;
            if (customInfo != null) {
                try {
                    m124975c(customInfo);
                    if (f117621d == null) {
                        f117621d = new CustomInfo();
                    }
                    CustomInfo customInfo2 = f117621d;
                    boolean z13 = true;
                    if (m124965a(customInfo.mAppId, customInfo2.mAppId)) {
                        i12 = 0;
                        z11 = false;
                    } else {
                        String str = customInfo.mAppId;
                        customInfo2.mAppId = str;
                        if (C30711b.f117506d) {
                            JNIBridge.set(102, str);
                        }
                        i12 = 1;
                        z11 = true;
                    }
                    if (!m124965a(customInfo.mJavaCrashLogFileName, customInfo2.mJavaCrashLogFileName)) {
                        customInfo2.mJavaCrashLogFileName = customInfo.mJavaCrashLogFileName;
                        i12++;
                    }
                    if (!m124965a(customInfo.mNativeCrashLogFileName, customInfo2.mNativeCrashLogFileName)) {
                        String str2 = customInfo.mNativeCrashLogFileName;
                        customInfo2.mNativeCrashLogFileName = str2;
                        if (C30711b.f117506d) {
                            JNIBridge.set(100, str2);
                        }
                        i12++;
                        z11 = true;
                    }
                    if (!m124965a(customInfo.mUnexpCrashLogFileName, customInfo2.mUnexpCrashLogFileName)) {
                        String str3 = customInfo.mUnexpCrashLogFileName;
                        customInfo2.mUnexpCrashLogFileName = str3;
                        if (C30711b.f117506d) {
                            JNIBridge.set(101, str3);
                        }
                        i12++;
                        z11 = true;
                    }
                    if (z11) {
                        C30714e.m124831c();
                        if (C30711b.f117506d) {
                            JNIBridge.cmd(2);
                        }
                    }
                    boolean z14 = customInfo2.mPrintStackInfos;
                    boolean z15 = customInfo.mPrintStackInfos;
                    if (z14 != z15) {
                        customInfo2.mPrintStackInfos = z15;
                        if (C30711b.f117506d) {
                            JNIBridge.set(11, z15);
                        }
                        i12++;
                    }
                    boolean z16 = customInfo2.mDebug;
                    boolean z17 = customInfo.mDebug;
                    if (z16 != z17) {
                        customInfo2.mDebug = z17;
                        if (C30711b.f117506d) {
                            JNIBridge.set(18, z17);
                        }
                        i12++;
                    }
                    boolean z18 = customInfo2.mBackupLogs;
                    boolean z19 = customInfo.mBackupLogs;
                    if (z18 != z19) {
                        customInfo2.mBackupLogs = z19;
                        if (C30711b.f117506d) {
                            JNIBridge.set(12, z19);
                        }
                        i12++;
                    }
                    boolean z21 = customInfo2.mOmitNativeCrash;
                    boolean z22 = customInfo.mOmitNativeCrash;
                    if (z21 != z22) {
                        customInfo2.mOmitNativeCrash = z22;
                        if (C30711b.f117506d) {
                            JNIBridge.set(21, z22);
                        }
                        i12++;
                    }
                    int i13 = customInfo2.mCrashRestartInterval;
                    int i14 = customInfo.mCrashRestartInterval;
                    if (i13 != i14) {
                        customInfo2.mCrashRestartInterval = i14;
                        if (C30711b.f117506d) {
                            JNIBridge.set(13, i14);
                        }
                        if (customInfo2.mCrashRestartInterval >= 0) {
                            C30711b.m124685M();
                        }
                        i12++;
                    }
                    int i15 = customInfo2.mMaxBuiltinLogFilesCount;
                    int i16 = customInfo.mMaxBuiltinLogFilesCount;
                    if (i15 != i16) {
                        customInfo2.mMaxBuiltinLogFilesCount = i16;
                        if (C30711b.f117506d) {
                            JNIBridge.set(14, i16);
                        }
                        i12++;
                    }
                    int i17 = customInfo2.mMaxNativeLogcatLineCount;
                    int i18 = customInfo.mMaxNativeLogcatLineCount;
                    if (i17 != i18) {
                        customInfo2.mMaxNativeLogcatLineCount = i18;
                        if (C30711b.f117506d) {
                            JNIBridge.set(15, i18);
                        }
                        i12++;
                    }
                    int i19 = customInfo2.mMaxJavaLogcatLineCount;
                    int i21 = customInfo.mMaxJavaLogcatLineCount;
                    if (i19 != i21) {
                        customInfo2.mMaxJavaLogcatLineCount = i21;
                        i12++;
                    }
                    int i22 = customInfo2.mMaxUnexpLogcatLineCount;
                    int i23 = customInfo.mMaxUnexpLogcatLineCount;
                    if (i22 != i23) {
                        customInfo2.mMaxUnexpLogcatLineCount = i23;
                        if (C30711b.f117506d) {
                            JNIBridge.set(16, i23);
                        }
                        i12++;
                    }
                    int i24 = customInfo2.mMaxAnrLogcatLineCount;
                    int i25 = customInfo.mMaxAnrLogcatLineCount;
                    if (i24 != i25) {
                        customInfo2.mMaxAnrLogcatLineCount = i25;
                        if (C30711b.f117506d) {
                            JNIBridge.set(31, i25);
                        }
                        i12++;
                    }
                    boolean z23 = customInfo2.mZipLog;
                    boolean z24 = customInfo.mZipLog;
                    if (z23 != z24) {
                        customInfo2.mZipLog = z24;
                        if (!z24) {
                            C30703a.m124550d("DEBUG", "updateCustomInfoImpl set mZipLog to false");
                            f117618a = new RuntimeException("updateCustomInfoImpl set mZipLog to false");
                        }
                        i12++;
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (m124965a(customInfo.mZippedLogExtension, customInfo2.mZippedLogExtension)) {
                        z13 = z12;
                    } else {
                        customInfo2.mZippedLogExtension = customInfo.mZippedLogExtension;
                        i12++;
                    }
                    if (z13 && C30711b.f117506d) {
                        JNIBridge.nativeSet(3, customInfo2.mZipLog ? 1L : 0L, customInfo2.mZippedLogExtension, null);
                    }
                    int i26 = customInfo2.mLogMaxBytesLimit;
                    int i27 = customInfo.mLogMaxBytesLimit;
                    if (i26 != i27) {
                        customInfo2.mLogMaxBytesLimit = i27;
                        if (C30711b.f117506d) {
                            JNIBridge.set(4, i27);
                        }
                        i12++;
                    }
                    boolean z25 = customInfo2.mEncryptLog;
                    boolean z26 = customInfo.mEncryptLog;
                    if (z25 != z26) {
                        customInfo2.mEncryptLog = z26;
                        if (z26) {
                            C30703a.m124550d("DEBUG", "updateCustomInfoImpl set mEncryptLog to true");
                            f117619b = new RuntimeException("updateCustomInfoImpl set mEncryptLog to true");
                        }
                        i12++;
                    }
                    boolean z27 = customInfo2.mSyncUploadSetupCrashLogs;
                    boolean z28 = customInfo.mSyncUploadSetupCrashLogs;
                    if (z27 != z28) {
                        customInfo2.mSyncUploadSetupCrashLogs = z28;
                        i12++;
                    }
                    boolean z29 = customInfo2.mSyncUploadLogs;
                    boolean z31 = customInfo.mSyncUploadLogs;
                    if (z29 != z31) {
                        customInfo2.mSyncUploadLogs = z31;
                        i12++;
                    }
                    int i28 = customInfo2.mMaxCustomLogFilesCount;
                    int i29 = customInfo.mMaxCustomLogFilesCount;
                    if (i28 != i29) {
                        customInfo2.mMaxCustomLogFilesCount = i29;
                        i12++;
                    }
                    boolean z32 = customInfo2.mOmitJavaCrash;
                    boolean z33 = customInfo.mOmitJavaCrash;
                    if (z32 != z33) {
                        customInfo2.mOmitJavaCrash = z33;
                        i12++;
                    }
                    int i31 = customInfo2.mLogMaxUploadBytesLimit;
                    int i32 = customInfo.mLogMaxUploadBytesLimit;
                    if (i31 != i32) {
                        customInfo2.mLogMaxUploadBytesLimit = i32;
                        i12++;
                    }
                    long j11 = customInfo2.mMaxUploadBytesPerDay;
                    long j12 = customInfo.mMaxUploadBytesPerDay;
                    if (j11 != j12) {
                        customInfo2.mMaxUploadBytesPerDay = j12;
                        i12++;
                    }
                    int i33 = customInfo2.mMaxUploadBuiltinLogCountPerDay;
                    int i34 = customInfo.mMaxUploadBuiltinLogCountPerDay;
                    if (i33 != i34) {
                        customInfo2.mMaxUploadBuiltinLogCountPerDay = i34;
                        i12++;
                    }
                    int i35 = customInfo2.mMaxUploadCustomLogCountPerDay;
                    int i36 = customInfo.mMaxUploadCustomLogCountPerDay;
                    if (i35 != i36) {
                        customInfo2.mMaxUploadCustomLogCountPerDay = i36;
                        i12++;
                    }
                    int i37 = customInfo2.mMaxCustomLogCountPerTypePerDay;
                    int i38 = customInfo.mMaxCustomLogCountPerTypePerDay;
                    if (i37 != i38) {
                        customInfo2.mMaxCustomLogCountPerTypePerDay = i38;
                        i12++;
                    }
                    int i39 = customInfo2.mMaxAnrLogCountPerProcess;
                    int i41 = customInfo.mMaxAnrLogCountPerProcess;
                    if (i39 != i41) {
                        customInfo2.mMaxAnrLogCountPerProcess = i41;
                        if (C30711b.f117506d) {
                            JNIBridge.set(32, f117621d.mMaxAnrLogCountPerProcess);
                        }
                        i12++;
                    }
                    boolean z34 = customInfo2.mCallJavaDefaultHandler;
                    boolean z35 = customInfo.mCallJavaDefaultHandler;
                    if (z34 != z35) {
                        customInfo2.mCallJavaDefaultHandler = z35;
                        i12++;
                    }
                    boolean z36 = customInfo2.mEnableKillProcessAfterCrash;
                    boolean z37 = customInfo.mEnableKillProcessAfterCrash;
                    if (z36 != z37) {
                        customInfo2.mEnableKillProcessAfterCrash = z37;
                        i12++;
                    }
                    boolean z38 = customInfo2.mCallNativeDefaultHandler;
                    boolean z39 = customInfo.mCallNativeDefaultHandler;
                    if (z38 != z39) {
                        customInfo2.mCallNativeDefaultHandler = z39;
                        i12++;
                        if (C30711b.f117506d) {
                            JNIBridge.set(5, f117621d.mCallNativeDefaultHandler);
                        }
                    }
                    boolean z41 = customInfo2.mDumpUserSolibBuildId;
                    boolean z42 = customInfo.mDumpUserSolibBuildId;
                    if (z41 != z42) {
                        customInfo2.mDumpUserSolibBuildId = z42;
                        i12++;
                        if (C30711b.f117506d) {
                            JNIBridge.set(6, f117621d.mDumpUserSolibBuildId);
                        }
                    }
                    boolean z43 = customInfo2.mDumpHprofDataForJavaOOM;
                    boolean z44 = customInfo.mDumpHprofDataForJavaOOM;
                    if (z43 != z44) {
                        customInfo2.mDumpHprofDataForJavaOOM = z44;
                        i12++;
                    }
                    boolean z45 = customInfo2.mRenameFileToDefaultName;
                    boolean z46 = customInfo.mRenameFileToDefaultName;
                    if (z45 != z46) {
                        customInfo2.mRenameFileToDefaultName = z46;
                        i12++;
                    }
                    boolean z47 = customInfo2.mAutoDeleteOldVersionStats;
                    boolean z48 = customInfo.mAutoDeleteOldVersionStats;
                    if (z47 != z48) {
                        customInfo2.mAutoDeleteOldVersionStats = z48;
                        i12++;
                    }
                    int i42 = customInfo2.mFdDumpMinLimit;
                    int i43 = customInfo.mFdDumpMinLimit;
                    if (i42 != i43) {
                        customInfo2.mFdDumpMinLimit = i43;
                        if (C30711b.f117506d) {
                            JNIBridge.set(10, i43);
                        }
                        i12++;
                    }
                    int i44 = customInfo2.mThreadsDumpMinLimit;
                    int i45 = customInfo.mThreadsDumpMinLimit;
                    if (i44 != i45) {
                        customInfo2.mThreadsDumpMinLimit = i45;
                        if (C30711b.f117506d) {
                            JNIBridge.set(22, i45);
                        }
                        i12++;
                    }
                    int i46 = customInfo2.mInfoUpdateInterval;
                    int i47 = customInfo.mInfoUpdateInterval;
                    if (i46 != i47) {
                        if (i46 <= 0 && i47 > 0) {
                            C30702a.m124523a(false);
                        }
                        customInfo2.mInfoUpdateInterval = customInfo.mInfoUpdateInterval;
                        i12++;
                    }
                    int i48 = customInfo2.mInfoSaveFrequency;
                    int i49 = customInfo.mInfoSaveFrequency;
                    if (i48 != i49) {
                        customInfo2.mInfoSaveFrequency = i49;
                        i12++;
                    }
                    long j13 = customInfo2.mDisableBackgroundSignals;
                    long j14 = customInfo.mDisableBackgroundSignals;
                    if (j13 != j14) {
                        customInfo2.mDisableBackgroundSignals = j14;
                        if (C30711b.f117506d) {
                            JNIBridge.set(9, j14);
                        }
                        i12++;
                    }
                    boolean z49 = customInfo2.mEnableStatReport;
                    boolean z51 = customInfo.mEnableStatReport;
                    if (z49 != z51) {
                        customInfo2.mEnableStatReport = z51;
                        if (z51) {
                            C30714e.m124759B();
                        }
                        i12++;
                    }
                    boolean z52 = customInfo2.mEnableCrpStat;
                    boolean z53 = customInfo.mEnableCrpStat;
                    if (z52 != z53) {
                        customInfo2.mEnableCrpStat = z53;
                        i12++;
                    }
                    boolean z54 = customInfo2.mEnableStatToWPKDirect;
                    boolean z55 = customInfo.mEnableStatToWPKDirect;
                    if (z54 != z55) {
                        customInfo2.mEnableStatToWPKDirect = z55;
                        i12++;
                    }
                    boolean z56 = customInfo2.mIsInternational;
                    boolean z57 = customInfo.mIsInternational;
                    if (z56 != z57) {
                        customInfo2.mIsInternational = z57;
                        if (C30711b.f117506d) {
                            JNIBridge.set(23, z57);
                        }
                        C30714e.m124867l();
                        C30706d.m124573c();
                        C30710h.m124660k();
                        i12++;
                    }
                    boolean z58 = customInfo2.mAutoDetectLifeCycle;
                    boolean z59 = customInfo.mAutoDetectLifeCycle;
                    if (z58 != z59) {
                        customInfo2.mAutoDetectLifeCycle = z59;
                        if (z59) {
                            C30711b.m124675C();
                        }
                        i12++;
                    }
                    boolean z61 = customInfo2.mMonitorBattery;
                    boolean z62 = customInfo.mMonitorBattery;
                    if (z61 != z62) {
                        customInfo2.mMonitorBattery = z62;
                        C30714e.m124834c(C30711b.m124674B());
                        i12++;
                    }
                    int i51 = customInfo2.mUnexpSubTypes;
                    int i52 = customInfo.mUnexpSubTypes;
                    if (i51 != i52) {
                        customInfo2.mUnexpSubTypes = i52;
                        i12++;
                    }
                    boolean z63 = customInfo2.mEnableMemoryGroup;
                    boolean z64 = customInfo.mEnableMemoryGroup;
                    if (z63 != z64) {
                        customInfo2.mEnableMemoryGroup = z64;
                        if (C30711b.f117506d) {
                            JNIBridge.set(35, z64);
                        }
                        i12++;
                    }
                    boolean z65 = customInfo2.mEnableLibcMallocDetail;
                    boolean z66 = customInfo.mEnableLibcMallocDetail;
                    if (z65 != z66) {
                        customInfo2.mEnableLibcMallocDetail = z66;
                        if (C30711b.f117506d) {
                            JNIBridge.set(36, z66);
                        }
                        i12++;
                    }
                    String str4 = customInfo2.mLibcMallocDetailConfig;
                    String str5 = customInfo.mLibcMallocDetailConfig;
                    if (str4 != str5) {
                        customInfo2.mLibcMallocDetailConfig = str5;
                        if (C30711b.f117506d) {
                            JNIBridge.set(131, str5);
                        }
                        i12++;
                    }
                    if (!m124965a(customInfo.mUserId, customInfo2.mUserId)) {
                        customInfo2.mUserId = customInfo.mUserId;
                        i12++;
                    }
                    if (!m124965a(customInfo.mChannel, customInfo2.mChannel)) {
                        customInfo2.mChannel = customInfo.mChannel;
                        i12++;
                    }
                    if (!m124965a(customInfo2.mCrashLogUploadUrl, customInfo.mCrashLogUploadUrl)) {
                        customInfo2.mCrashLogUploadUrl = customInfo.mCrashLogUploadUrl;
                        i12++;
                    }
                    if (!m124965a(customInfo2.mCrashRateUploadUrl, customInfo.mCrashRateUploadUrl)) {
                        String str6 = customInfo.mCrashRateUploadUrl;
                        customInfo2.mCrashRateUploadUrl = str6;
                        i12++;
                        if (C30711b.f117506d) {
                            JNIBridge.set(38, str6);
                        }
                    }
                    if (!m124965a(customInfo2.mCrashSDKAuthUrl, customInfo.mCrashSDKAuthUrl)) {
                        String str7 = customInfo.mCrashSDKAuthUrl;
                        customInfo2.mCrashSDKAuthUrl = str7;
                        i12++;
                        if (C30711b.f117506d) {
                            JNIBridge.set(39, str7);
                        }
                    }
                    i11 = i12;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return i11;
    }

    /* renamed from: a */
    public static CustomInfo m124958a(CustomInfo customInfo, Bundle bundle) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        if (customInfo == null) {
            CustomInfo customInfo2 = f117621d;
            if (customInfo2 == null) {
                customInfo = new CustomInfo();
            } else {
                customInfo = new CustomInfo(customInfo2);
            }
        }
        Field[] fields = customInfo.getClass().getFields();
        for (String str : bundle.keySet()) {
            for (Field field : fields) {
                if (field.getName().equals(str)) {
                    Object obj = bundle.get(str);
                    try {
                        field.set(customInfo, obj);
                    } catch (Exception e11) {
                        C30709g.m124597a(e11);
                        StringBuilder sb2 = new StringBuilder("Field ");
                        sb2.append(str);
                        sb2.append(" must be a ");
                        sb2.append(field.getType().getName());
                        sb2.append(", but give a ");
                        sb2.append(obj != null ? obj.getClass().getName() : "(null)");
                        throw new IllegalArgumentException(sb2.toString());
                    }
                }
            }
        }
        return customInfo;
    }

    /* renamed from: a */
    public static VersionInfo m124959a(Bundle bundle) {
        VersionInfo versionInfo;
        VersionInfo versionInfo2 = f117622e;
        if (versionInfo2 == null) {
            versionInfo = new VersionInfo();
        } else {
            versionInfo = new VersionInfo(versionInfo2);
        }
        String string = bundle.getString("mVersion");
        if (!C30709g.m124602a(string)) {
            versionInfo.mVersion = string;
        }
        String string2 = bundle.getString("mSubVersion");
        if (!C30709g.m124602a(string2)) {
            versionInfo.mSubVersion = string2;
        }
        String string3 = bundle.getString("mBuildId");
        if (!C30709g.m124602a(string3)) {
            versionInfo.mBuildId = string3;
        }
        String string4 = bundle.getString("crver");
        if (!C30709g.m124602a(string4)) {
            C30702a.f117387b = string4;
            m124971af();
        }
        return versionInfo;
    }

    /* renamed from: a */
    private static boolean m124965a(String str, String str2) {
        if (str == str2) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }
}
