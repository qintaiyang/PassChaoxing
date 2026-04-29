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
import com.chaoxing.android.log.C6335d;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CirclePageIndicator extends View implements PageIndicator {

    /* renamed from: s */
    public static final int f121201s = -1;

    /* renamed from: a */
    public float f121202a;

    /* renamed from: b */
    public final Paint f121203b;

    /* renamed from: c */
    public final Paint f121204c;

    /* renamed from: d */
    public final Paint f121205d;

    /* renamed from: e */
    public ViewPager f121206e;

    /* renamed from: f */
    public ViewPager.OnPageChangeListener f121207f;

    /* renamed from: g */
    public int f121208g;

    /* renamed from: h */
    public int f121209h;

    /* renamed from: i */
    public float f121210i;

    /* renamed from: j */
    public int f121211j;

    /* renamed from: k */
    public int f121212k;

    /* renamed from: l */
    public boolean f121213l;

    /* renamed from: m */
    public boolean f121214m;

    /* renamed from: n */
    public float f121215n;

    /* renamed from: o */
    public int f121216o;

    /* renamed from: p */
    public float f121217p;

    /* renamed from: q */
    public int f121218q;

    /* renamed from: r */
    public boolean f121219r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C31595a();
        int currentPage;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.viewpagerindicator.CirclePageIndicator$SavedState$a */
        public class C31595a implements Parcelable.Creator<SavedState> {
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

    public CirclePageIndicator(Context context) {
        this(context, null);
    }

    public CirclePageIndicator(Context context, AttributeSet attrs) {
        this(context, attrs, C25727R.attr.vpiCirclePageIndicatorStyle);
    }

    /* renamed from: a */
    public boolean m127620a() {
        return this.f121213l;
    }

    /* renamed from: b */
    public boolean m127621b() {
        return this.f121214m;
    }

    public float getDotPadding() {
        return this.f121215n;
    }

    public int getFillColor() {
        return this.f121205d.getColor();
    }

    public int getOrientation() {
        return this.f121212k;
    }

    public int getPageColor() {
        return this.f121203b.getColor();
    }

    public float getRadius() {
        return this.f121202a;
    }

    public int getStrokeColor() {
        return this.f121204c.getColor();
    }

    public float getStrokeWidth() {
        return this.f121204c.getStrokeWidth();
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.f121212k == 0) {
            setMeasuredDimension(m127622c(widthMeasureSpec), m127623d(heightMeasureSpec));
        } else {
            setMeasuredDimension(m127623d(widthMeasureSpec), m127622c(heightMeasureSpec));
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
        this.f121211j = state;
        ViewPager.OnPageChangeListener onPageChangeListener = this.f121207f;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(state);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        this.f121208g = position;
        this.f121210i = positionOffset;
        invalidate();
        ViewPager.OnPageChangeListener onPageChangeListener = this.f121207f;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(position, positionOffset, positionOffsetPixels);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        if (this.f121214m || this.f121211j == 0) {
            this.f121208g = position;
            this.f121209h = position;
            invalidate();
        }
        ViewPager.OnPageChangeListener onPageChangeListener = this.f121207f;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(position);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        SavedState savedState = (SavedState) state;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i11 = savedState.currentPage;
        this.f121208g = i11;
        this.f121209h = i11;
        requestLayout();
    }

    public void setCentered(boolean centered) {
        this.f121213l = centered;
        invalidate();
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void setCurrentItem(int item) throws Resources.NotFoundException {
        ViewPager viewPager = this.f121206e;
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        viewPager.setCurrentItem(item);
        this.f121208g = item;
        invalidate();
    }

    public void setDotPadding(float dotPadding) {
        this.f121215n = dotPadding;
        invalidate();
    }

    public void setFillColor(int fillColor) {
        this.f121205d.setColor(fillColor);
        invalidate();
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener listener) {
        this.f121207f = listener;
    }

    public void setOrientation(int orientation) {
        if (orientation != 0 && orientation != 1) {
            throw new IllegalArgumentException("Orientation must be either HORIZONTAL or VERTICAL.");
        }
        this.f121212k = orientation;
        requestLayout();
    }

    public void setPageColor(int pageColor) {
        this.f121203b.setColor(pageColor);
        invalidate();
    }

    public void setRadius(float radius) {
        this.f121202a = radius;
        invalidate();
    }

    public void setSnap(boolean snap) {
        this.f121214m = snap;
        invalidate();
    }

    public void setStrokeColor(int strokeColor) {
        this.f121204c.setColor(strokeColor);
        invalidate();
    }

    public void setStrokeWidth(float strokeWidth) {
        this.f121204c.setStrokeWidth(strokeWidth);
        invalidate();
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void setViewPager(ViewPager view) {
        ViewPager viewPager = this.f121206e;
        if (viewPager == view) {
            return;
        }
        if (viewPager != null) {
            viewPager.setOnPageChangeListener(null);
        }
        if (view.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f121206e = view;
        view.setOnPageChangeListener(this);
        invalidate();
    }

    public CirclePageIndicator(Context context, AttributeSet attrs, int defStyle) throws Resources.NotFoundException {
        super(context, attrs, defStyle);
        Paint paint = new Paint(1);
        this.f121203b = paint;
        Paint paint2 = new Paint(1);
        this.f121204c = paint2;
        Paint paint3 = new Paint(1);
        this.f121205d = paint3;
        this.f121217p = -1.0f;
        this.f121218q = -1;
        if (isInEditMode()) {
            return;
        }
        Resources resources = getResources();
        int color = resources.getColor(C25727R.color.default_circle_indicator_page_color);
        int color2 = resources.getColor(C25727R.color.default_circle_indicator_fill_color);
        int integer = resources.getInteger(C25727R.integer.default_circle_indicator_orientation);
        int color3 = resources.getColor(C25727R.color.default_circle_indicator_stroke_color);
        float dimension = resources.getDimension(C25727R.dimen.default_circle_indicator_stroke_width);
        float dimension2 = resources.getDimension(C25727R.dimen.default_circle_indicator_radius);
        boolean z11 = resources.getBoolean(C25727R.bool.default_circle_indicator_centered);
        boolean z12 = resources.getBoolean(C25727R.bool.default_circle_indicator_snap);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.CirclePageIndicator, defStyle, 0);
        this.f121213l = typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.CirclePageIndicator_centered, z11);
        this.f121212k = typedArrayObtainStyledAttributes.getInt(C25727R.styleable.CirclePageIndicator_android_orientation, integer);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(typedArrayObtainStyledAttributes.getColor(C25727R.styleable.CirclePageIndicator_pageColor, color));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(typedArrayObtainStyledAttributes.getColor(C25727R.styleable.CirclePageIndicator_strokeColor, color3));
        paint2.setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(C25727R.styleable.CirclePageIndicator_strokeWidth, dimension));
        paint3.setStyle(style);
        paint3.setColor(typedArrayObtainStyledAttributes.getColor(C25727R.styleable.CirclePageIndicator_fillColor, color2));
        this.f121202a = typedArrayObtainStyledAttributes.getDimension(C25727R.styleable.CirclePageIndicator_radius, dimension2);
        this.f121214m = typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.CirclePageIndicator_snap, z12);
        this.f121215n = typedArrayObtainStyledAttributes.getDimension(C25727R.styleable.CirclePageIndicator_dotPadding, 0.0f);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C25727R.styleable.CirclePageIndicator_android_background);
        if (drawable != null) {
            setBackgroundDrawable(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f121216o = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
    }

    @Override // com.viewpagerindicator.PageIndicator
    /* renamed from: P1 */
    public void mo127619P1(ViewPager view, int initialPosition) throws Resources.NotFoundException {
        setViewPager(view);
        setCurrentItem(initialPosition);
    }

    /* renamed from: c */
    public final int m127622c(int measureSpec) {
        ViewPager viewPager;
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size = View.MeasureSpec.getSize(measureSpec);
        if (mode != 1073741824 && (viewPager = this.f121206e) != null) {
            int count = viewPager.getAdapter().getCount();
            float paddingLeft = getPaddingLeft() + getPaddingRight();
            float f11 = this.f121202a;
            int i11 = (int) (paddingLeft + (count * 2 * f11) + ((count - 1) * f11) + 1.0f);
            if (mode == Integer.MIN_VALUE) {
                return Math.min(i11, size);
            }
            return i11;
        }
        return size;
    }

    /* renamed from: d */
    public final int m127623d(int measureSpec) {
        int mode = View.MeasureSpec.getMode(measureSpec);
        int size = View.MeasureSpec.getSize(measureSpec);
        if (mode == 1073741824) {
            return size;
        }
        int paddingTop = (int) ((this.f121202a * 2.0f) + getPaddingTop() + getPaddingBottom() + 1.0f);
        if (mode == Integer.MIN_VALUE) {
            return Math.min(paddingTop, size);
        }
        return paddingTop;
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void notifyDataSetChanged() {
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws Resources.NotFoundException {
        int count;
        int height;
        int paddingTop;
        int paddingBottom;
        int paddingLeft;
        int i11;
        float f11;
        float f12;
        float f13;
        super.onDraw(canvas);
        ViewPager viewPager = this.f121206e;
        if (viewPager == null || (count = viewPager.getAdapter().getCount()) == 0) {
            return;
        }
        if (this.f121208g >= count) {
            setCurrentItem(count - 1);
            return;
        }
        if (this.f121212k == 0) {
            height = getWidth();
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
            paddingLeft = getPaddingTop();
        } else {
            height = getHeight();
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
            paddingLeft = getPaddingLeft();
        }
        if (this.f121215n == 0.0f) {
            this.f121215n = this.f121202a;
        }
        float strokeWidth = this.f121202a;
        float f14 = this.f121215n;
        float f15 = (strokeWidth * 2.0f) + f14;
        float f16 = paddingLeft + strokeWidth;
        float f17 = paddingTop + strokeWidth;
        if (this.f121213l) {
            if (count > 1) {
                f13 = (((height - paddingTop) - paddingBottom) / 2.0f) - ((((count * 2) * strokeWidth) + ((count - 1) * f14)) / 2.0f);
            } else {
                f13 = (((height - paddingTop) - paddingBottom) / 2.0f) - strokeWidth;
            }
            f17 += f13;
        }
        if (this.f121204c.getStrokeWidth() > 0.0f) {
            strokeWidth -= this.f121204c.getStrokeWidth() / 2.0f;
        }
        for (int i12 = 0; i12 < count; i12++) {
            float f18 = (i12 * f15) + f17;
            if (this.f121212k == 0) {
                f12 = f16;
            } else {
                f12 = f18;
                f18 = f16;
            }
            if (this.f121203b.getAlpha() > 0) {
                canvas.drawCircle(f18, f12, strokeWidth, this.f121203b);
            }
            float f19 = this.f121202a;
            if (strokeWidth != f19) {
                canvas.drawCircle(f18, f12, f19, this.f121204c);
            }
        }
        boolean z11 = this.f121214m;
        if (z11) {
            i11 = this.f121209h;
        } else {
            i11 = this.f121208g;
        }
        float f21 = i11 * f15;
        if (!z11) {
            f21 += this.f121210i * f15;
        }
        if (this.f121212k == 0) {
            float f22 = f17 + f21;
            f11 = f16;
            f16 = f22;
        } else {
            f11 = f17 + f21;
        }
        canvas.drawCircle(f16, f11, this.f121202a, this.f121205d);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.currentPage = this.f121208g;
        return savedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00af  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent ev2) throws Resources.NotFoundException {
        if (super.onTouchEvent(ev2)) {
            return true;
        }
        ViewPager viewPager = this.f121206e;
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
                                if (MotionEventCompat.getPointerId(ev2, actionIndex) == this.f121218q) {
                                    if (actionIndex == 0) {
                                        i11 = 1;
                                    }
                                    this.f121218q = MotionEventCompat.getPointerId(ev2, i11);
                                }
                                this.f121217p = MotionEventCompat.getX(ev2, MotionEventCompat.findPointerIndex(ev2, this.f121218q));
                            }
                        } else {
                            int actionIndex2 = MotionEventCompat.getActionIndex(ev2);
                            this.f121217p = MotionEventCompat.getX(ev2, actionIndex2);
                            this.f121218q = MotionEventCompat.getPointerId(ev2, actionIndex2);
                        }
                    }
                } else {
                    float x11 = MotionEventCompat.getX(ev2, MotionEventCompat.findPointerIndex(ev2, this.f121218q));
                    float f11 = x11 - this.f121217p;
                    if (!this.f121219r && Math.abs(f11) > this.f121216o) {
                        this.f121219r = true;
                    }
                    if (this.f121219r) {
                        this.f121217p = x11;
                        if (this.f121206e.isFakeDragging() || this.f121206e.beginFakeDrag()) {
                            try {
                                this.f121206e.fakeDragBy(f11);
                            } catch (Exception e11) {
                                C6335d.m22919d().mo22955z("CirclePageIndicator", e11);
                            }
                        }
                    }
                }
            } else {
                if (!this.f121219r) {
                    int count = this.f121206e.getAdapter().getCount();
                    float width = getWidth();
                    float f12 = width / 2.0f;
                    float f13 = width / 6.0f;
                    if (this.f121208g > 0 && ev2.getX() < f12 - f13) {
                        if (action != 3) {
                            this.f121206e.setCurrentItem(this.f121208g - 1);
                        }
                        return true;
                    }
                    if (this.f121208g < count - 1 && ev2.getX() > f12 + f13) {
                        if (action != 3) {
                            this.f121206e.setCurrentItem(this.f121208g + 1);
                        }
                        return true;
                    }
                }
                this.f121219r = false;
                this.f121218q = -1;
                if (this.f121206e.isFakeDragging()) {
                    try {
                        this.f121206e.endFakeDrag();
                    } catch (Exception e12) {
                        C6335d.m22919d().mo22955z("CirclePageIndicator", e12);
                    }
                }
            }
        } else {
            this.f121218q = MotionEventCompat.getPointerId(ev2, 0);
            this.f121217p = ev2.getX();
        }
        return true;
    }
}
