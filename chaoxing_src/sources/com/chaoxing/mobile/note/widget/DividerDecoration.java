package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DividerDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public int f68352a;

    /* renamed from: b */
    public int f68353b;

    /* renamed from: c */
    public Paint f68354c;

    /* renamed from: d */
    public Drawable f68355d;

    /* renamed from: e */
    public int f68356e;

    /* renamed from: f */
    public int f68357f;

    public DividerDecoration(Context context, int orientation, int color, int dividerSize, int marginLeft, int marginRight) {
        if (orientation != 1 && orientation != 0) {
            throw new IllegalArgumentException("Orientation is invalidate");
        }
        if (dividerSize <= 0) {
            throw new IllegalArgumentException("DividerSize must be greated than 0");
        }
        this.f68352a = orientation;
        this.f68353b = dividerSize;
        this.f68356e = marginLeft;
        this.f68357f = marginRight;
        Paint paint = new Paint(1);
        this.f68354c = paint;
        paint.setColor(color);
        this.f68354c.setStyle(Paint.Style.FILL);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        if (this.f68352a == 1) {
            outRect.set(0, 0, 0, this.f68353b);
        } else {
            outRect.set(0, 0, this.f68353b, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas c11, RecyclerView parent, RecyclerView.State state) {
        if (this.f68352a == 1) {
            drawVertical(c11, parent);
        } else {
            drawHorizontal(c11, parent);
        }
    }

    private void drawHorizontal(Canvas canvas, RecyclerView parent) {
        Canvas canvas2;
        int paddingTop = parent.getPaddingTop();
        int measuredHeight = parent.getMeasuredHeight() - parent.getPaddingBottom();
        int childCount = parent.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = parent.getChildAt(i11);
            int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).rightMargin;
            int i12 = this.f68353b + right;
            Drawable drawable = this.f68355d;
            if (drawable != null) {
                drawable.setBounds(right, paddingTop, i12, measuredHeight);
                canvas.drawPaint(this.f68354c);
                this.f68355d.draw(canvas);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawRect(right, paddingTop, i12, measuredHeight, this.f68354c);
            }
            i11++;
            canvas = canvas2;
        }
    }

    private void drawVertical(Canvas canvas, RecyclerView parent) {
        Canvas canvas2;
        int paddingLeft = parent.getPaddingLeft() + this.f68356e;
        int measuredWidth = (parent.getMeasuredWidth() - parent.getPaddingRight()) - this.f68357f;
        int childCount = parent.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = parent.getChildAt(i11);
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin;
            int i12 = this.f68353b + bottom;
            Drawable drawable = this.f68355d;
            if (drawable != null) {
                drawable.setBounds(paddingLeft, bottom, measuredWidth, i12);
                this.f68355d.draw(canvas);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawRect(paddingLeft, bottom, measuredWidth, i12, this.f68354c);
            }
            i11++;
            canvas = canvas2;
        }
    }

    public DividerDecoration(Context context, int orientation, Drawable dividerDrawable, int dividerSize, int marginLeft, int marginRight) {
        if (orientation != 1 && orientation != 0) {
            throw new IllegalArgumentException("Orientation is invalidate");
        }
        this.f68352a = orientation;
        this.f68355d = dividerDrawable;
        this.f68356e = marginLeft;
        this.f68357f = marginRight;
        if (dividerSize > 0) {
            this.f68353b = dividerSize;
        } else if (orientation == 1) {
            this.f68353b = dividerDrawable.getIntrinsicHeight();
        } else {
            this.f68353b = dividerDrawable.getIntrinsicWidth();
        }
        C6335d.m22919d().mo22909i("", "mDividerSize: " + this.f68353b);
    }
}
