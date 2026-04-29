package com.chaoxing.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Panel extends LinearLayout {
    public static final int BOTTOM = 1;
    public static final int LEFT = 2;
    public static final int RIGHT = 3;
    private static final String TAG = "Panel";
    public static final int TOP = 0;
    private Animation.AnimationListener animationListener;
    View.OnClickListener clickListener;
    private boolean isChangeHandle;
    private boolean isTranslated;
    private boolean mBringToFront;
    private Drawable mClosedHandle;
    private View mContent;
    private int mContentHeight;
    private int mContentId;
    private int mContentWidth;
    private int mDuration;
    private GestureDetector mGestureDetector;
    private PanelOnGestureListener mGestureListener;
    private View mHandle;
    private int mHandleId;
    private Interpolator mInterpolator;
    private boolean mIsShrinking;
    private boolean mLinearFlying;
    private Drawable mOpenedHandle;
    private int mOrientation;
    private int mPosition;
    private State mState;
    private float mTrackX;
    private float mTrackY;
    private float mVelocity;
    private float mWeight;
    private OnPanelListener panelListener;
    Runnable startAnimation;
    View.OnTouchListener touchListener;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnPanelListener {
        void onPanelClosed(Panel panel);

        void onPanelOpened(Panel panel);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class PanelOnGestureListener implements GestureDetector.OnGestureListener {
        float scrollX;
        float scrollY;

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e11) {
            return false;
        }

        public void setScroll(int initScrollX, int initScrollY) {
            this.scrollX = initScrollX;
            this.scrollY = initScrollY;
        }

        public PanelOnGestureListener() {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            if (Panel.this.mContent == null) {
                return true;
            }
            this.scrollY = 0.0f;
            this.scrollX = 0.0f;
            Panel.this.initChange();
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
            if (Panel.this.mContent == null) {
                return true;
            }
            Panel.this.mState = State.FLYING;
            Panel panel = Panel.this;
            if (panel.mOrientation == 1) {
                velocityX = velocityY;
            }
            panel.mVelocity = velocityX;
            Panel panel2 = Panel.this;
            panel2.post(panel2.startAnimation);
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            float fEnsureRange;
            float fEnsureRange2;
            if (Panel.this.mContent == null) {
                return true;
            }
            Panel.this.mState = State.TRACKING;
            float f11 = 0.0f;
            if (Panel.this.mOrientation == 1) {
                this.scrollY -= distanceY;
                if (Panel.this.mPosition == 0) {
                    Panel panel = Panel.this;
                    fEnsureRange2 = panel.ensureRange(this.scrollY, -panel.mContentHeight, 0);
                } else {
                    Panel panel2 = Panel.this;
                    fEnsureRange2 = panel2.ensureRange(this.scrollY, 0, panel2.mContentHeight);
                }
            } else {
                this.scrollX -= distanceX;
                if (Panel.this.mPosition == 2) {
                    Panel panel3 = Panel.this;
                    fEnsureRange = panel3.ensureRange(this.scrollX, -panel3.mContentWidth, 0);
                } else {
                    Panel panel4 = Panel.this;
                    fEnsureRange = panel4.ensureRange(this.scrollX, 0, panel4.mContentWidth);
                }
                f11 = fEnsureRange;
                fEnsureRange2 = 0.0f;
            }
            if (f11 != Panel.this.mTrackX || fEnsureRange2 != Panel.this.mTrackY) {
                Panel.this.mTrackX = f11;
                Panel.this.mTrackY = fEnsureRange2;
                Panel.this.invalidate();
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e11) {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent e11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum State {
        ABOUT_TO_ANIMATE,
        ANIMATING,
        READY,
        TRACKING,
        FLYING
    }

    public Panel(Context context) {
        super(context);
        this.isChangeHandle = true;
        this.isTranslated = false;
        this.touchListener = new View.OnTouchListener() { // from class: com.chaoxing.widget.Panel.1
            int initX;
            int initY;
            boolean setInitialPosition;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v11, MotionEvent event) {
                return false;
            }
        };
        this.clickListener = new View.OnClickListener() { // from class: com.chaoxing.widget.Panel.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                NBSActionInstrumentation.onClickEventExit();
            }
        };
        this.startAnimation = new Runnable() { // from class: com.chaoxing.widget.Panel.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                int i11;
                int iAbs;
                int i12;
                int i13;
                int i14;
                boolean z11;
                boolean z12;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (Panel.this.mContent != null) {
                    State state = Panel.this.mState;
                    State state2 = State.FLYING;
                    int i15 = 0;
                    if (state == state2) {
                        Panel panel = Panel.this;
                        if (panel.mPosition != 0 && Panel.this.mPosition != 2) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (Panel.this.mVelocity > 0.0f) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        panel.mIsShrinking = z11 ^ z12;
                    }
                    if (Panel.this.mOrientation == 1) {
                        i12 = Panel.this.mContentHeight;
                        if (!Panel.this.mIsShrinking) {
                            if (Panel.this.mPosition == 0) {
                                i12 = -i12;
                            }
                            i14 = 0;
                        } else {
                            if (Panel.this.mPosition == 0) {
                                i12 = -i12;
                            }
                            i14 = i12;
                            i12 = 0;
                        }
                        if (Panel.this.mState == State.TRACKING) {
                            if (Math.abs(Panel.this.mTrackY - i12) < Math.abs(Panel.this.mTrackY - i14)) {
                                Panel panel2 = Panel.this;
                                panel2.mIsShrinking = true ^ panel2.mIsShrinking;
                            } else {
                                i12 = i14;
                            }
                            i14 = i12;
                            i12 = (int) Panel.this.mTrackY;
                        } else if (Panel.this.mState == state2) {
                            i12 = (int) Panel.this.mTrackY;
                        }
                        if (Panel.this.mState == state2 && Panel.this.mLinearFlying) {
                            iAbs = Math.max((int) (Math.abs((i14 - i12) / Panel.this.mVelocity) * 1000.0f), 20);
                        } else {
                            iAbs = (Panel.this.mDuration * Math.abs(i14 - i12)) / Panel.this.mContentHeight;
                        }
                        i13 = i14;
                        i11 = 0;
                    } else {
                        int i16 = Panel.this.mContentWidth;
                        if (!Panel.this.mIsShrinking) {
                            if (Panel.this.mPosition == 2) {
                                i16 = -i16;
                            }
                            i11 = 0;
                        } else {
                            if (Panel.this.mPosition == 2) {
                                i16 = -i16;
                            }
                            i11 = i16;
                            i16 = 0;
                        }
                        if (Panel.this.mState == State.TRACKING) {
                            if (Math.abs(Panel.this.mTrackX - i16) < Math.abs(Panel.this.mTrackX - i11)) {
                                Panel panel3 = Panel.this;
                                panel3.mIsShrinking = true ^ panel3.mIsShrinking;
                            } else {
                                i16 = i11;
                            }
                            i11 = i16;
                            i16 = (int) Panel.this.mTrackX;
                        } else if (Panel.this.mState == state2) {
                            i16 = (int) Panel.this.mTrackX;
                        }
                        if (Panel.this.mState == state2 && Panel.this.mLinearFlying) {
                            iAbs = Math.max((int) (Math.abs((i11 - i16) / Panel.this.mVelocity) * 1000.0f), 20);
                        } else {
                            iAbs = (Panel.this.mDuration * Math.abs(i11 - i16)) / Panel.this.mContentWidth;
                        }
                        i15 = i16;
                        i12 = 0;
                        i13 = 0;
                    }
                    Panel panel4 = Panel.this;
                    panel4.mTrackX = panel4.mTrackY = 0.0f;
                    if (iAbs == 0) {
                        Panel.this.mState = State.READY;
                        if (Panel.this.mIsShrinking) {
                            Panel.this.mContent.setVisibility(8);
                        }
                        Panel.this.postProcess();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    TranslateAnimation translateAnimation = new TranslateAnimation(i15, i11, i12, i13);
                    translateAnimation.setDuration(iAbs);
                    translateAnimation.setAnimationListener(Panel.this.animationListener);
                    if (Panel.this.mState == state2 && Panel.this.mLinearFlying) {
                        translateAnimation.setInterpolator(new LinearInterpolator());
                    } else if (Panel.this.mInterpolator != null) {
                        translateAnimation.setInterpolator(Panel.this.mInterpolator);
                    }
                    Panel.this.startAnimation(translateAnimation);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        this.animationListener = new Animation.AnimationListener() { // from class: com.chaoxing.widget.Panel.4
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                Panel.this.mState = State.READY;
                if (Panel.this.mIsShrinking) {
                    Panel.this.mContent.setVisibility(8);
                }
                Panel.this.postProcess();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                Panel.this.mState = State.ANIMATING;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float ensureRange(float v11, int min, int max) {
        return Math.min(Math.max(v11, min), max);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postProcess() {
        Drawable drawable;
        Drawable drawable2;
        boolean z11 = this.mIsShrinking;
        if (z11 && (drawable2 = this.mClosedHandle) != null && this.isChangeHandle) {
            this.mHandle.setBackgroundDrawable(drawable2);
        } else if (!z11 && (drawable = this.mOpenedHandle) != null && this.isChangeHandle) {
            this.mHandle.setBackgroundDrawable(drawable);
        }
        OnPanelListener onPanelListener = this.panelListener;
        if (onPanelListener != null) {
            if (this.mIsShrinking) {
                onPanelListener.onPanelClosed(this);
            } else {
                onPanelListener.onPanelOpened(this);
            }
        }
    }

    public View getContent() {
        return this.mContent;
    }

    public View getHandle() {
        return this.mHandle;
    }

    public boolean initChange() {
        View view = this.mContent;
        if (view == null) {
            return true;
        }
        if (this.mState != State.READY) {
            return false;
        }
        this.mState = State.ABOUT_TO_ANIMATE;
        boolean z11 = view.getVisibility() == 0;
        this.mIsShrinking = z11;
        if (!z11) {
            this.mContent.setVisibility(0);
            this.isTranslated = false;
        }
        return true;
    }

    public boolean isOpen() {
        View view = this.mContent;
        return view != null && view.getVisibility() == 0;
    }

    public void setChangeHandle(boolean isChangeHandle) {
        this.isChangeHandle = isChangeHandle;
    }

    public void setInterpolator(Interpolator i11) {
        this.mInterpolator = i11;
    }

    public void setOnPanelListener(OnPanelListener onPanelListener) {
        this.panelListener = onPanelListener;
    }

    public boolean setOpen(boolean open, boolean animate) {
        if (this.mContent == null || this.mState != State.READY || !(isOpen() ^ open)) {
            return false;
        }
        this.mIsShrinking = !open;
        if (!animate) {
            this.mContent.setVisibility(open ? 0 : 8);
            this.isTranslated = false;
            postProcess();
            return true;
        }
        this.mState = State.ABOUT_TO_ANIMATE;
        if (open) {
            this.mContent.setVisibility(0);
            this.isTranslated = false;
        }
        post(this.startAnimation);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        super.onLayout(changed, l11, t11, r11, b11);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    public Panel(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.isChangeHandle = true;
        this.isTranslated = false;
        this.touchListener = new View.OnTouchListener() { // from class: com.chaoxing.widget.Panel.1
            int initX;
            int initY;
            boolean setInitialPosition;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v11, MotionEvent event) {
                return false;
            }
        };
        this.clickListener = new View.OnClickListener() { // from class: com.chaoxing.widget.Panel.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                NBSActionInstrumentation.onClickEventExit();
            }
        };
        this.startAnimation = new Runnable() { // from class: com.chaoxing.widget.Panel.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                int i11;
                int iAbs;
                int i12;
                int i13;
                int i14;
                boolean z11;
                boolean z12;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (Panel.this.mContent != null) {
                    State state = Panel.this.mState;
                    State state2 = State.FLYING;
                    int i15 = 0;
                    if (state == state2) {
                        Panel panel = Panel.this;
                        if (panel.mPosition != 0 && Panel.this.mPosition != 2) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (Panel.this.mVelocity > 0.0f) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        panel.mIsShrinking = z11 ^ z12;
                    }
                    if (Panel.this.mOrientation == 1) {
                        i12 = Panel.this.mContentHeight;
                        if (!Panel.this.mIsShrinking) {
                            if (Panel.this.mPosition == 0) {
                                i12 = -i12;
                            }
                            i14 = 0;
                        } else {
                            if (Panel.this.mPosition == 0) {
                                i12 = -i12;
                            }
                            i14 = i12;
                            i12 = 0;
                        }
                        if (Panel.this.mState == State.TRACKING) {
                            if (Math.abs(Panel.this.mTrackY - i12) < Math.abs(Panel.this.mTrackY - i14)) {
                                Panel panel2 = Panel.this;
                                panel2.mIsShrinking = true ^ panel2.mIsShrinking;
                            } else {
                                i12 = i14;
                            }
                            i14 = i12;
                            i12 = (int) Panel.this.mTrackY;
                        } else if (Panel.this.mState == state2) {
                            i12 = (int) Panel.this.mTrackY;
                        }
                        if (Panel.this.mState == state2 && Panel.this.mLinearFlying) {
                            iAbs = Math.max((int) (Math.abs((i14 - i12) / Panel.this.mVelocity) * 1000.0f), 20);
                        } else {
                            iAbs = (Panel.this.mDuration * Math.abs(i14 - i12)) / Panel.this.mContentHeight;
                        }
                        i13 = i14;
                        i11 = 0;
                    } else {
                        int i16 = Panel.this.mContentWidth;
                        if (!Panel.this.mIsShrinking) {
                            if (Panel.this.mPosition == 2) {
                                i16 = -i16;
                            }
                            i11 = 0;
                        } else {
                            if (Panel.this.mPosition == 2) {
                                i16 = -i16;
                            }
                            i11 = i16;
                            i16 = 0;
                        }
                        if (Panel.this.mState == State.TRACKING) {
                            if (Math.abs(Panel.this.mTrackX - i16) < Math.abs(Panel.this.mTrackX - i11)) {
                                Panel panel3 = Panel.this;
                                panel3.mIsShrinking = true ^ panel3.mIsShrinking;
                            } else {
                                i16 = i11;
                            }
                            i11 = i16;
                            i16 = (int) Panel.this.mTrackX;
                        } else if (Panel.this.mState == state2) {
                            i16 = (int) Panel.this.mTrackX;
                        }
                        if (Panel.this.mState == state2 && Panel.this.mLinearFlying) {
                            iAbs = Math.max((int) (Math.abs((i11 - i16) / Panel.this.mVelocity) * 1000.0f), 20);
                        } else {
                            iAbs = (Panel.this.mDuration * Math.abs(i11 - i16)) / Panel.this.mContentWidth;
                        }
                        i15 = i16;
                        i12 = 0;
                        i13 = 0;
                    }
                    Panel panel4 = Panel.this;
                    panel4.mTrackX = panel4.mTrackY = 0.0f;
                    if (iAbs == 0) {
                        Panel.this.mState = State.READY;
                        if (Panel.this.mIsShrinking) {
                            Panel.this.mContent.setVisibility(8);
                        }
                        Panel.this.postProcess();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    TranslateAnimation translateAnimation = new TranslateAnimation(i15, i11, i12, i13);
                    translateAnimation.setDuration(iAbs);
                    translateAnimation.setAnimationListener(Panel.this.animationListener);
                    if (Panel.this.mState == state2 && Panel.this.mLinearFlying) {
                        translateAnimation.setInterpolator(new LinearInterpolator());
                    } else if (Panel.this.mInterpolator != null) {
                        translateAnimation.setInterpolator(Panel.this.mInterpolator);
                    }
                    Panel.this.startAnimation(translateAnimation);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        this.animationListener = new Animation.AnimationListener() { // from class: com.chaoxing.widget.Panel.4
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                Panel.this.mState = State.READY;
                if (Panel.this.mIsShrinking) {
                    Panel.this.mContent.setVisibility(8);
                }
                Panel.this.postProcess();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                Panel.this.mState = State.ANIMATING;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.Panel);
        this.mDuration = typedArrayObtainStyledAttributes.getInteger(C25727R.styleable.Panel_animation_Duration, 750);
        this.mPosition = typedArrayObtainStyledAttributes.getInteger(C25727R.styleable.Panel_position, 1);
        this.mLinearFlying = typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.Panel_linearFlying, false);
        float fraction = typedArrayObtainStyledAttributes.getFraction(C25727R.styleable.Panel_weight, 0, 1, 0.0f);
        this.mWeight = fraction;
        if (fraction < 0.0f || fraction > 1.0f) {
            this.mWeight = 0.0f;
            C6335d.m22919d().mo22911w(TAG, typedArrayObtainStyledAttributes.getPositionDescription() + ": weight must be > 0 and <= 1");
        }
        this.mOpenedHandle = typedArrayObtainStyledAttributes.getDrawable(C25727R.styleable.Panel_openedHandle);
        this.mClosedHandle = typedArrayObtainStyledAttributes.getDrawable(C25727R.styleable.Panel_closedHandle);
        typedArrayObtainStyledAttributes.recycle();
        int i11 = this.mPosition;
        int i12 = (i11 == 0 || i11 == 1) ? 1 : 0;
        this.mOrientation = i12;
        setOrientation(i12);
        this.mState = State.READY;
        this.mGestureListener = new PanelOnGestureListener();
        GestureDetector gestureDetector = new GestureDetector((Context) null, this.mGestureListener);
        this.mGestureDetector = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        setBaselineAligned(true);
    }
}
