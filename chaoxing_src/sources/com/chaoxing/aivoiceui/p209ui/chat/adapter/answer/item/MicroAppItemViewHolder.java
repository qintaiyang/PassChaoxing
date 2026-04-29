package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aivoiceui.C5947R;
import com.google.android.material.imageview.ShapeableImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MicroAppItemViewHolder extends ItemBaseViewHolder<AiData.MicroApp> {

    /* renamed from: b */
    public final ShapeableImageView f18035b;

    /* renamed from: c */
    public final TextView f18036c;

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo21030j(AiData.MicroApp microApp) {
        this.f18036c.setText(microApp.name);
        ComponentCallbacks2C5403c.m17354E(this.itemView.getContext()).load(!TextUtils.isEmpty(microApp.getIcon()) ? microApp.getIcon() : "").mo18336x0(C5947R.drawable.cxai_ic_resource_default).mo18337y(C5947R.drawable.cxai_ic_resource_default).m17547m1(this.f18035b);
    }

    public MicroAppItemViewHolder(@NonNull View view) {
        super(view);
        this.f18035b = (ShapeableImageView) view.findViewById(C5947R.id.iv_logo);
        this.f18036c = (TextView) view.findViewById(C5947R.id.tv_title);
    }
}
