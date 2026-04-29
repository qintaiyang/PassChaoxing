package com.alibaba.sdk.android.logger.p076b;

import com.alibaba.sdk.android.logger.LogLevel;
import com.alibaba.sdk.android.logger.interceptor.ILogInterceptor;
import com.alibaba.sdk.android.logger.interceptor.InterceptorManager;

/* renamed from: com.alibaba.sdk.android.logger.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3881c implements ILogInterceptor {

    /* renamed from: a */
    private C3883e f7712a;

    @Override // com.alibaba.sdk.android.logger.interceptor.ILogInterceptor
    public void handle(InterceptorManager interceptorManager, int i9, LogLevel logLevel, String str, Object[] objArr) {
        if (this.f7712a.m8468a(logLevel)) {
            interceptorManager.toNextLogInterceptor(i9, logLevel, str, objArr);
        }
    }

    public C3881c(C3883e c3883e) {
        this.f7712a = c3883e;
    }
}
