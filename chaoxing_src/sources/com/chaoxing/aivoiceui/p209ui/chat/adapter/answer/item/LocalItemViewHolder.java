package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.ComponentCallbacks2C5415k;
import com.chaoxing.aicore.data.AiLocalResource;
import com.chaoxing.aivoiceui.C5947R;
import com.google.android.material.imageview.ShapeableImageView;
import com.hjq.shape.view.ShapeTextView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LocalItemViewHolder extends ItemBaseViewHolder<AiLocalResource> {

    /* renamed from: b */
    public final ShapeableImageView f18027b;

    /* renamed from: c */
    public final TextView f18028c;

    /* renamed from: d */
    public final TextView f18029d;

    /* renamed from: e */
    public final TextView f18030e;

    /* renamed from: f */
    public final ShapeTextView f18031f;

    /* renamed from: n */
    private void m21050n(String str) {
        ComponentCallbacks2C5415k componentCallbacks2C5415kM17354E = ComponentCallbacks2C5403c.m17354E(this.f18027b.getContext());
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        componentCallbacks2C5415kM17354E.load(str).mo18336x0(C5947R.drawable.cxai_ic_resource_default).mo18337y(C5947R.drawable.cxai_ic_resource_default).m17547m1(this.f18027b);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo21030j(AiLocalResource aiLocalResource) {
        this.f18028c.setText(aiLocalResource.getTitle());
        this.f18030e.setText(aiLocalResource.getSubTitle());
        this.f18031f.setText(aiLocalResource.getTag());
        this.f18029d.setText(aiLocalResource.getFrom());
        m21050n(aiLocalResource.getLogo());
    }

    public LocalItemViewHolder(@NonNull View view) {
        super(view);
        this.f18027b = (ShapeableImageView) view.findViewById(C5947R.id.iv_logo);
        this.f18028c = (TextView) view.findViewById(C5947R.id.tv_title);
        this.f18030e = (TextView) view.findViewById(C5947R.id.tv_subtitle);
        this.f18029d = (TextView) view.findViewById(C5947R.id.tv_from);
        this.f18031f = (ShapeTextView) view.findViewById(C5947R.id.tv_tag);
    }
}
