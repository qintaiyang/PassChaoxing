package com.alibaba.sdk.android.httpdns.p069k;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.alibaba.sdk.android.httpdns.k.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractRunnableC3824a<T> implements Runnable {

    /* renamed from: a */
    private final InterfaceC3832i<T> f7500a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: a */
    public abstract T mo8259a();

    public AbstractRunnableC3824a(InterfaceC3832i<T> interfaceC3832i) {
        this.f7500a = interfaceC3832i;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            T tMo8259a = mo8259a();
            InterfaceC3832i<T> interfaceC3832i = this.f7500a;
            if (interfaceC3832i != null) {
                interfaceC3832i.mo8219a((InterfaceC3832i<T>) tMo8259a);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            InterfaceC3832i<T> interfaceC3832i2 = this.f7500a;
            if (interfaceC3832i2 != null) {
                interfaceC3832i2.mo8220a(th);
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
