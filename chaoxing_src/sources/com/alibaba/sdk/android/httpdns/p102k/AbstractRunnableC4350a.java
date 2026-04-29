package com.alibaba.sdk.android.httpdns.p102k;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.alibaba.sdk.android.httpdns.k.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractRunnableC4350a<T> implements Runnable {

    /* renamed from: a */
    private final InterfaceC4358i<T> f9227a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: a */
    public abstract T mo11541a();

    public AbstractRunnableC4350a(InterfaceC4358i<T> interfaceC4358i) {
        this.f9227a = interfaceC4358i;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            T tMo11541a = mo11541a();
            InterfaceC4358i<T> interfaceC4358i = this.f9227a;
            if (interfaceC4358i != null) {
                interfaceC4358i.mo11501a((InterfaceC4358i<T>) tMo11541a);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            InterfaceC4358i<T> interfaceC4358i2 = this.f9227a;
            if (interfaceC4358i2 != null) {
                interfaceC4358i2.mo11502a(th2);
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
