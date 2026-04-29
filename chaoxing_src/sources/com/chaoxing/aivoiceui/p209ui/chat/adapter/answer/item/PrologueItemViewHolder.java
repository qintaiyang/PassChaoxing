package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aivoiceui.C5947R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PrologueItemViewHolder extends ItemBaseViewHolder<AiGuideQuestion> {

    /* renamed from: b */
    public final TextView f18043b;

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo21030j(AiGuideQuestion aiGuideQuestion) {
        this.f18043b.setText(aiGuideQuestion.getTitle());
    }

    public PrologueItemViewHolder(@NonNull View view) {
        super(view);
        this.f18043b = (TextView) view.findViewById(C5947R.id.tv_prologue_question);
    }
}
