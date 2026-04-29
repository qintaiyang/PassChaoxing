package com.chaoxing.mobile.study.home.education;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EducationItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public int f81596a;

    /* renamed from: b */
    public int f81597b;

    /* renamed from: c */
    public int f81598c;

    public EducationItemDecoration(int spanCount, int rowSpacing, int columnSpacing) {
        this.f81596a = spanCount;
        this.f81597b = rowSpacing;
        this.f81598c = columnSpacing;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (parent.getAdapter().getItemViewType(childAdapterPosition) == 0 && (parent.getLayoutManager() instanceof GridLayoutManager)) {
            int spanIndex = ((GridLayoutManager) parent.getLayoutManager()).getSpanSizeLookup().getSpanIndex(childAdapterPosition, this.f81596a);
            if (spanIndex == 0) {
                outRect.left = this.f81598c;
                outRect.right = 0;
            } else if (spanIndex == 1) {
                int i11 = this.f81598c;
                outRect.left = i11;
                outRect.right = i11;
            } else {
                outRect.left = 0;
                outRect.right = this.f81598c;
            }
            outRect.bottom = this.f81597b;
        }
    }
}
