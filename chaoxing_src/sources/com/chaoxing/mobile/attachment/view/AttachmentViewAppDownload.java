package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AppDownLoadObj;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewAppDownload extends AttachmentView {

    /* renamed from: m */
    public Context f27120m;

    /* renamed from: n */
    public RoundedImageView f27121n;

    /* renamed from: o */
    public TextView f27122o;

    /* renamed from: p */
    public View f27123p;

    /* renamed from: q */
    public ImageView f27124q;

    /* renamed from: r */
    public ViewGroup f27125r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewAppDownload$a */
    public class ViewOnClickListenerC8347a implements View.OnClickListener {
        public ViewOnClickListenerC8347a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewAppDownload attachmentViewAppDownload = AttachmentViewAppDownload.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewAppDownload.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewAppDownload.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewAppDownload$b */
    public class ViewOnClickListenerC8348b implements View.OnClickListener {
        public ViewOnClickListenerC8348b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewAppDownload.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewAppDownload(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentViewAppDownload(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27122o;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAttachmentType() != 24 || this.f27118g.getAtt_appdownload() == null) {
            mo31894f();
            return;
        }
        AppDownLoadObj att_appdownload = this.f27118g.getAtt_appdownload();
        if (C33960f.m137127c(att_appdownload.getAppTitle())) {
            this.f27122o.setVisibility(8);
        } else {
            this.f27122o.setText(att_appdownload.getAppTitle());
            this.f27122o.setVisibility(0);
        }
        this.f27121n.setImageResource(C8279R.drawable.lib_attachment_icon_app_tag);
        setOnClickListener(new ViewOnClickListenerC8347a());
        if (this.f27116e == 1) {
            this.f27124q.setVisibility(0);
            this.f27124q.setOnClickListener(new ViewOnClickListenerC8348b());
        } else {
            this.f27124q.setVisibility(8);
            this.f27124q.setOnClickListener(null);
        }
        m31895g(this.f27124q, this.f27125r);
    }

    public AttachmentViewAppDownload(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f27120m = context;
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_app_download, (ViewGroup) this, true);
        this.f27121n = (RoundedImageView) findViewById(C8279R.id.ivImage);
        this.f27122o = (TextView) findViewById(C8279R.id.tvTitle);
        this.f27123p = findViewById(C8279R.id.rlcontainer);
        this.f27124q = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27125r = (ViewGroup) findViewById(C8279R.id.rlContentContainer);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}
