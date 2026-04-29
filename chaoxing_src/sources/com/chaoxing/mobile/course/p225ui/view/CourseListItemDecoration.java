package com.chaoxing.mobile.course.p225ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseListItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public final Drawable f41025a;

    /* renamed from: b */
    public final Drawable f41026b;

    /* renamed from: c */
    public final boolean m45887c(int itemPosition, RecyclerView parent) {
        return itemPosition == 0;
    }

    public CourseListItemDecoration(Context context) {
        this.f41025a = context.getResources().getDrawable(C8207R.drawable.course_list_divider);
        this.f41026b = context.getResources().getDrawable(C8207R.drawable.course_list_divider2);
    }

    private void drawHorizontal(Canvas c11, RecyclerView parent) {
        int childCount = parent.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = parent.getChildAt(i11);
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
            int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            this.f41025a.setBounds(left, bottom, childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, this.f41025a.getMinimumHeight() + bottom);
            this.f41025a.draw(c11);
        }
    }

    private void drawVertical(Canvas c11, RecyclerView parent) {
        int childCount = parent.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = parent.getChildAt(i11);
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
            int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            this.f41025a.setBounds(right, childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, this.f41025a.getIntrinsicWidth() + right, childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
            this.f41025a.draw(c11);
        }
    }

    /* renamed from: a */
    public final boolean m45885a(int itemPosition, RecyclerView parent) {
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            if ((parent.getAdapter().getItemCount() - itemPosition) - 1 < ((GridLayoutManager) layoutManager).getSpanCount()) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: b */
    public final boolean m45886b(int itemPosition, RecyclerView parent) {
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            if ((itemPosition + 1) % ((GridLayoutManager) layoutManager).getSpanCount() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        super.getItemOffsets(outRect, view, parent, state);
        int intrinsicWidth = this.f41025a.getIntrinsicWidth();
        this.f41025a.getIntrinsicHeight();
        if (m45886b(((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition(), parent)) {
            intrinsicWidth = 0;
        }
        if (m45887c(((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition(), parent)) {
            outRect.set(0, 0, intrinsicWidth, this.f41026b.getIntrinsicHeight());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas c11, RecyclerView parent, RecyclerView.State state) {
        super.onDraw(c11, parent, state);
        drawVertical(c11, parent);
        drawHorizontal(c11, parent);
    }
}
