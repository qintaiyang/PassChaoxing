package com.umeng.message.proguard;

import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.n6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31182n6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C31183n7 f120100a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31182n6(C31183n7 c31183n7) {
        this.f120100a = c31183n7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            C31132j0 c31132j0M126755a = C31132j0.m126755a();
            C31119h9 c31119h9 = this.f120100a.f120102m;
            C31181n5 c31181n5 = new C31181n5(this);
            c31132j0M126755a.getClass();
            AbstractC31172m7.m126776b(new RunnableC31125i4(c31119h9, c31181n5));
            if (this.f120100a.f120102m.f119945b.optBoolean("expose_verify", false)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C31183n7 c31183n7 = this.f120100a;
            C31193o6 c31193o6 = c31183n7.f120101l.f120116a;
            c31183n7.f120102m.f119950g = c31193o6.getWidth();
            this.f120100a.f120102m.f119951h = c31193o6.getHeight();
            ArrayList arrayListM126719a = AbstractC31090f2.m126719a(c31193o6);
            if (!arrayListM126719a.isEmpty()) {
                int size = arrayListM126719a.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayListM126719a.get(i11);
                    i11++;
                    C31132j0 c31132j0M126755a2 = C31132j0.m126755a();
                    C31119h9 c31119h92 = this.f120100a.f120102m;
                    int iIntValue = ((Integer) obj).intValue();
                    c31132j0M126755a2.getClass();
                    AbstractC31172m7.m126776b(new RunnableC31129i8(c31119h92, iIntValue));
                }
            }
            this.f120100a.f120102m.f119945b.put("expose_verify", true);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("FloatingIcon"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
