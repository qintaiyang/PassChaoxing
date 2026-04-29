package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicore.data.AiCmdData;
import com.chaoxing.aicore.data.AiResource;
import com.chaoxing.aivoiceui.C5947R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CmdItemViewHolder extends ItemBaseViewHolder<AiCmdData> {

    /* renamed from: b */
    public final ImageView f17997b;

    /* renamed from: c */
    public final TextView f17998c;

    /* renamed from: d */
    public final TextView f17999d;

    public CmdItemViewHolder(@NonNull View view) {
        super(view);
        this.f17997b = (ImageView) view.findViewById(C5947R.id.iv_logo);
        this.f17998c = (TextView) view.findViewById(C5947R.id.tv_title);
        this.f17999d = (TextView) view.findViewById(C5947R.id.tv_subtitle);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo21030j(AiCmdData aiCmdData) {
        int i11;
        AiResource aiResource = aiCmdData.getAiResource();
        String logo = aiResource.getLogo();
        if (!logo.startsWith("http") && !logo.startsWith("https")) {
            this.f17997b.setImageResource(this.itemView.getContext().getResources().getIdentifier(logo, "drawable", this.itemView.getContext().getPackageName()));
        } else {
            ComponentCallbacks2C5403c.m17354E(this.f17997b.getContext()).load(aiResource.getLogo()).mo18336x0(C5947R.drawable.cxai_ic_resource_default).m17547m1(this.f17997b);
        }
        this.f17998c.setText(aiResource.getTitle());
        this.f17999d.setText(aiResource.getSubtitle());
        TextView textView = this.f17999d;
        if (TextUtils.isEmpty(aiResource.getSubtitle())) {
            i11 = 8;
        } else {
            i11 = 0;
        }
        textView.setVisibility(i11);
    }
}
