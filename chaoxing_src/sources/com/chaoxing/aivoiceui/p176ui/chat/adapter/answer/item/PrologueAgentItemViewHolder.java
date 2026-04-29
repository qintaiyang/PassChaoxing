package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicore.find.bean.FindAgent;
import com.chaoxing.aivoiceui.C5421R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PrologueAgentItemViewHolder extends ItemBaseViewHolder<FindAgent> {

    /* renamed from: b */
    public final ImageView f16313b;

    /* renamed from: c */
    public final TextView f16314c;

    /* renamed from: d */
    public final TextView f16315d;

    public PrologueAgentItemViewHolder(@NonNull View view) {
        super(view);
        this.f16313b = (ImageView) view.findViewById(C5421R.id.iv_avatar);
        this.f16314c = (TextView) view.findViewById(C5421R.id.tv_name);
        this.f16315d = (TextView) view.findViewById(C5421R.id.tv_recommend);
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item.ItemBaseViewHolder
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void mo17779j(FindAgent findAgent) {
        String icon;
        if (findAgent.getIcon() == null) {
            icon = "";
        } else {
            icon = findAgent.getIcon();
        }
        ComponentCallbacks2C4877c.m14084E(this.itemView.getContext()).m14322t().load(icon).m15066x0(C5421R.drawable.cxai_ic_image_placeholder).m15067y(C5421R.drawable.cxai_ic_image_placeholder).m14277m1(this.f16313b);
        this.f16314c.setText(findAgent.getName());
        this.f16315d.setVisibility(8);
    }
}
