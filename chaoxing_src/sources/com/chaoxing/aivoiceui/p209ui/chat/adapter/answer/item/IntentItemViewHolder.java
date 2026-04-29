package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicommon.utils.AiImageUrlBuilder;
import com.chaoxing.aicore.data.AiIntentData;
import com.chaoxing.aivoiceui.C5947R;
import p874q5.C39198a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class IntentItemViewHolder extends ItemBaseViewHolder<AiIntentData> {

    /* renamed from: b */
    public final ImageView f18011b;

    /* renamed from: c */
    public final TextView f18012c;

    /* renamed from: d */
    public final TextView f18013d;

    /* renamed from: e */
    public final TextView f18014e;

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo21030j(AiIntentData aiIntentData) {
        this.f18012c.setText(aiIntentData.getTitle());
        this.f18013d.setText(aiIntentData.getSubtitle());
        if (TextUtils.isEmpty(aiIntentData.getSubtitle())) {
            this.f18013d.setVisibility(8);
        } else {
            this.f18013d.setVisibility(0);
        }
        this.f18014e.setText(aiIntentData.getTag());
        if (TextUtils.isEmpty(aiIntentData.getTag())) {
            this.f18014e.setVisibility(8);
        } else {
            this.f18014e.setVisibility(0);
        }
        if (C39198a.f142503a.equals(aiIntentData.getType())) {
            this.f18012c.setMaxLines(1);
        } else {
            this.f18012c.setMaxLines(2);
        }
        String logoUrl = aiIntentData.getLogoUrl();
        int i11 = C5947R.drawable.cxai_ic_resource_default;
        if (TextUtils.isEmpty(logoUrl)) {
            return;
        }
        ComponentCallbacks2C5403c.m17354E(this.itemView.getContext()).load(AiImageUrlBuilder.m18787k(logoUrl).m18797j(120).m18788a()).mo18336x0(i11).m17547m1(this.f18011b);
    }

    public IntentItemViewHolder(@NonNull View view) {
        super(view);
        this.f18011b = (ImageView) view.findViewById(C5947R.id.iv_profile);
        this.f18012c = (TextView) view.findViewById(C5947R.id.tv_name);
        this.f18013d = (TextView) view.findViewById(C5947R.id.tv_subtitle);
        this.f18014e = (TextView) view.findViewById(C5947R.id.tv_tag);
    }
}
