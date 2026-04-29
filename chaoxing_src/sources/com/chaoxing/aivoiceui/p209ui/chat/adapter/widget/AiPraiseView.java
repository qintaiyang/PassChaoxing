package com.chaoxing.aivoiceui.p209ui.chat.adapter.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiPraiseView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f18072a;

    /* renamed from: b */
    public ImageView f18073b;

    /* renamed from: c */
    public InterfaceC6040a f18074c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.widget.AiPraiseView$a */
    public interface InterfaceC6040a {
        /* renamed from: a */
        void mo21081a(int i11, boolean z11);
    }

    public AiPraiseView(Context context) {
        this(context, null);
    }

    public AiPraiseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setCallback(InterfaceC6040a interfaceC6040a) {
        this.f18074c = interfaceC6040a;
    }

    public void setDislike(boolean z11) {
        this.f18073b.setSelected(z11);
        this.f18073b.setImageResource(z11 ? C5947R.drawable.cxai_ic_dislike_selected : C5947R.drawable.cxai_ic_dislike);
    }

    public void setPraise(boolean z11) {
        this.f18072a.setSelected(z11);
        this.f18072a.setImageResource(z11 ? C5947R.drawable.cxai_ic_praise_selected : C5947R.drawable.cxai_ic_praise);
    }

    public AiPraiseView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21080a();
    }

    /* renamed from: a */
    public final void m21080a() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_chat_praise, this);
        this.f18072a = (ImageView) viewInflate.findViewById(C5947R.id.iv_praise);
        this.f18073b = (ImageView) viewInflate.findViewById(C5947R.id.iv_dislike);
        this.f18072a.setOnClickListener(this);
        this.f18073b.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        ImageView imageView = this.f18072a;
        if (view == imageView) {
            boolean zIsSelected = imageView.isSelected();
            boolean z11 = !zIsSelected;
            setPraise(z11);
            if (!zIsSelected) {
                setDislike(false);
            }
            InterfaceC6040a interfaceC6040a = this.f18074c;
            if (interfaceC6040a != null) {
                interfaceC6040a.mo21081a(1, z11);
            }
        } else {
            ImageView imageView2 = this.f18073b;
            if (view == imageView2) {
                boolean zIsSelected2 = imageView2.isSelected();
                boolean z12 = !zIsSelected2;
                setDislike(z12);
                if (!zIsSelected2) {
                    setPraise(false);
                }
                InterfaceC6040a interfaceC6040a2 = this.f18074c;
                if (interfaceC6040a2 != null) {
                    interfaceC6040a2.mo21081a(2, z12);
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
