package com.umeng.message.proguard;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.t3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31245t3 implements InterfaceC31247t5 {

    /* renamed from: a */
    public final /* synthetic */ RunnableC31246t4 f120243a;

    public C31245t3(RunnableC31246t4 runnableC31246t4) {
        this.f120243a = runnableC31246t4;
    }

    @Override // com.umeng.message.proguard.InterfaceC31247t5
    /* renamed from: a */
    public final void mo126744a() {
        synchronized (C31249t7.class) {
            RunnableC31246t4 runnableC31246t4 = this.f120243a;
            runnableC31246t4.f120247d.f120251a.remove(runnableC31246t4.f120244a);
        }
    }

    @Override // com.umeng.message.proguard.InterfaceC31247t5
    public final void onSuccess(String str) {
        synchronized (C31249t7.class) {
            RunnableC31246t4 runnableC31246t4 = this.f120243a;
            runnableC31246t4.f120247d.f120251a.remove(runnableC31246t4.f120244a);
        }
    }
}
