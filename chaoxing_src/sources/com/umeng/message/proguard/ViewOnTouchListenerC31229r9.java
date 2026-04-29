package com.umeng.message.proguard;

import android.R;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.r9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ViewOnTouchListenerC31229r9 implements View.OnTouchListener {

    /* renamed from: a */
    public final int f120212a;

    /* renamed from: b */
    public final int f120213b;

    /* renamed from: c */
    public final int f120214c;

    /* renamed from: d */
    public final long f120215d;

    /* renamed from: e */
    public final View f120216e;

    /* renamed from: f */
    public final ViewOnClickListenerC31083e6 f120217f;

    /* renamed from: g */
    public int f120218g = 1;

    /* renamed from: h */
    public float f120219h;

    /* renamed from: i */
    public float f120220i;

    /* renamed from: j */
    public boolean f120221j;

    /* renamed from: k */
    public int f120222k;

    /* renamed from: l */
    public VelocityTracker f120223l;

    /* renamed from: m */
    public float f120224m;

    /* renamed from: a */
    public final void m126810a(float f11, float f12, C31225r5 c31225r5) {
        float translationY = this.f120216e.getTranslationY();
        float f13 = f11 - translationY;
        float alpha = this.f120216e.getAlpha();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(this.f120215d);
        valueAnimatorOfFloat.addUpdateListener(new C31226r6(this, translationY, f13, alpha, f12 - alpha));
        if (c31225r5 != null) {
            valueAnimatorOfFloat.addListener(c31225r5);
        }
        valueAnimatorOfFloat.start();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        motionEvent.offsetLocation(0.0f, this.f120224m);
        if (this.f120218g < 2) {
            this.f120218g = this.f120216e.getHeight();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f120219h = motionEvent.getRawX();
            this.f120220i = motionEvent.getRawY();
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.f120223l = velocityTrackerObtain;
            velocityTrackerObtain.addMovement(motionEvent);
            return false;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                VelocityTracker velocityTracker = this.f120223l;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                    float rawX = motionEvent.getRawX() - this.f120219h;
                    float rawY = motionEvent.getRawY() - this.f120220i;
                    if (Math.abs(rawY) > this.f120212a && Math.abs(rawX) < Math.abs(rawY) / 2.0f) {
                        this.f120221j = true;
                        this.f120222k = rawX > 0.0f ? this.f120212a : -this.f120212a;
                        this.f120216e.getParent().requestDisallowInterceptTouchEvent(true);
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction((motionEvent.getActionIndex() << 8) | 3);
                        this.f120216e.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (this.f120221j) {
                        float f11 = rawY - this.f120222k;
                        if (f11 > 0.0f) {
                            f11 = 0.0f;
                            rawY = 0.0f;
                        }
                        this.f120224m = rawY;
                        this.f120216e.setTranslationY(f11);
                        this.f120216e.setAlpha(Math.max(0.0f, Math.min(1.0f, 1.0f - ((Math.abs(rawX) * 2.0f) / this.f120218g))));
                        return true;
                    }
                }
            } else if (actionMasked == 3 && this.f120223l != null) {
                m126810a(0.0f, 1.0f, null);
                this.f120223l.recycle();
                this.f120223l = null;
                this.f120224m = 0.0f;
                this.f120219h = 0.0f;
                this.f120220i = 0.0f;
                this.f120221j = false;
            }
        } else if (this.f120223l != null) {
            float rawY2 = motionEvent.getRawY() - this.f120220i;
            this.f120223l.addMovement(motionEvent);
            this.f120223l.computeCurrentVelocity(1000);
            float xVelocity = this.f120223l.getXVelocity();
            float yVelocity = this.f120223l.getYVelocity();
            float fAbs = Math.abs(xVelocity);
            float fAbs2 = Math.abs(yVelocity);
            if ((rawY2 < 0.0f && Math.abs(rawY2) > this.f120218g / 2.0d && this.f120221j) || (this.f120213b <= fAbs2 && fAbs2 <= this.f120214c && fAbs < fAbs2 && this.f120221j && yVelocity < 0.0f && rawY2 < 0.0f)) {
                m126810a(-this.f120218g, 0.0f, new C31225r5(this));
            } else if (this.f120221j) {
                m126810a(0.0f, 1.0f, null);
            }
            VelocityTracker velocityTracker2 = this.f120223l;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
            }
            this.f120223l = null;
            this.f120224m = 0.0f;
            this.f120219h = 0.0f;
            this.f120220i = 0.0f;
            this.f120221j = false;
        }
        return false;
    }

    public ViewOnTouchListenerC31229r9(C31154l0 c31154l0, ViewOnClickListenerC31083e6 viewOnClickListenerC31083e6) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(c31154l0.getContext());
        this.f120212a = viewConfiguration.getScaledTouchSlop();
        this.f120213b = viewConfiguration.getScaledMinimumFlingVelocity() * 16;
        this.f120214c = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f120215d = c31154l0.getContext().getResources().getInteger(R.integer.config_shortAnimTime);
        this.f120216e = c31154l0;
        this.f120217f = viewOnClickListenerC31083e6;
    }

    /* renamed from: a */
    public static void m126809a(ViewOnTouchListenerC31229r9 viewOnTouchListenerC31229r9) {
        ViewGroup.LayoutParams layoutParams = viewOnTouchListenerC31229r9.f120216e.getLayoutParams();
        int width = viewOnTouchListenerC31229r9.f120216e.getWidth();
        ValueAnimator duration = ValueAnimator.ofInt(width, 1).setDuration(viewOnTouchListenerC31229r9.f120215d);
        duration.addListener(new C31227r7(viewOnTouchListenerC31229r9, layoutParams, width));
        duration.addUpdateListener(new C31228r8(viewOnTouchListenerC31229r9, layoutParams));
        duration.start();
    }
}
