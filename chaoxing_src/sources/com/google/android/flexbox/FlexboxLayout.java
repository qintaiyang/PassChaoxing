package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.flexbox.C26199h;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class FlexboxLayout extends ViewGroup implements InterfaceC26195d {

    /* renamed from: r */
    public static final int f100829r = 0;

    /* renamed from: s */
    public static final int f100830s = 1;

    /* renamed from: t */
    public static final int f100831t = 2;

    /* renamed from: u */
    public static final int f100832u = 4;

    /* renamed from: a */
    public int f100833a;

    /* renamed from: b */
    public int f100834b;

    /* renamed from: c */
    public int f100835c;

    /* renamed from: d */
    public int f100836d;

    /* renamed from: e */
    public int f100837e;

    /* renamed from: f */
    public int f100838f;

    /* renamed from: g */
    @Nullable
    public Drawable f100839g;

    /* renamed from: h */
    @Nullable
    public Drawable f100840h;

    /* renamed from: i */
    public int f100841i;

    /* renamed from: j */
    public int f100842j;

    /* renamed from: k */
    public int f100843k;

    /* renamed from: l */
    public int f100844l;

    /* renamed from: m */
    public int[] f100845m;

    /* renamed from: n */
    public SparseIntArray f100846n;

    /* renamed from: o */
    public C26199h f100847o;

    /* renamed from: p */
    public List<C26197f> f100848p;

    /* renamed from: q */
    public C26199h.b f100849q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new C26184a();
        private int mAlignSelf;
        private float mFlexBasisPercent;
        private float mFlexGrow;
        private float mFlexShrink;
        private int mMaxHeight;
        private int mMaxWidth;
        private int mMinHeight;
        private int mMinWidth;
        private int mOrder;
        private boolean mWrapBefore;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.google.android.flexbox.FlexboxLayout$LayoutParams$a */
        public class C26184a implements Parcelable.Creator<LayoutParams> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public LayoutParams createFromParcel(Parcel source) {
                return new LayoutParams(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public LayoutParams[] newArray(int size) {
                return new LayoutParams[size];
            }
        }

        public LayoutParams(Context context, AttributeSet attrs) {
            super(context, attrs);
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMinWidth = -1;
            this.mMinHeight = -1;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C26191R.styleable.FlexboxLayout_Layout);
            this.mOrder = typedArrayObtainStyledAttributes.getInt(C26191R.styleable.FlexboxLayout_Layout_layout_order, 1);
            this.mFlexGrow = typedArrayObtainStyledAttributes.getFloat(C26191R.styleable.FlexboxLayout_Layout_layout_flexGrow, 0.0f);
            this.mFlexShrink = typedArrayObtainStyledAttributes.getFloat(C26191R.styleable.FlexboxLayout_Layout_layout_flexShrink, 1.0f);
            this.mAlignSelf = typedArrayObtainStyledAttributes.getInt(C26191R.styleable.FlexboxLayout_Layout_layout_alignSelf, -1);
            this.mFlexBasisPercent = typedArrayObtainStyledAttributes.getFraction(C26191R.styleable.FlexboxLayout_Layout_layout_flexBasisPercent, 1, 1, -1.0f);
            this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(C26191R.styleable.FlexboxLayout_Layout_layout_minWidth, -1);
            this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(C26191R.styleable.FlexboxLayout_Layout_layout_minHeight, -1);
            this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(C26191R.styleable.FlexboxLayout_Layout_layout_maxWidth, 16777215);
            this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(C26191R.styleable.FlexboxLayout_Layout_layout_maxHeight, 16777215);
            this.mWrapBefore = typedArrayObtainStyledAttributes.getBoolean(C26191R.styleable.FlexboxLayout_Layout_layout_wrapBefore, false);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getAlignSelf() {
            return this.mAlignSelf;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexBasisPercent() {
            return this.mFlexBasisPercent;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexGrow() {
            return this.mFlexGrow;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexShrink() {
            return this.mFlexShrink;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginBottom() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginLeft() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginRight() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginTop() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxHeight() {
            return this.mMaxHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxWidth() {
            return this.mMaxWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinHeight() {
            return this.mMinHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinWidth() {
            return this.mMinWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return this.mOrder;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public boolean isWrapBefore() {
            return this.mWrapBefore;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setAlignSelf(int alignSelf) {
            this.mAlignSelf = alignSelf;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setFlexBasisPercent(float flexBasisPercent) {
            this.mFlexBasisPercent = flexBasisPercent;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setFlexGrow(float flexGrow) {
            this.mFlexGrow = flexGrow;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setFlexShrink(float flexShrink) {
            this.mFlexShrink = flexShrink;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setHeight(int height) {
            ((ViewGroup.MarginLayoutParams) this).height = height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMaxHeight(int maxHeight) {
            this.mMaxHeight = maxHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMaxWidth(int maxWidth) {
            this.mMaxWidth = maxWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMinHeight(int minHeight) {
            this.mMinHeight = minHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMinWidth(int minWidth) {
            this.mMinWidth = minWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setOrder(int order) {
            this.mOrder = order;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setWidth(int width) {
            ((ViewGroup.MarginLayoutParams) this).width = width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setWrapBefore(boolean wrapBefore) {
            this.mWrapBefore = wrapBefore;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(this.mOrder);
            parcel.writeFloat(this.mFlexGrow);
            parcel.writeFloat(this.mFlexShrink);
            parcel.writeInt(this.mAlignSelf);
            parcel.writeFloat(this.mFlexBasisPercent);
            parcel.writeInt(this.mMinWidth);
            parcel.writeInt(this.mMinHeight);
            parcel.writeInt(this.mMaxWidth);
            parcel.writeInt(this.mMaxHeight);
            parcel.writeByte(this.mWrapBefore ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public LayoutParams(LayoutParams source) {
            super((ViewGroup.MarginLayoutParams) source);
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMinWidth = -1;
            this.mMinHeight = -1;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
            this.mOrder = source.mOrder;
            this.mFlexGrow = source.mFlexGrow;
            this.mFlexShrink = source.mFlexShrink;
            this.mAlignSelf = source.mAlignSelf;
            this.mFlexBasisPercent = source.mFlexBasisPercent;
            this.mMinWidth = source.mMinWidth;
            this.mMinHeight = source.mMinHeight;
            this.mMaxWidth = source.mMaxWidth;
            this.mMaxHeight = source.mMaxHeight;
            this.mWrapBefore = source.mWrapBefore;
        }

        public LayoutParams(ViewGroup.LayoutParams source) {
            super(source);
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMinWidth = -1;
            this.mMinHeight = -1;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(int width, int height) {
            super(new ViewGroup.LayoutParams(width, height));
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMinWidth = -1;
            this.mMinHeight = -1;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams source) {
            super(source);
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMinWidth = -1;
            this.mMinHeight = -1;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(Parcel in2) {
            super(0, 0);
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMinWidth = -1;
            this.mMinHeight = -1;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
            this.mOrder = in2.readInt();
            this.mFlexGrow = in2.readFloat();
            this.mFlexShrink = in2.readFloat();
            this.mAlignSelf = in2.readInt();
            this.mFlexBasisPercent = in2.readFloat();
            this.mMinWidth = in2.readInt();
            this.mMinHeight = in2.readInt();
            this.mMaxWidth = in2.readInt();
            this.mMaxHeight = in2.readInt();
            this.mWrapBefore = in2.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = in2.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = in2.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = in2.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = in2.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = in2.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = in2.readInt();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.flexbox.FlexboxLayout$a */
    public @interface InterfaceC26185a {
    }

    public FlexboxLayout(Context context) {
        this(context, null);
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: d */
    public int mo107408d(View view) {
        return 0;
    }

    /* renamed from: e */
    public final boolean m107409e(int flexLineIndex) {
        for (int i11 = 0; i11 < flexLineIndex; i11++) {
            if (this.f100848p.get(i11).m107532d() > 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: i */
    public final boolean m107413i(int index, int indexInFlexLine) {
        for (int i11 = 1; i11 <= indexInFlexLine; i11++) {
            View viewM107422r = m107422r(index - i11);
            if (viewM107422r != null && viewM107422r.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: t */
    public final boolean m107424t(int flexLineIndex) {
        if (flexLineIndex >= 0 && flexLineIndex < this.f100848p.size()) {
            if (m107409e(flexLineIndex)) {
                return mo107417m() ? (this.f100841i & 1) != 0 : (this.f100842j & 1) != 0;
            }
            if (mo107417m()) {
                return (this.f100841i & 2) != 0;
            }
            if ((this.f100842j & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: u */
    public final boolean m107425u(int flexLineIndex) {
        if (flexLineIndex >= 0 && flexLineIndex < this.f100848p.size()) {
            for (int i11 = flexLineIndex + 1; i11 < this.f100848p.size(); i11++) {
                if (this.f100848p.get(i11).m107532d() > 0) {
                    return false;
                }
            }
            if (mo107417m()) {
                return (this.f100841i & 4) != 0;
            }
            if ((this.f100842j & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    public FlexboxLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: A */
    public final void m107404A() {
        if (this.f100839g == null && this.f100840h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        if (this.f100846n == null) {
            this.f100846n = new SparseIntArray(getChildCount());
        }
        this.f100845m = this.f100847o.m107576n(child, index, params, this.f100846n);
        super.addView(child, index, params);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams p11) {
        return p11 instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams lp2) {
        return lp2 instanceof LayoutParams ? new LayoutParams((LayoutParams) lp2) : lp2 instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) lp2) : new LayoutParams(lp2);
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public int getAlignContent() {
        return this.f100837e;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public int getAlignItems() {
        return this.f100836d;
    }

    @Nullable
    public Drawable getDividerDrawableHorizontal() {
        return this.f100839g;
    }

    @Nullable
    public Drawable getDividerDrawableVertical() {
        return this.f100840h;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public int getFlexDirection() {
        return this.f100833a;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public List<C26197f> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f100848p.size());
        for (C26197f c26197f : this.f100848p) {
            if (c26197f.m107532d() != 0) {
                arrayList.add(c26197f);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public List<C26197f> getFlexLinesInternal() {
        return this.f100848p;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public int getFlexWrap() {
        return this.f100834b;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public int getJustifyContent() {
        return this.f100835c;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public int getLargestMainSize() {
        Iterator<C26197f> it = this.f100848p.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().f100929e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public int getMaxLine() {
        return this.f100838f;
    }

    public int getShowDividerHorizontal() {
        return this.f100841i;
    }

    public int getShowDividerVertical() {
        return this.f100842j;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public int getSumOfCrossSize() {
        int size = this.f100848p.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            C26197f c26197f = this.f100848p.get(i12);
            if (m107424t(i12)) {
                i11 += mo107417m() ? this.f100843k : this.f100844l;
            }
            if (m107425u(i12)) {
                i11 += mo107417m() ? this.f100843k : this.f100844l;
            }
            i11 += c26197f.f100931g;
        }
        return i11;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: m */
    public boolean mo107417m() {
        int i11 = this.f100833a;
        return i11 == 0 || i11 == 1;
    }

    /* renamed from: o */
    public final void m107419o(Canvas canvas, int left, int top2, int length) {
        Drawable drawable = this.f100839g;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(left, top2, length + left, this.f100843k + top2);
        this.f100839g.draw(canvas);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f100840h == null && this.f100839g == null) {
            return;
        }
        if (this.f100841i == 0 && this.f100842j == 0) {
            return;
        }
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i11 = this.f100833a;
        if (i11 == 0) {
            m107416l(canvas, layoutDirection == 1, this.f100834b == 2);
            return;
        }
        if (i11 == 1) {
            m107416l(canvas, layoutDirection != 1, this.f100834b == 2);
            return;
        }
        if (i11 == 2) {
            boolean z11 = layoutDirection == 1;
            if (this.f100834b == 2) {
                z11 = !z11;
            }
            m107418n(canvas, z11, false);
            return;
        }
        if (i11 != 3) {
            return;
        }
        boolean z12 = layoutDirection == 1;
        if (this.f100834b == 2) {
            z12 = !z12;
        }
        m107418n(canvas, z12, true);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) throws NoSuchFieldException, SecurityException {
        if (this.f100846n == null) {
            this.f100846n = new SparseIntArray(getChildCount());
        }
        if (this.f100847o.m107551O(this.f100846n)) {
            this.f100845m = this.f100847o.m107575m(this.f100846n);
        }
        int i11 = this.f100833a;
        if (i11 == 0 || i11 == 1) {
            m107428x(widthMeasureSpec, heightMeasureSpec);
            return;
        }
        if (i11 == 2 || i11 == 3) {
            m107429y(widthMeasureSpec, heightMeasureSpec);
            return;
        }
        throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f100833a);
    }

    /* renamed from: p */
    public final void m107420p(Canvas canvas, int left, int top2, int length) {
        Drawable drawable = this.f100840h;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(left, top2, this.f100844l + left, length + top2);
        this.f100840h.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attrs) {
        return new LayoutParams(getContext(), attrs);
    }

    /* renamed from: r */
    public View m107422r(int index) {
        if (index < 0) {
            return null;
        }
        int[] iArr = this.f100845m;
        if (index >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[index]);
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public void setAlignContent(int alignContent) {
        if (this.f100837e != alignContent) {
            this.f100837e = alignContent;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public void setAlignItems(int alignItems) {
        if (this.f100836d != alignItems) {
            this.f100836d = alignItems;
            requestLayout();
        }
    }

    public void setDividerDrawableHorizontal(@Nullable Drawable divider) {
        if (divider == this.f100839g) {
            return;
        }
        this.f100839g = divider;
        if (divider != null) {
            this.f100843k = divider.getIntrinsicHeight();
        } else {
            this.f100843k = 0;
        }
        m107404A();
        requestLayout();
    }

    public void setDividerDrawableVertical(@Nullable Drawable divider) {
        if (divider == this.f100840h) {
            return;
        }
        this.f100840h = divider;
        if (divider != null) {
            this.f100844l = divider.getIntrinsicWidth();
        } else {
            this.f100844l = 0;
        }
        m107404A();
        requestLayout();
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public void setFlexDirection(int flexDirection) {
        if (this.f100833a != flexDirection) {
            this.f100833a = flexDirection;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public void setFlexLines(List<C26197f> flexLines) {
        this.f100848p = flexLines;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public void setFlexWrap(int flexWrap) {
        if (this.f100834b != flexWrap) {
            this.f100834b = flexWrap;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public void setJustifyContent(int justifyContent) {
        if (this.f100835c != justifyContent) {
            this.f100835c = justifyContent;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public void setMaxLine(int maxLine) {
        if (this.f100838f != maxLine) {
            this.f100838f = maxLine;
            requestLayout();
        }
    }

    public void setShowDividerHorizontal(int dividerMode) {
        if (dividerMode != this.f100841i) {
            this.f100841i = dividerMode;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int dividerMode) {
        if (dividerMode != this.f100842j) {
            this.f100842j = dividerMode;
            requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m107426v(boolean isRtl, int left, int top2, int right, int bottom) {
        float measuredWidth;
        float f11;
        float f12;
        int i11;
        int i12;
        int i13;
        int i14;
        View view;
        C26197f c26197f;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i15 = right - left;
        int paddingBottom = (bottom - top2) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.f100848p.size();
        for (int i16 = 0; i16 < size; i16++) {
            C26197f c26197f2 = this.f100848p.get(i16);
            if (m107424t(i16)) {
                int i17 = this.f100843k;
                paddingBottom -= i17;
                paddingTop += i17;
            }
            int i18 = paddingBottom;
            int i19 = this.f100835c;
            int i21 = 2;
            if (i19 == 0) {
                measuredWidth = paddingLeft;
                f11 = i15 - paddingRight;
            } else if (i19 == 1) {
                int i22 = c26197f2.f100929e;
                f11 = i22 - paddingLeft;
                measuredWidth = (i15 - i22) + paddingRight;
            } else if (i19 != 2) {
                if (i19 == 3) {
                    measuredWidth = paddingLeft;
                    f12 = (i15 - c26197f2.f100929e) / (c26197f2.m107532d() != 1 ? r7 - 1 : 1.0f);
                    f11 = i15 - paddingRight;
                } else if (i19 == 4) {
                    int iM107532d = c26197f2.m107532d();
                    float f13 = iM107532d != 0 ? (i15 - c26197f2.f100929e) / iM107532d : 0.0f;
                    float f14 = f13 / 2.0f;
                    measuredWidth = paddingLeft + f14;
                    float f15 = (i15 - paddingRight) - f14;
                    f12 = f13;
                    f11 = f15;
                } else {
                    if (i19 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f100835c);
                    }
                    f12 = c26197f2.m107532d() != 0 ? (i15 - c26197f2.f100929e) / (r3 + 1) : 0.0f;
                    measuredWidth = paddingLeft + f12;
                    f11 = (i15 - paddingRight) - f12;
                }
                float fMax = Math.max(f12, 0.0f);
                i11 = 0;
                while (i11 < c26197f2.f100932h) {
                    int i23 = c26197f2.f100939o + i11;
                    View viewM107422r = m107422r(i23);
                    if (viewM107422r == null || viewM107422r.getVisibility() == 8) {
                        i12 = i11;
                        i13 = i18;
                    } else {
                        LayoutParams layoutParams = (LayoutParams) viewM107422r.getLayoutParams();
                        float f16 = measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                        float f17 = f11 - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                        if (m107423s(i23, i11)) {
                            int i24 = this.f100844l;
                            float f18 = i24;
                            f16 += f18;
                            f17 -= f18;
                            i14 = i24;
                        } else {
                            i14 = 0;
                        }
                        float f19 = f17;
                        int i25 = (i11 != c26197f2.f100932h + (-1) || (this.f100842j & 4) <= 0) ? 0 : this.f100844l;
                        if (this.f100834b == i21) {
                            if (isRtl) {
                                i12 = i11;
                                view = viewM107422r;
                                this.f100847o.m107553Q(view, c26197f2, Math.round(f19) - viewM107422r.getMeasuredWidth(), i18 - viewM107422r.getMeasuredHeight(), Math.round(f19), i18);
                            } else {
                                i12 = i11;
                                view = viewM107422r;
                                this.f100847o.m107553Q(view, c26197f2, Math.round(f16), i18 - view.getMeasuredHeight(), Math.round(f16) + view.getMeasuredWidth(), i18);
                            }
                            i13 = i18;
                        } else {
                            i12 = i11;
                            view = viewM107422r;
                            i13 = i18;
                            if (isRtl) {
                                this.f100847o.m107553Q(view, c26197f2, Math.round(f19) - view.getMeasuredWidth(), paddingTop, Math.round(f19), paddingTop + view.getMeasuredHeight());
                            } else {
                                int i26 = paddingTop;
                                this.f100847o.m107553Q(view, c26197f2, Math.round(f16), i26, view.getMeasuredWidth() + Math.round(f16), i26 + view.getMeasuredHeight());
                                paddingTop = i26;
                            }
                        }
                        measuredWidth = f16 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                        float measuredWidth2 = f19 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
                        if (isRtl) {
                            c26197f = c26197f2;
                            c26197f.m107536h(view, i25, 0, i14, 0);
                        } else {
                            c26197f = c26197f2;
                            c26197f.m107536h(view, i14, 0, i25, 0);
                        }
                        c26197f2 = c26197f;
                        f11 = measuredWidth2;
                    }
                    i11 = i12 + 1;
                    i18 = i13;
                    i21 = 2;
                }
                int i27 = c26197f2.f100931g;
                paddingTop += i27;
                paddingBottom = i18 - i27;
            } else {
                int i28 = c26197f2.f100929e;
                measuredWidth = paddingLeft + ((i15 - i28) / 2.0f);
                f11 = (i15 - paddingRight) - ((i15 - i28) / 2.0f);
            }
            f12 = 0.0f;
            float fMax2 = Math.max(f12, 0.0f);
            i11 = 0;
            while (i11 < c26197f2.f100932h) {
            }
            int i272 = c26197f2.f100931g;
            paddingTop += i272;
            paddingBottom = i18 - i272;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00da  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m107427w(boolean isRtl, boolean fromBottomToTop, int left, int top2, int right, int bottom) {
        float measuredHeight;
        float f11;
        float f12;
        int i11;
        int i12;
        int i13;
        int i14;
        C26197f c26197f;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i15 = bottom - top2;
        int i16 = (right - left) - paddingRight;
        int size = this.f100848p.size();
        for (int i17 = 0; i17 < size; i17++) {
            C26197f c26197f2 = this.f100848p.get(i17);
            if (m107424t(i17)) {
                int i18 = this.f100844l;
                paddingLeft += i18;
                i16 -= i18;
            }
            int i19 = i16;
            int i21 = this.f100835c;
            if (i21 == 0) {
                measuredHeight = paddingTop;
                f11 = i15 - paddingBottom;
            } else if (i21 == 1) {
                int i22 = c26197f2.f100929e;
                f11 = i22 - paddingTop;
                measuredHeight = (i15 - i22) + paddingBottom;
            } else if (i21 != 2) {
                if (i21 == 3) {
                    measuredHeight = paddingTop;
                    f12 = (i15 - c26197f2.f100929e) / (c26197f2.m107532d() != 1 ? r13 - 1 : 1.0f);
                    f11 = i15 - paddingBottom;
                } else if (i21 == 4) {
                    int iM107532d = c26197f2.m107532d();
                    f12 = iM107532d != 0 ? (i15 - c26197f2.f100929e) / iM107532d : 0.0f;
                    float f13 = f12 / 2.0f;
                    measuredHeight = paddingTop + f13;
                    f11 = (i15 - paddingBottom) - f13;
                } else {
                    if (i21 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f100835c);
                    }
                    f12 = c26197f2.m107532d() != 0 ? (i15 - c26197f2.f100929e) / (r5 + 1) : 0.0f;
                    measuredHeight = paddingTop + f12;
                    f11 = (i15 - paddingBottom) - f12;
                }
                float fMax = Math.max(f12, 0.0f);
                i11 = 0;
                while (i11 < c26197f2.f100932h) {
                    int i23 = c26197f2.f100939o + i11;
                    View viewM107422r = m107422r(i23);
                    if (viewM107422r == null || viewM107422r.getVisibility() == 8) {
                        i13 = i11;
                        i12 = i19;
                    } else {
                        LayoutParams layoutParams = (LayoutParams) viewM107422r.getLayoutParams();
                        float f14 = measuredHeight + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        float f15 = f11 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        if (m107423s(i23, i11)) {
                            i14 = this.f100843k;
                            float f16 = i14;
                            f14 += f16;
                            f15 -= f16;
                        } else {
                            i14 = 0;
                        }
                        float f17 = f15;
                        int i24 = (i11 != c26197f2.f100932h - 1 || (this.f100841i & 4) <= 0) ? 0 : this.f100843k;
                        if (isRtl) {
                            if (fromBottomToTop) {
                                i13 = i11;
                                this.f100847o.m107554R(viewM107422r, c26197f2, true, i19 - viewM107422r.getMeasuredWidth(), Math.round(f17) - viewM107422r.getMeasuredHeight(), i19, Math.round(f17));
                            } else {
                                i13 = i11;
                                this.f100847o.m107554R(viewM107422r, c26197f2, true, i19 - viewM107422r.getMeasuredWidth(), Math.round(f14), i19, Math.round(f14) + viewM107422r.getMeasuredHeight());
                            }
                            i12 = i19;
                        } else {
                            i13 = i11;
                            i12 = i19;
                            if (fromBottomToTop) {
                                this.f100847o.m107554R(viewM107422r, c26197f2, false, paddingLeft, Math.round(f17) - viewM107422r.getMeasuredHeight(), paddingLeft + viewM107422r.getMeasuredWidth(), Math.round(f17));
                            } else {
                                int i25 = paddingLeft;
                                this.f100847o.m107554R(viewM107422r, c26197f2, false, i25, Math.round(f14), i25 + viewM107422r.getMeasuredWidth(), Math.round(f14) + viewM107422r.getMeasuredHeight());
                                paddingLeft = i25;
                            }
                        }
                        measuredHeight = f14 + viewM107422r.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        float measuredHeight2 = f17 - ((viewM107422r.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin);
                        if (fromBottomToTop) {
                            c26197f = c26197f2;
                            c26197f.m107536h(viewM107422r, 0, i24, 0, i14);
                        } else {
                            c26197f = c26197f2;
                            c26197f.m107536h(viewM107422r, 0, i14, 0, i24);
                        }
                        c26197f2 = c26197f;
                        f11 = measuredHeight2;
                    }
                    i11 = i13 + 1;
                    i19 = i12;
                }
                int i26 = c26197f2.f100931g;
                paddingLeft += i26;
                i16 = i19 - i26;
            } else {
                int i27 = c26197f2.f100929e;
                measuredHeight = paddingTop + ((i15 - i27) / 2.0f);
                f11 = (i15 - paddingBottom) - ((i15 - i27) / 2.0f);
            }
            f12 = 0.0f;
            float fMax2 = Math.max(f12, 0.0f);
            i11 = 0;
            while (i11 < c26197f2.f100932h) {
            }
            int i262 = c26197f2.f100931g;
            paddingLeft += i262;
            i16 = i19 - i262;
        }
    }

    /* renamed from: x */
    public final void m107428x(int widthMeasureSpec, int heightMeasureSpec) throws NoSuchFieldException, SecurityException {
        this.f100848p.clear();
        this.f100849q.m107589a();
        this.f100847o.m107565c(this.f100849q, widthMeasureSpec, heightMeasureSpec);
        this.f100848p = this.f100849q.f100954a;
        this.f100847o.m107578p(widthMeasureSpec, heightMeasureSpec);
        if (this.f100836d == 3) {
            for (C26197f c26197f : this.f100848p) {
                int iMax = Integer.MIN_VALUE;
                for (int i11 = 0; i11 < c26197f.f100932h; i11++) {
                    View viewM107422r = m107422r(c26197f.f100939o + i11);
                    if (viewM107422r != null && viewM107422r.getVisibility() != 8) {
                        LayoutParams layoutParams = (LayoutParams) viewM107422r.getLayoutParams();
                        iMax = this.f100834b != 2 ? Math.max(iMax, viewM107422r.getMeasuredHeight() + Math.max(c26197f.f100936l - viewM107422r.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) : Math.max(iMax, viewM107422r.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + Math.max((c26197f.f100936l - viewM107422r.getMeasuredHeight()) + viewM107422r.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
                    }
                }
                c26197f.f100931g = iMax;
            }
        }
        this.f100847o.m107577o(widthMeasureSpec, heightMeasureSpec, getPaddingTop() + getPaddingBottom());
        this.f100847o.m107560X();
        m107430z(this.f100833a, widthMeasureSpec, heightMeasureSpec, this.f100849q.f100955b);
    }

    /* renamed from: y */
    public final void m107429y(int widthMeasureSpec, int heightMeasureSpec) throws NoSuchFieldException, SecurityException {
        this.f100848p.clear();
        this.f100849q.m107589a();
        this.f100847o.m107568f(this.f100849q, widthMeasureSpec, heightMeasureSpec);
        this.f100848p = this.f100849q.f100954a;
        this.f100847o.m107578p(widthMeasureSpec, heightMeasureSpec);
        this.f100847o.m107577o(widthMeasureSpec, heightMeasureSpec, getPaddingLeft() + getPaddingRight());
        this.f100847o.m107560X();
        m107430z(this.f100833a, widthMeasureSpec, heightMeasureSpec, this.f100849q.f100955b);
    }

    public FlexboxLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f100838f = -1;
        this.f100847o = new C26199h(this);
        this.f100848p = new ArrayList();
        this.f100849q = new C26199h.b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C26191R.styleable.FlexboxLayout, defStyleAttr, 0);
        this.f100833a = typedArrayObtainStyledAttributes.getInt(C26191R.styleable.FlexboxLayout_flexDirection, 0);
        this.f100834b = typedArrayObtainStyledAttributes.getInt(C26191R.styleable.FlexboxLayout_flexWrap, 0);
        this.f100835c = typedArrayObtainStyledAttributes.getInt(C26191R.styleable.FlexboxLayout_justifyContent, 0);
        this.f100836d = typedArrayObtainStyledAttributes.getInt(C26191R.styleable.FlexboxLayout_alignItems, 0);
        this.f100837e = typedArrayObtainStyledAttributes.getInt(C26191R.styleable.FlexboxLayout_alignContent, 0);
        this.f100838f = typedArrayObtainStyledAttributes.getInt(C26191R.styleable.FlexboxLayout_maxLine, -1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C26191R.styleable.FlexboxLayout_dividerDrawable);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(C26191R.styleable.FlexboxLayout_dividerDrawableHorizontal);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(C26191R.styleable.FlexboxLayout_dividerDrawableVertical);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i11 = typedArrayObtainStyledAttributes.getInt(C26191R.styleable.FlexboxLayout_showDivider, 0);
        if (i11 != 0) {
            this.f100842j = i11;
            this.f100841i = i11;
        }
        int i12 = typedArrayObtainStyledAttributes.getInt(C26191R.styleable.FlexboxLayout_showDividerVertical, 0);
        if (i12 != 0) {
            this.f100842j = i12;
        }
        int i13 = typedArrayObtainStyledAttributes.getInt(C26191R.styleable.FlexboxLayout_showDividerHorizontal, 0);
        if (i13 != 0) {
            this.f100841i = i13;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: a */
    public void mo107405a(View view, int index, int indexInFlexLine, C26197f flexLine) {
        if (m107423s(index, indexInFlexLine)) {
            if (mo107417m()) {
                int i11 = flexLine.f100929e;
                int i12 = this.f100844l;
                flexLine.f100929e = i11 + i12;
                flexLine.f100930f += i12;
                return;
            }
            int i13 = flexLine.f100929e;
            int i14 = this.f100843k;
            flexLine.f100929e = i13 + i14;
            flexLine.f100930f += i14;
        }
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: b */
    public View mo107406b(int index) {
        return getChildAt(index);
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: c */
    public int mo107407c(int heightSpec, int padding, int childDimension) {
        return ViewGroup.getChildMeasureSpec(heightSpec, padding, childDimension);
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: f */
    public View mo107410f(int index) {
        return m107422r(index);
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: g */
    public int mo107411g(View view, int index, int indexInFlexLine) {
        int i11;
        int i12 = 0;
        if (mo107417m()) {
            if (m107423s(index, indexInFlexLine)) {
                i12 = this.f100844l;
            }
            if ((this.f100842j & 4) > 0) {
                i11 = this.f100844l;
            } else {
                return i12;
            }
        } else {
            if (m107423s(index, indexInFlexLine)) {
                i12 = this.f100843k;
            }
            if ((this.f100841i & 4) > 0) {
                i11 = this.f100843k;
            } else {
                return i12;
            }
        }
        return i12 + i11;
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    public int getFlexItemCount() {
        return getChildCount();
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: h */
    public int mo107412h(int widthSpec, int padding, int childDimension) {
        return ViewGroup.getChildMeasureSpec(widthSpec, padding, childDimension);
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: j */
    public void mo107414j(C26197f flexLine) {
        if (mo107417m()) {
            if ((this.f100842j & 4) > 0) {
                int i11 = flexLine.f100929e;
                int i12 = this.f100844l;
                flexLine.f100929e = i11 + i12;
                flexLine.f100930f += i12;
                return;
            }
            return;
        }
        if ((this.f100841i & 4) > 0) {
            int i13 = flexLine.f100929e;
            int i14 = this.f100843k;
            flexLine.f100929e = i13 + i14;
            flexLine.f100930f += i14;
        }
    }

    /* renamed from: l */
    public final void m107416l(Canvas canvas, boolean isRtl, boolean fromBottomToTop) {
        int i11;
        int i12;
        int right;
        int left;
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f100848p.size();
        for (int i13 = 0; i13 < size; i13++) {
            C26197f c26197f = this.f100848p.get(i13);
            for (int i14 = 0; i14 < c26197f.f100932h; i14++) {
                int i15 = c26197f.f100939o + i14;
                View viewM107422r = m107422r(i15);
                if (viewM107422r != null && viewM107422r.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewM107422r.getLayoutParams();
                    if (m107423s(i15, i14)) {
                        if (isRtl) {
                            left = viewM107422r.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                        } else {
                            left = (viewM107422r.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f100844l;
                        }
                        m107420p(canvas, left, c26197f.f100926b, c26197f.f100931g);
                    }
                    if (i14 == c26197f.f100932h - 1 && (this.f100842j & 4) > 0) {
                        if (isRtl) {
                            right = (viewM107422r.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f100844l;
                        } else {
                            right = viewM107422r.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                        }
                        m107420p(canvas, right, c26197f.f100926b, c26197f.f100931g);
                    }
                }
            }
            if (m107424t(i13)) {
                if (fromBottomToTop) {
                    i12 = c26197f.f100928d;
                } else {
                    i12 = c26197f.f100926b - this.f100843k;
                }
                m107419o(canvas, paddingLeft, i12, iMax);
            }
            if (m107425u(i13) && (this.f100841i & 4) > 0) {
                if (fromBottomToTop) {
                    i11 = c26197f.f100926b - this.f100843k;
                } else {
                    i11 = c26197f.f100928d;
                }
                m107419o(canvas, paddingLeft, i11, iMax);
            }
        }
    }

    /* renamed from: n */
    public final void m107418n(Canvas canvas, boolean isRtl, boolean fromBottomToTop) {
        int i11;
        int i12;
        int bottom;
        int top2;
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f100848p.size();
        for (int i13 = 0; i13 < size; i13++) {
            C26197f c26197f = this.f100848p.get(i13);
            for (int i14 = 0; i14 < c26197f.f100932h; i14++) {
                int i15 = c26197f.f100939o + i14;
                View viewM107422r = m107422r(i15);
                if (viewM107422r != null && viewM107422r.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewM107422r.getLayoutParams();
                    if (m107423s(i15, i14)) {
                        if (fromBottomToTop) {
                            top2 = viewM107422r.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        } else {
                            top2 = (viewM107422r.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f100843k;
                        }
                        m107419o(canvas, c26197f.f100925a, top2, c26197f.f100931g);
                    }
                    if (i14 == c26197f.f100932h - 1 && (this.f100841i & 4) > 0) {
                        if (fromBottomToTop) {
                            bottom = (viewM107422r.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f100843k;
                        } else {
                            bottom = viewM107422r.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        }
                        m107419o(canvas, c26197f.f100925a, bottom, c26197f.f100931g);
                    }
                }
            }
            if (m107424t(i13)) {
                if (isRtl) {
                    i12 = c26197f.f100927c;
                } else {
                    i12 = c26197f.f100925a - this.f100844l;
                }
                m107420p(canvas, i12, paddingTop, iMax);
            }
            if (m107425u(i13) && (this.f100842j & 4) > 0) {
                if (isRtl) {
                    i11 = c26197f.f100925a - this.f100844l;
                } else {
                    i11 = c26197f.f100927c;
                }
                m107420p(canvas, i11, paddingTop, iMax);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        boolean z11;
        boolean z12;
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i11 = this.f100833a;
        boolean z13 = false;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 == 3) {
                        if (layoutDirection == 1) {
                            z13 = true;
                        }
                        if (this.f100834b == 2) {
                            z13 = !z13;
                        }
                        m107427w(z13, true, left, top2, right, bottom);
                        return;
                    }
                    throw new IllegalStateException("Invalid flex direction is set: " + this.f100833a);
                }
                if (layoutDirection == 1) {
                    z13 = true;
                }
                if (this.f100834b == 2) {
                    z13 = !z13;
                }
                m107427w(z13, false, left, top2, right, bottom);
                return;
            }
            if (layoutDirection != 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            m107426v(z12, left, top2, right, bottom);
            return;
        }
        if (layoutDirection == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        m107426v(z11, left, top2, right, bottom);
    }

    /* renamed from: s */
    public final boolean m107423s(int index, int indexInFlexLine) {
        if (m107413i(index, indexInFlexLine)) {
            if (mo107417m()) {
                if ((this.f100842j & 1) == 0) {
                    return false;
                }
                return true;
            }
            if ((this.f100841i & 1) == 0) {
                return false;
            }
            return true;
        }
        if (mo107417m()) {
            if ((this.f100842j & 2) == 0) {
                return false;
            }
            return true;
        }
        if ((this.f100841i & 2) == 0) {
            return false;
        }
        return true;
    }

    public void setDividerDrawable(Drawable divider) {
        setDividerDrawableHorizontal(divider);
        setDividerDrawableVertical(divider);
    }

    public void setShowDivider(int dividerMode) {
        setShowDividerVertical(dividerMode);
        setShowDividerHorizontal(dividerMode);
    }

    /* renamed from: z */
    public final void m107430z(int flexDirection, int widthMeasureSpec, int heightMeasureSpec, int childState) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (flexDirection != 0 && flexDirection != 1) {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        } else {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        }
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode == 1073741824) {
                    if (size < largestMainSize) {
                        childState = View.combineMeasuredStates(childState, 16777216);
                    }
                    iResolveSizeAndState = View.resolveSizeAndState(size, widthMeasureSpec, childState);
                } else {
                    throw new IllegalStateException("Unknown width mode is set: " + mode);
                }
            } else {
                iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, widthMeasureSpec, childState);
            }
        } else {
            if (size < largestMainSize) {
                childState = View.combineMeasuredStates(childState, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, widthMeasureSpec, childState);
        }
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 != 0) {
                if (mode2 == 1073741824) {
                    if (size2 < sumOfCrossSize) {
                        childState = View.combineMeasuredStates(childState, 256);
                    }
                    iResolveSizeAndState2 = View.resolveSizeAndState(size2, heightMeasureSpec, childState);
                } else {
                    throw new IllegalStateException("Unknown height mode is set: " + mode2);
                }
            } else {
                iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, heightMeasureSpec, childState);
            }
        } else {
            if (size2 < sumOfCrossSize) {
                childState = View.combineMeasuredStates(childState, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, heightMeasureSpec, childState);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // com.google.android.flexbox.InterfaceC26195d
    /* renamed from: k */
    public void mo107415k(int position, View view) {
    }
}
