package com.arthenica.ffmpegkit;

import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.arthenica.ffmpegkit.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RunnableC4019c implements Runnable {
    private final InterfaceC4029m completeCallback;
    private final C4028l ffprobeSession;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC4019c(C4028l c4028l) {
        this.ffprobeSession = c4028l;
        this.completeCallback = c4028l.m8984D();
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        FFmpegKitConfig.m8863v(this.ffprobeSession);
        InterfaceC4029m interfaceC4029m = this.completeCallback;
        if (interfaceC4029m != null) {
            try {
                interfaceC4029m.m8985a(this.ffprobeSession);
            } catch (Exception e10) {
                Log.e(FFmpegKitConfig.f8098a, String.format("Exception thrown inside session complete callback.%s", b3.a.l(e10)));
            }
        }
        InterfaceC4029m interfaceC4029mM8810B = FFmpegKitConfig.m8810B();
        if (interfaceC4029mM8810B != null) {
            try {
                interfaceC4029mM8810B.m8985a(this.ffprobeSession);
            } catch (Exception e11) {
                Log.e(FFmpegKitConfig.f8098a, String.format("Exception thrown inside global complete callback.%s", b3.a.l(e11)));
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
