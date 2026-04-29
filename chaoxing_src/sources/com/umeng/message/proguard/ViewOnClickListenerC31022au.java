package com.umeng.message.proguard;

import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.message.inapp.UmengCardMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.au */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ViewOnClickListenerC31022au implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ UmengCardMessage f119748a;

    public ViewOnClickListenerC31022au(UmengCardMessage umengCardMessage) {
        this.f119748a = umengCardMessage;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        UmengCardMessage umengCardMessage = this.f119748a;
        umengCardMessage.f119641n = true;
        umengCardMessage.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }
}
