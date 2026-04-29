package com.fanzhou.p295ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RecycleViewDivider extends RecyclerView.ItemDecoration {

    /* renamed from: e */
    public static final int[] f100103e = {R.attr.listDivider};

    /* renamed from: a */
    public Paint f100104a;

    /* renamed from: b */
    public Drawable f100105b;

    /* renamed from: c */
    public int f100106c;

    /* renamed from: d */
    public int f100107d;

    public RecycleViewDivider(Context context, int orientation) {
        this.f100106c = 1;
        if (orientation != 1 && orientation != 0) {
            throw new IllegalArgumentException("请输入正确的参数");
        }
        this.f100107d = orientation;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f100103e);
        this.f100105b = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void drawHorizontal(Canvas canvas, RecyclerView parent) {
        Canvas canvas2;
        int paddingLeft = parent.getPaddingLeft();
        int measuredWidth = parent.getMeasuredWidth() - parent.getPaddingRight();
        int childCount = parent.getChildCount() - 1;
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = parent.getChildAt(i11);
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin;
            int i12 = this.f100106c + bottom;
            Drawable drawable = this.f100105b;
            if (drawable != null) {
                drawable.setBounds(paddingLeft, bottom, measuredWidth, i12);
                this.f100105b.draw(canvas);
            }
            Paint paint = this.f100104a;
            if (paint != null) {
                canvas2 = canvas;
                canvas2.drawRect(paddingLeft, bottom, measuredWidth, i12, paint);
            } else {
                canvas2 = canvas;
            }
            i11++;
            canvas = canvas2;
        }
    }

    private void drawVertical(Canvas canvas, RecyclerView parent) {
        Canvas canvas2;
        int paddingTop = parent.getPaddingTop();
        int measuredHeight = parent.getMeasuredHeight() - parent.getPaddingBottom();
        int childCount = parent.getChildCount() - 1;
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = parent.getChildAt(i11);
            int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).rightMargin;
            int i12 = this.f100106c + right;
            Drawable drawable = this.f100105b;
            if (drawable != null) {
                drawable.setBounds(right, paddingTop, i12, measuredHeight);
                this.f100105b.draw(canvas);
            }
            Paint paint = this.f100104a;
            if (paint != null) {
                canvas2 = canvas;
                canvas2.drawRect(right, paddingTop, i12, measuredHeight, paint);
            } else {
                canvas2 = canvas;
            }
            i11++;
            canvas = canvas2;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        super.getItemOffsets(outRect, view, parent, state);
        outRect.set(0, 0, 0, this.f100106c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas c11, RecyclerView parent, RecyclerView.State state) {
        super.onDraw(c11, parent, state);
        if (this.f100107d == 1) {
            drawVertical(c11, parent);
        } else {
            drawHorizontal(c11, parent);
        }
    }

    public RecycleViewDivider(Context context, int orientation, int drawableId) {
        this(context, orientation);
        Drawable drawable = ContextCompat.getDrawable(context, drawableId);
        this.f100105b = drawable;
        this.f100106c = drawable.getIntrinsicHeight();
    }

    public RecycleViewDivider(Context context, int orientation, int dividerHeight, Drawable drawable) {
        this(context, orientation);
        this.f100105b = drawable;
        this.f100106c = dividerHeight;
    }

    public RecycleViewDivider(Context context, int orientation, int dividerHeight, int dividerColor) {
        this(context, orientation);
        this.f100106c = dividerHeight;
        Paint paint = new Paint(1);
        this.f100104a = paint;
        paint.setColor(dividerColor);
        this.f100104a.setStyle(Paint.Style.FILL);
    }
}
