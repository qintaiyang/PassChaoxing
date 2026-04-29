package com.chaoxing.aivoiceui.p176ui.chat.adapter.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiPraiseView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f16345a;

    /* renamed from: b */
    public ImageView f16346b;

    /* renamed from: c */
    public InterfaceC5514a f16347c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.widget.AiPraiseView$a */
    public interface InterfaceC5514a {
        /* renamed from: a */
        void mo17830a(int i9, boolean z9);
    }

    public AiPraiseView(Context context) {
        this(context, null);
    }

    public AiPraiseView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setCallback(InterfaceC5514a interfaceC5514a) {
        this.f16347c = interfaceC5514a;
    }

    public void setDislike(boolean z9) {
        this.f16346b.setSelected(z9);
        this.f16346b.setImageResource(z9 ? C5421R.drawable.cxai_ic_dislike_selected : C5421R.drawable.cxai_ic_dislike);
    }

    public void setPraise(boolean z9) {
        this.f16345a.setSelected(z9);
        this.f16345a.setImageResource(z9 ? C5421R.drawable.cxai_ic_praise_selected : C5421R.drawable.cxai_ic_praise);
    }

    public AiPraiseView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17829a();
    }

    /* renamed from: a */
    public final void m17829a() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_chat_praise, this);
        this.f16345a = (ImageView) viewInflate.findViewById(C5421R.id.iv_praise);
        this.f16346b = (ImageView) viewInflate.findViewById(C5421R.id.iv_dislike);
        this.f16345a.setOnClickListener(this);
        this.f16346b.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        ImageView imageView = this.f16345a;
        if (view == imageView) {
            boolean zIsSelected = imageView.isSelected();
            boolean z9 = !zIsSelected;
            setPraise(z9);
            if (!zIsSelected) {
                setDislike(false);
            }
            InterfaceC5514a interfaceC5514a = this.f16347c;
            if (interfaceC5514a != null) {
                interfaceC5514a.mo17830a(1, z9);
            }
        } else {
            ImageView imageView2 = this.f16346b;
            if (view == imageView2) {
                boolean zIsSelected2 = imageView2.isSelected();
                boolean z10 = !zIsSelected2;
                setDislike(z10);
                if (!zIsSelected2) {
                    setPraise(false);
                }
                InterfaceC5514a interfaceC5514a2 = this.f16347c;
                if (interfaceC5514a2 != null) {
                    interfaceC5514a2.mo17830a(2, z10);
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
