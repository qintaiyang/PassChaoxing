package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.bumptech.glide.ComponentCallbacks2C4889k;
import com.chaoxing.aicore.data.AiLocalResource;
import com.chaoxing.aivoiceui.C5421R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ResourceItemViewHolder extends ItemBaseViewHolder<AiLocalResource> {

    /* renamed from: b */
    public final ImageView f16320b;

    /* renamed from: c */
    public final TextView f16321c;

    /* renamed from: d */
    public final TextView f16322d;

    /* renamed from: n */
    private void m17810n() {
        this.f16322d.setVisibility(8);
    }

    /* renamed from: o */
    private void m17811o(String str) {
        ComponentCallbacks2C4889k componentCallbacks2C4889kM14084E = ComponentCallbacks2C4877c.m14084E(this.f16320b.getContext());
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        componentCallbacks2C4889kM14084E.load(str).m15066x0(C5421R.drawable.cxai_ic_resource_default).m15067y(C5421R.drawable.cxai_ic_resource_default).m14277m1(this.f16320b);
    }

    public ResourceItemViewHolder(@NonNull View view) {
        super(view);
        this.f16320b = (ImageView) view.findViewById(C5421R.id.iv_logo);
        this.f16321c = (TextView) view.findViewById(C5421R.id.tv_title);
        this.f16322d = (TextView) view.findViewById(C5421R.id.tv_content);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo17779j(AiLocalResource aiLocalResource) {
        m17810n();
        m17811o(aiLocalResource.getLogo());
        this.f16321c.setText(aiLocalResource.getTitle());
        String subTitle = aiLocalResource.getSubTitle();
        if (TextUtils.isEmpty(subTitle)) {
            subTitle = aiLocalResource.getAuthor();
        }
        if (!TextUtils.isEmpty(subTitle)) {
            this.f16322d.setText(subTitle);
            this.f16322d.setVisibility(0);
        }
    }
}
