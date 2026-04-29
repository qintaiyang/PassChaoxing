package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.group.ViewAttachment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.greenrobot.eventbus.EventBus;
import re.C39511a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewAttachmentRedPacketForChat extends ViewAttachment {

    /* renamed from: h */
    public LayoutInflater f34395h;

    /* renamed from: i */
    public TextView f34396i;

    /* renamed from: j */
    public View f34397j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentRedPacketForChat$a */
    public class ViewOnClickListenerC10194a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttRedPacket f34398a;

        public ViewOnClickListenerC10194a(final AttRedPacket val$attRedPacket) {
            this.f34398a = val$attRedPacket;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            EventBus.getDefault().post(new C39511a(ViewAttachmentRedPacketForChat.this.getContext(), this.f34398a.getId()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentRedPacketForChat$b */
    public class ViewOnLongClickListenerC10195b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC10195b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (ViewAttachmentRedPacketForChat.this.f46800b != null) {
                ViewAttachmentRedPacketForChat.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentRedPacketForChat(Context context, int style) {
        super(context);
        m38924i(context);
    }

    /* renamed from: j */
    private void m38925j(View view) {
        this.f34396i = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f34397j = view.findViewById(C8207R.id.llSeeDetails);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(final Attachment attachment, boolean clickable) {
        if (attachment == null || attachment.getAttachmentType() != 19 || attachment.getAtt_red_packet() == null) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
        } else {
            AttRedPacket att_red_packet = attachment.getAtt_red_packet();
            this.f34396i.setText(att_red_packet.getTitle());
            if (clickable) {
                this.f46801c.setOnClickListener(new ViewOnClickListenerC10194a(att_red_packet));
                this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC10195b());
            }
        }
    }

    public ViewAttachmentRedPacketForChat(Context context, AttributeSet attrs, int style) {
        super(context, attrs);
        m38924i(context);
    }

    /* renamed from: i */
    private void m38924i(Context context) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f34395h = layoutInflaterFrom;
        this.f46801c = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_red_packet_for_chat, (ViewGroup) null);
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m38925j(this.f46801c);
    }
}
