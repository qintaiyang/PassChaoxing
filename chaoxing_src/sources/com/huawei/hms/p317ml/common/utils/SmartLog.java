package com.huawei.hms.p317ml.common.utils;

import android.text.TextUtils;
import android.util.Log;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SmartLog {
    private static final int LEN_CONST = 2;
    private static final Pattern M_PATTERN = Pattern.compile("[0-9]*[a-z|A-Z]*[一-龥]*");
    private static final char STAR = '*';

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ThrowableWrapper extends Throwable {
        private static final long serialVersionUID = 7129050843360571879L;
        private String message;
        private Throwable ownerThrowable;
        private Throwable thisCause;

        @Override // java.lang.Throwable
        public Throwable getCause() {
            Throwable th2 = this.thisCause;
            if (th2 == this) {
                return null;
            }
            return th2;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        public void setCause(Throwable th2) {
            this.thisCause = th2;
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

        public ThrowableWrapper(Throwable th2) {
            this.ownerThrowable = th2;
        }
    }

    /* renamed from: d */
    public static void m110600d(String str, String str2) {
    }

    /* renamed from: e */
    public static void m110611e(String str, String str2, boolean z11) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.e(str, getLogMsg(str2, z11));
    }

    private static String getLogMsg(String str, boolean z11) {
        StringBuilder sb2 = new StringBuilder(512);
        if (!TextUtils.isEmpty(str)) {
            if (z11) {
                sb2.append(formatLogWithStar(str));
            } else {
                sb2.append(str);
            }
        }
        return sb2.toString();
    }

    /* renamed from: i */
    public static void m110617i(String str, String str2, boolean z11) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(str, getLogMsg(str2, z11));
    }

    /* renamed from: w */
    public static void m110623w(String str, String str2, boolean z11) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(str, getLogMsg(str2, z11));
    }

    /* renamed from: d */
    public static void m110601d(String str, String str2, String str3) {
    }

    private static Throwable getNewThrowable(Throwable th2) {
        if (th2 == null) {
            return null;
        }
        ThrowableWrapper throwableWrapper = new ThrowableWrapper(th2);
        throwableWrapper.setStackTrace(th2.getStackTrace());
        throwableWrapper.setMessage(modifyExceptionMessage(th2.getMessage()));
        Throwable cause = th2.getCause();
        ThrowableWrapper throwableWrapper2 = throwableWrapper;
        while (cause != null) {
            ThrowableWrapper throwableWrapper3 = new ThrowableWrapper(cause);
            throwableWrapper3.setStackTrace(cause.getStackTrace());
            throwableWrapper3.setMessage(modifyExceptionMessage(cause.getMessage()));
            throwableWrapper2.setCause(throwableWrapper3);
            cause = cause.getCause();
            throwableWrapper2 = throwableWrapper3;
        }
        return throwableWrapper;
    }

    /* renamed from: d */
    public static void m110602d(String str, String str2, String str3, Throwable th2) {
    }

    /* renamed from: e */
    public static void m110607e(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.e(str, getLogMsg(str2, str3));
    }

    private static String formatLogWithStar(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int length = str.length();
        int i11 = 1;
        if (1 == length) {
            return String.valueOf(STAR);
        }
        StringBuilder sb2 = new StringBuilder(length);
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = str.charAt(i12);
            if (M_PATTERN.matcher(String.valueOf(cCharAt)).matches()) {
                if (i11 % 2 == 0) {
                    cCharAt = STAR;
                }
                i11++;
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    /* renamed from: i */
    public static void m110613i(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.i(str, getLogMsg(str2, str3));
    }

    private static String modifyExceptionMessage(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        for (int i11 = 0; i11 < charArray.length; i11++) {
            if (i11 % 2 == 0) {
                charArray[i11] = STAR;
            }
        }
        return new String(charArray);
    }

    /* renamed from: w */
    public static void m110619w(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.w(str, getLogMsg(str2, str3));
    }

    /* renamed from: d */
    public static void m110603d(String str, String str2, Throwable th2) {
    }

    /* renamed from: d */
    public static void m110604d(String str, String str2, Throwable th2, boolean z11) {
    }

    /* renamed from: e */
    public static void m110608e(String str, String str2, String str3, Throwable th2) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.e(str, getLogMsg(str2, str3), getNewThrowable(th2));
    }

    /* renamed from: i */
    public static void m110614i(String str, String str2, String str3, Throwable th2) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.i(str, getLogMsg(str2, str3), getNewThrowable(th2));
    }

    /* renamed from: w */
    public static void m110620w(String str, String str2, String str3, Throwable th2) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.w(str, getLogMsg(str2, str3), getNewThrowable(th2));
    }

    /* renamed from: d */
    public static void m110605d(String str, String str2, boolean z11) {
    }

    private static String getLogMsg(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(512);
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            sb2.append(formatLogWithStar(str2));
        }
        return sb2.toString();
    }

    /* renamed from: e */
    public static void m110606e(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.e(str, getLogMsg(str2, false));
    }

    /* renamed from: i */
    public static void m110612i(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(str, getLogMsg(str2, false));
    }

    /* renamed from: w */
    public static void m110618w(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(str, getLogMsg(str2, false));
    }

    /* renamed from: e */
    public static void m110610e(String str, String str2, Throwable th2, boolean z11) {
        if (TextUtils.isEmpty(str2) && th2 == null) {
            return;
        }
        Log.e(str, getLogMsg(str2, z11), getNewThrowable(th2));
    }

    /* renamed from: i */
    public static void m110616i(String str, String str2, Throwable th2, boolean z11) {
        if (TextUtils.isEmpty(str2) && th2 == null) {
            return;
        }
        Log.i(str, getLogMsg(str2, z11), getNewThrowable(th2));
    }

    /* renamed from: w */
    public static void m110622w(String str, String str2, Throwable th2, boolean z11) {
        if (TextUtils.isEmpty(str2) && th2 == null) {
            return;
        }
        Log.w(str, getLogMsg(str2, z11), getNewThrowable(th2));
    }

    /* renamed from: e */
    public static void m110609e(String str, String str2, Throwable th2) {
        if (TextUtils.isEmpty(str2) && th2 == null) {
            return;
        }
        Log.e(str, getLogMsg(str2, false), getNewThrowable(th2));
    }

    /* renamed from: i */
    public static void m110615i(String str, String str2, Throwable th2) {
        if (TextUtils.isEmpty(str2) && th2 == null) {
            return;
        }
        Log.i(str, getLogMsg(str2, false), getNewThrowable(th2));
    }

    /* renamed from: w */
    public static void m110621w(String str, String str2, Throwable th2) {
        if (TextUtils.isEmpty(str2) && th2 == null) {
            return;
        }
        Log.w(str, getLogMsg(str2, false), getNewThrowable(th2));
    }
}
