package com.arthenica.ffmpegkit;

import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p039b3.C2858a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.arthenica.ffmpegkit.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RunnableC4546d implements Runnable {
    private final InterfaceC4561t completeCallback;
    private final C4560s mediaInformationSession;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private final Integer waitTimeout;

    public RunnableC4546d(C4560s c4560s) {
        this(c4560s, 5000);
    }

    public RunnableC4546d(C4560s c4560s, Integer num) {
        this.mediaInformationSession = c4560s;
        this.completeCallback = c4560s.m12294C();
        this.waitTimeout = num;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        FFmpegKitConfig.m12097H(this.mediaInformationSession, this.waitTimeout.intValue());
        InterfaceC4561t interfaceC4561t = this.completeCallback;
        if (interfaceC4561t != null) {
            try {
                interfaceC4561t.m12297a(this.mediaInformationSession);
            } catch (Exception e11) {
                Log.e(FFmpegKitConfig.f9825a, String.format("Exception thrown inside session complete callback.%s", C2858a.m3166l(e11)));
            }
        }
        InterfaceC4561t interfaceC4561tM12098I = FFmpegKitConfig.m12098I();
        if (interfaceC4561tM12098I != null) {
            try {
                interfaceC4561tM12098I.m12297a(this.mediaInformationSession);
            } catch (Exception e12) {
                Log.e(FFmpegKitConfig.f9825a, String.format("Exception thrown inside global complete callback.%s", C2858a.m3166l(e12)));
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
