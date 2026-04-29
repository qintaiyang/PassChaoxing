package com.chaoxing.mobile.player.course;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class GridItemSpacingDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public int f75489a;

    /* renamed from: b */
    public int f75490b;

    /* renamed from: c */
    public int f75491c;

    /* renamed from: d */
    public boolean f75492d;

    public GridItemSpacingDecoration(int spanCount, int rowSpacing, int columnSpacing, boolean includeEdge) {
        this.f75489a = spanCount;
        this.f75490b = rowSpacing;
        this.f75491c = columnSpacing;
        this.f75492d = includeEdge;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        int i11 = this.f75489a;
        int i12 = childAdapterPosition % i11;
        if (this.f75492d) {
            int i13 = this.f75490b;
            outRect.left = i13 - ((i12 * i13) / i11);
            outRect.right = ((i12 + 1) * i13) / i11;
            if (childAdapterPosition < i11) {
                outRect.top = this.f75491c;
            }
            outRect.bottom = this.f75491c;
            return;
        }
        int i14 = this.f75490b;
        outRect.left = (i12 * i14) / i11;
        outRect.right = i14 - (((i12 + 1) * i14) / i11);
        if (childAdapterPosition >= i11) {
            outRect.top = this.f75491c;
        }
    }
}
