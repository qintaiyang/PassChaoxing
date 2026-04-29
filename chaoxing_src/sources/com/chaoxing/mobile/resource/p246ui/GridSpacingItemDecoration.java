package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class GridSpacingItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public int f78682a;

    /* renamed from: b */
    public int f78683b = 0;

    /* renamed from: c */
    public Context f78684c;

    public GridSpacingItemDecoration(Context context, int spanCount) {
        this.f78684c = context;
        this.f78682a = spanCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        this.f78683b = parent.getAdapter().getItemCount();
        if (childAdapterPosition == 0) {
            outRect.left = 0;
            outRect.right = 0;
            outRect.bottom = 0;
            outRect.top = 0;
        } else if (childAdapterPosition % this.f78682a == 0) {
            outRect.left = (int) C6514d.m23592a(this.f78684c, 3.0f);
            outRect.right = (int) C6514d.m23592a(this.f78684c, 12.0f);
            outRect.top = (int) C6514d.m23592a(this.f78684c, 12.0f);
        } else {
            outRect.left = (int) C6514d.m23592a(this.f78684c, 12.0f);
            outRect.right = (int) C6514d.m23592a(this.f78684c, 3.0f);
            outRect.top = (int) C6514d.m23592a(this.f78684c, 12.0f);
        }
        if (childAdapterPosition == this.f78683b - 1) {
            outRect.bottom = (int) C6514d.m23592a(this.f78684c, 12.0f);
        }
    }
}
