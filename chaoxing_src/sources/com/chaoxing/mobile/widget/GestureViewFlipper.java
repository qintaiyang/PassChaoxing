package com.chaoxing.mobile.widget;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ViewFlipper;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class GestureViewFlipper extends ViewFlipper {

    /* renamed from: l */
    public static final int f86314l = 0;

    /* renamed from: m */
    public static final int f86315m = 1;

    /* renamed from: n */
    public static final int f86316n = 2;

    /* renamed from: o */
    public static final String f86317o = "GestureViewFlipper";

    /* renamed from: a */
    public float f86318a;

    /* renamed from: b */
    public float f86319b;

    /* renamed from: c */
    public int f86320c;

    /* renamed from: d */
    public Animation f86321d;

    /* renamed from: e */
    public Animation f86322e;

    /* renamed from: f */
    public Animation f86323f;

    /* renamed from: g */
    public Animation f86324g;

    /* renamed from: h */
    public InterfaceC23384c f86325h;

    /* renamed from: i */
    public int f86326i;

    /* renamed from: j */
    public HandlerC23382a f86327j;

    /* renamed from: k */
    public int f86328k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.widget.GestureViewFlipper$a */
    public static class HandlerC23382a extends Handler {
        public static final int ACTION_DOWN = 1;
        public static final int ACTION_UP = 2;
        public static final int MOVE_ENOUGH_Y = 3;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.GestureViewFlipper$b */
    public class AnimationAnimationListenerC23383b implements Animation.AnimationListener {
        public AnimationAnimationListenerC23383b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            GestureViewFlipper.this.setScrollState(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            GestureViewFlipper.this.setScrollState(2);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.widget.GestureViewFlipper$c */
    public interface InterfaceC23384c {
        void onPageSelected(int position);
    }

    public GestureViewFlipper(Context context) {
        super(context);
        this.f86326i = 50;
        this.f86328k = 0;
        m93761b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollState(int newState) {
        if (this.f86328k == newState) {
            return;
        }
        this.f86328k = newState;
    }

    public int getCurrentItem() {
        return this.f86320c;
    }

    public HandlerC23382a getGestureHandler() {
        return this.f86327j;
    }

    public InterfaceC23384c getPageChangeListener() {
        return this.f86325h;
    }

    public void setGestureHandler(HandlerC23382a gestureHandler) {
        this.f86327j = gestureHandler;
    }

    public void setPageChangeListener(InterfaceC23384c mPageChangeListener) {
        this.f86325h = mPageChangeListener;
    }

    /* renamed from: b */
    public final void m93761b(Context context) {
        this.f86321d = AnimationUtils.loadAnimation(getContext(), C25727R.anim.slide_alpha_in_right);
        this.f86322e = AnimationUtils.loadAnimation(getContext(), C25727R.anim.slide_alpha_out_left);
        this.f86323f = AnimationUtils.loadAnimation(getContext(), C25727R.anim.slide_alpha_in_left);
        this.f86324g = AnimationUtils.loadAnimation(getContext(), C25727R.anim.slide_alpha_out_right);
        this.f86321d.setDuration(500L);
        this.f86323f.setDuration(500L);
        this.f86324g.setDuration(500L);
        this.f86322e.setDuration(500L);
        this.f86321d.setAnimationListener(new AnimationAnimationListenerC23383b());
        this.f86323f.setAnimationListener(new AnimationAnimationListenerC23383b());
    }

    /* renamed from: c */
    public void m93762c(int item, boolean withAnim) {
        C6335d.m22919d().mo22907e(f86317o, "setCurrentItem " + item);
        if (item >= 0 && item < getChildCount() && getChildCount() != 0) {
            int i11 = this.f86320c;
            if (item != i11 && withAnim) {
                if (item > i11) {
                    setInAnimation(this.f86321d);
                    setOutAnimation(this.f86322e);
                } else if (item < i11) {
                    setInAnimation(this.f86323f);
                    setOutAnimation(this.f86324g);
                }
            } else {
                setInAnimation(null);
                setOutAnimation(null);
            }
            setDisplayedChild(item);
            InterfaceC23384c interfaceC23384c = this.f86325h;
            if (interfaceC23384c != null) {
                interfaceC23384c.onPageSelected(item);
                return;
            }
            return;
        }
        setScrollState(0);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        int action = ev2.getAction();
        if (action == 2 && this.f86328k != 0) {
            return true;
        }
        float rawX = ev2.getRawX();
        float rawY = ev2.getRawY();
        if (action != 0) {
            if (action == 2) {
                int iAbs = (int) Math.abs(this.f86318a - rawX);
                int iAbs2 = (int) Math.abs(this.f86319b - rawY);
                if (iAbs > this.f86326i && iAbs > iAbs2) {
                    setScrollState(1);
                }
            }
        } else {
            this.f86318a = rawX;
            this.f86319b = rawY;
        }
        if (this.f86328k != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent ev2) {
        HandlerC23382a handlerC23382a;
        int action = ev2.getAction();
        float rawX = (int) ev2.getRawX();
        float rawY = (int) ev2.getRawY();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                    }
                } else {
                    int iAbs = (int) Math.abs(this.f86318a - rawX);
                    int iAbs2 = (int) Math.abs(this.f86319b - rawY);
                    if (iAbs2 > iAbs && iAbs2 > this.f86326i && (handlerC23382a = this.f86327j) != null) {
                        handlerC23382a.sendEmptyMessage(3);
                    }
                    if (iAbs > this.f86326i && iAbs > iAbs2) {
                        setScrollState(1);
                    }
                }
            } else {
                HandlerC23382a handlerC23382a2 = this.f86327j;
                if (handlerC23382a2 != null) {
                    handlerC23382a2.sendEmptyMessage(2);
                }
                int iAbs3 = (int) Math.abs(rawX - this.f86318a);
                int iAbs4 = (int) Math.abs(rawY - this.f86319b);
                if (iAbs3 > this.f86326i && iAbs3 > iAbs4 && this.f86328k == 1) {
                    if (rawX > this.f86318a) {
                        m93762c(this.f86320c - 1, true);
                    } else {
                        m93762c(this.f86320c + 1, true);
                    }
                }
            }
        } else {
            HandlerC23382a handlerC23382a3 = this.f86327j;
            if (handlerC23382a3 != null) {
                handlerC23382a3.sendEmptyMessage(1);
            }
            this.f86318a = rawX;
            this.f86319b = rawY;
        }
        return true;
    }

    @Override // android.widget.ViewAnimator, android.view.ViewGroup
    public void removeAllViews() {
        super.removeAllViews();
    }

    @Override // android.widget.ViewAnimator
    public void setDisplayedChild(int whichChild) {
        super.setDisplayedChild(whichChild);
        this.f86320c = whichChild;
    }

    public GestureViewFlipper(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f86326i = 50;
        this.f86328k = 0;
        m93761b(context);
    }
}
