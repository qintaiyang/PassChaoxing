package com.chaoxing.aivoiceui.p209ui.chat.adapter;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.persistent.message.model.AiTipMessage;
import com.chaoxing.aivoiceui.C5947R;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiTipViewHolder extends AiBaseViewHolder {

    /* renamed from: c */
    public final TextView f17875c;

    /* renamed from: t */
    public static GradientDrawable m20907t() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{-657672, -1315344});
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable.setGradientType(0);
        return gradientDrawable;
    }

    /* renamed from: u */
    public static GradientDrawable m20908u() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{-1315344, -657672});
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable.setGradientType(0);
        return gradientDrawable;
    }

    /* renamed from: v */
    private void m20909v() {
        this.f17875c.setVisibility(8);
    }

    public AiTipViewHolder(@NonNull View view) {
        super(view);
        this.f17875c = (TextView) view.findViewById(C5947R.id.tv_content);
        View viewFindViewById = view.findViewById(C5947R.id.view_left_divider);
        View viewFindViewById2 = view.findViewById(C5947R.id.view_right_divider);
        viewFindViewById.setBackground(m20907t());
        viewFindViewById2.setBackground(m20908u());
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.AiBaseViewHolder
    /* renamed from: j */
    public void mo20875j(AbstractC40454m abstractC40454m) {
        m20909v();
        if (((AiTipMessage) abstractC40454m).m19439w0() == AiTipMessage.Type.clear_context) {
            this.f17875c.setText(C5947R.string.cxai_clear_context);
            this.f17875c.setVisibility(0);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.AiBaseViewHolder
    /* renamed from: n */
    public void mo20879n() {
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.AiBaseViewHolder
    /* renamed from: r */
    public void mo20881r(int i11, boolean z11) {
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.adapter.AiBaseViewHolder
    /* renamed from: s */
    public void mo20882s(String str, boolean z11) {
    }
}
