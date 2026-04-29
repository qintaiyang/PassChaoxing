package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewChatMessage extends AttachmentView {

    /* renamed from: m */
    public Context f27172m;

    /* renamed from: n */
    public LayoutInflater f27173n;

    /* renamed from: o */
    public ImageView f27174o;

    /* renamed from: p */
    public TextView f27175p;

    /* renamed from: q */
    public ImageView f27176q;

    /* renamed from: r */
    public ViewGroup f27177r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewChatMessage$a */
    public class ViewOnClickListenerC8357a implements View.OnClickListener {
        public ViewOnClickListenerC8357a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewChatMessage.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewChatMessage$b */
    public class ViewOnClickListenerC8358b implements View.OnClickListener {
        public ViewOnClickListenerC8358b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewChatMessage attachmentViewChatMessage = AttachmentViewChatMessage.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewChatMessage.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewChatMessage.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewChatMessage(Context context) {
        super(context);
        m31911i(context);
    }

    /* renamed from: i */
    private void m31911i(Context context) {
        this.f27172m = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f27173n = layoutInflaterFrom;
        layoutInflaterFrom.inflate(C8279R.layout.lib_attachment_view_chat_message, (ViewGroup) this, true);
        m31912j(this);
    }

    /* renamed from: j */
    private void m31912j(View view) {
        this.f27174o = (ImageView) view.findViewById(C8279R.id.ivImage);
        this.f27175p = (TextView) view.findViewById(C8279R.id.tvTitle);
        this.f27176q = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27177r = (ViewGroup) findViewById(C8279R.id.rlContainer);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27175p;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        boolean z11 = attachment != null && attachment.getAttachmentType() == 42;
        Attachment attachment2 = this.f27118g;
        if (attachment2 == null || attachment2.getAtt_chat_message() == null || !z11) {
            mo31894f();
            return;
        }
        this.f27175p.setText(getResources().getString(C8279R.string.lib_attachment_message_of_xxx, this.f27118g.getAtt_chat_message().getConversationName()));
        if (this.f27116e == 1) {
            this.f27176q.setVisibility(0);
            this.f27176q.setOnClickListener(new ViewOnClickListenerC8357a());
        } else {
            this.f27176q.setVisibility(8);
            this.f27176q.setOnClickListener(null);
        }
        m31895g(this.f27176q, this.f27177r);
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        super.setOnClickListener(new ViewOnClickListenerC8358b());
    }

    public AttachmentViewChatMessage(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m31911i(context);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}
