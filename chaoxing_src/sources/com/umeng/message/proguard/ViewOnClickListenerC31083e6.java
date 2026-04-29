package com.umeng.message.proguard;

import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.e6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ViewOnClickListenerC31083e6 implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C31089f1 f119882a;

    public ViewOnClickListenerC31083e6(C31089f1 c31089f1) {
        this.f119882a = c31089f1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        ViewOnClickListenerC31080e3 viewOnClickListenerC31080e3 = this.f119882a.f119896d;
        if (viewOnClickListenerC31080e3 != null) {
            viewOnClickListenerC31080e3.onClick(view);
            NBSActionInstrumentation.onClickEventExit();
        } else {
            NBSActionInstrumentation.onClickEventExit();
        }
    }
}
