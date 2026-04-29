package com.chaoxing.aivoiceui.p209ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HeightChangeConstraintLayout extends ConstraintLayout {

    /* renamed from: a */
    public InterfaceC6104a f18526a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.HeightChangeConstraintLayout$a */
    public interface InterfaceC6104a {
        /* renamed from: g */
        void mo20930g(int i11);
    }

    public HeightChangeConstraintLayout(@NonNull Context context) {
        super(context);
    }

    public HeightChangeConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setCallback(InterfaceC6104a interfaceC6104a) {
        this.f18526a = interfaceC6104a;
    }

    public HeightChangeConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        InterfaceC6104a interfaceC6104a = this.f18526a;
        if (interfaceC6104a != null && i12 > 0) {
            interfaceC6104a.mo20930g(i12 - i14);
        }
    }
}
