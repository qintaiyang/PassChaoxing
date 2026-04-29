package com.umeng.message.proguard;

import android.util.Log;
import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.p7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ViewOnClickListenerC31205p7 implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C31119h9 f120146a;

    /* renamed from: b */
    public final /* synthetic */ C31202p4 f120147b;

    /* renamed from: c */
    public final /* synthetic */ C31107g8 f120148c;

    /* renamed from: d */
    public final /* synthetic */ C31199p1 f120149d;

    /* renamed from: e */
    public final /* synthetic */ DialogC31211q2 f120150e;

    public ViewOnClickListenerC31205p7(C31119h9 c31119h9, C31202p4 c31202p4, C31107g8 c31107g8, C31199p1 c31199p1, DialogC31211q2 dialogC31211q2) {
        this.f120146a = c31119h9;
        this.f120147b = c31202p4;
        this.f120148c = c31107g8;
        this.f120149d = c31199p1;
        this.f120150e = dialogC31211q2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        try {
            this.f120146a.f119945b.put("clicked", true);
            this.f120146a.f119945b.put("exposed_duration", this.f120147b.m126796a());
            AbstractC31110h0 abstractC31110h0 = this.f120148c.f119926b;
            if (abstractC31110h0 != null) {
                abstractC31110h0.mo126741a();
            }
            AbstractC31110h0 abstractC31110h02 = this.f120148c.f119926b;
            if (abstractC31110h02 != null) {
                abstractC31110h02.mo126742d();
            }
            C31119h9 c31119h9 = this.f120146a;
            C31202p4 c31202p4 = this.f120147b;
            c31119h9.f119956m = c31202p4.f120173d;
            c31119h9.f119957n = c31202p4.f120175f;
            c31119h9.f119958o = c31202p4.f120174e;
            c31119h9.f119959p = c31202p4.f120176g;
            c31119h9.f119960q = c31202p4.f120177h;
            c31119h9.f119961r = c31202p4.f120178i;
            c31119h9.f119962s = c31202p4.f120179j;
            c31119h9.f119963t = c31202p4.f120180k;
            AbstractC31091f3.m126721a(AbstractC31236s5.m126817a(), this.f120146a, new C31204p6(this, view));
            C31207p9.f120155f = null;
            this.f120150e.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Interstitial"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
            NBSActionInstrumentation.onClickEventExit();
        }
    }
}
