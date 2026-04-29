package com.xiaomi.push;

import android.content.Context;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31918bw;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.xiaomi.push.bp */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC31911bp implements Runnable {

    /* renamed from: a */
    private String f122079a;

    /* renamed from: a */
    private WeakReference<Context> f122080a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31911bp(String str, WeakReference<Context> weakReference) {
        this.f122079a = str;
        this.f122080a = weakReference;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        WeakReference<Context> weakReference = this.f122080a;
        if (weakReference == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        Context context = weakReference.get();
        if (context == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        if (C31923ca.m128908a(this.f122079a) > C31910bo.f122077a) {
            C31914bs c31914bsM128833a = C31914bs.m128833a(this.f122079a);
            C31913br c31913brM128829a = C31913br.m128829a(this.f122079a);
            c31914bsM128833a.m128851a(c31913brM128829a);
            c31913brM128829a.m128851a(C31912bq.m128826a(context, this.f122079a, 1000));
            C31918bw.m128838a(context).m128842a((C31918bw.a) c31914bsM128833a);
        } else {
            AbstractC31818b.m128236b("=====> do not need clean db");
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
