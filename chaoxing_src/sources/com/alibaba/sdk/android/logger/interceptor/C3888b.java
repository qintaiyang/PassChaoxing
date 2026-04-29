package com.alibaba.sdk.android.logger.interceptor;

import com.alibaba.sdk.android.logger.ILogger;
import com.alibaba.sdk.android.logger.LogLevel;

/* renamed from: com.alibaba.sdk.android.logger.interceptor.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3888b implements InterfaceC3889c {

    /* renamed from: a */
    private ILogger f7731a;

    @Override // com.alibaba.sdk.android.logger.interceptor.InterfaceC3889c
    /* renamed from: a */
    public void mo8462a(InterceptorManager interceptorManager, int i9, LogLevel logLevel, String str, String str2) {
        this.f7731a.print(logLevel, str, str2);
    }

    public C3888b(ILogger iLogger) {
        this.f7731a = iLogger;
    }
}
