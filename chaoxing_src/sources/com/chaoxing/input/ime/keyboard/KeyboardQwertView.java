package com.chaoxing.input.ime.keyboard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.osfans.trime.ime.keyboard.KeyboardView;
import java.io.IOException;
import p1067wz.C41254c;
import p1067wz.InterfaceC41255d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class KeyboardQwertView extends KeyboardBaseView {

    /* renamed from: b */
    public KeyboardView f24622b;

    public KeyboardQwertView(Context context) {
        super(context);
        setClickable(true);
        m28693f();
    }

    /* renamed from: f */
    private void m28693f() {
        KeyboardView keyboardView = new KeyboardView(getContext());
        this.f24622b = keyboardView;
        keyboardView.m120807b0();
        addView(this.f24622b);
    }

    @Override // com.chaoxing.input.ime.keyboard.KeyboardBaseView
    /* renamed from: c */
    public void mo28689c() {
        this.f24622b.m120818t();
    }

    @Override // com.chaoxing.input.ime.keyboard.KeyboardBaseView
    /* renamed from: e */
    public void mo28691e(boolean z11) {
        if (z11) {
            setVisibility(0);
        } else {
            setVisibility(8);
        }
    }

    /* renamed from: g */
    public void m28694g() {
        this.f24622b.m120788I();
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        if (this.f24616a == null) {
            setMeasuredDimension(getPaddingLeft() + getPaddingRight(), getPaddingTop() + getPaddingBottom());
            return;
        }
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (childAt instanceof KeyboardView) {
                childAt.measure(i11, i12);
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i11), this.f24616a.m166942u());
    }

    @Override // com.chaoxing.input.ime.keyboard.KeyboardBaseView
    public void setKeyboard(C41254c c41254c) throws IOException {
        this.f24616a = c41254c;
        this.f24622b.setKeyboard(c41254c);
    }

    @Override // com.chaoxing.input.ime.keyboard.KeyboardBaseView
    public void setOnKeyboardActionListener(InterfaceC41255d interfaceC41255d) {
        this.f24622b.setOnKeyboardActionListener(interfaceC41255d);
    }

    @Override // com.chaoxing.input.ime.keyboard.KeyboardBaseView
    public void setPopupParent(View view) {
        this.f24622b.setPopupParent(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int childCount = getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt instanceof KeyboardView) {
                childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
            }
        }
    }

    public KeyboardQwertView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setClickable(true);
        m28693f();
    }

    public KeyboardQwertView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        setClickable(true);
        m28693f();
    }

    @Override // com.chaoxing.input.ime.keyboard.KeyboardBaseView
    /* renamed from: d */
    public void mo28690d() {
    }
}
