package com.umeng.message.proguard;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.h5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31115h5 implements InterfaceC31247t5 {

    /* renamed from: a */
    public final /* synthetic */ C31117h7 f119935a;

    public C31115h5(C31117h7 c31117h7) {
        this.f119935a = c31117h7;
    }

    @Override // com.umeng.message.proguard.InterfaceC31247t5
    public final void onSuccess(String str) {
        SurfaceHolderCallbackC31224r4 surfaceHolderCallbackC31224r4 = this.f119935a.f119938e;
        if (surfaceHolderCallbackC31224r4 == null) {
            return;
        }
        surfaceHolderCallbackC31224r4.post(new RunnableC31114h4(this));
    }

    @Override // com.umeng.message.proguard.InterfaceC31247t5
    /* renamed from: a */
    public final void mo126744a() {
    }
}
