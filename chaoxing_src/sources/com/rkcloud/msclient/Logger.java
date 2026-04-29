package com.rkcloud.msclient;

import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import org.webrtc.CalledByNative;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Logger {
    private static LogHandlerInterface logHandler;
    private static long nativeHandler;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DefaultLogHandler implements LogHandlerInterface {
        private DefaultLogHandler() {
        }

        public /* synthetic */ DefaultLogHandler(C299351 c299351) {
            this();
        }

        @Override // com.rkcloud.msclient.Logger.LogHandlerInterface
        public void OnLog(Integer num, String str, String str2) {
            int i11 = C299351.$SwitchMap$com$rkcloud$msclient$Logger$LogLevel[LogLevel.getLogLevel(num.intValue()).ordinal()];
            int i12 = 0;
            if (i11 == 1) {
                while (i12 < str2.length()) {
                    int i13 = i12 + 2048;
                    Log.e(str, str2.substring(i12, Math.min(str2.length(), i13)));
                    i12 = i13;
                }
                return;
            }
            if (i11 == 2) {
                while (i12 < str2.length()) {
                    int i14 = i12 + 2048;
                    Log.w(str, str2.substring(i12, Math.min(str2.length(), i14)));
                    i12 = i14;
                }
                return;
            }
            if (i11 == 3) {
                while (i12 < str2.length()) {
                    int i15 = i12 + 2048;
                    Log.d(str, str2.substring(i12, Math.min(str2.length(), i15)));
                    i12 = i15;
                }
                return;
            }
            if (i11 != 4) {
                return;
            }
            while (i12 < str2.length()) {
                int i16 = i12 + 2048;
                Log.i(str, str2.substring(i12, Math.min(str2.length(), i16)));
                i12 = i16;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public interface LogHandlerInterface {
        @CalledByNative
        void OnLog(Integer num, String str, String str2);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LogLevel {
        LOG_NONE(0),
        LOG_ERROR(1),
        LOG_WARN(2),
        LOG_DEBUG(3),
        LOG_TRACE(4);

        private final int value;

        public int getValue() {
            return this.value;
        }

        LogLevel(int i11) {
            this.value = i11;
        }

        public static LogLevel getLogLevel(int i11) {
            LogLevel[] logLevelArrValues = values();
            for (int i12 = 0; i12 < logLevelArrValues.length; i12++) {
                if (logLevelArrValues[i12].getValue() == i11) {
                    return logLevelArrValues[i12];
                }
            }
            throw new IllegalArgumentException("wrong log level");
        }
    }

    /* renamed from: e */
    public static void m121256e(String str, String str2) {
        log(LogLevel.LOG_ERROR, str, str2);
    }

    private static native void nativeFreeLogHandler(long j11);

    private static native long nativeSetHandler(LogHandlerInterface logHandlerInterface);

    private static native void nativeSetLogLevel(int i11);

    /* renamed from: w */
    public static void m121259w(String str, String str2) {
        log(LogLevel.LOG_WARN, str, str2);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rkcloud.msclient.Logger$1 */
    public static /* synthetic */ class C299351 {
        static final /* synthetic */ int[] $SwitchMap$com$rkcloud$msclient$Logger$LogLevel;

        static {
            int[] iArr = new int[LogLevel.values().length];
            $SwitchMap$com$rkcloud$msclient$Logger$LogLevel = iArr;
            try {
                iArr[LogLevel.LOG_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$rkcloud$msclient$Logger$LogLevel[LogLevel.LOG_WARN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$rkcloud$msclient$Logger$LogLevel[LogLevel.LOG_DEBUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$rkcloud$msclient$Logger$LogLevel[LogLevel.LOG_TRACE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        System.loadLibrary("rkrtcmsclient_android");
    }

    /* renamed from: d */
    public static void m121255d(String str, String str2) {
        log(LogLevel.LOG_DEBUG, str, str2);
    }

    /* renamed from: e */
    public static void m121257e(String str, String str2, Throwable th2) {
        LogLevel logLevel = LogLevel.LOG_ERROR;
        log(logLevel, str, str2);
        log(logLevel, str, th2.toString());
        log(logLevel, str, getStackTraceString(th2));
    }

    public static void freeHandler() {
        nativeFreeLogHandler(nativeHandler);
        nativeHandler = 0L;
    }

    private static String getStackTraceString(Throwable th2) {
        if (th2 == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static void log(LogLevel logLevel, String str, String str2) {
        if (str == null || str2 == null) {
            throw new IllegalArgumentException("Log tag or message may not be null.");
        }
        LogHandlerInterface logHandlerInterface = logHandler;
        if (logHandlerInterface != null) {
            logHandlerInterface.OnLog(Integer.valueOf(logLevel.getValue()), str, str2);
        }
    }

    public static void setDefaultHandler() {
        setHandler(new DefaultLogHandler(null));
    }

    public static void setHandler(LogHandlerInterface logHandlerInterface) {
        logHandler = logHandlerInterface;
        nativeHandler = nativeSetHandler(logHandlerInterface);
    }

    public static void setLogLevel(LogLevel logLevel) {
        if (logLevel == null) {
            throw new IllegalArgumentException("Logging level may not be null.");
        }
        nativeSetLogLevel(logLevel.getValue());
    }

    /* renamed from: v */
    public static void m121258v(String str, String str2) {
        log(LogLevel.LOG_TRACE, str, str2);
    }

    /* renamed from: w */
    public static void m121260w(String str, String str2, Throwable th2) {
        LogLevel logLevel = LogLevel.LOG_WARN;
        log(logLevel, str, str2);
        log(logLevel, str, th2.toString());
        log(logLevel, str, getStackTraceString(th2));
    }
}
