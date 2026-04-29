package com.chaoxing.aivoiceui.p176ui.chat.panel.tool.display;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5133d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AnalysisDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public final int f16513a;

    /* renamed from: b */
    public final int f16514b;

    /* renamed from: c */
    public final int f16515c;

    public AnalysisDecoration(Context context, float f10, float f11) {
        int iM15540a = (int) C5133d.m15540a(context, f10);
        this.f16513a = iM15540a;
        this.f16514b = iM15540a;
        this.f16515c = (int) C5133d.m15540a(context, f11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition == 0) {
            rect.left = this.f16513a;
        }
        if (recyclerView.getAdapter() != null && recyclerView.getAdapter().getItemCount() - 1 == childAdapterPosition) {
            rect.right = this.f16514b;
        } else {
            rect.right = this.f16515c;
        }
    }
}
