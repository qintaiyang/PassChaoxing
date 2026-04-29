package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.common.UPLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.am */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31014am implements Runnable {

    /* renamed from: a */
    public AbstractServiceC31016ao f119739a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31014am(AbstractServiceC31016ao abstractServiceC31016ao) {
        this.f119739a = abstractServiceC31016ao;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        while (true) {
            try {
                C31015an c31015anAccess$200 = AbstractServiceC31016ao.access$200(this.f119739a);
                if (c31015anAccess$200 != null) {
                    UPLog.m126627i("BaseSvc", this.f119739a.mSimpleName, "onHandleWork");
                    this.f119739a.onHandleWork(c31015anAccess$200.f119740a);
                    try {
                        c31015anAccess$200.f119742c.stopSelf(c31015anAccess$200.f119741b);
                    } catch (Throwable th2) {
                        UPLog.m126625e("BaseSvc", th2);
                    }
                }
            } catch (Throwable th3) {
                UPLog.m126625e("BaseSvc", th3);
            }
            try {
                break;
            } catch (Throwable th4) {
                UPLog.m126625e("BaseSvc", th4);
            }
        }
        AbstractServiceC31016ao.access$300(this.f119739a);
        this.f119739a = null;
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
