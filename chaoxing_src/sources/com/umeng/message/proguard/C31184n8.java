package com.umeng.message.proguard;

import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.n8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31184n8 extends AbstractC31122i1 {

    /* renamed from: a */
    public final /* synthetic */ View f120104a;

    /* renamed from: b */
    public final /* synthetic */ C31185n9 f120105b;

    @Override // com.umeng.message.proguard.AbstractC31122i1
    /* renamed from: a */
    public final void mo126702a() {
        C31166m1 c31166m1 = this.f120105b.f120109d.f119907a;
        if (c31166m1 != null) {
            c31166m1.onClick(this.f120104a);
        }
    }

    public C31184n8(C31185n9 c31185n9, View view) {
        this.f120105b = c31185n9;
        this.f120104a = view;
    }

    @Override // com.umeng.message.proguard.AbstractC31122i1
    /* renamed from: a */
    public final void mo126703a(String str) {
        C31166m1 c31166m1 = this.f120105b.f120109d.f119907a;
        if (c31166m1 != null) {
            c31166m1.mo126699a(2020, str);
        }
    }
}
