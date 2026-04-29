package com.toofifi.mobile.component.net;

import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.component.net.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC30530c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f116299a;

    /* renamed from: a */
    final /* synthetic */ C30531d f116300a;

    /* renamed from: a */
    final /* synthetic */ String f116301a;

    /* renamed from: a */
    final /* synthetic */ int[] f116302a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30530c(C30531d c30531d, int[] iArr, String str, int i11) {
        this.f116300a = c30531d;
        this.f116302a = iArr;
        this.f116301a = str;
        this.f116299a = i11;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Log.e("heartbeat_tcp", "createThreadToOpenClientSocket() before call openClientSocket()");
        this.f116302a[0] = C30531d.m123843b(this.f116300a, this.f116301a, this.f116299a);
        Log.e("heartbeat_tcp", "createThreadToOpenClientSocket() after call openClientSocket() callCode[0]=" + this.f116302a[0]);
        synchronized (this.f116300a.f116310f) {
            try {
                this.f116300a.f116310f.notifyAll();
            } catch (Throwable th2) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
