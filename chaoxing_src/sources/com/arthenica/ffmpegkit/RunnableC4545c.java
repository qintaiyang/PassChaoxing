package com.arthenica.ffmpegkit;

import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p039b3.C2858a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.arthenica.ffmpegkit.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RunnableC4545c implements Runnable {
    private final InterfaceC4555m completeCallback;
    private final C4554l ffprobeSession;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC4545c(C4554l c4554l) {
        this.ffprobeSession = c4554l;
        this.completeCallback = c4554l.m12265D();
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        FFmpegKitConfig.m12144v(this.ffprobeSession);
        InterfaceC4555m interfaceC4555m = this.completeCallback;
        if (interfaceC4555m != null) {
            try {
                interfaceC4555m.m12266a(this.ffprobeSession);
            } catch (Exception e11) {
                Log.e(FFmpegKitConfig.f9825a, String.format("Exception thrown inside session complete callback.%s", C2858a.m3166l(e11)));
            }
        }
        InterfaceC4555m interfaceC4555mM12091B = FFmpegKitConfig.m12091B();
        if (interfaceC4555mM12091B != null) {
            try {
                interfaceC4555mM12091B.m12266a(this.ffprobeSession);
            } catch (Exception e12) {
                Log.e(FFmpegKitConfig.f9825a, String.format("Exception thrown inside global complete callback.%s", C2858a.m3166l(e12)));
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
