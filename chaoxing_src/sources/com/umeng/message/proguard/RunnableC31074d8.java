package com.umeng.message.proguard;

import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.d8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31074d8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C31075d9 f119856a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31074d8(C31075d9 c31075d9) {
        this.f119856a = c31075d9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            C31132j0 c31132j0M126755a = C31132j0.m126755a();
            C31119h9 c31119h9 = this.f119856a.f119859n;
            C31073d7 c31073d7 = new C31073d7(this);
            c31132j0M126755a.getClass();
            AbstractC31172m7.m126776b(new RunnableC31125i4(c31119h9, c31073d7));
            if (this.f119856a.f119859n.f119945b.optBoolean("expose_verify", false)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C31075d9 c31075d9 = this.f119856a;
            C31154l0 c31154l0 = c31075d9.f119858m.f119895c;
            c31075d9.f119859n.f119950g = c31154l0.getWidth();
            this.f119856a.f119859n.f119951h = c31154l0.getHeight();
            ArrayList arrayListM126719a = AbstractC31090f2.m126719a(c31154l0);
            if (!arrayListM126719a.isEmpty()) {
                int size = arrayListM126719a.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayListM126719a.get(i11);
                    i11++;
                    C31132j0 c31132j0M126755a2 = C31132j0.m126755a();
                    C31119h9 c31119h92 = this.f119856a.f119859n;
                    int iIntValue = ((Integer) obj).intValue();
                    c31132j0M126755a2.getClass();
                    AbstractC31172m7.m126776b(new RunnableC31129i8(c31119h92, iIntValue));
                }
            }
            this.f119856a.f119859n.f119945b.put("expose_verify", true);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
