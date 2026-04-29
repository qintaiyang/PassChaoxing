package com.baidu.lbsapi.auth;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

@NBSInstrumented
/* renamed from: com.baidu.lbsapi.auth.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class RunnableC4117f implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f8593a;

    /* renamed from: b */
    final /* synthetic */ int f8594b;

    /* renamed from: c */
    final /* synthetic */ String f8595c;

    /* renamed from: d */
    final /* synthetic */ String f8596d;

    /* renamed from: e */
    final /* synthetic */ C4116e f8597e;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC4117f(C4116e c4116e, String str, int i9, String str2, String str3) {
        this.f8597e = c4116e;
        this.f8593a = str;
        this.f8594b = i9;
        this.f8595c = str2;
        this.f8596d = str3;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        C4113b.m9427a("postWithHttps start Thread id = " + String.valueOf(Thread.currentThread().getId()));
        this.f8597e.m9444a(new C4120i(this.f8597e.f8590a).m9462a(this.f8597e.f8591b, this.f8593a, this.f8594b, this.f8595c, this.f8596d));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
