package com.umeng.commonsdk.statistics.common;

import android.text.TextUtils;
import android.util.Log;
import io.noties.markwon.image.C34306j;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Formatter;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MLog {
    public static boolean DEBUG = false;
    private static final int LEVEL_DEBUG = 2;
    private static final int LEVEL_ERROR = 5;
    private static final int LEVEL_INFO = 3;
    private static final int LEVEL_VERBOSE = 1;
    private static final int LEVEL_WARN = 4;
    private static int LOG_MAXLENGTH = 2000;
    private static String TAG = "MobclickAgent";

    /* renamed from: d */
    public static void m126141d(Locale locale, String str, Object... objArr) {
        try {
            m126137d(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m126146e(th2);
        }
    }

    /* renamed from: e */
    public static void m126147e(Locale locale, String str, Object... objArr) {
        try {
            m126143e(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m126146e(th2);
        }
    }

    public static String getStackTrace(Throwable th2) {
        PrintWriter printWriter;
        StringWriter stringWriter;
        StringWriter stringWriter2 = null;
        try {
            stringWriter = new StringWriter();
            try {
                printWriter = new PrintWriter(stringWriter);
            } catch (Throwable unused) {
                printWriter = null;
            }
        } catch (Throwable unused2) {
            printWriter = null;
        }
        try {
            th2.printStackTrace(printWriter);
            printWriter.flush();
            stringWriter.flush();
            String string = stringWriter.toString();
            try {
                stringWriter.close();
            } catch (Throwable unused3) {
            }
            printWriter.close();
            return string;
        } catch (Throwable unused4) {
            stringWriter2 = stringWriter;
            if (stringWriter2 != null) {
                try {
                    stringWriter2.close();
                } catch (Throwable unused5) {
                }
            }
            if (printWriter != null) {
                printWriter.close();
            }
            return "";
        }
    }

    /* renamed from: i */
    public static void m126153i(Locale locale, String str, Object... objArr) {
        try {
            m126149i(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m126146e(th2);
        }
    }

    /* renamed from: v */
    public static void m126159v(Locale locale, String str, Object... objArr) {
        try {
            m126155v(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m126146e(th2);
        }
    }

    /* renamed from: w */
    public static void m126165w(Locale locale, String str, Object... objArr) {
        try {
            m126161w(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m126146e(th2);
        }
    }

    private MLog() {
    }

    private static void print(int i11, String str, String str2, Throwable th2) {
        if (!TextUtils.isEmpty(str2)) {
            int length = str2.length();
            int i12 = LOG_MAXLENGTH;
            int i13 = 0;
            int i14 = 0;
            while (true) {
                if (i13 >= 100) {
                    break;
                }
                if (length > i12) {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            if (i11 != 3) {
                                if (i11 != 4) {
                                    if (i11 == 5) {
                                        Log.e(str, str2.substring(i14, i12));
                                    }
                                } else {
                                    Log.w(str, str2.substring(i14, i12));
                                }
                            } else {
                                Log.i(str, str2.substring(i14, i12));
                            }
                        } else {
                            Log.d(str, str2.substring(i14, i12));
                        }
                    } else {
                        Log.v(str, str2.substring(i14, i12));
                    }
                    i13++;
                    i14 = i12;
                    i12 = LOG_MAXLENGTH + i12;
                } else if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 != 4) {
                                if (i11 == 5) {
                                    Log.e(str, str2.substring(i14, length));
                                }
                            } else {
                                Log.w(str, str2.substring(i14, length));
                            }
                        } else {
                            Log.i(str, str2.substring(i14, length));
                        }
                    } else {
                        Log.d(str, str2.substring(i14, length));
                    }
                } else {
                    Log.v(str, str2.substring(i14, length));
                }
            }
        }
        if (th2 != null) {
            String stackTrace = getStackTrace(th2);
            if (!TextUtils.isEmpty(stackTrace)) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 != 4) {
                                if (i11 == 5) {
                                    Log.e(str, stackTrace);
                                    return;
                                }
                                return;
                            }
                            Log.w(str, stackTrace);
                            return;
                        }
                        Log.i(str, stackTrace);
                        return;
                    }
                    Log.d(str, stackTrace);
                    return;
                }
                Log.v(str, stackTrace);
            }
        }
    }

    /* renamed from: d */
    public static void m126139d(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains(C34306j.f129810a)) {
                m126137d(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                if (objArr != null) {
                    str2 = (String) objArr[0];
                }
                m126137d(str, str2, (Throwable) null);
            }
        } catch (Throwable th2) {
            m126146e(th2);
        }
    }

    /* renamed from: e */
    public static void m126145e(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains(C34306j.f129810a)) {
                m126143e(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                if (objArr != null) {
                    str2 = (String) objArr[0];
                }
                m126143e(str, str2, (Throwable) null);
            }
        } catch (Throwable th2) {
            m126146e(th2);
        }
    }

    /* renamed from: i */
    public static void m126151i(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains(C34306j.f129810a)) {
                m126149i(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                if (objArr != null) {
                    str2 = (String) objArr[0];
                }
                m126149i(str, str2, (Throwable) null);
            }
        } catch (Throwable th2) {
            m126146e(th2);
        }
    }

    /* renamed from: v */
    public static void m126157v(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains(C34306j.f129810a)) {
                m126155v(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                if (objArr != null) {
                    str2 = (String) objArr[0];
                }
                m126155v(str, str2, (Throwable) null);
            }
        } catch (Throwable th2) {
            m126146e(th2);
        }
    }

    /* renamed from: w */
    public static void m126163w(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains(C34306j.f129810a)) {
                m126161w(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                if (objArr != null) {
                    str2 = (String) objArr[0];
                }
                m126161w(str, str2, (Throwable) null);
            }
        } catch (Throwable th2) {
            m126146e(th2);
        }
    }

    /* renamed from: d */
    public static void m126140d(Throwable th2) {
        m126137d(TAG, (String) null, th2);
    }

    /* renamed from: e */
    public static void m126146e(Throwable th2) {
        m126143e(TAG, (String) null, th2);
    }

    /* renamed from: i */
    public static void m126152i(Throwable th2) {
        m126149i(TAG, (String) null, th2);
    }

    /* renamed from: v */
    public static void m126158v(Throwable th2) {
        m126155v(TAG, (String) null, th2);
    }

    /* renamed from: w */
    public static void m126164w(Throwable th2) {
        m126161w(TAG, (String) null, th2);
    }

    /* renamed from: d */
    public static void m126138d(String str, Throwable th2) {
        m126137d(TAG, str, th2);
    }

    /* renamed from: e */
    public static void m126144e(String str, Throwable th2) {
        m126143e(TAG, str, th2);
    }

    /* renamed from: i */
    public static void m126150i(String str, Throwable th2) {
        m126149i(TAG, str, th2);
    }

    /* renamed from: v */
    public static void m126156v(String str, Throwable th2) {
        m126155v(TAG, str, th2);
    }

    /* renamed from: w */
    public static void m126162w(String str, Throwable th2) {
        m126161w(TAG, str, th2);
    }

    /* renamed from: d */
    public static void m126136d(String str) {
        m126137d(TAG, str, (Throwable) null);
    }

    /* renamed from: e */
    public static void m126142e(String str) {
        m126143e(TAG, str, (Throwable) null);
    }

    /* renamed from: i */
    public static void m126148i(String str) {
        m126149i(TAG, str, (Throwable) null);
    }

    /* renamed from: v */
    public static void m126154v(String str) {
        m126155v(TAG, str, (Throwable) null);
    }

    /* renamed from: w */
    public static void m126160w(String str) {
        m126161w(TAG, str, (Throwable) null);
    }

    /* renamed from: d */
    public static void m126137d(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(2, str, str2, th2);
        }
    }

    /* renamed from: e */
    public static void m126143e(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(5, str, str2, th2);
        }
    }

    /* renamed from: i */
    public static void m126149i(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(3, str, str2, th2);
        }
    }

    /* renamed from: v */
    public static void m126155v(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(1, str, str2, th2);
        }
    }

    /* renamed from: w */
    public static void m126161w(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(4, str, str2, th2);
        }
    }
}
