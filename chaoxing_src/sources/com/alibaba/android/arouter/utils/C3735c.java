package com.alibaba.android.arouter.utils;

import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.facade.template.ILogger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.android.arouter.utils.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3735c implements ILogger {

    /* renamed from: b */
    public static boolean f7406b;

    /* renamed from: c */
    public static boolean f7407c;

    /* renamed from: d */
    public static boolean f7408d;

    /* renamed from: a */
    public String f7409a;

    public C3735c() {
        this.f7409a = C3734b.f7393a;
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public void error(String str, String str2) {
        if (f7406b) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            Log.e(str, str2 + m9728a(stackTraceElement));
        }
    }

    /* renamed from: a */
    public static String m9728a(StackTraceElement stackTraceElement) {
        if (!f7407c) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder("[");
        String name = Thread.currentThread().getName();
        String fileName = stackTraceElement.getFileName();
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        long id2 = Thread.currentThread().getId();
        int lineNumber = stackTraceElement.getLineNumber();
        sb2.append("ThreadId=");
        sb2.append(id2);
        sb2.append(" & ");
        sb2.append("ThreadName=");
        sb2.append(name);
        sb2.append(" & ");
        sb2.append("FileName=");
        sb2.append(fileName);
        sb2.append(" & ");
        sb2.append("ClassName=");
        sb2.append(className);
        sb2.append(" & ");
        sb2.append("MethodName=");
        sb2.append(methodName);
        sb2.append(" & ");
        sb2.append("LineNumber=");
        sb2.append(lineNumber);
        sb2.append(" ] ");
        return sb2.toString();
    }

    /* renamed from: b */
    public void m9729b(boolean z11) {
        f7408d = z11;
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public void debug(String str, String str2) {
        if (f7406b) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            Log.d(str, str2 + m9728a(stackTraceElement));
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public String getDefaultTag() {
        return this.f7409a;
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public void info(String str, String str2) {
        if (f7406b) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            Log.i(str, str2 + m9728a(stackTraceElement));
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public boolean isMonitorMode() {
        return f7408d;
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public void monitor(String str) {
        if (f7406b && isMonitorMode()) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            Log.d(this.f7409a + "::monitor", str + m9728a(stackTraceElement));
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public void showLog(boolean z11) {
        f7406b = z11;
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public void showStackTrace(boolean z11) {
        f7407c = z11;
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public void warning(String str, String str2) {
        if (f7406b) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            Log.w(str, str2 + m9728a(stackTraceElement));
        }
    }

    public C3735c(String str) {
        this.f7409a = str;
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public void error(String str, String str2, Throwable th2) {
        if (f7406b) {
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            Log.e(str, str2, th2);
        }
    }
}
