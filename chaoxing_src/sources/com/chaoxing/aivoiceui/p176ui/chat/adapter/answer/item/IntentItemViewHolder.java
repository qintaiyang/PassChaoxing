package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicommon.utils.AiImageUrlBuilder;
import com.chaoxing.aicore.data.AiIntentData;
import com.chaoxing.aivoiceui.C5421R;
import p322q5.C6693a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class IntentItemViewHolder extends ItemBaseViewHolder<AiIntentData> {

    /* renamed from: b */
    public final ImageView f16284b;

    /* renamed from: c */
    public final TextView f16285c;

    /* renamed from: d */
    public final TextView f16286d;

    /* renamed from: e */
    public final TextView f16287e;

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo17779j(AiIntentData aiIntentData) {
        this.f16285c.setText(aiIntentData.getTitle());
        this.f16286d.setText(aiIntentData.getSubtitle());
        if (TextUtils.isEmpty(aiIntentData.getSubtitle())) {
            this.f16286d.setVisibility(8);
        } else {
            this.f16286d.setVisibility(0);
        }
        this.f16287e.setText(aiIntentData.getTag());
        if (TextUtils.isEmpty(aiIntentData.getTag())) {
            this.f16287e.setVisibility(8);
        } else {
            this.f16287e.setVisibility(0);
        }
        if (C6693a.f20181a.equals(aiIntentData.getType())) {
            this.f16285c.setMaxLines(1);
        } else {
            this.f16285c.setMaxLines(2);
        }
        String logoUrl = aiIntentData.getLogoUrl();
        int i9 = C5421R.drawable.cxai_ic_resource_default;
        if (TextUtils.isEmpty(logoUrl)) {
            return;
        }
        ComponentCallbacks2C4877c.m14084E(this.itemView.getContext()).load(AiImageUrlBuilder.m15517k(logoUrl).m15527j(120).m15518a()).m15066x0(i9).m14277m1(this.f16284b);
    }

    public IntentItemViewHolder(@NonNull View view) {
        super(view);
        this.f16284b = (ImageView) view.findViewById(C5421R.id.iv_profile);
        this.f16285c = (TextView) view.findViewById(C5421R.id.tv_name);
        this.f16286d = (TextView) view.findViewById(C5421R.id.tv_subtitle);
        this.f16287e = (TextView) view.findViewById(C5421R.id.tv_tag);
    }
}
