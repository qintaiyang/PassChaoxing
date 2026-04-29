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
public class ULog {
    public static boolean DEBUG = false;
    private static final int LEVEL_DEBUG = 2;
    private static final int LEVEL_ERROR = 5;
    private static final int LEVEL_INFO = 3;
    private static final int LEVEL_VERBOSE = 1;
    private static final int LEVEL_WARN = 4;
    private static int LOG_MAXLENGTH = 2000;
    private static String TAG = "ULog";

    /* renamed from: d */
    public static void m126171d(Locale locale, String str, Object... objArr) {
        try {
            m126167d(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m126176e(th2);
        }
    }

    /* renamed from: e */
    public static void m126177e(Locale locale, String str, Object... objArr) {
        try {
            m126173e(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m126176e(th2);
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
    public static void m126183i(Locale locale, String str, Object... objArr) {
        try {
            m126179i(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m126176e(th2);
        }
    }

    /* renamed from: v */
    public static void m126189v(Locale locale, String str, Object... objArr) {
        try {
            m126185v(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m126176e(th2);
        }
    }

    /* renamed from: w */
    public static void m126195w(Locale locale, String str, Object... objArr) {
        try {
            m126191w(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th2) {
            m126176e(th2);
        }
    }

    private ULog() {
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
    public static void m126169d(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains(C34306j.f129810a)) {
                m126167d(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                if (objArr != null) {
                    str2 = (String) objArr[0];
                }
                m126167d(str, str2, (Throwable) null);
            }
        } catch (Throwable th2) {
            m126176e(th2);
        }
    }

    /* renamed from: e */
    public static void m126175e(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains(C34306j.f129810a)) {
                m126173e(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                if (objArr != null) {
                    str2 = (String) objArr[0];
                }
                m126173e(str, str2, (Throwable) null);
            }
        } catch (Throwable th2) {
            m126176e(th2);
        }
    }

    /* renamed from: i */
    public static void m126181i(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains(C34306j.f129810a)) {
                m126179i(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                if (objArr != null) {
                    str2 = (String) objArr[0];
                }
                m126179i(str, str2, (Throwable) null);
            }
        } catch (Throwable th2) {
            m126176e(th2);
        }
    }

    /* renamed from: v */
    public static void m126187v(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains(C34306j.f129810a)) {
                m126185v(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                if (objArr != null) {
                    str2 = (String) objArr[0];
                }
                m126185v(str, str2, (Throwable) null);
            }
        } catch (Throwable th2) {
            m126176e(th2);
        }
    }

    /* renamed from: w */
    public static void m126193w(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains(C34306j.f129810a)) {
                m126191w(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                if (objArr != null) {
                    str2 = (String) objArr[0];
                }
                m126191w(str, str2, (Throwable) null);
            }
        } catch (Throwable th2) {
            m126176e(th2);
        }
    }

    /* renamed from: d */
    public static void m126170d(Throwable th2) {
        m126167d(TAG, (String) null, th2);
    }

    /* renamed from: e */
    public static void m126176e(Throwable th2) {
        m126173e(TAG, (String) null, th2);
    }

    /* renamed from: i */
    public static void m126182i(Throwable th2) {
        m126179i(TAG, (String) null, th2);
    }

    /* renamed from: v */
    public static void m126188v(Throwable th2) {
        m126185v(TAG, (String) null, th2);
    }

    /* renamed from: w */
    public static void m126194w(Throwable th2) {
        m126191w(TAG, (String) null, th2);
    }

    /* renamed from: d */
    public static void m126168d(String str, Throwable th2) {
        m126167d(TAG, str, th2);
    }

    /* renamed from: e */
    public static void m126174e(String str, Throwable th2) {
        m126173e(TAG, str, th2);
    }

    /* renamed from: i */
    public static void m126180i(String str, Throwable th2) {
        m126179i(TAG, str, th2);
    }

    /* renamed from: v */
    public static void m126186v(String str, Throwable th2) {
        m126185v(TAG, str, th2);
    }

    /* renamed from: w */
    public static void m126192w(String str, Throwable th2) {
        m126191w(TAG, str, th2);
    }

    /* renamed from: d */
    public static void m126166d(String str) {
        m126167d(TAG, str, (Throwable) null);
    }

    /* renamed from: e */
    public static void m126172e(String str) {
        m126173e(TAG, str, (Throwable) null);
    }

    /* renamed from: i */
    public static void m126178i(String str) {
        m126179i(TAG, str, (Throwable) null);
    }

    /* renamed from: v */
    public static void m126184v(String str) {
        m126185v(TAG, str, (Throwable) null);
    }

    /* renamed from: w */
    public static void m126190w(String str) {
        m126191w(TAG, str, (Throwable) null);
    }

    /* renamed from: d */
    public static void m126167d(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(2, str, str2, th2);
        }
    }

    /* renamed from: e */
    public static void m126173e(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(5, str, str2, th2);
        }
    }

    /* renamed from: i */
    public static void m126179i(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(3, str, str2, th2);
        }
    }

    /* renamed from: v */
    public static void m126185v(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(1, str, str2, th2);
        }
    }

    /* renamed from: w */
    public static void m126191w(String str, String str2, Throwable th2) {
        if (DEBUG) {
            print(4, str, str2, th2);
        }
    }
}
