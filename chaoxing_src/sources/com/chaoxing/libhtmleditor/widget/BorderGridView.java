package com.chaoxing.libhtmleditor.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.GridView;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BorderGridView extends GridView {

    /* renamed from: g */
    public static final int f26288g = 1;

    /* renamed from: h */
    public static final int f26289h = 2;

    /* renamed from: i */
    public static final int f26290i = 4;

    /* renamed from: j */
    public static final int f26291j = 8;

    /* renamed from: a */
    public final Paint f26292a;

    /* renamed from: b */
    public int f26293b;

    /* renamed from: c */
    public int f26294c;

    /* renamed from: d */
    public int f26295d;

    /* renamed from: e */
    public int f26296e;

    /* renamed from: f */
    public int f26297f;

    public BorderGridView(Context context) {
        this(context, null);
    }

    public BorderGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public static boolean m30938a(int i11) {
        return Build.VERSION.SDK_INT >= i11;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int childCount;
        super.dispatchDraw(canvas);
        int numColumns = getNumColumns();
        if (numColumns >= 1 && (childCount = getChildCount()) > 0) {
            int i11 = (childCount - 1) / numColumns;
            View childAt = getChildAt(0);
            int left = childAt.getLeft();
            int top2 = childAt.getTop();
            int i12 = numColumns - 1;
            View childAt2 = getChildAt(i12);
            int width = childAt2 == null ? (childAt.getWidth() * numColumns) + left : childAt2.getRight();
            int bottom = getChildAt(numColumns * i11).getBottom();
            int i13 = this.f26294c;
            this.f26292a.setStrokeWidth(i13);
            this.f26292a.setColor(this.f26296e);
            if ((this.f26293b & 1) == 1) {
                float f11 = (i13 / 2) + left;
                canvas.drawLine(f11, top2, f11, bottom, this.f26292a);
            }
            if ((this.f26293b & 4) == 4) {
                float f12 = width - (i13 / 2);
                canvas.drawLine(f12, top2, f12, bottom, this.f26292a);
            }
            for (int i14 = 0; i14 < i12; i14++) {
                float right = getChildAt(i14).getRight();
                canvas.drawLine(right, top2, right, bottom, this.f26292a);
            }
            int i15 = this.f26295d;
            this.f26292a.setStrokeWidth(i15);
            this.f26292a.setColor(this.f26297f);
            if ((this.f26293b & 2) == 2) {
                float f13 = top2 + (i15 / 2);
                canvas.drawLine(left, f13, width, f13, this.f26292a);
            }
            if ((this.f26293b & 8) == 8) {
                float f14 = bottom - (i15 / 2);
                canvas.drawLine(left, f14, width, f14, this.f26292a);
            }
            for (int i16 = 0; i16 < i11; i16++) {
                float bottom2 = getChildAt(i16 * numColumns).getBottom();
                canvas.drawLine(left, bottom2, width, bottom2, this.f26292a);
            }
        }
    }

    public int getmHorizontalSpacing() {
        return this.f26295d;
    }

    public int getmVerticalSpacing() {
        return this.f26294c;
    }

    public void setBorderFlag(int i11) {
        this.f26293b = i11;
        invalidate();
    }

    public void setHorizontalBorderColor(int i11) {
        this.f26297f = i11;
        invalidate();
    }

    @Override // android.widget.GridView
    public void setHorizontalSpacing(int i11) {
        this.f26295d = i11;
        invalidate();
    }

    public void setVerticalBorderColor(int i11) {
        this.f26296e = i11;
        invalidate();
    }

    @Override // android.widget.GridView
    public void setVerticalSpacing(int i11) {
        this.f26294c = i11;
        invalidate();
    }

    public BorderGridView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Paint paint = new Paint(1);
        this.f26292a = paint;
        super.setVerticalSpacing(0);
        super.setHorizontalSpacing(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C25727R.styleable.BorderGridView);
        this.f26293b = typedArrayObtainStyledAttributes.getInt(C25727R.styleable.BorderGridView_borderFlag, 0);
        this.f26296e = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.BorderGridView_verticalBorderColor, 0);
        this.f26297f = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.BorderGridView_horizontalBorderColor, 0);
        this.f26294c = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.BorderGridView_verticalBorderWidth, 0);
        this.f26295d = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.BorderGridView_horizontalBorderWidth, 0);
        typedArrayObtainStyledAttributes.recycle();
        paint.setStyle(Paint.Style.STROKE);
    }
}
