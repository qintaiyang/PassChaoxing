package com.huawei.hms.common.util;

import android.annotation.SuppressLint;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.Arrays;
import java.util.IllegalFormatException;
import java.util.Locale;
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Logger {

    /* renamed from: a */
    public static final boolean f102873a = false;

    /* renamed from: b */
    public static final String f102874b = "Logger";

    /* renamed from: c */
    public static final String f102875c = "|";

    /* renamed from: d */
    public static final int f102876d = 8;

    /* renamed from: e */
    public static final int f102877e = 20;

    /* renamed from: f */
    public static final String f102878f = "dynamic-api_";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.common.util.Logger$b */
    public static class C27305b extends Throwable {

        /* renamed from: d */
        public static final long f102879d = 7129050843360571879L;

        /* renamed from: a */
        public String f102880a;

        /* renamed from: b */
        public Throwable f102881b;

        /* renamed from: c */
        public Throwable f102882c;

        public C27305b(Throwable th2) {
            this.f102882c = th2;
        }

        /* renamed from: a */
        public void m109764a(String str) {
            this.f102880a = str;
        }

        @Override // java.lang.Throwable
        public Throwable getCause() {
            Throwable th2 = this.f102881b;
            if (th2 == this) {
                return null;
            }
            return th2;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.f102880a;
        }

        @Override // java.lang.Throwable
        public String toString() {
            Throwable th2 = this.f102882c;
            if (th2 == null) {
                return "";
            }
            String name = th2.getClass().getName();
            if (this.f102880a == null) {
                return name;
            }
            String str = name + ": ";
            if (this.f102880a.startsWith(str)) {
                return this.f102880a;
            }
            return str + this.f102880a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m109763a(Throwable th2) {
            this.f102881b = th2;
        }
    }

    /* renamed from: a */
    public static int m109745a(int i11, String str, String str2) {
        return Log.println(i11, m109747a(str), m109748a(str2, 7));
    }

    @SuppressLint({"LogTagMismatch"})
    /* renamed from: d */
    public static void m109750d(String str, Object obj) {
        println(3, str, obj);
    }

    /* renamed from: e */
    public static void m109752e(String str, Object obj) {
        println(6, str, obj);
    }

    @SuppressLint({"LogTagMismatch"})
    /* renamed from: i */
    public static void m109755i(String str, Object obj) {
        println(4, str, obj);
    }

    public static void println(int i11, String str, Object obj) {
        if (i11 >= 3 && isLoggable(i11)) {
            m109745a(i11, str, obj == null ? "null" : obj.toString());
        }
    }

    /* renamed from: v */
    public static void m109757v(String str, Object obj) {
        println(2, str, obj);
    }

    /* renamed from: w */
    public static void m109759w(String str, Object obj) {
        println(5, str, obj);
    }

    /* renamed from: a */
    public static String m109746a(int i11) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length <= i11) {
            return "";
        }
        StackTraceElement stackTraceElement = stackTrace[i11];
        return Process.myPid() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + Process.myTid() + "|" + stackTraceElement.getFileName() + "|" + stackTraceElement.getClassName() + "|" + stackTraceElement.getMethodName() + "|" + stackTraceElement.getLineNumber();
    }

    public static String anonymizeMessage(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        char[] charArray = str.toCharArray();
        for (int i11 = 0; i11 < charArray.length; i11++) {
            if (i11 % 2 == 1) {
                charArray[i11] = '*';
            }
        }
        return new String(charArray);
    }

    @SuppressLint({"LogTagMismatch"})
    /* renamed from: d */
    public static void m109751d(String str, String str2, Object... objArr) {
        println(3, str, str2, objArr);
    }

    /* renamed from: e */
    public static void m109753e(String str, String str2, Throwable th2) {
        Log.e(m109747a(str), m109748a(str2, 5), m109749a(th2));
    }

    public static String format(String str, Object... objArr) {
        return str == null ? "" : String.format(Locale.ROOT, str, objArr);
    }

    @SuppressLint({"LogTagMismatch"})
    /* renamed from: i */
    public static void m109756i(String str, String str2, Object... objArr) {
        println(4, str, str2, objArr);
    }

    public static boolean isLoggable(int i11) {
        return Log.isLoggable(f102878f, i11);
    }

    public static void println(int i11, String str, String str2, Object... objArr) {
        if (i11 < 3) {
            return;
        }
        if (str2 == null) {
            Log.w("Logger", "format is null, not log");
            return;
        }
        try {
            if (isLoggable(i11)) {
                m109745a(i11, str, format(str2, objArr));
            }
        } catch (IllegalFormatException e11) {
            m109760w("Logger", "log format error" + str2, e11);
        }
    }

    /* renamed from: v */
    public static void m109758v(String str, String str2, Object... objArr) {
        println(2, str, str2, objArr);
    }

    /* renamed from: w */
    public static void m109760w(String str, String str2, Throwable th2) {
        Log.w(m109747a(str), m109748a(str2, 5), m109749a(th2));
    }

    /* renamed from: a */
    public static String m109747a(String str) {
        return f102878f + str;
    }

    /* renamed from: e */
    public static void m109754e(String str, String str2, Object... objArr) {
        println(6, str, str2, objArr);
    }

    /* renamed from: w */
    public static void m109761w(String str, String str2, Object... objArr) {
        println(5, str, str2, objArr);
    }

    /* renamed from: a */
    public static String m109748a(String str, int i11) {
        if (TextUtils.isEmpty(str)) {
            return m109746a(i11);
        }
        return m109746a(i11) + "|" + str;
    }

    /* renamed from: a */
    public static Throwable m109749a(Throwable th2) {
        if (isLoggable(3)) {
            return th2;
        }
        if (th2 == null) {
            return null;
        }
        int i11 = ((th2 instanceof IOException) || (th2 instanceof JSONException)) ? 8 : 20;
        C27305b c27305b = new C27305b(th2);
        StackTraceElement[] stackTrace = c27305b.getStackTrace();
        if (stackTrace.length > i11) {
            c27305b.setStackTrace((StackTraceElement[]) Arrays.copyOf(stackTrace, i11));
        } else {
            c27305b.setStackTrace(stackTrace);
        }
        c27305b.m109764a(anonymizeMessage(th2.getMessage()));
        Throwable cause = th2.getCause();
        C27305b c27305b2 = c27305b;
        while (cause != null) {
            C27305b c27305b3 = new C27305b(cause);
            c27305b3.m109764a(anonymizeMessage(cause.getMessage()));
            c27305b2.m109763a(c27305b3);
            cause = cause.getCause();
            c27305b2 = c27305b3;
        }
        return c27305b;
    }
}
