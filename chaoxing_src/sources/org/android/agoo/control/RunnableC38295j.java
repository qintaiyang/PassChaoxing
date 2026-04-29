package org.android.agoo.control;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.client.C30191a;
import org.android.agoo.message.MessageService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: org.android.agoo.control.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class RunnableC38295j implements Runnable {

    /* renamed from: a */
    final /* synthetic */ BaseIntentService f141249a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC38295j(BaseIntentService baseIntentService) {
        this.f141249a = baseIntentService;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        C30191a.f114826f.incrementAndGet();
        this.f141249a.notifyManager = new NotifManager();
        this.f141249a.notifyManager.init(this.f141249a.getApplicationContext());
        this.f141249a.messageService = new MessageService();
        this.f141249a.messageService.m158049a(this.f141249a.getApplicationContext());
        this.f141249a.agooFactory = new AgooFactory();
        this.f141249a.agooFactory.init(this.f141249a.getApplicationContext(), this.f141249a.notifyManager, this.f141249a.messageService);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
