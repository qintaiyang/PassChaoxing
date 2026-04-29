package com.umeng.message.proguard;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.e2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ViewOnClickListenerC31079e2 implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C31119h9 f119868a;

    /* renamed from: b */
    public final /* synthetic */ C31075d9 f119869b;

    /* renamed from: c */
    public final /* synthetic */ C31151k8 f119870c;

    public ViewOnClickListenerC31079e2(C31119h9 c31119h9, C31075d9 c31075d9, C31151k8 c31151k8) {
        this.f119868a = c31119h9;
        this.f119869b = c31075d9;
        this.f119870c = c31151k8;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        try {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("floating banner clicked."));
            Activity activity = (Activity) view.getContext();
            if (activity == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            AbstractC31082e5.m126708a();
            AbstractC31082e5.f119880e.m126715a(activity);
            this.f119868a.f119945b.put("clicked", true);
            this.f119868a.f119945b.put("exposed_duration", this.f119869b.m126796a());
            C31119h9 c31119h9 = this.f119868a;
            C31075d9 c31075d9 = this.f119869b;
            c31119h9.f119956m = c31075d9.f120173d;
            c31119h9.f119957n = c31075d9.f120175f;
            c31119h9.f119958o = c31075d9.f120174e;
            c31119h9.f119959p = c31075d9.f120176g;
            c31119h9.f119960q = c31075d9.f120177h;
            c31119h9.f119961r = c31075d9.f120178i;
            c31119h9.f119962s = c31075d9.f120179j;
            c31119h9.f119963t = c31075d9.f120180k;
            AbstractC31091f3.m126721a(AbstractC31236s5.m126817a(), this.f119868a, new C31078e1(this, view));
            NBSActionInstrumentation.onClickEventExit();
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
            NBSActionInstrumentation.onClickEventExit();
        }
    }
}
