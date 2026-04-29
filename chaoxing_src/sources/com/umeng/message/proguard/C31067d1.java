package com.umeng.message.proguard;

import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.d1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31067d1 implements InterfaceC31233s2 {

    /* renamed from: a */
    public final /* synthetic */ EnumC31232s1 f119849a;

    @Override // com.umeng.message.proguard.InterfaceC31233s2
    /* renamed from: a */
    public final void mo126698a() {
        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Auto"), AbstractC31242t0.m126822a("onShow ", this.f119849a.name()));
    }

    public C31067d1(EnumC31232s1 enumC31232s1) {
        this.f119849a = enumC31232s1;
    }

    @Override // com.umeng.message.proguard.InterfaceC31233s2
    /* renamed from: b */
    public final void mo126700b() {
        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Auto"), AbstractC31242t0.m126822a("onDismiss ", this.f119849a.name()));
    }

    @Override // com.umeng.message.proguard.InterfaceC31233s2
    public final void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Auto"), AbstractC31242t0.m126822a("onClick ", this.f119849a.name()));
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.umeng.message.proguard.InterfaceC31233s2
    /* renamed from: a */
    public final void mo126699a(int i11, String str) {
        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Auto"), AbstractC31242t0.m126822a("onError ", this.f119849a.name(), " code: ", Integer.valueOf(i11), " message: ", str));
    }
}
