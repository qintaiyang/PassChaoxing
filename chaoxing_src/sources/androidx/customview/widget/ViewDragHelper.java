package androidx.customview.widget;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.view.ViewCompat;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ViewDragHelper {
    private static final int BASE_SETTLE_DURATION = 256;
    public static final int DIRECTION_ALL = 3;
    public static final int DIRECTION_HORIZONTAL = 1;
    public static final int DIRECTION_VERTICAL = 2;
    public static final int EDGE_ALL = 15;
    public static final int EDGE_BOTTOM = 8;
    public static final int EDGE_LEFT = 1;
    public static final int EDGE_RIGHT = 2;
    private static final int EDGE_SIZE = 20;
    public static final int EDGE_TOP = 4;
    public static final int INVALID_POINTER = -1;
    private static final int MAX_SETTLE_DURATION = 600;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    private static final String TAG = "ViewDragHelper";
    private static final Interpolator sInterpolator = new Interpolator() { // from class: androidx.customview.widget.ViewDragHelper.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            float f12 = f11 - 1.0f;
            return (f12 * f12 * f12 * f12 * f12) + 1.0f;
        }
    };
    private final Callback mCallback;
    private View mCapturedView;
    private final int mDefaultEdgeSize;
    private int mDragState;
    private int[] mEdgeDragsInProgress;
    private int[] mEdgeDragsLocked;
    private int mEdgeSize;
    private int[] mInitialEdgesTouched;
    private float[] mInitialMotionX;
    private float[] mInitialMotionY;
    private float[] mLastMotionX;
    private float[] mLastMotionY;
    private float mMaxVelocity;
    private float mMinVelocity;
    private final ViewGroup mParentView;
    private int mPointersDown;
    private boolean mReleaseInProgress;
    private OverScroller mScroller;
    private int mTouchSlop;
    private int mTrackingEdges;
    private VelocityTracker mVelocityTracker;
    private int mActivePointerId = -1;
    private final Runnable mSetIdleRunnable = new Runnable() { // from class: androidx.customview.widget.ViewDragHelper.2
        @Override // java.lang.Runnable
        public void run() {
            ViewDragHelper.this.setDragState(0);
        }
    };

    private boolean checkTouchSlop(View view, float f11, float f12) {
        if (view == null) {
            return false;
        }
        boolean z11 = this.mCallback.getViewHorizontalDragRange(view) > 0;
        boolean z12 = this.mCallback.getViewVerticalDragRange(view) > 0;
        if (!z11 || !z12) {
            return z11 ? Math.abs(f11) > ((float) this.mTouchSlop) : z12 && Math.abs(f12) > ((float) this.mTouchSlop);
        }
        float f13 = (f11 * f11) + (f12 * f12);
        int i11 = this.mTouchSlop;
        return f13 > ((float) (i11 * i11));
    }

    private int clampMag(int i11, int i12, int i13) {
        int iAbs = Math.abs(i11);
        if (iAbs < i12) {
            return 0;
        }
        return iAbs > i13 ? i11 > 0 ? i13 : -i13 : i11;
    }

    private void clearMotionHistory() {
        float[] fArr = this.mInitialMotionX;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.mInitialMotionY, 0.0f);
        Arrays.fill(this.mLastMotionX, 0.0f);
        Arrays.fill(this.mLastMotionY, 0.0f);
        Arrays.fill(this.mInitialEdgesTouched, 0);
        Arrays.fill(this.mEdgeDragsInProgress, 0);
        Arrays.fill(this.mEdgeDragsLocked, 0);
        this.mPointersDown = 0;
    }

    public static ViewDragHelper create(@NonNull ViewGroup viewGroup, @NonNull Callback callback) {
        return new ViewDragHelper(viewGroup.getContext(), viewGroup, callback);
    }

    private void dispatchViewReleased(float f11, float f12) {
        this.mReleaseInProgress = true;
        this.mCallback.onViewReleased(this.mCapturedView, f11, f12);
        this.mReleaseInProgress = false;
        if (this.mDragState == 1) {
            setDragState(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.customview.widget.ViewDragHelper$Callback] */
    private void reportNewEdgeDrags(float f11, float f12, int i11) {
        boolean zCheckNewEdgeDrag = checkNewEdgeDrag(f11, f12, i11, 1);
        boolean z11 = zCheckNewEdgeDrag;
        if (checkNewEdgeDrag(f12, f11, i11, 4)) {
            z11 = (zCheckNewEdgeDrag ? 1 : 0) | 4;
        }
        boolean z12 = z11;
        if (checkNewEdgeDrag(f11, f12, i11, 2)) {
            z12 = (z11 ? 1 : 0) | 2;
        }
        ?? r02 = z12;
        if (checkNewEdgeDrag(f12, f11, i11, 8)) {
            r02 = (z12 ? 1 : 0) | 8;
        }
        if (r02 != 0) {
            int[] iArr = this.mEdgeDragsInProgress;
            iArr[i11] = iArr[i11] | r02;
            this.mCallback.onEdgeDragStarted(r02, i11);
        }
    }

    public void cancel() {
        this.mActivePointerId = -1;
        clearMotionHistory();
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    public boolean isEdgeTouched(int i11) {
        int length = this.mInitialEdgesTouched.length;
        for (int i12 = 0; i12 < length; i12++) {
            if (isEdgeTouched(i11, i12)) {
                return true;
            }
        }
        return false;
    }

    public boolean isViewUnder(@Nullable View view, int i11, int i12) {
        return view != null && i11 >= view.getLeft() && i11 < view.getRight() && i12 >= view.getTop() && i12 < view.getBottom();
    }

    private float clampMag(float f11, float f12, float f13) {
        float fAbs = Math.abs(f11);
        if (fAbs < f12) {
            return 0.0f;
        }
        return fAbs > f13 ? f11 > 0.0f ? f13 : -f13 : f11;
    }

    private int computeAxisDuration(int i11, int i12, int i13) {
        if (i11 == 0) {
            return 0;
        }
        int width = this.mParentView.getWidth();
        float f11 = width / 2;
        float fDistanceInfluenceForSnapDuration = f11 + (distanceInfluenceForSnapDuration(Math.min(1.0f, Math.abs(i11) / width)) * f11);
        int iAbs = Math.abs(i12);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fDistanceInfluenceForSnapDuration / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i11) / i13) + 1.0f) * 256.0f), 600);
    }

    private int computeSettleDuration(View view, int i11, int i12, int i13, int i14) {
        float f11;
        float f12;
        float f13;
        float f14;
        int iClampMag = clampMag(i13, (int) this.mMinVelocity, (int) this.mMaxVelocity);
        int iClampMag2 = clampMag(i14, (int) this.mMinVelocity, (int) this.mMaxVelocity);
        int iAbs = Math.abs(i11);
        int iAbs2 = Math.abs(i12);
        int iAbs3 = Math.abs(iClampMag);
        int iAbs4 = Math.abs(iClampMag2);
        int i15 = iAbs3 + iAbs4;
        int i16 = iAbs + iAbs2;
        if (iClampMag != 0) {
            f11 = iAbs3;
            f12 = i15;
        } else {
            f11 = iAbs;
            f12 = i16;
        }
        float f15 = f11 / f12;
        if (iClampMag2 != 0) {
            f13 = iAbs4;
            f14 = i15;
        } else {
            f13 = iAbs2;
            f14 = i16;
        }
        return (int) ((computeAxisDuration(i11, iClampMag, this.mCallback.getViewHorizontalDragRange(view)) * f15) + (computeAxisDuration(i12, iClampMag2, this.mCallback.getViewVerticalDragRange(view)) * (f13 / f14)));
    }

    public static ViewDragHelper create(@NonNull ViewGroup viewGroup, float f11, @NonNull Callback callback) {
        ViewDragHelper viewDragHelperCreate = create(viewGroup, callback);
        viewDragHelperCreate.mTouchSlop = (int) (viewDragHelperCreate.mTouchSlop * (1.0f / f11));
        return viewDragHelperCreate;
    }

    private float distanceInfluenceForSnapDuration(float f11) {
        return (float) Math.sin((f11 - 0.5f) * 0.47123894f);
    }

    private void dragTo(int i11, int i12, int i13, int i14) {
        int left = this.mCapturedView.getLeft();
        int top2 = this.mCapturedView.getTop();
        if (i13 != 0) {
            i11 = this.mCallback.clampViewPositionHorizontal(this.mCapturedView, i11, i13);
            ViewCompat.offsetLeftAndRight(this.mCapturedView, i11 - left);
        }
        int i15 = i11;
        if (i14 != 0) {
            i12 = this.mCallback.clampViewPositionVertical(this.mCapturedView, i12, i14);
            ViewCompat.offsetTopAndBottom(this.mCapturedView, i12 - top2);
        }
        int i16 = i12;
        if (i13 == 0 && i14 == 0) {
            return;
        }
        this.mCallback.onViewPositionChanged(this.mCapturedView, i15, i16, i15 - left, i16 - top2);
    }

    private void ensureMotionHistorySizeForId(int i11) {
        float[] fArr = this.mInitialMotionX;
        if (fArr == null || fArr.length <= i11) {
            int i12 = i11 + 1;
            float[] fArr2 = new float[i12];
            float[] fArr3 = new float[i12];
            float[] fArr4 = new float[i12];
            float[] fArr5 = new float[i12];
            int[] iArr = new int[i12];
            int[] iArr2 = new int[i12];
            int[] iArr3 = new int[i12];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.mInitialMotionY;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.mLastMotionX;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.mLastMotionY;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.mInitialEdgesTouched;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.mEdgeDragsInProgress;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.mEdgeDragsLocked;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.mInitialMotionX = fArr2;
            this.mInitialMotionY = fArr3;
            this.mLastMotionX = fArr4;
            this.mLastMotionY = fArr5;
            this.mInitialEdgesTouched = iArr;
            this.mEdgeDragsInProgress = iArr2;
            this.mEdgeDragsLocked = iArr3;
        }
    }

    private boolean forceSettleCapturedViewAt(int i11, int i12, int i13, int i14) {
        int left = this.mCapturedView.getLeft();
        int top2 = this.mCapturedView.getTop();
        int i15 = i11 - left;
        int i16 = i12 - top2;
        if (i15 == 0 && i16 == 0) {
            this.mScroller.abortAnimation();
            setDragState(0);
            return false;
        }
        this.mScroller.startScroll(left, top2, i15, i16, computeSettleDuration(this.mCapturedView, i15, i16, i13, i14));
        setDragState(2);
        return true;
    }

    private int getEdgesTouched(int i11, int i12) {
        int i13 = i11 < this.mParentView.getLeft() + this.mEdgeSize ? 1 : 0;
        if (i12 < this.mParentView.getTop() + this.mEdgeSize) {
            i13 |= 4;
        }
        if (i11 > this.mParentView.getRight() - this.mEdgeSize) {
            i13 |= 2;
        }
        return i12 > this.mParentView.getBottom() - this.mEdgeSize ? i13 | 8 : i13;
    }

    private void releaseViewForPointerUp() {
        this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxVelocity);
        dispatchViewReleased(clampMag(this.mVelocityTracker.getXVelocity(this.mActivePointerId), this.mMinVelocity, this.mMaxVelocity), clampMag(this.mVelocityTracker.getYVelocity(this.mActivePointerId), this.mMinVelocity, this.mMaxVelocity));
    }

    public boolean canScroll(@NonNull View view, boolean z11, int i11, int i12, int i13, int i14) {
        int i15;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i16 = i13 + scrollX;
                if (i16 >= childAt.getLeft() && i16 < childAt.getRight() && (i15 = i14 + scrollY) >= childAt.getTop() && i15 < childAt.getBottom() && canScroll(childAt, true, i11, i12, i16 - childAt.getLeft(), i15 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (z11) {
            return view.canScrollHorizontally(-i11) || view.canScrollVertically(-i12);
        }
        return false;
    }

    public boolean continueSettling(boolean z11) {
        if (this.mDragState == 2) {
            boolean zComputeScrollOffset = this.mScroller.computeScrollOffset();
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            int left = currX - this.mCapturedView.getLeft();
            int top2 = currY - this.mCapturedView.getTop();
            if (left != 0) {
                ViewCompat.offsetLeftAndRight(this.mCapturedView, left);
            }
            if (top2 != 0) {
                ViewCompat.offsetTopAndBottom(this.mCapturedView, top2);
            }
            if (left != 0 || top2 != 0) {
                this.mCallback.onViewPositionChanged(this.mCapturedView, currX, currY, left, top2);
            }
            if (zComputeScrollOffset && currX == this.mScroller.getFinalX() && currY == this.mScroller.getFinalY()) {
                this.mScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z11) {
                    this.mParentView.post(this.mSetIdleRunnable);
                } else {
                    setDragState(0);
                }
            }
        }
        return this.mDragState == 2;
    }

    @Nullable
    public View findTopChildUnder(int i11, int i12) {
        for (int childCount = this.mParentView.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.mParentView.getChildAt(this.mCallback.getOrderedChildIndex(childCount));
            if (i11 >= childAt.getLeft() && i11 < childAt.getRight() && i12 >= childAt.getTop() && i12 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public void flingCapturedView(int i11, int i12, int i13, int i14) {
        if (!this.mReleaseInProgress) {
            throw new IllegalStateException("Cannot flingCapturedView outside of a call to Callback#onViewReleased");
        }
        this.mScroller.fling(this.mCapturedView.getLeft(), this.mCapturedView.getTop(), (int) this.mVelocityTracker.getXVelocity(this.mActivePointerId), (int) this.mVelocityTracker.getYVelocity(this.mActivePointerId), i11, i13, i12, i14);
        setDragState(2);
    }

    public int getActivePointerId() {
        return this.mActivePointerId;
    }

    @Nullable
    public View getCapturedView() {
        return this.mCapturedView;
    }

    @Px
    public int getDefaultEdgeSize() {
        return this.mDefaultEdgeSize;
    }

    @Px
    public int getEdgeSize() {
        return this.mEdgeSize;
    }

    public float getMinVelocity() {
        return this.mMinVelocity;
    }

    @Px
    public int getTouchSlop() {
        return this.mTouchSlop;
    }

    public int getViewDragState() {
        return this.mDragState;
    }

    public boolean isCapturedViewUnder(int i11, int i12) {
        return isViewUnder(this.mCapturedView, i11, i12);
    }

    public boolean isPointerDown(int i11) {
        return ((1 << i11) & this.mPointersDown) != 0;
    }

    public void setDragState(int i11) {
        this.mParentView.removeCallbacks(this.mSetIdleRunnable);
        if (this.mDragState != i11) {
            this.mDragState = i11;
            this.mCallback.onViewDragStateChanged(i11);
            if (this.mDragState == 0) {
                this.mCapturedView = null;
            }
        }
    }

    public void setEdgeSize(@IntRange(from = 0) @Px int i11) {
        this.mEdgeSize = i11;
    }

    public void setEdgeTrackingEnabled(int i11) {
        this.mTrackingEdges = i11;
    }

    public void setMinVelocity(float f11) {
        this.mMinVelocity = f11;
    }

    public boolean settleCapturedViewAt(int i11, int i12) {
        if (this.mReleaseInProgress) {
            return forceSettleCapturedViewAt(i11, i12, (int) this.mVelocityTracker.getXVelocity(this.mActivePointerId), (int) this.mVelocityTracker.getYVelocity(this.mActivePointerId));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean shouldInterceptTouchEvent(@NonNull MotionEvent motionEvent) {
        View viewFindTopChildUnder;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            cancel();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            saveInitialMotion(x11, y11, pointerId);
            View viewFindTopChildUnder2 = findTopChildUnder((int) x11, (int) y11);
            if (viewFindTopChildUnder2 == this.mCapturedView && this.mDragState == 2) {
                tryCaptureViewForDrag(viewFindTopChildUnder2, pointerId);
            }
            int i11 = this.mInitialEdgesTouched[pointerId];
            int i12 = this.mTrackingEdges;
            if ((i11 & i12) != 0) {
                this.mCallback.onEdgeTouched(i11 & i12, pointerId);
            }
        } else if (actionMasked == 1) {
            cancel();
        } else if (actionMasked != 2) {
            if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int pointerId2 = motionEvent.getPointerId(actionIndex);
                    float x12 = motionEvent.getX(actionIndex);
                    float y12 = motionEvent.getY(actionIndex);
                    saveInitialMotion(x12, y12, pointerId2);
                    int i13 = this.mDragState;
                    if (i13 == 0) {
                        int i14 = this.mInitialEdgesTouched[pointerId2];
                        int i15 = this.mTrackingEdges;
                        if ((i14 & i15) != 0) {
                            this.mCallback.onEdgeTouched(i14 & i15, pointerId2);
                        }
                    } else if (i13 == 2 && (viewFindTopChildUnder = findTopChildUnder((int) x12, (int) y12)) == this.mCapturedView) {
                        tryCaptureViewForDrag(viewFindTopChildUnder, pointerId2);
                    }
                } else if (actionMasked == 6) {
                    clearMotionHistory(motionEvent.getPointerId(actionIndex));
                }
            }
        } else if (this.mInitialMotionX != null && this.mInitialMotionY != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i16 = 0; i16 < pointerCount; i16++) {
                int pointerId3 = motionEvent.getPointerId(i16);
                if (isValidPointerForActionMove(pointerId3)) {
                    float x13 = motionEvent.getX(i16);
                    float y13 = motionEvent.getY(i16);
                    float f11 = x13 - this.mInitialMotionX[pointerId3];
                    float f12 = y13 - this.mInitialMotionY[pointerId3];
                    View viewFindTopChildUnder3 = findTopChildUnder((int) x13, (int) y13);
                    boolean z11 = viewFindTopChildUnder3 != null && checkTouchSlop(viewFindTopChildUnder3, f11, f12);
                    if (z11) {
                        int left = viewFindTopChildUnder3.getLeft();
                        int i17 = (int) f11;
                        int iClampViewPositionHorizontal = this.mCallback.clampViewPositionHorizontal(viewFindTopChildUnder3, left + i17, i17);
                        int top2 = viewFindTopChildUnder3.getTop();
                        int i18 = (int) f12;
                        int iClampViewPositionVertical = this.mCallback.clampViewPositionVertical(viewFindTopChildUnder3, top2 + i18, i18);
                        int viewHorizontalDragRange = this.mCallback.getViewHorizontalDragRange(viewFindTopChildUnder3);
                        int viewVerticalDragRange = this.mCallback.getViewVerticalDragRange(viewFindTopChildUnder3);
                        if ((viewHorizontalDragRange == 0 || (viewHorizontalDragRange > 0 && iClampViewPositionHorizontal == left)) && (viewVerticalDragRange == 0 || (viewVerticalDragRange > 0 && iClampViewPositionVertical == top2))) {
                            break;
                        }
                        reportNewEdgeDrags(f11, f12, pointerId3);
                        if (this.mDragState == 1 || (z11 && tryCaptureViewForDrag(viewFindTopChildUnder3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            saveLastMotion(motionEvent);
        }
        return this.mDragState == 1;
    }

    public boolean smoothSlideViewTo(@NonNull View view, int i11, int i12) {
        this.mCapturedView = view;
        this.mActivePointerId = -1;
        boolean zForceSettleCapturedViewAt = forceSettleCapturedViewAt(i11, i12, 0, 0);
        if (!zForceSettleCapturedViewAt && this.mDragState == 0 && this.mCapturedView != null) {
            this.mCapturedView = null;
        }
        return zForceSettleCapturedViewAt;
    }

    public boolean tryCaptureViewForDrag(View view, int i11) {
        if (view == this.mCapturedView && this.mActivePointerId == i11) {
            return true;
        }
        if (view == null || !this.mCallback.tryCaptureView(view, i11)) {
            return false;
        }
        this.mActivePointerId = i11;
        captureChildView(view, i11);
        return true;
    }

    private ViewDragHelper(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull Callback callback) {
        if (viewGroup != null) {
            if (callback != null) {
                this.mParentView = viewGroup;
                this.mCallback = callback;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                int i11 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
                this.mDefaultEdgeSize = i11;
                this.mEdgeSize = i11;
                this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
                this.mMaxVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
                this.mMinVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
                this.mScroller = new OverScroller(context, sInterpolator);
                return;
            }
            throw new IllegalArgumentException("Callback may not be null");
        }
        throw new IllegalArgumentException("Parent view may not be null");
    }

    private boolean checkNewEdgeDrag(float f11, float f12, int i11, int i12) {
        float fAbs = Math.abs(f11);
        float fAbs2 = Math.abs(f12);
        if ((this.mInitialEdgesTouched[i11] & i12) == i12 && (this.mTrackingEdges & i12) != 0 && (this.mEdgeDragsLocked[i11] & i12) != i12 && (this.mEdgeDragsInProgress[i11] & i12) != i12) {
            int i13 = this.mTouchSlop;
            if (fAbs > i13 || fAbs2 > i13) {
                if (fAbs < fAbs2 * 0.5f && this.mCallback.onEdgeLock(i12)) {
                    int[] iArr = this.mEdgeDragsLocked;
                    iArr[i11] = iArr[i11] | i12;
                    return false;
                }
                if ((this.mEdgeDragsInProgress[i11] & i12) == 0 && fAbs > this.mTouchSlop) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean isValidPointerForActionMove(int i11) {
        if (!isPointerDown(i11)) {
            Log.e("ViewDragHelper", "Ignoring pointerId=" + i11 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
            return false;
        }
        return true;
    }

    private void saveInitialMotion(float f11, float f12, int i11) {
        ensureMotionHistorySizeForId(i11);
        float[] fArr = this.mInitialMotionX;
        this.mLastMotionX[i11] = f11;
        fArr[i11] = f11;
        float[] fArr2 = this.mInitialMotionY;
        this.mLastMotionY[i11] = f12;
        fArr2[i11] = f12;
        this.mInitialEdgesTouched[i11] = getEdgesTouched((int) f11, (int) f12);
        this.mPointersDown |= 1 << i11;
    }

    private void saveLastMotion(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i11 = 0; i11 < pointerCount; i11++) {
            int pointerId = motionEvent.getPointerId(i11);
            if (isValidPointerForActionMove(pointerId)) {
                float x11 = motionEvent.getX(i11);
                float y11 = motionEvent.getY(i11);
                this.mLastMotionX[pointerId] = x11;
                this.mLastMotionY[pointerId] = y11;
            }
        }
    }

    public void abort() {
        cancel();
        if (this.mDragState == 2) {
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            this.mScroller.abortAnimation();
            int currX2 = this.mScroller.getCurrX();
            int currY2 = this.mScroller.getCurrY();
            this.mCallback.onViewPositionChanged(this.mCapturedView, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        setDragState(0);
    }

    public void captureChildView(@NonNull View view, int i11) {
        if (view.getParent() == this.mParentView) {
            this.mCapturedView = view;
            this.mActivePointerId = i11;
            this.mCallback.onViewCaptured(view, i11);
            setDragState(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.mParentView + ")");
    }

    public boolean isEdgeTouched(int i11, int i12) {
        return isPointerDown(i12) && (i11 & this.mInitialEdgesTouched[i12]) != 0;
    }

    public void processTouchEvent(@NonNull MotionEvent motionEvent) {
        int i11;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            cancel();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int i12 = 0;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                int pointerId = motionEvent.getPointerId(actionIndex);
                                if (this.mDragState == 1 && pointerId == this.mActivePointerId) {
                                    int pointerCount = motionEvent.getPointerCount();
                                    while (true) {
                                        if (i12 < pointerCount) {
                                            int pointerId2 = motionEvent.getPointerId(i12);
                                            if (pointerId2 != this.mActivePointerId) {
                                                View viewFindTopChildUnder = findTopChildUnder((int) motionEvent.getX(i12), (int) motionEvent.getY(i12));
                                                View view = this.mCapturedView;
                                                if (viewFindTopChildUnder == view && tryCaptureViewForDrag(view, pointerId2)) {
                                                    i11 = this.mActivePointerId;
                                                    break;
                                                }
                                            }
                                            i12++;
                                        } else {
                                            i11 = -1;
                                            break;
                                        }
                                    }
                                    if (i11 == -1) {
                                        releaseViewForPointerUp();
                                    }
                                }
                                clearMotionHistory(pointerId);
                                return;
                            }
                            return;
                        }
                        int pointerId3 = motionEvent.getPointerId(actionIndex);
                        float x11 = motionEvent.getX(actionIndex);
                        float y11 = motionEvent.getY(actionIndex);
                        saveInitialMotion(x11, y11, pointerId3);
                        if (this.mDragState == 0) {
                            tryCaptureViewForDrag(findTopChildUnder((int) x11, (int) y11), pointerId3);
                            int i13 = this.mInitialEdgesTouched[pointerId3];
                            int i14 = this.mTrackingEdges;
                            if ((i13 & i14) != 0) {
                                this.mCallback.onEdgeTouched(i13 & i14, pointerId3);
                                return;
                            }
                            return;
                        }
                        if (isCapturedViewUnder((int) x11, (int) y11)) {
                            tryCaptureViewForDrag(this.mCapturedView, pointerId3);
                            return;
                        }
                        return;
                    }
                    if (this.mDragState == 1) {
                        dispatchViewReleased(0.0f, 0.0f);
                    }
                    cancel();
                    return;
                }
                if (this.mDragState == 1) {
                    if (isValidPointerForActionMove(this.mActivePointerId)) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
                        float x12 = motionEvent.getX(iFindPointerIndex);
                        float y12 = motionEvent.getY(iFindPointerIndex);
                        float[] fArr = this.mLastMotionX;
                        int i15 = this.mActivePointerId;
                        int i16 = (int) (x12 - fArr[i15]);
                        int i17 = (int) (y12 - this.mLastMotionY[i15]);
                        dragTo(this.mCapturedView.getLeft() + i16, this.mCapturedView.getTop() + i17, i16, i17);
                        saveLastMotion(motionEvent);
                        return;
                    }
                    return;
                }
                int pointerCount2 = motionEvent.getPointerCount();
                while (i12 < pointerCount2) {
                    int pointerId4 = motionEvent.getPointerId(i12);
                    if (isValidPointerForActionMove(pointerId4)) {
                        float x13 = motionEvent.getX(i12);
                        float y13 = motionEvent.getY(i12);
                        float f11 = x13 - this.mInitialMotionX[pointerId4];
                        float f12 = y13 - this.mInitialMotionY[pointerId4];
                        reportNewEdgeDrags(f11, f12, pointerId4);
                        if (this.mDragState != 1) {
                            View viewFindTopChildUnder2 = findTopChildUnder((int) x13, (int) y13);
                            if (checkTouchSlop(viewFindTopChildUnder2, f11, f12) && tryCaptureViewForDrag(viewFindTopChildUnder2, pointerId4)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    i12++;
                }
                saveLastMotion(motionEvent);
                return;
            }
            if (this.mDragState == 1) {
                releaseViewForPointerUp();
            }
            cancel();
            return;
        }
        float x14 = motionEvent.getX();
        float y14 = motionEvent.getY();
        int pointerId5 = motionEvent.getPointerId(0);
        View viewFindTopChildUnder3 = findTopChildUnder((int) x14, (int) y14);
        saveInitialMotion(x14, y14, pointerId5);
        tryCaptureViewForDrag(viewFindTopChildUnder3, pointerId5);
        int i18 = this.mInitialEdgesTouched[pointerId5];
        int i19 = this.mTrackingEdges;
        if ((i18 & i19) != 0) {
            this.mCallback.onEdgeTouched(i18 & i19, pointerId5);
        }
    }

    public boolean checkTouchSlop(int i11) {
        int length = this.mInitialMotionX.length;
        for (int i12 = 0; i12 < length; i12++) {
            if (checkTouchSlop(i11, i12)) {
                return true;
            }
        }
        return false;
    }

    public boolean checkTouchSlop(int i11, int i12) {
        if (!isPointerDown(i12)) {
            return false;
        }
        boolean z11 = (i11 & 1) == 1;
        boolean z12 = (i11 & 2) == 2;
        float f11 = this.mLastMotionX[i12] - this.mInitialMotionX[i12];
        float f12 = this.mLastMotionY[i12] - this.mInitialMotionY[i12];
        if (!z11 || !z12) {
            return z11 ? Math.abs(f11) > ((float) this.mTouchSlop) : z12 && Math.abs(f12) > ((float) this.mTouchSlop);
        }
        float f13 = (f11 * f11) + (f12 * f12);
        int i13 = this.mTouchSlop;
        return f13 > ((float) (i13 * i13));
    }

    private void clearMotionHistory(int i11) {
        if (this.mInitialMotionX == null || !isPointerDown(i11)) {
            return;
        }
        this.mInitialMotionX[i11] = 0.0f;
        this.mInitialMotionY[i11] = 0.0f;
        this.mLastMotionX[i11] = 0.0f;
        this.mLastMotionY[i11] = 0.0f;
        this.mInitialEdgesTouched[i11] = 0;
        this.mEdgeDragsInProgress[i11] = 0;
        this.mEdgeDragsLocked[i11] = 0;
        this.mPointersDown = (~(1 << i11)) & this.mPointersDown;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class Callback {
        public int clampViewPositionHorizontal(@NonNull View view, int i11, int i12) {
            return 0;
        }

        public int clampViewPositionVertical(@NonNull View view, int i11, int i12) {
            return 0;
        }

        public int getViewHorizontalDragRange(@NonNull View view) {
            return 0;
        }

        public int getViewVerticalDragRange(@NonNull View view) {
            return 0;
        }

        public boolean onEdgeLock(int i11) {
            return false;
        }

        public abstract boolean tryCaptureView(@NonNull View view, int i11);

        public int getOrderedChildIndex(int i11) {
            return i11;
        }

        public void onViewDragStateChanged(int i11) {
        }

        public void onEdgeDragStarted(int i11, int i12) {
        }

        public void onEdgeTouched(int i11, int i12) {
        }

        public void onViewCaptured(@NonNull View view, int i11) {
        }

        public void onViewReleased(@NonNull View view, float f11, float f12) {
        }

        public void onViewPositionChanged(@NonNull View view, int i11, int i12, @Px int i13, @Px int i14) {
        }
    }
}
