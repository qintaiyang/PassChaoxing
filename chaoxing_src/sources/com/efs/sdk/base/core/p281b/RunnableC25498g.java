package com.efs.sdk.base.core.p281b;

import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.http.HttpResponse;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.efs.sdk.base.core.b.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class RunnableC25498g implements Runnable {

    /* renamed from: a */
    private LogDto f97130a;

    /* renamed from: b */
    private InterfaceC25495d f97131b;

    /* renamed from: c */
    private String f97132c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC25498g(LogDto logDto, InterfaceC25495d interfaceC25495d, String str) {
        this.f97130a = logDto;
        this.f97131b = interfaceC25495d;
        this.f97132c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HttpResponse httpResponse;
        int httpCode;
        InterfaceC25495d interfaceC25495d;
        NBSRunnableInstrumentation.preRunMethod(this);
        LogDto logDto = this.f97130a;
        if (logDto != null && (interfaceC25495d = this.f97131b) != null) {
            httpResponse = interfaceC25495d.mo104258a(logDto, true);
        } else {
            httpResponse = new HttpResponse();
        }
        HandlerC25496e handlerC25496eM104268a = HandlerC25496e.m104268a();
        String str = this.f97132c;
        if (httpResponse.succ) {
            httpCode = 0;
        } else {
            httpCode = httpResponse.getHttpCode();
        }
        handlerC25496eM104268a.m104270b(str, httpCode);
        this.f97132c = null;
        this.f97131b = null;
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
