package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aivoiceui.C5947R;
import com.google.android.material.imageview.ShapeableImageView;
import com.hjq.shape.view.ShapeTextView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MenuItemViewHolder extends ItemBaseViewHolder<AiData.MenuItem> {

    /* renamed from: b */
    public final ShapeableImageView f18032b;

    /* renamed from: c */
    public final TextView f18033c;

    /* renamed from: d */
    public final ShapeTextView f18034d;

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo21030j(AiData.MenuItem menuItem) {
        this.f18034d.setText("");
        if (menuItem.getRobot() != null && menuItem.getRobot().getPayLoadObj() != null) {
            if ("1".equals(menuItem.getRobot().getPayLoadObj().getChannels())) {
                this.f18034d.setText(C5947R.string.cxai_journals);
                this.f18034d.setVisibility(0);
            } else if ("11".equals(menuItem.getRobot().getPayLoadObj().getChannels())) {
                this.f18034d.setText(C5947R.string.cxai_book);
                this.f18034d.setVisibility(0);
            }
        }
        this.f18034d.setVisibility(8);
        if (menuItem.getExtParams() == null || !menuItem.isBook()) {
            this.f18033c.setText(menuItem.getContent());
            this.f18032b.setImageResource(C5947R.drawable.cxai_ic_book_cover_40dp);
        } else {
            this.f18033c.setText(menuItem.getExtParam().getBasic_title());
            ComponentCallbacks2C5403c.m17354E(this.itemView.getContext()).load(menuItem.getExtParam().getBasic_cover_url()).mo18336x0(C5947R.drawable.cxai_ic_book_cover_40dp).m17547m1(this.f18032b);
        }
    }

    public MenuItemViewHolder(@NonNull View view) {
        super(view);
        this.f18032b = (ShapeableImageView) view.findViewById(C5947R.id.iv_logo);
        this.f18033c = (TextView) view.findViewById(C5947R.id.tv_title);
        this.f18034d = (ShapeTextView) view.findViewById(C5947R.id.tv_tag);
    }
}
