package com.huawei.hms.framework.common;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.Arrays;
import java.util.IllegalFormatException;
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Logger {
    private static final boolean DEBUG = false;
    private static final int MAX_STACK_DEEP_LENGTH = 20;
    private static final int MAX_STACK_DEEP_LENGTH_NORMAL = 8;
    private static final String SPLIT = "|";
    private static final String TAG = "NetworkKit_Logger";
    private static final String TAG_NETWORKKIT_PRE = "NetworkKit_";
    private static final String TAG_NETWORK_SDK_PRE = "NetworkSdk_";
    private static ExtLogger extLogger = null;
    private static boolean kitPrint = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ThrowableWrapper extends Throwable {
        private static final long serialVersionUID = 7129050843360571879L;
        private String message;
        private Throwable ownerThrowable;
        private Throwable thisCause;

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void setCause(Throwable th2) {
            this.thisCause = th2;
        }

        @Override // java.lang.Throwable
        public synchronized Throwable getCause() {
            Throwable th2;
            th2 = this.thisCause;
            if (th2 == this) {
                th2 = null;
            }
            return th2;
        }

        private ThrowableWrapper(Throwable th2) {
            this.ownerThrowable = th2;
            StackTraceElement[] stackTrace = th2.getStackTrace();
            int i11 = ((th2 instanceof IOException) || (th2 instanceof JSONException)) ? 8 : 20;
            if (stackTrace.length > i11) {
                setStackTrace((StackTraceElement[]) Arrays.copyOf(stackTrace, i11));
            } else {
                setStackTrace(stackTrace);
            }
            setMessage(StringUtils.anonymizeMessage(th2.getMessage()));
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        public void setMessage(String str) {
            this.message = str;
        }

        @Override // java.lang.Throwable
        public String toString() {
            Throwable th2 = this.ownerThrowable;
            if (th2 == null) {
                return "";
            }
            String name = th2.getClass().getName();
            if (this.message == null) {
                return name;
            }
            String str = name + ": ";
            if (this.message.startsWith(str)) {
                return this.message;
            }
            return str + this.message;
        }
    }

    @SuppressLint({"LogTagMismatch"})
    /* renamed from: d */
    public static void m109873d(String str, Object obj) {
        println(3, str, obj);
    }

    /* renamed from: e */
    public static void m109875e(String str, Object obj) {
        println(6, str, obj);
    }

    private static void extLogPrintln(int i11, String str, String str2) {
        if (i11 == 2) {
            extLogger.m109870v(str, str2);
            return;
        }
        if (i11 == 3) {
            extLogger.m109866d(str, str2);
            return;
        }
        if (i11 == 4) {
            extLogger.m109869i(str, str2);
        } else if (i11 == 5) {
            extLogger.m109871w(str, str2);
        } else {
            if (i11 != 6) {
                return;
            }
            extLogger.m109867e(str, str2);
        }
    }

    private static Throwable getNewThrowable(Throwable th2) {
        if (isLoggable(3)) {
            return th2;
        }
        if (th2 == null) {
            return null;
        }
        ThrowableWrapper throwableWrapper = new ThrowableWrapper(th2);
        Throwable cause = th2.getCause();
        ThrowableWrapper throwableWrapper2 = throwableWrapper;
        while (cause != null) {
            ThrowableWrapper throwableWrapper3 = new ThrowableWrapper(cause);
            throwableWrapper2.setCause(throwableWrapper3);
            cause = cause.getCause();
            throwableWrapper2 = throwableWrapper3;
        }
        return throwableWrapper;
    }

    @SuppressLint({"LogTagMismatch"})
    /* renamed from: i */
    public static void m109878i(String str, Object obj) {
        println(4, str, obj);
    }

    public static void println(int i11, String str, Object obj) {
        if (i11 < 3) {
            return;
        }
        logPrintln(i11, str, obj == null ? "null" : obj.toString());
    }

    /* renamed from: v */
    public static void m109881v(String str, String str2, Object... objArr) {
        println(2, str, str2, objArr);
    }

    /* renamed from: w */
    public static void m109882w(String str, Object obj) {
        println(5, str, obj);
    }

    private static String complexAppTag(String str) {
        return TAG_NETWORK_SDK_PRE + str;
    }

    private static String complexTag(String str) {
        return TAG_NETWORKKIT_PRE + str;
    }

    @SuppressLint({"LogTagMismatch"})
    /* renamed from: d */
    public static void m109874d(String str, String str2, Object... objArr) {
        println(3, str, str2, objArr);
    }

    /* renamed from: e */
    public static void m109877e(String str, String str2, Object... objArr) {
        println(6, str, str2, objArr);
    }

    private static String getCallMethodInfo(int i11) {
        if (!Log.isLoggable(TAG_NETWORKKIT_PRE, 3)) {
            return "";
        }
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length <= i11) {
            return "";
        }
        StackTraceElement stackTraceElement = stackTrace[i11];
        return Thread.currentThread().getName() + "|" + stackTraceElement.getFileName() + "|" + stackTraceElement.getClassName() + "|" + stackTraceElement.getMethodName() + "|" + stackTraceElement.getLineNumber();
    }

    @SuppressLint({"LogTagMismatch"})
    /* renamed from: i */
    public static void m109879i(String str, String str2, Object... objArr) {
        println(4, str, str2, objArr);
    }

    private static boolean isAPPLoggable(int i11) {
        return extLogger != null && i11 >= 3;
    }

    private static boolean isKitLoggable(int i11) {
        return kitPrint && isLoggable(i11);
    }

    public static boolean isLoggable(int i11) {
        return Log.isLoggable(TAG_NETWORKKIT_PRE, i11);
    }

    public static void println(int i11, String str, String str2, Object... objArr) {
        if (i11 < 3) {
            return;
        }
        if (str2 == null) {
            Log.w(TAG, "format is null, not log");
            return;
        }
        try {
            logPrintln(i11, str, StringUtils.format(str2, objArr));
        } catch (IllegalFormatException e11) {
            m109883w(TAG, "log format error" + str2, e11);
        }
    }

    public static void setExtLogger(ExtLogger extLogger2, boolean z11) {
        extLogger = extLogger2;
        kitPrint = z11;
        m109878i(TAG, "logger = " + extLogger2 + z11);
    }

    /* renamed from: v */
    public static void m109880v(String str, Object obj) {
        println(2, str, obj);
    }

    /* renamed from: w */
    public static void m109884w(String str, String str2, Object... objArr) {
        println(5, str, str2, objArr);
    }

    private static String complexMsg(String str, int i11) {
        if (!TextUtils.isEmpty(str)) {
            String callMethodInfo = getCallMethodInfo(i11);
            if (TextUtils.isEmpty(callMethodInfo)) {
                return str;
            }
            return callMethodInfo + "|" + str;
        }
        return getCallMethodInfo(i11);
    }

    /* renamed from: e */
    public static void m109876e(String str, String str2, Throwable th2) {
        if (isAPPLoggable(6)) {
            extLogger.m109868e(complexAppTag(str), complexMsg(str2, 5), getNewThrowable(th2));
        }
        if (kitPrint) {
            Log.e(complexTag(str), complexMsg(str2, 5), getNewThrowable(th2));
        }
    }

    private static int logPrintln(int i11, String str, String str2) {
        if (isAPPLoggable(i11)) {
            extLogPrintln(i11, complexAppTag(str), complexMsg(str2, 7));
        }
        if (isKitLoggable(i11)) {
            return Log.println(i11, complexTag(str), complexMsg(str2, 7));
        }
        return 1;
    }

    /* renamed from: w */
    public static void m109883w(String str, String str2, Throwable th2) {
        if (isAPPLoggable(5)) {
            extLogger.m109872w(complexAppTag(str), complexMsg(str2, 5), getNewThrowable(th2));
        }
        if (kitPrint) {
            Log.w(complexTag(str), complexMsg(str2, 5), getNewThrowable(th2));
        }
    }
}
