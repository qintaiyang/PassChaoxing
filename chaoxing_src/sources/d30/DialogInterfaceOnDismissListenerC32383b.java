package d30;

import android.content.DialogInterface;
import com.toofifi.mobile.p456ui.dialog.GiveupHostPermissionDialogActivity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d30.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DialogInterfaceOnDismissListenerC32383b implements DialogInterface.OnDismissListener {

    /* renamed from: a */
    public final /* synthetic */ GiveupHostPermissionDialogActivity f125380a;

    public DialogInterfaceOnDismissListenerC32383b(GiveupHostPermissionDialogActivity giveupHostPermissionDialogActivity) {
        this.f125380a = giveupHostPermissionDialogActivity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f125380a.f117327p.dismiss();
        this.f125380a.finish();
    }
}
