package com.umeng.p465ut.p466a.p469c;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.utils.C3734b;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ut.a.c.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31510e {

    /* renamed from: b */
    private static boolean f120941b;

    /* renamed from: c */
    private static boolean f120942c;

    /* renamed from: a */
    public static boolean m127266a() {
        return f120941b;
    }

    /* renamed from: b */
    public static void m127268b(String str, Object... objArr) {
        if (f120942c) {
            Log.d(m127270d(), m127263a(str, objArr));
        }
    }

    /* renamed from: a */
    public static void m127265a(String str, Object... objArr) {
        if (f120941b) {
            Log.d(m127270d(), m127263a(str, objArr));
        }
    }

    /* renamed from: c */
    public static void m127269c() {
        if (f120941b) {
            Log.d(m127270d(), m127263a((String) null, new Object[0]));
        }
    }

    /* renamed from: b */
    public static void m127267b(String str, Throwable th2, Object... objArr) {
        if (f120942c) {
            Log.e(m127270d(), m127263a(str, objArr), th2);
        }
    }

    /* renamed from: d */
    private static String m127270d() {
        String methodName;
        String strSubstring;
        StackTraceElement stackTraceElementM127261a = m127261a();
        if (stackTraceElementM127261a == null) {
            methodName = "";
            strSubstring = methodName;
        } else {
            String className = stackTraceElementM127261a.getClassName();
            if (TextUtils.isEmpty(className)) {
                strSubstring = "";
            } else {
                strSubstring = className.substring(className.lastIndexOf(46) + 1);
            }
            methodName = stackTraceElementM127261a.getMethodName();
        }
        return "Utdid." + strSubstring + C3734b.f7400h + methodName + C3734b.f7400h + String.valueOf(Process.myPid()) + C3734b.f7400h + (Thread.currentThread().getId() + "");
    }

    /* renamed from: a */
    public static void m127264a(String str, Throwable th2, Object... objArr) {
        if (f120941b) {
            Log.e(m127270d(), m127263a(str, objArr), th2);
        }
    }

    /* renamed from: a */
    private static String m127262a(Object obj, Object obj2) {
        if (obj == null) {
            obj = "";
        }
        if (obj2 == null) {
            obj2 = "";
        }
        return String.format("%s:%s", obj, obj2);
    }

    /* renamed from: a */
    private static String m127263a(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        if (str == null) {
            str = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        int i11 = 0;
        sb2.append(String.format("[%s] ", str));
        if (objArr != null) {
            int length = objArr.length;
            while (true) {
                int i12 = i11 + 1;
                if (i12 >= objArr.length) {
                    break;
                }
                sb2.append(m127262a(objArr[i11], objArr[i12]));
                if (i12 < length - 1) {
                    sb2.append(",");
                }
                i11 += 2;
            }
            if (i11 == objArr.length - 1) {
                sb2.append(objArr[i11]);
            }
        }
        return sb2.toString();
    }

    /* renamed from: a */
    private static StackTraceElement m127261a() {
        try {
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                if (!stackTraceElement.isNativeMethod() && !stackTraceElement.getClassName().equals(Thread.class.getName()) && !stackTraceElement.getClassName().equals(C31510e.class.getName())) {
                    return stackTraceElement;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
