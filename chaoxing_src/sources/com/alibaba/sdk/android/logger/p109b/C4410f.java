package com.alibaba.sdk.android.logger.p109b;

import com.alibaba.sdk.android.logger.ILog;
import com.alibaba.sdk.android.logger.LogLevel;
import com.alibaba.sdk.android.logger.interceptor.InterceptorManager;

/* renamed from: com.alibaba.sdk.android.logger.b.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4410f implements ILog {

    /* renamed from: a */
    private String f9445a;

    /* renamed from: b */
    private InterceptorManager f9446b;

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: d */
    public void mo11731d(String str) {
        mo11732d(str);
    }

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: e */
    public void mo11733e(String str) {
        mo11735e(str);
    }

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: i */
    public void mo11736i(String str) {
        mo11737i(str);
    }

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: w */
    public void mo11738w(String str) {
        mo11740w(str);
    }

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: d */
    public void mo11732d(Object... objArr) {
        this.f9446b.m11758a(LogLevel.DEBUG, this.f9445a, objArr);
    }

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: e */
    public void mo11734e(String str, Throwable th2) {
        mo11735e(str, th2);
    }

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: i */
    public void mo11737i(Object... objArr) {
        this.f9446b.m11758a(LogLevel.INFO, this.f9445a, objArr);
    }

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: w */
    public void mo11739w(String str, Throwable th2) {
        mo11740w(str, th2);
    }

    public C4410f(String str, InterceptorManager interceptorManager) {
        this.f9445a = str;
        this.f9446b = interceptorManager;
    }

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: e */
    public void mo11735e(Object... objArr) {
        this.f9446b.m11758a(LogLevel.ERROR, this.f9445a, objArr);
    }

    @Override // com.alibaba.sdk.android.logger.ILog
    /* renamed from: w */
    public void mo11740w(Object... objArr) {
        this.f9446b.m11758a(LogLevel.WARN, this.f9445a, objArr);
    }
}
