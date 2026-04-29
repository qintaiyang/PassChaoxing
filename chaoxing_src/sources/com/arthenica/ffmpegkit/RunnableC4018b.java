package com.arthenica.ffmpegkit;

import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.arthenica.ffmpegkit.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RunnableC4018b implements Runnable {
    private final InterfaceC4026j completeCallback;
    private final C4025i ffmpegSession;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC4018b(C4025i c4025i) {
        this.ffmpegSession = c4025i;
        this.completeCallback = c4025i.m8949G();
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        FFmpegKitConfig.m8862u(this.ffmpegSession);
        InterfaceC4026j interfaceC4026j = this.completeCallback;
        if (interfaceC4026j != null) {
            try {
                interfaceC4026j.m8957a(this.ffmpegSession);
            } catch (Exception e10) {
                Log.e(FFmpegKitConfig.f8098a, String.format("Exception thrown inside session complete callback.%s", b3.a.l(e10)));
            }
        }
        InterfaceC4026j interfaceC4026jM8866y = FFmpegKitConfig.m8866y();
        if (interfaceC4026jM8866y != null) {
            try {
                interfaceC4026jM8866y.m8957a(this.ffmpegSession);
            } catch (Exception e11) {
                Log.e(FFmpegKitConfig.f8098a, String.format("Exception thrown inside global complete callback.%s", b3.a.l(e11)));
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
