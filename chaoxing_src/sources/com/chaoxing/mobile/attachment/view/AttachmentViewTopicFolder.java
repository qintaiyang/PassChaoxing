package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewTopicFolder extends AttachmentView {

    /* renamed from: m */
    public Context f27465m;

    /* renamed from: n */
    public RoundedImageView f27466n;

    /* renamed from: o */
    public TextView f27467o;

    /* renamed from: p */
    public View f27468p;

    /* renamed from: q */
    public ViewGroup f27469q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewTopicFolder$a */
    public class ViewOnClickListenerC8434a implements View.OnClickListener {
        public ViewOnClickListenerC8434a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            AttachmentViewTopicFolder attachmentViewTopicFolder = AttachmentViewTopicFolder.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewTopicFolder.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewTopicFolder.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewTopicFolder$b */
    public class ViewOnClickListenerC8435b implements View.OnClickListener {
        public ViewOnClickListenerC8435b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewTopicFolder.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewTopicFolder(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewTopicFolder(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: i */
    private void m32006i() {
        LayoutInflater.from(this.f27465m).inflate(C8279R.layout.lib_attachment_view_topic_folder, this);
        this.f27466n = (RoundedImageView) findViewById(C8279R.id.ivIcon);
        this.f27467o = (TextView) findViewById(C8279R.id.tvName);
        this.f27468p = findViewById(C8279R.id.iv_remove);
        this.f27469q = (ViewGroup) findViewById(C8279R.id.llContainer);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27467o;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAttachmentType() != 47 || this.f27118g.getAtt_topicfolder() == null) {
            return;
        }
        this.f27467o.setText(this.f27118g.getAtt_topicfolder().getName());
        setOnClickListener(new ViewOnClickListenerC8434a());
        if (this.f27116e == 1) {
            this.f27468p.setVisibility(0);
            this.f27468p.setOnClickListener(new ViewOnClickListenerC8435b());
        } else {
            this.f27468p.setVisibility(8);
            this.f27468p.setOnClickListener(null);
        }
        m31895g(this.f27468p, this.f27469q);
    }

    public AttachmentViewTopicFolder(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f27465m = context;
        m32006i();
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}
