package com.coralline.sea01;

import android.content.DialogInterface;
import com.bangcle.everisk.core.ActivityC5393c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DialogInterfaceOnDismissListenerC25299c implements DialogInterface.OnDismissListener {

    /* renamed from: a */
    public final /* synthetic */ ActivityC5393c f96316a;

    public DialogInterfaceOnDismissListenerC25299c(ActivityC5393c activityC5393c) {
        this.f96316a = activityC5393c;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f96316a.m17187a(100L);
    }
}
