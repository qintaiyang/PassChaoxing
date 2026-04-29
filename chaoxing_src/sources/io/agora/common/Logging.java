package io.agora.common;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Logging {
    private static final int LOG_DEBUG = 2048;
    private static final int LOG_ERROR = 4;
    private static final int LOG_INFO = 1;
    private static final int LOG_WARN = 2;

    /* renamed from: d */
    public static void m137338d(String str) {
        AgoraServiceJNI.nativeLog(2048, str);
    }

    /* renamed from: e */
    public static void m137340e(String str) {
        AgoraServiceJNI.nativeLog(4, str);
    }

    /* renamed from: i */
    public static void m137343i(String str) {
        AgoraServiceJNI.nativeLog(1, str);
    }

    /* renamed from: w */
    public static void m137345w(String str) {
        AgoraServiceJNI.nativeLog(2, str);
    }

    /* renamed from: d */
    public static void m137339d(String str, String str2) {
        log(2048, str, str2);
    }

    public static String desensetize(String str) {
        if (str == null) {
            return null;
        }
        int i11 = str.length() <= 4 ? 0 : 2;
        char[] charArray = str.toCharArray();
        for (int i12 = 0; i12 < charArray.length; i12++) {
            if (i12 >= i11 && i12 < charArray.length - i11) {
                charArray[i12] = '*';
            }
        }
        return String.valueOf(charArray);
    }

    /* renamed from: e */
    public static void m137341e(String str, String str2) {
        log(4, str, str2);
    }

    public static String getStackTraceString(Throwable th2) {
        if (th2 == null) {
            return "";
        }
        for (Throwable cause = th2; cause != null; cause = cause.getCause()) {
            if (cause instanceof UnknownHostException) {
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }

    /* renamed from: i */
    public static void m137344i(String str, String str2) {
        log(1, str, str2);
    }

    public static void log(int i11, String str, String str2) {
        AgoraServiceJNI.nativeLog(i11, "[" + str + "] " + str2);
    }

    /* renamed from: w */
    public static void m137346w(String str, String str2) {
        log(2, str, str2);
    }

    /* renamed from: e */
    public static void m137342e(String str, String str2, Throwable th2) {
        log(4, str, str2);
        log(4, str, th2.toString());
        log(4, str, getStackTraceString(th2));
    }
}
