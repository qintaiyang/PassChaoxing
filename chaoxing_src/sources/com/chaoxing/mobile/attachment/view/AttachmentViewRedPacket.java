package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttRedPacket;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ne.C37916l;
import org.greenrobot.eventbus.EventBus;
import re.C39511a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewRedPacket extends AttachmentView {

    /* renamed from: m */
    public LayoutInflater f27389m;

    /* renamed from: n */
    public TextView f27390n;

    /* renamed from: o */
    public TextView f27391o;

    /* renamed from: p */
    public ImageView f27392p;

    /* renamed from: q */
    public ImageView f27393q;

    /* renamed from: r */
    public View f27394r;

    /* renamed from: s */
    public boolean f27395s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewRedPacket$a */
    public class ViewOnClickListenerC8414a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttRedPacket f27396a;

        public ViewOnClickListenerC8414a(AttRedPacket attRedPacket) {
            this.f27396a = attRedPacket;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C33960f.m137134j(300L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            AttachmentViewRedPacket attachmentViewRedPacket = AttachmentViewRedPacket.this;
            if (attachmentViewRedPacket.f27117f == 1) {
                EventBus.getDefault().post(new C39511a(AttachmentViewRedPacket.this.getContext(), this.f27396a.getId()));
            } else {
                AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewRedPacket.f27113b;
                if (interfaceC8346d != null && attachmentViewRedPacket.f27116e != 1) {
                    interfaceC8346d.mo31896b(attachmentViewRedPacket.f27118g);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewRedPacket$b */
    public class ViewOnClickListenerC8415b implements View.OnClickListener {
        public ViewOnClickListenerC8415b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewRedPacket.this.m31985l();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewRedPacket$c */
    public class DialogInterfaceOnClickListenerC8416c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC8416c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            AttachmentViewRedPacket.this.m31892d();
        }
    }

    public AttachmentViewRedPacket(Context context) {
        super(context);
        this.f27395s = false;
    }

    /* renamed from: k */
    private void m31984k() {
        this.f27390n = (TextView) findViewById(C8279R.id.tvTitle);
        this.f27391o = (TextView) findViewById(C8279R.id.tvContent);
        this.f27392p = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27393q = (ImageView) findViewById(C8279R.id.ivImage);
        this.f27394r = findViewById(C8279R.id.vMask);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27390n;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        if (!this.f27395s) {
            m31983j(getContext());
        }
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAttachmentType() != 19 || this.f27118g.getAtt_red_packet() == null) {
            setVisibility(8);
            mo31894f();
            return;
        }
        AttRedPacket att_red_packet = this.f27118g.getAtt_red_packet();
        this.f27390n.setText(att_red_packet.getTitle());
        if (this.f27117f == 1) {
            m31986m();
        }
        setOnClickListener(new ViewOnClickListenerC8414a(att_red_packet));
        ImageView imageView = this.f27392p;
        if (imageView != null) {
            if (this.f27116e == 1) {
                imageView.setVisibility(0);
                this.f27392p.setOnClickListener(new ViewOnClickListenerC8415b());
            } else {
                imageView.setVisibility(8);
                this.f27392p.setOnClickListener(null);
            }
        }
    }

    /* renamed from: l */
    public final void m31985l() {
        DialogC8106g dialogC8106g = new DialogC8106g(getContext());
        dialogC8106g.m31044y(C8279R.string.lib_attachment_red_packet_delete_hint).m31026K(C8279R.string.lib_attachment_common_delete, new DialogInterfaceOnClickListenerC8416c()).m31021F(C8279R.string.lib_attachment_comment_cancle, null);
        dialogC8106g.show();
    }

    /* renamed from: m */
    public void m31986m() {
        int iMo156036b = C37916l.m156016d().mo156036b(this.f27118g.getAtt_red_packet().getId());
        if (iMo156036b == 1 || iMo156036b == 2) {
            this.f27393q.setImageResource(C8279R.drawable.lib_attachment_icon_red_packet_open);
        } else {
            this.f27393q.setImageResource(C8279R.drawable.lib_attachment_icon_red_packet);
        }
        if (iMo156036b == 0) {
            this.f27394r.setVisibility(8);
            this.f27391o.setText(getContext().getString(C8279R.string.lib_attachment_message_view_red_packet));
            return;
        }
        this.f27394r.setVisibility(0);
        if (iMo156036b == 1) {
            this.f27391o.setText("红包已领取");
        } else if (iMo156036b == 2) {
            this.f27391o.setText("红包已被领完");
        } else if (iMo156036b == 3) {
            this.f27391o.setText("红包已过期");
        }
    }

    public AttachmentViewRedPacket(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27395s = false;
    }

    /* renamed from: j */
    private void m31983j(Context context) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f27389m = layoutInflaterFrom;
        if (this.f27117f == 1) {
            layoutInflaterFrom.inflate(C8279R.layout.lib_attachment_view_red_packet_for_chat, (ViewGroup) this, true);
        } else {
            layoutInflaterFrom.inflate(C8279R.layout.lib_attachment_view_red_packet, (ViewGroup) this, true);
        }
        this.f27395s = true;
        m31984k();
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
    }
}
