package com.p457uc.crashsdk;

import android.os.Looper;
import android.os.Process;
import com.p457uc.crashsdk.p458a.C30703a;
import com.p457uc.crashsdk.p458a.C30708f;
import com.p457uc.crashsdk.p458a.C30709g;
import com.p457uc.crashsdk.p458a.RunnableC30707e;
import java.io.File;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class JNIBridge {
    public static long cmd(int i11) {
        return nativeCmd(i11, 0L, null, null);
    }

    private static boolean generateCustomLog(String str, String str2, long j11, String str3, String str4, String str5, String str6) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        return C30714e.m124812a(stringBuffer, str2, j11, C30702a.m124530c(str3), C30702a.m124530c(str4), C30702a.m124530c(str5), str6);
    }

    public static native boolean nativeAddCachedInfo(String str, String str2);

    public static native int nativeAddCallbackInfo(String str, int i11, long j11, int i12);

    public static native int nativeAddDumpFile(String str, String str2, boolean z11, boolean z12, int i11, boolean z13);

    public static native void nativeAddHeaderInfo(String str, String str2);

    public static native boolean nativeChangeState(String str, String str2, boolean z11);

    public static native void nativeClientCloseConnection(long j11);

    public static native long nativeClientCreateConnection(String str, String str2, String str3, int i11);

    public static native int nativeClientWriteData(long j11, String str);

    public static native void nativeCloseFile(int i11);

    public static native long nativeCmd(int i11, long j11, String str, Object[] objArr);

    public static native void nativeCrash(int i11, int i12);

    public static native int nativeCreateCachedInfo(String str, int i11, int i12);

    public static native String nativeDumpThreads(String str, long j11);

    public static native int nativeGenerateUnexpLog(long j11, int i11);

    public static native String nativeGet(int i11, long j11, String str);

    public static native String nativeGetCallbackInfo(String str, long j11, int i11, boolean z11);

    public static native boolean nativeIsCrashing();

    public static native boolean nativeLockFile(int i11, boolean z11);

    public static native int nativeLog(int i11, String str, String str2);

    public static native int nativeOpenFile(String str);

    public static native long nativeSet(int i11, long j11, String str, Object[] objArr);

    public static native void nativeSetForeground(boolean z11);

    private static void onCrashRestarting() {
        C30713d.m124753a(false);
        C30711b.m124686N();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static String onNativeEvent(int i11, long j11, Object[] objArr) {
        switch (i11) {
            case 1:
                return String.valueOf(Runtime.getRuntime().maxMemory());
            case 2:
                return C30714e.m124837d();
            case 3:
                if (objArr != null && objArr.length == 2) {
                    Object obj = objArr[0];
                    if (obj instanceof String) {
                        Object obj2 = objArr[1];
                        if (obj2 instanceof String) {
                            return C30714e.m124790a((String) obj, (String) obj2);
                        }
                    }
                }
                return null;
            case 4:
                return C30714e.m124853g();
            case 5:
                C30702a.m124523a(true);
                return null;
            case 6:
                return C30709g.m124611d();
            case 7:
                C30708f.m124584a(2, new RunnableC30707e(102), 8000L);
                C30714e.m124878r();
                return null;
            default:
                return null;
        }
    }

    private static int registerInfoCallback(String str, int i11, long j11, int i12) {
        return C30702a.m124510a(str, i11, null, j11, i12);
    }

    public static long set(int i11, boolean z11) {
        return nativeSet(i11, z11 ? 1L : 0L, null, null);
    }

    public static long cmd(int i11, String str) {
        return nativeCmd(i11, 0L, str, null);
    }

    private static String getDatasForClientJavaLog(int i11, String str) {
        boolean zEquals = "$all$".equals(str);
        if (i11 == 1) {
            return zEquals ? C30702a.m124535h() : C30702a.m124513a(str);
        }
        if (i11 == 2) {
            return zEquals ? C30702a.m124537j() : C30702a.m124514a(str, true);
        }
        if (i11 == 3) {
            return zEquals ? C30702a.m124539l() : C30702a.m124526b(str);
        }
        if (i11 == 4) {
            return C30714e.m124841d(str) ? "1" : "0";
        }
        return null;
    }

    private static String getJavaStackTrace(Thread thread, int i11) {
        if (i11 != 0 && i11 == Process.myPid()) {
            thread = Looper.getMainLooper().getThread();
        }
        if (thread != null) {
            return C30714e.m124793a(thread.getStackTrace(), "getJavaStackTrace").toString();
        }
        return null;
    }

    private static void onKillProcess(String str, int i11, int i12) {
        String str2 = "onKillProcess. SIG: " + i12;
        if (C30714e.m124806a()) {
            C30703a.m124548b("crashsdk", str2);
        } else {
            C30703a.m124545a("crashsdk", str2);
        }
        StringBuilder sbM124850f = C30714e.m124850f("onKillProcess");
        Locale locale = Locale.US;
        sbM124850f.insert(0, String.format(locale, "State in disk: '%s'\n", C30711b.m124735p()));
        sbM124850f.insert(0, String.format(locale, "SIG: %d, fg: %s, exiting: %s, main process: %s, time: %s\n", Integer.valueOf(i12), Boolean.valueOf(C30711b.m124674B()), Boolean.valueOf(C30711b.m124740u()), Boolean.valueOf(C30711b.m124678F()), C30714e.m124870n()));
        sbM124850f.insert(0, String.format(locale, "Kill PID: %d (%s) by pid: %d (%s) tid: %d (%s)\n", Integer.valueOf(i11), C30714e.m124787a(i11), Integer.valueOf(Process.myPid()), C30714e.m124787a(Process.myPid()), Integer.valueOf(Process.myTid()), Thread.currentThread().getName()));
        String string = sbM124850f.toString();
        if (C30714e.m124806a()) {
            C30703a.m124548b("crashsdk", string);
        } else {
            C30703a.m124545a("crashsdk", string);
        }
        if (C30711b.m124684L()) {
            return;
        }
        C30709g.m124601a(new File(str), string.getBytes());
    }

    public static long set(int i11, long j11) {
        return nativeSet(i11, j11, null, null);
    }

    private static int addCachedInfo(String str, String str2) {
        return C30702a.m124524b(str, str2);
    }

    private static int addDumpFile(String str, String str2, boolean z11, boolean z12, int i11, boolean z13) {
        return C30702a.m124511a(str, str2, z11, z12, i11, z13);
    }

    private static void addHeaderInfo(String str, String str2) {
        C30702a.m124520a(str, str2);
    }

    private static int createCachedInfo(String str, int i11, int i12) {
        return C30702a.m124509a(str, i11, i12);
    }

    public static String getCallbackInfo(String str, boolean z11) {
        return C30702a.m124514a(str, z11);
    }

    private static void onCrashLogGenerated(String str, String str2, String str3, boolean z11) {
        boolean zEquals = C30714e.m124858h().equals(str2);
        boolean zEquals2 = "jni".equals(str3);
        if (!C30714e.m124763F()) {
            if (zEquals && zEquals2) {
                try {
                    C30715f.m124924c(true);
                } catch (Throwable th2) {
                    C30709g.m124597a(th2);
                }
            }
            str = C30714e.m124789a(str);
        }
        C30713d.m124752a(str, str2, str3);
        if (!C30714e.m124763F()) {
            if (!z11 && (zEquals || !C30716g.m124992t())) {
                if (zEquals) {
                    C30714e.m124827b(zEquals2);
                    return;
                }
                return;
            }
            C30714e.m124813a(false, false);
        }
    }

    private static int onPreClientCustomLog(String str, String str2, boolean z11) {
        C30716g.m124961a();
        C30714e.m124805a(false);
        if (C30714e.m124811a(str, str2, z11)) {
            return 0;
        }
        C30714e.m124826b(str, str2, z11);
        return 1;
    }

    private static int registerCurrentThread(String str, int i11) {
        return C30702a.m124508a(i11, str);
    }

    public static long set(int i11, String str) {
        return nativeSet(i11, 0L, str, null);
    }
}
