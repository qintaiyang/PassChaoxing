package com.alibaba.sdk.android.logger.p109b;

import com.alibaba.sdk.android.logger.LogLevel;
import com.alibaba.sdk.android.logger.interceptor.InterceptorManager;
import com.alibaba.sdk.android.logger.interceptor.InterfaceC4415c;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: com.alibaba.sdk.android.logger.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4405a implements InterfaceC4415c {
    /* renamed from: a */
    private String m11743a() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        for (int i11 = 1; i11 < stackTrace.length; i11++) {
            if (!stackTrace[i11].getClassName().startsWith("com.alibaba.sdk.android.logger")) {
                return "(" + stackTrace[i11].getFileName() + Constants.COLON_SEPARATOR + stackTrace[i11].getLineNumber() + ")";
            }
        }
        return "";
    }

    @Override // com.alibaba.sdk.android.logger.interceptor.InterfaceC4415c
    /* renamed from: a */
    public void mo11744a(InterceptorManager interceptorManager, int i11, LogLevel logLevel, String str, String str2) {
        interceptorManager.toNextLoggerInterceptor(i11, logLevel, str, str2 + m11743a());
    }
}
