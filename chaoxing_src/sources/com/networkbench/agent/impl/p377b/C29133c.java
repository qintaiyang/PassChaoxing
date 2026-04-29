package com.networkbench.agent.impl.p377b;

import android.os.HandlerThread;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29682ag;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29133c implements InterfaceC29136f {

    /* renamed from: d */
    private static InterfaceC29242e f109879d = C29243f.m117462a();

    /* renamed from: b */
    private HandlerThread f109881b;

    /* renamed from: c */
    private boolean f109882c = false;

    /* renamed from: a */
    private C29134d f109880a = new C29134d(m116952a(), C29682ag.m119660h());

    /* renamed from: a */
    public HandlerThread m116952a() {
        HandlerThread handlerThread;
        synchronized (C29133c.class) {
            try {
                if (this.f109881b == null) {
                    HandlerThread handlerThread2 = new HandlerThread("nbs_block_probe");
                    this.f109881b = handlerThread2;
                    handlerThread2.start();
                }
                handlerThread = this.f109881b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handlerThread;
    }

    @Override // com.networkbench.agent.impl.p377b.InterfaceC29136f
    /* renamed from: b */
    public void mo116954b() {
        this.f109880a.m116958a();
    }

    @Override // com.networkbench.agent.impl.p377b.InterfaceC29136f
    /* renamed from: c */
    public void mo116955c() {
        HandlerThread handlerThread = this.f109881b;
        if (handlerThread != null && handlerThread.isAlive()) {
            this.f109881b.quit();
        }
        this.f109882c = true;
    }

    @Override // com.networkbench.agent.impl.p377b.InterfaceC29136f
    /* renamed from: a */
    public void mo116953a(long j11) {
        if (this.f109882c) {
            return;
        }
        this.f109880a.m116958a();
        this.f109880a.m116959a(j11);
    }
}
