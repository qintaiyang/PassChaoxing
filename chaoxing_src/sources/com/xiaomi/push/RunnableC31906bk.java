package com.xiaomi.push;

import android.content.Context;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.clientreport.processor.IEventProcessor;
import com.xiaomi.clientreport.processor.IPerfProcessor;
import com.xiaomi.clientreport.processor.InterfaceC31824c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.xiaomi.push.bk */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC31906bk implements Runnable {

    /* renamed from: a */
    private Context f122056a;

    /* renamed from: a */
    private InterfaceC31824c f122057a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: a */
    public void m128797a(InterfaceC31824c interfaceC31824c) {
        this.f122057a = interfaceC31824c;
    }

    /* renamed from: a */
    public void m128796a(Context context) {
        this.f122056a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            InterfaceC31824c interfaceC31824c = this.f122057a;
            if (interfaceC31824c != null) {
                interfaceC31824c.mo128278a();
            }
            AbstractC31818b.m128239c("begin read and send perf / event");
            InterfaceC31824c interfaceC31824c2 = this.f122057a;
            if (interfaceC31824c2 instanceof IEventProcessor) {
                C31908bm.m128807a(this.f122056a).m128810a("sp_client_report_status", "event_last_upload_time", System.currentTimeMillis());
            } else if (interfaceC31824c2 instanceof IPerfProcessor) {
                C31908bm.m128807a(this.f122056a).m128810a("sp_client_report_status", "perf_last_upload_time", System.currentTimeMillis());
            }
        } catch (Exception e11) {
            AbstractC31818b.m128231a(e11);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
