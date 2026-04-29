package com.chaoxing.aivoiceui.p176ui;

import android.content.Context;
import android.content.DialogInterface;
import androidx.annotation.NonNull;
import com.google.android.material.bottomsheet.BottomSheetDialog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiBottomSheetDialog extends BottomSheetDialog {

    /* renamed from: a */
    public InterfaceC5463a f16003a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.AiBottomSheetDialog$a */
    public interface InterfaceC5463a {
        /* renamed from: g7 */
        boolean mo17301g7();
    }

    public AiBottomSheetDialog(@NonNull Context context) {
        super(context);
    }

    public AiBottomSheetDialog(@NonNull Context context, int i9) {
        super(context, i9);
    }

    /* renamed from: b */
    public void m17309b(InterfaceC5463a interfaceC5463a) {
        this.f16003a = interfaceC5463a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        InterfaceC5463a interfaceC5463a = this.f16003a;
        if (interfaceC5463a == null || interfaceC5463a.mo17301g7()) {
            super/*androidx.activity.ComponentDialog*/.onBackPressed();
        }
    }

    public AiBottomSheetDialog(@NonNull Context context, boolean z9, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z9, onCancelListener);
    }
}
