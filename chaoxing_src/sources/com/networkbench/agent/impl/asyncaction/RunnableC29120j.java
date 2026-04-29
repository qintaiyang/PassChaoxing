package com.networkbench.agent.impl.asyncaction;

import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.asyncaction.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC29120j implements Runnable {

    /* renamed from: a */
    private static final InterfaceC29242e f109808a = C29243f.m117462a();

    /* renamed from: b */
    private Runnable f109809b;

    /* renamed from: c */
    private NBSRunnableHandler f109810c;

    @Override // java.lang.Runnable
    public void run() {
        f109808a.mo117454a("NBSRunnableWrapper runable run");
        this.f109810c.preMethod();
        this.f109809b.run();
        this.f109810c.sufMethod();
    }

    public RunnableC29120j(Runnable runnable, NBSRunnableHandler nBSRunnableHandler) {
        this.f109809b = runnable;
        this.f109810c = nBSRunnableHandler;
    }
}
