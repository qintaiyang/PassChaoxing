package com.umeng.message.proguard;

import com.baidu.mapapi.UIMsg;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.d7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31073d7 extends AbstractC31122i1 {

    /* renamed from: a */
    public final /* synthetic */ RunnableC31074d8 f119855a;

    @Override // com.umeng.message.proguard.AbstractC31122i1
    /* renamed from: a */
    public final void mo126702a() {
        C31166m1 c31166m1 = this.f119855a.f119856a.f119860o.f119907a;
        if (c31166m1 != null) {
            c31166m1.mo126698a();
        }
    }

    public C31073d7(RunnableC31074d8 runnableC31074d8) {
        this.f119855a = runnableC31074d8;
    }

    @Override // com.umeng.message.proguard.AbstractC31122i1
    /* renamed from: a */
    public final void mo126703a(String str) {
        C31166m1 c31166m1 = this.f119855a.f119856a.f119860o.f119907a;
        if (c31166m1 != null) {
            c31166m1.mo126699a(UIMsg.m_AppUI.V_WM_PERMCHECK, str);
        }
    }
}
