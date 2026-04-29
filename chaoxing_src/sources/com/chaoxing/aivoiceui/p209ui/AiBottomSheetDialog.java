package com.chaoxing.aivoiceui.p209ui;

import android.content.Context;
import android.content.DialogInterface;
import androidx.annotation.NonNull;
import com.google.android.material.bottomsheet.BottomSheetDialog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiBottomSheetDialog extends BottomSheetDialog {

    /* renamed from: a */
    public InterfaceC5989a f17730a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.AiBottomSheetDialog$a */
    public interface InterfaceC5989a {
        /* renamed from: g7 */
        boolean mo20560g7();
    }

    public AiBottomSheetDialog(@NonNull Context context) {
        super(context);
    }

    public AiBottomSheetDialog(@NonNull Context context, int i11) {
        super(context, i11);
    }

    /* renamed from: b */
    public void m20568b(InterfaceC5989a interfaceC5989a) {
        this.f17730a = interfaceC5989a;
    }

    @Override // androidx.activity.ComponentDialog, android.app.Dialog
    public void onBackPressed() {
        InterfaceC5989a interfaceC5989a = this.f17730a;
        if (interfaceC5989a == null || interfaceC5989a.mo20560g7()) {
            super.onBackPressed();
        }
    }

    public AiBottomSheetDialog(@NonNull Context context, boolean z11, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z11, onCancelListener);
    }
}
