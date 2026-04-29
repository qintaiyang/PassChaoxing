package com.alibaba.sdk.android.logger.interceptor;

import com.alibaba.sdk.android.logger.ILogger;
import com.alibaba.sdk.android.logger.LogLevel;

/* renamed from: com.alibaba.sdk.android.logger.interceptor.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4414b implements InterfaceC4415c {

    /* renamed from: a */
    private ILogger f9458a;

    @Override // com.alibaba.sdk.android.logger.interceptor.InterfaceC4415c
    /* renamed from: a */
    public void mo11744a(InterceptorManager interceptorManager, int i11, LogLevel logLevel, String str, String str2) {
        this.f9458a.print(logLevel, str, str2);
    }

    public C4414b(ILogger iLogger) {
        this.f9458a = iLogger;
    }
}
