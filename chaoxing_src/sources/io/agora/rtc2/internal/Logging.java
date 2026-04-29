package io.agora.rtc2.internal;

import java.io.PrintWriter;
import java.io.StringWriter;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Logging {
    private static final int LOG_DEBUG = 2048;
    private static final int LOG_ERROR = 4;
    private static final int LOG_INFO = 1;
    private static final int LOG_WARN = 2;

    /* renamed from: d */
    public static void m137353d(String message) {
        RtcEngineImpl.nativeLog(2048, message);
    }

    /* renamed from: e */
    public static void m137356e(String message) {
        RtcEngineImpl.nativeLog(4, message);
    }

    /* renamed from: i */
    public static void m137359i(String message) {
        RtcEngineImpl.nativeLog(1, message);
    }

    /* renamed from: w */
    public static void m137361w(String message) {
        RtcEngineImpl.nativeLog(2, message);
    }

    /* renamed from: d */
    public static void m137354d(String tag, String message) {
        log(2048, tag, message);
    }

    /* renamed from: e */
    public static void m137357e(String tag, String message) {
        log(4, tag, message);
    }

    public static String getStackTraceString(Throwable e11) {
        if (e11 == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        try {
            e11.printStackTrace(new PrintWriter(stringWriter));
            return stringWriter.toString();
        } catch (Throwable unused) {
            String message = e11.getMessage();
            return message == null ? "" : message;
        }
    }

    /* renamed from: i */
    public static void m137360i(String tag, String message) {
        log(1, tag, message);
    }

    public static void log(int level, String tag, String message) {
        RtcEngineImpl.nativeLog(level, "[" + tag + "] " + message);
    }

    /* renamed from: w */
    public static void m137362w(String tag, String message) {
        log(2, tag, message);
    }

    /* renamed from: d */
    public static void m137355d(String tag, String message, Throwable e11) {
        log(2048, tag, message);
        log(2048, tag, e11.toString());
        log(2048, tag, getStackTraceString(e11));
    }

    /* renamed from: e */
    public static void m137358e(String tag, String message, Throwable e11) {
        log(4, tag, message);
        log(4, tag, e11.toString());
        log(4, tag, getStackTraceString(e11));
    }

    /* renamed from: w */
    public static void m137363w(String tag, String message, Throwable e11) {
        log(2, tag, message);
        log(2, tag, e11.toString());
        log(2, tag, getStackTraceString(e11));
    }
}
