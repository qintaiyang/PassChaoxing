package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.widget.AiSearchTextLoading;
import p762m7.InterfaceC37685f;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerWaitView extends RelativeLayout implements InterfaceC6036p {

    /* renamed from: a */
    public ImageView f17985a;

    /* renamed from: b */
    public AiSearchTextLoading f17986b;

    public AiAnswerWaitView(Context context) {
        this(context, null);
    }

    public AiAnswerWaitView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void setSearchLoading(AiAnswerWaitMessage aiAnswerWaitMessage) {
        this.f17986b.setStep(aiAnswerWaitMessage.m19408x0());
        this.f17986b.setVisibility(0);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        AiAnswerWaitMessage aiAnswerWaitMessage = (AiAnswerWaitMessage) abstractC40454m;
        this.f17985a.setVisibility(8);
        this.f17986b.setVisibility(8);
        if (aiAnswerWaitMessage.m19407w0() == AiAnswerWaitMessage.WaitMode.search) {
            setSearchLoading(aiAnswerWaitMessage);
        } else {
            ComponentCallbacks2C5403c.m17355F(this).mo17595w().mo17512p(Integer.valueOf(C5947R.drawable.cxai_gif_loading_new)).m17547m1(this.f17985a);
            this.f17985a.setVisibility(0);
        }
    }

    public AiAnswerWaitView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21026a();
    }

    /* renamed from: a */
    private void m21026a() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_chat_answer_wait, this);
        this.f17985a = (ImageView) viewInflate.findViewById(C5947R.id.iv_gif);
        this.f17986b = (AiSearchTextLoading) viewInflate.findViewById(C5947R.id.view_loading2);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
    }
}
