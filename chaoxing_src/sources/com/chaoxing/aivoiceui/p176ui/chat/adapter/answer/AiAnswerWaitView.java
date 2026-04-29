package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.widget.AiSearchTextLoading;
import p279m7.InterfaceC6246f;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerWaitView extends RelativeLayout implements InterfaceC5510p {

    /* renamed from: a */
    public ImageView f16258a;

    /* renamed from: b */
    public AiSearchTextLoading f16259b;

    public AiAnswerWaitView(Context context) {
        this(context, null);
    }

    public AiAnswerWaitView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void setSearchLoading(AiAnswerWaitMessage aiAnswerWaitMessage) {
        this.f16259b.setStep(aiAnswerWaitMessage.m16148x0());
        this.f16259b.setVisibility(0);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        AiAnswerWaitMessage aiAnswerWaitMessage = (AiAnswerWaitMessage) abstractC7384m;
        this.f16258a.setVisibility(8);
        this.f16259b.setVisibility(8);
        if (aiAnswerWaitMessage.m16147w0() == AiAnswerWaitMessage.WaitMode.search) {
            setSearchLoading(aiAnswerWaitMessage);
        } else {
            ComponentCallbacks2C4877c.m14085F(this).m14325w().mo14242p(Integer.valueOf(C5421R.drawable.cxai_gif_loading_new)).m14277m1(this.f16258a);
            this.f16258a.setVisibility(0);
        }
    }

    public AiAnswerWaitView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17774a();
    }

    /* renamed from: a */
    private void m17774a() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_chat_answer_wait, this);
        this.f16258a = (ImageView) viewInflate.findViewById(C5421R.id.iv_gif);
        this.f16259b = (AiSearchTextLoading) viewInflate.findViewById(C5421R.id.view_loading2);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
    }
}
