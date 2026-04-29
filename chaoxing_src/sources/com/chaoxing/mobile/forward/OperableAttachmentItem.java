package com.chaoxing.mobile.forward;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.widget.ViewAttachmentChatCourse;
import com.chaoxing.mobile.chat.widget.ViewAttachmentLive;
import com.chaoxing.mobile.group.ViewAttachment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class OperableAttachmentItem extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public Attachment f46099a;

    /* renamed from: b */
    public ViewAttachment f46100b;

    /* renamed from: c */
    public ImageButton f46101c;

    /* renamed from: d */
    public View f46102d;

    /* renamed from: e */
    public InterfaceC13419a f46103e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.OperableAttachmentItem$a */
    public interface InterfaceC13419a {
        /* renamed from: a */
        void m51711a(Attachment attachment);
    }

    public void setData(Attachment attachment) {
        this.f46099a = attachment;
        this.f46100b.mo38883c(attachment, false);
        this.f46100b.m52511e(false);
        if (attachment.getAttachmentType() == 15) {
            if (attachment.getAtt_chat_course().getType() != 4) {
                ((ViewAttachmentChatCourse) this.f46100b.getViewAttachment()).m38887p();
                return;
            } else {
                ((ViewAttachmentLive) this.f46100b.getViewAttachment()).f34362p.setVisibility(8);
                return;
            }
        }
        if (attachment.getAttachmentType() == 19) {
            this.f46102d.setBackgroundResource(C8207R.drawable.bg_red_packet_card);
            this.f46101c.setImageResource(C8207R.drawable.white_attachment_close);
        }
    }

    public void setDeletable(boolean deletable) {
        this.f46101c.setVisibility(deletable ? 0 : 8);
        this.f46101c.setOnClickListener(deletable ? this : null);
    }

    public void setOnOperationListener(InterfaceC13419a onOperationListener) {
        this.f46103e = onOperationListener;
    }

    public OperableAttachmentItem(Context context) {
        super(context);
        m51710a(context);
    }

    /* renamed from: a */
    public final void m51710a(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.item_operable_attachment, this);
        this.f46102d = viewInflate.findViewById(C8207R.id.vRoot);
        this.f46100b = (ViewAttachment) viewInflate.findViewById(C8207R.id.view_attachment);
        ImageButton imageButton = (ImageButton) viewInflate.findViewById(C8207R.id.btn_delete);
        this.f46101c = imageButton;
        imageButton.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btn_delete) {
            this.f46103e.m51711a(this.f46099a);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
