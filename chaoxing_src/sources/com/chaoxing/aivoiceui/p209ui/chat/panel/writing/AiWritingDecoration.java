package com.chaoxing.aivoiceui.p209ui.chat.panel.writing;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5659d;
import com.google.android.flexbox.C26197f;
import com.google.android.flexbox.FlexboxLayoutManager;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiWritingDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public final int f18269a;

    public AiWritingDecoration(Context context) {
        this.f18269a = (int) C5659d.m18810a(context, 8.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        if (recyclerView.getLayoutManager() instanceof FlexboxLayoutManager) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            rect.top = 0;
            int position = flexboxLayoutManager.getPosition(view);
            List<C26197f> flexLinesInternal = flexboxLayoutManager.getFlexLinesInternal();
            if (!flexLinesInternal.isEmpty() && position >= flexLinesInternal.get(0).m107531c()) {
                rect.top = this.f18269a;
            }
        }
    }
}
