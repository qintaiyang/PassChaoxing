package com.umeng.message.proguard;

import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.e1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31078e1 extends AbstractC31122i1 {

    /* renamed from: a */
    public final /* synthetic */ View f119866a;

    /* renamed from: b */
    public final /* synthetic */ ViewOnClickListenerC31079e2 f119867b;

    @Override // com.umeng.message.proguard.AbstractC31122i1
    /* renamed from: a */
    public final void mo126702a() {
        C31166m1 c31166m1 = this.f119867b.f119870c.f119907a;
        if (c31166m1 != null) {
            c31166m1.onClick(this.f119866a);
        }
    }

    public C31078e1(ViewOnClickListenerC31079e2 viewOnClickListenerC31079e2, View view) {
        this.f119867b = viewOnClickListenerC31079e2;
        this.f119866a = view;
    }

    @Override // com.umeng.message.proguard.AbstractC31122i1
    /* renamed from: a */
    public final void mo126703a(String str) {
        C31166m1 c31166m1 = this.f119867b.f119870c.f119907a;
        if (c31166m1 != null) {
            c31166m1.mo126699a(2020, str);
        }
    }
}
