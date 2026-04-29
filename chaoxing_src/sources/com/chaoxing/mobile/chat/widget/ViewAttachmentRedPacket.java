package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.chat.p217ui.OpenRedPacketActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.ViewAttachment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.greenrobot.eventbus.EventBus;
import re.C39511a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewAttachmentRedPacket extends ViewAttachment {

    /* renamed from: h */
    public LayoutInflater f34388h;

    /* renamed from: i */
    public TextView f34389i;

    /* renamed from: j */
    public TextView f34390j;

    /* renamed from: k */
    public View f34391k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentRedPacket$a */
    public class ViewOnClickListenerC10192a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttRedPacket f34392a;

        public ViewOnClickListenerC10192a(final AttRedPacket val$attRedPacket) {
            this.f34392a = val$attRedPacket;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ViewAttachmentRedPacket.this.f46804f == C10883e.f36879s) {
                EventBus.getDefault().post(new C39511a(ViewAttachmentRedPacket.this.getContext(), this.f34392a.getId()));
            } else {
                Intent intent = new Intent(ViewAttachmentRedPacket.this.getContext(), (Class<?>) OpenRedPacketActivity.class);
                intent.putExtra("redPacketId", this.f34392a.getId());
                ViewAttachmentRedPacket.this.getContext().startActivity(intent);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ViewAttachmentRedPacket$b */
    public class ViewOnLongClickListenerC10193b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC10193b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (ViewAttachmentRedPacket.this.f46800b != null) {
                ViewAttachmentRedPacket.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentRedPacket(Context context, int style) {
        super(context);
        m38920j(context);
    }

    /* renamed from: k */
    private void m38921k(View view) {
        this.f34391k = view.findViewById(C8207R.id.vRoot);
        this.f34389i = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f34390j = (TextView) view.findViewById(C8207R.id.tvContent);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(final Attachment attachment, boolean clickable) {
        if (attachment == null || attachment.getAttachmentType() != 19 || attachment.getAtt_red_packet() == null) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
            return;
        }
        AttRedPacket att_red_packet = attachment.getAtt_red_packet();
        if (this.f46804f != C10883e.f36879s) {
            this.f34391k.setBackgroundResource(C8207R.drawable.bg_red_packet_card);
            this.f34389i.setText(C8207R.string.attach_red_packet);
            this.f34390j.setText(att_red_packet.getTitle());
        } else {
            this.f34389i.setText(att_red_packet.getTitle());
        }
        if (clickable) {
            this.f46801c.setOnClickListener(new ViewOnClickListenerC10192a(att_red_packet));
            this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC10193b());
        }
    }

    public ViewAttachmentRedPacket(Context context, AttributeSet attrs, int style) {
        super(context, attrs);
        m38920j(context);
    }

    /* renamed from: j */
    private void m38920j(Context context) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f34388h = layoutInflaterFrom;
        this.f46801c = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_red_packet, (ViewGroup) null);
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m38921k(this.f46801c);
    }
}
