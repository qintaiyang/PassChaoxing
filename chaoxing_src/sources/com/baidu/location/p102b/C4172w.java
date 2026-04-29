package com.baidu.location.p102b;

import java.util.concurrent.ExecutorService;

/* renamed from: com.baidu.location.b.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4172w {

    /* renamed from: a */
    private ExecutorService f9366a;

    /* renamed from: b */
    private ExecutorService f9367b;

    /* renamed from: com.baidu.location.b.w$a */
    public static class a {

        /* renamed from: a */
        private static C4172w f9368a = new C4172w();
    }

    private C4172w() {
        this.f9366a = null;
        this.f9367b = null;
    }

    /* renamed from: b */
    public synchronized ExecutorService m9889b() {
        return this.f9366a;
    }

    /* renamed from: c */
    public synchronized ExecutorService m9890c() {
        return this.f9367b;
    }

    /* renamed from: d */
    public void m9891d() {
        ExecutorService executorService = this.f9366a;
        if (executorService != null) {
            executorService.shutdown();
        }
        ExecutorService executorService2 = this.f9367b;
        if (executorService2 != null) {
            executorService2.shutdown();
        }
    }

    /* renamed from: a */
    public static C4172w m9888a() {
        return a.f9368a;
    }
}
