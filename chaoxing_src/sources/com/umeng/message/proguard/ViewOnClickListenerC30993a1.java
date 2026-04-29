package com.umeng.message.proguard;

import android.app.Activity;
import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.message.UTrack;
import com.umeng.message.api.UPushInAppMessageCallback;
import com.umeng.message.common.UPLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.a1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ViewOnClickListenerC30993a1 implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C31252u f119681a;

    public ViewOnClickListenerC30993a1(C31252u c31252u) {
        this.f119681a = c31252u;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        try {
            Activity activity = (Activity) view.getContext();
            if (activity != null) {
                UPLog.m126627i("Pop", "click msgId:", this.f119681a.f120253a.getMsgId());
                C31284w9 c31284w9 = AbstractC31283w8.f120324a;
                c31284w9.getNotificationClickHandler().handleMessage(activity, this.f119681a.f120253a);
                try {
                    UPushInAppMessageCallback uPushInAppMessageCallback = c31284w9.f120334j;
                    if (uPushInAppMessageCallback != null) {
                        uPushInAppMessageCallback.onClick(AbstractC31313z5.m126914a(), this.f119681a.f120253a);
                    }
                } catch (Throwable th2) {
                    UPLog.m126626e("Pop", "onClick", th2);
                }
                C31087f.f119887e.getClass();
                AbstractC31175n.m126785a(activity);
                UTrack.getInstance().trackInAppNotifyClick(this.f119681a.f120253a);
            }
        } catch (Throwable th3) {
            UPLog.m126625e("Pop", th3);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
