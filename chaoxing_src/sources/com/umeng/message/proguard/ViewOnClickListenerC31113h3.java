package com.umeng.message.proguard;

import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.h3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ViewOnClickListenerC31113h3 implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C31117h7 f119933a;

    public ViewOnClickListenerC31113h3(C31117h7 c31117h7) {
        this.f119933a = c31117h7;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        C31257u4 c31257u4 = this.f119933a.f119936c;
        c31257u4.f120263e = !c31257u4.f120263e;
        c31257u4.m126834b();
        C31117h7 c31117h7 = this.f119933a;
        c31117h7.m126745a(c31117h7.f119936c.f120263e);
        NBSActionInstrumentation.onClickEventExit();
    }
}
