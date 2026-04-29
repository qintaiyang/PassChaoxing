package com.chaoxing.reader.pdz.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RvDividerItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public Paint f89465a;

    /* renamed from: b */
    public int f89466b;

    /* renamed from: c */
    public boolean f89467c;

    /* renamed from: d */
    public boolean f89468d;

    public RvDividerItemDecoration(int color, int width) {
        this(color, width, false);
    }

    public RvDividerItemDecoration(int color, int width, boolean isDrawLast) {
        this.f89466b = width;
        this.f89468d = isDrawLast;
        Paint paint = new Paint();
        this.f89465a = paint;
        paint.setColor(color);
        this.f89465a.setAntiAlias(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView parent, RecyclerView.State state) {
        Rect rect = new Rect();
        int childCount = parent.getChildCount();
        if (!this.f89468d) {
            childCount--;
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = parent.getChildAt(i11);
            if (this.f89467c) {
                int right = childAt.getRight();
                rect.left = right;
                rect.right = right + this.f89466b;
                rect.top = parent.getPaddingTop();
                rect.bottom = parent.getHeight() - parent.getBottom();
            } else {
                rect.left = parent.getPaddingLeft();
                rect.right = parent.getWidth() - parent.getPaddingRight();
                int bottom = childAt.getBottom();
                rect.top = bottom;
                rect.bottom = bottom + this.f89466b;
            }
            canvas.drawRect(rect, this.f89465a);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        if (layoutManager != null) {
            boolean zCanScrollHorizontally = layoutManager.canScrollHorizontally();
            this.f89467c = zCanScrollHorizontally;
            if (zCanScrollHorizontally) {
                outRect.right += this.f89466b;
            } else {
                outRect.bottom += this.f89466b;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas c11, RecyclerView parent, RecyclerView.State state) {
        super.onDrawOver(c11, parent, state);
    }
}
