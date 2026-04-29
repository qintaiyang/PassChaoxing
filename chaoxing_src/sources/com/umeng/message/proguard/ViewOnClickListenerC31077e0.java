package com.umeng.message.proguard;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.pro.C30841k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ViewOnClickListenerC31077e0 implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C31151k8 f119865a;

    public ViewOnClickListenerC31077e0(C31151k8 c31151k8) {
        this.f119865a = c31151k8;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        try {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("floating banner closed!"));
            Activity activity = (Activity) view.getContext();
            if (activity != null) {
                AbstractC31082e5.m126708a();
                AbstractC31082e5.m126709a(C30841k.f118476b);
                AbstractC31082e5.f119880e.m126715a(activity);
                C31166m1 c31166m1 = this.f119865a.f119907a;
                if (c31166m1 != null) {
                    c31166m1.mo126700b();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
            NBSActionInstrumentation.onClickEventExit();
        }
    }
}
