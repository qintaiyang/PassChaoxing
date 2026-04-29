package com.baidu.lbsapi.auth;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

@NBSInstrumented
/* renamed from: com.baidu.lbsapi.auth.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class RunnableC4119h implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f8601a;

    /* renamed from: b */
    final /* synthetic */ int f8602b;

    /* renamed from: c */
    final /* synthetic */ String f8603c;

    /* renamed from: d */
    final /* synthetic */ String f8604d;

    /* renamed from: e */
    final /* synthetic */ C4118g f8605e;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC4119h(C4118g c4118g, String str, int i9, String str2, String str3) {
        this.f8605e = c4118g;
        this.f8601a = str;
        this.f8602b = i9;
        this.f8603c = str2;
        this.f8604d = str3;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        C4118g c4118g = this.f8605e;
        c4118g.m9452a(c4118g.f8599b, this.f8601a, this.f8602b, this.f8603c, this.f8604d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
