package com.efs.sdk.base.core.p285d;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.NonNull;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.concurrent.C25542a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.efs.sdk.base.core.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractHandlerC25525a extends Handler {

    /* renamed from: a */
    public ControllerCenter f97218a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: a */
    public abstract void mo104338a();

    public AbstractHandlerC25525a() {
        super(C25542a.f97280a.getLooper());
        sendEmptyMessageDelayed(0, 60000L);
    }

    @Override // android.os.Handler
    public void handleMessage(@NonNull Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        super.handleMessage(message);
        mo104338a();
        sendEmptyMessageDelayed(0, 60000L);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
