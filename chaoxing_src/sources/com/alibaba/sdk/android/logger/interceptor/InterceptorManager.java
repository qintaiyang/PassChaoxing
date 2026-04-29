package com.alibaba.sdk.android.logger.interceptor;

import com.alibaba.sdk.android.logger.LogLevel;
import java.util.ArrayList;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class InterceptorManager {

    /* renamed from: a */
    private ArrayList<ILogInterceptor> f9451a = new ArrayList<>();

    /* renamed from: b */
    private ArrayList<InterfaceC4415c> f9452b = new ArrayList<>();

    /* renamed from: c */
    private C4413a f9453c;

    /* renamed from: d */
    private C4414b f9454d;

    /* renamed from: a */
    public InterceptorManager m11757a() {
        InterceptorManager interceptorManager = new InterceptorManager(this.f9453c, this.f9454d);
        interceptorManager.f9451a.addAll(this.f9451a);
        interceptorManager.f9452b.addAll(this.f9452b);
        return interceptorManager;
    }

    /* renamed from: a */
    public void m11758a(LogLevel logLevel, String str, Object[] objArr) {
        toNextLogInterceptor(-1, logLevel, str, objArr);
    }

    public void toNextLogInterceptor(int i11, LogLevel logLevel, String str, Object[] objArr) {
        int i12 = i11 + 1;
        if (i12 >= this.f9451a.size()) {
            this.f9453c.handle(this, i12, logLevel, str, objArr);
        } else {
            this.f9451a.get(i12).handle(this, i12, logLevel, str, objArr);
        }
    }

    public void toNextLoggerInterceptor(int i11, LogLevel logLevel, String str, String str2) {
        int i12 = i11 + 1;
        if (i12 >= this.f9452b.size()) {
            this.f9454d.mo11744a(this, i12, logLevel, str, str2);
        } else {
            this.f9452b.get(i12).mo11744a(this, i12, logLevel, str, str2);
        }
    }

    public InterceptorManager(C4413a c4413a, C4414b c4414b) {
        this.f9453c = c4413a;
        this.f9454d = c4414b;
    }

    /* renamed from: a */
    public void m11759a(ILogInterceptor iLogInterceptor) {
        this.f9451a.add(iLogInterceptor);
    }

    /* renamed from: a */
    public void m11760a(InterfaceC4415c interfaceC4415c) {
        this.f9452b.add(interfaceC4415c);
    }
}
