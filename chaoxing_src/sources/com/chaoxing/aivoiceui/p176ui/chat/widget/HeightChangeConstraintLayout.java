package com.chaoxing.aivoiceui.p176ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HeightChangeConstraintLayout extends ConstraintLayout {

    /* renamed from: a */
    public InterfaceC5578a f16799a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.HeightChangeConstraintLayout$a */
    public interface InterfaceC5578a {
        /* renamed from: g */
        void mo17671g(int i9);
    }

    public HeightChangeConstraintLayout(@NonNull Context context) {
        super(context);
    }

    public HeightChangeConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setCallback(InterfaceC5578a interfaceC5578a) {
        this.f16799a = interfaceC5578a;
    }

    public HeightChangeConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
    }

    @Override // android.view.View
    public void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        InterfaceC5578a interfaceC5578a = this.f16799a;
        if (interfaceC5578a != null && i10 > 0) {
            interfaceC5578a.mo17671g(i10 - i12);
        }
    }
}
