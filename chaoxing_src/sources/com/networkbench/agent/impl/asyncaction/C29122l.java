package com.networkbench.agent.impl.asyncaction;

import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.asyncaction.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29122l extends Thread {

    /* renamed from: a */
    private static final InterfaceC29242e f109813a = C29243f.m117462a();

    /* renamed from: b */
    private Thread f109814b;

    /* renamed from: c */
    private NBSRunnableHandler f109815c;

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        f109813a.mo117454a("NBSThreadWrapper thread run");
        this.f109815c.preMethod();
        super.run();
        this.f109814b.run();
        this.f109815c.sufMethod();
    }

    public C29122l(Thread thread, NBSRunnableHandler nBSRunnableHandler) {
        this.f109814b = thread;
        this.f109815c = nBSRunnableHandler;
    }
}
