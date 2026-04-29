package com.chaoxing.aivoiceui.p209ui.chat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aivoiceui.C5947R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiChatItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public final int f18447a;

    /* renamed from: b */
    public final int f18448b;

    public AiChatItemDecoration(Context context, int i11) {
        this.f18447a = context.getResources().getDimensionPixelSize(C5947R.dimen.cxai_chat_margin_top);
        this.f18448b = (int) C5659d.m18810a(context, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if ((view.getTag() instanceof String) && TextUtils.equals((String) view.getTag(), "refresh_header")) {
            rect.top = 0;
        } else {
            rect.top = this.f18447a;
        }
        if (childAdapterPosition == 1) {
            rect.bottom = this.f18448b;
        } else {
            rect.bottom = 0;
        }
    }
}
