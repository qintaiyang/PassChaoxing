package com.umeng.socialize.shareboard.widgets;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.shareboard.widgets.ViewCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SocializeViewPager extends ViewGroup {
    private static final int CLOSE_ENOUGH = 2;
    private static final int DEFAULT_GUTTER_SIZE = 16;
    private static final int DEFAULT_OFFSCREEN_PAGES = 1;
    private static final int DEFAULT_WIDTH_FACTOR = 1;
    private static final int INVALID_POINTER = -1;
    private static final int MAX_SETTLE_DURATION = 600;
    private static final int MIN_DISTANCE_FOR_FLING = 25;
    private static final int MIN_FLING_VELOCITY = 400;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    private static final String TAG = "ViewPager";
    private int mActivePointerId;
    private SocializePagerAdapter mAdapter;
    private boolean mCalledSuper;
    private int mCloseEnough;
    private int mCurPosition;
    private int mDefaultGutterSize;
    private final Runnable mEndScrollRunnable;
    private int mExpectedAdapterCount;
    private boolean mFirstLayout;
    private float mFirstOffset;
    private int mFlingDistance;
    private int mGutterSize;
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private boolean mIsBeingDragged;
    private boolean mIsScrollStarted;
    private boolean mIsUnableToDrag;
    private List<ItemInfo> mItems;
    private float mLastMotionX;
    private float mLastMotionY;
    private float mLastOffset;
    private int mMaximumVelocity;
    private int mMinimumVelocity;
    private PagerObserver mObserver;
    private int mOffscreenPageLimit;
    private List<OnPageChangeListener> mOnPageChangeListeners;
    private boolean mPopulatePending;
    private Parcelable mRestoredAdapterState;
    private ClassLoader mRestoredClassLoader;
    private int mRestoredCurItem;
    private int mScrollState;
    private Scroller mScroller;
    private final ItemInfo mTempItem;
    private final Rect mTempRect;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    private static final Comparator<ItemInfo> COMPARATOR = new Comparator<ItemInfo>() { // from class: com.umeng.socialize.shareboard.widgets.SocializeViewPager.2
        @Override // java.util.Comparator
        public int compare(ItemInfo itemInfo, ItemInfo itemInfo2) {
            return itemInfo.position - itemInfo2.position;
        }
    };
    private static final Interpolator sInterpolator = new Interpolator() { // from class: com.umeng.socialize.shareboard.widgets.SocializeViewPager.3
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            float f12 = f11 - 1.0f;
            return (f12 * f12 * f12 * f12 * f12) + 1.0f;
        }
    };
    static final int[] LAYOUT_ATTRS = {R.attr.layout_gravity};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ItemInfo {
        Object object;
        float offset;
        int position;
        boolean scrolling;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnPageChangeListener {
        void onPageScrollStateChanged(int i11);

        void onPageScrolled(int i11, float f11, int i12);

        void onPageSelected(int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class PagerObserver extends DataSetObserver {
        public PagerObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() throws Resources.NotFoundException {
            SocializeViewPager.this.dataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() throws Resources.NotFoundException {
            SocializeViewPager.this.dataSetChanged();
        }
    }

    public SocializeViewPager(Context context) {
        super(context);
        this.mActivePointerId = -1;
        this.mOffscreenPageLimit = 1;
        this.mItems = new ArrayList();
        this.mTempItem = new ItemInfo();
        this.mRestoredCurItem = -1;
        this.mRestoredAdapterState = null;
        this.mRestoredClassLoader = null;
        this.mTempRect = new Rect();
        this.mEndScrollRunnable = new Runnable() { // from class: com.umeng.socialize.shareboard.widgets.SocializeViewPager.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws Resources.NotFoundException {
                NBSRunnableInstrumentation.preRunMethod(this);
                SocializeViewPager.this.setScrollState(0);
                SocializeViewPager.this.populate();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        this.mScrollState = 0;
        init();
    }

    private void endDrag() {
        this.mIsBeingDragged = false;
        this.mIsUnableToDrag = false;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    private void init() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.mScroller = new Scroller(context, sInterpolator);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f11 = context.getResources().getDisplayMetrics().density;
        this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        this.mMinimumVelocity = (int) (400.0f * f11);
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mCloseEnough = (int) (2.0f * f11);
        this.mFlingDistance = (int) (25.0f * f11);
        this.mDefaultGutterSize = (int) (f11 * 16.0f);
        ViewCompat.setOnApplyWindowInsetsListener(this, new ViewCompat.OnApplyWindowInsetsListener() { // from class: com.umeng.socialize.shareboard.widgets.SocializeViewPager.4
            @Override // com.umeng.socialize.shareboard.widgets.ViewCompat.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat windowInsetsCompatOnApplyWindowInsets = ViewCompat.onApplyWindowInsets(view, windowInsetsCompat);
                if (!windowInsetsCompatOnApplyWindowInsets.isConsumed()) {
                    Rect rect = SocializeViewPager.this.mTempRect;
                    rect.left = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetLeft();
                    rect.top = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetTop();
                    rect.right = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetRight();
                    rect.bottom = windowInsetsCompatOnApplyWindowInsets.getSystemWindowInsetBottom();
                    int childCount = SocializeViewPager.this.getChildCount();
                    for (int i11 = 0; i11 < childCount; i11++) {
                        WindowInsetsCompat windowInsetsCompatDispatchApplyWindowInsets = ViewCompat.dispatchApplyWindowInsets(SocializeViewPager.this.getChildAt(i11), windowInsetsCompatOnApplyWindowInsets);
                        rect.left = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetLeft(), rect.left);
                        rect.top = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetTop(), rect.top);
                        rect.right = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetRight(), rect.right);
                        rect.bottom = Math.min(windowInsetsCompatDispatchApplyWindowInsets.getSystemWindowInsetBottom(), rect.bottom);
                    }
                    return windowInsetsCompatOnApplyWindowInsets.replaceSystemWindowInsets(rect.left, rect.top, rect.right, rect.bottom);
                }
                return windowInsetsCompatOnApplyWindowInsets;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void populate() throws Resources.NotFoundException {
        populate(this.mCurPosition);
    }

    private boolean resetTouch() {
        this.mActivePointerId = -1;
        endDrag();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        ItemInfo itemInfoInfoForChild;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (itemInfoInfoForChild = infoForChild(childAt)) != null && itemInfoInfoForChild.position == this.mCurPosition) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        this.mIsScrollStarted = true;
        if (this.mScroller.isFinished() || !this.mScroller.computeScrollOffset()) {
            completeScroll(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.mScroller.getCurrX();
        int currY = this.mScroller.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!pageScrolled(currX)) {
                this.mScroller.abortAnimation();
                scrollTo(0, currY);
            }
        }
        ViewCompat.postInvalidateOnAnimation(this);
    }

    public ItemInfo infoForChild(View view) {
        for (int i11 = 0; i11 < this.mItems.size(); i11++) {
            ItemInfo itemInfo = this.mItems.get(i11);
            if (this.mAdapter.isViewFromObject(view, itemInfo.object)) {
                return itemInfo;
            }
        }
        return null;
    }

    public ItemInfo infoForPosition(int i11) {
        for (int i12 = 0; i12 < this.mItems.size(); i12++) {
            ItemInfo itemInfo = this.mItems.get(i12);
            if (itemInfo.position == i11) {
                return itemInfo;
            }
        }
        return null;
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) throws Resources.NotFoundException {
        LayoutParams layoutParams;
        setMeasuredDimension(View.getDefaultSize(0, i11), View.getDefaultSize(0, i12));
        int measuredWidth = getMeasuredWidth();
        this.mGutterSize = Math.min(measuredWidth / 10, this.mDefaultGutterSize);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.mInLayout = true;
        populate();
        this.mInLayout = false;
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt.getLayoutParams()) == null || !layoutParams.isDecor)) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), iMakeMeasureSpec);
            }
        }
    }

    public void setCurrentItem(int i11) throws Resources.NotFoundException {
        this.mPopulatePending = false;
        setCurrentItemInternal(i11, !this.mFirstLayout, false);
    }

    public void setCurrentItemInternal(int i11, boolean z11, boolean z12) throws Resources.NotFoundException {
        setCurrentItemInternal(i11, z11, z12, 0);
    }

    public void smoothScrollTo(int i11, int i12) throws Resources.NotFoundException {
        smoothScrollTo(i11, i12, 0);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class LayoutParams extends ViewGroup.LayoutParams {
        int childIndex;
        public int gravity;
        public boolean isDecor;
        boolean needsMeasure;
        int position;
        float widthFactor;

        public LayoutParams() {
            super(-1, -1);
            this.widthFactor = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.widthFactor = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, SocializeViewPager.LAYOUT_ATTRS);
            this.gravity = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void calculatePageOffsets(ItemInfo itemInfo, int i11, ItemInfo itemInfo2) {
        int i12;
        int i13;
        ItemInfo itemInfo3;
        ItemInfo itemInfo4;
        int count = this.mAdapter.getCount();
        if (itemInfo2 != null) {
            int i14 = itemInfo2.position;
            int i15 = itemInfo.position;
            if (i14 < i15) {
                float pageWidth = itemInfo2.offset + 1.0f + 0.0f;
                int i16 = i14 + 1;
                int i17 = 0;
                while (i16 <= itemInfo.position && i17 < this.mItems.size()) {
                    ItemInfo itemInfo5 = this.mItems.get(i17);
                    while (true) {
                        itemInfo4 = itemInfo5;
                        if (i16 <= itemInfo4.position || i17 >= this.mItems.size() - 1) {
                            break;
                        }
                        i17++;
                        itemInfo5 = this.mItems.get(i17);
                    }
                    while (i16 < itemInfo4.position) {
                        pageWidth += this.mAdapter.getPageWidth(i16) + 0.0f;
                        i16++;
                    }
                    itemInfo4.offset = pageWidth;
                    pageWidth += 1.0f;
                    i16++;
                }
            } else if (i14 > i15) {
                int size = this.mItems.size() - 1;
                float pageWidth2 = itemInfo2.offset;
                while (true) {
                    i14--;
                    if (i14 < itemInfo.position || size < 0) {
                        break;
                    }
                    ItemInfo itemInfo6 = this.mItems.get(size);
                    while (true) {
                        itemInfo3 = itemInfo6;
                        if (i14 >= itemInfo3.position || size <= 0) {
                            break;
                        }
                        size--;
                        itemInfo6 = this.mItems.get(size);
                    }
                    while (i14 > itemInfo3.position) {
                        pageWidth2 -= this.mAdapter.getPageWidth(i14) + 0.0f;
                        i14--;
                    }
                    pageWidth2 -= 1.0f;
                    itemInfo3.offset = pageWidth2;
                }
            }
        }
        int size2 = this.mItems.size();
        float pageWidth3 = itemInfo.offset;
        int i18 = itemInfo.position;
        int i19 = i18 - 1;
        this.mFirstOffset = i18 == 0 ? pageWidth3 : -3.4028235E38f;
        int i21 = count - 1;
        this.mLastOffset = i18 == i21 ? (pageWidth3 + 1.0f) - 1.0f : Float.MAX_VALUE;
        int i22 = i11 - 1;
        while (i22 >= 0) {
            ItemInfo itemInfo7 = this.mItems.get(i22);
            while (true) {
                i13 = itemInfo7.position;
                if (i19 <= i13) {
                    break;
                }
                pageWidth3 -= this.mAdapter.getPageWidth(i19) + 0.0f;
                i19--;
            }
            pageWidth3 -= 1.0f;
            itemInfo7.offset = pageWidth3;
            if (i13 == 0) {
                this.mFirstOffset = pageWidth3;
            }
            i22--;
            i19--;
        }
        float pageWidth4 = itemInfo.offset + 1.0f + 0.0f;
        int i23 = itemInfo.position + 1;
        int i24 = i11 + 1;
        while (i24 < size2) {
            ItemInfo itemInfo8 = this.mItems.get(i24);
            while (true) {
                i12 = itemInfo8.position;
                if (i23 >= i12) {
                    break;
                }
                pageWidth4 += this.mAdapter.getPageWidth(i23) + 0.0f;
                i23++;
            }
            if (i12 == i21) {
                this.mLastOffset = (pageWidth4 + 1.0f) - 1.0f;
            }
            itemInfo8.offset = pageWidth4;
            pageWidth4 += 1.0f;
            i24++;
            i23++;
        }
    }

    private void completeScroll(boolean z11) {
        boolean z12 = this.mScrollState == 2;
        if (z12 && !this.mScroller.isFinished()) {
            this.mScroller.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
                if (currX != scrollX) {
                    pageScrolled(currX);
                }
            }
        }
        this.mPopulatePending = false;
        for (int i11 = 0; i11 < this.mItems.size(); i11++) {
            ItemInfo itemInfo = this.mItems.get(i11);
            if (itemInfo.scrolling) {
                itemInfo.scrolling = false;
                z12 = true;
            }
        }
        if (z12) {
            if (z11) {
                ViewCompat.postOnAnimation(this, this.mEndScrollRunnable);
            } else {
                this.mEndScrollRunnable.run();
            }
        }
    }

    private void dispatchOnPageScrolled(int i11, float f11, int i12) {
        List<OnPageChangeListener> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                OnPageChangeListener onPageChangeListener = this.mOnPageChangeListeners.get(i13);
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageScrolled(i11, f11, i12);
                }
            }
        }
    }

    private void dispatchOnPageSelected(int i11) {
        List<OnPageChangeListener> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                OnPageChangeListener onPageChangeListener = this.mOnPageChangeListeners.get(i12);
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageSelected(i11);
                }
            }
        }
    }

    private void dispatchOnScrollStateChanged(int i11) {
        List<OnPageChangeListener> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                OnPageChangeListener onPageChangeListener = this.mOnPageChangeListeners.get(i12);
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageScrollStateChanged(i11);
                }
            }
        }
    }

    private Rect getChildRectInPagerCoordinates(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private boolean isGutterDrag(float f11, float f12) {
        if (f11 >= this.mGutterSize || f12 <= 0.0f) {
            return f11 > ((float) (getWidth() - this.mGutterSize)) && f12 < 0.0f;
        }
        return true;
    }

    private boolean pageScrolled(int i11) {
        if (this.mItems.size() == 0) {
            if (this.mFirstLayout) {
                return false;
            }
            this.mCalledSuper = false;
            onPageScrolled(0, 0.0f, 0);
            if (this.mCalledSuper) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        ItemInfo itemInfoInfoForCurrentScrollPosition = infoForCurrentScrollPosition();
        int clientWidth = getClientWidth();
        int i12 = itemInfoInfoForCurrentScrollPosition.position;
        float f11 = clientWidth;
        float f12 = ((i11 / f11) - itemInfoInfoForCurrentScrollPosition.offset) / 1.0f;
        this.mCalledSuper = false;
        onPageScrolled(i12, f12, (int) (f11 * f12));
        if (this.mCalledSuper) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private boolean performDrag(float f11) {
        boolean z11;
        float f12 = this.mLastMotionX - f11;
        this.mLastMotionX = f11;
        float scrollX = getScrollX() + f12;
        float clientWidth = getClientWidth();
        float f13 = this.mFirstOffset * clientWidth;
        float f14 = this.mLastOffset * clientWidth;
        boolean z12 = false;
        ItemInfo itemInfo = this.mItems.get(0);
        List<ItemInfo> list = this.mItems;
        boolean z13 = true;
        ItemInfo itemInfo2 = list.get(list.size() - 1);
        if (itemInfo.position != 0) {
            f13 = itemInfo.offset * clientWidth;
            z11 = false;
        } else {
            z11 = true;
        }
        if (itemInfo2.position != this.mAdapter.getCount() - 1) {
            f14 = itemInfo2.offset * clientWidth;
            z13 = false;
        }
        if (scrollX < f13) {
            scrollX = f13;
            z12 = z11;
        } else if (scrollX > f14) {
            scrollX = f14;
            z12 = z13;
        }
        int i11 = (int) scrollX;
        this.mLastMotionX += scrollX - i11;
        scrollTo(i11, getScrollY());
        pageScrolled(i11);
        return z12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0063, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00dc A[PHI: r7 r11 r15
  0x00dc: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:62:0x00fb, B:59:0x00e8, B:51:0x00d1] A[DONT_GENERATE, DONT_INLINE]
  0x00dc: PHI (r11v9 int) = (r11v1 int), (r11v8 int), (r11v12 int) binds: [B:62:0x00fb, B:59:0x00e8, B:51:0x00d1] A[DONT_GENERATE, DONT_INLINE]
  0x00dc: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:62:0x00fb, B:59:0x00e8, B:51:0x00d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0162 A[PHI: r3 r12
  0x0162: PHI (r3v20 int) = (r3v18 int), (r3v19 int), (r3v17 int) binds: [B:94:0x018a, B:91:0x0173, B:84:0x0157] A[DONT_GENERATE, DONT_INLINE]
  0x0162: PHI (r12v7 float) = (r12v5 float), (r12v6 float), (r12v4 float) binds: [B:94:0x018a, B:91:0x0173, B:84:0x0157] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void populate(int i11) throws Resources.NotFoundException {
        ItemInfo itemInfoInfoForPosition;
        String hexString;
        ItemInfo itemInfoAddNewItem;
        ItemInfo itemInfoInfoForChild;
        ItemInfo itemInfo;
        int i12 = this.mCurPosition;
        if (i12 != i11) {
            itemInfoInfoForPosition = infoForPosition(i12);
            this.mCurPosition = i11;
        } else {
            itemInfoInfoForPosition = null;
        }
        if (this.mAdapter == null || this.mPopulatePending || getWindowToken() == null) {
            return;
        }
        this.mAdapter.startUpdate((ViewGroup) this);
        int i13 = this.mOffscreenPageLimit;
        int iMax = Math.max(0, this.mCurPosition - i13);
        int count = this.mAdapter.getCount();
        int iMin = Math.min(count - 1, this.mCurPosition + i13);
        if (count != this.mExpectedAdapterCount) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's SocializePagerAdapter changed the adapter's contents without calling SocializePagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.mExpectedAdapterCount + ", found: " + count + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.mAdapter.getClass());
        }
        int i14 = 0;
        while (true) {
            if (i14 >= this.mItems.size()) {
                break;
            }
            itemInfoAddNewItem = this.mItems.get(i14);
            int i15 = itemInfoAddNewItem.position;
            int i16 = this.mCurPosition;
            if (i15 >= i16) {
                if (i15 != i16) {
                    break;
                }
            } else {
                i14++;
            }
        }
        if (itemInfoAddNewItem == null && count > 0) {
            itemInfoAddNewItem = addNewItem(this.mCurPosition, i14);
        }
        if (itemInfoAddNewItem != null) {
            int i17 = i14 - 1;
            ItemInfo itemInfo2 = i17 >= 0 ? this.mItems.get(i17) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (getPaddingLeft() / clientWidth) + 1.0f;
            Log.d(TAG, "populate leftWidthNeeded:" + paddingLeft);
            float f11 = 0.0f;
            for (int i18 = this.mCurPosition + (-1); i18 >= 0; i18--) {
                if (f11 >= paddingLeft && i18 < iMax) {
                    if (itemInfo2 == null) {
                        break;
                    }
                    if (i18 == itemInfo2.position && !itemInfo2.scrolling) {
                        this.mItems.remove(i17);
                        this.mAdapter.destroyItem((ViewGroup) this, i18, itemInfo2.object);
                        i17--;
                        i14--;
                        if (i17 >= 0) {
                            itemInfo = this.mItems.get(i17);
                        }
                        itemInfo2 = itemInfo;
                    }
                } else if (itemInfo2 == null || i18 != itemInfo2.position) {
                    addNewItem(i18, i17 + 1);
                    f11 += 1.0f;
                    i14++;
                    itemInfo = i17 >= 0 ? this.mItems.get(i17) : null;
                    itemInfo2 = itemInfo;
                } else {
                    f11 += 1.0f;
                    i17--;
                    if (i17 >= 0) {
                        itemInfo = this.mItems.get(i17);
                    }
                    itemInfo2 = itemInfo;
                }
            }
            int i19 = i14 + 1;
            ItemInfo itemInfo3 = i19 < this.mItems.size() ? this.mItems.get(i19) : null;
            float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
            float f12 = 1.0f;
            for (int i21 = this.mCurPosition + 1; i21 < count; i21++) {
                if (f12 >= paddingRight && i21 > iMin) {
                    if (itemInfo3 == null) {
                        break;
                    }
                    if (i21 == itemInfo3.position && !itemInfo3.scrolling) {
                        this.mItems.remove(i19);
                        this.mAdapter.destroyItem((ViewGroup) this, i21, itemInfo3.object);
                        if (i19 < this.mItems.size()) {
                            itemInfo3 = this.mItems.get(i19);
                        }
                    }
                } else if (itemInfo3 == null || i21 != itemInfo3.position) {
                    addNewItem(i21, i19);
                    i19++;
                    f12 += 1.0f;
                    itemInfo3 = i19 < this.mItems.size() ? this.mItems.get(i19) : null;
                } else {
                    f12 += 1.0f;
                    i19++;
                    if (i19 < this.mItems.size()) {
                        itemInfo3 = this.mItems.get(i19);
                    }
                }
            }
            calculatePageOffsets(itemInfoAddNewItem, i14, itemInfoInfoForPosition);
        }
        this.mAdapter.setPrimaryItem((ViewGroup) this, this.mCurPosition, itemInfoAddNewItem != null ? itemInfoAddNewItem.object : null);
        this.mAdapter.finishUpdate((ViewGroup) this);
        int childCount = getChildCount();
        for (int i22 = 0; i22 < childCount; i22++) {
            View childAt = getChildAt(i22);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            layoutParams.childIndex = i22;
            if (!layoutParams.isDecor && layoutParams.widthFactor == 0.0f && (itemInfoInfoForChild = infoForChild(childAt)) != null) {
                layoutParams.widthFactor = 1.0f;
                layoutParams.position = itemInfoInfoForChild.position;
            }
        }
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            ItemInfo itemInfoInfoForAnyChild = viewFindFocus != null ? infoForAnyChild(viewFindFocus) : null;
            if (itemInfoInfoForAnyChild == null || itemInfoInfoForAnyChild.position != this.mCurPosition) {
                for (int i23 = 0; i23 < getChildCount(); i23++) {
                    View childAt2 = getChildAt(i23);
                    ItemInfo itemInfoInfoForChild2 = infoForChild(childAt2);
                    if (itemInfoInfoForChild2 != null && itemInfoInfoForChild2.position == this.mCurPosition && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    private void recomputeScrollPosition(int i11, int i12, int i13, int i14) {
        if (i12 > 0 && !this.mItems.isEmpty()) {
            if (!this.mScroller.isFinished()) {
                this.mScroller.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i12 - getPaddingLeft()) - getPaddingRight()) + i14)) * (((i11 - getPaddingLeft()) - getPaddingRight()) + i13)), getScrollY());
                return;
            }
        }
        ItemInfo itemInfoInfoForPosition = infoForPosition(this.mCurPosition);
        int iMin = (int) ((itemInfoInfoForPosition != null ? Math.min(itemInfoInfoForPosition.offset, this.mLastOffset) : 0.0f) * ((i11 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            completeScroll(false);
            scrollTo(iMin, getScrollY());
        }
    }

    public ItemInfo addNewItem(int i11, int i12) {
        ItemInfo itemInfo = new ItemInfo();
        itemInfo.position = i11;
        itemInfo.object = this.mAdapter.instantiateItem((ViewGroup) this, i11);
        if (i12 < 0 || i12 >= this.mItems.size()) {
            this.mItems.add(itemInfo);
            return itemInfo;
        }
        this.mItems.add(i12, itemInfo);
        return itemInfo;
    }

    public void addOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        if (this.mOnPageChangeListeners == null) {
            this.mOnPageChangeListeners = new ArrayList();
        }
        this.mOnPageChangeListeners.add(onPageChangeListener);
    }

    public boolean canScroll(View view, boolean z11, int i11, int i12, int i13) {
        int i14;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i15 = i12 + scrollX;
                if (i15 >= childAt.getLeft() && i15 < childAt.getRight() && (i14 = i13 + scrollY) >= childAt.getTop() && i14 < childAt.getBottom() && canScroll(childAt, true, i11, i15 - childAt.getLeft(), i14 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z11 && ViewCompat.canScrollHorizontally(view, -i11);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    public void clearOnPageChangeListeners() {
        List<OnPageChangeListener> list = this.mOnPageChangeListeners;
        if (list != null) {
            list.clear();
        }
    }

    public void dataSetChanged() throws Resources.NotFoundException {
        int count = this.mAdapter.getCount();
        this.mExpectedAdapterCount = count;
        boolean z11 = this.mItems.size() < (this.mOffscreenPageLimit * 2) + 1 && this.mItems.size() < count;
        int iMax = this.mCurPosition;
        int i11 = 0;
        boolean z12 = false;
        while (i11 < this.mItems.size()) {
            ItemInfo itemInfo = this.mItems.get(i11);
            int itemPosition = this.mAdapter.getItemPosition(itemInfo.object);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.mItems.remove(i11);
                    i11--;
                    if (!z12) {
                        this.mAdapter.startUpdate((ViewGroup) this);
                        z12 = true;
                    }
                    this.mAdapter.destroyItem((ViewGroup) this, itemInfo.position, itemInfo.object);
                    int i12 = this.mCurPosition;
                    if (i12 == itemInfo.position) {
                        iMax = Math.max(0, Math.min(i12, count - 1));
                    }
                } else {
                    int i13 = itemInfo.position;
                    if (i13 != itemPosition) {
                        if (i13 == this.mCurPosition) {
                            iMax = itemPosition;
                        }
                        itemInfo.position = itemPosition;
                    }
                }
                z11 = true;
            }
            i11++;
        }
        if (z12) {
            this.mAdapter.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.mItems, COMPARATOR);
        if (z11) {
            setCurrentItemInternal(iMax, false, true);
            requestLayout();
        }
    }

    public float distanceInfluenceForSnapDuration(float f11) {
        return (float) Math.sin((float) ((f11 - 0.5f) * 0.4712389167638204d));
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    public int getCurrentItem() {
        return this.mCurPosition;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.mEndScrollRunnable);
        Scroller scroller = this.mScroller;
        if (scroller != null && !scroller.isFinished()) {
            this.mScroller.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    public boolean pageLeft() throws Resources.NotFoundException {
        int i11 = this.mCurPosition;
        if (i11 <= 0) {
            return false;
        }
        setCurrentItem(i11 - 1, true);
        return true;
    }

    public boolean pageRight() throws Resources.NotFoundException {
        SocializePagerAdapter socializePagerAdapter = this.mAdapter;
        if (socializePagerAdapter == null || this.mCurPosition >= socializePagerAdapter.getCount() - 1) {
            return false;
        }
        setCurrentItem(this.mCurPosition + 1, true);
        return true;
    }

    public void removeOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        List<OnPageChangeListener> list = this.mOnPageChangeListeners;
        if (list != null) {
            list.remove(onPageChangeListener);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.mInLayout) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(SocializePagerAdapter socializePagerAdapter) throws Resources.NotFoundException {
        SocializePagerAdapter socializePagerAdapter2 = this.mAdapter;
        if (socializePagerAdapter2 != null) {
            socializePagerAdapter2.setViewPagerObserver(null);
            this.mAdapter.startUpdate((ViewGroup) this);
            for (int i11 = 0; i11 < this.mItems.size(); i11++) {
                ItemInfo itemInfo = this.mItems.get(i11);
                this.mAdapter.destroyItem((ViewGroup) this, itemInfo.position, itemInfo.object);
            }
            this.mAdapter.finishUpdate((ViewGroup) this);
            this.mItems.clear();
            removeAllViews();
            this.mCurPosition = 0;
            scrollTo(0, 0);
        }
        this.mAdapter = socializePagerAdapter;
        this.mExpectedAdapterCount = 0;
        if (socializePagerAdapter != null) {
            if (this.mObserver == null) {
                this.mObserver = new PagerObserver();
            }
            this.mAdapter.setViewPagerObserver(this.mObserver);
            this.mPopulatePending = false;
            boolean z11 = this.mFirstLayout;
            this.mFirstLayout = true;
            this.mExpectedAdapterCount = this.mAdapter.getCount();
            if (this.mRestoredCurItem < 0) {
                if (z11) {
                    requestLayout();
                    return;
                } else {
                    populate();
                    return;
                }
            }
            this.mAdapter.restoreState(this.mRestoredAdapterState, this.mRestoredClassLoader);
            setCurrentItemInternal(this.mRestoredCurItem, false, true);
            this.mRestoredCurItem = -1;
            this.mRestoredAdapterState = null;
            this.mRestoredClassLoader = null;
        }
    }

    public void setCurrentItemInternal(int i11, boolean z11, boolean z12, int i12) throws Resources.NotFoundException {
        SocializePagerAdapter socializePagerAdapter = this.mAdapter;
        if (socializePagerAdapter == null || socializePagerAdapter.getCount() <= 0) {
            return;
        }
        if (z12 || this.mCurPosition != i11 || this.mItems.size() == 0) {
            if (i11 < 0) {
                i11 = 0;
            } else if (i11 >= this.mAdapter.getCount()) {
                i11 = this.mAdapter.getCount() - 1;
            }
            int i13 = this.mOffscreenPageLimit;
            int i14 = this.mCurPosition;
            if (i11 > i14 + i13 || i11 < i14 - i13) {
                for (int i15 = 0; i15 < this.mItems.size(); i15++) {
                    this.mItems.get(i15).scrolling = true;
                }
            }
            boolean z13 = this.mCurPosition != i11;
            if (!this.mFirstLayout) {
                populate(i11);
                scrollToItem(i11, z11, i12, z13);
            } else {
                this.mCurPosition = i11;
                if (z13) {
                    dispatchOnPageSelected(i11);
                }
                requestLayout();
            }
        }
    }

    public void setScrollState(int i11) {
        if (this.mScrollState == i11) {
            return;
        }
        this.mScrollState = i11;
        dispatchOnScrollStateChanged(i11);
    }

    public void smoothScrollTo(int i11, int i12, int i13) throws Resources.NotFoundException {
        int scrollX;
        if (getChildCount() == 0) {
            return;
        }
        Scroller scroller = this.mScroller;
        if (scroller == null || scroller.isFinished()) {
            scrollX = getScrollX();
        } else {
            scrollX = this.mIsScrollStarted ? this.mScroller.getCurrX() : this.mScroller.getStartX();
            this.mScroller.abortAnimation();
        }
        int i14 = scrollX;
        int scrollY = getScrollY();
        int i15 = i11 - i14;
        int i16 = i12 - scrollY;
        if (i15 == 0 && i16 == 0) {
            completeScroll(false);
            populate();
            setScrollState(0);
            return;
        }
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i17 = clientWidth / 2;
        float f11 = clientWidth;
        float f12 = i17;
        float fDistanceInfluenceForSnapDuration = f12 + (distanceInfluenceForSnapDuration(Math.min(1.0f, (Math.abs(i15) * 1.0f) / f11)) * f12);
        int iAbs = Math.abs(i13);
        int iMin = Math.min(iAbs > 0 ? Math.round(Math.abs(fDistanceInfluenceForSnapDuration / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i15) / (f11 * this.mAdapter.getPageWidth(this.mCurPosition))) + 1.0f) * 100.0f), 600);
        this.mIsScrollStarted = false;
        this.mScroller.startScroll(i14, scrollY, i15, i16, iMin);
        ViewCompat.postInvalidateOnAnimation(this);
    }

    private int determineTargetPage(int i11, float f11, int i12, int i13) {
        float f12;
        if (Math.abs(i13) > this.mFlingDistance && Math.abs(i12) > this.mMinimumVelocity) {
            if (i12 <= 0) {
                i11++;
            }
        } else {
            if (i11 >= this.mCurPosition) {
                f12 = 0.4f;
            } else {
                f12 = 0.6f;
            }
            i11 += (int) (f11 + f12);
        }
        if (this.mItems.size() > 0) {
            return Math.max(this.mItems.get(0).position, Math.min(i11, this.mItems.get(r4.size() - 1).position));
        }
        return i11;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private ItemInfo infoForCurrentScrollPosition() {
        float scrollX;
        int i11;
        int clientWidth = getClientWidth();
        if (clientWidth > 0) {
            scrollX = getScrollX() / clientWidth;
        } else {
            scrollX = 0.0f;
        }
        int i12 = -1;
        ItemInfo itemInfo = null;
        int i13 = 0;
        boolean z11 = true;
        float f11 = 0.0f;
        while (i13 < this.mItems.size()) {
            ItemInfo itemInfo2 = this.mItems.get(i13);
            if (!z11 && itemInfo2.position != (i11 = i12 + 1)) {
                itemInfo2 = this.mTempItem;
                itemInfo2.offset = f11 + 0.0f + 0.0f;
                itemInfo2.position = i11;
                i13--;
            }
            f11 = itemInfo2.offset;
            float f12 = 1.0f + f11 + 0.0f;
            if (!z11 && scrollX < f11) {
                break;
            }
            if (scrollX >= f12 && i13 != this.mItems.size() - 1) {
                i12 = itemInfo2.position;
                i13++;
                itemInfo = itemInfo2;
                z11 = false;
            } else {
                return itemInfo2;
            }
        }
        return itemInfo;
    }

    private void onSecondaryPointerUp(MotionEvent motionEvent) {
        int i11;
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (motionEvent.getPointerId(actionIndex) == this.mActivePointerId) {
            if (actionIndex == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            this.mLastMotionX = motionEvent.getX(i11);
            this.mActivePointerId = motionEvent.getPointerId(i11);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private void requestParentDisallowInterceptTouchEvent(boolean z11) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z11);
        }
    }

    private void scrollToItem(int i11, boolean z11, int i12, boolean z12) throws Resources.NotFoundException {
        int clientWidth;
        ItemInfo itemInfoInfoForPosition = infoForPosition(i11);
        if (itemInfoInfoForPosition != null) {
            clientWidth = (int) (getClientWidth() * Math.max(this.mFirstOffset, Math.min(itemInfoInfoForPosition.offset, this.mLastOffset)));
        } else {
            clientWidth = 0;
        }
        if (z11) {
            smoothScrollTo(clientWidth, 0, i12);
            if (z12) {
                dispatchOnPageSelected(i11);
                return;
            }
            return;
        }
        if (z12) {
            dispatchOnPageSelected(i11);
        }
        completeScroll(false);
        scrollTo(clientWidth, 0);
        pageScrolled(clientWidth);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i11, int i12) {
        ItemInfo itemInfoInfoForChild;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i13 = 0; i13 < getChildCount(); i13++) {
                View childAt = getChildAt(i13);
                if (childAt.getVisibility() == 0 && (itemInfoInfoForChild = infoForChild(childAt)) != null && itemInfoInfoForChild.position == this.mCurPosition) {
                    childAt.addFocusables(arrayList, i11, i12);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i12 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        boolean z11 = layoutParams2.isDecor;
        layoutParams2.isDecor = z11;
        if (this.mInLayout) {
            if (!z11) {
                layoutParams2.needsMeasure = true;
                addViewInLayout(view, i11, layoutParams);
                return;
            }
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
        super.addView(view, i11, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean arrowScroll(int i11) throws Resources.NotFoundException {
        boolean zPageLeft;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        } else if (viewFindFocus != null) {
            for (ViewParent parent = viewFindFocus.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                if (parent == this) {
                    break;
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(viewFindFocus.getClass().getSimpleName());
            for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                sb2.append(" => ");
                sb2.append(parent2.getClass().getSimpleName());
            }
            Log.e(TAG, "arrowScroll tried to find focus based on non-child current focused view " + sb2.toString());
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i11);
        if (viewFindNextFocus != null && viewFindNextFocus != viewFindFocus) {
            if (i11 == 17) {
                int i12 = getChildRectInPagerCoordinates(this.mTempRect, viewFindNextFocus).left;
                int i13 = getChildRectInPagerCoordinates(this.mTempRect, viewFindFocus).left;
                if (viewFindFocus != null && i12 >= i13) {
                    zPageLeft = pageLeft();
                } else {
                    zPageLeft = viewFindNextFocus.requestFocus();
                }
            } else if (i11 == 66) {
                int i14 = getChildRectInPagerCoordinates(this.mTempRect, viewFindNextFocus).left;
                int i15 = getChildRectInPagerCoordinates(this.mTempRect, viewFindFocus).left;
                if (viewFindFocus != null && i14 <= i15) {
                    zPageLeft = pageRight();
                } else {
                    zPageLeft = viewFindNextFocus.requestFocus();
                }
            }
        } else if (i11 != 17 && i11 != 1) {
            if (i11 != 66 && i11 != 2) {
                zPageLeft = false;
            } else {
                zPageLeft = pageRight();
            }
        } else {
            zPageLeft = pageLeft();
        }
        if (zPageLeft) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i11));
        }
        return zPageLeft;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!super.dispatchKeyEvent(keyEvent) && !executeKeyEvent(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        ItemInfo itemInfoInfoForChild;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (itemInfoInfoForChild = infoForChild(childAt)) != null && itemInfoInfoForChild.position == this.mCurPosition && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    public boolean executeKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode != 22) {
                    if (keyCode == 61) {
                        if (KeyEventCompat.hasNoModifiers(keyEvent)) {
                            return arrowScroll(2);
                        }
                        if (KeyEventCompat.hasModifiers(keyEvent, 1)) {
                            return arrowScroll(1);
                        }
                        return false;
                    }
                    return false;
                }
                return arrowScroll(66);
            }
            return arrowScroll(17);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public ItemInfo infoForAnyChild(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent != this) {
                if (parent != null && (parent instanceof View)) {
                    view = (View) parent;
                } else {
                    return null;
                }
            } else {
                return infoForChild(view);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        float f11;
        int action = motionEvent.getAction() & 255;
        if (action != 3 && action != 1) {
            if (action != 0) {
                if (this.mIsBeingDragged) {
                    return true;
                }
                if (this.mIsUnableToDrag) {
                    return false;
                }
            }
            if (action != 0) {
                if (action != 2) {
                    if (action == 6) {
                        onSecondaryPointerUp(motionEvent);
                    }
                } else {
                    int i11 = this.mActivePointerId;
                    if (i11 != -1) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(i11);
                        float x11 = motionEvent.getX(iFindPointerIndex);
                        float f12 = x11 - this.mLastMotionX;
                        float fAbs = Math.abs(f12);
                        float y11 = motionEvent.getY(iFindPointerIndex);
                        float fAbs2 = Math.abs(y11 - this.mInitialMotionY);
                        if (f12 != 0.0f && !isGutterDrag(this.mLastMotionX, f12) && canScroll(this, false, (int) f12, (int) x11, (int) y11)) {
                            this.mLastMotionX = x11;
                            this.mLastMotionY = y11;
                            this.mIsUnableToDrag = true;
                            return false;
                        }
                        int i12 = this.mTouchSlop;
                        if (fAbs > i12 && fAbs * 0.5f > fAbs2) {
                            this.mIsBeingDragged = true;
                            requestParentDisallowInterceptTouchEvent(true);
                            setScrollState(1);
                            if (f12 > 0.0f) {
                                f11 = this.mInitialMotionX + this.mTouchSlop;
                            } else {
                                f11 = this.mInitialMotionX - this.mTouchSlop;
                            }
                            this.mLastMotionX = f11;
                            this.mLastMotionY = y11;
                        } else if (fAbs2 > i12) {
                            this.mIsUnableToDrag = true;
                        }
                        if (this.mIsBeingDragged && performDrag(x11)) {
                            ViewCompat.postInvalidateOnAnimation(this);
                        }
                    }
                }
            } else {
                float x12 = motionEvent.getX();
                this.mInitialMotionX = x12;
                this.mLastMotionX = x12;
                float y12 = motionEvent.getY();
                this.mInitialMotionY = y12;
                this.mLastMotionY = y12;
                this.mActivePointerId = motionEvent.getPointerId(0);
                this.mIsUnableToDrag = false;
                this.mIsScrollStarted = true;
                this.mScroller.computeScrollOffset();
                if (this.mScrollState == 2 && Math.abs(this.mScroller.getFinalX() - this.mScroller.getCurrX()) > this.mCloseEnough) {
                    this.mScroller.abortAnimation();
                    this.mPopulatePending = false;
                    populate();
                    this.mIsBeingDragged = true;
                    requestParentDisallowInterceptTouchEvent(true);
                    setScrollState(1);
                } else {
                    completeScroll(false);
                    this.mIsBeingDragged = false;
                }
            }
            if (this.mVelocityTracker == null) {
                this.mVelocityTracker = VelocityTracker.obtain();
            }
            this.mVelocityTracker.addMovement(motionEvent);
            return this.mIsBeingDragged;
        }
        resetTouch();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) throws Resources.NotFoundException {
        ItemInfo itemInfoInfoForChild;
        int childCount = getChildCount();
        int i15 = i13 - i11;
        int i16 = i14 - i12;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int i17 = (i15 - paddingLeft) - paddingRight;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (!layoutParams.isDecor && (itemInfoInfoForChild = infoForChild(childAt)) != null) {
                    float f11 = i17;
                    int i19 = ((int) (itemInfoInfoForChild.offset * f11)) + paddingLeft;
                    if (layoutParams.needsMeasure) {
                        layoutParams.needsMeasure = false;
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (f11 * layoutParams.widthFactor), 1073741824), View.MeasureSpec.makeMeasureSpec((i16 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt.layout(i19, paddingTop, childAt.getMeasuredWidth() + i19, childAt.getMeasuredHeight() + paddingTop);
                }
            }
        }
        if (this.mFirstLayout) {
            scrollToItem(this.mCurPosition, false, 0, false);
        }
        this.mFirstLayout = false;
    }

    public void onPageScrolled(int i11, float f11, int i12) {
        dispatchOnPageScrolled(i11, f11, i12);
        this.mCalledSuper = true;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i11, Rect rect) {
        int i12;
        int i13;
        int i14;
        ItemInfo itemInfoInfoForChild;
        int childCount = getChildCount();
        if ((i11 & 2) != 0) {
            i13 = childCount;
            i12 = 0;
            i14 = 1;
        } else {
            i12 = childCount - 1;
            i13 = -1;
            i14 = -1;
        }
        while (i12 != i13) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() == 0 && (itemInfoInfoForChild = infoForChild(childAt)) != null && itemInfoInfoForChild.position == this.mCurPosition && childAt.requestFocus(i11, rect)) {
                return true;
            }
            i12 += i14;
        }
        return false;
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (i11 != i13) {
            recomputeScrollPosition(i11, i13, 0, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        SocializePagerAdapter socializePagerAdapter;
        float f11;
        boolean zResetTouch = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (socializePagerAdapter = this.mAdapter) == null || socializePagerAdapter.getCount() == 0) {
            return false;
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action != 5) {
                            if (action == 6) {
                                onSecondaryPointerUp(motionEvent);
                                this.mLastMotionX = motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId));
                            }
                        } else {
                            int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
                            this.mLastMotionX = motionEvent.getX(actionIndex);
                            this.mActivePointerId = motionEvent.getPointerId(actionIndex);
                        }
                    } else if (this.mIsBeingDragged) {
                        scrollToItem(this.mCurPosition, true, 0, false);
                        zResetTouch = resetTouch();
                    }
                } else if (!this.mIsBeingDragged) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
                    if (iFindPointerIndex == -1) {
                        zResetTouch = resetTouch();
                    } else {
                        float x11 = motionEvent.getX(iFindPointerIndex);
                        float fAbs = Math.abs(x11 - this.mLastMotionX);
                        float y11 = motionEvent.getY(iFindPointerIndex);
                        float fAbs2 = Math.abs(y11 - this.mLastMotionY);
                        if (fAbs > this.mTouchSlop && fAbs > fAbs2) {
                            this.mIsBeingDragged = true;
                            requestParentDisallowInterceptTouchEvent(true);
                            float f12 = this.mInitialMotionX;
                            if (x11 - f12 > 0.0f) {
                                f11 = f12 + this.mTouchSlop;
                            } else {
                                f11 = f12 - this.mTouchSlop;
                            }
                            this.mLastMotionX = f11;
                            this.mLastMotionY = y11;
                            setScrollState(1);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                        if (this.mIsBeingDragged) {
                        }
                    }
                } else if (this.mIsBeingDragged) {
                    zResetTouch = performDrag(motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId)));
                }
            } else if (this.mIsBeingDragged) {
                VelocityTracker velocityTracker = this.mVelocityTracker;
                velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
                int xVelocity = (int) VelocityTrackerCompat.getXVelocity(velocityTracker, this.mActivePointerId);
                this.mPopulatePending = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                ItemInfo itemInfoInfoForCurrentScrollPosition = infoForCurrentScrollPosition();
                setCurrentItemInternal(determineTargetPage(itemInfoInfoForCurrentScrollPosition.position, ((scrollX / clientWidth) - itemInfoInfoForCurrentScrollPosition.offset) / 1.0f, xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId)) - this.mInitialMotionX)), true, true, xVelocity);
                zResetTouch = resetTouch();
            }
        } else {
            this.mScroller.abortAnimation();
            this.mPopulatePending = false;
            populate();
            float x12 = motionEvent.getX();
            this.mInitialMotionX = x12;
            this.mLastMotionX = x12;
            float y12 = motionEvent.getY();
            this.mInitialMotionY = y12;
            this.mLastMotionY = y12;
            this.mActivePointerId = motionEvent.getPointerId(0);
        }
        if (zResetTouch) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
        return true;
    }

    public void setCurrentItem(int i11, boolean z11) throws Resources.NotFoundException {
        this.mPopulatePending = false;
        setCurrentItemInternal(i11, z11, false);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public SocializeViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mActivePointerId = -1;
        this.mOffscreenPageLimit = 1;
        this.mItems = new ArrayList();
        this.mTempItem = new ItemInfo();
        this.mRestoredCurItem = -1;
        this.mRestoredAdapterState = null;
        this.mRestoredClassLoader = null;
        this.mTempRect = new Rect();
        this.mEndScrollRunnable = new Runnable() { // from class: com.umeng.socialize.shareboard.widgets.SocializeViewPager.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws Resources.NotFoundException {
                NBSRunnableInstrumentation.preRunMethod(this);
                SocializeViewPager.this.setScrollState(0);
                SocializeViewPager.this.populate();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        this.mScrollState = 0;
        init();
    }

    public SocializeViewPager(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.mActivePointerId = -1;
        this.mOffscreenPageLimit = 1;
        this.mItems = new ArrayList();
        this.mTempItem = new ItemInfo();
        this.mRestoredCurItem = -1;
        this.mRestoredAdapterState = null;
        this.mRestoredClassLoader = null;
        this.mTempRect = new Rect();
        this.mEndScrollRunnable = new Runnable() { // from class: com.umeng.socialize.shareboard.widgets.SocializeViewPager.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws Resources.NotFoundException {
                NBSRunnableInstrumentation.preRunMethod(this);
                SocializeViewPager.this.setScrollState(0);
                SocializeViewPager.this.populate();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        this.mScrollState = 0;
        init();
    }

    @TargetApi(21)
    public SocializeViewPager(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.mActivePointerId = -1;
        this.mOffscreenPageLimit = 1;
        this.mItems = new ArrayList();
        this.mTempItem = new ItemInfo();
        this.mRestoredCurItem = -1;
        this.mRestoredAdapterState = null;
        this.mRestoredClassLoader = null;
        this.mTempRect = new Rect();
        this.mEndScrollRunnable = new Runnable() { // from class: com.umeng.socialize.shareboard.widgets.SocializeViewPager.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws Resources.NotFoundException {
                NBSRunnableInstrumentation.preRunMethod(this);
                SocializeViewPager.this.setScrollState(0);
                SocializeViewPager.this.populate();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        this.mScrollState = 0;
        init();
    }
}
