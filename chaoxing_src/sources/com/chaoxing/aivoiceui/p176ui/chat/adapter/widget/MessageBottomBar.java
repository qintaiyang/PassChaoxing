package com.chaoxing.aivoiceui.p176ui.chat.adapter.widget;

import a5.d;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chaoxing.aicore.persistent.message.AiAgent;
import com.chaoxing.aicore.persistent.message.C5284o;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.stream.C5303c;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p363u5.AbstractC7384m;
import p363u5.C7387p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MessageBottomBar extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f16349a;

    /* renamed from: b */
    public AiSpeechView f16350b;

    /* renamed from: c */
    public ImageView f16351c;

    /* renamed from: d */
    public ImageView f16352d;

    /* renamed from: e */
    public InterfaceC5515a f16353e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.widget.MessageBottomBar$a */
    public interface InterfaceC5515a {
        /* renamed from: a */
        void mo17837a(View view);
    }

    public MessageBottomBar(Context context) {
        this(context, null);
    }

    public MessageBottomBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void setCopy(AbstractC7384m abstractC7384m) {
        this.f16349a.setVisibility(C5284o.m16194b(abstractC7384m) ? 0 : 8);
    }

    /* renamed from: b */
    public final boolean m17836b() {
        return this.f16349a.getVisibility() == 0 || this.f16351c.getVisibility() == 0 || this.f16350b.getVisibility() == 0 || this.f16352d.getVisibility() == 0;
    }

    public ImageView getCopyView() {
        return this.f16349a;
    }

    public ImageView getReanswerView() {
        return this.f16352d;
    }

    public ImageView getShareView() {
        return this.f16351c;
    }

    public ImageView getSpeechView() {
        return this.f16350b;
    }

    public void setCallback(InterfaceC5515a interfaceC5515a) {
        this.f16353e = interfaceC5515a;
    }

    public MessageBottomBar(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17835a();
    }

    /* renamed from: c */
    public static boolean m17834c(AbstractC7384m abstractC7384m) {
        C5303c c5303cM24717s = abstractC7384m.m24717s();
        if (c5303cM24717s != null && !c5303cM24717s.m16224f() && !abstractC7384m.m24719t().isStreamFinish()) {
            return false;
        }
        return true;
    }

    private void setReanswer(AbstractC7384m abstractC7384m) {
        boolean z9;
        int i9 = 0;
        if (abstractC7384m.m24682a() == AiAgent.deepseek && !(abstractC7384m instanceof AiErrorMessage)) {
            z9 = true;
        } else {
            z9 = false;
        }
        ImageView imageView = this.f16352d;
        if (!z9) {
            i9 = 8;
        }
        imageView.setVisibility(i9);
    }

    private void setShare(AbstractC7384m abstractC7384m) {
        boolean z9;
        int i9 = 0;
        if (abstractC7384m.mo24610H() && d.e().m15749k().m15801e()) {
            z9 = true;
        } else {
            z9 = false;
        }
        ImageView imageView = this.f16351c;
        if (!z9) {
            i9 = 8;
        }
        imageView.setVisibility(i9);
    }

    private void setSpeech(AbstractC7384m abstractC7384m) {
        if (abstractC7384m.mo16144E() && !TextUtils.isEmpty(abstractC7384m.mo24625q())) {
            this.f16350b.setState(abstractC7384m.m24712p());
            this.f16350b.setVisibility(0);
        } else {
            this.f16350b.setVisibility(8);
        }
    }

    /* renamed from: a */
    public final void m17835a() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_message_bottom_bar, this);
        this.f16349a = (ImageView) viewInflate.findViewById(C5421R.id.iv_copy);
        this.f16350b = (AiSpeechView) viewInflate.findViewById(C5421R.id.view_speech);
        this.f16351c = (ImageView) viewInflate.findViewById(C5421R.id.iv_share);
        this.f16352d = (ImageView) viewInflate.findViewById(C5421R.id.iv_reanswer);
        this.f16349a.setOnClickListener(this);
        this.f16350b.setOnClickListener(this);
        this.f16351c.setOnClickListener(this);
        this.f16352d.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC5515a interfaceC5515a = this.f16353e;
        if (interfaceC5515a != null) {
            interfaceC5515a.mo17837a(view);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public void setMessage(AbstractC7384m abstractC7384m) {
        int i9 = 8;
        if (abstractC7384m.m24669L() && abstractC7384m.m24666I() && m17834c(abstractC7384m) && !(abstractC7384m instanceof C7387p)) {
            setCopy(abstractC7384m);
            setShare(abstractC7384m);
            setSpeech(abstractC7384m);
            setReanswer(abstractC7384m);
            if (m17836b()) {
                i9 = 0;
            }
            setVisibility(i9);
            return;
        }
        setVisibility(8);
    }
}
