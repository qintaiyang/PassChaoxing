package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.ComponentCallbacks2C5415k;
import com.chaoxing.aicore.data.AiLocalResource;
import com.chaoxing.aivoiceui.C5947R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ResourceItemViewHolder extends ItemBaseViewHolder<AiLocalResource> {

    /* renamed from: b */
    public final ImageView f18047b;

    /* renamed from: c */
    public final TextView f18048c;

    /* renamed from: d */
    public final TextView f18049d;

    /* renamed from: n */
    private void m21061n() {
        this.f18049d.setVisibility(8);
    }

    /* renamed from: o */
    private void m21062o(String str) {
        ComponentCallbacks2C5415k componentCallbacks2C5415kM17354E = ComponentCallbacks2C5403c.m17354E(this.f18047b.getContext());
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        componentCallbacks2C5415kM17354E.load(str).mo18336x0(C5947R.drawable.cxai_ic_resource_default).mo18337y(C5947R.drawable.cxai_ic_resource_default).m17547m1(this.f18047b);
    }

    public ResourceItemViewHolder(@NonNull View view) {
        super(view);
        this.f18047b = (ImageView) view.findViewById(C5947R.id.iv_logo);
        this.f18048c = (TextView) view.findViewById(C5947R.id.tv_title);
        this.f18049d = (TextView) view.findViewById(C5947R.id.tv_content);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo21030j(AiLocalResource aiLocalResource) {
        m21061n();
        m21062o(aiLocalResource.getLogo());
        this.f18048c.setText(aiLocalResource.getTitle());
        String subTitle = aiLocalResource.getSubTitle();
        if (TextUtils.isEmpty(subTitle)) {
            subTitle = aiLocalResource.getAuthor();
        }
        if (!TextUtils.isEmpty(subTitle)) {
            this.f18049d.setText(subTitle);
            this.f18049d.setVisibility(0);
        }
    }
}
