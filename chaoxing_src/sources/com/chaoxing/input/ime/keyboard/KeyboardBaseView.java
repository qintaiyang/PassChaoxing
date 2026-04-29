package com.chaoxing.input.ime.keyboard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import p1067wz.C41254c;
import p1067wz.InterfaceC41255d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class KeyboardBaseView extends ViewGroup {

    /* renamed from: a */
    public C41254c f24616a;

    public KeyboardBaseView(Context context) {
        super(context);
    }

    /* renamed from: c */
    public abstract void mo28689c();

    /* renamed from: d */
    public abstract void mo28690d();

    /* renamed from: e */
    public abstract void mo28691e(boolean z11);

    public abstract void setKeyboard(C41254c c41254c);

    public abstract void setOnKeyboardActionListener(InterfaceC41255d interfaceC41255d);

    public abstract void setPopupParent(View view);

    public KeyboardBaseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public C41254c getKeyboard() {
        return this.f24616a;
    }

    public KeyboardBaseView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
