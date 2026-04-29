package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.widget.MergeAvatar;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewChatGroup extends AttachmentView {

    /* renamed from: m */
    public Context f27162m;

    /* renamed from: n */
    public LayoutInflater f27163n;

    /* renamed from: o */
    public MergeAvatar f27164o;

    /* renamed from: p */
    public TextView f27165p;

    /* renamed from: q */
    public View f27166q;

    /* renamed from: r */
    public TextView f27167r;

    /* renamed from: s */
    public ImageView f27168s;

    /* renamed from: t */
    public ViewGroup f27169t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewChatGroup$a */
    public class ViewOnClickListenerC8355a implements View.OnClickListener {
        public ViewOnClickListenerC8355a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewChatGroup.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewChatGroup$b */
    public class ViewOnClickListenerC8356b implements View.OnClickListener {
        public ViewOnClickListenerC8356b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewChatGroup attachmentViewChatGroup = AttachmentViewChatGroup.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewChatGroup.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewChatGroup.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewChatGroup(Context context) {
        super(context);
        m31908i(context);
    }

    /* renamed from: i */
    private void m31908i(Context context) {
        this.f27162m = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f27163n = layoutInflaterFrom;
        layoutInflaterFrom.inflate(C8279R.layout.lib_attachment_view_chat_group, (ViewGroup) this, true);
        m31909j(this);
    }

    /* renamed from: j */
    private void m31909j(View view) {
        this.f27164o = (MergeAvatar) view.findViewById(C8279R.id.ivImage);
        this.f27165p = (TextView) view.findViewById(C8279R.id.tvTitle);
        this.f27166q = view.findViewById(C8279R.id.rlcontainer);
        this.f27167r = (TextView) view.findViewById(C8279R.id.tvGroup);
        this.f27168s = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27164o.setCoverResource(C8279R.drawable.lib_attachment_fg_gray_group_head);
        this.f27169t = (ViewGroup) view.findViewById(C8279R.id.llContainer);
    }

    /* renamed from: k */
    private void m31910k() {
        setOnClickListener(new ViewOnClickListenerC8356b());
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27165p;
    }

    public View getRlcontainer() {
        return this.f27166q;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        int attachmentType;
        Attachment attachment = this.f27118g;
        boolean z11 = attachment != null && ((attachmentType = attachment.getAttachmentType()) == 23 || attachmentType == 30);
        Attachment attachment2 = this.f27118g;
        if (attachment2 == null || attachment2.getAtt_chat_group() == null || !z11) {
            mo31894f();
            return;
        }
        AttChatGroup att_chat_group = this.f27118g.getAtt_chat_group();
        ArrayList<String> listPic = att_chat_group.getListPic();
        if (listPic == null) {
            this.f27164o.setImageResource(C8279R.drawable.lib_attachment_icon_group_head_item);
        } else {
            this.f27164o.setImage(listPic);
            this.f27164o.setVisibility(0);
        }
        if (C33960f.m137127c(att_chat_group.getGroupName())) {
            this.f27165p.setVisibility(8);
        } else {
            this.f27165p.setText(att_chat_group.getGroupName());
            this.f27165p.setVisibility(0);
        }
        this.f27167r.setText("群聊");
        m31910k();
        m31895g(this.f27168s, this.f27169t);
        if (this.f27116e == 1) {
            this.f27168s.setVisibility(0);
            this.f27168s.setOnClickListener(new ViewOnClickListenerC8355a());
        } else {
            this.f27168s.setVisibility(8);
            this.f27168s.setOnClickListener(null);
        }
    }

    public AttachmentViewChatGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m31908i(context);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setStyle(int i11) {
        super.setStyle(i11);
        if (i11 == 1) {
            this.f27164o.setCoverResource(C8279R.drawable.lib_attachment_fg_group_head);
        }
    }
}
