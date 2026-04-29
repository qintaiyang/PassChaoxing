package com.chaoxing.aivoiceui.p209ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiLongPressRelativeLayout extends RelativeLayout {

    /* renamed from: a */
    public boolean f18493a;

    /* renamed from: b */
    public final Runnable f18494b;

    public AiLongPressRelativeLayout(Context context) {
        super(context);
        this.f18493a = false;
        this.f18494b = new Runnable() { // from class: d8.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f125463a.performLongClick();
            }
        };
    }

    /* renamed from: d */
    public final void m21610d() {
        removeCallbacks(this.f18494b);
    }

    /* renamed from: e */
    public final void m21611e() {
        postDelayed(this.f18494b, ViewConfiguration.getLongPressTimeout());
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f18493a && motionEvent.getActionMasked() == 1) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f18493a && motionEvent.getActionMasked() == 1) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean performLongClick() {
        if (!this.f18493a) {
            this.f18493a = super.performLongClick();
        }
        return this.f18493a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f18493a = false;
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (actionMasked == 0 && isLongClickable()) {
            m21611e();
        }
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
            return zDispatchTouchEvent;
        }
        m21610d();
        return zDispatchTouchEvent;
    }

    public AiLongPressRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18493a = false;
        this.f18494b = new Runnable() { // from class: d8.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f125463a.performLongClick();
            }
        };
    }

    public AiLongPressRelativeLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18493a = false;
        this.f18494b = new Runnable() { // from class: d8.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f125463a.performLongClick();
            }
        };
    }
}
