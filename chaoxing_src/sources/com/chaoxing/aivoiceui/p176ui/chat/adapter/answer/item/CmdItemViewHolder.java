package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicore.data.AiCmdData;
import com.chaoxing.aicore.data.AiResource;
import com.chaoxing.aivoiceui.C5421R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CmdItemViewHolder extends ItemBaseViewHolder<AiCmdData> {

    /* renamed from: b */
    public final ImageView f16270b;

    /* renamed from: c */
    public final TextView f16271c;

    /* renamed from: d */
    public final TextView f16272d;

    public CmdItemViewHolder(@NonNull View view) {
        super(view);
        this.f16270b = (ImageView) view.findViewById(C5421R.id.iv_logo);
        this.f16271c = (TextView) view.findViewById(C5421R.id.tv_title);
        this.f16272d = (TextView) view.findViewById(C5421R.id.tv_subtitle);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo17779j(AiCmdData aiCmdData) {
        int i9;
        AiResource aiResource = aiCmdData.getAiResource();
        String logo = aiResource.getLogo();
        if (!logo.startsWith("http") && !logo.startsWith("https")) {
            this.f16270b.setImageResource(this.itemView.getContext().getResources().getIdentifier(logo, "drawable", this.itemView.getContext().getPackageName()));
        } else {
            ComponentCallbacks2C4877c.m14084E(this.f16270b.getContext()).load(aiResource.getLogo()).m15066x0(C5421R.drawable.cxai_ic_resource_default).m14277m1(this.f16270b);
        }
        this.f16271c.setText(aiResource.getTitle());
        this.f16272d.setText(aiResource.getSubtitle());
        TextView textView = this.f16272d;
        if (TextUtils.isEmpty(aiResource.getSubtitle())) {
            i9 = 8;
        } else {
            i9 = 0;
        }
        textView.setVisibility(i9);
    }
}
