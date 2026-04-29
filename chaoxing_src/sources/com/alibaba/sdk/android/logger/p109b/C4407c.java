package com.alibaba.sdk.android.logger.p109b;

import com.alibaba.sdk.android.logger.LogLevel;
import com.alibaba.sdk.android.logger.interceptor.ILogInterceptor;
import com.alibaba.sdk.android.logger.interceptor.InterceptorManager;

/* renamed from: com.alibaba.sdk.android.logger.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4407c implements ILogInterceptor {

    /* renamed from: a */
    private C4409e f9439a;

    @Override // com.alibaba.sdk.android.logger.interceptor.ILogInterceptor
    public void handle(InterceptorManager interceptorManager, int i11, LogLevel logLevel, String str, Object[] objArr) {
        if (this.f9439a.m11750a(logLevel)) {
            interceptorManager.toNextLogInterceptor(i11, logLevel, str, objArr);
        }
    }

    public C4407c(C4409e c4409e) {
        this.f9439a = c4409e;
    }
}
