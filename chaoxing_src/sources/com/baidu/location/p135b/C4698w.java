package com.baidu.location.p135b;

import java.util.concurrent.ExecutorService;

/* renamed from: com.baidu.location.b.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4698w {

    /* renamed from: a */
    private ExecutorService f11093a;

    /* renamed from: b */
    private ExecutorService f11094b;

    /* renamed from: com.baidu.location.b.w$a */
    public static class a {

        /* renamed from: a */
        private static C4698w f11095a = new C4698w();
    }

    private C4698w() {
        this.f11093a = null;
        this.f11094b = null;
    }

    /* renamed from: b */
    public synchronized ExecutorService m13170b() {
        return this.f11093a;
    }

    /* renamed from: c */
    public synchronized ExecutorService m13171c() {
        return this.f11094b;
    }

    /* renamed from: d */
    public void m13172d() {
        ExecutorService executorService = this.f11093a;
        if (executorService != null) {
            executorService.shutdown();
        }
        ExecutorService executorService2 = this.f11094b;
        if (executorService2 != null) {
            executorService2.shutdown();
        }
    }

    /* renamed from: a */
    public static C4698w m13169a() {
        return a.f11095a;
    }
}
