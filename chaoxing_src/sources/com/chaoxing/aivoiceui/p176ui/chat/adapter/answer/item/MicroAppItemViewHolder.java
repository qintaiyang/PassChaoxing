package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aivoiceui.C5421R;
import com.google.android.material.imageview.ShapeableImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MicroAppItemViewHolder extends ItemBaseViewHolder<AiData.MicroApp> {

    /* renamed from: b */
    public final ShapeableImageView f16308b;

    /* renamed from: c */
    public final TextView f16309c;

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo17779j(AiData.MicroApp microApp) {
        this.f16309c.setText(microApp.name);
        ComponentCallbacks2C4877c.m14084E(this.itemView.getContext()).load(!TextUtils.isEmpty(microApp.getIcon()) ? microApp.getIcon() : "").m15066x0(C5421R.drawable.cxai_ic_resource_default).m15067y(C5421R.drawable.cxai_ic_resource_default).m14277m1(this.f16308b);
    }

    public MicroAppItemViewHolder(@NonNull View view) {
        super(view);
        this.f16308b = view.findViewById(C5421R.id.iv_logo);
        this.f16309c = (TextView) view.findViewById(C5421R.id.tv_title);
    }
}
