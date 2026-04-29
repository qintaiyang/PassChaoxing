package com.huawei.hms.push;

import android.os.Handler;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.huawei.hms.push.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HandlerC27534f extends Handler {

    /* renamed from: a */
    private WeakReference<a> f103541a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.push.f$a */
    public interface a {
        /* renamed from: a */
        void mo110701a(Message message);
    }

    public HandlerC27534f(a aVar) {
        this.f103541a = new WeakReference<>(aVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        super.handleMessage(message);
        a aVar = this.f103541a.get();
        if (aVar != null) {
            aVar.mo110701a(message);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
