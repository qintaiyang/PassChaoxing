package com.chaoxing.aivoiceui.p209ui.chat.panel.question.question;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiGuideQuestionItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public final int f18189a;

    /* renamed from: b */
    public final int f18190b;

    /* renamed from: c */
    public final int f18191c;

    /* renamed from: d */
    public final int f18192d;

    public AiGuideQuestionItemDecoration(int i11, int i12, int i13, int i14) {
        this.f18189a = i11;
        this.f18190b = i12;
        this.f18191c = i13;
        this.f18192d = i14;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        int itemCount;
        boolean z11;
        int i11;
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
                z11 = false;
            } else {
                z11 = true;
            }
            rect.left = 0;
            if (z11) {
                i11 = this.f18192d;
            } else {
                i11 = 0;
            }
            rect.bottom = i11;
            if (spanIndex == 0) {
                rect.right = this.f18190b;
            } else {
                rect.right = 0;
            }
            if (childAdapterPosition != 0 && childAdapterPosition != 1) {
                rect.top = this.f18189a;
            } else {
                rect.top = this.f18191c;
            }
        }
    }
}
