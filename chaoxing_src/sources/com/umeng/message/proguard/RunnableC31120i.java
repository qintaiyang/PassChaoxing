package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.common.UPLog;
import java.io.File;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31120i implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ LinkedList f119964a;

    /* renamed from: b */
    public final /* synthetic */ C31131j f119965b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31120i(C31131j c31131j, LinkedList linkedList) {
        this.f119965b = c31131j;
        this.f119964a = linkedList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f119965b.f119987c = null;
        File file = new File(AbstractC31313z5.m126914a().getFilesDir(), "umeng_push_notify");
        if (!this.f119964a.isEmpty()) {
            AbstractC31223r3.m126808a(this.f119964a, file);
            UPLog.m126627i("Pop", "save", this.f119964a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } else {
            if (file.exists()) {
                file.delete();
                UPLog.m126627i("Pop", "clear");
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
