package com.umeng.message.proguard;

import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.m1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31166m1 implements InterfaceC31233s2 {

    /* renamed from: a */
    public C31067d1 f120075a;

    @Override // com.umeng.message.proguard.InterfaceC31233s2
    /* renamed from: a */
    public final void mo126698a() {
        C31067d1 c31067d1 = this.f120075a;
        if (c31067d1 == null) {
            return;
        }
        AbstractC31172m7.m126777c(new RunnableC31161l7(c31067d1));
    }

    @Override // com.umeng.message.proguard.InterfaceC31233s2
    /* renamed from: b */
    public final void mo126700b() {
        C31067d1 c31067d1 = this.f120075a;
        if (c31067d1 == null) {
            return;
        }
        AbstractC31172m7.m126777c(new RunnableC31165m0(c31067d1));
    }

    @Override // com.umeng.message.proguard.InterfaceC31233s2
    /* renamed from: a */
    public final void mo126699a(int i11, String str) {
        C31067d1 c31067d1 = this.f120075a;
        if (c31067d1 == null) {
            return;
        }
        AbstractC31172m7.m126777c(new RunnableC31163l9(c31067d1, i11, str));
    }

    @Override // com.umeng.message.proguard.InterfaceC31233s2
    public final void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        C31067d1 c31067d1 = this.f120075a;
        if (c31067d1 == null) {
            NBSActionInstrumentation.onClickEventExit();
        } else {
            AbstractC31172m7.m126777c(new RunnableC31162l8(c31067d1, view));
            NBSActionInstrumentation.onClickEventExit();
        }
    }
}
