package com.taobao.accs.net;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.data.Message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.net.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30236w implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Message f115045a;

    /* renamed from: b */
    final /* synthetic */ boolean f115046b;

    /* renamed from: c */
    final /* synthetic */ C30235v f115047c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30236w(C30235v c30235v, Message message, boolean z11) {
        this.f115047c = c30235v;
        this.f115045a = message;
        this.f115046b = z11;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        synchronized (this.f115047c.f115035u) {
            try {
                this.f115047c.m122423a(this.f115045a);
                if (this.f115047c.f115035u.size() == 0) {
                    this.f115047c.f115035u.add(this.f115045a);
                } else {
                    Message message = (Message) this.f115047c.f115035u.getFirst();
                    if (this.f115045a.getType() != 1 && this.f115045a.getType() != 0) {
                        if (this.f115045a.getType() == 2 && message.getType() == 2) {
                            if (!message.force && this.f115045a.force) {
                                this.f115047c.f115035u.removeFirst();
                                this.f115047c.f115035u.addFirst(this.f115045a);
                            }
                        } else {
                            this.f115047c.f115035u.addLast(this.f115045a);
                        }
                    } else {
                        this.f115047c.f115035u.addLast(this.f115045a);
                        if (message.getType() == 2) {
                            this.f115047c.f115035u.removeFirst();
                        }
                    }
                }
                if (this.f115046b || this.f115047c.f115034t == 3) {
                    try {
                        this.f115047c.f115035u.notifyAll();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            } catch (Throwable th2) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
