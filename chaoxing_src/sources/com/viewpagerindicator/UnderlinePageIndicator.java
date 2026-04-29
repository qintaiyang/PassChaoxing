package com.viewpagerindicator;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.viewpager.widget.ViewPager;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UnderlinePageIndicator extends View implements PageIndicator {

    /* renamed from: p */
    public static final int f121282p = -1;

    /* renamed from: q */
    public static final int f121283q = 30;

    /* renamed from: a */
    public final Paint f121284a;

    /* renamed from: b */
    public boolean f121285b;

    /* renamed from: c */
    public int f121286c;

    /* renamed from: d */
    public int f121287d;

    /* renamed from: e */
    public int f121288e;

    /* renamed from: f */
    public ViewPager f121289f;

    /* renamed from: g */
    public ViewPager.OnPageChangeListener f121290g;

    /* renamed from: h */
    public int f121291h;

    /* renamed from: i */
    public int f121292i;

    /* renamed from: j */
    public float f121293j;

    /* renamed from: k */
    public int f121294k;

    /* renamed from: l */
    public float f121295l;

    /* renamed from: m */
    public int f121296m;

    /* renamed from: n */
    public boolean f121297n;

    /* renamed from: o */
    public final Runnable f121298o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C31607a();
        int currentPage;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.viewpagerindicator.UnderlinePageIndicator$SavedState$a */
        public class C31607a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel in2) {
                return new SavedState(in2, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, RunnableC31608a runnableC31608a) {
            this(parcel);
        }

        public SavedState(Parcelable superState) {
            super(superState);
        }

        private SavedState(Parcel in2) {
            super(in2);
            this.currentPage = in2.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            super.writeToParcel(dest, flags);
            dest.writeInt(this.currentPage);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.viewpagerindicator.UnderlinePageIndicator$a */
    public class RunnableC31608a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC31608a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!UnderlinePageIndicator.this.f121285b) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int iMax = Math.max(UnderlinePageIndicator.this.f121284a.getAlpha() - UnderlinePageIndicator.this.f121288e, 0);
            UnderlinePageIndicator.this.f121284a.setAlpha(iMax);
            UnderlinePageIndicator.this.invalidate();
            if (iMax > 0) {
                UnderlinePageIndicator.this.postDelayed(this, 30L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.viewpagerindicator.UnderlinePageIndicator$b */
    public class RunnableC31609b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC31609b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (UnderlinePageIndicator.this.f121285b) {
                UnderlinePageIndicator underlinePageIndicator = UnderlinePageIndicator.this;
                underlinePageIndicator.post(underlinePageIndicator.f121298o);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public UnderlinePageIndicator(Context context) {
        this(context, null);
    }

    public UnderlinePageIndicator(Context context, AttributeSet attrs) {
        this(context, attrs, C25727R.attr.vpiUnderlinePageIndicatorStyle);
    }

    public int getFadeDelay() {
        return this.f121286c;
    }

    public int getFadeLength() {
        return this.f121287d;
    }

    public boolean getFades() {
        return this.f121285b;
    }

    public int getSelectedColor() {
        return this.f121284a.getColor();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
        this.f121291h = state;
        ViewPager.OnPageChangeListener onPageChangeListener = this.f121290g;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(state);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        this.f121292i = position;
        this.f121293j = positionOffset;
        if (this.f121285b) {
            if (positionOffsetPixels > 0) {
                removeCallbacks(this.f121298o);
                this.f121284a.setAlpha(255);
            } else if (this.f121291h != 1) {
                postDelayed(this.f121298o, this.f121286c);
            }
        }
        invalidate();
        ViewPager.OnPageChangeListener onPageChangeListener = this.f121290g;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(position, positionOffset, positionOffsetPixels);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        if (this.f121291h == 0) {
            this.f121292i = position;
            this.f121293j = 0.0f;
            invalidate();
            this.f121298o.run();
        }
        ViewPager.OnPageChangeListener onPageChangeListener = this.f121290g;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(position);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        SavedState savedState = (SavedState) state;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f121292i = savedState.currentPage;
        requestLayout();
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void setCurrentItem(int item) throws Resources.NotFoundException {
        ViewPager viewPager = this.f121289f;
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        viewPager.setCurrentItem(item);
        this.f121292i = item;
        invalidate();
    }

    public void setFadeDelay(int fadeDelay) {
        this.f121286c = fadeDelay;
    }

    public void setFadeLength(int fadeLength) {
        this.f121287d = fadeLength;
        this.f121288e = 255 / (fadeLength / 30);
    }

    public void setFades(boolean fades) {
        if (fades != this.f121285b) {
            this.f121285b = fades;
            if (fades) {
                post(this.f121298o);
                return;
            }
            removeCallbacks(this.f121298o);
            this.f121284a.setAlpha(255);
            invalidate();
        }
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener listener) {
        this.f121290g = listener;
    }

    public void setSelectedColor(int selectedColor) {
        this.f121284a.setColor(selectedColor);
        invalidate();
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void setViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.f121289f;
        if (viewPager2 == viewPager) {
            return;
        }
        if (viewPager2 != null) {
            viewPager2.setOnPageChangeListener(null);
        }
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f121289f = viewPager;
        viewPager.setOnPageChangeListener(this);
        invalidate();
        post(new RunnableC31609b());
    }

    public UnderlinePageIndicator(Context context, AttributeSet attrs, int defStyle) throws Resources.NotFoundException {
        super(context, attrs, defStyle);
        this.f121284a = new Paint(1);
        this.f121295l = -1.0f;
        this.f121296m = -1;
        this.f121298o = new RunnableC31608a();
        if (isInEditMode()) {
            return;
        }
        Resources resources = getResources();
        boolean z11 = resources.getBoolean(C25727R.bool.default_underline_indicator_fades);
        int integer = resources.getInteger(C25727R.integer.default_underline_indicator_fade_delay);
        int integer2 = resources.getInteger(C25727R.integer.default_underline_indicator_fade_length);
        int color = resources.getColor(C25727R.color.default_underline_indicator_selected_color);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.UnderlinePageIndicator, defStyle, 0);
        setFades(typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.UnderlinePageIndicator_fades, z11));
        setSelectedColor(typedArrayObtainStyledAttributes.getColor(C25727R.styleable.UnderlinePageIndicator_selectedColor, color));
        setFadeDelay(typedArrayObtainStyledAttributes.getInteger(C25727R.styleable.UnderlinePageIndicator_fadeDelay, integer));
        setFadeLength(typedArrayObtainStyledAttributes.getInteger(C25727R.styleable.UnderlinePageIndicator_fadeLength, integer2));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C25727R.styleable.UnderlinePageIndicator_android_background);
        if (drawable != null) {
            setBackgroundDrawable(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f121294k = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
    }

    @Override // com.viewpagerindicator.PageIndicator
    /* renamed from: P1 */
    public void mo127619P1(ViewPager view, int initialPosition) throws Resources.NotFoundException {
        setViewPager(view);
        setCurrentItem(initialPosition);
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void notifyDataSetChanged() {
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws Resources.NotFoundException {
        int count;
        super.onDraw(canvas);
        ViewPager viewPager = this.f121289f;
        if (viewPager != null) {
            if (viewPager.getAdapter() != null) {
                count = this.f121289f.getAdapter().getCount();
            } else {
                count = 0;
            }
            if (count == 0) {
                return;
            }
            if (this.f121292i >= count) {
                setCurrentItem(count - 1);
                return;
            }
            float width = ((getWidth() - r1) - getPaddingRight()) / (count * 1.0f);
            float paddingLeft = getPaddingLeft() + ((this.f121292i + this.f121293j) * width);
            canvas.drawRect(paddingLeft, getPaddingTop(), paddingLeft + width, getHeight() - getPaddingBottom(), this.f121284a);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.currentPage = this.f121292i;
        return savedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a1  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent ev2) throws Resources.NotFoundException {
        if (super.onTouchEvent(ev2)) {
            return true;
        }
        ViewPager viewPager = this.f121289f;
        int i11 = 0;
        if (viewPager == null || viewPager.getAdapter().getCount() == 0) {
            return false;
        }
        int action = ev2.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action != 5) {
                            if (action == 6) {
                                int actionIndex = MotionEventCompat.getActionIndex(ev2);
                                if (MotionEventCompat.getPointerId(ev2, actionIndex) == this.f121296m) {
                                    if (actionIndex == 0) {
                                        i11 = 1;
                                    }
                                    this.f121296m = MotionEventCompat.getPointerId(ev2, i11);
                                }
                                this.f121295l = MotionEventCompat.getX(ev2, MotionEventCompat.findPointerIndex(ev2, this.f121296m));
                            }
                        } else {
                            int actionIndex2 = MotionEventCompat.getActionIndex(ev2);
                            this.f121295l = MotionEventCompat.getX(ev2, actionIndex2);
                            this.f121296m = MotionEventCompat.getPointerId(ev2, actionIndex2);
                        }
                    }
                } else {
                    float x11 = MotionEventCompat.getX(ev2, MotionEventCompat.findPointerIndex(ev2, this.f121296m));
                    float f11 = x11 - this.f121295l;
                    if (!this.f121297n && Math.abs(f11) > this.f121294k) {
                        this.f121297n = true;
                    }
                    if (this.f121297n) {
                        this.f121295l = x11;
                        if (this.f121289f.isFakeDragging() || this.f121289f.beginFakeDrag()) {
                            this.f121289f.fakeDragBy(f11);
                        }
                    }
                }
            } else {
                if (!this.f121297n) {
                    int count = this.f121289f.getAdapter().getCount();
                    float width = getWidth();
                    float f12 = width / 2.0f;
                    float f13 = width / 6.0f;
                    if (this.f121292i > 0 && ev2.getX() < f12 - f13) {
                        if (action != 3) {
                            this.f121289f.setCurrentItem(this.f121292i - 1);
                        }
                        return true;
                    }
                    if (this.f121292i < count - 1 && ev2.getX() > f12 + f13) {
                        if (action != 3) {
                            this.f121289f.setCurrentItem(this.f121292i + 1);
                        }
                        return true;
                    }
                }
                this.f121297n = false;
                this.f121296m = -1;
                if (this.f121289f.isFakeDragging()) {
                    this.f121289f.endFakeDrag();
                }
            }
        } else {
            this.f121296m = MotionEventCompat.getPointerId(ev2, 0);
            this.f121295l = ev2.getX();
        }
        return true;
    }
}
