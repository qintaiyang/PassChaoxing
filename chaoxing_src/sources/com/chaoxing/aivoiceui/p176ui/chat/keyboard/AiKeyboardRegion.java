package com.chaoxing.aivoiceui.p176ui.chat.keyboard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p324q7.InterfaceC6705j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiKeyboardRegion extends FrameLayout implements InterfaceC6705j {
    public AiKeyboardRegion(@NonNull Context context) {
        super(context);
    }

    @Override // p324q7.InterfaceC6705j
    public void close() {
        setRegionHeight(0);
    }

    public AiKeyboardRegion(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AiKeyboardRegion(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
    }

    @Override // p324q7.InterfaceC6705j
    /* renamed from: a */
    public void mo17886a(int i9) {
        setRegionHeight(i9);
    }

    public void setRegionHeight(int i9) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i9;
        setLayoutParams(layoutParams);
    }
}
