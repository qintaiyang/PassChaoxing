package com.baidu.speech.utils;

import android.util.Log;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LogUtil {
    public static final int DEBUG = 3;
    private static final boolean DEBUG_MODE = false;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final String LOGTAG = "BDSPEECH";
    public static final int OFF = 7;
    private static final String PREFIX = "[BDASR_LOG] ";
    private static final String TAG = "LogUtil";
    public static final int VERBOSE = 2;
    public static final int WARN = 5;
    public static int logLevel = 7;

    static {
        setLogLevel(7);
    }

    public static void Test(String str) {
        if (3 < logLevel) {
            return;
        }
        Log.d(TAG, str);
    }

    /* renamed from: d */
    public static void m16919d(String str, String str2, Object... objArr) {
        if (Log.isLoggable(LOGTAG, 3) || Log.isLoggable(str, 3) || 3 >= logLevel) {
            Log.d(PREFIX + str, String.format(str2, objArr));
        }
    }

    /* renamed from: e */
    public static void m16922e(String str, String str2, Object... objArr) {
        if (Log.isLoggable(LOGTAG, 6) || Log.isLoggable(str, 6) || 6 >= logLevel) {
            Log.e(PREFIX + str, String.format(str2, objArr));
        }
    }

    /* renamed from: i */
    public static void m16926i(String str, String str2, Object... objArr) {
        if (Log.isLoggable(LOGTAG, 4) || Log.isLoggable(str, 4) || 4 >= logLevel) {
            Log.i(PREFIX + str, String.format(str2, objArr));
        }
    }

    public static void setLogLevel(int i11) {
        logLevel = i11;
    }

    /* renamed from: v */
    public static void m16929v(String str, String str2, Object... objArr) {
        if (Log.isLoggable(LOGTAG, 2) || Log.isLoggable(str, 2) || 2 >= logLevel) {
            Log.v(PREFIX + str, String.format(str2, objArr));
        }
    }

    /* renamed from: w */
    public static void m16932w(String str, String str2, Object... objArr) {
        if (Log.isLoggable(LOGTAG, 5) || Log.isLoggable(str, 5) || 5 >= logLevel) {
            Log.w(PREFIX + str, String.format(str2, objArr));
        }
    }

    private static String argsToString(String... strArr) {
        if (strArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : strArr) {
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }

    /* renamed from: d */
    public static void m16920d(String str, Throwable th2, String... strArr) {
        if (Log.isLoggable(LOGTAG, 3) || Log.isLoggable(str, 3) || 3 >= logLevel) {
            Log.d(PREFIX + str, argsToString(strArr), th2);
        }
    }

    /* renamed from: e */
    public static void m16923e(String str, Throwable th2, String... strArr) {
        if (Log.isLoggable(LOGTAG, 6) || Log.isLoggable(str, 6) || 6 >= logLevel) {
            Log.e(PREFIX + str, argsToString(strArr), th2);
        }
    }

    /* renamed from: i */
    public static void m16927i(String str, Throwable th2, String... strArr) {
        if (Log.isLoggable(LOGTAG, 4) || Log.isLoggable(str, 4) || 4 >= logLevel) {
            Log.i(PREFIX + str, argsToString(strArr), th2);
        }
    }

    private static boolean isFilteredLog(int i11, String str) {
        return str.contains("") && i11 == 3;
    }

    public static boolean isLoggable(int i11) {
        return logLevel >= i11;
    }

    private static void printStrackTrace(Throwable th2) {
        if (th2 == null || th2.getStackTrace() == null) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("\n");
        stringBuffer.append(th2.getLocalizedMessage());
        for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
            stringBuffer.append("\n");
            stringBuffer.append(stackTraceElement.toString());
        }
    }

    public static void setLogLevel(String str) {
        int i11;
        if ("VERBOSE".equals(str)) {
            i11 = 2;
        } else if ("DEBUG".equals(str)) {
            i11 = 3;
        } else if ("INFO".equals(str)) {
            i11 = 4;
        } else if ("WARN".equals(str)) {
            i11 = 5;
        } else {
            if (!"ERROR".equals(str)) {
                if ("OFF".equals(str)) {
                    i11 = 7;
                }
                Log.i(TAG, "Changing log level to " + logLevel + "(" + str + ")");
            }
            i11 = 6;
        }
        logLevel = i11;
        Log.i(TAG, "Changing log level to " + logLevel + "(" + str + ")");
    }

    /* renamed from: v */
    public static void m16930v(String str, Throwable th2, String... strArr) {
        if (Log.isLoggable(LOGTAG, 2) || Log.isLoggable(str, 2) || 2 >= logLevel) {
            Log.v(PREFIX + str, argsToString(strArr), th2);
        }
    }

    /* renamed from: w */
    public static void m16933w(String str, Throwable th2, String... strArr) {
        if (Log.isLoggable(LOGTAG, 5) || Log.isLoggable(str, 5) || 5 >= logLevel) {
            Log.w(PREFIX + str, argsToString(strArr), th2);
        }
    }

    /* renamed from: d */
    public static void m16921d(String str, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            strArr = new String[]{str};
            str = TAG;
        }
        if (Log.isLoggable(LOGTAG, 3) || Log.isLoggable(str, 3) || 3 >= logLevel) {
            Log.d(PREFIX + str, argsToString(strArr));
        }
    }

    /* renamed from: e */
    public static void m16924e(String str, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            strArr = new String[]{str};
            str = TAG;
        }
        if (Log.isLoggable(LOGTAG, 6) || Log.isLoggable(str, 6) || 6 >= logLevel) {
            Log.e(PREFIX + str, argsToString(strArr));
        }
    }

    /* renamed from: i */
    public static void m16928i(String str, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            strArr = new String[]{str};
            str = TAG;
        }
        if (Log.isLoggable(LOGTAG, 4) || Log.isLoggable(str, 4) || 4 >= logLevel) {
            Log.i(PREFIX + str, argsToString(strArr));
        }
    }

    /* renamed from: v */
    public static void m16931v(String str, String... strArr) {
        if (Log.isLoggable(LOGTAG, 2) || Log.isLoggable(str, 2) || 2 >= logLevel) {
            Log.v(PREFIX + str, argsToString(strArr));
        }
    }

    /* renamed from: w */
    public static void m16934w(String str, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            strArr = new String[]{str};
            str = TAG;
        }
        if (Log.isLoggable(LOGTAG, 5) || Log.isLoggable(str, 5) || 5 >= logLevel) {
            Log.w(PREFIX + str, argsToString(strArr));
        }
    }

    /* renamed from: e */
    public static void m16925e(Throwable th2) {
        if (Log.isLoggable(LOGTAG, 6) || 6 >= logLevel) {
            printStrackTrace(th2);
        }
    }
}
