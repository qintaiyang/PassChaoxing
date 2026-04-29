package com.umeng.message.proguard;

import android.app.Activity;
import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.message.common.UPLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.a2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ViewOnClickListenerC30994a2 implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C31252u f119682a;

    public ViewOnClickListenerC30994a2(C31252u c31252u) {
        this.f119682a = c31252u;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        try {
            Activity activity = (Activity) view.getContext();
            if (activity == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            UPLog.m126627i("Pop", "close msgId:", this.f119682a.f120253a.getMsgId());
            C31087f.f119887e.getClass();
            AbstractC31175n.m126785a(activity);
            NBSActionInstrumentation.onClickEventExit();
        } catch (Throwable th2) {
            UPLog.m126626e("Pop", "onDismiss", th2);
            NBSActionInstrumentation.onClickEventExit();
        }
    }
}
