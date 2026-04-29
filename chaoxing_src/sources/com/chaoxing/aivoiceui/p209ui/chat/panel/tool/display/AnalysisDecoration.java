package com.chaoxing.aivoiceui.p209ui.chat.panel.tool.display;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5659d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AnalysisDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public final int f18240a;

    /* renamed from: b */
    public final int f18241b;

    /* renamed from: c */
    public final int f18242c;

    public AnalysisDecoration(Context context, float f11, float f12) {
        int iM18810a = (int) C5659d.m18810a(context, f11);
        this.f18240a = iM18810a;
        this.f18241b = iM18810a;
        this.f18242c = (int) C5659d.m18810a(context, f12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition == 0) {
            rect.left = this.f18240a;
        }
        if (recyclerView.getAdapter() != null && recyclerView.getAdapter().getItemCount() - 1 == childAdapterPosition) {
            rect.right = this.f18241b;
        } else {
            rect.right = this.f18242c;
        }
    }
}
