package com.chaoxing.mobile.study.home.mainpage.view.horizontal;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public int f82332a;

    /* renamed from: b */
    public int f82333b;

    /* renamed from: c */
    public int f82334c;

    public HDecoration(int start, int middle, int end) {
        this.f82332a = start;
        this.f82333b = middle;
        this.f82334c = end;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int viewAdapterPosition = ((RecyclerView.LayoutParams) view.getLayoutParams()).getViewAdapterPosition();
        if (viewAdapterPosition == 0) {
            outRect.set(this.f82332a, 0, this.f82333b, 0);
        } else if (parent.getAdapter() != null && parent.getAdapter().getItemCount() - 1 == viewAdapterPosition) {
            outRect.set(0, 0, this.f82334c, 0);
        } else {
            outRect.set(0, 0, this.f82333b, 0);
        }
    }
}
