package com.arthenica.ffmpegkit;

import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.arthenica.ffmpegkit.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RunnableC4020d implements Runnable {
    private final InterfaceC4035t completeCallback;
    private final C4034s mediaInformationSession;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private final Integer waitTimeout;

    public RunnableC4020d(C4034s c4034s) {
        this(c4034s, 5000);
    }

    public RunnableC4020d(C4034s c4034s, Integer num) {
        this.mediaInformationSession = c4034s;
        this.completeCallback = c4034s.m9013C();
        this.waitTimeout = num;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        FFmpegKitConfig.m8816H(this.mediaInformationSession, this.waitTimeout.intValue());
        InterfaceC4035t interfaceC4035t = this.completeCallback;
        if (interfaceC4035t != null) {
            try {
                interfaceC4035t.m9016a(this.mediaInformationSession);
            } catch (Exception e10) {
                Log.e(FFmpegKitConfig.f8098a, String.format("Exception thrown inside session complete callback.%s", b3.a.l(e10)));
            }
        }
        InterfaceC4035t interfaceC4035tM8817I = FFmpegKitConfig.m8817I();
        if (interfaceC4035tM8817I != null) {
            try {
                interfaceC4035tM8817I.m9016a(this.mediaInformationSession);
            } catch (Exception e11) {
                Log.e(FFmpegKitConfig.f8098a, String.format("Exception thrown inside global complete callback.%s", b3.a.l(e11)));
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
