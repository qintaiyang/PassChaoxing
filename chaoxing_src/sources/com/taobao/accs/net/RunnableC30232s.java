package com.taobao.accs.net;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.data.Message;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.C30256k;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.net.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30232s implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f115007a;

    /* renamed from: b */
    final /* synthetic */ boolean f115008b;

    /* renamed from: c */
    final /* synthetic */ int f115009c;

    /* renamed from: d */
    final /* synthetic */ C30224k f115010d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30232s(C30224k c30224k, int i11, boolean z11, int i12) {
        this.f115010d = c30224k;
        this.f115007a = i11;
        this.f115008b = z11;
        this.f115009c = i12;
    }

    @Override // java.lang.Runnable
    public void run() {
        Message.C30195Id next;
        Message messageM122317b;
        NBSRunnableInstrumentation.preRunMethod(this);
        int i11 = this.f115007a;
        if (i11 > 0) {
            Message.C30195Id c30195Id = new Message.C30195Id(i11, "");
            Iterator<Message.C30195Id> it = this.f115010d.f114946e.m122323f().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next.equals(c30195Id)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next != null && (messageM122317b = this.f115010d.f114946e.m122317b(next.getDataId())) != null) {
                if (this.f115008b) {
                    if (!this.f115010d.m122374a(messageM122317b, 2000)) {
                        this.f115010d.f114946e.m122311a(messageM122317b, this.f115009c);
                    }
                    if (messageM122317b.getNetPermanceMonitor() != null) {
                        C30256k.m122537a("accs", BaseMonitor.COUNT_POINT_RESEND, "total_tnet", 0.0d);
                    }
                } else {
                    this.f115010d.f114946e.m122311a(messageM122317b, this.f115009c);
                }
            }
        }
        int i12 = this.f115007a;
        if (i12 < 0 && this.f115008b) {
            this.f115010d.m122378b(i12);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
