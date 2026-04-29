package com.baidu.platform.comjni.engine;

import android.content.Context;
import android.os.Bundle;
import com.baidu.platform.comapi.exception.ComInitException;
import com.baidu.platform.comapi.longlink.LongLinkClient;
import com.baidu.platform.comjni.NativeComponent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NAEngine extends NativeComponent {

    /* renamed from: a */
    private static LongLinkClient f15266a;

    /* renamed from: b */
    private static boolean f15267b;

    /* renamed from: a */
    public static void m16579a() {
        nativeInitClass(new Bundle(), 0);
        f15267b = true;
    }

    /* renamed from: b */
    public static boolean m16587b() {
        return nativeStartSocketProc();
    }

    private native long nativeCreate();

    private static native void nativeEnableMonitor(boolean z11);

    private static native boolean nativeGetFlaxLength(Bundle bundle);

    private static native String nativeGetIP(String str);

    private static native void nativeInitCVLogFilePath(String str);

    private static native int nativeInitClass(Object obj, int i11);

    private static native boolean nativeInitEngine(Object obj, String str);

    private static native void nativeInitMonitor(String str);

    private static native void nativeMonitorAddLog(int i11, String str, String str2);

    private static native void nativeMonitorSetLogPriority(int i11);

    private static native void nativeMonitorSetOutPutType(int i11);

    private native int nativeRelease(long j11);

    private static native void nativeSetHttpsEnable(boolean z11);

    private static native void nativeSetMonitorLogFilter(String[] strArr);

    private static native void nativeSetNewDomainEnable(boolean z11);

    private static native void nativeSetProxyInfo(String str, int i11);

    private static native void nativeStartRunningRequest();

    private static native boolean nativeStartSocketProc();

    private static native boolean nativeStartSocketProcByCache(String str);

    private static native void nativeSyncAppRuntime(String str);

    private static native void nativeUninitCVLogFilePath();

    private static native boolean nativeUninitEngine();

    /* renamed from: b */
    public static void m16586b(int i11) {
        nativeMonitorSetOutPutType(i11);
    }

    /* renamed from: c */
    public static boolean m16588c() {
        try {
            LongLinkClient longLinkClient = f15266a;
            if (longLinkClient != null) {
                longLinkClient.unRegister(null);
                f15266a.release();
                f15266a = null;
            }
            return nativeUninitEngine();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean initLongLinkClient() {
        if (f15266a == null) {
            try {
                f15266a = LongLinkClient.create();
            } catch (ComInitException unused) {
            }
        }
        return f15266a != null;
    }

    public static void restartLongLink() {
        LongLinkClient longLinkClient = f15266a;
        if (longLinkClient != null) {
            try {
                longLinkClient.start();
            } catch (Exception unused) {
            }
        }
    }

    public static void stopLongLink() {
        LongLinkClient longLinkClient = f15266a;
        if (longLinkClient != null) {
            try {
                longLinkClient.stop();
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.baidu.platform.comjni.NativeComponent
    public int dispose() {
        return nativeRelease(this.mNativePointer);
    }

    public NAEngine() {
        create();
    }

    public static String getIP(String str) {
        return nativeGetIP(str);
    }

    public static void startRunningRequest() {
        nativeStartRunningRequest();
    }

    @Override // com.baidu.platform.comjni.NativeComponent
    public long create() {
        this.mNativePointer = nativeCreate();
        return this.mNativePointer;
    }

    /* renamed from: a */
    public static boolean m16585a(Context context, String str) {
        if (!f15267b) {
            m16579a();
        }
        try {
            return nativeInitEngine(context, str);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static void m16582a(String str) {
        nativeInitMonitor(str);
    }

    /* renamed from: a */
    public static void m16583a(boolean z11) {
        nativeEnableMonitor(z11);
    }

    /* renamed from: a */
    public static void m16580a(int i11) {
        nativeMonitorSetLogPriority(i11);
    }

    /* renamed from: a */
    public static void m16584a(String[] strArr) {
        nativeSetMonitorLogFilter(strArr);
    }

    /* renamed from: a */
    public static void m16581a(int i11, String str, String str2) {
        nativeMonitorAddLog(i11, str, str2);
    }
}
