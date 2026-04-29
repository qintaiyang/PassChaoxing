package com.umeng.message.proguard;

import android.text.TextUtils;
import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.message.inapp.UmengCardMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.as */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ViewOnClickListenerC31020as implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ UmengCardMessage f119746a;

    public ViewOnClickListenerC31020as(UmengCardMessage umengCardMessage) {
        this.f119746a = umengCardMessage;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        UmengCardMessage umengCardMessage = this.f119746a;
        umengCardMessage.f119639l = true;
        if (TextUtils.equals("none", umengCardMessage.f119629b.action_type)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        UmengCardMessage umengCardMessage2 = this.f119746a;
        umengCardMessage2.f119636i.handleInAppMessage(umengCardMessage2.f119628a, umengCardMessage2.f119629b, 16);
        this.f119746a.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }
}
