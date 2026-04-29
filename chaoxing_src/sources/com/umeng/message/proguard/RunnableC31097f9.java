package com.umeng.message.proguard;

import android.os.SystemClock;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.f9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31097f9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractC31101g2 f119908a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31097f9(AbstractC31101g2 abstractC31101g2) {
        this.f119908a = abstractC31101g2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            try {
                C31119h9 c31119h9Mo126730a = this.f119908a.mo126730a();
                AbstractC31096f8 abstractC31096f8Mo126729a = this.f119908a.mo126729a(c31119h9Mo126730a);
                if (abstractC31096f8Mo126729a == null) {
                    C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("type:", this.f119908a.f119915b, " consume:", Long.valueOf(SystemClock.elapsedRealtime() - this.f119908a.f119917d)));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                this.f119908a.f119918e = SystemClock.elapsedRealtime();
                c31119h9Mo126730a.f119953j = System.currentTimeMillis();
                AbstractC31172m7.m126777c(new RunnableC31099g0(this.f119908a, c31119h9Mo126730a.f119944a, abstractC31096f8Mo126729a));
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("type:", this.f119908a.f119915b, " consume:", Long.valueOf(SystemClock.elapsedRealtime() - this.f119908a.f119917d)));
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (C31237s6 e11) {
                AbstractC31172m7.m126777c(new RunnableC31100g1(this.f119908a, e11.getMessage()));
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("type:", this.f119908a.f119915b, " consume:", Long.valueOf(SystemClock.elapsedRealtime() - this.f119908a.f119917d)));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("type:", this.f119908a.f119915b, " consume:", Long.valueOf(SystemClock.elapsedRealtime() - this.f119908a.f119917d)));
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw th2;
        }
    }
}
