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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class LinePageIndicator extends View implements PageIndicator {

    /* renamed from: m */
    public static final int f121225m = -1;

    /* renamed from: a */
    public final Paint f121226a;

    /* renamed from: b */
    public final Paint f121227b;

    /* renamed from: c */
    public ViewPager f121228c;

    /* renamed from: d */
    public ViewPager.OnPageChangeListener f121229d;

    /* renamed from: e */
    public int f121230e;

    /* renamed from: f */
    public boolean f121231f;

    /* renamed from: g */
    public float f121232g;

    /* renamed from: h */
    public float f121233h;

    /* renamed from: i */
    public int f121234i;

    /* renamed from: j */
    public float f121235j;

    /* renamed from: k */
    public int f121236k;

    /* renamed from: l */
    public boolean f121237l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C31598a();
        int currentPage;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.viewpagerindicator.LinePageIndicator$SavedState$a */
        public class C31598a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel in2) {
                return new SavedState(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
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

    public LinePageIndicator(Context context) {
        this(context, null);
    }

    public LinePageIndicator(Context context, AttributeSet attrs) {
        this(context, attrs, C25727R.attr.vpiLinePageIndicatorStyle);
    }

    /* renamed from: a */
    public boolean m127630a() {
        return this.f121231f;
    }

    public float getGapWidth() {
        return this.f121233h;
    }

    public float getLineWidth() {
        return this.f121232g;
    }

    public int getSelectedColor() {
        return this.f121227b.getColor();
    }

    public float getStrokeWidth() {
        return this.f121227b.getStrokeWidth();
    }

    public int getUnselectedColor() {
        return this.f121226a.getColor();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws Resources.NotFoundException {
        super.onDraw(canvas);
        ViewPager viewPager = this.f121228c;
        if (viewPager == null) {
            return;
        }
        int i11 = 0;
        int count = viewPager.getAdapter() != null ? this.f121228c.getAdapter().getCount() : 0;
        if (count == 0) {
            return;
        }
        if (this.f121230e >= count) {
            setCurrentItem(count - 1);
            return;
        }
        float f11 = this.f121232g;
        float f12 = this.f121233h;
        float f13 = f11 + f12;
        float f14 = (count * f13) - f12;
        float paddingTop = getPaddingTop();
        float paddingLeft = getPaddingLeft();
        float paddingRight = getPaddingRight();
        float height = paddingTop + (((getHeight() - paddingTop) - getPaddingBottom()) / 2.0f);
        if (this.f121231f) {
            paddingLeft += (((getWidth() - paddingLeft) - paddingRight) / 2.0f) - (f14 / 2.0f);
        }
        while (i11 < count) {
            float f15 = paddingLeft + (i11 * f13);
            canvas.drawLine(f15, height, f15 + this.f121232g, height, i11 == this.f121230e ? this.f121227b : this.f121226a);
            i11++;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.f121229d;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(state);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.f121229d;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(position, positionOffset, positionOffsetPixels);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        this.f121230e = position;
        invalidate();
        ViewPager.OnPageChangeListener onPageChangeListener = this.f121229d;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(position);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        SavedState savedState = (SavedState) state;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f121230e = savedState.currentPage;
        requestLayout();
    }

    public void setCentered(boolean centered) {
        this.f121231f = centered;
        invalidate();
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void setCurrentItem(int item) throws Resources.NotFoundException {
        ViewPager viewPager = this.f121228c;
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        viewPager.setCurrentItem(item);
        this.f121230e = item;
        invalidate();
    }

    public void setGapWidth(float gapWidth) {
        this.f121233h = gapWidth;
        invalidate();
    }

    public void setLineWidth(float lineWidth) {
        this.f121232g = lineWidth;
        invalidate();
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener listener) {
        this.f121229d = listener;
    }

    public void setSelectedColor(int selectedColor) {
        this.f121227b.setColor(selectedColor);
        invalidate();
    }

    public void setStrokeWidth(float lineHeight) {
        this.f121227b.setStrokeWidth(lineHeight);
        this.f121226a.setStrokeWidth(lineHeight);
        invalidate();
    }

    public void setUnselectedColor(int unselectedColor) {
        this.f121226a.setColor(unselectedColor);
        invalidate();
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void setViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.f121228c;
        if (viewPager2 == viewPager) {
            return;
        }
        if (viewPager2 != null) {
            viewPager2.setOnPageChangeListener(null);
        }
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f121228c = viewPager;
        viewPager.setOnPageChangeListener(this);
        invalidate();
    }

    public LinePageIndicator(Context context, AttributeSet attrs, int defStyle) throws Resources.NotFoundException {
        super(context, attrs, defStyle);
        Paint paint = new Paint(1);
        this.f121226a = paint;
        Paint paint2 = new Paint(1);
        this.f121227b = paint2;
        this.f121235j = -1.0f;
        this.f121236k = -1;
        if (isInEditMode()) {
            return;
        }
        Resources resources = getResources();
        int color = resources.getColor(C25727R.color.default_line_indicator_selected_color);
        int color2 = resources.getColor(C25727R.color.default_line_indicator_unselected_color);
        float dimension = resources.getDimension(C25727R.dimen.default_line_indicator_line_width);
        float dimension2 = resources.getDimension(C25727R.dimen.default_line_indicator_gap_width);
        float dimension3 = resources.getDimension(C25727R.dimen.default_line_indicator_stroke_width);
        boolean z11 = resources.getBoolean(C25727R.bool.default_line_indicator_centered);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.LinePageIndicator, defStyle, 0);
        this.f121231f = typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.LinePageIndicator_centered, z11);
        this.f121232g = typedArrayObtainStyledAttributes.getDimension(C25727R.styleable.LinePageIndicator_lineWidth, dimension);
        this.f121233h = typedArrayObtainStyledAttributes.getDimension(C25727R.styleable.LinePageIndicator_gapWidth, dimension2);
        setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(C25727R.styleable.LinePageIndicator_strokeWidth, dimension3));
        paint.setColor(typedArrayObtainStyledAttributes.getColor(C25727R.styleable.LinePageIndicator_unselectedColor, color2));
        paint2.setColor(typedArrayObtainStyledAttributes.getColor(C25727R.styleable.LinePageIndicator_selectedColor, color));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C25727R.styleable.LinePageIndicator_android_background);
        if (drawable != null) {
            setBackgroundDrawable(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f121234i = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
    }

    /* renamed from: b */
    private int m127628b(int measureSpec) {
        float fMin;
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size = View.MeasureSpec.getSize(measureSpec);
        if (mode == 1073741824) {
            fMin = size;
        } else {
            float strokeWidth = this.f121227b.getStrokeWidth() + getPaddingTop() + getPaddingBottom();
            if (mode == Integer.MIN_VALUE) {
                fMin = Math.min(strokeWidth, size);
            } else {
                fMin = strokeWidth;
            }
        }
        return (int) Math.ceil(fMin);
    }

    /* renamed from: c */
    private int m127629c(int measureSpec) {
        float paddingLeft;
        ViewPager viewPager;
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size = View.MeasureSpec.getSize(measureSpec);
        if (mode != 1073741824 && (viewPager = this.f121228c) != null) {
            paddingLeft = getPaddingLeft() + getPaddingRight() + (viewPager.getAdapter().getCount() * this.f121232g) + ((r1 - 1) * this.f121233h);
            if (mode == Integer.MIN_VALUE) {
                paddingLeft = Math.min(paddingLeft, size);
            }
        } else {
            paddingLeft = size;
        }
        return (int) Math.ceil(paddingLeft);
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
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(m127629c(widthMeasureSpec), m127628b(heightMeasureSpec));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.currentPage = this.f121230e;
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
        ViewPager viewPager = this.f121228c;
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
                                if (MotionEventCompat.getPointerId(ev2, actionIndex) == this.f121236k) {
                                    if (actionIndex == 0) {
                                        i11 = 1;
                                    }
                                    this.f121236k = MotionEventCompat.getPointerId(ev2, i11);
                                }
                                this.f121235j = MotionEventCompat.getX(ev2, MotionEventCompat.findPointerIndex(ev2, this.f121236k));
                            }
                        } else {
                            int actionIndex2 = MotionEventCompat.getActionIndex(ev2);
                            this.f121235j = MotionEventCompat.getX(ev2, actionIndex2);
                            this.f121236k = MotionEventCompat.getPointerId(ev2, actionIndex2);
                        }
                    }
                } else {
                    float x11 = MotionEventCompat.getX(ev2, MotionEventCompat.findPointerIndex(ev2, this.f121236k));
                    float f11 = x11 - this.f121235j;
                    if (!this.f121237l && Math.abs(f11) > this.f121234i) {
                        this.f121237l = true;
                    }
                    if (this.f121237l) {
                        this.f121235j = x11;
                        if (this.f121228c.isFakeDragging() || this.f121228c.beginFakeDrag()) {
                            this.f121228c.fakeDragBy(f11);
                        }
                    }
                }
            } else {
                if (!this.f121237l) {
                    int count = this.f121228c.getAdapter().getCount();
                    float width = getWidth();
                    float f12 = width / 2.0f;
                    float f13 = width / 6.0f;
                    if (this.f121230e > 0 && ev2.getX() < f12 - f13) {
                        if (action != 3) {
                            this.f121228c.setCurrentItem(this.f121230e - 1);
                        }
                        return true;
                    }
                    if (this.f121230e < count - 1 && ev2.getX() > f12 + f13) {
                        if (action != 3) {
                            this.f121228c.setCurrentItem(this.f121230e + 1);
                        }
                        return true;
                    }
                }
                this.f121237l = false;
                this.f121236k = -1;
                if (this.f121228c.isFakeDragging()) {
                    this.f121228c.endFakeDrag();
                }
            }
        } else {
            this.f121236k = MotionEventCompat.getPointerId(ev2, 0);
            this.f121235j = ev2.getX();
        }
        return true;
    }
}
