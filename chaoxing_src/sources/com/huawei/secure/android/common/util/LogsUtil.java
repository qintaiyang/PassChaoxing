package com.huawei.secure.android.common.util;

import android.text.TextUtils;
import android.util.Log;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LogsUtil {

    /* renamed from: a */
    private static final Pattern f105444a = Pattern.compile("[0-9]*[a-z|A-Z]*[一-龥]*");

    /* renamed from: b */
    private static final char f105445b = '*';

    /* renamed from: c */
    private static final int f105446c = 2;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.secure.android.common.util.LogsUtil$a */
    public static class C27884a extends Throwable {

        /* renamed from: d */
        private static final long f105447d = 7129050843360571879L;

        /* renamed from: a */
        private String f105448a;

        /* renamed from: b */
        private Throwable f105449b;

        /* renamed from: c */
        private Throwable f105450c;

        /* renamed from: a */
        public void m112859a(Throwable th2) {
            this.f105449b = th2;
        }

        @Override // java.lang.Throwable
        public synchronized Throwable getCause() {
            Throwable th2;
            th2 = this.f105449b;
            if (th2 == this) {
                th2 = null;
            }
            return th2;
        }

        /* renamed from: a */
        public void m112858a(String str) {
            this.f105448a = str;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.f105448a;
        }

        @Override // java.lang.Throwable
        public String toString() {
            Throwable th2 = this.f105450c;
            if (th2 == null) {
                return "";
            }
            String name = th2.getClass().getName();
            if (this.f105448a == null) {
                return name;
            }
            String str = name + ": ";
            if (this.f105448a.startsWith(str)) {
                return this.f105448a;
            }
            return str + this.f105448a;
        }

        public C27884a(Throwable th2) {
            this.f105450c = th2;
        }
    }

    /* renamed from: a */
    private static String m112832a(String str, boolean z11) {
        StringBuilder sb2 = new StringBuilder(512);
        if (!TextUtils.isEmpty(str)) {
            if (z11) {
                sb2.append(m112830a(str));
            } else {
                sb2.append(str);
            }
        }
        return sb2.toString();
    }

    /* renamed from: d */
    public static void m112839d(String str, String str2, boolean z11) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.d(str, m112832a(str2, z11));
    }

    /* renamed from: e */
    public static void m112845e(String str, String str2, boolean z11) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.e(str, m112832a(str2, z11));
    }

    /* renamed from: i */
    public static void m112851i(String str, String str2, boolean z11) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(str, m112832a(str2, z11));
    }

    /* renamed from: w */
    public static void m112857w(String str, String str2, boolean z11) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(str, m112832a(str2, z11));
    }

    public static Throwable getNewThrowable(Throwable th2) {
        if (th2 == null) {
            return null;
        }
        C27884a c27884a = new C27884a(th2);
        c27884a.setStackTrace(th2.getStackTrace());
        c27884a.m112858a(m112833b(th2.getMessage()));
        Throwable cause = th2.getCause();
        C27884a c27884a2 = c27884a;
        while (cause != null) {
            C27884a c27884a3 = new C27884a(cause);
            c27884a3.setStackTrace(cause.getStackTrace());
            c27884a3.m112858a(m112833b(cause.getMessage()));
            c27884a2.m112859a(c27884a3);
            cause = cause.getCause();
            c27884a2 = c27884a3;
        }
        return c27884a;
    }

    /* renamed from: b */
    private static String m112833b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        for (int i11 = 0; i11 < charArray.length; i11++) {
            if (i11 % 2 == 0) {
                charArray[i11] = f105445b;
            }
        }
        return new String(charArray);
    }

    /* renamed from: d */
    public static void m112835d(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.d(str, m112831a(str2, str3));
    }

    /* renamed from: e */
    public static void m112841e(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.e(str, m112831a(str2, str3));
    }

    /* renamed from: i */
    public static void m112847i(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.i(str, m112831a(str2, str3));
    }

    /* renamed from: w */
    public static void m112853w(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.w(str, m112831a(str2, str3));
    }

    /* renamed from: d */
    public static void m112836d(String str, String str2, String str3, Throwable th2) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.d(str, m112831a(str2, str3), getNewThrowable(th2));
    }

    /* renamed from: e */
    public static void m112842e(String str, String str2, String str3, Throwable th2) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.e(str, m112831a(str2, str3), getNewThrowable(th2));
    }

    /* renamed from: i */
    public static void m112848i(String str, String str2, String str3, Throwable th2) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.i(str, m112831a(str2, str3), getNewThrowable(th2));
    }

    /* renamed from: w */
    public static void m112854w(String str, String str2, String str3, Throwable th2) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.w(str, m112831a(str2, str3), getNewThrowable(th2));
    }

    /* renamed from: a */
    private static String m112831a(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(512);
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            sb2.append(m112830a(str2));
        }
        return sb2.toString();
    }

    /* renamed from: d */
    public static void m112834d(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.d(str, m112832a(str2, false));
    }

    /* renamed from: e */
    public static void m112840e(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.e(str, m112832a(str2, false));
    }

    /* renamed from: i */
    public static void m112846i(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(str, m112832a(str2, false));
    }

    /* renamed from: w */
    public static void m112852w(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(str, m112832a(str2, false));
    }

    /* renamed from: d */
    public static void m112838d(String str, String str2, Throwable th2, boolean z11) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.d(str, m112832a(str2, z11), getNewThrowable(th2));
    }

    /* renamed from: e */
    public static void m112844e(String str, String str2, Throwable th2, boolean z11) {
        if (TextUtils.isEmpty(str2) && th2 == null) {
            return;
        }
        Log.e(str, m112832a(str2, z11), getNewThrowable(th2));
    }

    /* renamed from: i */
    public static void m112850i(String str, String str2, Throwable th2, boolean z11) {
        if (TextUtils.isEmpty(str2) && th2 == null) {
            return;
        }
        Log.i(str, m112832a(str2, z11), getNewThrowable(th2));
    }

    /* renamed from: w */
    public static void m112856w(String str, String str2, Throwable th2, boolean z11) {
        if (TextUtils.isEmpty(str2) && th2 == null) {
            return;
        }
        Log.w(str, m112832a(str2, z11), getNewThrowable(th2));
    }

    /* renamed from: d */
    public static void m112837d(String str, String str2, Throwable th2) {
        if (TextUtils.isEmpty(str2) && th2 == null) {
            return;
        }
        Log.d(str, m112832a(str2, false), getNewThrowable(th2));
    }

    /* renamed from: e */
    public static void m112843e(String str, String str2, Throwable th2) {
        if (TextUtils.isEmpty(str2) && th2 == null) {
            return;
        }
        Log.e(str, m112832a(str2, false), getNewThrowable(th2));
    }

    /* renamed from: i */
    public static void m112849i(String str, String str2, Throwable th2) {
        if (TextUtils.isEmpty(str2) && th2 == null) {
            return;
        }
        Log.i(str, m112832a(str2, false), getNewThrowable(th2));
    }

    /* renamed from: w */
    public static void m112855w(String str, String str2, Throwable th2) {
        if (TextUtils.isEmpty(str2) && th2 == null) {
            return;
        }
        Log.w(str, m112832a(str2, false), getNewThrowable(th2));
    }

    /* renamed from: a */
    private static String m112830a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int length = str.length();
        int i11 = 1;
        if (1 == length) {
            return String.valueOf(f105445b);
        }
        StringBuilder sb2 = new StringBuilder(length);
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = str.charAt(i12);
            if (f105444a.matcher(String.valueOf(cCharAt)).matches()) {
                if (i11 % 2 == 0) {
                    cCharAt = f105445b;
                }
                i11++;
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }
}
