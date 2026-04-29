package com.viewpagerindicator;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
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
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TitlePageIndicator extends View implements PageIndicator {

    /* renamed from: B */
    public static final float f121250B = 0.25f;

    /* renamed from: C */
    public static final float f121251C = 0.05f;

    /* renamed from: D */
    public static final String f121252D = "";

    /* renamed from: E */
    public static final int f121253E = -1;

    /* renamed from: A */
    public InterfaceC31606b f121254A;

    /* renamed from: a */
    public ViewPager f121255a;

    /* renamed from: b */
    public ViewPager.OnPageChangeListener f121256b;

    /* renamed from: c */
    public int f121257c;

    /* renamed from: d */
    public float f121258d;

    /* renamed from: e */
    public int f121259e;

    /* renamed from: f */
    public final Paint f121260f;

    /* renamed from: g */
    public boolean f121261g;

    /* renamed from: h */
    public int f121262h;

    /* renamed from: i */
    public int f121263i;

    /* renamed from: j */
    public Path f121264j;

    /* renamed from: k */
    public final Rect f121265k;

    /* renamed from: l */
    public final Paint f121266l;

    /* renamed from: m */
    public IndicatorStyle f121267m;

    /* renamed from: n */
    public LinePosition f121268n;

    /* renamed from: o */
    public final Paint f121269o;

    /* renamed from: p */
    public float f121270p;

    /* renamed from: q */
    public float f121271q;

    /* renamed from: r */
    public float f121272r;

    /* renamed from: s */
    public float f121273s;

    /* renamed from: t */
    public float f121274t;

    /* renamed from: u */
    public float f121275u;

    /* renamed from: v */
    public float f121276v;

    /* renamed from: w */
    public int f121277w;

    /* renamed from: x */
    public float f121278x;

    /* renamed from: y */
    public int f121279y;

    /* renamed from: z */
    public boolean f121280z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C31604a();
        int currentPage;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.viewpagerindicator.TitlePageIndicator$SavedState$a */
        public class C31604a implements Parcelable.Creator<SavedState> {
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

        public /* synthetic */ SavedState(Parcel parcel, C31605a c31605a) {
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
    /* renamed from: com.viewpagerindicator.TitlePageIndicator$b */
    public interface InterfaceC31606b {
        /* renamed from: a */
        void m127650a(int position);
    }

    public TitlePageIndicator(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public final void m127644c(Rect curViewBound, float curViewWidth, int left) {
        float f11 = this.f121275u;
        curViewBound.left = (int) (left + f11);
        curViewBound.right = (int) (f11 + curViewWidth);
    }

    /* renamed from: d */
    public final void m127645d(Rect curViewBound, float curViewWidth, int right) {
        int i11 = (int) (right - this.f121275u);
        curViewBound.right = i11;
        curViewBound.left = (int) (i11 - curViewWidth);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum IndicatorStyle {
        None(0),
        Triangle(1),
        Underline(2);

        public final int value;

        IndicatorStyle(int value) {
            this.value = value;
        }

        public static IndicatorStyle fromValue(int value) {
            for (IndicatorStyle indicatorStyle : values()) {
                if (indicatorStyle.value == value) {
                    return indicatorStyle;
                }
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LinePosition {
        Bottom(0),
        Top(1);

        public final int value;

        LinePosition(int value) {
            this.value = value;
        }

        public static LinePosition fromValue(int value) {
            for (LinePosition linePosition : values()) {
                if (linePosition.value == value) {
                    return linePosition;
                }
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.viewpagerindicator.TitlePageIndicator$a */
    public static /* synthetic */ class C31605a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f121281a;

        static {
            int[] iArr = new int[IndicatorStyle.values().length];
            f121281a = iArr;
            try {
                iArr[IndicatorStyle.Triangle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f121281a[IndicatorStyle.Underline.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public TitlePageIndicator(Context context, AttributeSet attrs) {
        this(context, attrs, C25727R.attr.vpiTitlePageIndicatorStyle);
    }

    /* renamed from: a */
    public final Rect m127642a(int index, Paint paint) {
        Rect rect = new Rect();
        CharSequence charSequenceM127646e = m127646e(index);
        rect.right = (int) paint.measureText(charSequenceM127646e, 0, charSequenceM127646e.length());
        rect.bottom = (int) (paint.descent() - paint.ascent());
        return rect;
    }

    /* renamed from: b */
    public final ArrayList<Rect> m127643b(Paint paint) {
        ArrayList<Rect> arrayList = new ArrayList<>();
        int count = this.f121255a.getAdapter().getCount();
        int width = getWidth();
        int i11 = width / 2;
        for (int i12 = 0; i12 < count; i12++) {
            Rect rectM127642a = m127642a(i12, paint);
            int i13 = rectM127642a.right - rectM127642a.left;
            int i14 = rectM127642a.bottom - rectM127642a.top;
            int i15 = (int) ((i11 - (i13 / 2.0f)) + (((i12 - this.f121257c) - this.f121258d) * width));
            rectM127642a.left = i15;
            rectM127642a.right = i15 + i13;
            rectM127642a.top = 0;
            rectM127642a.bottom = i14;
            arrayList.add(rectM127642a);
        }
        return arrayList;
    }

    /* renamed from: e */
    public final CharSequence m127646e(int i11) {
        CharSequence pageTitle = this.f121255a.getAdapter().getPageTitle(i11);
        return pageTitle == null ? "" : pageTitle;
    }

    /* renamed from: f */
    public boolean m127647f() {
        return this.f121261g;
    }

    public float getClipPadding() {
        return this.f121275u;
    }

    public int getFooterColor() {
        return this.f121266l.getColor();
    }

    public float getFooterIndicatorHeight() {
        return this.f121270p;
    }

    public float getFooterIndicatorPadding() {
        return this.f121272r;
    }

    public IndicatorStyle getFooterIndicatorStyle() {
        return this.f121267m;
    }

    public float getFooterLineHeight() {
        return this.f121276v;
    }

    public LinePosition getLinePosition() {
        return this.f121268n;
    }

    public int getSelectedColor() {
        return this.f121263i;
    }

    public int getTextColor() {
        return this.f121262h;
    }

    public float getTextSize() {
        return this.f121260f.getTextSize();
    }

    public float getTitlePadding() {
        return this.f121273s;
    }

    public float getTopPadding() {
        return this.f121274t;
    }

    public Typeface getTypeface() {
        return this.f121260f.getTypeface();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws Resources.NotFoundException {
        int count;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        CharSequence charSequence;
        float f11;
        ViewPager viewPager;
        super.onDraw(canvas);
        ViewPager viewPager2 = this.f121255a;
        if (viewPager2 == null || (count = viewPager2.getAdapter().getCount()) == 0) {
            return;
        }
        if (this.f121257c == -1 && (viewPager = this.f121255a) != null) {
            this.f121257c = viewPager.getCurrentItem();
        }
        ArrayList<Rect> arrayListM127643b = m127643b(this.f121260f);
        int size = arrayListM127643b.size();
        if (this.f121257c >= size) {
            setCurrentItem(size - 1);
            return;
        }
        int i16 = count - 1;
        float width = getWidth() / 2.0f;
        int left = getLeft();
        float f12 = left + this.f121275u;
        int width2 = getWidth();
        int height = getHeight();
        int i17 = left + width2;
        float f13 = i17 - this.f121275u;
        int i18 = this.f121257c;
        float f14 = this.f121258d;
        if (f14 <= 0.5d) {
            i11 = i18;
        } else {
            f14 = 1.0f - f14;
            i11 = i18 + 1;
        }
        boolean z11 = f14 <= 0.25f;
        boolean z12 = f14 <= 0.05f;
        float f15 = (0.25f - f14) / 0.25f;
        Rect rect = arrayListM127643b.get(i18);
        int i19 = rect.right;
        int i21 = rect.left;
        float f16 = i19 - i21;
        if (i21 < f12) {
            m127644c(rect, f16, left);
        }
        if (rect.right > f13) {
            m127645d(rect, f16, i17);
        }
        int i22 = this.f121257c;
        if (i22 > 0) {
            int i23 = i22 - 1;
            while (i23 >= 0) {
                Rect rect2 = arrayListM127643b.get(i23);
                int i24 = rect2.left;
                if (i24 < f12) {
                    int i25 = rect2.right - i24;
                    m127644c(rect2, i25, left);
                    Rect rect3 = arrayListM127643b.get(i23 + 1);
                    float f17 = rect2.right;
                    f11 = f12;
                    float f18 = this.f121273s;
                    if (f17 + f18 > rect3.left) {
                        int i26 = (int) ((r7 - i25) - f18);
                        rect2.left = i26;
                        rect2.right = i26 + i25;
                    }
                } else {
                    f11 = f12;
                }
                i23--;
                f12 = f11;
            }
        }
        int i27 = this.f121257c;
        if (i27 < i16) {
            for (int i28 = i27 + 1; i28 < count; i28++) {
                Rect rect4 = arrayListM127643b.get(i28);
                int i29 = rect4.right;
                if (i29 > f13) {
                    int i31 = i29 - rect4.left;
                    m127645d(rect4, i31, i17);
                    Rect rect5 = arrayListM127643b.get(i28 - 1);
                    float f19 = rect4.left;
                    float f21 = this.f121273s;
                    float f22 = f19 - f21;
                    int i32 = rect5.right;
                    if (f22 < i32) {
                        int i33 = (int) (i32 + f21);
                        rect4.left = i33;
                        rect4.right = i33 + i31;
                    }
                }
            }
        }
        int i34 = this.f121262h >>> 24;
        int i35 = 0;
        while (i35 < count) {
            Rect rect6 = arrayListM127643b.get(i35);
            int i36 = rect6.left;
            if ((i36 <= left || i36 >= i17) && ((i13 = rect6.right) <= left || i13 >= i17)) {
                i14 = i17;
                i15 = count;
            } else {
                boolean z13 = i35 == i11;
                CharSequence charSequenceM127646e = m127646e(i35);
                this.f121260f.setFakeBoldText(z13 && z12 && this.f121261g);
                this.f121260f.setColor(this.f121262h);
                if (z13 && z11) {
                    this.f121260f.setAlpha(i34 - ((int) (i34 * f15)));
                }
                if (i35 < size - 1) {
                    Rect rect7 = arrayListM127643b.get(i35 + 1);
                    int i37 = rect6.right;
                    float f23 = this.f121273s;
                    charSequence = charSequenceM127646e;
                    if (i37 + f23 > rect7.left) {
                        int i38 = i37 - rect6.left;
                        int i39 = (int) ((r4 - i38) - f23);
                        rect6.left = i39;
                        rect6.right = i39 + i38;
                    }
                } else {
                    charSequence = charSequenceM127646e;
                }
                CharSequence charSequence2 = charSequence;
                i14 = i17;
                i15 = count;
                canvas.drawText(charSequence2, 0, charSequence.length(), rect6.left, this.f121274t + rect6.bottom, this.f121260f);
                if (z13 && z11) {
                    this.f121260f.setColor(this.f121263i);
                    this.f121260f.setAlpha((int) ((this.f121263i >>> 24) * f15));
                    canvas.drawText(charSequence2, 0, charSequence2.length(), rect6.left, rect6.bottom + this.f121274t, this.f121260f);
                }
            }
            i35++;
            i17 = i14;
            count = i15;
        }
        float f24 = this.f121276v;
        float f25 = this.f121270p;
        if (this.f121268n == LinePosition.Top) {
            f24 = -f24;
            f25 = -f25;
            i12 = 0;
        } else {
            i12 = height;
        }
        this.f121264j.reset();
        float f26 = i12;
        float f27 = f26 - (f24 / 2.0f);
        this.f121264j.moveTo(0.0f, f27);
        this.f121264j.lineTo(width2, f27);
        this.f121264j.close();
        canvas.drawPath(this.f121264j, this.f121266l);
        float f28 = f26 - f24;
        int i41 = C31605a.f121281a[this.f121267m.ordinal()];
        if (i41 == 1) {
            this.f121264j.reset();
            this.f121264j.moveTo(width, f28 - f25);
            this.f121264j.lineTo(width + f25, f28);
            this.f121264j.lineTo(width - f25, f28);
            this.f121264j.close();
            canvas.drawPath(this.f121264j, this.f121269o);
            return;
        }
        if (i41 == 2 && z11 && i11 < size) {
            float f29 = arrayListM127643b.get(i11).right;
            float f31 = this.f121271q;
            float f32 = f29 + f31;
            float f33 = r2.left - f31;
            float f34 = f28 - f25;
            this.f121264j.reset();
            this.f121264j.moveTo(f33, f28);
            this.f121264j.lineTo(f32, f28);
            this.f121264j.lineTo(f32, f34);
            this.f121264j.lineTo(f33, f34);
            this.f121264j.close();
            this.f121269o.setAlpha((int) (255.0f * f15));
            canvas.drawPath(this.f121264j, this.f121269o);
            this.f121269o.setAlpha(255);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
        this.f121259e = state;
        ViewPager.OnPageChangeListener onPageChangeListener = this.f121256b;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(state);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        this.f121257c = position;
        this.f121258d = positionOffset;
        invalidate();
        ViewPager.OnPageChangeListener onPageChangeListener = this.f121256b;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(position, positionOffset, positionOffsetPixels);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        if (this.f121259e == 0) {
            this.f121257c = position;
            invalidate();
        }
        ViewPager.OnPageChangeListener onPageChangeListener = this.f121256b;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(position);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        SavedState savedState = (SavedState) state;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f121257c = savedState.currentPage;
        requestLayout();
    }

    public void setClipPadding(float clipPadding) {
        this.f121275u = clipPadding;
        invalidate();
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void setCurrentItem(int item) throws Resources.NotFoundException {
        ViewPager viewPager = this.f121255a;
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        viewPager.setCurrentItem(item);
        this.f121257c = item;
        invalidate();
    }

    public void setFooterColor(int footerColor) {
        this.f121266l.setColor(footerColor);
        this.f121269o.setColor(footerColor);
        invalidate();
    }

    public void setFooterIndicatorHeight(float footerTriangleHeight) {
        this.f121270p = footerTriangleHeight;
        invalidate();
    }

    public void setFooterIndicatorPadding(float footerIndicatorPadding) {
        this.f121272r = footerIndicatorPadding;
        invalidate();
    }

    public void setFooterIndicatorStyle(IndicatorStyle indicatorStyle) {
        this.f121267m = indicatorStyle;
        invalidate();
    }

    public void setFooterLineHeight(float footerLineHeight) {
        this.f121276v = footerLineHeight;
        this.f121266l.setStrokeWidth(footerLineHeight);
        invalidate();
    }

    public void setLinePosition(LinePosition linePosition) {
        this.f121268n = linePosition;
        invalidate();
    }

    public void setOnCenterItemClickListener(InterfaceC31606b listener) {
        this.f121254A = listener;
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener listener) {
        this.f121256b = listener;
    }

    public void setSelectedBold(boolean selectedBold) {
        this.f121261g = selectedBold;
        invalidate();
    }

    public void setSelectedColor(int selectedColor) {
        this.f121263i = selectedColor;
        invalidate();
    }

    public void setTextColor(int textColor) {
        this.f121260f.setColor(textColor);
        this.f121262h = textColor;
        invalidate();
    }

    public void setTextSize(float textSize) {
        this.f121260f.setTextSize(textSize);
        invalidate();
    }

    public void setTitlePadding(float titlePadding) {
        this.f121273s = titlePadding;
        invalidate();
    }

    public void setTopPadding(float topPadding) {
        this.f121274t = topPadding;
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        this.f121260f.setTypeface(typeface);
        invalidate();
    }

    @Override // com.viewpagerindicator.PageIndicator
    public void setViewPager(ViewPager view) {
        ViewPager viewPager = this.f121255a;
        if (viewPager == view) {
            return;
        }
        if (viewPager != null) {
            viewPager.setOnPageChangeListener(null);
        }
        if (view.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f121255a = view;
        view.setOnPageChangeListener(this);
        invalidate();
    }

    public TitlePageIndicator(Context context, AttributeSet attrs, int defStyle) throws Resources.NotFoundException {
        super(context, attrs, defStyle);
        this.f121257c = -1;
        Paint paint = new Paint();
        this.f121260f = paint;
        this.f121264j = new Path();
        this.f121265k = new Rect();
        Paint paint2 = new Paint();
        this.f121266l = paint2;
        Paint paint3 = new Paint();
        this.f121269o = paint3;
        this.f121278x = -1.0f;
        this.f121279y = -1;
        if (isInEditMode()) {
            return;
        }
        Resources resources = getResources();
        int color = resources.getColor(C25727R.color.default_title_indicator_footer_color);
        float dimension = resources.getDimension(C25727R.dimen.default_title_indicator_footer_line_height);
        int integer = resources.getInteger(C25727R.integer.default_title_indicator_footer_indicator_style);
        float dimension2 = resources.getDimension(C25727R.dimen.default_title_indicator_footer_indicator_height);
        float dimension3 = resources.getDimension(C25727R.dimen.default_title_indicator_footer_indicator_underline_padding);
        float dimension4 = resources.getDimension(C25727R.dimen.default_title_indicator_footer_padding);
        int integer2 = resources.getInteger(C25727R.integer.default_title_indicator_line_position);
        int color2 = resources.getColor(C25727R.color.default_title_indicator_selected_color);
        boolean z11 = resources.getBoolean(C25727R.bool.default_title_indicator_selected_bold);
        int color3 = resources.getColor(C25727R.color.default_title_indicator_text_color);
        float dimension5 = resources.getDimension(C25727R.dimen.default_title_indicator_text_size);
        float dimension6 = resources.getDimension(C25727R.dimen.default_title_indicator_title_padding);
        float dimension7 = resources.getDimension(C25727R.dimen.default_title_indicator_clip_padding);
        float dimension8 = resources.getDimension(C25727R.dimen.default_title_indicator_top_padding);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.TitlePageIndicator, defStyle, 0);
        this.f121276v = typedArrayObtainStyledAttributes.getDimension(C25727R.styleable.TitlePageIndicator_footerLineHeight, dimension);
        this.f121267m = IndicatorStyle.fromValue(typedArrayObtainStyledAttributes.getInteger(C25727R.styleable.TitlePageIndicator_footerIndicatorStyle, integer));
        this.f121270p = typedArrayObtainStyledAttributes.getDimension(C25727R.styleable.TitlePageIndicator_footerIndicatorHeight, dimension2);
        this.f121271q = typedArrayObtainStyledAttributes.getDimension(C25727R.styleable.TitlePageIndicator_footerIndicatorUnderlinePadding, dimension3);
        this.f121272r = typedArrayObtainStyledAttributes.getDimension(C25727R.styleable.TitlePageIndicator_footerPadding, dimension4);
        this.f121268n = LinePosition.fromValue(typedArrayObtainStyledAttributes.getInteger(C25727R.styleable.TitlePageIndicator_linePosition, integer2));
        this.f121274t = typedArrayObtainStyledAttributes.getDimension(C25727R.styleable.TitlePageIndicator_topPadding, dimension8);
        this.f121273s = typedArrayObtainStyledAttributes.getDimension(C25727R.styleable.TitlePageIndicator_titlePadding, dimension6);
        this.f121275u = typedArrayObtainStyledAttributes.getDimension(C25727R.styleable.TitlePageIndicator_clipPadding, dimension7);
        this.f121263i = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.TitlePageIndicator_selectedColor, color2);
        this.f121262h = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.TitlePageIndicator_android_textColor, color3);
        this.f121261g = typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.TitlePageIndicator_selectedBold, z11);
        float dimension9 = typedArrayObtainStyledAttributes.getDimension(C25727R.styleable.TitlePageIndicator_android_textSize, dimension5);
        int color4 = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.TitlePageIndicator_footerColor, color);
        paint.setTextSize(dimension9);
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(this.f121276v);
        paint2.setColor(color4);
        paint3.setStyle(style);
        paint3.setColor(color4);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C25727R.styleable.TitlePageIndicator_android_background);
        if (drawable != null) {
            setBackgroundDrawable(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f121277w = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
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
        float size;
        int size2 = View.MeasureSpec.getSize(widthMeasureSpec);
        if (View.MeasureSpec.getMode(heightMeasureSpec) == 1073741824) {
            size = View.MeasureSpec.getSize(heightMeasureSpec);
        } else {
            this.f121265k.setEmpty();
            this.f121265k.bottom = (int) (this.f121260f.descent() - this.f121260f.ascent());
            Rect rect = this.f121265k;
            size = (rect.bottom - rect.top) + this.f121276v + this.f121272r + this.f121274t;
            if (this.f121267m != IndicatorStyle.None) {
                size += this.f121270p;
            }
        }
        setMeasuredDimension(size2, (int) size);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.currentPage = this.f121257c;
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
        ViewPager viewPager = this.f121255a;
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
                                if (MotionEventCompat.getPointerId(ev2, actionIndex) == this.f121279y) {
                                    if (actionIndex == 0) {
                                        i11 = 1;
                                    }
                                    this.f121279y = MotionEventCompat.getPointerId(ev2, i11);
                                }
                                this.f121278x = MotionEventCompat.getX(ev2, MotionEventCompat.findPointerIndex(ev2, this.f121279y));
                            }
                        } else {
                            int actionIndex2 = MotionEventCompat.getActionIndex(ev2);
                            this.f121278x = MotionEventCompat.getX(ev2, actionIndex2);
                            this.f121279y = MotionEventCompat.getPointerId(ev2, actionIndex2);
                        }
                    }
                } else {
                    float x11 = MotionEventCompat.getX(ev2, MotionEventCompat.findPointerIndex(ev2, this.f121279y));
                    float f11 = x11 - this.f121278x;
                    if (!this.f121280z && Math.abs(f11) > this.f121277w) {
                        this.f121280z = true;
                    }
                    if (this.f121280z) {
                        this.f121278x = x11;
                        if (this.f121255a.isFakeDragging() || this.f121255a.beginFakeDrag()) {
                            this.f121255a.fakeDragBy(f11);
                        }
                    }
                }
            } else {
                if (!this.f121280z) {
                    int count = this.f121255a.getAdapter().getCount();
                    float width = getWidth();
                    float f12 = width / 2.0f;
                    float f13 = width / 6.0f;
                    float f14 = f12 - f13;
                    float f15 = f12 + f13;
                    float x12 = ev2.getX();
                    if (x12 < f14) {
                        int i12 = this.f121257c;
                        if (i12 > 0) {
                            if (action != 3) {
                                this.f121255a.setCurrentItem(i12 - 1);
                            }
                            return true;
                        }
                    } else if (x12 > f15) {
                        int i13 = this.f121257c;
                        if (i13 < count - 1) {
                            if (action != 3) {
                                this.f121255a.setCurrentItem(i13 + 1);
                            }
                            return true;
                        }
                    } else {
                        InterfaceC31606b interfaceC31606b = this.f121254A;
                        if (interfaceC31606b != null && action != 3) {
                            interfaceC31606b.m127650a(this.f121257c);
                        }
                    }
                }
                this.f121280z = false;
                this.f121279y = -1;
                if (this.f121255a.isFakeDragging()) {
                    this.f121255a.endFakeDrag();
                }
            }
        } else {
            this.f121279y = MotionEventCompat.getPointerId(ev2, 0);
            this.f121278x = ev2.getX();
        }
        return true;
    }
}
