package com.arthenica.ffmpegkit;

import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p039b3.C2858a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.arthenica.ffmpegkit.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RunnableC4544b implements Runnable {
    private final InterfaceC4552j completeCallback;
    private final C4551i ffmpegSession;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC4544b(C4551i c4551i) {
        this.ffmpegSession = c4551i;
        this.completeCallback = c4551i.m12230G();
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        FFmpegKitConfig.m12143u(this.ffmpegSession);
        InterfaceC4552j interfaceC4552j = this.completeCallback;
        if (interfaceC4552j != null) {
            try {
                interfaceC4552j.m12238a(this.ffmpegSession);
            } catch (Exception e11) {
                Log.e(FFmpegKitConfig.f9825a, String.format("Exception thrown inside session complete callback.%s", C2858a.m3166l(e11)));
            }
        }
        InterfaceC4552j interfaceC4552jM12147y = FFmpegKitConfig.m12147y();
        if (interfaceC4552jM12147y != null) {
            try {
                interfaceC4552jM12147y.m12238a(this.ffmpegSession);
            } catch (Exception e12) {
                Log.e(FFmpegKitConfig.f9825a, String.format("Exception thrown inside global complete callback.%s", C2858a.m3166l(e12)));
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
