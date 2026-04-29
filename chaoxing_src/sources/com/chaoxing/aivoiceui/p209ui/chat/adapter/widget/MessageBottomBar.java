package com.chaoxing.aivoiceui.p209ui.chat.adapter.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chaoxing.aicore.persistent.message.AiAgent;
import com.chaoxing.aicore.persistent.message.C5810o;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.stream.C5829c;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p006a5.C0094d;
import p978u5.AbstractC40454m;
import p978u5.C40457p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MessageBottomBar extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public ImageView f18076a;

    /* renamed from: b */
    public AiSpeechView f18077b;

    /* renamed from: c */
    public ImageView f18078c;

    /* renamed from: d */
    public ImageView f18079d;

    /* renamed from: e */
    public InterfaceC6041a f18080e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.widget.MessageBottomBar$a */
    public interface InterfaceC6041a {
        /* renamed from: a */
        void mo21088a(View view);
    }

    public MessageBottomBar(Context context) {
        this(context, null);
    }

    public MessageBottomBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void setCopy(AbstractC40454m abstractC40454m) {
        this.f18076a.setVisibility(C5810o.m19454b(abstractC40454m) ? 0 : 8);
    }

    /* renamed from: b */
    public final boolean m21087b() {
        return this.f18076a.getVisibility() == 0 || this.f18078c.getVisibility() == 0 || this.f18077b.getVisibility() == 0 || this.f18079d.getVisibility() == 0;
    }

    public ImageView getCopyView() {
        return this.f18076a;
    }

    public ImageView getReanswerView() {
        return this.f18079d;
    }

    public ImageView getShareView() {
        return this.f18078c;
    }

    public ImageView getSpeechView() {
        return this.f18077b;
    }

    public void setCallback(InterfaceC6041a interfaceC6041a) {
        this.f18080e = interfaceC6041a;
    }

    public MessageBottomBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21086a();
    }

    /* renamed from: c */
    public static boolean m21085c(AbstractC40454m abstractC40454m) {
        C5829c c5829cM164495s = abstractC40454m.m164495s();
        if (c5829cM164495s != null && !c5829cM164495s.m19484f() && !abstractC40454m.m164497t().isStreamFinish()) {
            return false;
        }
        return true;
    }

    private void setReanswer(AbstractC40454m abstractC40454m) {
        boolean z11;
        int i11 = 0;
        if (abstractC40454m.m164460a() == AiAgent.deepseek && !(abstractC40454m instanceof AiErrorMessage)) {
            z11 = true;
        } else {
            z11 = false;
        }
        ImageView imageView = this.f18079d;
        if (!z11) {
            i11 = 8;
        }
        imageView.setVisibility(i11);
    }

    private void setShare(AbstractC40454m abstractC40454m) {
        boolean z11;
        int i11 = 0;
        if (abstractC40454m.mo164388H() && C0094d.m405e().m19009k().m19061e()) {
            z11 = true;
        } else {
            z11 = false;
        }
        ImageView imageView = this.f18078c;
        if (!z11) {
            i11 = 8;
        }
        imageView.setVisibility(i11);
    }

    private void setSpeech(AbstractC40454m abstractC40454m) {
        if (abstractC40454m.mo19404E() && !TextUtils.isEmpty(abstractC40454m.mo164403q())) {
            this.f18077b.setState(abstractC40454m.m164490p());
            this.f18077b.setVisibility(0);
        } else {
            this.f18077b.setVisibility(8);
        }
    }

    /* renamed from: a */
    public final void m21086a() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_message_bottom_bar, this);
        this.f18076a = (ImageView) viewInflate.findViewById(C5947R.id.iv_copy);
        this.f18077b = (AiSpeechView) viewInflate.findViewById(C5947R.id.view_speech);
        this.f18078c = (ImageView) viewInflate.findViewById(C5947R.id.iv_share);
        this.f18079d = (ImageView) viewInflate.findViewById(C5947R.id.iv_reanswer);
        this.f18076a.setOnClickListener(this);
        this.f18077b.setOnClickListener(this);
        this.f18078c.setOnClickListener(this);
        this.f18079d.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC6041a interfaceC6041a = this.f18080e;
        if (interfaceC6041a != null) {
            interfaceC6041a.mo21088a(view);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public void setMessage(AbstractC40454m abstractC40454m) {
        int i11 = 8;
        if (abstractC40454m.m164447L() && abstractC40454m.m164444I() && m21085c(abstractC40454m) && !(abstractC40454m instanceof C40457p)) {
            setCopy(abstractC40454m);
            setShare(abstractC40454m);
            setSpeech(abstractC40454m);
            setReanswer(abstractC40454m);
            if (m21087b()) {
                i11 = 0;
            }
            setVisibility(i11);
            return;
        }
        setVisibility(8);
    }
}
