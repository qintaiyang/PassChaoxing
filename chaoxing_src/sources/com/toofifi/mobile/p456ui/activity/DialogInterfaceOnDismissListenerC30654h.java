package com.toofifi.mobile.p456ui.activity;

import android.content.DialogInterface;
import v20.DialogC40622f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.ui.activity.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DialogInterfaceOnDismissListenerC30654h implements DialogInterface.OnDismissListener {

    /* renamed from: a */
    public final /* synthetic */ MainActivityNew f117270a;

    public DialogInterfaceOnDismissListenerC30654h(MainActivityNew mainActivityNew) {
        this.f117270a = mainActivityNew;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        DialogC40622f dialogC40622f = this.f117270a.f116918H;
        if (dialogC40622f == null || dialogC40622f.isShowing()) {
            return;
        }
        this.f117270a.f116918H.m165285f();
        this.f117270a.f116918H.show();
    }
}
