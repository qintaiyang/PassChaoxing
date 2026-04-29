package com.baidu.lbsapi.auth;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

@NBSInstrumented
/* renamed from: com.baidu.lbsapi.auth.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class RunnableC4643f implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f10320a;

    /* renamed from: b */
    final /* synthetic */ int f10321b;

    /* renamed from: c */
    final /* synthetic */ String f10322c;

    /* renamed from: d */
    final /* synthetic */ String f10323d;

    /* renamed from: e */
    final /* synthetic */ C4642e f10324e;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC4643f(C4642e c4642e, String str, int i11, String str2, String str3) {
        this.f10324e = c4642e;
        this.f10320a = str;
        this.f10321b = i11;
        this.f10322c = str2;
        this.f10323d = str3;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        C4639b.m12708a("postWithHttps start Thread id = " + String.valueOf(Thread.currentThread().getId()));
        this.f10324e.m12725a(new C4646i(this.f10324e.f10317a).m12743a(this.f10324e.f10318b, this.f10320a, this.f10321b, this.f10322c, this.f10323d));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
