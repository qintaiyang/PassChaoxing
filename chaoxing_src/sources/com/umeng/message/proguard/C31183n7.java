package com.umeng.message.proguard;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.n7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31183n7 extends AbstractC31213q4 {

    /* renamed from: l */
    public final /* synthetic */ C31190o3 f120101l;

    /* renamed from: m */
    public final /* synthetic */ C31119h9 f120102m;

    /* renamed from: n */
    public final /* synthetic */ AbstractC31096f8 f120103n;

    public C31183n7(C31190o3 c31190o3, C31119h9 c31119h9, AbstractC31096f8 abstractC31096f8) {
        this.f120101l = c31190o3;
        this.f120102m = c31119h9;
        this.f120103n = abstractC31096f8;
    }

    @Override // com.umeng.message.proguard.AbstractC31213q4
    /* renamed from: b */
    public final void mo126704b() {
        C31193o6 c31193o6 = this.f120101l.f120116a;
        if (c31193o6 != null) {
            c31193o6.post(new RunnableC31182n6(this));
        }
    }

    @Override // com.umeng.message.proguard.AbstractC31213q4
    /* renamed from: c */
    public final void mo126705c() {
    }
}
