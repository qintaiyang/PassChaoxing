package com.toofifi.mobile.p456ui.activity;

import android.content.DialogInterface;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.ui.activity.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DialogInterfaceOnDismissListenerC30655i implements DialogInterface.OnDismissListener {

    /* renamed from: a */
    public final /* synthetic */ MainActivityNew f117271a;

    public DialogInterfaceOnDismissListenerC30655i(MainActivityNew mainActivityNew) {
        this.f117271a = mainActivityNew;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) throws IOException {
        this.f117271a.finish();
    }
}
