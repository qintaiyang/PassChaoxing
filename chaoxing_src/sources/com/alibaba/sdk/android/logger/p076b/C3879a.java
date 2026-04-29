package com.alibaba.sdk.android.logger.p076b;

import com.alibaba.sdk.android.logger.LogLevel;
import com.alibaba.sdk.android.logger.interceptor.InterceptorManager;
import com.alibaba.sdk.android.logger.interceptor.InterfaceC3889c;

/* renamed from: com.alibaba.sdk.android.logger.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3879a implements InterfaceC3889c {
    /* renamed from: a */
    private String m8461a() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        for (int i9 = 1; i9 < stackTrace.length; i9++) {
            if (!stackTrace[i9].getClassName().startsWith("com.alibaba.sdk.android.logger")) {
                return "(" + stackTrace[i9].getFileName() + ":" + stackTrace[i9].getLineNumber() + ")";
            }
        }
        return "";
    }

    @Override // com.alibaba.sdk.android.logger.interceptor.InterfaceC3889c
    /* renamed from: a */
    public void mo8462a(InterceptorManager interceptorManager, int i9, LogLevel logLevel, String str, String str2) {
        interceptorManager.toNextLoggerInterceptor(i9, logLevel, str, str2 + m8461a());
    }
}
