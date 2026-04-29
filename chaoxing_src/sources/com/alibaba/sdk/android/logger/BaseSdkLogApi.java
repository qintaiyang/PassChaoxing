package com.alibaba.sdk.android.logger;

import com.alibaba.sdk.android.logger.interceptor.C4413a;
import com.alibaba.sdk.android.logger.interceptor.C4414b;
import com.alibaba.sdk.android.logger.interceptor.InterceptorManager;
import com.alibaba.sdk.android.logger.p108a.C4404a;
import com.alibaba.sdk.android.logger.p109b.C4405a;
import com.alibaba.sdk.android.logger.p109b.C4406b;
import com.alibaba.sdk.android.logger.p109b.C4407c;
import com.alibaba.sdk.android.logger.p109b.C4409e;
import com.alibaba.sdk.android.logger.p109b.C4410f;
import com.alibaba.sdk.android.logger.p109b.C4411g;
import com.alibaba.sdk.android.logger.p109b.C4412h;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BaseSdkLogApi {

    /* renamed from: a */
    private C4411g f9429a;

    /* renamed from: d */
    private InterceptorManager f9432d;

    /* renamed from: c */
    private C4404a f9431c = new C4404a();

    /* renamed from: e */
    private C4406b f9433e = new C4406b();

    /* renamed from: b */
    private C4409e f9430b = new C4409e(this.f9433e);

    public void addILogger(ILogger iLogger) {
        this.f9430b.m11751b(iLogger);
    }

    public <T> void addObjectFormat(Class<T> cls, IObjectLogFormat<T> iObjectLogFormat) {
        this.f9431c.m11742a(cls, iObjectLogFormat);
    }

    public void enable(boolean z11) {
        this.f9433e.m11746a(z11);
    }

    public LogBuilder getLogBuilder(Object obj) {
        return new LogBuilder(this.f9432d, obj, this.f9429a);
    }

    public ILog getLogger(Object obj) {
        return new C4410f(this.f9429a.m11753a(obj), this.f9432d);
    }

    public void removeILogger(ILogger iLogger) {
        this.f9430b.m11752c(iLogger);
    }

    public void setILogger(ILogger iLogger) {
        this.f9430b.m11749a(iLogger);
    }

    public void setLevel(LogLevel logLevel) {
        this.f9433e.m11745a(logLevel);
    }

    public BaseSdkLogApi(String str, boolean z11) {
        this.f9429a = new C4411g(str);
        InterceptorManager interceptorManager = new InterceptorManager(new C4413a(new C4412h(this.f9431c)), new C4414b(this.f9430b));
        this.f9432d = interceptorManager;
        interceptorManager.m11759a(new C4407c(this.f9430b));
        if (z11) {
            this.f9433e.m11745a(LogLevel.DEBUG);
            this.f9432d.m11760a(new C4405a());
        }
    }
}
