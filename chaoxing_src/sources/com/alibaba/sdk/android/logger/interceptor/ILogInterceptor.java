package com.alibaba.sdk.android.logger.interceptor;

import com.alibaba.sdk.android.logger.LogLevel;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface ILogInterceptor {
    void handle(InterceptorManager interceptorManager, int i11, LogLevel logLevel, String str, Object[] objArr);
}
