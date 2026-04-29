package com.landicorp.tms_for_noack;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class L_BluetoothLog {
    private static final String DEBUG_TAG = "BluetoothLog";
    private static boolean logEnable = true;

    /* renamed from: e */
    public static int m114704e(String str, String str2) {
        if (logEnable) {
            return Log.e(str, str2);
        }
        return 1;
    }

    /* renamed from: d */
    public static int m114703d(String str, String str2) {
        if (logEnable) {
            return Log.d(str, str2);
        }
        return 1;
    }

    public static boolean getBluetoothLogStatus() {
        return logEnable;
    }

    /* renamed from: i */
    public static int m114706i(String str, String str2) {
        if (logEnable) {
            return Log.i(str, str2);
        }
        return 1;
    }

    public static void setBluetoothLog(boolean z11) {
        Log.d(DEBUG_TAG, "log enable=" + z11);
        logEnable = z11;
    }

    /* renamed from: v */
    public static int m114707v(String str, String str2) {
        if (logEnable) {
            return Log.v(str, str2);
        }
        return 1;
    }

    /* renamed from: w */
    public static int m114708w(String str, String str2) {
        if (logEnable) {
            return Log.w(str, str2);
        }
        return 1;
    }

    /* renamed from: e */
    public static int m114705e(String str, String str2, Throwable th2) {
        if (logEnable) {
            return Log.e(str, str2, th2);
        }
        return 1;
    }
}
