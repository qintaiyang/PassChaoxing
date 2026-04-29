package com.umeng.message.proguard;

import android.R;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ViewOnTouchListenerC30992a0 implements View.OnTouchListener {

    /* renamed from: a */
    public final int f119668a;

    /* renamed from: b */
    public final int f119669b;

    /* renamed from: c */
    public final int f119670c;

    /* renamed from: d */
    public final long f119671d;

    /* renamed from: e */
    public final View f119672e;

    /* renamed from: f */
    public final C31219r f119673f;

    /* renamed from: g */
    public int f119674g = 1;

    /* renamed from: h */
    public float f119675h;

    /* renamed from: i */
    public float f119676i;

    /* renamed from: j */
    public boolean f119677j;

    /* renamed from: k */
    public int f119678k;

    /* renamed from: l */
    public VelocityTracker f119679l;

    /* renamed from: m */
    public float f119680m;

    /* renamed from: a */
    public final void m126641a(float f11, float f12, C31274w c31274w) {
        float translationY = this.f119672e.getTranslationY();
        float f13 = f11 - translationY;
        float alpha = this.f119672e.getAlpha();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(this.f119671d);
        valueAnimatorOfFloat.addUpdateListener(new C31285x(this, translationY, f13, alpha, f12 - alpha));
        if (c31274w != null) {
            valueAnimatorOfFloat.addListener(c31274w);
        }
        valueAnimatorOfFloat.start();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        motionEvent.offsetLocation(0.0f, this.f119680m);
        if (this.f119674g < 2) {
            this.f119674g = this.f119672e.getHeight();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f119675h = motionEvent.getRawX();
            this.f119676i = motionEvent.getRawY();
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.f119679l = velocityTrackerObtain;
            velocityTrackerObtain.addMovement(motionEvent);
            return false;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                VelocityTracker velocityTracker = this.f119679l;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                    float rawX = motionEvent.getRawX() - this.f119675h;
                    float rawY = motionEvent.getRawY() - this.f119676i;
                    if (Math.abs(rawY) > this.f119668a && Math.abs(rawX) < Math.abs(rawY) / 2.0f) {
                        this.f119677j = true;
                        this.f119678k = rawX > 0.0f ? this.f119668a : -this.f119668a;
                        this.f119672e.getParent().requestDisallowInterceptTouchEvent(true);
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction((motionEvent.getActionIndex() << 8) | 3);
                        this.f119672e.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (this.f119677j) {
                        float f11 = rawY - this.f119678k;
                        if (f11 > 0.0f) {
                            f11 = 0.0f;
                            rawY = 0.0f;
                        }
                        this.f119680m = rawY;
                        this.f119672e.setTranslationY(f11);
                        this.f119672e.setAlpha(Math.max(0.0f, Math.min(1.0f, 1.0f - ((Math.abs(rawY) * 0.5f) / this.f119674g))));
                        return true;
                    }
                }
            } else if (actionMasked == 3 && this.f119679l != null) {
                m126641a(0.0f, 1.0f, null);
                this.f119679l.recycle();
                this.f119679l = null;
                this.f119680m = 0.0f;
                this.f119675h = 0.0f;
                this.f119676i = 0.0f;
                this.f119677j = false;
            }
        } else if (this.f119679l != null) {
            float rawY2 = motionEvent.getRawY() - this.f119676i;
            this.f119679l.addMovement(motionEvent);
            this.f119679l.computeCurrentVelocity(1000);
            float xVelocity = this.f119679l.getXVelocity();
            float yVelocity = this.f119679l.getYVelocity();
            float fAbs = Math.abs(xVelocity);
            float fAbs2 = Math.abs(yVelocity);
            if ((rawY2 < 0.0f && Math.abs(rawY2) > this.f119674g / 2.0d && this.f119677j) || (this.f119669b <= fAbs2 && fAbs2 <= this.f119670c && fAbs < fAbs2 && this.f119677j && yVelocity < 0.0f && rawY2 < 0.0f)) {
                m126641a(-this.f119674g, 0.0f, new C31274w(this));
            } else if (this.f119677j) {
                m126641a(0.0f, 1.0f, null);
            }
            VelocityTracker velocityTracker2 = this.f119679l;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
            }
            this.f119679l = null;
            this.f119680m = 0.0f;
            this.f119675h = 0.0f;
            this.f119676i = 0.0f;
            this.f119677j = false;
        }
        return false;
    }

    public ViewOnTouchListenerC30992a0(View view, C31219r c31219r) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        this.f119668a = viewConfiguration.getScaledTouchSlop();
        this.f119669b = viewConfiguration.getScaledMinimumFlingVelocity() * 16;
        this.f119670c = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f119671d = view.getContext().getResources().getInteger(R.integer.config_shortAnimTime);
        this.f119672e = view;
        this.f119673f = c31219r;
    }

    /* renamed from: a */
    public static void m126640a(ViewOnTouchListenerC30992a0 viewOnTouchListenerC30992a0) {
        ViewGroup.LayoutParams layoutParams = viewOnTouchListenerC30992a0.f119672e.getLayoutParams();
        int width = viewOnTouchListenerC30992a0.f119672e.getWidth();
        ValueAnimator duration = ValueAnimator.ofInt(width, 1).setDuration(viewOnTouchListenerC30992a0.f119671d);
        duration.addListener(new C31296y(viewOnTouchListenerC30992a0, layoutParams, width));
        duration.addUpdateListener(new C31307z(viewOnTouchListenerC30992a0, layoutParams));
        duration.start();
    }
}
