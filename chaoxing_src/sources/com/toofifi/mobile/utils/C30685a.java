package com.toofifi.mobile.utils;

import android.content.Context;
import android.util.Log;
import com.alibaba.android.arouter.utils.C3734b;
import com.xiaomi.mipush.sdk.Constants;
import io.noties.markwon.image.C34306j;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.utils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30685a {

    /* renamed from: a */
    public static final String f117340a = "WJ";

    /* renamed from: b */
    public static final String f117341b = "WJS";

    /* renamed from: c */
    public static final boolean f117342c = true;

    /* renamed from: d */
    public static final boolean f117343d;

    /* renamed from: e */
    public static final boolean f117344e = true;

    /* renamed from: f */
    public static final boolean f117345f;

    /* renamed from: g */
    public static Context f117346g = null;

    /* renamed from: h */
    public static final int f117347h = 4;

    /* renamed from: i */
    public static int f117348i;

    /* renamed from: j */
    public static Lock f117349j;

    /* renamed from: h */
    public static void m124438h(String str, Object... objArr) throws IOException {
        m124433c(6, str, objArr);
    }

    /* renamed from: k */
    public static void m124441k(String str, Object... objArr) throws IOException {
        m124433c(4, str, objArr);
    }

    /* renamed from: r */
    public static void m124448r(String str, Object... objArr) throws IOException {
        m124433c(2, str, objArr);
    }

    /* renamed from: t */
    public static void m124450t(String str, Object... objArr) throws IOException {
        m124433c(5, str, objArr);
    }

    static {
        Log.isLoggable(f117340a, 3);
        f117343d = true;
        f117345f = true;
        f117348i = 4;
        f117349j = new ReentrantLock();
    }

    /* renamed from: a */
    public static void m124431a(String str) throws IOException {
        m124443m(m124439i().getFilesDir().getAbsolutePath() + "/debug.log", str + "\n");
    }

    /* renamed from: b */
    public static void m124432b() throws IOException {
        if (f117345f) {
            String strM124451u = m124451u(2);
            if (f117343d) {
                m124446p(strM124451u);
            }
            m124442l(strM124451u + "\n");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006c A[Catch: all -> 0x0047, Exception -> 0x0049, TRY_LEAVE, TryCatch #0 {Exception -> 0x0049, blocks: (B:6:0x0021, B:9:0x002c, B:11:0x002f, B:19:0x0064, B:21:0x006c, B:16:0x004b, B:17:0x0053, B:18:0x0057), top: B:29:0x0021, outer: #1 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m124433c(int i11, String str, Object... objArr) throws IOException {
        StringBuilder sb2;
        StringBuilder sb3;
        if (f117345f) {
            f117348i = i11;
            String strM124444n = m124451u(3) + ">>>";
            try {
                try {
                } catch (Exception e11) {
                    e11.printStackTrace();
                    strM124444n = m124444n(e11);
                    sb2 = new StringBuilder();
                }
                if (str.indexOf(C34306j.f129810a) >= 0) {
                    sb3 = new StringBuilder();
                    sb3.append(strM124444n);
                    str = String.format(str, objArr);
                } else {
                    if (objArr != null && objArr.length > 0) {
                        sb3 = new StringBuilder();
                        sb3.append(str);
                        sb3.append(": ");
                        sb3.append(strM124444n);
                        sb3.append(objArr[0]);
                        strM124444n = sb3.toString();
                        if (f117343d) {
                            m124446p(strM124444n);
                        }
                        sb2 = new StringBuilder();
                        sb2.append(strM124444n);
                        sb2.append("\n");
                        m124442l(sb2.toString());
                    }
                    sb3 = new StringBuilder();
                    sb3.append(strM124444n);
                }
                sb3.append(str);
                strM124444n = sb3.toString();
                if (f117343d) {
                }
                sb2 = new StringBuilder();
                sb2.append(strM124444n);
                sb2.append("\n");
                m124442l(sb2.toString());
            } catch (Throwable th2) {
                m124442l(strM124444n + "\n");
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public static void m124434d(String str) throws IOException {
        if (f117345f) {
            String str2 = m124451u(2) + ">>>" + str;
            if (f117343d) {
                m124446p(str2);
            }
            m124442l(str2 + "\n");
        }
    }

    /* renamed from: f */
    public static void m124436f(String str, Object... objArr) throws IOException {
        String str2;
        StringBuilder sb2;
        if (f117345f) {
            String string = m124451u(2) + ">>>";
            try {
                try {
                    if (str.indexOf(C34306j.f129810a) < 0) {
                        sb2 = new StringBuilder();
                        sb2.append(str);
                        sb2.append(": ");
                        sb2.append(string);
                        sb2.append(objArr[0]);
                    } else {
                        sb2 = new StringBuilder();
                        sb2.append(string);
                        sb2.append(String.format(str, objArr));
                    }
                    string = sb2.toString();
                    if (f117343d) {
                        m124446p(string);
                    }
                    str2 = string + "\n";
                } catch (Exception e11) {
                    e11.printStackTrace();
                    str2 = m124444n(e11) + "\n";
                }
                m124442l(str2);
            } catch (Throwable th2) {
                m124442l(string + "\n");
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public static Context m124439i() {
        if (f117346g == null) {
            synchronized (C30685a.class) {
                if (f117346g == null) {
                    Log.e(f117340a, "LogS.SAVE=true");
                    try {
                        Class<?> cls = Class.forName("android.app.ActivityThread");
                        Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(cls, null);
                        f117346g = (Context) objInvoke.getClass().getMethod("getApplication", null).invoke(objInvoke, null);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
        return f117346g;
    }

    /* renamed from: l */
    public static void m124442l(String str) throws IOException {
        m124443m(m124439i().getFilesDir().getAbsolutePath() + "/log.txt", str);
    }

    /* renamed from: m */
    public static void m124443m(String str, String str2) throws IOException {
        String str3 = new SimpleDateFormat("yy-MM-dd HH:mm:ss:SSS ").format(new Date(System.currentTimeMillis()));
        try {
            FileWriter fileWriter = new FileWriter(str, true);
            fileWriter.write(str3 + str2);
            fileWriter.close();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: n */
    public static String m124444n(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        printWriter.flush();
        printWriter.close();
        return stringWriter.toString();
    }

    /* renamed from: o */
    public static void m124445o() throws IOException {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        for (int i11 = 0; i11 < stackTrace.length; i11++) {
            if (i11 == 0) {
                str = "--- print invoke list reverse order ---\n";
            } else {
                String className = stackTrace[i11].getClassName();
                int iLastIndexOf = className.lastIndexOf(C3734b.f7400h);
                str = "[" + className.substring(iLastIndexOf < 0 ? 0 : iLastIndexOf + 1) + Constants.COLON_SEPARATOR + stackTrace[i11].getMethodName() + Constants.COLON_SEPARATOR + stackTrace[i11].getLineNumber() + "]\n";
            }
            stringBuffer.append(str);
        }
        if (f117343d) {
            m124446p(stringBuffer.toString());
        }
        m124442l(stringBuffer.toString() + "\n");
    }

    /* renamed from: p */
    public static void m124446p(String str) {
        int i11 = f117348i;
        if (i11 == 2) {
            Log.v(f117340a, str);
        } else if (i11 == 3) {
            Log.d(f117340a, str);
        } else if (i11 == 4) {
            Log.i(f117340a, str);
        } else if (i11 != 5) {
            Log.e(f117340a, str);
        } else {
            Log.w(f117340a, str);
        }
        f117348i = 4;
    }

    /* renamed from: u */
    public static String m124451u(int i11) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[i11];
        return stackTraceElement.getMethodName() + "(" + stackTraceElement.getFileName() + Constants.COLON_SEPARATOR + stackTraceElement.getLineNumber() + ")";
    }

    /* renamed from: e */
    public static void m124435e(String str, String str2, Throwable th2) {
        Log.d(str, str2, th2);
    }

    /* renamed from: g */
    public static void m124437g(String str, String str2, Throwable th2) {
        Log.e(str, str2, th2);
    }

    /* renamed from: j */
    public static void m124440j(String str, String str2, Throwable th2) {
        Log.i(str, str2, th2);
    }

    /* renamed from: q */
    public static void m124447q(String str, String str2, Throwable th2) {
        Log.v(str, str2, th2);
    }

    /* renamed from: s */
    public static void m124449s(String str, String str2, Throwable th2) {
        Log.w(str, str2, th2);
    }
}
