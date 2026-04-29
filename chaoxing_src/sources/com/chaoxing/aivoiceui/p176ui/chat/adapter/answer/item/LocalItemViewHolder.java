package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.bumptech.glide.ComponentCallbacks2C4889k;
import com.chaoxing.aicore.data.AiLocalResource;
import com.chaoxing.aivoiceui.C5421R;
import com.google.android.material.imageview.ShapeableImageView;
import com.hjq.shape.view.ShapeTextView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LocalItemViewHolder extends ItemBaseViewHolder<AiLocalResource> {

    /* renamed from: b */
    public final ShapeableImageView f16300b;

    /* renamed from: c */
    public final TextView f16301c;

    /* renamed from: d */
    public final TextView f16302d;

    /* renamed from: e */
    public final TextView f16303e;

    /* renamed from: f */
    public final ShapeTextView f16304f;

    /* renamed from: n */
    private void m17799n(String str) {
        ComponentCallbacks2C4889k componentCallbacks2C4889kM14084E = ComponentCallbacks2C4877c.m14084E(this.f16300b.getContext());
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        componentCallbacks2C4889kM14084E.load(str).m15066x0(C5421R.drawable.cxai_ic_resource_default).m15067y(C5421R.drawable.cxai_ic_resource_default).m14277m1(this.f16300b);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo17779j(AiLocalResource aiLocalResource) {
        this.f16301c.setText(aiLocalResource.getTitle());
        this.f16303e.setText(aiLocalResource.getSubTitle());
        this.f16304f.setText(aiLocalResource.getTag());
        this.f16302d.setText(aiLocalResource.getFrom());
        m17799n(aiLocalResource.getLogo());
    }

    public LocalItemViewHolder(@NonNull View view) {
        super(view);
        this.f16300b = view.findViewById(C5421R.id.iv_logo);
        this.f16301c = (TextView) view.findViewById(C5421R.id.tv_title);
        this.f16303e = (TextView) view.findViewById(C5421R.id.tv_subtitle);
        this.f16302d = (TextView) view.findViewById(C5421R.id.tv_from);
        this.f16304f = view.findViewById(C5421R.id.tv_tag);
    }
}
