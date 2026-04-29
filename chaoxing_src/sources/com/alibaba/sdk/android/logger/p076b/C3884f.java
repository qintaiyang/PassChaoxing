package com.alibaba.sdk.android.logger.p076b;

import com.alibaba.sdk.android.logger.ILog;
import com.alibaba.sdk.android.logger.LogLevel;
import com.alibaba.sdk.android.logger.interceptor.InterceptorManager;

/* renamed from: com.alibaba.sdk.android.logger.b.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3884f implements ILog {

    /* renamed from: a */
    private String f7718a;

    /* renamed from: b */
    private InterceptorManager f7719b;

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: d */
    public void mo8449d(String str) {
        mo8450d(str);
    }

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: e */
    public void mo8451e(String str) {
        mo8453e(str);
    }

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: i */
    public void mo8454i(String str) {
        mo8455i(str);
    }

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: w */
    public void mo8456w(String str) {
        mo8458w(str);
    }

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: d */
    public void mo8450d(Object... objArr) {
        this.f7719b.m8476a(LogLevel.DEBUG, this.f7718a, objArr);
    }

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: e */
    public void mo8452e(String str, Throwable th) {
        mo8453e(str, th);
    }

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: i */
    public void mo8455i(Object... objArr) {
        this.f7719b.m8476a(LogLevel.INFO, this.f7718a, objArr);
    }

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: w */
    public void mo8457w(String str, Throwable th) {
        mo8458w(str, th);
    }

    public C3884f(String str, InterceptorManager interceptorManager) {
        this.f7718a = str;
        this.f7719b = interceptorManager;
    }

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: e */
    public void mo8453e(Object... objArr) {
        this.f7719b.m8476a(LogLevel.ERROR, this.f7718a, objArr);
    }

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: w */
    public void mo8458w(Object... objArr) {
        this.f7719b.m8476a(LogLevel.WARN, this.f7718a, objArr);
    }
}
