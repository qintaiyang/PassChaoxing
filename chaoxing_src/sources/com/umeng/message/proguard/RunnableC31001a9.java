package com.umeng.message.proguard;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.a9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31001a9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ File f119710a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31001a9(File file) {
        this.f119710a = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        File file = this.f119710a;
        if (file != null && file.exists() && this.f119710a.canWrite() && this.f119710a.isDirectory()) {
            for (File file2 : this.f119710a.listFiles()) {
                if (!file2.isDirectory()) {
                    file2.delete();
                }
            }
            this.f119710a.delete();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
