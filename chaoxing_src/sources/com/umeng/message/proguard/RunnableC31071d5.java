package com.umeng.message.proguard;

import android.app.Activity;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.d5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31071d5 implements Runnable {
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC31096f8 abstractC31096f8;
        C31166m1 c31166m1;
        AbstractC31096f8 abstractC31096f82;
        C31166m1 c31166m12;
        AbstractC31096f8 abstractC31096f83;
        C31166m1 c31166m13;
        AbstractC31096f8 abstractC31096f84;
        C31166m1 c31166m14;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            WeakReference weakReference = AbstractC31082e5.f119877b;
            if (weakReference == null) {
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("floating banner timeout!"));
                WeakReference weakReference2 = AbstractC31082e5.f119878c;
                if (weakReference2 != null && (abstractC31096f84 = (AbstractC31096f8) weakReference2.get()) != null && (c31166m14 = abstractC31096f84.f119907a) != null) {
                    c31166m14.mo126700b();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            } else {
                Activity activity = (Activity) weakReference.get();
                if (activity == null || activity.isFinishing()) {
                    C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("floating banner timeout!"));
                    WeakReference weakReference3 = AbstractC31082e5.f119878c;
                    if (weakReference3 != null && (abstractC31096f82 = (AbstractC31096f8) weakReference3.get()) != null && (c31166m12 = abstractC31096f82.f119907a) != null) {
                        c31166m12.mo126700b();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                } else {
                    AbstractC31082e5.f119880e.m126715a(activity);
                    C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("floating banner timeout!"));
                    WeakReference weakReference4 = AbstractC31082e5.f119878c;
                    if (weakReference4 != null && (abstractC31096f83 = (AbstractC31096f8) weakReference4.get()) != null && (c31166m13 = abstractC31096f83.f119907a) != null) {
                        c31166m13.mo126700b();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("floating banner timeout!"));
            WeakReference weakReference5 = AbstractC31082e5.f119878c;
            if (weakReference5 != null && (abstractC31096f8 = (AbstractC31096f8) weakReference5.get()) != null && (c31166m1 = abstractC31096f8.f119907a) != null) {
                c31166m1.mo126700b();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw th2;
        }
    }
}
