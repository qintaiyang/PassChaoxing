package com.umeng.message.proguard;

import android.util.Log;
import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.p8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ViewOnClickListenerC31206p8 implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ DialogC31211q2 f120151a;

    /* renamed from: b */
    public final /* synthetic */ C31119h9 f120152b;

    /* renamed from: c */
    public final /* synthetic */ C31202p4 f120153c;

    /* renamed from: d */
    public final /* synthetic */ C31199p1 f120154d;

    public ViewOnClickListenerC31206p8(DialogC31211q2 dialogC31211q2, C31119h9 c31119h9, C31202p4 c31202p4, C31199p1 c31199p1) {
        this.f120151a = dialogC31211q2;
        this.f120152b = c31119h9;
        this.f120153c = c31202p4;
        this.f120154d = c31199p1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        try {
            C31207p9.f120155f = null;
            this.f120151a.dismiss();
            this.f120152b.f119945b.put("exposed_duration", this.f120153c.m126796a());
            C31132j0 c31132j0M126755a = C31132j0.m126755a();
            C31119h9 c31119h9 = this.f120152b;
            c31132j0M126755a.getClass();
            AbstractC31172m7.m126776b(new RunnableC31126i5(c31119h9, 2210));
            C31166m1 c31166m1 = this.f120154d.f119907a;
            if (c31166m1 != null) {
                c31166m1.mo126700b();
                NBSActionInstrumentation.onClickEventExit();
            } else {
                NBSActionInstrumentation.onClickEventExit();
            }
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Interstitial"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
            NBSActionInstrumentation.onClickEventExit();
        }
    }
}
