package com.chaoxing.core.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CellLayout extends ViewGroup {

    /* renamed from: a */
    public int f21064a;

    /* renamed from: b */
    public int f21065b;

    /* renamed from: c */
    public int f21066c;

    /* renamed from: d */
    public int f21067d;

    /* renamed from: e */
    public boolean f21068e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.CellLayout$a */
    public static class C6788a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f21069a;

        /* renamed from: b */
        public int f21070b;

        /* renamed from: c */
        public int f21071c;

        /* renamed from: d */
        public int f21072d;

        /* renamed from: e */
        public int f21073e;

        /* renamed from: f */
        public int f21074f;

        /* renamed from: g */
        public int f21075g;

        /* renamed from: h */
        public int f21076h;

        /* renamed from: i */
        public int f21077i;

        /* renamed from: j */
        public int f21078j;

        public C6788a(Context c11, AttributeSet attrs) {
            super(c11, attrs);
            TypedArray typedArrayObtainStyledAttributes = c11.obtainStyledAttributes(attrs, C25727R.styleable.CellLayout_Layout);
            int i11 = typedArrayObtainStyledAttributes.getInt(C25727R.styleable.CellLayout_Layout_cellX, -1);
            if (i11 == -1) {
                int i12 = typedArrayObtainStyledAttributes.getInt(C25727R.styleable.CellLayout_Layout_portraitCellX, -1);
                if (i12 == -1) {
                    throw new IllegalArgumentException("Must set \"CellLayout.cellX\" or \"CellLayout.portraitCellX\".");
                }
                m24792a(i12, typedArrayObtainStyledAttributes.getInt(C25727R.styleable.CellLayout_Layout_portraitCellY, 0), typedArrayObtainStyledAttributes.getInt(C25727R.styleable.CellLayout_Layout_portraitCellHSpan, 1), typedArrayObtainStyledAttributes.getInt(C25727R.styleable.CellLayout_Layout_portraitCellVSpan, 1), typedArrayObtainStyledAttributes.getInt(C25727R.styleable.CellLayout_Layout_landscapeCellX, 0), typedArrayObtainStyledAttributes.getInt(C25727R.styleable.CellLayout_Layout_landscapeCellY, 0), typedArrayObtainStyledAttributes.getInt(C25727R.styleable.CellLayout_Layout_landscapeCellHSpan, 1), typedArrayObtainStyledAttributes.getInt(C25727R.styleable.CellLayout_Layout_landscapeCellVSpan, 1));
            } else {
                int i13 = typedArrayObtainStyledAttributes.getInt(C25727R.styleable.CellLayout_Layout_cellY, 0);
                int i14 = typedArrayObtainStyledAttributes.getInt(C25727R.styleable.CellLayout_Layout_cellHSpan, 1);
                int i15 = typedArrayObtainStyledAttributes.getInt(C25727R.styleable.CellLayout_Layout_cellVSpan, 1);
                m24792a(i11, i13, i14, i15, i11, i13, i14, i15);
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* renamed from: a */
        public void m24792a(int portraitCellX, int portraitCellY, int portraitCellHSpan, int portraitCellVSpan, int landscapeCellX, int landscapeCellY, int landscapeCellHSpan, int landscapeCellVSpan) {
            this.f21069a = portraitCellX;
            this.f21070b = portraitCellY;
            this.f21071c = portraitCellHSpan;
            this.f21072d = portraitCellVSpan;
            this.f21073e = landscapeCellX;
            this.f21074f = landscapeCellY;
            this.f21075g = landscapeCellHSpan;
            this.f21076h = landscapeCellVSpan;
        }

        /* renamed from: b */
        public void m24793b(int cellWidth, int cellHeight, boolean portrait) {
            if (portrait) {
                int i11 = this.f21071c * cellWidth;
                int i12 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
                ((ViewGroup.MarginLayoutParams) this).width = (i11 - i12) - ((ViewGroup.MarginLayoutParams) this).rightMargin;
                int i13 = this.f21072d * cellHeight;
                int i14 = ((ViewGroup.MarginLayoutParams) this).topMargin;
                ((ViewGroup.MarginLayoutParams) this).height = (i13 - i14) - ((ViewGroup.MarginLayoutParams) this).bottomMargin;
                this.f21077i = (this.f21069a * cellWidth) + i12;
                this.f21078j = (this.f21070b * cellHeight) + i14;
                return;
            }
            int i15 = this.f21075g * cellWidth;
            int i16 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            ((ViewGroup.MarginLayoutParams) this).width = (i15 - i16) - ((ViewGroup.MarginLayoutParams) this).rightMargin;
            int i17 = this.f21076h * cellHeight;
            int i18 = ((ViewGroup.MarginLayoutParams) this).topMargin;
            ((ViewGroup.MarginLayoutParams) this).height = (i17 - i18) - ((ViewGroup.MarginLayoutParams) this).bottomMargin;
            this.f21077i = (this.f21073e * cellWidth) + i16;
            this.f21078j = (this.f21074f * cellHeight) + i18;
        }

        public C6788a(ViewGroup.MarginLayoutParams source) {
            super(source);
            this.f21072d = 1;
            this.f21071c = 1;
            this.f21076h = 1;
            this.f21075g = 1;
        }

        public C6788a(ViewGroup.LayoutParams source) {
            super(source);
            this.f21072d = 1;
            this.f21071c = 1;
            this.f21076h = 1;
            this.f21075g = 1;
        }

        public C6788a(int cellX, int cellY, int cellHSpan, int cellVSpan) {
            this(cellX, cellY, cellHSpan, cellVSpan, cellX, cellY, cellHSpan, cellVSpan);
        }

        public C6788a(int portraitCellX, int portraitCellY, int portraitCellHSpan, int portraitCellVSpan, int landscapeCellX, int landscapeCellY, int landscapeCellHSpan, int landscapeCellVSpan) {
            super(-1, -1);
            m24792a(portraitCellX, portraitCellY, portraitCellHSpan, portraitCellVSpan, landscapeCellX, landscapeCellY, landscapeCellHSpan, landscapeCellVSpan);
        }
    }

    public CellLayout(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f21064a = 4;
        this.f21065b = 4;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.CellLayout, defStyle, 0);
        this.f21064a = typedArrayObtainStyledAttributes.getInt(C25727R.styleable.CellLayout_shortAxisCells, 4);
        this.f21065b = typedArrayObtainStyledAttributes.getInt(C25727R.styleable.CellLayout_longAxisCells, 4);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C6788a generateDefaultLayoutParams() {
        return new C6788a(0, 0, 1, 1);
    }

    @Override // android.view.ViewGroup
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C6788a generateLayoutParams(AttributeSet attrs) {
        return new C6788a(getContext(), attrs);
    }

    @Override // android.view.ViewGroup
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C6788a generateLayoutParams(ViewGroup.LayoutParams p11) {
        return new C6788a(p11);
    }

    public void setLongAxisCells(int mLongAxisCells) {
        this.f21065b = mLongAxisCells;
    }

    public void setShortAxisCells(int mShortAxisCells) {
        this.f21064a = mShortAxisCells;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C6788a c6788a = (C6788a) childAt.getLayoutParams();
                int i12 = c6788a.f21077i;
                int i13 = c6788a.f21078j;
                childAt.layout(i12, i13, ((ViewGroup.MarginLayoutParams) c6788a).width + i12, ((ViewGroup.MarginLayoutParams) c6788a).height + i13);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        boolean z11;
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (mode != 0 && mode2 != 0) {
            if (size2 > size) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.f21068e = z11;
            int i11 = this.f21064a;
            int i12 = this.f21065b;
            if (z11) {
                this.f21067d = size2 / i12;
                this.f21066c = size / i11;
            } else {
                this.f21067d = size2 / i11;
                this.f21066c = size / i12;
            }
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = getChildAt(i13);
                C6788a c6788a = (C6788a) childAt.getLayoutParams();
                c6788a.m24793b(this.f21066c, this.f21067d, this.f21068e);
                childAt.measure(View.MeasureSpec.makeMeasureSpec(((ViewGroup.MarginLayoutParams) c6788a).width, 1073741824), View.MeasureSpec.makeMeasureSpec(((ViewGroup.MarginLayoutParams) c6788a).height, 1073741824));
            }
            setMeasuredDimension(size, size2);
            return;
        }
        throw new RuntimeException("CellLayout cannot have UNSPECIFIED dimensions");
    }

    public CellLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public CellLayout(Context context) {
        this(context, null);
    }
}
