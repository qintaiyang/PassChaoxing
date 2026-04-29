package com.toofifi.mobile.component.net;

import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.component.net.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC30528a implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f116275a;

    /* renamed from: a */
    final /* synthetic */ C30529b f116276a;

    /* renamed from: a */
    final /* synthetic */ String f116277a;

    /* renamed from: a */
    final /* synthetic */ int[] f116278a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30528a(C30529b c30529b, int[] iArr, String str, int i11) {
        this.f116276a = c30529b;
        this.f116278a = iArr;
        this.f116277a = str;
        this.f116275a = i11;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Log.e("ClientCmdTcpThreadMgr", "createThreadToOpenClientSocket() before call openClientSocket(),connect_count=1");
        this.f116278a[0] = C30529b.m123829b(this.f116276a, this.f116277a, this.f116275a);
        Log.e("ClientCmdTcpThreadMgr", "createThreadToOpenClientSocket() after call openClientSocket() callCode[0]=" + this.f116278a[0] + ",connect_count=1");
        synchronized (this.f116276a.f116286f) {
            try {
                this.f116276a.f116286f.notifyAll();
            } catch (Throwable th2) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
