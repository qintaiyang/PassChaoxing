package com.chaoxing.aivoiceui.p176ui.chat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aivoiceui.C5421R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiChatItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public final int f16720a;

    /* renamed from: b */
    public final int f16721b;

    public AiChatItemDecoration(Context context, int i9) {
        this.f16720a = context.getResources().getDimensionPixelSize(C5421R.dimen.cxai_chat_margin_top);
        this.f16721b = (int) C5133d.m15540a(context, i9);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if ((view.getTag() instanceof String) && TextUtils.equals((String) view.getTag(), "refresh_header")) {
            rect.top = 0;
        } else {
            rect.top = this.f16720a;
        }
        if (childAdapterPosition == 1) {
            rect.bottom = this.f16721b;
        } else {
            rect.bottom = 0;
        }
    }
}
