package com.chaoxing.android.scan;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.scan.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DialogInterfaceOnClickListenerC6498y implements DialogInterface.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ ScannerFragment f20030a;

    public DialogInterfaceOnClickListenerC6498y(ScannerFragment scannerFragment) {
        this.f20030a = scannerFragment;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i11) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", this.f20030a.requireContext().getPackageName(), null));
        this.f20030a.f19973l.launch(intent);
    }
}
