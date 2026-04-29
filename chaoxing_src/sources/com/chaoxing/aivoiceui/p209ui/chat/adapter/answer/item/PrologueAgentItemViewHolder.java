package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicore.find.bean.FindAgent;
import com.chaoxing.aivoiceui.C5947R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PrologueAgentItemViewHolder extends ItemBaseViewHolder<FindAgent> {

    /* renamed from: b */
    public final ImageView f18040b;

    /* renamed from: c */
    public final TextView f18041c;

    /* renamed from: d */
    public final TextView f18042d;

    public PrologueAgentItemViewHolder(@NonNull View view) {
        super(view);
        this.f18040b = (ImageView) view.findViewById(C5947R.id.iv_avatar);
        this.f18041c = (TextView) view.findViewById(C5947R.id.tv_name);
        this.f18042d = (TextView) view.findViewById(C5947R.id.tv_recommend);
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo21030j(FindAgent findAgent) {
        String icon;
        if (findAgent.getIcon() == null) {
            icon = "";
        } else {
            icon = findAgent.getIcon();
        }
        ComponentCallbacks2C5403c.m17354E(this.itemView.getContext()).mo17592t().load(icon).mo18336x0(C5947R.drawable.cxai_ic_image_placeholder).mo18337y(C5947R.drawable.cxai_ic_image_placeholder).m17547m1(this.f18040b);
        this.f18041c.setText(findAgent.getName());
        this.f18042d.setVisibility(8);
    }
}
