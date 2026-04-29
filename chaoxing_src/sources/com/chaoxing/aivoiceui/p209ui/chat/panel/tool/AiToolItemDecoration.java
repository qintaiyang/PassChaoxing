package com.chaoxing.aivoiceui.p209ui.chat.panel.tool;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5659d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiToolItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public final int f18198a;

    /* renamed from: b */
    public final int f18199b;

    public AiToolItemDecoration(Context context, int i11, float f11) {
        this.f18198a = i11;
        this.f18199b = (int) C5659d.m18810a(context, f11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        if (recyclerView.getLayoutManager() instanceof GridLayoutManager) {
            if (((GridLayoutManager) recyclerView.getLayoutManager()).getSpanSizeLookup().getSpanGroupIndex(recyclerView.getChildAdapterPosition(view), this.f18198a) == 0) {
                rect.top = 0;
            } else {
                rect.top = this.f18199b;
            }
        }
    }
}
