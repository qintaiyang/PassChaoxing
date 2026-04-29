package com.chaoxing.aivoiceui.p176ui.chat.panel.writing;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5133d;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.flexbox.f;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiWritingDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public final int f16542a;

    public AiWritingDecoration(Context context) {
        this.f16542a = (int) C5133d.m15540a(context, 8.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        if (recyclerView.getLayoutManager() instanceof FlexboxLayoutManager) {
            FlexboxLayoutManager layoutManager = recyclerView.getLayoutManager();
            rect.top = 0;
            int position = layoutManager.getPosition(view);
            List flexLinesInternal = layoutManager.getFlexLinesInternal();
            if (!flexLinesInternal.isEmpty() && position >= ((f) flexLinesInternal.get(0)).c()) {
                rect.top = this.f16542a;
            }
        }
    }
}
