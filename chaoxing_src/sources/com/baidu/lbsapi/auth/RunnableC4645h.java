package com.baidu.lbsapi.auth;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

@NBSInstrumented
/* renamed from: com.baidu.lbsapi.auth.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class RunnableC4645h implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f10328a;

    /* renamed from: b */
    final /* synthetic */ int f10329b;

    /* renamed from: c */
    final /* synthetic */ String f10330c;

    /* renamed from: d */
    final /* synthetic */ String f10331d;

    /* renamed from: e */
    final /* synthetic */ C4644g f10332e;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC4645h(C4644g c4644g, String str, int i11, String str2, String str3) {
        this.f10332e = c4644g;
        this.f10328a = str;
        this.f10329b = i11;
        this.f10330c = str2;
        this.f10331d = str3;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        C4644g c4644g = this.f10332e;
        c4644g.m12733a(c4644g.f10326b, this.f10328a, this.f10329b, this.f10330c, this.f10331d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
