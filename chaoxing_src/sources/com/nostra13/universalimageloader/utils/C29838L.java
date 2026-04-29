package com.nostra13.universalimageloader.utils;

import android.util.Log;
import com.nostra13.universalimageloader.core.ImageLoader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.nostra13.universalimageloader.utils.L */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29838L {
    private static final String LOG_FORMAT = "%1$s\n%2$s";
    private static volatile boolean writeDebugLogs = false;
    private static volatile boolean writeLogs = true;

    @Deprecated
    public static void disableLogging() {
        writeLogs(false);
    }

    /* renamed from: e */
    public static void m120757e(Throwable th2) {
        log(6, th2, null, new Object[0]);
    }

    @Deprecated
    public static void enableLogging() {
        writeLogs(true);
    }

    /* renamed from: i */
    public static void m120759i(String str, Object... objArr) {
        log(4, null, str, objArr);
    }

    /* renamed from: w */
    public static void m120760w(String str, Object... objArr) {
        log(5, null, str, objArr);
    }

    /* renamed from: d */
    public static void m120755d(String str, Object... objArr) {
        if (writeDebugLogs) {
            log(3, null, str, objArr);
        }
    }

    /* renamed from: e */
    public static void m120756e(String str, Object... objArr) {
        log(6, null, str, objArr);
    }

    private static void log(int i11, Throwable th2, String str, Object... objArr) {
        if (writeLogs) {
            if (objArr.length > 0) {
                str = String.format(str, objArr);
            }
            if (th2 != null) {
                if (str == null) {
                    str = th2.getMessage();
                }
                str = String.format(LOG_FORMAT, str, Log.getStackTraceString(th2));
            }
            Log.println(i11, ImageLoader.TAG, str);
        }
    }

    public static void writeDebugLogs(boolean z11) {
        writeDebugLogs = z11;
    }

    public static void writeLogs(boolean z11) {
        writeLogs = z11;
    }

    private C29838L() {
    }

    /* renamed from: e */
    public static void m120758e(Throwable th2, String str, Object... objArr) {
        log(6, th2, str, objArr);
    }
}
