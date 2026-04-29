package com.chaoxing.aivoiceui.p176ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiLongPressRelativeLayout extends RelativeLayout {

    /* renamed from: a */
    public boolean f16766a;

    /* renamed from: b */
    public final Runnable f16767b;

    public AiLongPressRelativeLayout(Context context) {
        super(context);
        this.f16766a = false;
        this.f16767b = new Runnable() { // from class: d8.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f17778a.performLongClick();
            }
        };
    }

    /* renamed from: d */
    public final void m18361d() {
        removeCallbacks(this.f16767b);
    }

    /* renamed from: e */
    public final void m18362e() {
        postDelayed(this.f16767b, ViewConfiguration.getLongPressTimeout());
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f16766a && motionEvent.getActionMasked() == 1) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f16766a && motionEvent.getActionMasked() == 1) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean performLongClick() {
        if (!this.f16766a) {
            this.f16766a = super.performLongClick();
        }
        return this.f16766a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f16766a = false;
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (actionMasked == 0 && isLongClickable()) {
            m18362e();
        }
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
            return zDispatchTouchEvent;
        }
        m18361d();
        return zDispatchTouchEvent;
    }

    public AiLongPressRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16766a = false;
        this.f16767b = new Runnable() { // from class: d8.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f17778a.performLongClick();
            }
        };
    }

    public AiLongPressRelativeLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f16766a = false;
        this.f16767b = new Runnable() { // from class: d8.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f17778a.performLongClick();
            }
        };
    }
}
