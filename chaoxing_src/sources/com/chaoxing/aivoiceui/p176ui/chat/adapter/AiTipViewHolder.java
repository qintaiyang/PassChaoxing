package com.chaoxing.aivoiceui.p176ui.chat.adapter;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.persistent.message.model.AiTipMessage;
import com.chaoxing.aivoiceui.C5421R;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiTipViewHolder extends AiBaseViewHolder {

    /* renamed from: c */
    public final TextView f16148c;

    /* renamed from: t */
    public static GradientDrawable m17648t() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{-657672, -1315344});
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable.setGradientType(0);
        return gradientDrawable;
    }

    /* renamed from: u */
    public static GradientDrawable m17649u() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{-1315344, -657672});
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable.setGradientType(0);
        return gradientDrawable;
    }

    /* renamed from: v */
    private void m17650v() {
        this.f16148c.setVisibility(8);
    }

    public AiTipViewHolder(@NonNull View view) {
        super(view);
        this.f16148c = (TextView) view.findViewById(C5421R.id.tv_content);
        View viewFindViewById = view.findViewById(C5421R.id.view_left_divider);
        View viewFindViewById2 = view.findViewById(C5421R.id.view_right_divider);
        viewFindViewById.setBackground(m17648t());
        viewFindViewById2.setBackground(m17649u());
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.AiBaseViewHolder
    /* renamed from: j */
    public void mo17616j(AbstractC7384m abstractC7384m) {
        m17650v();
        if (((AiTipMessage) abstractC7384m).m16179w0() == AiTipMessage.Type.clear_context) {
            this.f16148c.setText(C5421R.string.cxai_clear_context);
            this.f16148c.setVisibility(0);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.AiBaseViewHolder
    /* renamed from: n */
    public void mo17620n() {
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.AiBaseViewHolder
    /* renamed from: r */
    public void mo17622r(int i9, boolean z9) {
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.adapter.AiBaseViewHolder
    /* renamed from: s */
    public void mo17623s(String str, boolean z9) {
    }
}
