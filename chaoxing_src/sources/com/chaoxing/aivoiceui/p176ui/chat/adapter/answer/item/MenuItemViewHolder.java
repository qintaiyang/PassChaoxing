package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aivoiceui.C5421R;
import com.google.android.material.imageview.ShapeableImageView;
import com.hjq.shape.view.ShapeTextView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MenuItemViewHolder extends ItemBaseViewHolder<AiData.MenuItem> {

    /* renamed from: b */
    public final ShapeableImageView f16305b;

    /* renamed from: c */
    public final TextView f16306c;

    /* renamed from: d */
    public final ShapeTextView f16307d;

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo17779j(AiData.MenuItem menuItem) {
        this.f16307d.setText("");
        if (menuItem.getRobot() != null && menuItem.getRobot().getPayLoadObj() != null) {
            if ("1".equals(menuItem.getRobot().getPayLoadObj().getChannels())) {
                this.f16307d.setText(C5421R.string.cxai_journals);
                this.f16307d.setVisibility(0);
            } else if ("11".equals(menuItem.getRobot().getPayLoadObj().getChannels())) {
                this.f16307d.setText(C5421R.string.cxai_book);
                this.f16307d.setVisibility(0);
            }
        }
        this.f16307d.setVisibility(8);
        if (menuItem.getExtParams() == null || !menuItem.isBook()) {
            this.f16306c.setText(menuItem.getContent());
            this.f16305b.setImageResource(C5421R.drawable.cxai_ic_book_cover_40dp);
        } else {
            this.f16306c.setText(menuItem.getExtParam().getBasic_title());
            ComponentCallbacks2C4877c.m14084E(this.itemView.getContext()).load(menuItem.getExtParam().getBasic_cover_url()).m15066x0(C5421R.drawable.cxai_ic_book_cover_40dp).m14277m1(this.f16305b);
        }
    }

    public MenuItemViewHolder(@NonNull View view) {
        super(view);
        this.f16305b = view.findViewById(C5421R.id.iv_logo);
        this.f16306c = (TextView) view.findViewById(C5421R.id.tv_title);
        this.f16307d = view.findViewById(C5421R.id.tv_tag);
    }
}
