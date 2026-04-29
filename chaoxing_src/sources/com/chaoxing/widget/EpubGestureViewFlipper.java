package com.chaoxing.widget;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ViewFlipper;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.res.C6447R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EpubGestureViewFlipper extends ViewFlipper {
    public static final int SCROLL_STATE_FLIPPING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_MOVING = 2;
    private static final String TAG = "EpubGestureViewFlipper";
    private GestureHandler gestureHandler;
    private Animation leftInAnim;
    private Animation leftOutAnim;
    private int mCurItem;
    private float mLastX;
    private float mLastY;
    private OnViewFlipperPageChangeListener mPageChangeListener;
    private int mScrollState;
    private int mTouchSlop;
    private Animation rightInAnim;
    private Animation rightOutAnim;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class GestureHandler extends Handler {
        public static final int ACTION_DOWN = 1;
        public static final int ACTION_UP = 2;
        public static final int MOVE_ENOUGH_Y = 3;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class MoveAnimListener implements Animation.AnimationListener {
        public MoveAnimListener() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            EpubGestureViewFlipper.this.setScrollState(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            EpubGestureViewFlipper.this.setScrollState(2);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnViewFlipperPageChangeListener {
        void onPageSelected(int position);
    }

    public EpubGestureViewFlipper(Context context) {
        super(context);
        this.mTouchSlop = 50;
        this.mScrollState = 0;
        initView(context);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev2) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollState(int newState) {
        if (this.mScrollState == newState) {
            return;
        }
        this.mScrollState = newState;
    }

    public int getCurrentItem() {
        return this.mCurItem;
    }

    public GestureHandler getGestureHandler() {
        return this.gestureHandler;
    }

    public OnViewFlipperPageChangeListener getPageChangeListener() {
        return this.mPageChangeListener;
    }

    public void setGestureHandler(GestureHandler gestureHandler) {
        this.gestureHandler = gestureHandler;
    }

    public void setPageChangeListener(OnViewFlipperPageChangeListener mPageChangeListener) {
        this.mPageChangeListener = mPageChangeListener;
    }

    private void initView(Context context) {
        this.rightInAnim = AnimationUtils.loadAnimation(getContext(), C6447R.anim.cx_slide_in_right);
        this.leftOutAnim = AnimationUtils.loadAnimation(getContext(), C6447R.anim.cx_slide_out_left);
        this.leftInAnim = AnimationUtils.loadAnimation(getContext(), C25727R.anim.slide_in_left);
        this.rightOutAnim = AnimationUtils.loadAnimation(getContext(), C25727R.anim.slide_out_right);
        this.rightInAnim.setDuration(250L);
        this.leftInAnim.setDuration(250L);
        this.rightOutAnim.setDuration(250L);
        this.leftOutAnim.setDuration(250L);
    }

    @Override // android.widget.ViewAnimator, android.view.ViewGroup
    public void removeAllViews() {
        super.removeAllViews();
    }

    public void setCurrentItem(int item, boolean withAnim) {
        C6335d.m22919d().mo22907e(TAG, "setCurrentItem " + item);
        if (item >= 0 && item < getChildCount() && getChildCount() != 0) {
            int i11 = this.mCurItem;
            if (item != i11 && withAnim) {
                if (item > i11) {
                    setInAnimation(this.rightInAnim);
                    setOutAnimation(this.leftOutAnim);
                } else if (item < i11) {
                    setInAnimation(this.leftInAnim);
                    setOutAnimation(this.rightOutAnim);
                }
            } else {
                setInAnimation(null);
                setOutAnimation(null);
            }
            setDisplayedChild(item);
            OnViewFlipperPageChangeListener onViewFlipperPageChangeListener = this.mPageChangeListener;
            if (onViewFlipperPageChangeListener != null) {
                onViewFlipperPageChangeListener.onPageSelected(item);
            }
        }
    }

    @Override // android.widget.ViewAnimator
    public void setDisplayedChild(int whichChild) {
        super.setDisplayedChild(whichChild);
        this.mCurItem = whichChild;
    }

    public EpubGestureViewFlipper(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mTouchSlop = 50;
        this.mScrollState = 0;
        initView(context);
    }
}
