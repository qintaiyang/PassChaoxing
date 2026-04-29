package com.chaoxing.aivoiceui.p176ui.chat.panel.question.question;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiGuideQuestionItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public final int f16462a;

    /* renamed from: b */
    public final int f16463b;

    /* renamed from: c */
    public final int f16464c;

    /* renamed from: d */
    public final int f16465d;

    public AiGuideQuestionItemDecoration(int i9, int i10, int i11, int i12) {
        this.f16462a = i9;
        this.f16463b = i10;
        this.f16464c = i11;
        this.f16465d = i12;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        int itemCount;
        boolean z9;
        int i9;
        if (recyclerView.getLayoutManager() instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            if (recyclerView.getAdapter() != null) {
                itemCount = recyclerView.getAdapter().getItemCount();
            } else {
                itemCount = 0;
            }
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int spanIndex = gridLayoutManager.getSpanSizeLookup().getSpanIndex(childAdapterPosition, 2);
            if (childAdapterPosition != itemCount - 1 && (childAdapterPosition != itemCount - 2 || spanIndex != 0)) {
                z9 = false;
            } else {
                z9 = true;
            }
            rect.left = 0;
            if (z9) {
                i9 = this.f16465d;
            } else {
                i9 = 0;
            }
            rect.bottom = i9;
            if (spanIndex == 0) {
                rect.right = this.f16463b;
            } else {
                rect.right = 0;
            }
            if (childAdapterPosition != 0 && childAdapterPosition != 1) {
                rect.top = this.f16462a;
            } else {
                rect.top = this.f16464c;
            }
        }
    }
}
