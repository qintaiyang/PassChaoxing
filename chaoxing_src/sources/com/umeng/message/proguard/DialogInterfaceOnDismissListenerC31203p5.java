package com.umeng.message.proguard;

import android.content.DialogInterface;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.p5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class DialogInterfaceOnDismissListenerC31203p5 implements DialogInterface.OnDismissListener {

    /* renamed from: a */
    public final /* synthetic */ C31199p1 f120142a;

    /* renamed from: b */
    public final /* synthetic */ C31107g8 f120143b;

    public DialogInterfaceOnDismissListenerC31203p5(C31199p1 c31199p1, C31107g8 c31107g8) {
        this.f120142a = c31199p1;
        this.f120143b = c31107g8;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        C31199p1 c31199p1 = this.f120142a;
        C31166m1 c31166m1 = c31199p1.f119907a;
        if (c31166m1 != null) {
            c31166m1.f120075a = null;
            c31199p1.f119907a = null;
        }
        AbstractC31110h0 abstractC31110h0 = this.f120143b.f119926b;
        if (abstractC31110h0 != null) {
            abstractC31110h0.mo126739e();
        }
    }
}
