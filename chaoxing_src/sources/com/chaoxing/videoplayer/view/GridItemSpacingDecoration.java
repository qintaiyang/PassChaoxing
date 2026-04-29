package com.chaoxing.videoplayer.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class GridItemSpacingDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public int f95438a;

    /* renamed from: b */
    public int f95439b;

    /* renamed from: c */
    public int f95440c;

    /* renamed from: d */
    public boolean f95441d;

    public GridItemSpacingDecoration(int spanCount, int rowSpacing, int columnSpacing, boolean includeEdge) {
        this.f95438a = spanCount;
        this.f95439b = rowSpacing;
        this.f95440c = columnSpacing;
        this.f95441d = includeEdge;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        int i11 = this.f95438a;
        int i12 = childAdapterPosition % i11;
        if (this.f95441d) {
            int i13 = this.f95439b;
            outRect.left = i13 - ((i12 * i13) / i11);
            outRect.right = ((i12 + 1) * i13) / i11;
            if (childAdapterPosition < i11) {
                outRect.top = this.f95440c;
            }
            outRect.bottom = this.f95440c;
            return;
        }
        int i14 = this.f95439b;
        outRect.left = (i12 * i14) / i11;
        outRect.right = i14 - (((i12 + 1) * i14) / i11);
        if (childAdapterPosition >= i11) {
            outRect.top = this.f95440c;
        }
    }
}
