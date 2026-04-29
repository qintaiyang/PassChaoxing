package com.chaoxing.mobile.clouddisk.p219ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GridLayoutItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public Drawable f36114a;

    /* renamed from: b */
    public Context f36115b;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        outRect.bottom = this.f36114a.getIntrinsicHeight();
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition == -1 || childAdapterPosition == 0) {
            return;
        }
        if (parent.getLayoutManager() instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) parent.getLayoutManager();
            int spanCount = gridLayoutManager.getSpanCount();
            gridLayoutManager.getSpanSizeLookup().getSpanSize(childAdapterPosition);
            int spanIndex = gridLayoutManager.getSpanSizeLookup().getSpanIndex(childAdapterPosition, spanCount);
            if (spanIndex == spanCount - 1) {
                outRect.left = this.f36114a.getIntrinsicWidth() / 2;
                outRect.right = (int) (this.f36114a.getIntrinsicWidth() + C6514d.m23592a(this.f36115b, 2.0f));
                return;
            } else if (spanIndex == 0) {
                outRect.left = (int) (this.f36114a.getIntrinsicWidth() + C6514d.m23592a(this.f36115b, 2.0f));
                outRect.right = this.f36114a.getIntrinsicWidth() / 2;
                return;
            } else {
                outRect.left = this.f36114a.getIntrinsicWidth() / 2;
                outRect.right = this.f36114a.getIntrinsicWidth() / 2;
                return;
            }
        }
        if (parent.getLayoutManager() instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) parent.getLayoutManager();
            StaggeredGridLayoutManager.LayoutParams layoutParams = (StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams();
            int spanCount2 = staggeredGridLayoutManager.getSpanCount();
            int spanIndex2 = layoutParams.getSpanIndex();
            if (spanIndex2 == spanCount2 - 1) {
                outRect.left = this.f36114a.getIntrinsicWidth() / 2;
                outRect.right = (int) (this.f36114a.getIntrinsicWidth() + C6514d.m23592a(this.f36115b, 2.0f));
            } else if (spanIndex2 == 0) {
                outRect.left = (int) (this.f36114a.getIntrinsicWidth() + C6514d.m23592a(this.f36115b, 2.0f));
                outRect.right = this.f36114a.getIntrinsicWidth() / 2;
            } else {
                outRect.left = this.f36114a.getIntrinsicWidth() / 2;
                outRect.right = this.f36114a.getIntrinsicWidth() / 2;
            }
        }
    }

    public GridLayoutItemDecoration(Context context, int drawableRescourseId) {
        this.f36115b = context;
        this.f36114a = ContextCompat.getDrawable(context, drawableRescourseId);
    }

    private void drawHorizontal(Canvas c11, RecyclerView parent) {
        int childCount = parent.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = parent.getChildAt(i11);
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
            int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            int right = childAt.getRight() + this.f36114a.getIntrinsicWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            this.f36114a.setBounds(left, bottom, right, this.f36114a.getIntrinsicHeight() + bottom);
            this.f36114a.draw(c11);
        }
    }

    private void drawVertical(Canvas c11, RecyclerView parent) {
        int childCount = parent.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = parent.getChildAt(i11);
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
            int top2 = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            this.f36114a.setBounds(right, top2, this.f36114a.getIntrinsicWidth() + right, bottom);
            this.f36114a.draw(c11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas c11, RecyclerView parent, RecyclerView.State state) {
        drawHorizontal(c11, parent);
        drawVertical(c11, parent);
    }
}
