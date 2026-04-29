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
public class AttachmentViewNoticeFolder extends AttachmentView {

    /* renamed from: m */
    public Context f27378m;

    /* renamed from: n */
    public RoundedImageView f27379n;

    /* renamed from: o */
    public TextView f27380o;

    /* renamed from: p */
    public View f27381p;

    /* renamed from: q */
    public ViewGroup f27382q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewNoticeFolder$a */
    public class ViewOnClickListenerC8411a implements View.OnClickListener {
        public ViewOnClickListenerC8411a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            AttachmentViewNoticeFolder attachmentViewNoticeFolder = AttachmentViewNoticeFolder.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewNoticeFolder.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewNoticeFolder.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewNoticeFolder$b */
    public class ViewOnClickListenerC8412b implements View.OnClickListener {
        public ViewOnClickListenerC8412b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewNoticeFolder.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewNoticeFolder(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewNoticeFolder(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: i */
    private void m31979i() {
        LayoutInflater.from(this.f27378m).inflate(C8279R.layout.lib_attachment_view_topic_folder, this);
        this.f27379n = (RoundedImageView) findViewById(C8279R.id.ivIcon);
        this.f27380o = (TextView) findViewById(C8279R.id.tvName);
        this.f27381p = findViewById(C8279R.id.iv_remove);
        this.f27382q = (ViewGroup) findViewById(C8279R.id.llContainer);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27380o;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAttachmentType() != 52 || this.f27118g.getAtt_noticefile() == null) {
            return;
        }
        this.f27380o.setText(this.f27118g.getAtt_noticefile().getName());
        setOnClickListener(new ViewOnClickListenerC8411a());
        if (this.f27116e == 1) {
            this.f27381p.setVisibility(0);
            this.f27381p.setOnClickListener(new ViewOnClickListenerC8412b());
        } else {
            this.f27381p.setVisibility(8);
            this.f27381p.setOnClickListener(null);
        }
        m31895g(this.f27381p, this.f27382q);
    }

    public AttachmentViewNoticeFolder(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f27378m = context;
        m31979i();
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}
