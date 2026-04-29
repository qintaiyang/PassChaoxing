package com.chaoxing.mobile.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"NewApi", "WrongCall"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ResizeLayout extends LinearLayout {

    /* renamed from: a */
    public InterfaceC23391a f86401a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.ResizeLayout$a */
    public interface InterfaceC23391a {
        /* renamed from: a */
        void m93803a(int w11, int h11, int oldw, int oldh);

        /* renamed from: b */
        void m93804b();
    }

    public ResizeLayout(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    public ResizeLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public InterfaceC23391a getOnSizeChangedListener() {
        return this.f86401a;
    }

    public void setOnSizeChangedListener(InterfaceC23391a onSizeChangedListener) {
        this.f86401a = onSizeChangedListener;
    }

    public ResizeLayout(Context context) {
        super(context);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        super.onLayout(changed, l11, t11, r11, b11);
        InterfaceC23391a interfaceC23391a = this.f86401a;
        if (interfaceC23391a != null) {
            interfaceC23391a.m93804b();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        InterfaceC23391a interfaceC23391a = this.f86401a;
        if (interfaceC23391a != null) {
            interfaceC23391a.m93803a(w11, h11, oldw, oldh);
        }
    }
}
